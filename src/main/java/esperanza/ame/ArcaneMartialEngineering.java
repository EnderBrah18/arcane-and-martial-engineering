package esperanza.ame;

import esperanza.ame.energy.AmeEnergyTypes;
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
        esperanza.ame.individual.IndividualProfileData.register(bus);
        NeoForge.EVENT_BUS.addListener(EnergyDiagnostics::register);
        NeoForge.EVENT_BUS.addListener(esperanza.ame.individual.CreationEvents::onLogin);
        LOGGER.info("Arcane and Martial Engineering foundation initialized");
    }
}
