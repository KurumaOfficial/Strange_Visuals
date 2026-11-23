package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ItemPreview;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.gui.GuiOverlays;
import dev.kuruma.api.gui.ItemPreviewView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;

/**
 * Shows a hovered shulker box's 27 slots in place of its tooltip, either on hover or while a binding
 * is held. The active GUI style draws the panel through {@link GuiOverlays}. A dropped shulker box
 * containing items is drawn a third bigger and tinted green.
 */
public final class ShulkerPreviewFeature extends Feature implements ItemPreview, ItemPreviewView {

    enum PreviewMode { ALWAYS, HOLD }

    private static final int COLUMNS = 9;
    private static final int ROWS = 3;
    /** The reference's tint: each colour channel 0.72 of the way to (85, 255, 115), on a white model. */
    private static final int DROPPED_TINT = 0xFF85FF9A;

    private final EnumSetting<PreviewMode> previewMode = settings()
        .enumValue("previewmode", PreviewMode.class, PreviewMode.ALWAYS);
    private final KeyBindSetting previewKey = settings().when(() -> previewMode.value() == PreviewMode.HOLD)
        .keyBind("previewkey", KeyBindSetting.UNBOUND);
    private final Predicate<KeyBindSetting> bindingHeld;
    private final List<ItemStack> items = new ArrayList<>();
    private final List<ItemStack> shown = java.util.Collections.unmodifiableList(items);
    private Overrides overrides;
    private GuiOverlays overlays;
    private Component title = Component.empty();

    public ShulkerPreviewFeature() {
        this(key -> {
            Minecraft minecraft = Minecraft.getInstance();
            return minecraft.isWindowActive() && key.isDown(minecraft.getWindow());
        });
    }

    ShulkerPreviewFeature(Predicate<KeyBindSetting> bindingHeld) {
        super("shulkerpreview", FeatureCategory.CLIENT);
        this.bindingHeld = bindingHeld;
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
        return previewContents(stack) != null;
    }

    private ItemContainerContents previewContents(ItemStack stack) {
        if (!shulker(stack)) {
            return null;
        }
        ItemContainerContents contents = stack.get(DataComponents.CONTAINER);
        if (contents == null || previewMode.value() == PreviewMode.ALWAYS) {
            return contents;
        }
        return previewKey.isBound() && bindingHeld.test(previewKey) ? contents : null;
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
        ItemContainerContents contents = previewContents(hovered);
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
