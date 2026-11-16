package dev.kuruma.core.feature;

/**
 * Turns features on or off without the notice and sound a toggle otherwise brings, as the
 * reference does when settings are pasted onto a feature. Client thread.
 */
public final class QuietToggles {

    private static int depth;

    private QuietToggles() {
    }

    /** Runs {@code change}; toggles made during it bring no notice and no sound. */
    public static void run(Runnable change) {
        depth++;
        try {
            change.run();
        } finally {
            depth--;
        }
    }

    /** Whether toggles happening now should be quiet. */
    public static boolean active() {
        return depth > 0;
    }
}
