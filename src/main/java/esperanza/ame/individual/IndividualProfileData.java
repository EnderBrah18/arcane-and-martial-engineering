package esperanza.ame.individual;

import esperanza.ame.ArcaneMartialEngineering;
import esperanza.ame.energy.IndividualEnergy;
import esperanza.ame.energy.IndividualEnergyData;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;
import java.util.random.RandomGenerator;

public final class IndividualProfileData {
    private static final long INITIAL_MANA_CAPACITY = 100;
    private static final long INITIAL_AURA_CAPACITY = 100;
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
        DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, ArcaneMartialEngineering.MOD_ID);
    public static final Supplier<AttachmentType<IndividualProfile>> PROFILE =
        ATTACHMENTS.register("individual_profile", () -> AttachmentType.builder(IndividualProfile::pending)
            .serialize(IndividualProfile.CODEC).copyOnDeath().build());

    public static void register(IEventBus bus) { ATTACHMENTS.register(bus); }

    public static IndividualProfile load(ServerPlayer player) {
        return player.hasData(PROFILE.get()) ? player.getData(PROFILE.get()) : IndividualProfile.pending();
    }

    public static boolean create(ServerPlayer player, CreationMode mode, String race, String constitution,
                                 String talent, RandomGenerator random) {
        if (load(player).created()) return false;
        var traits = CreationCatalog.resolve(mode, race, constitution, talent, random);
        var profile = IndividualProfile.create(player.getUUID(), player.getGameProfile().getName(), mode, traits);
        initializeEnergy(player);
        player.setData(PROFILE.get(), profile);
        return true;
    }

    static void initializeEnergy(ServerPlayer player) {
        if (!player.hasData(IndividualEnergyData.ENERGY.get())) {
            IndividualEnergyData.save(player, new IndividualEnergy(INITIAL_MANA_CAPACITY, INITIAL_AURA_CAPACITY));
        }
    }

    private IndividualProfileData() {}
}
