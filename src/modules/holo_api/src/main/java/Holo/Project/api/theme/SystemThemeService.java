/**
 * Platform service for reading the current system dark/light preference.
 *
 * <p>Feature modules consume this contract through {@code ServiceRegistry}.
 * Platform-specific probing must stay outside feature modules.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme;

public interface SystemThemeService {

    /**
     * Returns the current desktop preference.
     *
     * @return true when the OS prefers dark mode, false otherwise
     */
    boolean isSystemDarkMode();
}
