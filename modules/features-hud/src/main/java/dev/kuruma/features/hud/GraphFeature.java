package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.CachedFormat;
import dev.kuruma.api.hud.GraphView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.IntSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;

/**
 * A line graph of the last readings of one number the game already shows (ADR-0230): frames per
 * second, the player's ping or the player's horizontal speed, one reading a tick. The plot is
 * scaled between the lowest and the highest reading in the window, so it shows the shape of the
 * change, not the size; the latest reading is written beside the name.
 */
public final class GraphFeature extends Feature implements GraphView {
    /** The language keys of the sources, built once (P-16). */
    private static final String[] SOURCE_KEYS = java.util.Arrays.stream(Source.values())
        .map(source -> "feature.graph.source." + source.name().toLowerCase(Locale.ROOT)).toArray(String[]::new);
    /** The reading, formatted only when it changes (P-16). */
    private final CachedFormat speedText = new CachedFormat(Locale.ROOT, "%.1f");
    private final CachedFormat wholeText = new CachedFormat(Locale.ROOT, "%d");


    /** What the graph draws. */
    public enum Source {
        FPS, PING, SPEED
    }

    static final int MAX_POINTS = 150;

    private final EnumSetting<Source> source = settings().enumValue("source", Source.class, Source.FPS);
    private final IntSetting points = settings().integer("points", 100, 50, MAX_POINTS);
    private final IntSetting height = settings().integer("height", 40, 20, 100);

    /** The raw readings in time order, newest last; shifted as a window rather than a ring so reading stays in order. */
    private final float[] raw = new float[MAX_POINTS];
    private final float[] levels = new float[MAX_POINTS];
    private int count;
    private String label = "";
    private String value = "";
    private LocalizationService lang;

    public GraphFeature() {
        super("graph", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        count = 0;
        services.require(Hud.class).show(HudElements.GRAPH, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.GRAPH);
        count = 0;
    }

    /**
     * Scales {@code values[0..count)} into {@code out} between 0 (their lowest) and 1 (their highest);
     * a flat run sits in the middle. Returns the span, so a caller can tell a flat run from a steep one.
     */
    static float normalise(float[] values, int count, float[] out) {
        float low = Float.MAX_VALUE;
        float high = -Float.MAX_VALUE;
        for (int i = 0; i < count; i++) {
            low = Math.min(low, values[i]);
            high = Math.max(high, values[i]);
        }
        float span = high - low;
        for (int i = 0; i < count; i++) {
            out[i] = span <= 1e-6f ? 0.5f : (values[i] - low) / span;
        }
        return Math.max(span, 0);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null) {
            count = 0;
            return;
        }
        float reading;
        Source which = source.value();
        switch (which) {
            case PING -> {
                var connection = minecraft.getConnection();
                var info = connection == null ? null : connection.getPlayerInfo(player.getUUID());
                reading = info == null || minecraft.isLocalServer() ? 0 : info.getLatency();
            }
            case SPEED -> reading = (float) (Math.hypot(player.getX() - player.xo, player.getZ() - player.zo) * 20);
            default -> reading = minecraft.getFps();
        }
        int capacity = points.get();
        if (count >= capacity) {
            int drop = count - capacity + 1;
            System.arraycopy(raw, drop, raw, 0, count - drop);
            count -= drop;
        }
        raw[count++] = reading;
        normalise(raw, count, levels);
        label = lang.get(SOURCE_KEYS[which.ordinal()]);
        value = which == Source.SPEED ? speedText.of(reading) : wholeText.of(Math.round(reading));
    }

    @Override
    public int count() {
        return count;
    }

    @Override
    public int capacity() {
        return points.get();
    }

    @Override
    public float level(int index) {
        return levels[index];
    }

    @Override
    public String label() {
        return label;
    }

    @Override
    public String value() {
        return value;
    }

    @Override
    public int plotHeight() {
        return height.get();
    }
}
