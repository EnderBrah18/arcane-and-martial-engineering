package esperanza.ame.energy;

import esperanza.energy.EnergyFramework;
import esperanza.energy.EnergyFramework.EnergyType;

public final class AmeEnergyTypes {
    public static final String MANA_ID = "arcane_martial_engineering:mana";
    public static final String AURA_ID = "arcane_martial_engineering:aura";

    private AmeEnergyTypes() {}

    public static void register() {
        var registry = EnergyFramework.globalRegistry();
        registry.register(MANA_ID);
        registry.register(AURA_ID);
    }

    public static EnergyType mana() {
        return EnergyFramework.globalRegistry().find(MANA_ID).orElseThrow();
    }

    public static EnergyType aura() {
        return EnergyFramework.globalRegistry().find(AURA_ID).orElseThrow();
    }
}
