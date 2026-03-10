/**
 * Текстуры GUI Theme 1.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.resources;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public final class GuiTextures {

    /** Namespace модуля, в котором хранятся все текстуры GUI Theme 1. */
    private static final String NS = "holo_gui_theme_1";

    public static final Identifier SEARCH   = Identifier.of(NS, "textures/icons/search.png");
    public static final Identifier HOME     = Identifier.of(NS, "textures/icons/home.png");
    public static final Identifier USER     = Identifier.of(NS, "textures/icons/user.png");
    public static final Identifier CHECK    = Identifier.of(NS, "textures/icons/check.png");
    public static final Identifier SETTINGS = Identifier.of(NS, "textures/icons/settings.png");
    public static final Identifier RESET    = Identifier.of(NS, "textures/icons/reset.png");

    /** Иконка удаления (trash, 1:1: textures/trash.png) */
    public static final Identifier TRASH = Identifier.of(NS, "textures/icons/trash.png");
    /** Иконка редактирования (pen, 1:1: textures/edit.png) */
    public static final Identifier EDIT  = Identifier.of(NS, "textures/icons/edit.png");

    /** Стрелка collapse/expand модуля (1:1: textures/modules/arrow.png) */
    public static final Identifier ARROW = Identifier.of(NS, "textures/gui/modules/arrow.png");

    // ═══════════════════════════════════════════════════════════════
    // Иконки категорий (1:1 оригинал: textures/modules/{id}.png)
    // ═══════════════════════════════════════════════════════════════

    public static final Identifier CATEGORY_VISUAL   = Identifier.of(NS, "textures/gui/modules/visuals.png");
    public static final Identifier CATEGORY_RENDER   = Identifier.of(NS, "textures/gui/modules/world.png");
    public static final Identifier CATEGORY_COMBAT   = Identifier.of(NS, "textures/gui/modules/particles.png");
    public static final Identifier CATEGORY_MOVEMENT = Identifier.of(NS, "textures/gui/modules/hud.png");
    public static final Identifier CATEGORY_CLIENT   = Identifier.of(NS, "textures/gui/modules/client.png");
    public static final Identifier CATEGORY_OTHER    = Identifier.of(NS, "textures/gui/modules/other.png");

    /**
     * Возвращает Identifier иконки категории по ID.
     *
     * @param categoryId id категории из GuiCategory (напр. "visual", "render")
     * @return Identifier текстуры или null если нет иконки для этой категории
     */
    @org.jetbrains.annotations.Nullable
    public static Identifier categoryIcon(@org.jetbrains.annotations.NotNull String categoryId) {
        return switch (categoryId) {
            case "visual"   -> CATEGORY_VISUAL;
            case "render"   -> CATEGORY_RENDER;
            case "combat"   -> CATEGORY_COMBAT;
            case "movement" -> CATEGORY_MOVEMENT;
            case "client"   -> CATEGORY_CLIENT;
            case "other"    -> CATEGORY_OTHER;
            default -> null;
        };
    }

    // ═══════════════════════════════════════════════════════════════
    // Tinted texture rendering
    // ═══════════════════════════════════════════════════════════════

    /**
     * Рисует текстуру с ARGB цветовым тинтом (умножение пикселей на цвет).
     *
     * <p>Использует MC 1.21.4 {@code DrawContext.drawTexture} с параметром {@code argbColor}.
     * Вершинный цвет умножается на пиксели текстуры:
     * {@code 0xFFFFFFFF} = оригинальный цвет (без тинта),
     * {@code 0xFF808080} = 50% яркость (серый тинт),
     * {@code 0xFFRRGGBB} = цветовой тинт.</p>
     *
     * @param context   DrawContext
     * @param texture   Identifier текстуры
     * @param x         X позиция
     * @param y         Y позиция
     * @param width     ширина (пиксели)
     * @param height    высота (пиксели)
     * @param argbColor ARGB тинт (0xAARRGGBB)
     */
    public static void drawTintedTexture(
            DrawContext context,
            Identifier texture,
            int x, int y,
            int width, int height,
            int argbColor) {
        context.drawTexture(
            RenderLayer::getGuiTextured,
            texture,
            x, y,
            0.0f, 0.0f,
            width, height,
            width, height,
            argbColor
        );
    }

    private GuiTextures() {
    }
}
