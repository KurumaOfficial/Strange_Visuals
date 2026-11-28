package dev.kuruma.features.hud;

import dev.kuruma.api.client.ServerTicks;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.MetricsView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

/**
 * A list of readings the game already shows in its own places (ADR-0229): frames per second, the
 * player's ping, the server's ticks per second, the player's speed, the server's brand and the
 * durability of the item in the main hand. Each reading is a setting; a reading with nothing to
 * say, such as the ping on a single-player world, is left out.
 *
 * <p>The reference's counters of chests and shulker boxes are not here: they count the containers
 * of the loaded world, which the game does not show.
 */
public final class MetricsFeature extends Feature implements MetricsView {

    /** Ticks the speed is averaged over. */
    static final int SPEED_WINDOW = 10;
    private static final int LINES = 6;

    private final BooleanSetting fps = settings().bool("fps", true);
    private final BooleanSetting ping = settings().bool("ping", true);
    private final BooleanSetting tps = settings().bool("tps", true);
    private final BooleanSetting speed = settings().bool("speed", true);
    private final BooleanSetting blocksPerSecond = settings().when(speed::get).bool("bps", false);
    private final BooleanSetting brand = settings().bool("serverbrand", true);
    private final BooleanSetting durability = settings().bool("durability", false);

    private final String[] labels = new String[LINES];
    private final String[] values = new String[LINES];
    private final int[] tints = new int[LINES];
    private final double[] steps = new double[SPEED_WINDOW];
    private int stepCount;
    private int stepNext;
    private int size;
    private LocalizationService lang;
    private ServerTicks serverTicks;

    public MetricsFeature() {
        super("metrics", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        serverTicks = services.require(ServerTicks.class);
        stepCount = 0;
        stepNext = 0;
        services.require(Hud.class).show(HudElements.METRICS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.METRICS);
        size = 0;
    }

    /** Blocks per second over the last ticks: the mean of the horizontal steps, times twenty. */
    static double meanSpeed(double[] steps, int count) {
        if (count == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += steps[i];
        }
        return sum / count * 20;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null) {
            size = 0;
            return;
        }
        steps[stepNext] = Math.hypot(player.getX() - player.xo, player.getZ() - player.zo);
        stepNext = (stepNext + 1) % SPEED_WINDOW;
        stepCount = Math.min(stepCount + 1, SPEED_WINDOW);
        int line = 0;
        if (fps.get()) {
            line = put(line, "feature.metrics.fps", Integer.toString(minecraft.getFps()), 0);
        }
        var connection = minecraft.getConnection();
        var info = connection == null ? null : connection.getPlayerInfo(player.getUUID());
        if (ping.get() && info != null && !minecraft.isLocalServer()) {
            line = put(line, "feature.metrics.ping", info.getLatency() + " ms", 0);
        }
        if (tps.get()) {
            line = put(line, "feature.metrics.tps", String.format(Locale.ROOT, "%.2f", serverTicks.tps()), 0);
        }
        if (speed.get()) {
            double bps = meanSpeed(steps, stepCount);
            boolean blocks = blocksPerSecond.get();
            line = put(line, "feature.metrics.speed",
                String.format(Locale.ROOT, "%.2f %s", blocks ? bps : bps * 3.6, lang.get(blocks
                    ? "feature.metrics.unit.bps" : "feature.metrics.unit.kmh")), 0);
        }
        String serverBrand = connection == null ? null : connection.serverBrand();
        if (brand.get() && serverBrand != null && !serverBrand.isEmpty()) {
            line = put(line, "feature.metrics.serverbrand", serverBrand, 0);
        }
        ItemStack held = player.getMainHandItem();
        if (durability.get() && held.isDamageableItem()) {
            line = put(line, "feature.metrics.durability", held.getMaxDamage() - held.getDamageValue() + "/"
                + held.getMaxDamage(), held.getBarColor() | 0xFF000000);
        }
        size = line;
    }

    private int put(int line, String labelKey, String value, int tint) {
        labels[line] = lang.get(labelKey);
        values[line] = value;
        tints[line] = tint;
        return line + 1;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public String label(int index) {
        return labels[index];
    }

    @Override
    public String value(int index) {
        return values[index];
    }

    @Override
    public int tint(int index) {
        return tints[index];
    }
}
