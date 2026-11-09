package dev.kuruma.features.client.trails;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Trails feature.
 *
 * <p>Mirrors Soup's {@code Trails} module: Sync/Custom palette, Trail/Tail/None modes, Solid/Faded/
 * Invert styles, `1.5` s lifetime, `100%` height and alpha, `3.0` debug-line width.</p>
 */
final class TrailsSettings {
    private final Setting<TrailColorMode> colorMode;
    private final Setting<TrailColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<TrailColorAnimation> colorAnimation;
    private final Setting<TrailPlayers> players;
    private final Setting<Boolean> friends;
    private final Setting<Boolean> onlyF5;
    private final Setting<TrailStyle> style;
    private final Setting<Boolean> renderHalf;
    private final Setting<Float> alphaFactor;
    private final Setting<Float> trailAlpha;
    private final Setting<Float> down;
    private final Setting<Float> height;
    private final Setting<Float> trailDuration;
    private final Setting<Boolean> debugLines;
    private final Setting<Float> lineWidth;
    private final List<Setting<?>> all;

    TrailsSettings() {
        this.colorMode = Settings.enumValue("colormode", TrailColorMode.class, TrailColorMode.SYNC);
        this.colorCount = Settings.enumValue(
            "colorcount",
            TrailColorCount.class,
            TrailColorCount.SOLO
        ).visibleWhen(() -> colorMode.value() == TrailColorMode.CUSTOM);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == TrailColorMode.CUSTOM);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            TrailColorAnimation.class,
            TrailColorAnimation.WAVE
        ).visibleWhen(() -> colorMode.value() == TrailColorMode.CUSTOM);
        this.players = Settings.enumValue("players", TrailPlayers.class, TrailPlayers.TRAIL);
        this.friends = Settings.bool("friends", false).visibleWhen(
            () -> players.value() != TrailPlayers.NONE
        );
        this.onlyF5 = Settings.bool("onlyf5", false).visibleWhen(
            () -> players.value() == TrailPlayers.TRAIL
        );
        this.style = Settings.enumValue("style", TrailStyle.class, TrailStyle.SOLID)
            .visibleWhen(() -> players.value() == TrailPlayers.TRAIL);
        this.renderHalf = Settings.bool("renderhalf", false).visibleWhen(
            () -> players.value() == TrailPlayers.TRAIL
        );
        this.alphaFactor = Settings.floating("alphafactor", 50.0f, 0.0f, 100.0f)
            .visibleWhen(() -> players.value() == TrailPlayers.TRAIL
                && style.value() == TrailStyle.INVERT);
        this.trailAlpha = Settings.floating("alpha", 100.0f, 0.0f, 100.0f).visibleWhen(
            () -> players.value() == TrailPlayers.TRAIL
        );
        this.down = Settings.floating("down", 0.0f, -1.0f, 1.0f);
        this.height = Settings.floating("height", 100.0f, 10.0f, 100.0f).visibleWhen(
            () -> players.value() == TrailPlayers.TRAIL
        );
        this.trailDuration = Settings.floating("duration", 1.5f, 1.0f, 4.0f).visibleWhen(
            () -> players.value() == TrailPlayers.TRAIL
        );
        this.debugLines = Settings.bool("debuglines", false);
        this.lineWidth = Settings.floating("linewidth", 3.0f, 1.5f, 5.0f).visibleWhen(
            () -> debugLines.value()
        );
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            colorAnimation,
            players,
            friends,
            onlyF5,
            style,
            renderHalf,
            alphaFactor,
            trailAlpha,
            down,
            height,
            trailDuration,
            debugLines,
            lineWidth
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    TrailColorMode colorMode() {
        return colorMode.value();
    }

    TrailColorCount colorCount() {
        return colorCount.value();
    }

    MultiColor colors() {
        return colors.value();
    }

    TrailColorAnimation colorAnimation() {
        return colorAnimation.value();
    }

    TrailPlayers players() {
        return players.value();
    }

    boolean friends() {
        return friends.value();
    }

    boolean onlyF5() {
        return onlyF5.value();
    }

    TrailStyle style() {
        return style.value();
    }

    boolean renderHalf() {
        return renderHalf.value();
    }

    float alphaFactor() {
        return alphaFactor.value();
    }

    float trailAlpha() {
        return trailAlpha.value();
    }

    float down() {
        return down.value();
    }

    float height() {
        return height.value();
    }

    float trailDuration() {
        return trailDuration.value();
    }

    boolean debugLines() {
        return debugLines.value();
    }

    float lineWidth() {
        return lineWidth.value();
    }
}
