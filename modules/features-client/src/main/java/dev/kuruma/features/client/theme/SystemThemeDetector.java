package dev.kuruma.features.client.theme;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.UIManager;
import java.awt.Color;

/**
 * Best-effort system dark-mode detection.
 *
 * <p>Uses the Swing system background color as a cross-platform heuristic. Native Windows/macOS
 * detection can be added later; the default Kuruma theme is {@link ThemeMode#DARK} and is not
 * affected by this heuristic.</p>
 */
public final class SystemThemeDetector {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/theme");

    private SystemThemeDetector() {
    }

    /**
     * Returns whether the current system theme appears dark.
     *
     * @return {@code true} for dark, with a logged dark fallback when detection fails
     */
    public static boolean isDarkMode() {
        try {
            Color background = UIManager.getColor("Panel.background");
            if (background == null) {
                LOGGER.warn("System theme color is unavailable; using dark palette");
                return true;
            }
            int brightness = (background.getRed() + background.getGreen() + background.getBlue()) / 3;
            return brightness < 128;
        } catch (RuntimeException exception) {
            LOGGER.warn("System theme detection failed; using dark palette", exception);
            return true;
        }
    }
}
