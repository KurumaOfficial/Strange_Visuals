/**
 * Базовый класс для GUI компонентов.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

public abstract class BaseComponent implements GuiComponent {

    protected float x;
    protected float y;
    protected float width;
    protected float height;

    public BaseComponent position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public BaseComponent size(float width, float height) {
        this.width = width;
        this.height = height;
        return this;
    }

    // ═══════════════════════════════════════════════════════════════
    // Геттеры
    // ═══════════════════════════════════════════════════════════════

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }
}
