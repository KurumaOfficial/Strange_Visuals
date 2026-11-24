package dev.kuruma.features.client;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.Vec3;

/**
 * The existing auto-respawn option and the style 4 variant for locally showing the death position.
 */
public final class AutoRespawnFeature extends Feature {

    public enum Variant { STANDARD, STYLE4 }

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STANDARD);
    private final BooleanSetting deathCoords = settings().bool("deathcoords", true);
    private LocalizationService lang;
    private LocalPlayer observed;
    private boolean handled;

    public AutoRespawnFeature() {
        super("autorespawn", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        observed = null;
        handled = false;
        lang = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player != observed) {
            observed = player;
            handled = false;
        }
        if (player == null || minecraft.level == null) {
            return;
        }
        boolean reportOnly = variant.value() == Variant.STYLE4;
        boolean dead = minecraft.screen instanceof DeathScreen || reportOnly && player.isDeadOrDying();
        if (!dead) {
            handled = false;
            return;
        }
        if (handled) {
            return;
        }
        handled = true;
        if (deathCoords.get()) {
            String where = reportOnly ? formatBlock(lang.get("autorespawn.deathcoords.style4"), player.position())
                : lang.get("autorespawn.deathcoords") + String.format(Locale.US, "%.1f, %.1f, %.1f",
                    player.getX(), player.getY(), player.getZ());
            minecraft.gui.getChat().addMessage(Component.literal(where));
        }
        if (!reportOnly) {
            player.respawn();
            minecraft.setScreen(null);
        }
    }

    static String formatBlock(String format, Vec3 location) {
        BlockPos block = BlockPos.containing(location);
        return String.format(Locale.ROOT, format, block.getX(), block.getY(), block.getZ());
    }
}
