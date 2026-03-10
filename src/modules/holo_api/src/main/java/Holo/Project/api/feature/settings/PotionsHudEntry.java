/**
 * Snapshot row for Potions HUD rendering.
 *
 * <p>Produced by the feature module during tick and consumed by HUD theme renderers.
 * This keeps animation state outside the renderer while avoiding direct module coupling.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.entity.effect.StatusEffectInstance;
import org.jetbrains.annotations.NotNull;

public record PotionsHudEntry(
    @NotNull StatusEffectInstance effect,
    @NotNull String label,
    @NotNull String durationText,
    int durationTicks,
    float visibility
) {

    /**
     * Builds a render snapshot from the current effect instance.
     *
     * @param effect          live effect instance
     * @param romanNumerals   whether effect level should use Roman numerals
     * @param visibility      animation progress in range 0..1
     * @return immutable snapshot for renderer consumption
     */
    @NotNull
    public static PotionsHudEntry from(
        @NotNull StatusEffectInstance effect,
        boolean romanNumerals,
        float visibility
    ) {
        return new PotionsHudEntry(
            effect,
            buildLabel(effect, romanNumerals),
            formatDuration(effect.getDuration()),
            effect.getDuration(),
            Math.max(0.0f, Math.min(1.0f, visibility))
        );
    }

    @NotNull
    private static String buildLabel(@NotNull StatusEffectInstance effect, boolean romanNumerals) {
        int amplifier = effect.getAmplifier();
        String name = effect.getEffectType().value().getName().getString();
        if (amplifier > 0) {
            String level = romanNumerals ? toRoman(amplifier + 1) : String.valueOf(amplifier + 1);
            return name + " " + level;
        }
        return name;
    }

    @NotNull
    private static String formatDuration(int ticks) {
        if (ticks == -1) {
            return "**:**";
        }
        int minutes = ticks / 1200;
        int seconds = ticks % 1200 / 20;
        return minutes + ":" + (seconds < 10 ? "0" : "") + seconds;
    }

    @NotNull
    private static String toRoman(int value) {
        String[] thousands = {"", "M"};
        String[] hundreds = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
        String[] tens = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
        String[] ones = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        if (value <= 0 || value >= 40) {
            return String.valueOf(value);
        }
        return thousands[value / 1000]
            + hundreds[(value % 1000) / 100]
            + tens[(value % 100) / 10]
            + ones[value % 10];
    }
}
