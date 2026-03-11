/**
 * Render-state contract for the HotKeys HUD element.
 *
 * <p>Implemented by {@code HotKeysFeature}. HUD theme renderers consume this interface instead
 * of accessing the feature or Minecraft's key-binding API directly, keeping animation state
 * and rendering fully decoupled.</p>
 *
 * <p>Registered in {@link Holo.Project.api.service.ServiceRegistry} during
 * {@code HotKeysFeature.onRegister(...)}.</p>
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * mode          SelectSetting  "Active" | "All"  default="All"  → mode()
 * showHeader    BooleanSetting default=true                     → showHeader()
 * darkenHeader  BooleanSetting default=true (vis: showHeader)   → darkenHeader()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface HotKeysHudSettings {

    /**
     * Current display mode.
     *
     * @return {@code "Active"} (only bound-and-enabled features) or
     *         {@code "All"} (all features with a key binding)
     */
    @NotNull
    String mode();

    /**
     * Whether to draw a header strip above the key list.
     * Maps 1:1 to original {@code showHeader} BooleanSetting.
     */
    boolean showHeader();

    /**
     * Whether to use a darker background colour for the header strip.
     * Only meaningful when {@link #showHeader()} returns {@code true}.
     * Maps 1:1 to original {@code darkenHeader} BooleanSetting.
     */
    boolean darkenHeader();

    /**
     * Current animated row snapshots in render order.
     *
     * <p>The list is produced on each game tick and replaced atomically.
     * Renderers should capture a local reference at the start of each frame.</p>
     *
     * @return immutable list snapshot — never {@code null}
     */
    @NotNull
    List<HotKeysEntry> entries();
}
