package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

/**
 * The entity under the crosshair: its name and health.
 *
 * <p>Rebuilt four times a second. Only living entities are shown; the row list is prepared and the
 * frame just draws it, so nothing is allocated per frame.
 */
public final class TargetHudFeature extends Feature {

    private static final int REBUILD_TICKS = 5;
    private static final int PANEL_X = 10;
    private static final int PANEL_Y = 40;

    private final BooleanSetting background = settings().bool("showbackground", true);
    private final BooleanSetting showHealth = settings().bool("showhealth", true);
    private final HudElement element = new Element();
    private final List<String> rows = new ArrayList<>();
    private int sinceRebuild = REBUILD_TICKS;

    public TargetHudFeature() {
        super("targethud", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(HudRenderer.class).add(element);
        sinceRebuild = REBUILD_TICKS;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(HudRenderer.class).remove(element);
        rows.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (++sinceRebuild >= REBUILD_TICKS) {
            sinceRebuild = 0;
            rebuild();
        }
    }

    private void rebuild() {
        rows.clear();
        Entity target = Minecraft.getInstance().crosshairPickEntity;
        if (!(target instanceof LivingEntity living) || living == Minecraft.getInstance().player) {
            return;
        }
        rows.add(living.getDisplayName().getString());
        if (showHealth.get()) {
            rows.add(health(living.getHealth()) + " / " + health(living.getMaxHealth()));
        }
    }

    /** One decimal is enough for a health bar and keeps the row short. Package-private for the test. */
    static String health(float value) {
        int rounded = Math.round(value * 10.0f);
        return rounded / 10 + "." + Math.abs(rounded % 10);
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "targethud";
        }

        @Override
        public void render(GuiGraphics graphics) {
            LabelPanel.draw(graphics, rows, PANEL_X, PANEL_Y, background.get());
        }
    }
}
