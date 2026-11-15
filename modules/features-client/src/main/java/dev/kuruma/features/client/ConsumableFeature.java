package dev.kuruma.features.client;

import dev.kuruma.api.client.HudElement;
import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.render.KurumaRender;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix3x2fStack;

/**
 * Consumable: how many useful items the player carries.
 *
 * <p>The inventory is scanned twice a second, not per frame, and the counts are stored in an array
 * with a fixed order. Each item owns one {@link ItemStack}; only its count is changed, so rendering
 * neither allocates stacks nor maps. Item icons and their count overlays are vanilla's own renderer.
 */
public final class ConsumableFeature extends Feature {

    private static final int REBUILD_TICKS = 10;
    private static final int PANEL_X = 400;
    private static final int PANEL_Y = 200;
    private static final int PADDING = 3;
    private static final float ICON_SIZE = 16.0f;

    private final MultiSelectSetting<ConsumableItem> itemTypes = settings().multiSelect(
        "itemtypes",
        ConsumableItem.class,
        List.of(ConsumableItem.values()),
        List.of(
            ConsumableItem.GOLDEN_APPLE,
            ConsumableItem.ENCHANTED_GOLDEN_APPLE,
            ConsumableItem.TOTEM_OF_UNDYING,
            ConsumableItem.ENDER_PEARL
        )
    );
    private final EnumSetting<ConsumableLayout> layout =
        settings().enumValue("layout", ConsumableLayout.class, ConsumableLayout.LINE);
    private final BooleanSetting showCount = settings().bool("showcount", true);
    private final FloatSetting scale = settings().floating("scale", 1.0f, 0.5f, 2.0f);
    private final BooleanSetting background = settings().bool("showbackground", true);
    private final HudElement element = new Element();
    private final int[] counts = new int[ConsumableItem.values().length];
    private final List<ConsumableItem> visible = new ArrayList<>(ConsumableItem.values().length);
    private int sinceRebuild = REBUILD_TICKS;

    public ConsumableFeature() {
        super("consumable", FeatureCategory.HUD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(HudRenderer.class).add(element);
        sinceRebuild = REBUILD_TICKS;
        rebuild();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(HudRenderer.class).remove(element);
        visible.clear();
        Arrays.fill(counts, 0);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (++sinceRebuild >= REBUILD_TICKS) {
            sinceRebuild = 0;
            rebuild();
        }
    }

    /** The items shown by the last rebuild, in selection order. Read-only. */
    List<ConsumableItem> visibleView() {
        return List.copyOf(visible);
    }

    private void rebuild() {
        visible.clear();
        Arrays.fill(counts, 0);
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        Inventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.isEmpty()) {
                continue;
            }
            ConsumableItem type = typeOf(stack.getItem());
            if (type != null) {
                counts[type.ordinal()] += stack.getCount();
            }
        }
        for (ConsumableItem type : itemTypes.value().selected()) {
            int count = counts[type.ordinal()];
            if (count > 0) {
                type.stack().setCount(count);
                visible.add(type);
            }
        }
    }

    private static ConsumableItem typeOf(Item item) {
        for (ConsumableItem candidate : ConsumableItem.values()) {
            if (candidate.item() == item) {
                return candidate;
            }
        }
        return null;
    }

    private final class Element implements HudElement {

        @Override
        public String id() {
            return "consumable";
        }

        @Override
        public void render(GuiGraphics graphics) {
            if (visible.isEmpty()) {
                return;
            }
            ConsumableLayout mode = layout.value();
            float scaleValue = scale.get();
            float itemSize = ICON_SIZE * scaleValue + 2.0f;
            int count = visible.size();
            int columns = ConsumableLayoutModel.columns(mode, count);
            int rows = ConsumableLayoutModel.rows(mode, count, columns);
            int width = ConsumableLayoutModel.panelWidth(columns, itemSize, PADDING);
            int height = ConsumableLayoutModel.panelHeight(rows, itemSize, PADDING);
            int x = Math.max(3, Math.min(PANEL_X, graphics.guiWidth() - width - 3));
            int y = Math.max(3, Math.min(PANEL_Y, graphics.guiHeight() - height - 3));
            if (background.get()) {
                KurumaRender.roundedRect(graphics, x, y, width, height, HudStyle.RADIUS, HudStyle.SOFTNESS,
                    HudStyle.BACKGROUND);
            }
            Font font = Minecraft.getInstance().font;
            Matrix3x2fStack pose = graphics.pose();
            for (int index = 0; index < count; index++) {
                int column = index % columns;
                int row = index / columns;
                ItemStack stack = visible.get(index).stack();
                pose.pushMatrix();
                pose.translate(x + PADDING + column * itemSize, y + PADDING + row * itemSize);
                pose.scale(scaleValue, scaleValue);
                graphics.renderItem(stack, 0, 0);
                if (showCount.get()) {
                    graphics.renderItemDecorations(font, stack, 0, 0);
                }
                pose.popMatrix();
            }
        }
    }
}
