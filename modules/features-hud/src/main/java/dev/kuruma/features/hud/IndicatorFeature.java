package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.IndicatorView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/**
 * Timers of a few of the player's own status effects, one line each with a bar of what is left
 * (ADR-0230): the effects that decide a fight - Resistance, Strength, Speed, Fire Resistance,
 * Regeneration and Absorption. Each is a setting. Only the player's own effects are read, which the
 * game's effect icons already show; the bar runs from the longest the effect was seen at to nothing.
 */
public final class IndicatorFeature extends Feature implements IndicatorView {

    private static final int LINES = 6;

    private final BooleanSetting resistance = settings().bool("resistance", true);
    private final BooleanSetting strength = settings().bool("strength", true);
    private final BooleanSetting speed = settings().bool("speed", false);
    private final BooleanSetting fireResistance = settings().bool("fireresistance", false);
    private final BooleanSetting regeneration = settings().bool("regeneration", false);
    private final BooleanSetting absorption = settings().bool("absorption", false);

    private final String[] labels = new String[LINES];
    private final String[] values = new String[LINES];
    private final float[] progress = new float[LINES];
    private final int[] tints = new int[LINES];
    /** The longest duration seen for each effect, so the bar has a start to count from. */
    private final int[] longest = new int[LINES];
    private int size;

    public IndicatorFeature() {
        super("indicator", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Hud.class).show(HudElements.INDICATOR, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.INDICATOR);
        size = 0;
    }

    /** {@code ticks} as {@code m:ss}; the game's own "infinite" length is written as an infinity sign. */
    static String clock(int ticks) {
        if (ticks < 0 || ticks > 1_000_000) {
            return "∞";
        }
        int seconds = (ticks + 19) / 20;
        return String.format(Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60);
    }

    /** The share of an effect left, 0..1; a length of nothing seen yet counts as full. */
    static float share(int ticksLeft, int longestSeen) {
        if (longestSeen <= 0 || ticksLeft < 0 || ticksLeft > 1_000_000) {
            return 1;
        }
        return Math.clamp((float) ticksLeft / longestSeen, 0f, 1f);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            size = 0;
            return;
        }
        int line = 0;
        line = read(player, line, 0, resistance.get(), MobEffects.RESISTANCE);
        line = read(player, line, 1, strength.get(), MobEffects.STRENGTH);
        line = read(player, line, 2, speed.get(), MobEffects.SPEED);
        line = read(player, line, 3, fireResistance.get(), MobEffects.FIRE_RESISTANCE);
        line = read(player, line, 4, regeneration.get(), MobEffects.REGENERATION);
        line = read(player, line, 5, absorption.get(), MobEffects.ABSORPTION);
        size = line;
    }

    /** Writes the effect's line if the player has it; {@code slot} keeps its longest length apart from the others. */
    private int read(net.minecraft.world.entity.LivingEntity player, int line, int slot, boolean wanted,
                     Holder<MobEffect> effect) {
        MobEffectInstance instance = wanted ? player.getEffect(effect) : null;
        if (instance == null) {
            longest[slot] = 0;
            return line;
        }
        int left = instance.getDuration();
        // A reapplied, longer effect restarts the bar.
        longest[slot] = Math.max(longest[slot], left);
        labels[line] = Component.translatable(effect.value().getDescriptionId()).getString()
            + (instance.getAmplifier() > 0 ? " " + (instance.getAmplifier() + 1) : "");
        values[line] = clock(left);
        progress[line] = share(left, longest[slot]);
        tints[line] = effect.value().getColor() | 0xFF000000;
        return line + 1;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public String label(int index) {
        return labels[index];
    }

    @Override
    public String value(int index) {
        return values[index];
    }

    @Override
    public float progress(int index) {
        return progress[index];
    }

    @Override
    public int tint(int index) {
        return tints[index];
    }
}
