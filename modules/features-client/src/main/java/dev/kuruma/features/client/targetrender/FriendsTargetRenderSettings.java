package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings for FriendsTargetRender.
 *
 * <p>Mirrors Soup's 21 settings: Custom palette by default, Legacy/Capture, Soft/Plasma Ghosts,
 * priority Friend, show-on Friends, 5 s follow time, 0.7 speed and a 128 block friend range.</p>
 */
final class FriendsTargetRenderSettings {
    private final Setting<TargetColorMode> colorMode;
    private final Setting<TargetColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<TargetRenderType> renderType;
    private final Setting<TargetLegacyTexture> legacyTexture;
    private final Setting<Boolean> optimalAim;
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
    private final Setting<FriendsTargetPriority> priority;
    private final Setting<MultiSelect<FriendsTargetShowOn>> showOn;
    private final Setting<Float> followTime;
    private final Setting<Float> speedMod;
    private final Setting<Float> maxDistance;
    private final List<Setting<?>> all;
    private TargetRenderStyle cachedStyle;

    FriendsTargetRenderSettings() {
        this.colorMode = Settings.enumValue(
            "colormode",
            TargetColorMode.class,
            TargetColorMode.CUSTOM
        );
        this.colorCount = Settings.enumValue(
            "colorcount",
            TargetColorCount.class,
            TargetColorCount.SOLO
        ).visibleWhen(this::customColors);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(this::customColors);
        this.renderType = Settings.enumValue(
            "rendertype",
            TargetRenderType.class,
            TargetRenderType.LEGACY
        );
        this.legacyTexture = Settings.enumValue(
            "legacytexture",
            TargetLegacyTexture.class,
            TargetLegacyTexture.CAPTURE
        ).visibleWhen(this::legacyMode);
        this.optimalAim = Settings.bool("optimalaim", false)
            .visibleWhen(this::legacyMode);
        this.legacySize = Settings.floating("legacysize", 1.0f, 0.5f, 1.5f)
            .visibleWhen(this::legacyMode);
        this.ghostTexture = Settings.enumValue(
            "ghoststexture",
            TargetGhostTexture.class,
            TargetGhostTexture.SOFT
        ).visibleWhen(this::ghostsMode);
        this.ghostBlend = Settings.enumValue(
            "ghostsblend",
            TargetGhostBlend.class,
            TargetGhostBlend.PLASMA
        ).visibleWhen(this::ghostsMode);
        this.ghostLength = Settings.floating("ghostslength", 1.3f, 0.5f, 1.5f)
            .visibleWhen(this::ghostsMode);
        this.ghostTrajectory = Settings.enumValue(
            "ghoststrajectory",
            TargetGhostTrajectory.class,
            TargetGhostTrajectory.STANDARD
        ).visibleWhen(this::ghostsMode);
        this.ghostRadiusModifier = Settings.floating(
            "ghostsradiusmodifier",
            1.6f,
            0.5f,
            2.0f
        ).visibleWhen(this::ghostsMode);
        this.ghostEndSize = Settings.floating("ghostsendsize", 0.1f, 0.1f, 1.0f)
            .visibleWhen(this::ghostsMode);
        this.ghostStartSize = Settings.floating("ghostsstartsize", 0.7f, 0.1f, 1.0f)
            .visibleWhen(this::ghostsMode);
        this.ghostCount = Settings.floating("ghostscount", 4.0f, 1.0f, 8.0f)
            .visibleWhen(this::ghostsMode);
        this.ghostSubdivision = Settings.floating(
            "ghostssubdivision",
            5.0f,
            1.0f,
            8.0f
        ).visibleWhen(this::ghostsMode);
        this.priority = Settings.enumValue(
            "priority",
            FriendsTargetPriority.class,
            FriendsTargetPriority.FRIEND
        );
        this.showOn = Settings.multiSelect(
            "showon",
            FriendsTargetShowOn.class,
            List.of(FriendsTargetShowOn.values()),
            List.of(FriendsTargetShowOn.FRIENDS)
        );
        this.followTime = Settings.floating("followtime", 5.0f, 0.0f, 10.0f);
        this.speedMod = Settings.floating("speedmod", 0.7f, 0.5f, 2.0f);
        this.maxDistance = Settings.floating("maxdistance", 128.0f, 16.0f, 128.0f);
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            renderType,
            legacyTexture,
            optimalAim,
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
            priority,
            showOn,
            followTime,
            speedMod,
            maxDistance
        );
        for (Setting<?> setting : all) {
            setting.addChangeListener(() -> cachedStyle = null);
        }
    }

    private boolean customColors() {
        return colorMode.value() == TargetColorMode.CUSTOM;
    }

    private boolean legacyMode() {
        return renderType.value() == TargetRenderType.LEGACY;
    }

    private boolean ghostsMode() {
        return renderType.value() == TargetRenderType.GHOSTS;
    }

    List<Setting<?>> all() {
        return all;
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
            false,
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

    FriendsTargetPriority priority() {
        return priority.value();
    }

    MultiSelect<FriendsTargetShowOn> showOn() {
        return showOn.value();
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
}
