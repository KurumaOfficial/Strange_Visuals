package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The client's own crosshair.
 *
 * <p>While the feature is on, the vanilla crosshair is hidden and this element draws a cross with a
 * gap in the middle: two flat quads, no textures, no shader work. The gap and the arm length are
 * settings, so the shape is adjusted where the user can see it.
 */
public final class CrosshairFeature extends Feature {

    private final IntSetting gap = settings().integer("gap", 3, 0, 12);
    private final IntSetting length = settings().integer("length", 5, 1, 16);
    private final ColorSetting color = settings().color("color", 0xFFFFFFFF);
    private final HudElement element = new Element();
    private VanillaHud vanillaHud;

    public CrosshairFeature() {
        super("crosshair", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        vanillaHud = services.require(VanillaHud.class);
        vanillaHud.hide(VanillaHudElement.CROSSHAIR);
        services.require(HudRenderer.class).add(element);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(HudRenderer.class).remove(element);
        if (vanillaHud != null) {
            vanillaHud.show(VanillaHudElement.CROSSHAIR);
            vanillaHud = null;
        }
    }

    /** Two quads with a gap; the arm length and the gap are mirrored on both axes. */
    private final class Element implements HudElement {

        @Override
        public String id() {
            return "crosshair";
        }

        @Override
        public void render(GuiGraphics graphics) {
            int centreX = graphics.guiWidth() / 2;
            int centreY = graphics.guiHeight() / 2;
            int armLength = length.get();
            int armGap = gap.get();
            int argb = color.get();
            KurumaRender.fill(graphics, centreX - armGap - armLength, centreY, armLength, 1, argb);
            KurumaRender.fill(graphics, centreX + armGap + 1, centreY, armLength, 1, argb);
            KurumaRender.fill(graphics, centreX, centreY - armGap - armLength, 1, armLength, argb);
            KurumaRender.fill(graphics, centreX, centreY + armGap + 1, 1, armLength, argb);
        }
    }
}
