package esperanza.ame.individual;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Objects;
import java.util.UUID;

public record IndividualProfile(String id, String name, String mode, boolean created) {
    public IndividualProfile {
        Objects.requireNonNull(id);
        Objects.requireNonNull(name);
        Objects.requireNonNull(mode);
        if (created) {
            UUID.fromString(id);
            CreationMode.parse(mode);
            if (name.isBlank() || name.length() > 64) throw new IllegalArgumentException("Invalid name");
        } else if (!id.isEmpty() || !name.isEmpty() || !mode.isEmpty()) {
            throw new IllegalArgumentException("Invalid pending profile");
        }
    }

    public static IndividualProfile pending() { return new IndividualProfile("", "", "", false); }

    public static IndividualProfile create(UUID id, String name, CreationMode mode) {
        return new IndividualProfile(id.toString(), name, mode.id(), true);
    }

    private record Raw(int version, String id, String name, String mode, boolean created) {}
    private static final Codec<Raw> RAW = RecordCodecBuilder.create(i -> i.group(
        Codec.INT.fieldOf("version").forGetter(Raw::version),
        Codec.STRING.fieldOf("id").forGetter(Raw::id),
        Codec.STRING.fieldOf("name").forGetter(Raw::name),
        Codec.STRING.fieldOf("mode").forGetter(Raw::mode),
        Codec.BOOL.fieldOf("created").forGetter(Raw::created)
    ).apply(i, Raw::new));

    public static final Codec<IndividualProfile> CODEC = RAW.comapFlatMap(raw -> {
        if (raw.version() != 1) return DataResult.error(() -> "Unsupported profile version");
        try {
            return DataResult.success(new IndividualProfile(raw.id(), raw.name(), raw.mode(), raw.created()));
        } catch (IllegalArgumentException ex) {
            return DataResult.error(ex::getMessage);
        }
    }, p -> new Raw(1, p.id(), p.name(), p.mode(), p.created()));
}
