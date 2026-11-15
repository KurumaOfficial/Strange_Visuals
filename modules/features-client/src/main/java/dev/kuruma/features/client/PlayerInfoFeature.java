package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;

/**
 * Where the player is and how good the connection is.
 *
 * <p>Rebuilt twice a second: coordinates of a walking player change every tick, but a HUD that
 * updates ten times a second reads as noise, and rebuilding the strings per frame would allocate for
 * nothing.
 */
public final class PlayerInfoFeature extends Feature {

    private static final int REBUILD_TICKS = 10;
    private static final int TOP = 330;

    private final BooleanSetting showCoordinates = settings().bool("showcoordinates", true);
    private final BooleanSetting showPing = settings().bool("showping", true);
    private final HudElement element = new Element();
    private final List<String> rows = new ArrayList<>();
    private int sinceRebuild = REBUILD_TICKS;

    public PlayerInfoFeature() {
        super("playerinfo", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(HudRenderer.class).add(element);
        sinceRebuild = REBUILD_TICKS;
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(HudRenderer.class).remove(element);
        rows.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (++sinceRebuild >= REBUILD_TICKS) {
            sinceRebuild = 0;
            rebuild();
        }
    }

    private void rebuild() {
        rows.clear();
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }
        if (showCoordinates.get()) {
            rows.add("XYZ  " + player.getBlockX() + " " + player.getBlockY() + " " + player.getBlockZ());
        }
        if (showPing.get()) {
            rows.add("Ping  " + ping(minecraft, player) + " ms");
        }
    }

    private static int ping(Minecraft minecraft, LocalPlayer player) {
        ClientPacketListener connection = minecraft.getConnection();
        if (connection == null) {
            return 0;
        }
        PlayerInfo info = connection.getPlayerInfo(player.getUUID());
        return info == null ? 0 : info.getLatency();
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "playerinfo";
        }

        @Override
        public void render(GuiGraphics graphics) {
            LabelPanel.draw(graphics, rows, 4, TOP, true);
        }
    }
}
