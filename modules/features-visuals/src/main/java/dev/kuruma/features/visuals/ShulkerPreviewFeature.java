package dev.kuruma.features.visuals;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.ItemPreview;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;

/**
 * Strange Visuals' Shulker Preview. Hovering a shulker box in a container screen shows its 27
 * slots in a panel by the mouse instead of the tooltip: the reference's background picture, an
 * accent dash in the theme's main colour, the name, a thin line, and rounded slots outlined in the
 * main colour where they hold something. The panel glides to the mouse, fades and grows a little as
 * it appears. A dropped shulker box holding items lies a third bigger and tinted green.
 *
 * <p>The reference stretches its whole 256-pixel background picture over the panel, so only the
 * top-left part with the drawn grid shows, under the slots; that is kept.
 */
public final class ShulkerPreviewFeature extends Feature implements ItemPreview {

    private static final int COLUMNS = 9;
    private static final int ROWS = 3;
    private static final int SLOT = 18;
    private static final int PADDING = 4;
    private static final GuiTexture BACKGROUND = GuiTexture.classpath("/assets/kuruma/textures/shulker_preview/background.png");
    /** The reference's tint: each colour channel 0.72 of the way to (85, 255, 115), on a white model. */
    private static final int DROPPED_TINT = 0xFF85FF9A;

    private final List<ItemStack> items = new ArrayList<>();
    private Overrides overrides;
    private ClientTheme theme;
    private Component title = Component.empty();
    private float x;
    private float y;
    private float width;
    private float height;
    private float alpha;
    private float targetX;
    private float targetY;
    private float targetWidth;
    private float targetHeight;
    private float targetAlpha;
    private boolean placed;
    private long lastFrame;

    public ShulkerPreviewFeature() {
        super("shulkerpreview", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.ITEM_PREVIEW, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.ITEM_PREVIEW);
        }
        overrides = null;
        alpha = 0;
        placed = false;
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
        Minecraft minecraft = Minecraft.getInstance();
        long now = System.nanoTime();
        float frames = lastFrame == 0 ? 1 : Math.min(60, (now - lastFrame) / (1_000_000_000f / 60f));
        lastFrame = now;
        target(minecraft.font, hovered, mouseX, mouseY, graphics.guiWidth());
        boolean showing = targetAlpha > alpha;
        float move = showing ? 0.26f : 0.18f;
        x = ease(x, targetX, move, frames);
        y = ease(y, targetY, move, frames);
        width = ease(width, targetWidth, move, frames);
        height = ease(height, targetHeight, move, frames);
        alpha = ease(alpha, targetAlpha, showing ? 0.24f : 0.16f, frames);
        if (alpha <= 0.01f && targetAlpha <= 0) {
            alpha = 0;
            placed = false;
            return;
        }
        draw(graphics, minecraft.font);
    }

    /** Where the panel heads this frame: by the mouse over a shulker box, otherwise away. */
    private void target(Font font, ItemStack hovered, int mouseX, int mouseY, int screenWidth) {
        ItemContainerContents contents = shulker(hovered) ? hovered.get(DataComponents.CONTAINER) : null;
        if (contents == null) {
            targetAlpha = 0;
            return;
        }
        items.clear();
        contents.stream().forEach(stack -> items.add(stack.copy()));
        while (items.size() < COLUMNS * ROWS) {
            items.add(ItemStack.EMPTY);
        }
        title = hovered.getHoverName();
        float panelWidth = Math.max(COLUMNS * SLOT + PADDING * 2 + 2, font.width(title) + PADDING * 2 + 6);
        float panelHeight = ROWS * SLOT + PADDING * 2 + 14 + 4;
        float panelX = mouseX + 12f;
        float panelY = mouseY - panelHeight - 4f;
        if (panelX + panelWidth > screenWidth) {
            panelX = screenWidth - panelWidth - 2f;
        }
        if (panelY < 2f) {
            panelY = mouseY + 12f;
        }
        targetX = panelX;
        targetY = panelY;
        targetWidth = panelWidth;
        targetHeight = panelHeight;
        targetAlpha = 1;
        if (!placed || alpha <= 0.01f) {
            x = targetX;
            y = targetY;
            width = targetWidth;
            height = targetHeight;
            placed = true;
        }
    }

    private void draw(GuiGraphics graphics, Font font) {
        Palette palette = theme.palette();
        int left = Math.round(x);
        int top = Math.round(y);
        int panelWidth = Math.round(width);
        int panelHeight = Math.round(height);
        float centerX = left + panelWidth / 2f;
        float centerY = top + panelHeight / 2f;
        float t = 1 - alpha;
        float scale = 0.96f + 0.04f * (1 - t * t * t);
        graphics.pose().pushMatrix();
        graphics.pose().translate(centerX, centerY);
        graphics.pose().scale(scale, scale);
        graphics.pose().translate(-centerX, -centerY);
        Draw.sprite(graphics, BACKGROUND, left, top, panelWidth, panelHeight, with(0xFFFFFF, 255));
        int main = palette.guiRect();
        Draw.insetRect(graphics, left + 6, top + 4, Math.min(44, panelWidth - 12), 2, 1, 1, with(main, 210));
        graphics.drawString(font, title, left + PADDING, top + 6, with(palette.text(), 235), true);
        Draw.insetRect(graphics, left + PADDING, top + 14, panelWidth - PADDING * 2, 1.2f, 0.6f, 1, with(palette.text(), 42));
        for (int row = 0; row < ROWS; row++) {
            for (int column = 0; column < COLUMNS; column++) {
                ItemStack stack = items.get(row * COLUMNS + column);
                int slotX = left + PADDING + column * SLOT;
                int slotY = top + PADDING + 18 + row * SLOT;
                Draw.insetRect(graphics, slotX, slotY, SLOT - 1, SLOT - 1, 4, 1, with(palette.mainGui(), 120));
                Draw.insetBorder(graphics, slotX, slotY, SLOT - 1, SLOT - 1, 4, 0.8f,
                    stack.isEmpty() ? with(palette.text(), 34) : with(main, 96));
                if (!stack.isEmpty()) {
                    graphics.renderItem(stack, slotX + 1, slotY + 1);
                    graphics.renderItemDecorations(font, stack, slotX + 1, slotY + 1);
                }
            }
        }
        graphics.pose().popMatrix();
    }

    /** {@code color} with alpha {@code alpha} at the panel's fade, as the reference's replAlpha. */
    private int with(int color, int alphaValue) {
        return Math.round(alphaValue * alpha) << 24 | color & 0xFFFFFF;
    }

    /** The reference's per-frame approach at 60 frames a second, over {@code frames} frames. */
    private static float ease(float from, float to, float perFrame, float frames) {
        return to + (from - to) * (float) Math.pow(1 - perFrame, frames);
    }
}
