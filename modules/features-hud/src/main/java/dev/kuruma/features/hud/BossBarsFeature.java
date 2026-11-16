package dev.kuruma.features.hud;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.BossBarsView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;

/** The reference's BossBars: the server's boss bars, drawn in place of vanilla's. */
public final class BossBarsFeature extends Feature implements BossBarsView {

    private final List<LerpingBossEvent> bars = new ArrayList<>();

    public BossBarsFeature() {
        super("bossbars", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Hud.class).show(HudElements.BOSS_BARS, this);
        services.require(VanillaHud.class).hide(VanillaHudElement.BOSS_BARS);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.BOSS_BARS);
        services.require(VanillaHud.class).show(VanillaHudElement.BOSS_BARS);
        bars.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        bars.clear();
        bars.addAll(Minecraft.getInstance().gui.getBossOverlay().events.values());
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
}
