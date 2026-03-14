package Holo.Project.api.hud;

import java.util.Objects;

/**
 * Позиция HUD элемента на экране.
 *
 * <p>Мутабельный DTO: координаты обновляются при drag & drop
 * без лишних аллокаций на каждый кадр.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see HudElement
 * @see HudManagerService
 */
public final class HudPosition {

    private int x;
    private int y;

    /**
     * Создаёт позицию с указанными координатами.
     *
     * @param x координата X (scaled pixels)
     * @param y координата Y (scaled pixels)
     */
    public HudPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // GETTERS
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Координата X левого верхнего угла элемента.
     *
     * @return x в scaled pixels
     */
    public int x() {
        return x;
    }

    /**
     * Координата Y левого верхнего угла элемента.
     *
     * @return y в scaled pixels
     */
    public int y() {
        return y;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // MUTATION
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Устанавливает обе координаты одновременно.
     *
     * @param x новая X
     * @param y новая Y
     */
    public void set(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Сдвигает позицию на указанное смещение.
     *
     * @param dx смещение по X
     * @param dy смещение по Y
     */
    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    /**
     * Устанавливает X координату.
     *
     * @param x новая X
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Устанавливает Y координату.
     *
     * @param y новая Y
     */
    public void setY(int y) {
        this.y = y;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // UTILITIES
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Создаёт независимую копию этой позиции.
     *
     * @return новый HudPosition с теми же координатами
     */
    public HudPosition copy() {
        return new HudPosition(x, y);
    }

    /**
     * Копирует значения из другой позиции.
     *
     * @param other источник, не null
     */
    public void copyFrom(HudPosition other) {
        Objects.requireNonNull(other, "other cannot be null");
        this.x = other.x;
        this.y = other.y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HudPosition that)) return false;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "HudPosition{x=" + x + ", y=" + y + '}';
    }
}
