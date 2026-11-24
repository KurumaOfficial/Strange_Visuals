package dev.kuruma.hooks;

import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.TabLook;
import dev.kuruma.api.runtime.KurumaRuntime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;

/** The sixth style's player list (ADR-0100), applied by the player-list hooks. */
public final class TabLookHooks {

    private TabLookHooks() {
    }

    private static TabLook look() {
        return RuntimeBridge.override(OverrideSlots.TAB_LOOK);
    }

    /** Whether a row background replaces vanilla's instead of lying over it. */
    public static boolean replacesBackground() {
        return look() != null;
    }

    /** The background of the player's own row, or 0. */
    public static int selfBackground(String name) {
        TabLook look = look();
        Minecraft minecraft = Minecraft.getInstance();
        return look == null || look.selfBackground() == 0 || name == null || minecraft.player == null
            || !name.equalsIgnoreCase(minecraft.player.getGameProfile().name()) ? 0 : look.selfBackground();
    }

    /** Rank in the friends-first order: the player 0, a friend 2, anyone else 3. */
    static int rank(boolean self, boolean friend) {
        return self ? 0 : friend ? 2 : 3;
    }

    /** {@code players} in the friends-first order when that is on; the list itself otherwise. */
    public static List<PlayerInfo> order(List<PlayerInfo> players) {
        TabLook look = look();
        if (look == null || !look.friendsFirst()) {
            return players;
        }
        Minecraft minecraft = Minecraft.getInstance();
        String own = minecraft.player == null ? null : minecraft.player.getGameProfile().name();
        Friends friends = KurumaRuntime.services().require(Friends.class);
        List<PlayerInfo> sorted = new ArrayList<>(players);
        sorted.sort(Comparator.comparingInt(info -> {
            String name = info.getProfile().name();
            return rank(name != null && name.equalsIgnoreCase(own), name != null && friends.isFriend(name));
        }));
        return sorted;
    }

    /** Whether heads are drawn; {@code vanilla} when the look is off. */
    public static boolean heads(boolean vanilla) {
        TabLook look = look();
        return look == null ? vanilla : look.heads();
    }

    /** Whether vanilla's local-server check applies; with the look on, heads show in singleplayer too. */
    public static boolean localServer(boolean vanilla) {
        return look() == null && vanilla;
    }

    public static Component header(Component header) {
        TabLook look = look();
        return look != null && look.hideHeader() ? null : header;
    }

    public static Component footer(Component footer) {
        TabLook look = look();
        return look != null && look.hideFooter() ? null : footer;
    }

    /** The latency's colour, by how high it is. */
    static int pingColor(int latency) {
        if (latency < 0) {
            return 0xFF9E9E9E;
        }
        if (latency < 50) {
            return 0xFF00E676;
        }
        if (latency < 100) {
            return 0xFFAEEA00;
        }
        if (latency < 150) {
            return 0xFFFFEB3B;
        }
        return latency < 250 ? 0xFFFFA726 : 0xFFFF5252;
    }

    /** @return whether the latency was drawn here (or hidden) and vanilla's bars must not be */
    public static boolean drawPing(GuiGraphics graphics, int cellWidth, int x, int y, PlayerInfo player) {
        TabLook look = look();
        if (look == null || look.ping() == OverrideSlots.TabPing.BARS) {
            return false;
        }
        if (look.ping() == OverrideSlots.TabPing.NUMBERS) {
            Font font = Minecraft.getInstance().font;
            int latency = player.getLatency();
            String text = latency < 0 ? "?" : Integer.toString(latency);
            graphics.drawString(font, text, x + cellWidth - font.width(text), y, pingColor(latency));
        }
        return true;
    }
}
