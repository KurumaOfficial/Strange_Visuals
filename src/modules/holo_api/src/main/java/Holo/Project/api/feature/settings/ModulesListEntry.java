/**
 * Snapshot record for a single animated ModulesList entry.
 *
 * <p>Produced by {@code ModulesListFeature} during each game tick and consumed
 * by HUD theme renderers. Keeping animation state in the feature module decouples
 * it from renderer implementations.</p>
 *
 * @param displayName       text to display (already lowercase-transformed when the setting is on)
 * @param animationProgress animation progress in range 0..1 — drives alpha and slide-in offset
 * @param currentY          smoothly-interpolated Y offset (pixels) relative to the element's top edge
 * @param lineIndex         position in the sorted list used for gradient colour calculation
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

public record ModulesListEntry(
    String displayName,
    float  animationProgress,
    float  currentY,
    int    lineIndex
) {}
