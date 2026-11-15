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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

/**
 * Worn armour and the durability left on each piece.
 *
 * <p>Rebuilt twice a second: durability changes on hits, not every frame. Only damageable, non-empty
 * pieces are shown.
 */
public final class ArmorFeature extends Feature {

    private static final int REBUILD_TICKS = 10;
    private static final int TOP = 145;
    private static final EquipmentSlot[] SLOTS = {
        EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
    };

    private final BooleanSetting background = settings().bool("showbackground", true);
    private final BooleanSetting showPercentage = settings().bool("showpercentage", false);
    private final HudElement element = new Element();
    private final List<String> rows = new ArrayList<>();
    private int sinceRebuild = REBUILD_TICKS;

    public ArmorFeature() {
        super("armor", FeatureCategory.HUD);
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
        for (EquipmentSlot slot : SLOTS) {
            ItemStack stack = player.getItemBySlot(slot);
            if (stack.isEmpty() || !stack.isDamageableItem()) {
                continue;
            }
            int max = stack.getMaxDamage();
            int left = max - stack.getDamageValue();
            String name = stack.getHoverName().getString();
            rows.add(showPercentage.get() ? name + "  " + percent(left, max) + "%" : name + "  " + left);
        }
    }

    /** Package-private for the test: percentage of durability left, never outside 0..100. */
    static int percent(int left, int max) {
        if (max <= 0) {
            return 0;
        }
        return Math.max(0, Math.min(100, left * 100 / max));
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "armor";
        }

        @Override
        public void render(GuiGraphics graphics) {
            LabelPanel.draw(graphics, rows, 4, TOP, background.get());
        }
    }
}
