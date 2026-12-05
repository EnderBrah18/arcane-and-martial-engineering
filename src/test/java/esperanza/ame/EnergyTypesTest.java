package esperanza.ame;

import esperanza.ame.energy.AmeEnergyTypes;
import esperanza.energy.EnergyFramework.Storage;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnergyTypesTest {
    @Test
    void registersDistinctTypesAndPreventsCrossTypeTransfer() {
        if (esperanza.energy.EnergyFramework.globalRegistry().find(AmeEnergyTypes.MANA_ID).isEmpty()) {
            AmeEnergyTypes.register();
        }
        var mana = new Storage(AmeEnergyTypes.mana(), 100);
        var aura = new Storage(AmeEnergyTypes.aura(), 100);
        assertNotEquals(mana.type(), aura.type());
        assertEquals(50, mana.insert(50));
        assertEquals(0, mana.transferTo(aura, 50));
        assertEquals(50, mana.stored());
        assertEquals(0, aura.stored());
    }
}
