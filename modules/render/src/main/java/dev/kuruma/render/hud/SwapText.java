package dev.kuruma.render.hud;

/**
 * A line of text that, when it changes, keeps the common start and end in place and swaps only
 * the middle: the old middle rises and fades, the new one comes up from below (style 5's animated
 * strings, ADR-0186). The parts are cut once per change, not per frame.
 */
final class SwapText {

    private final long duration;
    private String current = "";
    private String previous = "";
    private String prefix = "";
    private String oldMiddle = "";
    private String newMiddle = "";
    private String suffix = "";
    private long start;
    private boolean swapping;

    SwapText(long duration) {
        this.duration = duration;
    }

    /** Sets the text; a different text starts a swap at {@code now}. */
    void set(String text, long now) {
        if (text.equals(current)) {
            return;
        }
        previous = current;
        current = text;
        int head = commonPrefix(previous, current);
        int tail = commonSuffix(previous, current, head);
        prefix = current.substring(0, head);
        oldMiddle = previous.substring(head, previous.length() - tail);
        newMiddle = current.substring(head, current.length() - tail);
        suffix = current.substring(current.length() - tail);
        start = now;
        swapping = true;
    }

    /** Clears the text without a swap. */
    void reset() {
        current = "";
        previous = "";
        swapping = false;
    }

    String current() {
        return current;
    }

    String previous() {
        return previous;
    }

    String prefix() {
        return prefix;
    }

    String oldMiddle() {
        return oldMiddle;
    }

    String newMiddle() {
        return newMiddle;
    }

    String suffix() {
        return suffix;
    }

    /** Whether a swap is running at {@code now}. */
    boolean swapping(long now) {
        if (swapping && now - start >= duration) {
            swapping = false;
            previous = current;
        }
        return swapping;
    }

    /** The swap's progress at {@code now} on the cubic ease-out curve; 1 when none runs. */
    float progress(long now) {
        if (!swapping(now)) {
            return 1;
        }
        double t = Math.clamp((now - start) / (double) duration, 0, 1);
        double rest = 1 - t;
        return (float) (1 - rest * rest * rest);
    }

    static int commonPrefix(String a, String b) {
        int limit = Math.min(a.length(), b.length());
        int i = 0;
        while (i < limit && a.charAt(i) == b.charAt(i)) {
            i++;
        }
        return i;
    }

    static int commonSuffix(String a, String b, int prefix) {
        int limit = Math.min(a.length(), b.length()) - prefix;
        int i = 0;
        while (i < limit && a.charAt(a.length() - 1 - i) == b.charAt(b.length() - 1 - i)) {
            i++;
        }
        return i;
    }
}
