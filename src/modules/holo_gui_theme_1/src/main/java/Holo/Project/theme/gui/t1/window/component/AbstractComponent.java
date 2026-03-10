package Holo.Project.theme.gui.t1.window.component;

import net.minecraft.client.gui.DrawContext;

/**
 * Базовый класс для компонентов ColorWindow.
 * Портирован из padej.holo.implement.menu.components.AbstractComponent
 */
public abstract class AbstractComponent {

    protected float x;
    protected float y;

    /**
     * Устанавливает позицию компонента.
     * @return this для цепочки вызовов
     */
    public AbstractComponent position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    /**
     * Рендерит компонент.
     */
    public abstract void render(DrawContext context, int mouseX, int mouseY, float delta);

    /**
     * Обработка клика мыши.
     */
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return false;
    }

    /**
     * Обработка отпускания мыши.
     */
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return false;
    }

    /**
     * Обработка перетаскивания мыши.
     */
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        return false;
    }

    /**
     * Обработка прокрутки колёсика.
     */
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        return false;
    }

    /**
     * Обработка ввода символа.
     */
    public boolean charTyped(char chr, int modifiers) {
        return false;
    }

    /**
     * Обработка нажатия клавиши.
     */
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return false;
    }

    /**
     * Проверяет наведение на компонент.
     */
    public boolean isHover(double mouseX, double mouseY) {
        return false;
    }
}

