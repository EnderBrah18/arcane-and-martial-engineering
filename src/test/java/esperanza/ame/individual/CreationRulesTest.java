package esperanza.ame.individual;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import esperanza.ame.energy.AmeEnergyTypes;
import esperanza.ame.energy.IndividualEnergyData;
import esperanza.energy.EnergyFramework.Snapshot;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CreationRulesTest {
    @Test void freeUsesDefaults() {
        assertEquals(IndividualTraits.defaults(), CreationCatalog.resolve(CreationMode.FREE, "", "", "", new Random(0)));
    }

    @Test void customAcceptsValidSelections() {
        var traits = CreationCatalog.resolve(CreationMode.CUSTOM, "elf", "agile", "arcane", new Random(0));
        assertEquals(new IndividualTraits("elf", "common", "agile", "arcane", List.of(), List.of(), List.of()), traits);
    }

    @Test void rejectsInvalidSelectionsAndOverrides() {
        var random = new Random(0);
        assertThrows(IllegalArgumentException.class, () -> CreationMode.parse("invalid"));
        assertThrows(IllegalArgumentException.class, () -> CreationCatalog.resolve(CreationMode.CUSTOM, "invalid", "agile", "none", random));
        assertThrows(IllegalArgumentException.class, () -> CreationCatalog.resolve(CreationMode.CUSTOM, "elf", "invalid", "none", random));
        assertThrows(IllegalArgumentException.class, () -> CreationCatalog.resolve(CreationMode.CUSTOM, "elf", "agile", "invalid", random));
        for (var mode : List.of(CreationMode.FREE, CreationMode.RANDOM, CreationMode.UNKNOWN)) {
            assertThrows(IllegalArgumentException.class, () -> CreationCatalog.resolve(mode, "elf", "", "", random));
        }
    }

    @Test void proceduralModesUseTheSameCatalogAndGeneration() {
        var random = new Random(105);
        var unknown = new Random(105);
        var seenTalents = new java.util.HashSet<String>();
        for (int i = 0; i < 100; i++) {
            var traits = CreationCatalog.resolve(CreationMode.RANDOM, "", "", "", random);
            assertEquals(traits, CreationCatalog.resolve(CreationMode.UNKNOWN, "", "", "", unknown));
            assertTrue(CreationCatalog.RACES.contains(traits.race()));
            assertTrue(CreationCatalog.CONSTITUTIONS.contains(traits.constitution()));
            assertEquals("common", traits.lineage());
            assertTrue(traits.conditions().isEmpty());
            seenTalents.add(traits.talent());
        }
        assertEquals(java.util.Set.copyOf(CreationCatalog.TALENTS), seenTalents);
    }

    @Test void sheetPayloadOmitsPrivateValuesAndShowsOwnBalances() {
        var traits = new IndividualTraits("elf", "common", "sensitive", "perceptive",
            List.of("secret_condition"), List.of(), List.of("private_history"));
        var profile = IndividualProfile.create(UUID.randomUUID(), "Explorer", CreationMode.UNKNOWN, traits);
        if (esperanza.energy.EnergyFramework.globalRegistry().find(AmeEnergyTypes.MANA_ID).isEmpty()) {
            AmeEnergyTypes.register();
        }
        var energy = new IndividualEnergyData.Saved(90, 185, new Snapshot(AmeEnergyTypes.MANA_ID, 14),
            new Snapshot(AmeEnergyTypes.AURA_ID, 73)).open();
        var sheet = IndividualSheet.from(profile, energy);
        var reply = new CreationNetwork.Reply(false, Optional.of(sheet));
        var buffer = new FriendlyByteBuf(Unpooled.buffer());
        try {
            CreationNetwork.Reply.CODEC.encode(buffer, reply);
            String wire = buffer.toString(StandardCharsets.UTF_8);
            for (String secret : List.of("sensitive", "perceptive", "secret_condition", "private_history")) {
                assertFalse(wire.contains(secret));
            }
            assertEquals(reply, CreationNetwork.Reply.CODEC.decode(buffer));
        } finally {
            buffer.release();
        }
        assertEquals("", sheet.constitution());
        assertEquals("", sheet.talent());
        assertTrue(sheet.conditions().isEmpty());
        assertEquals("elf", sheet.race());
        assertEquals("common", sheet.lineage());
        assertEquals(profile.id(), sheet.id());
        assertEquals("Explorer", sheet.name());
        assertEquals("unknown", sheet.mode());
        assertEquals(14, sheet.mana());
        assertEquals(90, sheet.manaCapacity());
        assertEquals(73, sheet.aura());
        assertEquals(185, sheet.auraCapacity());
        var discovered = new IndividualTraits("elf", "common", "sensitive", "perceptive",
            List.of("secret_condition"), List.of("talent", "condition:secret_condition"), List.of());
        var revealed = IndividualSheet.from(IndividualProfile.create(UUID.fromString(profile.id()), profile.name(),
            CreationMode.UNKNOWN, discovered), energy);
        assertEquals("", revealed.constitution());
        assertEquals("perceptive", revealed.talent());
        assertEquals(List.of("secret_condition"), revealed.conditions());
    }

    @Test void migratesLegacyIdentityWithoutRegeneration() {
        var original = JsonParser.parseString("""
            {"version":1,"id":"1abffc38-c435-4915-afcc-19ab1818f12e","name":"Legacy","mode":"unknown","created":true}
            """);
        var profile = IndividualProfile.CODEC.parse(JsonOps.INSTANCE, original).result().orElseThrow();
        assertEquals("1abffc38-c435-4915-afcc-19ab1818f12e", profile.id());
        assertEquals("Legacy", profile.name());
        assertEquals("unknown", profile.mode());
        assertTrue(profile.created());
        assertEquals(IndividualTraits.defaults(), profile.traits());
        var migrated = IndividualProfile.CODEC.encodeStart(JsonOps.INSTANCE, profile).result().orElseThrow();
        assertEquals(2, migrated.getAsJsonObject().get("version").getAsInt());
        assertEquals(profile, IndividualProfile.CODEC.parse(JsonOps.INSTANCE, migrated).result().orElseThrow());
        migrated.getAsJsonObject().remove("traits");
        assertTrue(IndividualProfile.CODEC.parse(JsonOps.INSTANCE, migrated).error().isPresent());
    }
}
