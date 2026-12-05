package esperanza.ame;

import esperanza.ame.energy.AmeEnergyTypes;
import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ArcaneMartialEngineering.MOD_ID)
public final class ArcaneMartialEngineering {
    public static final String MOD_ID = "arcane_martial_engineering";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ArcaneMartialEngineering() {
        AmeEnergyTypes.register();
        LOGGER.info("Arcane and Martial Engineering foundation initialized");
    }
}
