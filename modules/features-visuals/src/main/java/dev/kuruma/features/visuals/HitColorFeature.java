package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.HitColor;
import dev.kuruma.api.client.HurtOverlay;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.Argb;
import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;

/**
 * Changes the model colour of visible living targets hit by the local player.
 *
 * <p>The sixth style's variant (ADR-0100) follows vanilla's hurt flash instead: every living entity
 * flashing red is drawn as a flat silhouette in the client colour or its own, its armor too in the
 * "whole" mode, under vanilla's red hurt overlay.
 */
public final class HitColorFeature extends Feature implements HitColor, HurtOverlay, Attacks.Listener {

    /** The fading tint after one's own hits, or the sixth style's flat silhouette while hurt. */
    public enum Variant { STANDARD, STYLE6, STYLE7 }

    /** What the sixth style flattens: the body and its armor, or the body only. */
    public enum Style6Mode { WHOLE, SKIN }

    private static final int MAX_RECENT_HITS = 8;
    private static final long HOLD_NANOS = 250_000_000L;
    private static final long LIFETIME_NANOS = 850_000_000L;
    private static final double FRAMES_PER_NANOSECOND = 60.0e-9;
    private static final float MINIMUM_TINT = 0.001f;

    private final dev.kuruma.api.setting.EnumSetting<Variant> variant =
        settings().enumValue("variant", Variant.class, Variant.STANDARD);
    private final java.util.function.BooleanSupplier standard = () -> variant.value() == Variant.STANDARD;
    private final ColorSetting color = settings().when(standard).color("color", 0xFF5FDA8B);
    private final IntSetting opacity = settings().when(standard).integer("opacity", 140, 0, 1000);
    private final BooleanSetting colorArmor = settings().when(standard).bool("colorarmor", false);
    private final dev.kuruma.api.setting.GroupSetting style6Group = settings().when(() -> variant.value() == Variant.STYLE6)
        .group("style6");
    private final dev.kuruma.api.setting.EnumSetting<Style6Mode> style6Mode = settings().in(style6Group)
        .enumValue("style6mode", Style6Mode.class, Style6Mode.WHOLE);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", true);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFF0000);
    // The seventh style (ADR-0434): vanilla's hurt flash recoloured, optionally smoothed.
    private final dev.kuruma.api.setting.GroupSetting style7Group = settings().when(() -> variant.value() == Variant.STYLE7)
        .group("style7");
    private final BooleanSetting style7ClientColor = settings().in(style7Group).bool("style7clientcolor", false);
    private final ColorSetting style7Color = settings().in(style7Group).when(() -> !style7ClientColor.get())
        .color("style7color", 0xFFFF0000);
    private final IntSetting style7Alpha = settings().in(style7Group).integer("style7alpha", 255, 0, 255);
    private final BooleanSetting style7Smooth = settings().in(style7Group).bool("style7smooth", false);
    private final BooleanSetting style7Armor = settings().in(style7Group).bool("style7armor", true);
    private final Int2FloatOpenHashMap hurtProgress = new Int2FloatOpenHashMap();
    private final Int2LongOpenHashMap hurtUpdated = new Int2LongOpenHashMap();
    private Overrides overrides;
    private final Flash silhouette = new Silhouette();
    private dev.kuruma.api.client.ClientTheme theme;
    private final TargetFlash[] hits = new TargetFlash[MAX_RECENT_HITS];
    private int hitCount;
    private ClientLevel level;
    private Attacks attacks;

