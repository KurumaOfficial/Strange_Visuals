package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The client name in the corner of the screen.
 *
 * <p>Panel and text go through the render module only; the text uses the shipped Inter atlas at the
 * default GUI size. The first frame reports both draw results once, so a broken path is visible in
 * the log instead of being guessed from a screenshot.
 */
public final class WatermarkFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/watermark");
    private static final String LABEL = "Kuruma";
    private static final int PANEL_COLOR = HudStyle.BACKGROUND;
    private static final int TEXT_COLOR = HudStyle.TEXT;
    private static final int PANEL_X = 10;
    private static final int PANEL_Y = 10;
    private static final int PADDING = 4;

    private final HudElement element = new Element();
    private boolean reported;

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
            int size = KurumaFonts.DEFAULT_SIZE;
            int textWidth = Math.round(KurumaFonts.width(LABEL, size));
            int width = textWidth + PADDING * 2;
            int height = 14;
            boolean panel = KurumaRender.fill(graphics, PANEL_X, PANEL_Y, width, height, PANEL_COLOR);
            boolean text = KurumaRender.text(graphics, LABEL, PANEL_X + PADDING, PANEL_Y + PADDING - 1,
                TEXT_COLOR, size);
            if (!reported) {
                reported = true;
                LOGGER.info("Watermark drawn: panel={}, text={}, width={}, textWidth={}",
                    panel, text, width, textWidth);
            }
        }
    }
}
