package dev.kuruma.features.client;

import java.util.Arrays;
import net.minecraft.client.GuiMessage;

/**
 * The sixth style's interface motion (ADR-0166): every move is a quadratic ease-out over a set time
 * in milliseconds. The player list grows from the top centre in both directions; the chat screen
 * rises 14 units on opening (its input twice that, as there); the newest chat line slides in from a
 * whole chat width to the left; the third-person camera backs off from 1 to 4 blocks with an
 * exponential ease-out over one and a half times its duration. Times are read on the frame, not the
 * tick. Client thread.
 */
final class Style6InterfaceMotion {

    /** How far below its place the chat screen starts, in GUI units. */
    static final float CHAT_RISE = 14.0f;
    /** Below this share the player list is not drawn. */
    static final float TAB_HIDDEN = 0.001f;
    /** Where the third-person camera starts backing off from and where it ends, in blocks. */
    static final float CAMERA_NEAR = 1.0f;
    static final float CAMERA_FAR = 4.0f;
    /** The camera's motion lasts this many times the set duration. */
    static final float CAMERA_STRETCH = 1.5f;
    /** At most this many chat lines slide at once; the chat keeps 100. */
    static final int MAX_SLIDES = 100;

    private double tabFrom;
    private double tabTo;
    private double tabValue;
    private long tabStart;
    private double tabMillis = 1;
    private boolean tabMoving;
    private boolean tabDown;

    private double chatValue;
    private long chatStart;
    private double chatMillis = 1;
    private boolean chatMoving;

    private double cameraFrom = CAMERA_FAR;
    private double cameraTo = CAMERA_FAR;
    private double cameraValue = CAMERA_FAR;
    private long cameraStart;
    private double cameraMillis = 1;
    private boolean cameraMoving;
    private boolean detached;
    private boolean cameraSeeded;

    private final GuiMessage.Line[] slideLines = new GuiMessage.Line[MAX_SLIDES];
    private final long[] slideStart = new long[MAX_SLIDES];
    private final double[] slideMillis = new double[MAX_SLIDES];
    private final int[] slideWidth = new int[MAX_SLIDES];
    private int slides;

    /** The ease of every motion here: {@code 1 - (1 - t)^2}. */
    static double easeOutQuad(double t) {
        return 1.0 - Math.pow(1.0 - t, 2);
    }

    private static double eased(double from, double to, long start, double millis, long now) {
        return from + (to - from) * easeOutQuad((now - start) / 1_000_000.0 / millis);
    }

    /**
     * Follows the player list key at {@code now} nanoseconds: pressing grows the list from where it
     * is to full size, letting go shrinks it to nothing, each over {@code millis}.
     *
     * @return the list's scale this frame, 0 to 1
     */
    float tab(boolean down, double millis, long now) {
        if (down != tabDown) {
            tabDown = down;
            tabFrom = tab(now);
            tabTo = down ? 1 : 0;
            tabStart = now;
            tabMillis = millis;
            tabMoving = true;
        }
        return (float) tab(now);
    }

    private double tab(long now) {
        if (tabMoving) {
            if ((now - tabStart) / 1_000_000.0 >= tabMillis) {
                tabValue = tabTo;
                tabMoving = false;
            } else {
                tabValue = eased(tabFrom, tabTo, tabStart, tabMillis, now);
            }
        }
        return tabValue;
    }

    /** Starts again from a closed list; a held key opens it on the next frame. */
    void resetTab() {
        tabValue = 0;
        tabMoving = false;
        tabDown = false;
    }

    /** An exponential ease-out, exactly 1 at the end. */
    static double easeOutExpo(double t) {
        return t != 1.0 ? 1.0 - Math.pow(2.0, -10.0 * t) : t;
    }

