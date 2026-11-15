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
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;

/**
 * Items that are on cooldown right now.
 *
 * <p>The vanilla cooldown holder exposes only "is this stack on cooldown" and the remaining fraction;
 * the exact number of ticks is private and reaching it would need reflection, which this project
 * forbids. The element therefore shows the item and the remaining fraction as a percentage, which is
 * what the player needs to decide anyway.
 *
 * <p>Rebuilt four times a second; the frame itself allocates nothing.
 */
public final class CooldownsFeature extends Feature {

    private static final int ROW_HEIGHT = 11;
    private static final int PADDING = 4;
    private static final int REBUILD_TICKS = 5;

    private final BooleanSetting background = settings().bool("showbackground", true);
    private final HudElement element = new Element();
    private final List<String> rows = new ArrayList<>();
    private int sinceRebuild = REBUILD_TICKS;

    public CooldownsFeature() {
        super("cooldowns", FeatureCategory.HUD);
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
        ItemCooldowns cooldowns = player.getCooldowns();
        int slots = player.getInventory().getContainerSize();
        for (int slot = 0; slot < slots; slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (stack.isEmpty() || !cooldowns.isOnCooldown(stack)) {
                continue;
            }
            int percent = Math.round(cooldowns.getCooldownPercent(stack, 0.0f) * 100.0f);
            rows.add(stack.getHoverName().getString() + "  " + percent + "%");
        }
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "cooldowns";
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
            int y = 24 + 17 * ROW_HEIGHT;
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
