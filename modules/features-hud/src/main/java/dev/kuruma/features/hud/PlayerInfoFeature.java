package dev.kuruma.features.hud;

import dev.kuruma.api.client.ServerTicks;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.PlayerInfoView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

/**
 * The reference's PlayerInfo: blocks per second, the server's ticks per second and the block
 * position. The reference's TPS reading was a constant 20 once its packet feed was removed; here
 * it is measured from the server's time updates.
 */
public final class PlayerInfoFeature extends Feature implements PlayerInfoView {
    /** The readings' texts, rebuilt only when the shown tenth or block changes (P-16). */
    private long bpsKey = Long.MIN_VALUE;
    private String bpsText = "";
    private long tpsKey = Long.MIN_VALUE;
    private String tpsText = "";
    private long xyzKey = Long.MIN_VALUE;
    private String xyzText = "";


    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<Layout> layout = settings().in(appearance).enumValue("position", Layout.class, Layout.HORIZONTAL);
    private final EnumSetting<Style> style = settings().in(appearance).enumValue("style", Style.class, Style.SPLIT);
    private final BooleanSetting background = settings().in(appearance).bool("showbackground", true);
    private final GroupSetting colors = settings().group("colors");
    private final BooleanSetting coloredSeparators = settings().in(colors)
        .when(() -> layout.value() == Layout.HORIZONTAL && style.value() == Style.MONO).bool("coloredseparators", false);
    private final BooleanSetting separatorGradient = settings().in(colors)
        .when(() -> coloredSeparators.get() && layout.value() == Layout.HORIZONTAL && style.value() == Style.MONO)
        .bool("separatorgradient", false);
    private final MultiSelectSetting<Reading> readings = settings().multiSelect("components", Reading.class,
        List.of(Reading.values()), List.of(Reading.values()));
    private final HudIconStyle icons;
    private final List<Reading> shown = new ArrayList<>();
    private final List<String> texts = new ArrayList<>();
    private ServerTicks serverTicks;
    private float tps = 20;

    public PlayerInfoFeature(HudIconStyle icons) {
        super("playerinfo", FeatureCategory.HUD);
        this.icons = icons;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        serverTicks = services.require(ServerTicks.class);
        services.require(Hud.class).show(HudElements.PLAYER_INFO, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.PLAYER_INFO);
        shown.clear();
        texts.clear();
    }

    /** {@code value} to one decimal place, as the reference prints it ({@code 4.0}, {@code 19.5}). */
    static String tenths(double value) {
        return String.valueOf(Math.round(value * 10) / 10.0);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        shown.clear();
        texts.clear();
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        tps += (serverTicks.tps() - tps) * 0.5f;
        for (Reading reading : Reading.values()) {
            if (!readings.value().selected().contains(reading)) {
                continue;
            }
            shown.add(reading);
            texts.add(switch (reading) {
                case BPS -> {
                    double bps = Math.sqrt(player.distanceToSqr(player.xo, player.yo, player.zo)) * 20;
                    long key = Math.round(bps * 10);
                    if (key != bpsKey) {
                        bpsKey = key;
                        bpsText = tenths(bps) + " BPS";
                    }
                    yield bpsText;
                }
                case TPS -> {
                    long key = Math.round((double) tps * 10);
                    if (key != tpsKey) {
                        tpsKey = key;
                        tpsText = tenths(tps) + " TPS";
                    }
                    yield tpsText;
                }
                case XYZ -> {
                    BlockPos pos = player.blockPosition();
                    long key = pos.asLong();
                    if (key != xyzKey) {
                        xyzKey = key;
                        xyzText = pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
                    }
                    yield xyzText;
                }
            });
        }
    }

    @Override
    public Layout layout() {
        return layout.value();
    }

    @Override
    public Style style() {
        return style.value();
    }

    @Override
    public boolean showBackground() {
        return background.get();
    }

    @Override
    public boolean coloredSeparators() {
        return coloredSeparators.get();
    }

    @Override
    public boolean separatorGradient() {
        return separatorGradient.get();
    }

    @Override
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public int size() {
        return shown.size();
    }

    @Override
    public Reading reading(int index) {
        return shown.get(index);
    }

    @Override
    public String text(int index) {
        return texts.get(index);
    }
}
