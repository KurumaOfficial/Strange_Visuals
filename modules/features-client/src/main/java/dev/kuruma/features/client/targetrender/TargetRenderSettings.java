package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the TargetRender feature.
 *
 * <p>Mirrors Soup's {@code TargetRender} module: Sync/Custom palette, Legacy/Circle/Ghosts modes,
 * ten legacy textures, two ghost textures, three trajectories and the follow/scale/speed controls.</p>
 */
final class TargetRenderSettings {
    private final Setting<TargetColorMode> colorMode;
    private final Setting<TargetColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<TargetRenderType> renderType;
    private final Setting<TargetLegacyTexture> legacyTexture;
    private final Setting<Boolean> optimalAim;
    private final Setting<Boolean> staticMode;
    private final Setting<Float> legacySize;
    private final Setting<TargetGhostTexture> ghostTexture;
    private final Setting<TargetGhostBlend> ghostBlend;
    private final Setting<Float> ghostLength;
    private final Setting<TargetGhostTrajectory> ghostTrajectory;
    private final Setting<Float> ghostRadiusModifier;
    private final Setting<Float> ghostEndSize;
    private final Setting<Float> ghostStartSize;
    private final Setting<Float> ghostCount;
    private final Setting<Float> ghostSubdivision;
    private final Setting<Float> followTime;
    private final Setting<Float> speedMod;
    private final Setting<Float> maxDistance;
    private final List<Setting<?>> all;
    private TargetRenderStyle cachedStyle;

    TargetRenderSettings() {
        this.colorMode = Settings.enumValue(
            "colormode",
            TargetColorMode.class,
            TargetColorMode.SYNC
        );
        this.colorCount = Settings.enumValue(
            "colorcount",
            TargetColorCount.class,
            TargetColorCount.SOLO
        ).visibleWhen(() -> colorMode.value() == TargetColorMode.CUSTOM);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == TargetColorMode.CUSTOM);
        this.renderType = Settings.enumValue(
            "rendertype",
            TargetRenderType.class,
            TargetRenderType.LEGACY
        );
        this.legacyTexture = Settings.enumValue(
            "legacytexture",
            TargetLegacyTexture.class,
            TargetLegacyTexture.CAPTURE
        ).visibleWhen(() -> renderType.value() == TargetRenderType.LEGACY);
        this.optimalAim = Settings.bool("optimalaim", false).visibleWhen(
            () -> renderType.value() == TargetRenderType.LEGACY
        );
        this.staticMode = Settings.bool("staticmode", false).visibleWhen(
            () -> renderType.value() == TargetRenderType.LEGACY
        );
        this.legacySize = Settings.floating("legacysize", 1.0f, 0.5f, 1.5f).visibleWhen(
            () -> renderType.value() == TargetRenderType.LEGACY
        );
        this.ghostTexture = Settings.enumValue(
            "ghoststexture",
            TargetGhostTexture.class,
            TargetGhostTexture.SOFT
        ).visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostBlend = Settings.enumValue(
            "ghostsblend",
            TargetGhostBlend.class,
            TargetGhostBlend.PLASMA
        ).visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostLength = Settings.floating("ghostslength", 1.3f, 0.5f, 1.5f)
            .visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostTrajectory = Settings.enumValue(
            "ghoststrajectory",
            TargetGhostTrajectory.class,
            TargetGhostTrajectory.STANDARD
        ).visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostRadiusModifier = Settings.floating(
            "ghostsradiusmodifier",
            1.6f,
            0.5f,
            2.0f
        ).visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostEndSize = Settings.floating("ghostsstartsize", 0.1f, 0.1f, 1.0f)
            .visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostStartSize = Settings.floating("ghostsendsize", 0.7f, 0.1f, 1.0f)
            .visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostCount = Settings.floating("ghostscount", 4.0f, 1.0f, 8.0f)
            .visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.ghostSubdivision = Settings.floating("ghostssubdivision", 5.0f, 1.0f, 8.0f)
            .visibleWhen(() -> renderType.value() == TargetRenderType.GHOSTS);
        this.followTime = Settings.floating("followtime", 0.0f, 0.0f, 10.0f);
        this.speedMod = Settings.floating("speedmod", 0.5f, 0.5f, 2.0f);
        this.maxDistance = Settings.floating("maxdistance", 64.0f, 16.0f, 128.0f);
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            renderType,
            legacyTexture,
            optimalAim,
            staticMode,
            legacySize,
            ghostTexture,
            ghostBlend,
            ghostLength,
            ghostTrajectory,
            ghostRadiusModifier,
            ghostEndSize,
            ghostStartSize,
            ghostCount,
            ghostSubdivision,
            followTime,
            speedMod,
            maxDistance
        );
        for (Setting<?> setting : all) {
            setting.addChangeListener(() -> cachedStyle = null);
        }
    }

    List<Setting<?>> all() {
        return all;
    }

    TargetColorMode colorMode() {
        return colorMode.value();
    }

    TargetColorCount colorCount() {
        return colorCount.value();
    }

    MultiColor colors() {
        return colors.value();
    }

    TargetRenderType renderType() {
        return renderType.value();
    }

    TargetLegacyTexture legacyTexture() {
        return legacyTexture.value();
    }

    boolean optimalAim() {
        return optimalAim.value();
    }

    boolean staticMode() {
        return staticMode.value();
    }

    float legacySize() {
        return legacySize.value();
    }

    TargetGhostTexture ghostTexture() {
        return ghostTexture.value();
    }

    TargetGhostBlend ghostBlend() {
        return ghostBlend.value();
    }

    float ghostLength() {
        return ghostLength.value();
    }

    TargetGhostTrajectory ghostTrajectory() {
        return ghostTrajectory.value();
    }

    float ghostRadiusModifier() {
        return ghostRadiusModifier.value();
    }

    float ghostEndSize() {
        return ghostEndSize.value();
    }

    float ghostStartSize() {
        return ghostStartSize.value();
    }

    float ghostCount() {
        return ghostCount.value();
    }

    float ghostSubdivision() {
        return ghostSubdivision.value();
    }

    float followTime() {
        return followTime.value();
    }

    float speedMod() {
        return speedMod.value();
    }

    float maxDistance() {
        return maxDistance.value();
    }

    TargetRenderStyle style() {
        TargetRenderStyle style = cachedStyle;
        if (style != null) {
            return style;
        }
        style = new TargetRenderStyle(
            colorMode(),
            colorCount(),
            colors(),
            renderType(),
            legacyTexture(),
            optimalAim(),
            staticMode(),
            legacySize(),
            ghostTexture(),
            ghostBlend(),
            ghostLength(),
            ghostTrajectory(),
            ghostRadiusModifier(),
            ghostEndSize(),
            ghostStartSize(),
            ghostCount(),
            ghostSubdivision(),
            speedMod()
        );
        cachedStyle = style;
        return style;
    }
}
