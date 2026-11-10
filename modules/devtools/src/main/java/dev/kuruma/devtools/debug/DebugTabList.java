package dev.kuruma.devtools.debug;

/**
 * Debug-only flag that forces the vanilla tab list visible for golden captures.
 */
public final class DebugTabList {
    private static volatile boolean forced;

    private DebugTabList() {
    }

    /**
     * Sets the forced visibility flag.
     *
     * @param value {@code true} to force the tab list visible
     */
    public static void setForced(boolean value) {
        forced = value;
    }

    /**
     * Returns whether the tab list is forced visible.
     *
     * @return forced state
     */
    public static boolean forced() {
        return forced;
    }
}
