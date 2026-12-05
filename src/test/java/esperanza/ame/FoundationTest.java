package esperanza.ame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FoundationTest {
    @Test
    void modIdentityIsStable() {
        assertEquals("arcane_martial_engineering", ArcaneMartialEngineering.MOD_ID);
    }
}
