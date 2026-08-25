/**
 * Inventory HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/Inventory.java):</h2>
 * <pre>
 * Header bar — заголовок "Inventory" + icon inv.png (8px) в правом углу
 * Item grid  — 27 слотов (9×3), шаг 13px, масштаб 0.5f
 *
 * showHeader  → split-container (header + body) / одиночный контейнер
 * darkenHeader → более тёмный фон header
 *
 * Размеры:
 *   totalWidth     = 123 (1:1 с оригиналом width=123)
 *   headerHeight   = 16
 *   itemPadding    = 4
 *   itemStep       = 13
 *   rows           = 3  (= ceil(27/9))
 *   contentHeight  = 3×13 + 4×2 = 47
 *   totalHeight    = 16 + 47 = 63  (showHeader=true)
 *             or   = 47            (showHeader=false)
 * </pre>
 *
 * <h2>⚠️ MVP-заглушка:</h2>
 * <ul>
 *   <li>Фон: {@code ShapeRenderer.drawRoundedRect} — плоский, без blur</li>
 *   <li>Icon color: hardcoded TEXT_COLOR (TODO F021 — Icons module)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.IconsHudSettings;
import Holo.Project.api.feature.settings.InventoryHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class InventoryHudRenderer implements HudElementRenderer {

    // ═══════════════════════════════════════════════════════════════════════
    // LAYOUT CONSTANTS (1:1 оригинал draggables/Inventory.java)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Фиксированная ширина панели.
     * 1:1 оригинал: super("Inventory", 390, 10, 123, 60, true) — width=123.
     */
    private static final int TOTAL_W = 123;

    /**
     * Высота header-бара.
     * 1:1 оригинал: headerHeight = 16.0F.
     */
    private static final int HEADER_H = 16;

    /**
     * Горизонтальный паддинг для заголовка.
     * 1:1 оригинал: padding = 5.0F.
     */
    private static final float HEADER_PAD = 5f;

    /**
     * Вертикальный отступ текста внутри header (центрирование size-15).
     * 1:1 оригинал: y + 6.5F.
     */
    private static final float HEADER_TEXT_Y = 6.5f;

    /**
     * Размер иконки header (inv.png).
     * 1:1 оригинал: iconSize = 8.0F.
     */
    private static final int ICON_SIZE = 8;

    /**
     * Отступ иконки от правого края и от верха.
     * 1:1 оригинал: iconPadding = 4.0F.
     */
    private static final int ICON_PAD = 4;

    /**
     * Отступ контентной области (предметов) от краёв.
     * 1:1 оригинал: itemPadding = 4.
     */
    private static final int ITEM_PAD = 4;

    /**
     * Шаг сетки по X и Y (пикселей на ячейку).
     * 1:1 оригинал: itemSize = 13.
     */
    private static final int ITEM_STEP = 13;

    /**
     * Количество предметов в ряду.
     * 1:1 оригинал: itemsPerRow = 9.
     */
    private static final int ITEMS_PER_ROW = 9;

    /**
     * Всего предметов (слоты 9–35).
     * 1:1 оригинал: totalItems = 27.
     */
    private static final int TOTAL_ITEMS = 27;

    /**
     * Количество рядов: ceil(27 / 9) = 3.
     */
    private static final int ROWS = (int) Math.ceil((double) TOTAL_ITEMS / ITEMS_PER_ROW);

    /**
     * Высота контентной области: rows × itemStep + itemPadding × 2 = 3×13 + 8 = 47.
     */
    private static final int CONTENT_H = ROWS * ITEM_STEP + ITEM_PAD * 2;

    /** Радиус скругления боксов. */
    private static final float CORNER_RADIUS = 4f;

    /** Масштаб каждого предмета. 1:1 оригинал: Render2DUtil.defaultDrawStack(..., 0.5F). */
    private static final float ITEM_SCALE = 0.5f;

    // ═══════════════════════════════════════════════════════════════════════
    // COLORS — 1:1 DarkPalette (ColorUtil.getRect/getRectDarker/getOutline/getText)
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Цвет фона body: ColorUtil.getRect(0.7F) для Dark palette.
     * DarkPalette.rectColor = 0xFF1B1B22. multAlpha(0.7) → alpha = 178 = 0xB2.
     * TODO: динамический расчёт через ThemeColorService.getPalette().
     */
    private static final int BG_COLOR = 0xB21B1B22;

    /**
     * Тёмный фон header: ColorUtil.getRectDarker(0.9F) для Dark palette.
     * DarkPalette.rectDarkerColor = 0xFF181820. multAlpha(0.9) → alpha = 229 = 0xE5.
     * TODO: динамический расчёт через ThemeColorService.getPalette().
     */
    private static final int BG_DARKER = 0xE5181820;

    /**
     * Цвет outline: ColorUtil.getOutline() для Dark palette.
     * DarkPalette.outlineColor = 0xFF3B3B42.
     * TODO: динамический расчёт через ThemeColorService.getPalette().
     */
    private static final int OUTLINE_COLOR = 0xFF3B3B42;

    /**
     * Цвет текста: ColorUtil.getText() для Dark palette.
     * DarkPalette.textColor = 0xFFD4D4D8.
     * TODO: динамический расчёт через ThemeColorService.getPalette().
     */
    private static final int TEXT_COLOR = 0xFFD4D4D8;

    // ═══════════════════════════════════════════════════════════════════
    // OUTLINE SHAPE CONSTANTS — 1:1 with original blurShape parameters
    // ═══════════════════════════════════════════════════════════════════

    /** Толщина outline — 1:1: .thickness(2.0F) */
    private static final float OUTLINE_THICKNESS = 2f;

    /** Мягкость краёв — 1:1: .softness(1.0F) */
    private static final float EDGE_SOFTNESS = 1f;

    // ═══════════════════════════════════════════════════════════════════════
    // FALLBACK SETTINGS
    // ═══════════════════════════════════════════════════════════════════════

    private static final InventoryHudSettings DEFAULT_SETTINGS = new InventoryHudSettings() {
        @Override public boolean showHeader()   { return true; }
        @Override public boolean darkenHeader() { return true; }
        @Override @NotNull public List<ItemStack> stacks() { return List.of(); }
    };

    private static volatile boolean missingSettingsWarned;

    // ═══════════════════════════════════════════════════════════════════════
    // F021 Icons fallback
    // ═══════════════════════════════════════════════════════════════════════

    /** Fallback когда IconsFeature ещё не загружена — иконки в TEXT_COLOR. */
    private static final IconsHudSettings DEFAULT_ICONS = new IconsHudSettings() {
        @Override public boolean isEnabled()    { return false; }
        @Override public boolean showIcons()    { return true; }
        @Override public boolean coloredIcons() { return false; }
        @Override public boolean iconGradient() { return false; }
        @Override public int     getIconColor() { return TEXT_COLOR; }
    };

    private static volatile boolean missingIconsWarned;

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        return "inventory";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Inventory (Theme 1)";
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) return;

        InventoryHudSettings s    = resolveSettings();
        boolean showHeader        = s.showHeader();
        boolean darkenHeader      = s.darkenHeader();
        List<ItemStack> stacks    = s.stacks();

        // Layout mode: show placeholder even when stacks are empty
        boolean layoutMode = resolveIsLayoutMode();
        if (stacks.isEmpty() && !layoutMode) return;

        FontRenderer font     = Fonts.getSize(15, Fonts.Type.INTER_DEFAULT);
        MatrixStack  matrices = ctx.getMatrices();

        // ── Backgrounds ──────────────────────────────────────────────────────
        if (showHeader) {
            // 1:1 оригинал: split-container: header top-rounded + body bottom-rounded
            int headerBgColor = darkenHeader ? BG_DARKER : BG_COLOR;
            ShapeRenderer.drawRoundedRect(
                matrices, x, y, TOTAL_W, HEADER_H,
                4f, 0f, 4f, 0f,
                headerBgColor);
            // 1:1: outline thickness=2.0F, softness=1.0F, outlineColor=getOutline()
            ShapeRenderer.drawRoundedRectOutline(
                matrices, x, y, TOTAL_W, HEADER_H,
                CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);

            ShapeRenderer.drawRoundedRect(
                matrices, x, y + HEADER_H, TOTAL_W, CONTENT_H,
                0f, 4f, 0f, 4f,
                BG_COLOR);
            // 1:1: outline thickness=2.0F, softness=1.0F
            ShapeRenderer.drawRoundedRectOutline(
                matrices, x, y + HEADER_H, TOTAL_W, CONTENT_H,
                CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
        } else {
            // 1:1: single rounded rect with fill + outline (no header)
            ShapeRenderer.drawRoundedRectOutline(
                matrices, x, y, TOTAL_W, CONTENT_H,
                CORNER_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS, BG_COLOR, OUTLINE_COLOR);
        }

        // ── Header content ────────────────────────────────────────────────────
        if (showHeader) {
            // 1:1 оригинал: Fonts.getSize(15).drawString(matrix, getName(), x+padding, y+6.5F, getText())
            font.drawString(matrices, "Inventory", x + HEADER_PAD, y + HEADER_TEXT_Y, TEXT_COLOR);

            // 1:1 оригинал: image().setTexture("textures/inv.png").render(x+width-iconSize-iconPad, y+4)
            // F021: icon color via Icons module
            HudTextures.drawIcon(
                ctx,
                HudTextures.INV,
                x + TOTAL_W - ICON_SIZE - ICON_PAD,
                y + ICON_PAD,
                ICON_SIZE,
                resolveIconSettings().getIconColor()
            );
        }

        // ── Item grid ─────────────────────────────────────────────────────────
        // 1:1 оригинал: offsetY = showHeader ? headerH + itemPad : itemPad
        //               offsetX = itemPad
        //               for each stack: draw at (x+offsetX, y+offsetY)
        //                               offsetX += itemSize
        //                               if offsetX > width - itemSize → wrap
        int contentTopY = showHeader ? HEADER_H : 0;
        int offsetY = contentTopY + ITEM_PAD;
        int offsetX = ITEM_PAD;

        for (ItemStack stack : stacks) {
            if (!stack.isEmpty()) {
                // 1:1 оригинал: Render2DUtil.defaultDrawStack(context, stack, x+offsetX, y+offsetY, false, true, 0.5F)
                // drawTooltip=false, drawOverlay=true, scale=0.5
                matrices.push();
                matrices.translate(x + offsetX + 1f, y + offsetY + 1f, 0f);
                matrices.scale(ITEM_SCALE, ITEM_SCALE, 1f);
                ctx.drawItem(stack, 0, 0);
                // 1:1: drawOverlay=true — отображает кол-во стака и полоску прочности
                ctx.drawStackOverlay(client.textRenderer, stack, 0, 0);
                matrices.pop();
            }

            offsetX += ITEM_STEP;
            // 1:1 оригинал: if (offsetX > getWidth() - itemSize) → wrap
            if (offsetX > TOTAL_W - ITEM_STEP) {
                offsetY += ITEM_STEP;
                offsetX = ITEM_PAD;
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════

    @NotNull
    private static InventoryHudSettings resolveSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_SETTINGS;
            return core.services().get(InventoryHudSettings.class).orElseGet(() -> {
                if (!missingSettingsWarned) {
                    missingSettingsWarned = true;
                    HoloLogger.warn(
                        "InventoryHudRenderer: InventoryHudSettings service missing; using defaults");
                }
                return DEFAULT_SETTINGS;
            });
        } catch (Exception e) {
            if (!missingSettingsWarned) {
                missingSettingsWarned = true;
                HoloLogger.error(
                    "InventoryHudRenderer: failed to resolve InventoryHudSettings; using defaults", e);
            }
            return DEFAULT_SETTINGS;
        }
    }

    private static volatile boolean layoutModeWarned;

    private static boolean resolveIsLayoutMode() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return false;
            return core.services()
                .get(Holo.Project.api.hud.HudManagerService.class)
                .map(Holo.Project.api.hud.HudManagerService::isLayoutMode)
                .orElseGet(() -> {
                    if (!layoutModeWarned) {
                        layoutModeWarned = true;
                        HoloLogger.warn("InventoryHudRenderer: HudManagerService missing; layout mode disabled");
                    }
                    return false;
                });
        } catch (Exception e) {
            if (!layoutModeWarned) {
                layoutModeWarned = true;
                HoloLogger.error("InventoryHudRenderer: failed to probe HudManagerService", e);
            }
            return false;
        }
    }

    // F021
    private static IconsHudSettings resolveIconSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) return DEFAULT_ICONS;
            return core.services()
                .get(IconsHudSettings.class)
                .orElseGet(() -> {
                    if (!missingIconsWarned) {
                        missingIconsWarned = true;
                        HoloLogger.warn("InventoryHudRenderer: IconsHudSettings missing — using TEXT_COLOR for icons");
                    }
                    return DEFAULT_ICONS;
                });
        } catch (Exception e) {
            if (!missingIconsWarned) {
                missingIconsWarned = true;
                HoloLogger.error("InventoryHudRenderer: failed to resolve IconsHudSettings", e);
            }
            return DEFAULT_ICONS;
        }
    }
}
