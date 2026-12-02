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
    @Test public void wrapsHueAndDefaultsInvalidData() {
        assertEquals(23, PresetCustomisation.hue(PresetCustomisation.pack(2, -1)));
        assertEquals(0, PresetCustomisation.hue(PresetCustomisation.pack(2, 24)));
        assertEquals(2, PresetCustomisation.speed(-1));
        assertEquals(0, PresetCustomisation.hue(72));
        assertEquals(PresetCustomisation.DEFAULT, PresetCustomisation.pack(2, 0));
    }
}
