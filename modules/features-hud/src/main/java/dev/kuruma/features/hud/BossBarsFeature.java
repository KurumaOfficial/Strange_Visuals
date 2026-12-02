package dev.kuruma.features.hud;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.HiddenOverlays;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.BossBarColorMode;
import dev.kuruma.api.hud.BossBarsView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;

/** The reference's BossBars: the server's boss bars, drawn in place of vanilla's. */
public final class BossBarsFeature extends Feature implements BossBarsView {

    private final EnumSetting<BossBarColorMode> colorMode =
        settings().enumValue("colormode", BossBarColorMode.class, BossBarColorMode.STYLE);
    private final List<LerpingBossEvent> bars = new ArrayList<>();
    private Overrides overrides;

    public BossBarsFeature() {
        super("bossbars", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        services.require(Hud.class).show(HudElements.BOSS_BARS, this);
        services.require(VanillaHud.class).hide(VanillaHudElement.BOSS_BARS);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.BOSS_BARS);
        services.require(VanillaHud.class).show(VanillaHudElement.BOSS_BARS);
        bars.clear();
        overrides = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        bars.clear();
        bars.addAll(Minecraft.getInstance().gui.getBossOverlay().events.values());
    }

    @Override
    public boolean hasContent() {
        HiddenOverlays overlay = overrides == null ? null : overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        return !bars.isEmpty() && (overlay == null || !overlay.effects().contains(OverlayEffect.BOSS_BARS));
    }

    @Override
    public int size() {
        return bars.size();
    }

    @Override
    public Component name(int index) {
        return bars.get(index).getName();
    }

    @Override
    public float progress(int index) {
        return bars.get(index).getProgress();
    }

    @Override
    public BossEvent.BossBarColor color(int index) {
        return bars.get(index).getColor();
    }

    @Override
    public BossBarColorMode colorMode() {
        return colorMode.value();
    }
}
