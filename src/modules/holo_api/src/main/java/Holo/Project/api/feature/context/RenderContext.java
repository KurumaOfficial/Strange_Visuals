/**
 * Контекст рендеринга для фичи.
 *
 * <p>Расширяет {@link FeatureContext} данными для рендеринга:</p>
 * <ul>
 *   <li>DrawContext — для отрисовки GUI/HUD</li>
 *   <li>tickDelta — для интерполяции анимаций</li>
 *   <li>partialTicks — альтернатива tickDelta</li>
 * </ul>
 *
 * <p>ВАЖНО: В методе onRender запрещены аллокации!</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.context;

import Holo.Project.api.event.EventBus;
import Holo.Project.api.service.ServiceRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public record RenderContext(
    @NotNull MinecraftClient client,
    @NotNull ServiceRegistry services,
    @NotNull EventBus eventBus,
    @NotNull DrawContext drawContext,
    float tickDelta
) {

    public RenderContext {
        Objects.requireNonNull(client, "client cannot be null");
        Objects.requireNonNull(services, "services cannot be null");
        Objects.requireNonNull(eventBus, "eventBus cannot be null");
        Objects.requireNonNull(drawContext, "drawContext cannot be null");
    }

    /**
     * Создаёт RenderContext из FeatureContext.
     *
     * @param featureCtx базовый контекст
     * @param drawContext контекст отрисовки
     * @param tickDelta дельта времени для анимаций
     * @return новый RenderContext
     */
    @NotNull
    public static RenderContext from(
        @NotNull FeatureContext featureCtx,
        @NotNull DrawContext drawContext,
        float tickDelta
    ) {
        return new RenderContext(
            featureCtx.client(),
            featureCtx.services(),
            featureCtx.eventBus(),
            drawContext,
            tickDelta
        );
    }

    /**
     * Ширина экрана.
     *
     * @return ширина в пикселях
     */
    public int screenWidth() {
        return client.getWindow().getScaledWidth();
    }

    /**
     * Высота экрана.
     *
     * @return высота в пикселях
     */
    public int screenHeight() {
        return client.getWindow().getScaledHeight();
    }

    /**
     * Текущий GUI scale.
     *
     * @return масштаб GUI
     */
    public double guiScale() {
        return client.getWindow().getScaleFactor();
    }

    /**
     * Преобразует в базовый FeatureContext.
     *
     * @return FeatureContext без данных рендеринга
     */
    @NotNull
    public FeatureContext toFeatureContext() {
        return new FeatureContext(client, services, eventBus);
    }
}
