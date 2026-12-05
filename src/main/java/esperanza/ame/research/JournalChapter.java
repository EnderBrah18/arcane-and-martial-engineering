package esperanza.ame.research;

public enum JournalChapter {
    AWAKENING("awakening", 1),
    ENERGY("energy", 2),
    ORES("ores", 4),
    BIOMES("biomes", 8),
    FAUNA("fauna", 16),
    FLORA("flora", 32);

    private final String id;
    private final int bit;

    JournalChapter(String id, int bit) {
        this.id = id;
        this.bit = bit;
    }

    public String id() { return id; }

    public boolean isIn(int chapters) { return (chapters & bit) != 0; }

    public int addTo(int chapters) { return chapters | bit; }
}
