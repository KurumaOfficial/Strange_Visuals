/**
 * Render-state contract for the animated ModulesList HUD element.
 *
 * <p>Implemented by {@code ModulesListFeature}. HUD themes consume this interface
 * instead of accessing the feature or the game's module registry directly, keeping
 * animation state and rendering fully decoupled.</p>
 *
 * <p>Registered in {@link Holo.Project.api.service.ServiceRegistry} during
 * {@code ModulesListFeature.onRegister(...)}.</p>
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * sortMode        SelectSetting "Length" | "Settings Count"   → sortMode()
 * showBackground  BooleanSetting default=true                 → showBackground()
 * lowercase       BooleanSetting default=false                → lowercase()
 * gradientText    BooleanSetting default=true                 → gradientText()
 * sideLine        BooleanSetting default=true                 → sideLine()
 * gradientSL      BooleanSetting default=true (vis:sideLine)  → gradientSideLine()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface ModulesListHudSettings {

    /**
     * Current sort mode for the visible modules list.
     *
     * @return {@code "Length"} or {@code "Settings Count"} — never null
     */
    @NotNull
    String sortMode();

    /**
     * Whether to draw a rounded-rect background behind the whole list.
     * Maps 1:1 to original {@code showBackground} BooleanSetting.
     */
    boolean showBackground();

    /**
     * Whether all module display names are rendered in all-lowercase.
     * Maps 1:1 to original {@code lowercase} BooleanSetting.
     */
    boolean lowercase();

    /**
     * Whether module names are coloured with the animated client gradient.
     * When {@code false} a plain white/grey colour is used.
     * Maps 1:1 to original {@code gradientText} BooleanSetting.
     */
    boolean gradientText();

    /**
     * Whether a thin accent side-line is drawn beside each module name.
     * Maps 1:1 to original {@code sideLine} BooleanSetting.
     */
    boolean sideLine();

    /**
     * Whether the side-line uses a gradient progression across entries.
     * Only meaningful when {@link #sideLine()} returns {@code true}.
     * Maps 1:1 to original {@code gradientSideLine} BooleanSetting.
     */
    boolean gradientSideLine();

    /**
     * Current animated row snapshots in render order.
     *
     * <p>The list is sorted by {@link ModulesListEntry#currentY()} (top-to-bottom)
     * and is replaced atomically on every game tick. Renderers should capture a
     * local reference at the start of a frame to avoid mid-frame changes.</p>
     *
     * @return immutable list snapshot — never {@code null}
     */
    @NotNull
    List<ModulesListEntry> entries();
}
