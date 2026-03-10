/**
 * Desktop/OS-backed implementation of {@link Holo.Project.api.theme.SystemThemeService}.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.theme;

import Holo.Project.api.theme.SystemThemeService;
import Holo.Project.api.util.HoloLogger;

import javax.swing.UIManager;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

public final class SystemThemeServiceImpl implements SystemThemeService {

    private boolean windowsThemeProbeFailureLogged = false;
    private boolean macThemeProbeFailureLogged = false;
    private boolean swingThemeProbeFailureLogged = false;

    @Override
    public boolean isSystemDarkMode() {
        String osName = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);

        if (osName.contains("win")) {
            Boolean isDark = probeWindowsDarkMode();
            if (isDark != null) {
                return isDark;
            }
        }

        if (osName.contains("mac")) {
            Boolean isDark = probeMacDarkMode();
            if (isDark != null) {
                return isDark;
            }
        }

        Boolean isDark = probeSwingDarkMode();
        return isDark != null && isDark;
    }

    private Boolean probeWindowsDarkMode() {
        try {
            Process process = new ProcessBuilder(
                "reg",
                "query",
                "HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize",
                "/v",
                "AppsUseLightTheme"
            ).start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.contains("AppsUseLightTheme")) {
                        return line.contains("0x0");
                    }
                }
            }
        } catch (Exception e) {
            if (!windowsThemeProbeFailureLogged) {
                windowsThemeProbeFailureLogged = true;
                HoloLogger.debug("SystemThemeService: Windows dark-mode probe failed, falling back to secondary detection", e);
            }
        }
        return null;
    }

    private Boolean probeMacDarkMode() {
        try {
            Process process = new ProcessBuilder("defaults", "read", "-g", "AppleInterfaceStyle").start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String result = reader.readLine();
                return result != null && result.trim().equalsIgnoreCase("Dark");
            }
        } catch (Exception e) {
            if (!macThemeProbeFailureLogged) {
                macThemeProbeFailureLogged = true;
                HoloLogger.debug("SystemThemeService: macOS dark-mode probe failed, falling back to secondary detection", e);
            }
        }
        return null;
    }

    private Boolean probeSwingDarkMode() {
        try {
            Color bgColor = UIManager.getColor("Panel.background");
            if (bgColor != null) {
                int brightness = (bgColor.getRed() + bgColor.getGreen() + bgColor.getBlue()) / 3;
                return brightness < 128;
            }
        } catch (Exception e) {
            if (!swingThemeProbeFailureLogged) {
                swingThemeProbeFailureLogged = true;
                HoloLogger.debug("SystemThemeService: Swing dark-mode probe failed, falling back to light mode", e);
            }
        }
        return null;
    }
}
