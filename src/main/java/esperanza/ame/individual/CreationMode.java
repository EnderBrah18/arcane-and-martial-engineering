package esperanza.ame.individual;

import java.util.Locale;

public enum CreationMode {
    FREE, CUSTOM, RANDOM, UNKNOWN;

    public String id() { return name().toLowerCase(Locale.ROOT); }

    public static CreationMode parse(String id) {
        for (var mode : values()) {
            if (mode.id().equals(id)) return mode;
        }
        throw new IllegalArgumentException("Unknown creation mode: " + id);
    }
}
