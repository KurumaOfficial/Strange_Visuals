package dev.kuruma.hooks;

import dev.kuruma.api.Kuruma;
import dev.kuruma.core.KurumaCore;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Fabric client hooks that are not expressible as a narrow mixin.
 *
 * <p>The HUD bridge is registered at the end of the vanilla HUD layer list. The actual element
 * renderer lives in core so optional feature modules can register HUD elements without depending on
 * Fabric API internals.</p>
 */
public final class KurumaHooks implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hooks");
    private static final Identifier HUD_LAYER = Kuruma.id("hud");

    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(
            HUD_LAYER,
            (graphics, deltaTracker) -> KurumaCore.renderHud(
                graphics,
                deltaTracker.getGameTimeDeltaPartialTick(false)
            )
        );
        LOGGER.info("Kuruma HUD bridge registered as {}", HUD_LAYER);
        FriendCommand.register();
        ClientUserCommand.register();
        LOGGER.info("Kuruma friend and client-user commands registered");
    }
}
