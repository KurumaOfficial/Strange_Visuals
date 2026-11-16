package dev.kuruma.features.client;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

/**
 * Strange Visuals' Auto Run: sprints whenever the player walks forward - not while sneaking,
 * using an item or walking into a wall.
 */
public final class AutoRunFeature extends Feature {

    private boolean holding;

    public AutoRunFeature() {
        super("autorun", FeatureCategory.CLIENT);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            return;
        }
        boolean wall = player.horizontalCollision && !player.minorHorizontalCollision;
        if (!player.isShiftKeyDown() && !wall && minecraft.options.keyUp.isDown() && !player.isUsingItem()) {
            player.setSprinting(true);
            minecraft.options.keySprint.setDown(true);
            holding = true;
        } else if (holding) {
            // Let go of the key we held, so the sprint key works by hand again.
            minecraft.options.keySprint.setDown(false);
            holding = false;
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        if (holding) {
            minecraft.options.keySprint.setDown(false);
            holding = false;
        }
        if (minecraft.player != null) {
            minecraft.player.setSprinting(false);
        }
    }
}
