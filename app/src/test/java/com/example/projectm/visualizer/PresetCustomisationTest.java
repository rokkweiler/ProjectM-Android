package com.example.projectm.visualizer;
import org.junit.Test;
import static org.junit.Assert.*;
public class PresetCustomisationTest {
    @Test public void roundTripEverySetting() {
        for (int speed = 0; speed < 3; speed++)
            for (int hue = 0; hue < 24; hue++) {
                int packed = PresetCustomisation.pack(speed, hue);
                assertEquals(speed, PresetCustomisation.speed(packed));
                assertEquals(hue, PresetCustomisation.hue(packed));
            }
    }
    @Test public void preservesOldSettingsAndRoundTripsHighlights() {
        for (int speed = 0; speed < 3; speed++)
            for (int hue = 0; hue < 24; hue++)
                for (int highlights = 0; highlights < 9; highlights++) {
                    int packed = PresetCustomisation.pack(speed, hue, highlights);
                    assertEquals(speed, PresetCustomisation.speed(packed));
                    assertEquals(hue, PresetCustomisation.hue(packed));
                    assertEquals(highlights, PresetCustomisation.highlights(packed));
                    assertEquals((10-highlights)/10f, PresetCustomisation.highlightCeiling(packed), 0.00001f);
                    if (highlights == 0) assertEquals(speed + 3*hue, packed);
                }
        assertEquals(0, PresetCustomisation.highlights(648));
        assertEquals(1f, PresetCustomisation.highlightCeiling(-1), 0f);
    }
    @Test public void wrapsHueAndDefaultsInvalidData() {
        assertEquals(23, PresetCustomisation.hue(PresetCustomisation.pack(2, -1)));
        assertEquals(0, PresetCustomisation.hue(PresetCustomisation.pack(2, 24)));
        assertEquals(2, PresetCustomisation.speed(-1));
        assertEquals(0, PresetCustomisation.hue(648));
        assertEquals(PresetCustomisation.DEFAULT, PresetCustomisation.pack(2, 0));
    }
}
