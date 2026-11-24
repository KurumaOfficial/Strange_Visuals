package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.api.client.OverrideSlots.HiddenOverlays;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/**
 * No render: hides the flames of a burning player or lowers and fades them, and hides other vanilla
 * overlays and effects.
 *
 * <p>The fire part is the style 1 reference's {@code NoFire}: {@code hidefire} (off), otherwise a
 * vertical offset of -0.5 to 0 (default -0.2) and an opacity of 0 to 1 (default 0.5), through the
 * {@link OverrideSlots#FIRE_OVERLAY} slot. The rest is style 2's "Без рендера", with its
 * defaults: the block overlay, the hurt tilt, the pumpkin view and the portal swirl hidden, the
 * scoreboard kept; through the {@link OverrideSlots#HIDDEN_OVERLAYS} slot. (style 2's fire and block
 * overlay switches never took effect - their names were compared in a broken encoding; here they
 * do.) style 5's {@code NoRender} adds the world's particles, worn armour and the dimming behind
 * container screens, off by default here so saved settings look as before. The feature keeps its
 * id {@code nofire} so saved settings stay. The sixth style's Render Tweaks (ADR-0100) choose from
 * nine at once: weather, hurt shake, fire, totem, scoreboard, boss bar, withered hearts, underwater
 * bubbles and player glow.
 */
public final class NoRenderFeature extends Feature {

    public enum Variant { CUSTOM, STYLE4, STYLE6 }

