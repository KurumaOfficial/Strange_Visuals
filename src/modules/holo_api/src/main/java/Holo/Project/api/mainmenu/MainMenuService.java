/**
 * Service for Holo main menu and loading-screen toggles.
 *
 * <p>The interface lives in {@code holo_api}; the implementation is provided by
 * {@code holo_mainmenu} and consumed through {@code ServiceRegistry}.</p>
 */
package Holo.Project.api.mainmenu;

public interface MainMenuService {

    /**
     * @return {@code true} when the custom Holo main menu is enabled
     */
    boolean isEnabled();

    /**
     * Enables or disables the custom Holo main menu.
     *
     * @param enabled {@code true} to enable the custom menu
     */
    void setEnabled(boolean enabled);

    /**
     * Opens the Holo main menu if it can be constructed successfully.
     *
     * @return {@code true} when the Holo screen was opened, {@code false} when
     *     the caller should keep the vanilla title screen
     */
    boolean openMainMenu();

    /**
     * @return {@code true} when the custom loading screen is enabled
     */
    boolean isLoadingScreenEnabled();

    /**
     * Enables or disables the custom loading screen.
     *
     * @param enabled {@code true} to enable the custom loading screen
     */
    void setLoadingScreenEnabled(boolean enabled);
}
