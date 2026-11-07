package dev.kuruma.features.hud.watermark;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.management.ManagementFactory;
import java.util.Locale;

/**
 * Mutable per-frame snapshot of the Watermark values.
 *
 * <p>Values are refreshed on the client tick (20 Hz). The render path only reads primitives and
 * cached strings, so it does not format numbers or allocate.</p>
 */
final class WatermarkState {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/watermark");
    private static final int CPU_UPDATE_INTERVAL_TICKS = 20;

    private int fpsCount;
    private int ping;
    private int memoryPercent;
    private float cpuPercent;
    private int cpuTicks;
    private boolean cpuUnavailableLogged;

    private String fpsText = "0 FPS";
    private String pingText = "0 ms";
    private String memoryText = "0%";
    private String cpuText = "0.0%";
    private String userText = "";
    private String serverText = "Singleplayer";

    /**
     * Refreshes all values from the live client.
     */
    void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        updateFps(minecraft);
        updateIdentity(minecraft);
        updatePing(minecraft);
        updateMemory();
        updateCpu();
        rebuildTexts();
    }

    private void updateFps(Minecraft minecraft) {
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        int current = minecraft.getFps();
        fpsCount = (int) (fpsCount + (current - fpsCount) * partialTick);
    }

    private void updateIdentity(Minecraft minecraft) {
        userText = minecraft.player != null
            ? minecraft.player.getName().getString()
            : minecraft.getUser().getName();
        ServerData server = minecraft.getCurrentServer();
        serverText = server != null ? server.ip : "Singleplayer";
    }

    private void updatePing(Minecraft minecraft) {
        if (minecraft.player == null) {
            return;
        }
        ClientPacketListener connection = minecraft.getConnection();
        if (connection == null) {
            return;
        }
        PlayerInfo info = connection.getPlayerInfo(minecraft.player.getUUID());
        if (info != null) {
            ping = info.getLatency();
        }
    }

    private void updateMemory() {
        Runtime runtime = Runtime.getRuntime();
        long used = runtime.totalMemory() - runtime.freeMemory();
        long max = runtime.maxMemory();
        memoryPercent = max <= 0L ? 0 : (int) (used * 100L / max);
    }

    private void updateCpu() {
        cpuTicks++;
        if (cpuTicks < CPU_UPDATE_INTERVAL_TICKS) {
            return;
        }
        cpuTicks = 0;

        java.lang.management.OperatingSystemMXBean platform = ManagementFactory.getOperatingSystemMXBean();
        if (!(platform instanceof com.sun.management.OperatingSystemMXBean bean)) {
            if (!cpuUnavailableLogged) {
                cpuUnavailableLogged = true;
                LOGGER.warn("Process CPU load is unavailable on this JVM; the CPU component shows 0");
            }
            cpuPercent = 0.0f;
            return;
        }
        double load = bean.getProcessCpuLoad();
        if (Double.isNaN(load) || load < 0.0) {
            cpuPercent = 0.0f;
            return;
        }
        cpuPercent = (float) Math.min(100.0, load * 100.0);
    }

    private void rebuildTexts() {
        fpsText = Integer.toString(fpsCount) + " FPS";
        pingText = Integer.toString(ping) + " ms";
        memoryText = Integer.toString(memoryPercent) + "%";
        cpuText = String.format(Locale.ROOT, "%.1f%%", cpuPercent);
    }

    int fpsCount() {
        return fpsCount;
    }

    int ping() {
        return ping;
    }

    int memoryPercent() {
        return memoryPercent;
    }

    float cpuPercent() {
        return cpuPercent;
    }

    String fpsText() {
        return fpsText;
    }

    String pingText() {
        return pingText;
    }

    String memoryText() {
        return memoryText;
    }

    String cpuText() {
        return cpuText;
    }

    String userText() {
        return userText;
    }

    String serverText() {
        return serverText;
    }
}
