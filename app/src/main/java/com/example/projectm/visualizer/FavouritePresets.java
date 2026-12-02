package com.example.projectm.visualizer;

import java.util.HashSet;
import java.util.Set;

/** Stores full native identities rather than the shortened display names. */
final class FavouritePresets {
    private final Set<String> names = new HashSet<>();

    FavouritePresets(Set<String> saved) {
        for (String name : saved) if (supported(name)) names.add(name);
    }

    // Native facet pools currently accept only the main/official collection.
    static boolean supported(String name) {
        return name != null && !name.isEmpty() && !name.startsWith("custom/");
    }

    boolean contains(String name) { return names.contains(name); }
    int size() { return names.size(); }
    void toggle(String name) {
        if (supported(name) && !names.remove(name)) names.add(name);
    }
    boolean add(String name) { return supported(name) && names.add(name); }
    void remove(String name) { names.remove(name); }
    Set<String> copy() { return new HashSet<>(names); }
    String[] names() { return names.toArray(new String[0]); }
}
