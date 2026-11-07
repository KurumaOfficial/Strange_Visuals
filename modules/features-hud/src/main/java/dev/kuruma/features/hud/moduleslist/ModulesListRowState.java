package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.Setting;

import java.util.List;

/**
 * One ModulesList row plus its Soup-compatible animation state.
 *
 * <p>A row is either a feature or the synthetic {@code HUD}/{@code World} category label. Animation
 * output is computed from wall-clock time, matching Soup's {@code LinearAnimation(100 ms)}, while
 * vertical movement is interpolated per client tick with Soup's {@code 0.3} factor.</p>
 */
final class ModulesListRowState {
    static final long ANIMATION_DURATION_MS = 100L;
    private static final float Y_SMOOTHING = 0.3f;

    private final Feature feature;
    private final String categoryLabel;
    private final int settingsCount;

    private String name = "";
    private float nameWidth;
    private boolean animationInitialized;
    private float animationFrom;
    private float animationTarget;
    private long animationStartMs;
    private float currentY;
    private float targetY;

    private ModulesListRowState(Feature feature, String categoryLabel) {
        this.feature = feature;
        this.categoryLabel = categoryLabel;
        this.settingsCount = feature == null ? 0 : countSettings(feature);
    }

    static ModulesListRowState feature(Feature feature) {
        return new ModulesListRowState(feature, null);
    }

    static ModulesListRowState category(String label) {
        return new ModulesListRowState(null, label);
    }

    private static int countSettings(Feature feature) {
        List<Setting<?>> settings = feature.settings();
        return settings == null ? 0 : settings.size();
    }

    Feature feature() {
        return feature;
    }

    String categoryLabel() {
        return categoryLabel;
    }

    boolean isCategory() {
        return feature == null;
    }

    String name() {
        return name;
    }

    void name(String value) {
        name = value;
    }

    float nameWidth() {
        return nameWidth;
    }

    void nameWidth(float value) {
        nameWidth = value;
    }

    int settingsCount() {
        return settingsCount;
    }

    float currentY() {
        return currentY;
    }

    void targetY(float value) {
        targetY = value;
    }

    /**
     * Starts or reverses the 100 ms fade/slide animation.
     *
     * <p>A newly created row always starts fully hidden, so the first frame after enabling the
     * feature fades in instead of flashing every module. Disabling a visible row reverses from its
     * current output, matching Soup's animation replacement.</p>
     *
     * @param visible desired visibility
     * @param nowMs   current wall-clock milliseconds
     */
    void target(boolean visible, long nowMs) {
        float next = visible ? 1.0f : 0.0f;
        if (!animationInitialized) {
            animationInitialized = true;
            animationFrom = 0.0f;
            animationTarget = next;
            animationStartMs = nowMs;
            return;
        }
        if (next != animationTarget) {
            animationFrom = value(nowMs);
            animationTarget = next;
            animationStartMs = nowMs;
        }
    }

    /**
     * Returns the animation output at the supplied time.
     *
     * @param nowMs current wall-clock milliseconds
     * @return output in {@code [0, 1]}
     */
    float value(long nowMs) {
        if (!animationInitialized) {
            return 0.0f;
        }
        long elapsed = nowMs - animationStartMs;
        if (elapsed <= 0L) {
            return animationFrom;
        }
        if (elapsed >= ANIMATION_DURATION_MS) {
            return animationTarget;
        }
        float progress = (float) elapsed / (float) ANIMATION_DURATION_MS;
        return animationFrom + (animationTarget - animationFrom) * progress;
    }

    /**
     * Moves the row one Soup tick toward its target slot.
     */
    void interpolateY() {
        currentY += (targetY - currentY) * Y_SMOOTHING;
    }

    /**
     * Clears animation and position state so a re-enabled feature starts fresh.
     */
    void reset() {
        animationInitialized = false;
        animationFrom = 0.0f;
        animationTarget = 0.0f;
        animationStartMs = 0L;
        currentY = 0.0f;
        targetY = 0.0f;
    }
}
