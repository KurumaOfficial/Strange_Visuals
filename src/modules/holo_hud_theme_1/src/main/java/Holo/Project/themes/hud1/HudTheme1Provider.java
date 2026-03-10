/**
 * Провайдер HUD темы 1.
 *
 * <p>Публикует {@link HudTheme1} через entrypoint {@code holo:theme_hud}.
 * Неподдержанные HUD-элементы продолжают рендериться через vanilla fallback
 * в {@code HudManager}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1;

import Holo.Project.api.theme.HudTheme;
import Holo.Project.api.theme.HudThemeProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class HudTheme1Provider implements HudThemeProvider {

    @Override
    @NotNull
    public List<HudTheme> provideThemes() {
        return List.of(new HudTheme1());
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_hud_theme_1";
    }
}
