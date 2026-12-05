package esperanza.ame.individual;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public record IndividualTraits(String race, String lineage, String constitution, String talent,
                               List<String> conditions, List<String> discoveries, List<String> history) {
    public IndividualTraits {
        conditions = List.copyOf(conditions);
        discoveries = List.copyOf(discoveries);
        history = List.copyOf(history);
    }

    public static IndividualTraits defaults() {
        return new IndividualTraits("human", "common", "balanced", "none", List.of(), List.of(), List.of());
    }

    static final Codec<IndividualTraits> CODEC = RecordCodecBuilder.create(i -> i.group(
        Codec.STRING.fieldOf("race").forGetter(IndividualTraits::race),
        Codec.STRING.fieldOf("lineage").forGetter(IndividualTraits::lineage),
        Codec.STRING.fieldOf("constitution").forGetter(IndividualTraits::constitution),
        Codec.STRING.fieldOf("talent").forGetter(IndividualTraits::talent),
        Codec.STRING.listOf().fieldOf("conditions").forGetter(IndividualTraits::conditions),
        Codec.STRING.listOf().fieldOf("discoveries").forGetter(IndividualTraits::discoveries),
        Codec.STRING.listOf().fieldOf("history").forGetter(IndividualTraits::history)
    ).apply(i, IndividualTraits::new));
}
