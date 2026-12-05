package esperanza.ame;

import esperanza.ame.energy.AmeEnergyTypes;
import esperanza.ame.individual.CreationEvents;
import esperanza.ame.research.Research;
import esperanza.ame.individual.CreationNetwork;
import esperanza.ame.individual.IndividualProfileData;
import esperanza.ame.energy.EnergyDiagnostics;
import net.neoforged.neoforge.common.NeoForge;
import esperanza.ame.energy.IndividualEnergyData;
import net.neoforged.bus.api.IEventBus;
import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ArcaneMartialEngineering.MOD_ID)
public final class ArcaneMartialEngineering {
    public static final String MOD_ID = "arcane_martial_engineering";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ArcaneMartialEngineering(IEventBus bus) {
        AmeEnergyTypes.register();
        IndividualEnergyData.register(bus);
        IndividualProfileData.register(bus);
        Research.register(bus);
        bus.addListener(CreationNetwork::register);
        NeoForge.EVENT_BUS.addListener(EnergyDiagnostics::register);
        NeoForge.EVENT_BUS.addListener(CreationEvents::onLogin);
        NeoForge.EVENT_BUS.addListener(CreationEvents::onRespawn);
        NeoForge.EVENT_BUS.addListener(CreationEvents::onClone);
        LOGGER.info("Arcane and Martial Engineering foundation initialized");
    }
}
