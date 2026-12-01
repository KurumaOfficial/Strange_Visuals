package dev.kuruma.features.hud;

import com.sun.management.OperatingSystemMXBean;
import dev.kuruma.api.hud.WatermarkView;
import java.lang.management.ManagementFactory;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.function.DoubleSupplier;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The watermark's numbers and texts, sampled on the client tick the way the reference samples them.
 *
 * <p>FPS moves towards the current value by the partial tick, ping is the player-list latency, CPU
 * is the process load requested every twenty ticks when visible, and memory is the share of the
 * maximum heap in use. The game thread consumes the completed CPU reading and prepares the text.
 */
final class WatermarkData implements WatermarkView {

    /** The role part's text for a player the build's roles file does not list (ADR-0239). */
    static final String ROLE = "USER";
    private static final String SINGLEPLAYER = "Singleplayer";
    private static final int PARTS = Part.values().length;

    private final WatermarkFeature feature;
    private final StringBuilder[] texts = new StringBuilder[PARTS];
    private final StringBuilder[] widest = new StringBuilder[PARTS];
    private final RoleDirectory roles = RoleDirectory.bundled();
    private final CpuSampler cpuSampler = new CpuSampler(task -> ForkJoinPool.commonPool().execute(task),
        WatermarkData::processCpuSource);
    private float fps;
    private double cpuPercent;

    WatermarkData(WatermarkFeature feature) {
        this.feature = feature;
        for (int index = 0; index < PARTS; index++) {
            texts[index] = new StringBuilder(32);
            widest[index] = new StringBuilder(32);
        }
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

        cpuPercent = cpuSampler.sample(feature.shows(Part.CPU));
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

        RoleDirectory.Role role = roles.roleOf(
            minecraft.player != null ? minecraft.player.getUUID() : minecraft.getUser().getProfileId(), user);
        replace(texts[Part.ROLE.ordinal()], role == null ? ROLE : role.name());
        replace(widest[Part.ROLE.ordinal()], texts[Part.ROLE.ordinal()]);
    }

    void pauseCpuSampling() {
        cpuSampler.pause();
    }

    private static DoubleSupplier processCpuSource() {
        if (ManagementFactory.getOperatingSystemMXBean() instanceof OperatingSystemMXBean bean) {
            return bean::getProcessCpuLoad;
        }
        return () -> 0.0;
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

    /** The local time as hours and minutes, as style 2's watermark shows it. */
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
        return part == Part.CLIENT_NAME ? feature.clientName() : texts[part.ordinal()];
    }

    @Override
    public CharSequence widestText(Part part) {
        return part == Part.CLIENT_NAME ? feature.clientName() : widest[part.ordinal()];
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "WatermarkData[fps=%.1f, cpu=%.1f]", fps, cpuPercent);
    }

    static final class CpuSampler {

        private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/watermark");
        private static final int PERIOD_TICKS = 20;

        private final Executor executor;
        private final Supplier<DoubleSupplier> sourceFactory;
        private DoubleSupplier source;
        private boolean failureReported;
        private CompletableFuture<Double> pending;
        private boolean active;
        private boolean acceptPending;
        private int ticks;
        private double percent;

        CpuSampler(Executor executor, Supplier<DoubleSupplier> sourceFactory) {
            this.executor = executor;
            this.sourceFactory = sourceFactory;
        }

        double sample(boolean visible) {
            if (!visible) {
                pause();
                return percent;
            }
            if (!active) {
                active = true;
                ticks = PERIOD_TICKS;
            } else if (ticks < PERIOD_TICKS) {
                ticks++;
            }
            if (pending != null && pending.isDone()) {
                if (acceptPending) {
                    percent = pending.getNow(percent);
                }
                pending = null;
            }
            if (pending == null && ticks == PERIOD_TICKS) {
                pending = CompletableFuture.supplyAsync(this::read, executor);
                acceptPending = true;
                ticks = 0;
            }
            return percent;
        }

        void pause() {
            active = false;
            // The native query may still be running. Keep its slot until it really completes.
            acceptPending = false;
        }

        private double read() {
            try {
                if (source == null) {
                    source = sourceFactory.get();
                }
                return Math.max(0.0, source.getAsDouble() * 100.0);
            } catch (RuntimeException | LinkageError failure) {
                if (!failureReported) {
                    LOGGER.warn("Could not sample process CPU load for the watermark", failure);
                    failureReported = true;
                }
                return 0.0;
            }
        }
    }
}
