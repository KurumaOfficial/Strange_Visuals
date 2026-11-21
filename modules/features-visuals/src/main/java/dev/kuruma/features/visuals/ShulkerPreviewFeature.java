package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ItemPreview;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiOverlays;
import dev.kuruma.api.gui.ItemPreviewView;
import dev.kuruma.api.service.ServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;

/**
 * Strange Visuals' Shulker Preview. Hovering a shulker box in a container screen shows its 27
 * slots by the mouse instead of the tooltip, drawn by the active GUI style in its own look
 * ({@link GuiOverlays}); a dropped shulker box holding items lies a third bigger and tinted green.
 * This feature only finds the box and its contents.
 */
public final class ShulkerPreviewFeature extends Feature implements ItemPreview, ItemPreviewView {

    private static final int COLUMNS = 9;
    private static final int ROWS = 3;
    /** The reference's tint: each colour channel 0.72 of the way to (85, 255, 115), on a white model. */
    private static final int DROPPED_TINT = 0xFF85FF9A;

    private final List<ItemStack> items = new ArrayList<>();
    private final List<ItemStack> shown = java.util.Collections.unmodifiableList(items);
    private Overrides overrides;
    private GuiOverlays overlays;
    private Component title = Component.empty();

    public ShulkerPreviewFeature() {
        super("shulkerpreview", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overlays = services.require(GuiOverlays.class);
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.ITEM_PREVIEW, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.ITEM_PREVIEW);
        }
        overrides = null;
    }

    private static boolean shulker(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof BlockItem block && block.getBlock() instanceof ShulkerBoxBlock;
    }

    private static boolean holdsItems(ItemStack stack) {
        ItemContainerContents contents = stack.get(DataComponents.CONTAINER);
        return shulker(stack) && contents != null && contents.nonEmptyItems().iterator().hasNext();
    }

    @Override
    public boolean replacesTooltip(ItemStack stack) {
        return shulker(stack);
    }

    @Override
    public float droppedScale(ItemStack stack, boolean onGround) {
        return onGround && holdsItems(stack) ? 1.34f : 1;
    }

    @Override
    public int droppedTint(ItemStack stack, boolean onGround) {
        return onGround && holdsItems(stack) ? DROPPED_TINT : -1;
    }

    @Override
    public void render(GuiGraphics graphics, ItemStack hovered, int mouseX, int mouseY) {
        ItemContainerContents contents = shulker(hovered) ? hovered.get(DataComponents.CONTAINER) : null;
        if (contents != null) {
            items.clear();
            contents.stream().forEach(items::add);
            while (items.size() < COLUMNS * ROWS) {
                items.add(ItemStack.EMPTY);
            }
            title = hovered.getHoverName();
        }
        if (overlays != null) {
            overlays.drawItemPreview(graphics, contents == null ? null : this, mouseX, mouseY);
        }
    }

    @Override
    public Component title() {
        return title;
    }

    @Override
    public List<ItemStack> items() {
        return shown;
    }

    @Override
    public int columns() {
        return COLUMNS;
    }
}
