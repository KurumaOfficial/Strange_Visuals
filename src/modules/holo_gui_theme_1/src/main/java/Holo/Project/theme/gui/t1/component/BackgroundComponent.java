/**
 * Фон окна GUI Theme 1.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import net.minecraft.client.gui.DrawContext;

public final class BackgroundComponent extends BaseComponent {

    private SearchComponent searchComponent;
    private String title = "";

    public void setSearchComponent(SearchComponent searchComponent) {
        this.searchComponent = searchComponent;
    }

    public void setTitle(String title) {
        this.title = title != null ? title : "";
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Основной фон с outline и скруглением (как в оригинале)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, width, height,
            4.0f, 2.0f, 1.0f,
            GuiColors.MAIN_GUI_COLOR,
            GuiColors.OUTLINE_COLOR
        );

        // Разделители (левая колонка/верхняя панель) — 1:1 с оригиналом
        int separatorColor = GuiColors.withAlpha(GuiColors.OUTLINE_COLOR, 0.5f);
        // Вертикальный разделитель: x+32, от y+28, высота 207px (оригинал: hardcoded 207.0)
        context.fill((int) (x + 32.0f), (int) (y + 28.0f), (int) (x + 33.0f), (int) (y + 28.0f + 207.0f),
            separatorColor);
        // Горизонтальный разделитель: от x+1, y+27, ширина 321px (оригинал: hardcoded 321.0)
        context.fill((int) (x + 1.0f), (int) (y + 27.0f), (int) (x + 1.0f + 321.0f), (int) (y + 28.0f),
            separatorColor);

        // Заголовок категории
        float categoryOffsetX = 0.0f;
        if (searchComponent != null) {
            categoryOffsetX = searchComponent.animationProgress() * 61.0f;
        }

        FontRenderer font = Fonts.getSize(14);
        float titleWidth = font.getStringWidth(title);
        float backgroundWidth = titleWidth + 8.0f;
        float backgroundX = x + 60.0f + categoryOffsetX;

        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            backgroundX, y + 5.0f, backgroundWidth, 17.0f,
            3.0f, 2.0f, 1.0f,
            GuiColors.getGuiRectColor(0.5f),
            GuiColors.OUTLINE_COLOR
        );

        // 1:1 оригинал: Fonts.getSize(14).drawString(matrix, title, centeredX, y + 12.0F, ColorUtil.getDescription())
        font.drawString(context.getMatrices(), title, backgroundX + 4.0f, y + 12.0f,
            GuiColors.DESCRIPTION_COLOR);
    }
}