    public HitColorFeature() {
        super("hitcolor", FeatureCategory.VISUALS);
        variant.addListener(ignored -> syncOverlay());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(dev.kuruma.api.client.ClientTheme.class);
        attacks = services.require(Attacks.class);
        attacks.addListener(this);
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.HIT_COLOR, this);
        syncOverlay();
    }

    private void syncOverlay() {
        if (overrides == null) {
            return;
        }
        if (variant.value() == Variant.STYLE7) {
            overrides.set(OverrideSlots.HURT_OVERLAY, this);
        } else {
            overrides.clear(OverrideSlots.HURT_OVERLAY);
            hurtProgress.clear();
            hurtUpdated.clear();
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.HIT_COLOR);
        services.require(Overrides.class).clear(OverrideSlots.HURT_OVERLAY);
        overrides = null;
        hurtProgress.clear();
        hurtUpdated.clear();
        if (attacks != null) {
            attacks.removeListener(this);
        }
        attacks = null;
        clear();
    }

    @Override
    public void landed(Attacks.Hit hit) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        LivingEntity target = hit.target();
        if (player == null || target == player || target.level() != minecraft.level || target.isRemoved()
            || target.isSpectator() || target.isInvisible() || target.isInvisibleTo(player) || !player.hasLineOfSight(target)) {
            return;
        }
        if (level != minecraft.level) {
            clear();
            level = minecraft.level;
        }

        long now = System.nanoTime();
        int oldest = 0;
        for (int i = 0; i < hitCount; i++) {
            TargetFlash flash = hits[i];
            if (flash.target == target) {
                flash.born = now;
                return;
            }
            if (now - flash.born > now - hits[oldest].born) {
                oldest = i;
            }
        }
        if (hitCount == hits.length) {
            hits[oldest].active = false;
        } else {
            oldest = hitCount++;
        }
        hits[oldest] = new TargetFlash(target, now);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!hurtProgress.isEmpty() && minecraft.player != null && minecraft.player.tickCount % 20 == 0) {
            var iterator = hurtProgress.keySet().iterator();
            while (iterator.hasNext()) {
                int id = iterator.nextInt();
                if (minecraft.level == null || minecraft.level.getEntity(id) == null) {
                    iterator.remove();
                    hurtUpdated.remove(id);
                }
            }
        }
        if (level == null) {
            return;
        }
        if (level != minecraft.level || minecraft.player == null) {
            clear();
            return;
        }
        long now = System.nanoTime();
        for (int i = hitCount - 1; i >= 0; i--) {
            TargetFlash flash = hits[i];
            if (now - flash.born >= LIFETIME_NANOS || flash.target.isRemoved()) {
                remove(i);
            }
        }
        if (hitCount == 0) {
            level = null;
        }
    }

    private void clear() {
        while (hitCount != 0) {
            remove(hitCount - 1);
        }
        level = null;
    }

    private void remove(int index) {
        hits[index].active = false;
        hits[index] = hits[--hitCount];
        hits[hitCount] = null;
    }

    /** The flash: the colour (the client's or a chosen one) with the strength as its alpha. */
    @Override
    public int color() {
        int rgb = style7ClientColor.get() && theme != null ? theme.accent() : style7Color.get();
        return style7Alpha.get() << 24 | rgb & 0xFFFFFF;
    }

    @Override
    public boolean smooth() {
        return style7Smooth.get();
    }

    @Override
    public boolean armor() {
        return style7Armor.get();
    }

    /** Rising 15 a second towards 1 while the entity is hurt and falling 8 a second towards 0 after, as the reference. */
    @Override
    public float progress(LivingEntity entity) {
        int id = entity.getId();
        float was = hurtProgress.get(id);
        boolean hurt = hurtFlash(entity.hurtTime, entity.deathTime);
        if (was == 0.0f && !hurt) {
            return 0.0f;
        }
        long now = System.currentTimeMillis();
        long before = hurtUpdated.getOrDefault(id, now);
        hurtUpdated.put(id, now);
        float next = hurtStep(was, hurt, (now - before) / 1000.0f);
        if (next <= MINIMUM_TINT && !hurt) {
            hurtProgress.remove(id);
            hurtUpdated.remove(id);
            return 0.0f;
        }
        hurtProgress.put(id, next);
        return next;
    }

    /** One step of the smoothed flash after {@code seconds}: it eases towards 1 when hurt and 0 when not, quicker on the way in. */
    static float hurtStep(float was, boolean hurt, float seconds) {
        float target = hurt ? 1.0f : 0.0f;
        float speed = target > was ? 15.0f : 8.0f;
        float k = Math.clamp(Math.max(seconds, 0.0f) * speed, 0.0f, 1.0f);
        return Math.clamp(was + (target - was) * k, 0.0f, 1.0f);
    }

    @Override
    public Flash forEntity(LivingEntity entity) {
        if (variant.value() == Variant.STYLE7) {
            return null;
        }
        if (variant.value() == Variant.STYLE6) {
            return hurtFlash(entity.hurtTime, entity.deathTime) ? silhouette : null;
        }
        if (hitCount == 0 || entity.level() != level) {
            return null;
        }
        for (int i = 0; i < hitCount; i++) {
            TargetFlash flash = hits[i];
            if (flash.target == entity) {
                return flash.factor(color.get()) > MINIMUM_TINT ? flash : null;
            }
        }
        return null;
    }

    /** Vanilla's red hurt overlay: while the hurt timer runs or the entity is dying. */
    static boolean hurtFlash(int hurtTime, int deathTime) {
        return hurtTime > 0 || deathTime > 0;
    }

    /** The sixth style's silhouette colour: the chosen RGB, fully opaque. */
    static int silhouetteColor(int rgb) {
        return 0xFF000000 | rgb & 0xFFFFFF;
    }

    /** Reference rise and decay per 60 Hz sample, evaluated at the elapsed on-screen time. */
    static float strength(long age) {
        if (age < 0 || age >= LIFETIME_NANOS) {
            return 0.0f;
        }
        if (age <= HOLD_NANOS) {
            return (float) (1.0 - Math.pow(0.15, 1.0 + age * FRAMES_PER_NANOSECOND));
        }
        return (float) Math.pow(0.82, (age - HOLD_NANOS) * FRAMES_PER_NANOSECOND);
    }

    static float factor(long age, int selected, int opacity) {
        int alpha = selected >>> 24;
        return alpha == 0 || opacity == 0 ? 0.0f : (alpha / 255.0f) * Math.min(1.0f, opacity / 255.0f) * strength(age);
    }

    static int tint(int original, int selected, float amount) {
        if (original >>> 24 == 0 || amount <= MINIMUM_TINT) {
            return original;
        }
        int colorWithOriginalAlpha = original & 0xFF000000 | selected & 0xFFFFFF;
        return Argb.mix(original, colorWithOriginalAlpha, amount);
    }

    private final class Silhouette implements Flash {

        private int color() {
            return silhouetteColor(style6ClientColor.get() && theme != null ? theme.accent() : style6Color.get());
        }

        @Override
        public int tint(int argb) {
            return color();
        }

        @Override
        public int tintArmor(int argb) {
            return style6Mode.value() == Style6Mode.WHOLE ? color() : argb;
        }

        @Override
        public boolean solid() {
            return true;
        }
    }

    private final class TargetFlash implements Flash {

        final LivingEntity target;
        long born;
        boolean active = true;

        TargetFlash(LivingEntity target, long born) {
            this.target = target;
            this.born = born;
        }

        float factor(int selected) {
            return active && !target.isRemoved()
                ? HitColorFeature.factor(System.nanoTime() - born, selected, opacity.get()) : 0.0f;
        }

        @Override
        public int tint(int argb) {
            int selected = color.get();
            return HitColorFeature.tint(argb, selected, factor(selected));
        }

        @Override
        public int tintArmor(int argb) {
            return colorArmor.get() ? tint(argb) : argb;
        }
    }
}
