package dev.kuruma.features.hud.potions;

import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.Locale;

/**
 * One animated Potions row.
 *
 * <p>Text and widths are rebuilt only on client tick, when the effect duration changes. The render
 * loop uses only cached strings and primitive draws.</p>
 */
final class PotionsRow {
    static final long ANIMATION_MS = 150L;
    private static final int FONT_SIZE = 13;

    private final Holder<MobEffect> effect;
    private MobEffectInstance instance;
    private boolean seen;
    private String name = "";
    private String duration = "";
    private float durationWidth;
    private int rowWidth;
    private boolean animationInitialized;
    private long animationStartMs;
    private float animationFrom;
    private float animationTo;

    PotionsRow(Holder<MobEffect> effect, MobEffectInstance instance) {
        this.effect = effect;
        this.instance = instance;
    }

    Holder<MobEffect> effect() {
        return effect;
    }

    MobEffectInstance instance() {
        return instance;
    }

    void instance(MobEffectInstance value) {
        instance = value;
    }

    boolean seen() {
        return seen;
    }

    void seen(boolean value) {
        seen = value;
    }

    String name() {
        return name;
    }

    String duration() {
        return duration;
    }

    float durationWidth() {
        return durationWidth;
    }

    int rowWidth() {
        return rowWidth;
    }

    void refresh(boolean romanNumerals) {
        int amplifier = instance.getAmplifier();
        String level = amplifier <= 0
            ? ""
            : " " + (romanNumerals ? toRoman(amplifier + 1) : Integer.toString(amplifier + 1));
        name = effect.value().getDisplayName().getString() + level;
        duration = formatDuration(instance);
        durationWidth = KurumaFonts.width(duration, FONT_SIZE, KurumaFontFamily.INTER);
        rowWidth = (int) KurumaFonts.width(name + duration, FONT_SIZE, KurumaFontFamily.INTER) + 30;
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

    private static String formatDuration(MobEffectInstance instance) {
        return formatDuration(instance.getDuration(), instance.isInfiniteDuration());
    }

    static String formatDuration(int ticks, boolean infinite) {
        if (infinite) {
            return "**:**";
        }
        int minutes = ticks / 1200;
        if (minutes > 60) {
            return "**:**";
        }
        return minutes + ":" + String.format(Locale.ROOT, "%02d", ticks % 1200 / 20);
    }

    static String toRoman(int value) {
        if (value >= 10) {
            return "X";
        }
        return switch (value) {
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            case 5 -> "V";
            case 6 -> "VI";
            case 7 -> "VII";
            case 8 -> "VIII";
            case 9 -> "IX";
            default -> "";
        };
    }
}
