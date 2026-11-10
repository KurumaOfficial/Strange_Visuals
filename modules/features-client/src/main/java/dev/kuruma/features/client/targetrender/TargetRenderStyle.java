package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.setting.MultiColor;

/**
 * Immutable style snapshot shared by TargetRender and FriendsTargetRender.
 *
 * <p>Both features expose the same Legacy/Circle/Ghosts knobs; a snapshot avoids making the
 * renderer depend on a particular settings owner.</p>
 */
record TargetRenderStyle(
    TargetColorMode colorMode,
    TargetColorCount colorCount,
    MultiColor colors,
    TargetRenderType renderType,
    TargetLegacyTexture legacyTexture,
    boolean optimalAim,
    boolean staticMode,
    float legacySize,
    TargetGhostTexture ghostTexture,
    TargetGhostBlend ghostBlend,
    float ghostLength,
    TargetGhostTrajectory ghostTrajectory,
    float ghostRadiusModifier,
    float ghostEndSize,
    float ghostStartSize,
    float ghostCount,
    float ghostSubdivision,
    float speedMod
) {
}
