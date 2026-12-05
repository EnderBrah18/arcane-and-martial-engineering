package esperanza.ame.individual;

import esperanza.ame.energy.IndividualEnergy;
import java.util.List;

public record IndividualSheet(String id, String name, String mode, String race, String lineage,
                              String constitution, String talent, List<String> conditions,
                              long mana, long manaCapacity, long aura, long auraCapacity) {
    public IndividualSheet {
        conditions = List.copyOf(conditions);
    }

    static IndividualSheet from(IndividualProfile profile, IndividualEnergy energy) {
        var traits = profile.traits();
        boolean hidden = CreationMode.UNKNOWN.id().equals(profile.mode());
        return new IndividualSheet(profile.id(), profile.name(), profile.mode(), traits.race(), traits.lineage(),
            hidden && !traits.discoveries().contains("constitution") ? "" : traits.constitution(),
            hidden && !traits.discoveries().contains("talent") ? "" : traits.talent(),
            traits.conditions().stream().filter(condition ->
                !hidden || traits.discoveries().contains("condition:" + condition)).toList(),
            energy.mana().stored(), energy.mana().capacity(), energy.aura().stored(), energy.aura().capacity());
    }
}
