package esperanza.ame.individual;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import java.util.function.Supplier;

public final class IndividualProfileData {
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
        DeferredRegister.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, "arcane_martial_engineering");
    public static final Supplier<AttachmentType<IndividualProfile>> PROFILE =
        ATTACHMENTS.register("individual_profile", () -> AttachmentType.builder(IndividualProfile::pending)
            .serialize(IndividualProfile.CODEC).copyOnDeath().build());

    public static void register(IEventBus bus) { ATTACHMENTS.register(bus); }

    public static IndividualProfile load(ServerPlayer player) {
        return player.hasData(PROFILE.get()) ? player.getData(PROFILE.get()) : IndividualProfile.pending();
    }

    public static boolean create(ServerPlayer player, CreationMode mode) {
        if (load(player).created()) return false;
        player.setData(PROFILE.get(), IndividualProfile.create(player.getUUID(), player.getGameProfile().getName(), mode));
        return true;
    }

    private IndividualProfileData() {}
}
