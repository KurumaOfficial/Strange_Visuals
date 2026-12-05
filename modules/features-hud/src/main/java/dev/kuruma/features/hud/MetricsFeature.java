package dev.kuruma.features.hud;

import dev.kuruma.api.client.ServerTicks;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.CachedFormat;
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
 * <p>The reference's counters of chests and shulker boxes are here in the form the owner's rules allow
 * (ADR-0394): only containers within {@code MarkRange.BLOCKS} blocks with a straight line from the eyes, counted
 * by {@link ContainerTally}; both are off by default, and nothing is counted while both are off.
 */
public final class MetricsFeature extends Feature implements MetricsView {
    /** The numbers of the lines, formatted only when they change (P-16). */
    private final CachedFormat fpsText = new CachedFormat(Locale.ROOT, "%d");
    private final CachedFormat pingText = new CachedFormat(Locale.ROOT, "%d ms");
    private final CachedFormat tpsText = new CachedFormat(Locale.ROOT, "%.2f");
    private final CachedFormat speedText = new CachedFormat(Locale.ROOT, "%.2f %s");
    private final CachedFormat durabilityText = new CachedFormat(Locale.ROOT, "%d/%d");
    private final CachedFormat chestsText = new CachedFormat(Locale.ROOT, "%d");
    private final CachedFormat shulkersText = new CachedFormat(Locale.ROOT, "%d");


    /** Ticks the speed is averaged over. */
    static final int SPEED_WINDOW = 10;
    private static final int LINES = 8;

    private final BooleanSetting fps = settings().bool("fps", true);
    private final BooleanSetting ping = settings().bool("ping", true);
    private final BooleanSetting tps = settings().bool("tps", true);
    private final BooleanSetting speed = settings().bool("speed", true);
    private final BooleanSetting blocksPerSecond = settings().when(speed::get).bool("bps", false);
    private final BooleanSetting brand = settings().bool("serverbrand", true);
    private final BooleanSetting durability = settings().bool("durability", false);
    private final BooleanSetting chests = settings().bool("chests", false);
    private final BooleanSetting doubleChests = settings().when(chests::get).bool("doublechests", true);
    private final BooleanSetting shulkers = settings().bool("shulkers", false);

    private final String[] labels = new String[LINES];
    private final String[] values = new String[LINES];
    private final int[] tints = new int[LINES];
    private final double[] steps = new double[SPEED_WINDOW];
    private int stepCount;
    private int stepNext;
    private int size;
    private LocalizationService lang;
    private ServerTicks serverTicks;
    private final ContainerTally tally = new ContainerTally();

    public MetricsFeature() {
        super("metrics", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        serverTicks = services.require(ServerTicks.class);
        stepCount = 0;
        stepNext = 0;
        tally.clear();
        services.require(Hud.class).show(HudElements.METRICS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.METRICS);
        size = 0;
        tally.clear();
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
            tally.clear();
            return;
        }
        tally.tick(minecraft, chests.get() || shulkers.get());
        steps[stepNext] = Math.hypot(player.getX() - player.xo, player.getZ() - player.zo);
        stepNext = (stepNext + 1) % SPEED_WINDOW;
        stepCount = Math.min(stepCount + 1, SPEED_WINDOW);
        int line = 0;
        if (fps.get()) {
            line = put(line, "feature.metrics.fps", fpsText.of(minecraft.getFps()), 0);
        }
        var connection = minecraft.getConnection();
        var info = connection == null ? null : connection.getPlayerInfo(player.getUUID());
        if (ping.get() && info != null && !minecraft.isLocalServer()) {
            line = put(line, "feature.metrics.ping", pingText.of(info.getLatency()), 0);
        }
        if (tps.get()) {
            line = put(line, "feature.metrics.tps", tpsText.of(serverTicks.tps()), 0);
        }
        if (speed.get()) {
            double bps = meanSpeed(steps, stepCount);
            boolean blocks = blocksPerSecond.get();
            line = put(line, "feature.metrics.speed",
                speedText.of(blocks ? bps : bps * 3.6, lang.get(blocks
                    ? "feature.metrics.unit.bps" : "feature.metrics.unit.kmh")), 0);
        }
        String serverBrand = connection == null ? null : connection.serverBrand();
        if (brand.get() && serverBrand != null && !serverBrand.isEmpty()) {
            line = put(line, "feature.metrics.serverbrand", serverBrand, 0);
        }
        ItemStack held = player.getMainHandItem();
        if (durability.get() && held.isDamageableItem()) {
            line = put(line, "feature.metrics.durability", durabilityText.of(held.getMaxDamage() - held.getDamageValue(), held.getMaxDamage()), held.getBarColor() | 0xFF000000);
        }
        if (chests.get()) {
            line = put(line, "feature.metrics.chests", chestsText.of(tally.chests(doubleChests.get())), 0);
        }
        if (shulkers.get()) {
            line = put(line, "feature.metrics.shulkers", shulkersText.of(tally.shulkers()), 0);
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
