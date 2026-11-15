package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;

/** The client name in the corner: a panel now, the text once the same path is proven for fonts. */
public final class WatermarkFeature extends Feature {

    private static final int PANEL_COLOR = 0xB4000000;
    private static final int PANEL_WIDTH = 200;
    private static final int PANEL_HEIGHT = 24;

    private final HudElement element = new Element();

    public WatermarkFeature() {
        super("watermark", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return true;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(HudRenderer.class).add(element);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(HudRenderer.class).remove(element);
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "watermark";
        }

        @Override
        public void render(GuiGraphics graphics) {
            KurumaRender.fill(graphics, 4, 4, PANEL_WIDTH, PANEL_HEIGHT, PANEL_COLOR);
        }
    }
}
