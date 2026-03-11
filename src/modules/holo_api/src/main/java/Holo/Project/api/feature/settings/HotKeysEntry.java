/**
 * Snapshot record for a single animated HotKeys HUD row.
 *
 * <p>Produced by {@code HotKeysFeature} during each game tick and consumed by HUD theme
 * renderers. Keeping animation and key-lookup state in the feature module decouples it from
 * renderer implementations.</p>
 *
 * @param displayName       feature name to show (e.g. "NoFire")
 * @param bindText          human-readable key name produced by {@code StringUtil.getBindName}
 *                          (e.g. "F", "MOUSE 1")
 * @param animationProgress scale/alpha progress in range 0..1 — 0 = invisible, 1 = fully visible
 * @param isActive          {@code true} when the feature is currently enabled; used by the
 *                          renderer to switch between bold (active) and normal (inactive) fonts
 *                          in "All" display mode
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

public record HotKeysEntry(
    String  displayName,
    String  bindText,
    float   animationProgress,
    boolean isActive
) {}
