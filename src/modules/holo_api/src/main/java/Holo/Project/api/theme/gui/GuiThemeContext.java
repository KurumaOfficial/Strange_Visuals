/**
 * Контекст GUI темы.
 *
 * <p>Не содержит ссылок на Screen. Все данные извлекаются
 * через RenderContext / MinecraftClient.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme.gui;

import Holo.Project.api.event.EventBus;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.service.ServiceRegistry;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public record GuiThemeContext(
    @NotNull MinecraftClient client,
    @NotNull ServiceRegistry services,
    @NotNull EventBus eventBus,
    int screenWidth,
    int screenHeight,
    double guiScale
) {

    public GuiThemeContext {
        Objects.requireNonNull(client, "client cannot be null");
        Objects.requireNonNull(services, "services cannot be null");
        Objects.requireNonNull(eventBus, "eventBus cannot be null");
    }

    /**
     * Создаёт контекст из RenderContext.
     *
     * @param renderContext контекст рендера
     * @return GUI контекст
     */
    @NotNull
    public static GuiThemeContext from(@NotNull RenderContext renderContext) {
        Objects.requireNonNull(renderContext, "renderContext cannot be null");
        return new GuiThemeContext(
            renderContext.client(),
            renderContext.services(),
            renderContext.eventBus(),
            renderContext.screenWidth(),
            renderContext.screenHeight(),
            renderContext.guiScale()
        );
    }
}