    /**
     * The camera's distance at {@code now}, in blocks of vanilla's four: leaving first person backs
     * off from 1 to 4, coming back heads for 1 from where it is. The first call only takes the view
     * as it is.
     */
    float camera(boolean detachedNow, double millis, long now) {
        if (!cameraSeeded) {
            cameraSeeded = true;
            detached = detachedNow;
            cameraValue = detachedNow ? CAMERA_FAR : CAMERA_NEAR;
            cameraMoving = false;
        } else if (detachedNow != detached) {
            detached = detachedNow;
            cameraFrom = detachedNow ? CAMERA_NEAR : camera(now);
            cameraTo = detachedNow ? CAMERA_FAR : CAMERA_NEAR;
            cameraStart = now;
            cameraMillis = Math.max(1, (long) (millis * CAMERA_STRETCH));
            cameraMoving = true;
        }
        return (float) camera(now);
    }

    private double camera(long now) {
        if (cameraMoving) {
            if ((now - cameraStart) / 1_000_000.0 >= cameraMillis) {
                cameraValue = cameraTo;
                cameraMoving = false;
            } else {
                double t = (now - cameraStart) / 1_000_000.0 / cameraMillis;
                cameraValue = (float) (cameraFrom + (cameraTo - cameraFrom) * easeOutExpo(t));
            }
        }
        return cameraValue;
    }

    /** Takes the view as it is on the next call. */
    void resetCamera() {
        cameraSeeded = false;
        cameraMoving = false;
    }

    /** Starts the rise of a chat screen just laid out, over {@code millis} (at least 1). */
    void chatOpened(double millis, long now) {
        chatValue = CHAT_RISE;
        chatStart = now;
        chatMillis = Math.max(1, millis);
        chatMoving = true;
    }

    /** How far below its place the chat screen is at {@code now}, 0 once it has risen. */
    float chat(long now) {
        if (chatMoving) {
            if ((now - chatStart) / 1_000_000.0 >= chatMillis) {
                chatValue = 0;
                chatMoving = false;
            } else {
                chatValue = eased(CHAT_RISE, 0, chatStart, chatMillis, now);
            }
        }
        return (float) chatValue;
    }

    void resetChat() {
        chatValue = 0;
        chatMoving = false;
    }

    /** Starts the slide of a line a whole {@code chatWidth} to the left, over {@code millis}. */
    void lineAdded(GuiMessage.Line line, int chatWidth, double millis, long now) {
        prune(now);
        if (slides == MAX_SLIDES) {
            drop(0);
        }
        slideLines[slides] = line;
        slideStart[slides] = now;
        slideMillis[slides] = Math.max(1, millis);
        slideWidth[slides] = chatWidth;
        slides++;
    }

    /** How far left {@code line} is drawn at {@code now}, in whole GUI units towards zero. */
    int lineOffset(GuiMessage.Line line, long now) {
        for (int i = 0; i < slides; i++) {
            if (slideLines[i] == line) {
                if ((now - slideStart[i]) / 1_000_000.0 >= slideMillis[i]) {
                    return 0;
                }
                return (int) (float) eased(-slideWidth[i], 0, slideStart[i], slideMillis[i], now);
            }
        }
        return 0;
    }

    /** Forgets lines whose slide has ended. */
    void prune(long now) {
        for (int i = slides - 1; i >= 0; i--) {
            if ((now - slideStart[i]) / 1_000_000.0 >= slideMillis[i]) {
                drop(i);
            }
        }
    }

    int slides() {
        return slides;
    }

    void resetLines() {
        Arrays.fill(slideLines, 0, slides, null);
        slides = 0;
    }

    private void drop(int index) {
        System.arraycopy(slideLines, index + 1, slideLines, index, slides - index - 1);
        System.arraycopy(slideStart, index + 1, slideStart, index, slides - index - 1);
        System.arraycopy(slideMillis, index + 1, slideMillis, index, slides - index - 1);
        System.arraycopy(slideWidth, index + 1, slideWidth, index, slides - index - 1);
        slides--;
        slideLines[slides] = null;
    }
}
