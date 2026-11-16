package dev.kuruma.features.client;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.chat.Component;

/**
 * Strange Visuals' Auto Respawn: leaves the death screen at once and, if chosen, writes where the
 * player died into the chat (only for the player, nothing is sent).
 */
public final class AutoRespawnFeature extends Feature {

    private final BooleanSetting deathCoords = settings().bool("deathcoords", true);
    private LocalizationService lang;
    private boolean respawned;

    public AutoRespawnFeature() {
        super("autorespawn", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null) {
            return;
        }
        if (!(minecraft.screen instanceof DeathScreen)) {
            respawned = false;
            return;
        }
        if (respawned) {
            return;
        }
        if (deathCoords.get()) {
            String where = String.format(Locale.US, "%.1f, %.1f, %.1f",
                minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ());
            minecraft.gui.getChat().addMessage(Component.literal(lang.get("autorespawn.deathcoords") + where));
        }
        minecraft.player.respawn();
        minecraft.setScreen(null);
        respawned = true;
    }
}
