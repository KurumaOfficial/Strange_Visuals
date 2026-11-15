package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffectInstance;

/**
 * Active potion effects with their remaining time.
 *
 * <p>Rebuilt at most once per second: durations are whole seconds, so a rebuild per frame would
 * allocate strings for nothing. Between rebuilds the frame walks a prepared array.
 */
public final class PotionsFeature extends Feature {

    private static final int ROW_HEIGHT = 11;
    private static final int PADDING = 4;
    private static final int REBUILD_TICKS = 20;

    private final BooleanSetting background = settings().bool("showbackground", true);
    private final HudElement element = new Element();
    private final List<String> rows = new ArrayList<>();
    private int sinceRebuild = REBUILD_TICKS;

    public PotionsFeature() {
        super("potions", FeatureCategory.HUD);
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
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        for (MobEffectInstance effect : player.getActiveEffects()) {
            rows.add(effect.getEffect().value().getDisplayName().getString() + "  " + format(effect.getDuration()));
        }
    }

    /** mm:ss, or h:mm:ss when the effect outlives an hour. Package-private for the test. */
    static String format(int ticks) {
        int totalSeconds = Math.max(0, ticks) / 20;
        int hours = totalSeconds / 3600;
        int minutes = totalSeconds % 3600 / 60;
        int seconds = totalSeconds % 60;
        StringBuilder text = new StringBuilder(8);
        if (hours > 0) {
            text.append(hours).append(':');
            if (minutes < 10) {
                text.append('0');
            }
        }
        text.append(minutes).append(':');
        if (seconds < 10) {
            text.append('0');
        }
        text.append(seconds);
        return text.toString();
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "potions";
        }

        @Override
        public void render(GuiGraphics graphics) {
            if (rows.isEmpty()) {
                return;
            }
            int size = KurumaFonts.DEFAULT_SIZE;
            int width = 0;
            for (int index = 0; index < rows.size(); index++) {
                width = Math.max(width, Math.round(KurumaFonts.width(rows.get(index), size)));
            }
            int x = 4;
            int y = 24 + 6 * ROW_HEIGHT;
            int height = rows.size() * ROW_HEIGHT + PADDING;
            if (background.get()) {
                KurumaRender.roundedRect(graphics, x - PADDING, y - PADDING, width + PADDING * 2, height, 3, 0.5f, 0xB4000000);
            }
            for (int index = 0; index < rows.size(); index++) {
                KurumaRender.text(graphics, rows.get(index), x, y + index * ROW_HEIGHT, 0xFFFFFFFF, size);
            }
        }
    }
}
