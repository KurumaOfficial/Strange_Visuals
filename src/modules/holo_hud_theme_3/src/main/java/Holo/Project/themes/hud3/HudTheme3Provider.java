/**
 * Провайдер HUD темы 3 — в разработке.
 *
 * <p>TODO: реализовать renderer'ы и зарегистрировать тему.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud3;

import Holo.Project.api.theme.HudTheme;
import Holo.Project.api.theme.HudThemeProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class HudTheme3Provider implements HudThemeProvider {

    @Override
    @NotNull
    public List<HudTheme> provideThemes() {
        // TODO: добавить реальную тему
        return List.of();
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_hud_theme_3";
    }
}
