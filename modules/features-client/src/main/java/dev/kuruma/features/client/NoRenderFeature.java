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
import dev.kuruma.api.setting.Setting;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * No render: hides the flames of a burning player or lowers and fades them, and hides other vanilla
 * overlays and effects.
 *
 * <p>The fire part is the SOUP reference's {@code NoFire}: {@code hidefire} (off), otherwise a
 * vertical offset of -0.5 to 0 (default -0.2) and an opacity of 0 to 1 (default 0.5), through the
 * {@link OverrideSlots#FIRE_OVERLAY} slot. The rest is Strange Visuals' "Без рендера", with its
 * defaults: the block overlay, the hurt tilt, the pumpkin view and the portal swirl hidden, the
 * scoreboard kept; through the {@link OverrideSlots#HIDDEN_OVERLAYS} slot. (Strange's fire and block
 * overlay switches never took effect - their names were compared in a broken encoding; here they
 * do.) Linken's {@code NoRender} adds the world's particles, worn armour and the dimming behind
 * container screens, off by default here so saved settings look as before. The feature keeps its
 * id {@code nofire} so saved settings stay.
 */
public final class NoRenderFeature extends Feature {

    public enum Variant { CUSTOM, SYSTEM }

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

    private final GroupSetting system = settings().when(() -> !custom()).group("system");
    private final BooleanSetting systemFire = settings().in(system).bool("systemfire", true);
    private final BooleanSetting systemScoreboard = settings().in(system).bool("systemscoreboard", true);
    private final BooleanSetting systemHurt = settings().in(system).bool("systemhurt", true);
    private final BooleanSetting cleanHud = settings().in(system).bool("systemcleanhud", false);
    private final Map<OverlayEffect, BooleanSetting> systemEffects = new EnumMap<>(OverlayEffect.class);
    private final List<Setting<?>> watched = settings().list();
    private final Consumer<Object> applyListener = value -> apply();
    private Overrides overrides;

    public NoRenderFeature() {
        super("nofire", FeatureCategory.HUD);
        systemEffect(OverlayEffect.WALK_BOB, "systemwalkbob", true);
        systemEffect(OverlayEffect.NAUSEA, "systemnausea", true);
        systemEffect(OverlayEffect.ATTACK_INDICATOR, "systemattackindicator", true);
        systemEffect(OverlayEffect.STATUS_EFFECTS, "systemeffects", true);
        systemEffect(OverlayEffect.BOSS_BARS, "systembossbars", true);
        systemEffect(OverlayEffect.AIR_BUBBLES, "systembubbles", true);
        systemEffect(OverlayEffect.PLAYER_GLOW, "systemplayerglow", false);
        systemEffect(OverlayEffect.PRECIPITATION, "systemprecipitation", false);
        systemEffect(OverlayEffect.VIGNETTE, "systemvignette", false);
    }

    private void systemEffect(OverlayEffect effect, String id, boolean defaultValue) {
        systemEffects.put(effect, settings().in(system).bool(id, defaultValue));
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
        if (custom()) {
            overrides.set(OverrideSlots.FIRE_OVERLAY, new FireValue(hide.get(), offsetY.get(), alpha.get()));
            overrides.set(OverrideSlots.HIDDEN_OVERLAYS, new HiddenOverlays(blockOverlay.get(), hurtTilt.get(), pumpkin.get(),
                portal.get(), scoreboard.get(), effects));
        } else {
            if (systemScoreboard.get()) {
                effects.add(OverlayEffect.SCOREBOARD);
            }
            if (cleanHud.get()) {
                effects.add(OverlayEffect.HOTBAR_SLOTS);
                effects.add(OverlayEffect.INACTIVE_CHAT);
            }
            systemEffects.forEach((effect, setting) -> {
                if (setting.get()) {
                    effects.add(effect);
                }
            });
            overrides.set(OverrideSlots.FIRE_OVERLAY, new FireValue(systemFire.get(), 0f, 1f));
            overrides.set(OverrideSlots.HIDDEN_OVERLAYS, new HiddenOverlays(false, systemHurt.get(), false, false,
                systemScoreboard.get(), effects));
        }
    }
}
