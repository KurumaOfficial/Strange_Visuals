package dev.kuruma.features.hud.inventory;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfCorners;
import dev.kuruma.render.text.KurumaFontFamily;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible Inventory renderer.
 *
 * <p>Default path: a fixed 123×63 panel with a 16 px header and a 9×3 grid of the 27 main-inventory
 * slots. Items are drawn at half size ({@code 8×8} GUI pixels) with their stack decorations, matching
 * Soup's {@code defaultDrawStack(..., 0.5F)}.</p>
 */
final class InventoryRenderer {
    static final int DEFAULT_WIDTH = 123;
    static final int DEFAULT_HEIGHT = 60;
    static final int HEADER_HEIGHT = 16;
    static final int ITEMS_PER_ROW = 9;
    static final int TOTAL_ITEMS = 27;
    static final int ITEM_STEP = 13;
    static final int ITEM_PADDING = 4;
    static final int CONTENT_HEIGHT = (TOTAL_ITEMS / ITEMS_PER_ROW) * ITEM_STEP + ITEM_PADDING * 2;
    static final float ITEM_SCALE = 0.5f;
    static final float PADDING = 5.0f;
    static final float ICON_SIZE = 8.0f;

    private static final Identifier INVENTORY_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        "textures/hud/inventory/inv.png"
    );

    private final InventorySettings settings;
    private final InventoryState state;
    private final ThemeService theme;
    private final IconStyle iconStyle;
    private final String headerText;

    InventoryRenderer(
        InventorySettings settings,
        InventoryState state,
        ThemeService theme,
        LocalizationService localization,
        IconStyle iconStyle
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
        Objects.requireNonNull(localization, "localization");
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
        this.headerText = localization.get("module.inventory.name");
    }

    static int contentTop(boolean showHeader) {
        return showHeader ? HEADER_HEIGHT : 0;
    }

    static int panelHeight(boolean showHeader) {
        return contentTop(showHeader) + CONTENT_HEIGHT;
    }

    static int slotX(int index) {
        return ITEM_PADDING + index % ITEMS_PER_ROW * ITEM_STEP;
    }

    static int slotY(int index) {
        return ITEM_PADDING + index / ITEMS_PER_ROW * ITEM_STEP;
    }

    void reset() {
        state.reset();
    }

    void render(GuiGraphics graphics, int x, int y) {
        Minecraft minecraft = Minecraft.getInstance();
        List<ItemStack> stacks = state.stacks();
        boolean chat = minecraft.screen instanceof ChatScreen;
        boolean populated = false;
        for (int i = 0; i < stacks.size(); i++) {
            if (!stacks.get(i).isEmpty()) {
                populated = true;
                break;
            }
        }
        if (!populated && !chat) {
            return;
        }

        boolean showHeader = settings.showHeader();
        ThemePalette palette = theme.palette();
        if (showHeader) {
            drawHeader(graphics, x, y, palette);
            drawPanel(
                graphics,
                x,
                y + HEADER_HEIGHT,
                DEFAULT_WIDTH,
                CONTENT_HEIGHT,
                palette,
                SdfCorners.BOTTOM_LEFT | SdfCorners.BOTTOM_RIGHT
            );
        } else {
            drawPanel(graphics, x, y, DEFAULT_WIDTH, CONTENT_HEIGHT, palette, SdfCorners.ALL);
        }

        int top = contentTop(showHeader);
        for (int i = 0; i < stacks.size(); i++) {
            ItemStack stack = stacks.get(i);
            if (stack.isEmpty()) {
                continue;
            }
            graphics.pose().pushMatrix();
            graphics.pose().translate(
                x + slotX(i) + 1.0f,
                y + top + slotY(i) + 1.0f
            );
            graphics.pose().scale(ITEM_SCALE, ITEM_SCALE);
            graphics.renderItem(stack, 0, 0);
            graphics.renderItemDecorations(minecraft.font, stack, 0, 0);
            graphics.pose().popMatrix();
        }
    }

    private void drawPanel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        ThemePalette palette,
        int cornerMask
    ) {
        int fill = HudPaint.multiplyAlpha(palette.rectColor(), 0.7f);
        KurumaRender.gradientRoundedRectCorners(
            graphics,
            x,
            y,
            width,
            height,
            4,
            0.5f,
            cornerMask,
            fill,
            fill,
            fill,
            fill
        );
        KurumaRender.outlineRoundedRectCorners(
            graphics,
            x,
            y,
            width,
            height,
            4,
            1.0f,
            cornerMask,
            palette.outlineColor()
        );
    }

    private void drawHeader(GuiGraphics graphics, float x, float y, ThemePalette palette) {
        int fill = settings.darkenHeader()
            ? HudPaint.multiplyAlpha(palette.rectDarkerColor(), 0.9f)
            : HudPaint.multiplyAlpha(palette.rectColor(), 0.7f);
        int corners = SdfCorners.TOP_LEFT | SdfCorners.TOP_RIGHT;
        KurumaRender.gradientRoundedRectCorners(
            graphics,
            x,
            y,
            DEFAULT_WIDTH,
            HEADER_HEIGHT,
            4,
            0.5f,
            corners,
            fill,
            fill,
            fill,
            fill
        );
        KurumaRender.outlineRoundedRectCorners(
            graphics,
            x,
            y,
            DEFAULT_WIDTH,
            HEADER_HEIGHT,
            4,
            1.0f,
            corners,
            palette.outlineColor()
        );
        KurumaRender.text(
            graphics,
            headerText,
            Math.round(x + PADDING),
            (int) (y + 5.0f),
            palette.textColor(),
            15,
            KurumaFontFamily.INTER
        );
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            INVENTORY_ICON,
            Math.round(x + DEFAULT_WIDTH - ICON_SIZE - 4.0f),
            Math.round(y + 4.0f),
            0.0f,
            0.0f,
            Math.round(ICON_SIZE),
            Math.round(ICON_SIZE),
            32,
            32,
            32,
            32,
            iconStyle.color(theme)
        );
    }
}
