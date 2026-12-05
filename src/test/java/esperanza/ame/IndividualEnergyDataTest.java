package esperanza.ame;

import com.mojang.serialization.JsonOps;
import esperanza.ame.energy.AmeEnergyTypes;
import esperanza.ame.energy.IndividualEnergyData;
import esperanza.energy.EnergyFramework.Snapshot;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IndividualEnergyDataTest {
    @Test
    void codecRoundTripAndRejectsInvalidData() {
        var saved = new IndividualEnergyData.Saved(100, 200,
            new Snapshot(AmeEnergyTypes.MANA_ID, 30), new Snapshot(AmeEnergyTypes.AURA_ID, 70));
        var json = IndividualEnergyData.CODEC.encodeStart(JsonOps.INSTANCE, saved).result().orElseThrow();
        assertEquals(saved, IndividualEnergyData.CODEC.parse(JsonOps.INSTANCE, json).result().orElseThrow());
        json.getAsJsonObject().addProperty("version", 2);
        assertTrue(IndividualEnergyData.CODEC.parse(JsonOps.INSTANCE, json).error().isPresent());
        json.getAsJsonObject().addProperty("version", 1);
        json.getAsJsonObject().addProperty("mana_capacity", 29);
        assertTrue(IndividualEnergyData.CODEC.parse(JsonOps.INSTANCE, json).error().isPresent());
    }
}
