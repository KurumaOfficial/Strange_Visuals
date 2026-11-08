package dev.kuruma.features.hud.cooldowns;

import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.Locale;

/**
 * One animated cooldown row.
 *
 * <p>Keeps the packet cooldown group, the matching inventory stack and cached text/widths. The
 * render loop only eases the 150 ms row animation and submits draws.</p>
 */
final class CoolDownRow {
    static final long ANIMATION_MS = 150L;

    private final Identifier group;
    private final ItemStack stack;
    private final long endMs;
    private String name = "";
    private String duration = "";
    private float nameWidth;
    private float durationWidth;
    private boolean animationInitialized;
    private long animationStartMs;
    private float animationFrom;
    private float animationTo;
    private boolean retired;

    CoolDownRow(Identifier group, ItemStack stack, long endMs) {
        this.group = group;
        this.stack = stack;
        this.endMs = endMs;
    }

    Identifier group() {
        return group;
    }

    ItemStack stack() {
        return stack;
    }

    String name() {
        return name;
    }

    String duration() {
        return duration;
    }

    float nameWidth() {
        return nameWidth;
    }

    float durationWidth() {
        return durationWidth;
    }

    long remainingMs(long nowMs) {
        return Math.max(0L, endMs - nowMs);
    }

    int remainingSeconds(long nowMs) {
        return (int) (remainingMs(nowMs) / 1000L);
    }

    void refresh(long nowMs) {
        name = stack.getHoverName().getString();
        duration = formatDuration(remainingMs(nowMs));
        nameWidth = KurumaFonts.width(name, CoolDownsRenderer.FONT_SIZE, KurumaFontFamily.INTER);
        durationWidth = KurumaFonts.width(
            duration,
            CoolDownsRenderer.FONT_SIZE,
            KurumaFontFamily.INTER
        );
    }

    void retire(long nowMs) {
        retired = true;
        target(false, nowMs);
    }

    boolean retired() {
        return retired;
    }

    void target(boolean visible, long nowMs) {
        float next = visible ? 1.0f : 0.0f;
        if (!animationInitialized) {
            animationInitialized = true;
            animationFrom = 0.0f;
            animationTo = next;
            animationStartMs = nowMs;
            return;
        }
        if (next != animationTo) {
            animationFrom = value(nowMs);
            animationTo = next;
            animationStartMs = nowMs;
        }
    }

    float value(long nowMs) {
        if (!animationInitialized) {
            return 0.0f;
        }
        float progress = (nowMs - animationStartMs) / (float) ANIMATION_MS;
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        float eased = 1.0f - (clamped - 1.0f) * (clamped - 1.0f);
        return animationFrom + (animationTo - animationFrom) * eased;
    }

    static String formatDuration(long remainingMs) {
        int totalSeconds = (int) (remainingMs / 1000L);
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return minutes + ":" + String.format(Locale.ROOT, "%02d", seconds);
    }
}
