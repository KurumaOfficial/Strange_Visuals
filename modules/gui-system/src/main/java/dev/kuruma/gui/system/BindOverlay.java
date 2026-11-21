package dev.kuruma.gui.system;

import dev.kuruma.api.anim.SystemCurves;
import dev.kuruma.render.SystemLook;

/**
 * The reference's bind overlay over a card: a glass veil over the whole card (corners of 12) fades
 * in over 0.2 s, ease-out cubic, with the prompt on a flat dark bar 20 high (corners of 4,
 * {@code 0x141418}); once a key is pressed the bar gives way to the key's name on a bar just wider
 * than it, centred on the card, for a second; then the veil fades out over 0.2 s. Escape fades it out
 * without binding.
 *
 * <p>Two faults of the reference are left out: its veil passes a brightness and a corner smoothness
 * of zero to the glass shader (a black veil and a division by zero), so the veil takes the shader's
 * own defaults, 1 and 4 ({@link SystemLook#veil}); and its module-bind prompt bar is 177 wide, narrower
 * than its own 13-unit prompt (about 200), with the text 5 units right of the bar's centre. The
 * reference's action-key bind draws the same prompt corrected, on a bar 213 wide centred on the card
 * with the text centred on it; that is the bar here, widened further when a translation needs it.
 * Input is no longer taken while the veil fades out.
 */
final class BindOverlay {

    private static final float FADE_SECONDS = 0.2f;
    private static final float SHOWN_SECONDS = 1.0f;
    private static final int BAR = 0x141418;
    /** The prompt bar's width in the reference's own corrected copy of this overlay (its action-key bind). */
    private static final float PROMPT_WIDTH = 213;
    /** Room either side of a prompt wider than {@link #PROMPT_WIDTH}, as a translation may be. */
    private static final float PROMPT_PADDING = 8;

    private enum Phase { HIDDEN, OPENING, OPEN, CLOSING }

    private Phase phase = Phase.HIDDEN;
    /** Seconds into the current fade. */
    private float time;
    /** How far the veil is in, 0..1, eased. */
    private float shown;
    /** The key's name once bound, else null while the prompt shows. */
    private String key;
    /** Seconds the bound key has shown, counted once the veil is in. */
    private float keySeconds;

    /** Whether a key press now binds. */
    boolean waiting() {
        return key == null && (phase == Phase.OPENING || phase == Phase.OPEN);
    }

    void open() {
        phase = Phase.OPENING;
        time = 0;
        key = null;
        keySeconds = 0;
    }

    void bound(String name) {
        key = name;
        keySeconds = 0;
    }

    void close() {
        if (phase != Phase.HIDDEN && phase != Phase.CLOSING) {
            phase = Phase.CLOSING;
            time = 0;
        }
    }

    void reset() {
        phase = Phase.HIDDEN;
        shown = 0;
        key = null;
    }

    private void step(float seconds) {
        switch (phase) {
            case OPENING -> {
                time += seconds;
                float f = Math.min(time / FADE_SECONDS, 1);
                shown = SystemCurves.easeOutCubic(f);
                if (f >= 1) {
                    phase = Phase.OPEN;
                    shown = 1;
                }
            }
            case OPEN -> {
                if (key != null) {
                    keySeconds += seconds;
                    if (keySeconds >= SHOWN_SECONDS) {
                        close();
                    }
                }
            }
            case CLOSING -> {
                time += seconds;
                float f = Math.min(time / FADE_SECONDS, 1);
                shown = 1 - SystemCurves.easeOutCubic(f);
                if (f >= 1) {
                    reset();
                }
            }
            case HIDDEN -> {
            }
        }
    }

    void draw(Ui ui, float x, float y, float seconds, float alpha, SystemScreen screen) {
        step(seconds);
        float a = shown * alpha;
        if (phase == Phase.HIDDEN || a < 0.01f) {
            return;
        }
        SystemLook.veil(ui.graphics, x, y, Card.WIDTH, Card.HEIGHT, 12, a);
        if (key == null) {
            String prompt = screen.lang("gui.system.bind.prompt");
            float textWidth = Ui.width(Controls.LABEL_SIZE, prompt);
            float barWidth = Math.max(PROMPT_WIDTH, textWidth + 2 * PROMPT_PADDING);
            float barX = x + (Card.WIDTH - barWidth) / 2;
            float barY = y + 91;
            ui.fill(barX, barY, barWidth, 20, 4, 0xFF000000 | BAR, a);
            ui.text(Controls.LABEL_SIZE, prompt, barX + (barWidth - textWidth) / 2, barY + 3.5f, Ui.WHITE, a);
        } else {
            float width = Ui.width(Controls.LABEL_SIZE, key) + 8;
            float barX = x + (Card.WIDTH - width) / 2;
            float barY = y + (Card.HEIGHT - 21) / 2;
            ui.fill(barX, barY, width, 21, 4, 0xFF000000 | BAR, a);
            ui.text(Controls.LABEL_SIZE, key, barX + 4, barY + 4, Ui.WHITE, a);
        }
    }
}
