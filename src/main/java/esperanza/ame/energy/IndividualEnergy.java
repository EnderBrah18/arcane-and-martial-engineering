package esperanza.ame.energy;

import esperanza.energy.EnergyFramework.Storage;
import esperanza.energy.EnergyFramework.Snapshot;

public final class IndividualEnergy {
    private final Storage mana;
    private final Storage aura;

    public IndividualEnergy(long manaCapacity, long auraCapacity) {
        mana = new Storage(AmeEnergyTypes.mana(), manaCapacity);
        aura = new Storage(AmeEnergyTypes.aura(), auraCapacity);
    }

    public Storage mana() { return mana; }
    public Storage aura() { return aura; }

    public record State(Snapshot mana, Snapshot aura) {}

    public State snapshot() {
        return new State(mana.snapshot(), aura.snapshot());
    }

    public void restore(State state) {
        // Validate both reservoirs before mutating either.
        var checked = new IndividualEnergy(mana.capacity(), aura.capacity());
        checked.mana.restore(state.mana());
        checked.aura.restore(state.aura());
        mana.restore(checked.mana.snapshot());
        aura.restore(checked.aura.snapshot());
    }
}
