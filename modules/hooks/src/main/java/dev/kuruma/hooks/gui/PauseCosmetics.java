package dev.kuruma.hooks.gui;

import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.start.PausePanelHost;
import net.minecraft.client.Minecraft;

/** Puts the cosmetic panel on a start screen style's pause menu, where vanilla's pause menu has it. */
public final class PauseCosmetics {

    private PauseCosmetics() {
    }

    /** Gives {@code host}, laid out on a {@code width} by {@code height} screen, the panel if there is room and anything to wear. */
    public static void attach(PausePanelHost host, int width, int height) {
        if (!KurumaRuntime.isReady() || Minecraft.getInstance().player == null) {
            return;
        }
        var services = KurumaRuntime.services();
        PauseCosmeticsLayout layout = PauseCosmeticsLayout.fit(width, height);
        if (layout == null || services.require(Cosmetics.class).categories().isEmpty()) {
            return;
        }
        host.showPanel(new PauseCosmeticsWidget(layout, services), layout.buttonsX() + layout.buttonsWidth() / 2);
    }
}
