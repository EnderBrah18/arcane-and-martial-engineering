package esperanza.ame.individual;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public record IndividualProfile(String id, String name, String mode, boolean created, IndividualTraits traits) {
    public IndividualProfile {
        Objects.requireNonNull(id);
        Objects.requireNonNull(name);
        Objects.requireNonNull(mode);
        if (created) {
            UUID.fromString(id);
            CreationMode.parse(mode);
            Objects.requireNonNull(traits);
            if (name.isBlank() || name.length() > 64) throw new IllegalArgumentException("Invalid name");
        } else if (!id.isEmpty() || !name.isEmpty() || !mode.isEmpty() || traits != null) {
            throw new IllegalArgumentException("Invalid pending profile");
        }
    }

    public IndividualProfile(String id, String name, String mode, boolean created) {
        this(id, name, mode, created, created ? IndividualTraits.defaults() : null);
    }

    public static IndividualProfile pending() { return new IndividualProfile("", "", "", false); }

    public static IndividualProfile create(UUID id, String name, CreationMode mode) {
        return create(id, name, mode, IndividualTraits.defaults());
    }

    public static IndividualProfile create(UUID id, String name, CreationMode mode, IndividualTraits traits) {
        return new IndividualProfile(id.toString(), name, mode.id(), true, traits);
    }

    private record Raw(int version, String id, String name, String mode, boolean created,
                       Optional<IndividualTraits> traits) {}
    private static final Codec<Raw> RAW = RecordCodecBuilder.create(i -> i.group(
        Codec.INT.fieldOf("version").forGetter(Raw::version),
        Codec.STRING.fieldOf("id").forGetter(Raw::id),
        Codec.STRING.fieldOf("name").forGetter(Raw::name),
        Codec.STRING.fieldOf("mode").forGetter(Raw::mode),
        Codec.BOOL.fieldOf("created").forGetter(Raw::created),
        IndividualTraits.CODEC.optionalFieldOf("traits").forGetter(Raw::traits)
    ).apply(i, Raw::new));

    public static final Codec<IndividualProfile> CODEC = RAW.comapFlatMap(raw -> {
        try {
            return switch (raw.version()) {
                case 1 -> DataResult.success(new IndividualProfile(raw.id(), raw.name(), raw.mode(), raw.created()));
                case 2 -> {
                    if (raw.created() != raw.traits().isPresent()) {
                        yield DataResult.error(() -> "Profile traits do not match creation state");
                    }
                    yield DataResult.success(new IndividualProfile(raw.id(), raw.name(), raw.mode(),
                        raw.created(), raw.traits().orElse(null)));
                }
                default -> DataResult.error(() -> "Unsupported profile version");
            };
        } catch (IllegalArgumentException ex) {
            return DataResult.error(ex::getMessage);
        }
    }, p -> new Raw(2, p.id(), p.name(), p.mode(), p.created(), Optional.ofNullable(p.traits())));
}
