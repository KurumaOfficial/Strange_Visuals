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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

/**
 * Worn armour and the durability left on each piece.
 *
 * <p>Rebuilt twice a second: durability changes on hits, not every frame, and building the strings
 * per frame would allocate for nothing. Only damageable, non-empty pieces are shown.
 */
public final class ArmorFeature extends Feature {

    private static final int ROW_HEIGHT = 11;
    private static final int PADDING = 4;
    private static final int REBUILD_TICKS = 10;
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
            int left = stack.getMaxDamage() - stack.getDamageValue();
            String name = stack.getHoverName().getString();
            if (showPercentage.get()) {
                int percent = stack.getMaxDamage() == 0 ? 0 : left * 100 / stack.getMaxDamage();
                rows.add(name + "  " + percent + "%");
            } else {
                rows.add(name + "  " + left);
            }
        }
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "armor";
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
            int y = 24 + 6 * ROW_HEIGHT + 5 * ROW_HEIGHT;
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
