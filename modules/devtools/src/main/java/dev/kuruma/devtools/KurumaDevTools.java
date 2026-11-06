package dev.kuruma.devtools;

import dev.kuruma.render.KurumaRender;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Development-only diagnostics.
 *
 * <p>The current smoke overlay draws a Kuruma GUI pipeline rectangle on every screen so the
 * render stack can be verified before any HUD feature exists. This module is excluded from the
 * default bundle.</p>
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
                KurumaRender.fill(graphics, 8, 8, 96, 8, 0xCC00FFFF);
                KurumaRender.roundedRect(graphics, 8, 22, 96, 16, 4, 1.0f, 0xCCFF00FF);
            });
            LOGGER.info("Kuruma render smoke overlay registered for {}", RENDER_SMOKE);
        });
    }
}
