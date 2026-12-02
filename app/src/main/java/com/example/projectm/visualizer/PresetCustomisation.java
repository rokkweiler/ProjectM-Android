package com.example.projectm.visualizer;

/** Compact, version-stable per-preset settings. Default is normal speed and original hue. */
final class PresetCustomisation {
    static final int DEFAULT = 2;
    private PresetCustomisation() {}
    static int pack(int speed, int hue) {
        return Math.max(0, Math.min(2, speed)) + 3 * Math.floorMod(hue, 24);
    }
    static int speed(int packed) {
        return packed >= 0 && packed < 72 ? packed % 3 : 2;
    }
    static int hue(int packed) {
        return packed >= 0 && packed < 72 ? packed / 3 : 0;
    }
}
