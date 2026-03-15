/**
 * Сервис-мост для управления Trinket из {@code MixinInventoryScreen}.
 *
 * <p>Позволяет {@code holo_hooks} взаимодействовать с реализацией Trinket
 * (которая находится в {@code holo_features_part_4}) без прямой зависимости,
 * через {@link Holo.Project.api.core.HoloCoreAccessor#services()}.</p>
 *
 * <h2>Lifecycle:</h2>
 * <ol>
 *   <li>{@code TrinketFeature.onRegister()} регистрирует себя как этот сервис.</li>
 *   <li>{@code MixinInventoryScreen} получает сервис через {@code HoloCoreAccessor}.</li>
 * </ol>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface TrinketRenderService {

    /**
     * @return true если фича включена и активна
     */
    boolean isActive();

    /**
     * Сообщает размеры экрана при открытии инвентаря.
     * 1:1: PhysicsIconRenderer.updateScreenSize.
     */
    void updateScreenSize(int width, int height);

    /**
     * Устанавливает UI-прямоугольники для физической коллизии.
     * Вызывается каждый кадр из MixinInventoryScreen перед render.
     */
    void setUIRects(@NotNull List<TrinketRect> rects);

    /**
     * Основной метод рендера — рисует trail, иконку, частицы.
     * Вызывается из inject TAIL render в MixinInventoryScreen.
     */
    void renderInInventory(@NotNull DrawContext context, int mouseX, int mouseY, float delta);

    /**
     * Обрабатывает нажатие кнопки мыши.
     * 1:1: PhysicsIconRenderer.handleMouseClick.
     */
    void handleMouseClick(double mouseX, double mouseY, int button);

    /**
     * Обрабатывает отпускание кнопки мыши (throw-velocity).
     * 1:1: PhysicsIconRenderer.handleMouseRelease.
     */
    void handleMouseRelease(double mouseX, double mouseY, int button);

    /**
     * Обрабатывает перетаскивание мыши.
     * 1:1: PhysicsIconRenderer.handleMouseDrag.
     */
    void handleMouseDrag(double mouseX, double mouseY, int button,
                         double deltaX, double deltaY);

    /**
     * Проверяет, находится ли курсор над иконкой.
     * Используется для блокировки кликов по слотам инвентаря под иконкой.
     */
    boolean isMouseOver(double mouseX, double mouseY);
}
