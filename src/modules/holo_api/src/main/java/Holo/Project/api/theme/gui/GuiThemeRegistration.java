/**
 * Регистрация GUI темы вместе с рендерером.
 *
 * <p>GuiTheme остаётся метаданными, а поведение предоставляется
 * через отдельный renderer.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme.gui;

import Holo.Project.api.theme.GuiTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

public final class GuiThemeRegistration {

    private final GuiTheme theme;
    private final Supplier<GuiThemeRenderer> rendererFactory;

    private GuiThemeRegistration(
        @NotNull GuiTheme theme,
        @Nullable Supplier<GuiThemeRenderer> rendererFactory
    ) {
        this.theme = Objects.requireNonNull(theme, "theme cannot be null");
        this.rendererFactory = rendererFactory;
    }

    /**
     * Регистрация темы только с метаданными (без renderer).
     */
    @NotNull
    public static GuiThemeRegistration metadataOnly(@NotNull GuiTheme theme) {
        return new GuiThemeRegistration(theme, null);
    }

    /**
     * Полная регистрация с renderer factory.
     */
    @NotNull
    public static GuiThemeRegistration withRenderer(
        @NotNull GuiTheme theme,
        @NotNull Supplier<GuiThemeRenderer> rendererFactory
    ) {
        return new GuiThemeRegistration(theme, Objects.requireNonNull(rendererFactory, "rendererFactory cannot be null"));
    }

    /**
     * Метаданные темы.
     */
    @NotNull
    public GuiTheme theme() {
        return theme;
    }

    /**
     * Создаёт renderer, если есть factory.
     */
    @NotNull
    public Optional<GuiThemeRenderer> createRenderer() {
        return rendererFactory != null ? Optional.of(rendererFactory.get()) : Optional.empty();
    }
}
