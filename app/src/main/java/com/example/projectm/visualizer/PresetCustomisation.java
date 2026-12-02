package com.example.projectm.visualizer;

/** Stable packed settings: the original 0..71 values keep their meaning. */
final class PresetCustomisation {
    static final int DEFAULT = 2;
    private static final int BASE = 72;
    private static final int HIGHLIGHT_LEVELS = 9;
    private PresetCustomisation() {}
    static int pack(int speed, int hue) { return pack(speed, hue, 0); }
    static int pack(int speed, int hue, int highlights) {
        return Math.max(0, Math.min(2, speed)) + 3 * Math.floorMod(hue, 24)
                + BASE * Math.max(0, Math.min(HIGHLIGHT_LEVELS - 1, highlights));
    }
    private static boolean valid(int packed) { return packed >= 0 && packed < BASE * HIGHLIGHT_LEVELS; }
    static int speed(int packed) { return valid(packed) ? packed % 3 : 2; }
    static int hue(int packed) { return valid(packed) ? (packed % BASE) / 3 : 0; }
    static int highlights(int packed) { return valid(packed) ? packed / BASE : 0; }
    static float highlightCeiling(int packed) { return (10 - highlights(packed)) / 10f; }
}
