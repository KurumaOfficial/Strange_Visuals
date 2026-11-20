package dev.kuruma.features.client;

import dev.kuruma.api.client.PanelTheme;

/**
 * The System style's change of panel theme, blended as the reference blends it.
 *
 * <p>Each new millisecond in which the look is read, the shown colours move towards the theme's by
 * a fraction that grows from 0 to 1 over four seconds along an ease-in-out cubic curve, so a change
 * starts slowly and settles. The reference starts from its own theme ("Стандарт"), so a client
 * whose saved theme is another one blends into it the first time a panel is drawn. While the custom
 * theme is shown, a change of one of its colours starts the blend again.
 */
final class PanelBlend {

    static final long DURATION_MILLIS = 4000;
    private static final float SAME = 0.001f;

    private final float[] shown = PanelTheme.STANDARD.colors();
    private final float[] lastCustom = new float[PanelTheme.SLOTS * 4];
    private ThemeFeature.PanelPreset shownPreset = ThemeFeature.PanelPreset.STANDARD;
    private boolean customSeen;
    private boolean blending;
    private long start;
    private long lastMillis = Long.MIN_VALUE;

    /**
     * Moves the blend on to {@code now} and returns the colours shown, {@link PanelTheme#SLOTS}
     * colours of four components; the array is reused.
     *
     * @param target the colours of the picked theme
     */
    float[] step(long now, ThemeFeature.PanelPreset preset, float[] target) {
        if (now == lastMillis) {
            return shown;
        }
        lastMillis = now;
        if (!blending && preset == shownPreset && preset != ThemeFeature.PanelPreset.CUSTOM) {
            return shown;
        }
        if (preset == ThemeFeature.PanelPreset.CUSTOM) {
            boolean changed = customSeen && shownPreset == ThemeFeature.PanelPreset.CUSTOM && !same(target, lastCustom);
            System.arraycopy(target, 0, lastCustom, 0, target.length);
            customSeen = true;
            if (changed) {
                start = now;
                blending = true;
            }
        }
        if (preset != shownPreset) {
            start = now;
            blending = true;
            shownPreset = preset;
        }
        float fraction = 1.0f;
        if (blending) {
            long elapsed = now - start;
            fraction = easeInOutCubic(Math.min(1.0f, (float) elapsed / DURATION_MILLIS));
            if (elapsed >= DURATION_MILLIS) {
                blending = false;
                fraction = 1.0f;
            }
        }
        for (int i = 0; i < shown.length; i++) {
            shown[i] += (target[i] - shown[i]) * fraction;
        }
        return shown;
    }

    static float easeInOutCubic(float t) {
        return t < 0.5f ? 4.0f * t * t * t : 1.0f - (float) Math.pow(-2.0f * t + 2.0f, 3.0) / 2.0f;
    }

    private static boolean same(float[] a, float[] b) {
        for (int i = 0; i < a.length; i++) {
            if (Math.abs(a[i] - b[i]) > SAME) {
                return false;
            }
        }
        return true;
    }
}
