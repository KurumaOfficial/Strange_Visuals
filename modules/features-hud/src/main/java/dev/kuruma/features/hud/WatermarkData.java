package dev.kuruma.features.hud;

import com.sun.management.OperatingSystemMXBean;
import dev.kuruma.api.hud.WatermarkView;
import java.lang.management.ManagementFactory;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;

/**
 * The watermark's numbers and texts, sampled on the client tick the way the reference samples them.
 *
 * <p>FPS moves towards the current value by the partial tick, ping is the player-list latency, CPU
 * is the process load refreshed once a second, memory is the share of the maximum heap in use. Texts
 * are rebuilt in place, so sampling allocates nothing once the builders have grown.
 */
final class WatermarkData implements WatermarkView {

    /** The client's name, shown by the client-name part. */
    static final String CLIENT_NAME = "Kuruma";
    /** The role part's text: the reference's role for anyone not on its lists. */
    static final String ROLE = "USER";
    private static final String SINGLEPLAYER = "Singleplayer";
    private static final int CPU_PERIOD_TICKS = 20;
    private static final int PARTS = Part.values().length;

    private final WatermarkFeature feature;
    private final StringBuilder[] texts = new StringBuilder[PARTS];
    private final StringBuilder[] widest = new StringBuilder[PARTS];
    private final OperatingSystemMXBean system =
        (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    private float fps;
    private int cpuTicks = CPU_PERIOD_TICKS;
    private double cpuPercent;

    WatermarkData(WatermarkFeature feature) {
        this.feature = feature;
        for (int index = 0; index < PARTS; index++) {
            texts[index] = new StringBuilder(32);
            widest[index] = new StringBuilder(32);
        }
        texts[Part.CLIENT_NAME.ordinal()].append(CLIENT_NAME);
        widest[Part.CLIENT_NAME.ordinal()].append(CLIENT_NAME);
        // The reference fetched roles from its own server; without one everyone is a user.
        texts[Part.ROLE.ordinal()].append(ROLE);
        widest[Part.ROLE.ordinal()].append(ROLE);
    }

    /** Refreshes every value; client thread. */
    void sample() {
        Minecraft minecraft = Minecraft.getInstance();
        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        fps += (minecraft.getFps() - fps) * partialTick;
        number(Part.FPS, (int) fps, " FPS");

        int ping = 0;
        if (minecraft.player != null && minecraft.getConnection() != null) {
            PlayerInfo info = minecraft.getConnection().getPlayerInfo(minecraft.player.getUUID());
            if (info != null) {
                ping = info.getLatency();
            }
        }
        number(Part.PING, ping, " ms");

        Runtime runtime = Runtime.getRuntime();
        long usedMegabytes = (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024;
        long maxMegabytes = runtime.maxMemory() / 1024 / 1024;
        number(Part.MEMORY, (int) (usedMegabytes * 100 / maxMegabytes), "%");

        if (++cpuTicks >= CPU_PERIOD_TICKS) {
            cpuTicks = 0;
            cpuPercent = Math.max(0.0, system.getProcessCpuLoad() * 100.0);
        }
        cpu();
        time();

        ServerData server = minecraft.getCurrentServer();
        replace(texts[Part.SERVER_IP.ordinal()], server != null ? server.ip : SINGLEPLAYER);
        replace(widest[Part.SERVER_IP.ordinal()], texts[Part.SERVER_IP.ordinal()]);

        String user = minecraft.player != null
            ? minecraft.player.getGameProfile().name()
            : minecraft.getUser().getName();
        replace(texts[Part.USER.ordinal()], user);
        replace(widest[Part.USER.ordinal()], user);
    }

    private void number(Part part, int value, String unit) {
        StringBuilder text = texts[part.ordinal()];
        text.setLength(0);
        text.append(value).append(unit);
        StringBuilder sized = widest[part.ordinal()];
        sized.setLength(0);
        for (int digits = digits(value); digits > 0; digits--) {
            sized.append('8');
        }
        sized.append(unit);
    }

    private void cpu() {
        StringBuilder text = texts[Part.CPU.ordinal()];
        text.setLength(0);
        long tenths = Math.round(cpuPercent * 10.0);
        text.append(tenths / 10).append('.').append(tenths % 10).append('%');
        StringBuilder sized = widest[Part.CPU.ordinal()];
        sized.setLength(0);
        for (int digits = digits((int) (tenths / 10)); digits > 0; digits--) {
            sized.append('8');
        }
        sized.append(".8%");
    }

    /** The local time as hours and minutes, as Strange's watermark shows it. */
    private void time() {
        java.time.LocalTime now = java.time.LocalTime.now();
        StringBuilder text = texts[Part.TIME.ordinal()];
        text.setLength(0);
        text.append(now.getHour() / 10).append(now.getHour() % 10).append(':')
            .append(now.getMinute() / 10).append(now.getMinute() % 10);
        StringBuilder sized = widest[Part.TIME.ordinal()];
        sized.setLength(0);
        sized.append("88:88");
    }

    private static int digits(int value) {
        int digits = 1;
        for (int rest = Math.abs(value) / 10; rest > 0; rest /= 10) {
            digits++;
        }
        return digits;
    }

    private static void replace(StringBuilder target, CharSequence value) {
        if (!contentEquals(target, value)) {
            target.setLength(0);
            target.append(value);
        }
    }

    private static boolean contentEquals(CharSequence first, CharSequence second) {
        if (first.length() != second.length()) {
            return false;
        }
        for (int index = 0; index < first.length(); index++) {
            if (first.charAt(index) != second.charAt(index)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public dev.kuruma.api.hud.HudIconStyle icons() {
        return feature.icons();
    }

    @Override
    public Layout layout() {
        return feature.layout();
    }

    @Override
    public boolean background() {
        return feature.background();
    }

    @Override
    public boolean coloredSeparators() {
        return feature.coloredSeparators();
    }

    @Override
    public boolean separatorGradient() {
        return feature.separatorGradient();
    }

    @Override
    public boolean shows(Part part) {
        return feature.shows(part);
    }

    @Override
    public CharSequence text(Part part) {
        return texts[part.ordinal()];
    }

    @Override
    public CharSequence widestText(Part part) {
        return widest[part.ordinal()];
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "WatermarkData[fps=%.1f, cpu=%.1f]", fps, cpuPercent);
    }
}
