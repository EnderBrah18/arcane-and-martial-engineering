package esperanza.ame.individual;

import esperanza.ame.energy.IndividualEnergyData;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public final class CreationEvents {
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (IndividualProfileData.load(player).created()) {
            IndividualProfileData.initializeEnergy(player);
        } else {
            CreationNetwork.prompt(player);
        }
    }

    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && !IndividualProfileData.load(player).created()) {
            CreationNetwork.prompt(player);
        }
    }

    public static void onClone(PlayerEvent.Clone event) {
        if (event.isWasDeath() && event.getOriginal() instanceof ServerPlayer original
            && event.getEntity() instanceof ServerPlayer replacement) {
            preserveEnergy(original, replacement);
        }
    }

    static void preserveEnergy(ServerPlayer original, ServerPlayer replacement) {
        var attachment = IndividualEnergyData.ENERGY.get();
        if (original.hasData(attachment)) {
            replacement.setData(attachment, original.getData(attachment));
        }
    }

    private CreationEvents() {}
}
