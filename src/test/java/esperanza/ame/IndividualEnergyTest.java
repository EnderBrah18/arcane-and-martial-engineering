package esperanza.ame;

import esperanza.ame.energy.AmeEnergyTypes;
import esperanza.ame.energy.IndividualEnergy;
import esperanza.energy.EnergyFramework;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IndividualEnergyTest {
    @BeforeAll
    static void setup() {
        if (EnergyFramework.globalRegistry().find(AmeEnergyTypes.MANA_ID).isEmpty()) {
            AmeEnergyTypes.register();
        }
    }

    @Test
    void independentIndividualsAndReservoirs() {
        var first = new IndividualEnergy(100, 200);
        var second = new IndividualEnergy(100, 200);
        assertEquals(100, first.mana().insert(150));
        assertEquals(0, first.aura().stored());
        assertEquals(0, second.mana().stored());
        assertEquals(200, first.aura().insert(250));
    }

    @Test
    void restoresBothBalances() {
        var first = new IndividualEnergy(100, 200);
        first.mana().insert(30);
        first.aura().insert(70);
        var second = new IndividualEnergy(100, 200);
        second.restore(first.snapshot());
        assertEquals(first.snapshot(), second.snapshot());
    }

    @Test
    void invalidRestoreDoesNotPartiallyMutate() {
        var first = new IndividualEnergy(100, 200);
        first.mana().insert(10);
        var before = first.snapshot();
        var invalid = new IndividualEnergy.State(
            new EnergyFramework.Snapshot(AmeEnergyTypes.MANA_ID, 50),
            new EnergyFramework.Snapshot(AmeEnergyTypes.AURA_ID, 201));
        assertThrows(IllegalArgumentException.class, () -> first.restore(invalid));
        assertEquals(before, first.snapshot());
    }
}