    /** The sixth style's Render Tweaks, in its order. */
    public enum Tweak { WEATHER, HURT_SHAKE, FIRE, TOTEM, SCOREBOARD, BOSS_BAR, WITHER_HEARTS, BUBBLES, PLAYER_GLOW }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.CUSTOM);
    private final BooleanSetting hide = settings().when(this::custom).bool("hidefire", false);
    private final FloatSetting offsetY = settings().when(() -> custom() && !hide.get()).floating("yoffset", -0.2f, -0.5f, 0.0f);
    private final FloatSetting alpha = settings().when(() -> custom() && !hide.get()).floating("firealpha", 0.5f, 0.0f, 1.0f);
    private final BooleanSetting blockOverlay = settings().when(this::custom).bool("blockoverlay", true);
    private final BooleanSetting hurtTilt = settings().when(this::custom).bool("hurttilt", true);
    private final BooleanSetting pumpkin = settings().when(this::custom).bool("pumpkin", true);
    private final BooleanSetting portal = settings().when(this::custom).bool("portal", true);
    private final BooleanSetting scoreboard = settings().when(this::custom).bool("scoreboard", false);
    private final BooleanSetting hideTotemAnimation = settings().bool("hidetotemanimation", false);
    private final BooleanSetting particles = settings().bool("particles", false);
    private final BooleanSetting armor = settings().bool("armor", false);
    private final BooleanSetting containerBackground = settings().bool("containerbackground", false);
    private final BooleanSetting waterOverlay = settings().bool("wateroverlay", false);
    private final BooleanSetting fluidFog = settings().bool("fluidfog", false);

    private final MultiSelectSetting<Tweak> tweaks = settings().when(() -> variant.value() == Variant.STYLE6)
        .multiSelect("style6tweaks", Tweak.class, List.of(Tweak.values()), List.of(Tweak.WEATHER, Tweak.HURT_SHAKE, Tweak.FIRE,
            Tweak.TOTEM, Tweak.WITHER_HEARTS, Tweak.BUBBLES, Tweak.PLAYER_GLOW));
    private final GroupSetting style4 = settings().when(() -> variant.value() == Variant.STYLE4).group("style4");
    private final BooleanSetting style4Fire = settings().in(style4).bool("style4fire", true);
    private final BooleanSetting style4Scoreboard = settings().in(style4).bool("style4scoreboard", true);
    private final BooleanSetting style4Hurt = settings().in(style4).bool("style4hurt", true);
    private final BooleanSetting cleanHud = settings().in(style4).bool("style4cleanhud", false);
    private final Map<OverlayEffect, BooleanSetting> style4Effects = new EnumMap<>(OverlayEffect.class);
    private final List<Setting<?>> watched = settings().list();
    private final Consumer<Object> applyListener = value -> apply();
    private Overrides overrides;

    public NoRenderFeature() {
        super("nofire", FeatureCategory.HUD);
        style4Effect(OverlayEffect.WALK_BOB, "style4walkbob", true);
        style4Effect(OverlayEffect.NAUSEA, "style4nausea", true);
        style4Effect(OverlayEffect.ATTACK_INDICATOR, "style4attackindicator", true);
        style4Effect(OverlayEffect.STATUS_EFFECTS, "style4effects", true);
        style4Effect(OverlayEffect.BOSS_BARS, "style4bossbars", true);
        style4Effect(OverlayEffect.AIR_BUBBLES, "style4bubbles", true);
        style4Effect(OverlayEffect.PLAYER_GLOW, "style4playerglow", false);
        style4Effect(OverlayEffect.PRECIPITATION, "style4precipitation", false);
        style4Effect(OverlayEffect.VIGNETTE, "style4vignette", false);
    }

    private void style4Effect(OverlayEffect effect, String id, boolean defaultValue) {
        style4Effects.put(effect, settings().in(style4).bool(id, defaultValue));
    }

    private boolean custom() {
        return variant.value() == Variant.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        watched.forEach(setting -> setting.addListener(applyListener));
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        watched.forEach(setting -> setting.removeListener(applyListener));
        if (overrides != null) {
            overrides.clear(OverrideSlots.FIRE_OVERLAY);
            overrides.clear(OverrideSlots.HIDDEN_OVERLAYS);
        }
        overrides = null;
    }

    /** The overlays the sixth style's tweaks hide, besides the shared ones in {@code effects}. */
    static EnumSet<OverlayEffect> style6Effects(Set<Tweak> chosen, EnumSet<OverlayEffect> effects) {
        if (chosen.contains(Tweak.WEATHER)) {
            effects.add(OverlayEffect.WEATHER);
        }
        if (chosen.contains(Tweak.TOTEM)) {
            effects.add(OverlayEffect.TOTEM_ACTIVATION);
        }
        if (chosen.contains(Tweak.SCOREBOARD)) {
            effects.add(OverlayEffect.SCOREBOARD);
        }
        if (chosen.contains(Tweak.BOSS_BAR)) {
            effects.add(OverlayEffect.BOSS_BARS);
        }
        if (chosen.contains(Tweak.WITHER_HEARTS)) {
            effects.add(OverlayEffect.WITHER_HEARTS);
        }
        if (chosen.contains(Tweak.BUBBLES)) {
            effects.add(OverlayEffect.UNDERWATER_PARTICLES);
        }
        if (chosen.contains(Tweak.PLAYER_GLOW)) {
            effects.add(OverlayEffect.PLAYER_GLOW);
        }
        return effects;
    }

    private void style6(EnumSet<OverlayEffect> effects) {
        Set<Tweak> chosen = EnumSet.noneOf(Tweak.class);
        chosen.addAll(tweaks.value().selected());
        style6Effects(chosen, effects);
        overrides.set(OverrideSlots.FIRE_OVERLAY, new FireValue(chosen.contains(Tweak.FIRE), 0f, 1f));
        overrides.set(OverrideSlots.HIDDEN_OVERLAYS, new HiddenOverlays(false, chosen.contains(Tweak.HURT_SHAKE), false, false,
            chosen.contains(Tweak.SCOREBOARD), effects));
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        EnumSet<OverlayEffect> effects = EnumSet.noneOf(OverlayEffect.class);
        if (hideTotemAnimation.get()) {
            effects.add(OverlayEffect.TOTEM_ACTIVATION);
        }
        if (particles.get()) {
            effects.add(OverlayEffect.PARTICLES);
        }
        if (armor.get()) {
            effects.add(OverlayEffect.ARMOR);
        }
        if (containerBackground.get()) {
            effects.add(OverlayEffect.CONTAINER_BACKGROUND);
        }
        if (waterOverlay.get()) {
            effects.add(OverlayEffect.WATER_OVERLAY);
        }
        if (fluidFog.get()) {
            effects.add(OverlayEffect.FLUID_FOG);
        }
        if (variant.value() == Variant.STYLE6) {
            style6(effects);
            return;
        }
        if (custom()) {
            overrides.set(OverrideSlots.FIRE_OVERLAY, new FireValue(hide.get(), offsetY.get(), alpha.get()));
            overrides.set(OverrideSlots.HIDDEN_OVERLAYS, new HiddenOverlays(blockOverlay.get(), hurtTilt.get(), pumpkin.get(),
                portal.get(), scoreboard.get(), effects));
        } else {
            if (style4Scoreboard.get()) {
                effects.add(OverlayEffect.SCOREBOARD);
            }
            if (cleanHud.get()) {
                effects.add(OverlayEffect.HOTBAR_SLOTS);
                effects.add(OverlayEffect.INACTIVE_CHAT);
            }
            style4Effects.forEach((effect, setting) -> {
                if (setting.get()) {
                    effects.add(effect);
                }
            });
            overrides.set(OverrideSlots.FIRE_OVERLAY, new FireValue(style4Fire.get(), 0f, 1f));
            overrides.set(OverrideSlots.HIDDEN_OVERLAYS, new HiddenOverlays(false, style4Hurt.get(), false, false,
                style4Scoreboard.get(), effects));
        }
    }
}
