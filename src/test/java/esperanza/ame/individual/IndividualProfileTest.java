package esperanza.ame.individual;

import com.mojang.serialization.JsonOps;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class IndividualProfileTest {
    @Test void roundTripAllModes() {
        for (var mode : CreationMode.values()) {
            var profile = IndividualProfile.create(UUID.randomUUID(), "Explorer", mode);
            var encoded = IndividualProfile.CODEC.encodeStart(JsonOps.INSTANCE, profile).result().orElseThrow();
            assertEquals(profile, IndividualProfile.CODEC.parse(JsonOps.INSTANCE, encoded).result().orElseThrow());
        }
    }

    @Test void pendingRoundTrip() {
        var pending = IndividualProfile.pending();
        var encoded = IndividualProfile.CODEC.encodeStart(JsonOps.INSTANCE, pending).result().orElseThrow();
        assertEquals(pending, IndividualProfile.CODEC.parse(JsonOps.INSTANCE, encoded).result().orElseThrow());
    }

    @Test void rejectsInvalidIdentity() {
        assertThrows(IllegalArgumentException.class, () -> new IndividualProfile("invalid", "Explorer", "free", true));
        assertThrows(IllegalArgumentException.class, () -> new IndividualProfile("", "Explorer", "", false));
        assertThrows(IllegalArgumentException.class, () -> CreationMode.parse("invalid"));
    }
}
