package esperanza.ame.individual;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public final class CreationEvents {
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && !IndividualProfileData.load(player).created()) {
            player.sendSystemMessage(Component.translatable("ame.creation.pending"));
        }
    }

    private CreationEvents() {}
}
