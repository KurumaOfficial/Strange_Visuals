package dev.kuruma.devtools;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.core.KurumaCore;
import dev.kuruma.render.KurumaRender;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Development-only diagnostics.
 *
 * <p>The current smoke overlay draws Kuruma GUI pipeline rectangles using the live
 * {@link ThemeService} palette on every screen. This module is excluded from the default bundle.</p>
 */
public final class KurumaDevTools implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/devtools");
    private static final Identifier RENDER_SMOKE = Identifier.fromNamespaceAndPath(
        "kuruma_devtools",
        "render_smoke"
    );

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            ScreenEvents.afterRender(screen).register((renderedScreen, graphics, mouseX, mouseY, tickDelta) -> {
                ThemeService theme = KurumaCore.service(ThemeService.class);
                ThemePalette palette = theme.palette();
                KurumaRender.fill(graphics, 8, 8, 96, 8, theme.clientColors()[0]);
                KurumaRender.roundedRect(graphics, 8, 22, 96, 16, 4, 1.0f, palette.mainGuiColor());
                KurumaRender.fill(graphics, 8, 44, 96, 4, palette.textColor());
                KurumaRender.text(graphics, "Kuruma / Курума", 8, 54, palette.textColor(), 14);
                KurumaRender.text(graphics, palette.name(), 8, 68, palette.descriptionColor(), 12);
            });
            LOGGER.info("Kuruma render smoke overlay registered for {}", RENDER_SMOKE);
        });
    }
}
