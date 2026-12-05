package esperanza.ame.individual;

import com.mojang.authlib.GameProfile;
import esperanza.ame.energy.IndividualEnergy;
import esperanza.ame.energy.IndividualEnergyData;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

import java.util.Random;
import java.util.UUID;

@GameTestHolder("arcane_martial_engineering")
@PrefixGameTestTemplate(false)
public final class CreationGameTests {
    @GameTest(template = "empty", templateNamespace = "arcane_martial_engineering")
    public static void preservesExistingEnergyAndPreventsReroll(GameTestHelper helper) {
        var player = player(helper, new GameProfile(UUID.randomUUID(), "Existing"));
        var energy = new IndividualEnergy(70, 240);
        energy.mana().insert(24);
        energy.aura().insert(63);
        IndividualEnergyData.save(player, energy);
        var initial = IndividualEnergyData.Saved.from(energy);
        helper.assertTrue(IndividualProfileData.create(player, CreationMode.RANDOM, "", "", "", new Random(1)),
            "Initial creation failed");
        var profile = IndividualProfileData.load(player);
        helper.assertTrue(!IndividualProfileData.create(player, CreationMode.UNKNOWN, "", "", "", new Random(9)),
            "Duplicate creation succeeded");
        IndividualProfileData.initializeEnergy(player);
        helper.assertTrue(profile.equals(IndividualProfileData.load(player)), "Profile changed");
        helper.assertTrue(initial.equals(player.getData(IndividualEnergyData.ENERGY.get())), "Energy changed");
        helper.succeed();
    }

    @GameTest(template = "empty", templateNamespace = "arcane_martial_engineering")
    public static void preservesIdentityAndEnergyOnDeathAndReload(GameTestHelper helper) {
        var account = new GameProfile(UUID.randomUUID(), "Unknown");
        var original = player(helper, account);
        helper.assertTrue(IndividualProfileData.create(original, CreationMode.UNKNOWN, "", "", "", new Random(7)),
            "Unknown creation failed");
        var energy = IndividualEnergyData.load(original);
        helper.assertTrue(energy.mana().capacity() == 100 && energy.aura().capacity() == 100
            && energy.mana().stored() == 0 && energy.aura().stored() == 0, "Unexpected starting energy");
        energy.mana().insert(32);
        energy.aura().insert(56);
        IndividualEnergyData.save(original, energy);
        var profile = IndividualProfileData.load(original);
        var traits = profile.traits();
        var withHistory = new IndividualTraits(traits.race(), traits.lineage(), traits.constitution(),
            traits.talent(), java.util.List.of("test_condition"), java.util.List.of("talent"),
            java.util.List.of("first_entry"));
        profile = IndividualProfile.create(account.getId(), account.getName(), CreationMode.UNKNOWN, withHistory);
        original.setData(IndividualProfileData.PROFILE.get(), profile);

        var respawn = player(helper, account);
        respawn.restoreFrom(original, false);
        helper.assertTrue(profile.equals(IndividualProfileData.load(respawn)), "Respawn lost profile data");
        var savedEnergy = IndividualEnergyData.Saved.from(energy);
        helper.assertTrue(savedEnergy.equals(respawn.getData(IndividualEnergyData.ENERGY.get())), "Respawn lost energy");
        var endReturn = player(helper, account);
        endReturn.restoreFrom(respawn, true);
        helper.assertTrue(profile.equals(IndividualProfileData.load(endReturn)), "End return lost profile");
        helper.assertTrue(savedEnergy.equals(endReturn.getData(IndividualEnergyData.ENERGY.get())), "End return lost energy");

        var reconnected = player(helper, account);
        reconnected.load(endReturn.saveWithoutId(new CompoundTag()));
        helper.assertTrue(profile.equals(IndividualProfileData.load(reconnected)), "Save/reload lost profile");
        helper.assertTrue(savedEnergy.equals(reconnected.getData(IndividualEnergyData.ENERGY.get())), "Save/reload lost energy");
        helper.succeed();
    }

    private static ServerPlayer player(GameTestHelper helper, GameProfile account) {
        return new ServerPlayer(helper.getLevel().getServer(), helper.getLevel(), account, ClientInformation.createDefault());
    }
}
