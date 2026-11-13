package dev.kuruma.devtools;

import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.hud.HudRenderService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.core.KurumaCore;
import dev.kuruma.devtools.debug.DebugCommandExecutor;
import dev.kuruma.devtools.debug.DebugFrameLogger;
import dev.kuruma.devtools.debug.DebugLogBuffer;
import dev.kuruma.devtools.debug.DebugServer;
import dev.kuruma.devtools.debug.FrustumProbe;
import dev.kuruma.devtools.hud.HudSmokeElement;
import dev.kuruma.render.KurumaRender;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Development-only diagnostics.
 *
 * <p>The opt-in smoke overlay draws Kuruma GUI pipeline rectangles using the live
 * {@link ThemeService} palette on every screen when {@code -Dkuruma.devtools.renderSmoke=true} is
 * set. It is off by default so feature goldens do not inherit the debug chrome. This module is
 * excluded from the default bundle.</p>
 */
public final class KurumaDevTools implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/devtools");
    private static final Identifier RENDER_SMOKE = Identifier.fromNamespaceAndPath(
        "kuruma_devtools",
        "render_smoke"
    );
    private static final String OPEN_MENU_PROPERTY = "kuruma.devtools.openMenu";
    private static final String HUD_SMOKE_PROPERTY = "kuruma.devtools.hudSmoke";
    private static final String RENDER_SMOKE_PROPERTY = "kuruma.devtools.renderSmoke";
    private static boolean menuOpened;
    private static boolean debugApiStarted;
    private static boolean debugApiFailed;
    private static boolean hudSmokeRegistered;
    private static boolean hudSmokeFailed;
    private static DebugServer debugServer;
    private static DebugFrameLogger debugFrameLogger;

    @Override
    public void onInitializeClient() {
        WorldRenderEvents.END_EXTRACTION.register(FrustumProbe::onExtraction);
        boolean debugApiEnabled = Boolean.parseBoolean(System.getProperty("kuruma.debug.api", "true"));
        if (debugApiEnabled) {
            ClientTickEvents.END_CLIENT_TICK.register(client -> startDebugApi());
        }
        if (Boolean.getBoolean(HUD_SMOKE_PROPERTY)) {
            ClientTickEvents.END_CLIENT_TICK.register(client -> startHudSmoke());
        }

        if (Boolean.getBoolean(OPEN_MENU_PROPERTY)) {
            ClientTickEvents.END_CLIENT_TICK.register(client -> {
                if (!menuOpened && client.screen instanceof TitleScreen) {
                    menuOpened = KurumaCore.openMenuScreen();
                }
            });
        }

        if (Boolean.getBoolean(RENDER_SMOKE_PROPERTY)) {
            ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
                ScreenEvents.afterRender(screen).register((renderedScreen, graphics, mouseX, mouseY, tickDelta) -> {
                    ThemeService theme = KurumaCore.service(ThemeService.class);
                    ThemePalette palette = theme.palette();
                    KurumaRender.fill(graphics, 8, 8, 96, 8, theme.primaryClientColor());
                    KurumaRender.roundedRect(graphics, 8, 22, 96, 16, 4, 0.5f, palette.mainGuiColor());
                    KurumaRender.fill(graphics, 8, 44, 96, 4, palette.textColor());
                    KurumaRender.arc(
                        graphics,
                        112,
                        8,
                        40,
                        40,
                        0.55f,
                        0.15f,
                        270.0f,
                        theme.primaryClientColor(),
                        palette.textColor()
                    );
                    KurumaRender.text(graphics, "Kuruma / Курума", 8, 54, palette.textColor(), 14);
                    KurumaRender.text(graphics, palette.name(), 8, 68, palette.descriptionColor(), 12);
                });
                LOGGER.info("Kuruma render smoke overlay registered for {}", RENDER_SMOKE);
            });
        }
    }

    private static void startHudSmoke() {
        if (hudSmokeRegistered || hudSmokeFailed) {
            return;
        }
        HudRenderService hud;
        HudPositionService positions;
        ThemeService theme;
        try {
            hud = KurumaCore.service(HudRenderService.class);
            positions = KurumaCore.service(HudPositionService.class);
            theme = KurumaCore.service(ThemeService.class);
        } catch (IllegalStateException exception) {
            LOGGER.debug("Kuruma HUD smoke waits for core initialization", exception);
            return;
        }

        try {
            hud.register(new HudSmokeElement(theme, positions));
            hudSmokeRegistered = true;
            LOGGER.info("Kuruma HUD smoke element registered");
        } catch (RuntimeException exception) {
            hudSmokeFailed = true;
            LOGGER.error("Kuruma HUD smoke element failed to register", exception);
        }
    }

    private static void startDebugApi() {
        if (debugApiStarted || debugApiFailed) {
            return;
        }
        FeatureCatalog catalog;
        FeatureBindings bindings;
        ThemeService theme;
        try {
            catalog = KurumaCore.service(FeatureCatalog.class);
            bindings = KurumaCore.service(FeatureBindings.class);
            theme = KurumaCore.service(ThemeService.class);
        } catch (IllegalStateException exception) {
            LOGGER.debug("Kuruma debug API waits for core initialization", exception);
            return;
        }

        try {
            DebugLogBuffer logs = new DebugLogBuffer();
            DebugFrameLogger frameLogger = new DebugFrameLogger(logs);
            frameLogger.start();
            debugFrameLogger = frameLogger;
            DebugCommandExecutor executor = new DebugCommandExecutor(
                Minecraft.getInstance(),
                catalog,
                bindings,
                theme,
                logs,
                frameLogger
            );
            debugServer = new DebugServer(executor, logs, frameLogger);
            debugServer.start();
            logs.add("api", "Debug API started");
            debugApiStarted = true;
        } catch (RuntimeException exception) {
            debugApiFailed = true;
            LOGGER.error("Kuruma debug API failed to start", exception);
        }
    }

    /**
     * Called once after every rendered frame by the debug mixin.
     */
    public static void onFrame() {
        DebugFrameLogger logger = debugFrameLogger;
        if (logger != null) {
            logger.onFrame();
        }
    }
}
