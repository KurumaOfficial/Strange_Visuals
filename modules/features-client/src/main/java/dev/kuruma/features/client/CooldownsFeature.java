package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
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
 * forbids. The element therefore shows the item and the remaining fraction as a percentage.
 *
 * <p>Rebuilt four times a second; the frame itself allocates nothing.
 */
public final class CooldownsFeature extends Feature {

    private static final int REBUILD_TICKS = 5;
    private static final int PANEL_X = 120;
    private static final int PANEL_Y = 10;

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
            rows.add(stack.getHoverName().getString() + "  " + Math.round(cooldowns.getCooldownPercent(stack, 0.0f) * 100.0f) + "%");
        }
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "cooldowns";
        }

        @Override
        public void render(GuiGraphics graphics) {
            LabelPanel.draw(graphics, rows, PANEL_X, PANEL_Y, background.get());
        }
    }
}
