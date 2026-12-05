package esperanza.ame.individual;

import java.util.List;
import java.util.random.RandomGenerator;

public final class CreationCatalog {
    public static final List<String> RACES = List.of("human", "elf", "dwarf");
    public static final List<String> CONSTITUTIONS = List.of("balanced", "robust", "agile", "sensitive");
    public static final List<String> TALENTS = List.of("none", "physical", "arcane", "perceptive", "intellectual");

    public static IndividualTraits resolve(CreationMode mode, String race, String constitution, String talent,
                                           RandomGenerator random) {
        if (mode == CreationMode.CUSTOM) {
            if (!RACES.contains(race) || !CONSTITUTIONS.contains(constitution) || !TALENTS.contains(talent)) {
                throw new IllegalArgumentException("Invalid custom traits");
            }
            return new IndividualTraits(race, "common", constitution, talent, List.of(), List.of(), List.of());
        }
        if (!race.isEmpty() || !constitution.isEmpty() || !talent.isEmpty()) {
            throw new IllegalArgumentException("This mode does not accept custom traits");
        }
        if (mode == CreationMode.FREE) return IndividualTraits.defaults();
        return new IndividualTraits(pick(RACES, random), "common", pick(CONSTITUTIONS, random),
            pick(TALENTS, random), List.of(), List.of(), List.of());
    }

    private static String pick(List<String> choices, RandomGenerator random) {
        return choices.get(random.nextInt(choices.size()));
    }

    private CreationCatalog() {}
}
