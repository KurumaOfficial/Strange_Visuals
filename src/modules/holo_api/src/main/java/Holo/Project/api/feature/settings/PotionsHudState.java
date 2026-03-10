/**
 * Render-state contract for animated Potions HUD rows.
 *
 * <p>HUD themes consume this service instead of reading potion effects directly from the player,
 * so enter/exit animations remain owned by the feature module.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface PotionsHudState extends PotionsHudSettings {

    /**
     * Returns the current animated row snapshots in render order.
     *
     * @return immutable list of cached render entries
     */
    @NotNull
    List<PotionsHudEntry> entries();
}
