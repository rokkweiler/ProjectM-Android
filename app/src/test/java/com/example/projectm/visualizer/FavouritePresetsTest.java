package com.example.projectm.visualizer;

import org.junit.Test;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Collections;
import static org.junit.Assert.*;

public class FavouritePresetsTest {
    @Test public void toggleAndRestore() {
        FavouritePresets f = new FavouritePresets(Collections.emptySet());
        f.toggle("Artist - Example.milk");
        assertTrue(f.contains("Artist - Example.milk"));
        FavouritePresets restored = new FavouritePresets(f.copy());
        f.toggle("Artist - Example.milk");
        assertEquals(0, f.size());
        assertEquals(1, restored.size());
    }
    @Test public void fullNamesAndDefensiveCopies() {
        FavouritePresets f = new FavouritePresets(new HashSet<>(Arrays.asList("a.milk", "b.milk")));
        f.copy().clear();
        assertEquals(2, f.names().length);
        f.remove("a.milk");
        assertFalse(f.contains("a.milk"));
    }
    @Test public void shortcutAddsWithoutTogglingOrDuplicating() {
        FavouritePresets f = new FavouritePresets(Collections.emptySet());
        assertTrue(f.add("current.milk"));
        assertFalse(f.add("current.milk"));
        assertFalse(f.add("custom/one.milk"));
        assertFalse(f.add(null));
        assertEquals(1, f.size());
        assertTrue(new FavouritePresets(f.copy()).contains("current.milk"));
    }
    @Test public void excludesUnsupportedCustomAndBlank() {
        FavouritePresets f = new FavouritePresets(new HashSet<>(Arrays.asList("", null, "custom/one.milk", "one.milk")));
        f.toggle("custom/two.milk");
        f.toggle(null);
        assertEquals(1, f.size());
        assertTrue(f.contains("one.milk"));
    }
}
