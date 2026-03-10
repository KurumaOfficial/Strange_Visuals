/**
 * Абстрактное всплывающее окно.
 *
 * <p>Обеспечивает:</p>
 * <ul>
 *   <li>Позиционирование и размер</li>
 *   <li>Перетаскивание (draggable)</li>
 *   <li>Анимации открытия/закрытия (scale)</li>
 *   <li>Базовый рендеринг с масштабированием</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.window;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.theme.gui.t1.component.BaseComponent;
import Holo.Project.theme.gui.t1.util.Animations;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

/**
 * Базовый класс для всплывающих окон.
 */
public abstract class AbstractWindow extends BaseComponent {

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    /** Флаг перетаскивания */
    protected boolean dragging = false;

    /** Возможность перетаскивания (1:1 с оригиналом: дефолт false) */
    protected boolean draggable = false;

    /** Смещение при перетаскивании */
    protected int dragOffsetX = 0;
    protected int dragOffsetY = 0;

    /** Анимация масштаба (открытие/закрытие) */
    protected final Animation scaleAnimation = Animations.decelerate(200, 1.0);

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    protected AbstractWindow() {
        scaleAnimation.setDirection(Direction.FORWARDS);
    }

    // ═══════════════════════════════════════════════════════════════
    // Fluent API
    // ═══════════════════════════════════════════════════════════════

    /**
     * Устанавливает возможность перетаскивания.
     *
     * @param draggable true если окно можно перетаскивать
     * @return this
     */
    public AbstractWindow draggable(boolean draggable) {
        this.draggable = draggable;
        return this;
    }

    /**
     * Устанавливает размер окна.
     *
     * @param width  ширина
     * @param height высота
     * @return this
     */
    public AbstractWindow size(float width, float height) {
        this.width = width;
        this.height = height;
        return this;
    }

    /**
     * Устанавливает позицию окна.
     *
     * @param x координата X
     * @param y координата Y
     * @return this
     */
    public AbstractWindow position(float x, float y) {
        this.x = x;
        this.y = y;
        return this;
    }

    // ═══════════════════════════════════════════════════════════════
    // Lifecycle
    // ═══════════════════════════════════════════════════════════════

    /**
     * Запускает анимацию закрытия.
     */
    public void startCloseAnimation() {
        scaleAnimation.setDirection(Direction.BACKWARDS);
    }

    /**
     * Проверяет, завершена ли анимация закрытия.
     *
     * @return true если окно полностью закрыто
     */
    public boolean isCloseAnimationFinished() {
        return scaleAnimation.isFinished(Direction.BACKWARDS);
    }

    /**
     * Проверяет, наведена ли мышь на окно.
     *
     * @param mouseX позиция мыши X
     * @param mouseY позиция мыши Y
     * @return true если мышь над окном
     */
    public boolean isHovered(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Обработка перетаскивания
        if (dragging && draggable) {
            x = mouseX + dragOffsetX;
            y = mouseY + dragOffsetY;

            // Ограничиваем экраном
            MinecraftClient client = MinecraftClient.getInstance();
            int screenWidth = client.getWindow().getScaledWidth();
            int screenHeight = client.getWindow().getScaledHeight();
            x = Math.max(0, Math.min(x, screenWidth - width));
            y = Math.max(0, Math.min(y, screenHeight - height));
        }

        // Применяем масштаб для анимации
        float scale = scaleAnimation.getOutputFloat();
        if (scale <= 0.01f) {
            return; // Не рендерим если полностью закрыто
        }

        MatrixStack matrices = context.getMatrices();
        float centerX = x + width / 2.0f;
        float centerY = y + height / 2.0f;

        matrices.push();
        matrices.translate(centerX, centerY, 0);
        matrices.scale(scale, scale, 1.0f);
        matrices.translate(-centerX, -centerY, 0);

        drawWindow(context, mouseX, mouseY, delta);

        matrices.pop();
    }

    /**
     * Отрисовывает содержимое окна.
     * Вызывается внутри масштабированного контекста.
     *
     * @param context контекст рисования
     * @param mouseX  позиция мыши X
     * @param mouseY  позиция мыши Y
     * @param delta   дельта времени
     */
    protected abstract void drawWindow(DrawContext context, int mouseX, int mouseY, float delta);

    // ═══════════════════════════════════════════════════════════════
    // Input
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (isHovered(mouseX, mouseY) && button == 0 && draggable) {
            dragging = true;
            dragOffsetX = (int) (x - mouseX);
            dragOffsetY = (int) (y - mouseY);
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
        return true;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        return dragging;
    }

    // ═══════════════════════════════════════════════════════════════
    // Геттеры
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает анимацию масштаба.
     */
    public Animation getScaleAnimation() {
        return scaleAnimation;
    }
}
