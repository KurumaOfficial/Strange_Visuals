package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.animation.AnimationInterpolation;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JumpCirclesSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        JumpCirclesSettings settings = new JumpCirclesSettings();

        assertEquals(13, settings.all().size());
        assertEquals(JumpCircleColorMode.SYNC, settings.colorMode());
        assertEquals(JumpCircleColorCount.SOLO, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(JumpCircleColorAnimation.WAVE, settings.colorAnimation());
        assertEquals(JumpCircleTexture.DEFAULT, settings.circleTexture());
        assertEquals(JumpCircleAnimationType.BOTH, settings.animationType());
        assertEquals(1.0f, settings.appearDuration());
        assertEquals(1.5f, settings.existDuration());
        assertEquals(1.0f, settings.disappearDuration());
        assertEquals(AnimationInterpolation.BOUNCE, settings.appearInterpolation());
        assertEquals(AnimationInterpolation.SMOOTH, settings.disappearInterpolation());
        assertEquals(2.0f, settings.rotateSpeed());
        assertEquals(1.0f, settings.circleScale());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new JumpCirclesSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "coloranimation",
                "circlestyle",
                "animationtype",
                "appearduration",
                "existduration",
                "disappearduration",
                "appearinterpolation",
                "disappearinterpolation",
                "rotatespeed",
                "circlescale"
            ),
            ids
        );
    }

    @Test
    void customColorSettingsFollowColorMode() {
        JumpCirclesSettings settings = new JumpCirclesSettings();
        Setting<?> mode = setting(settings, "colormode");
        Setting<?> count = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> animation = setting(settings, "coloranimation");

        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());

        set(mode, JumpCircleColorMode.CUSTOM);
        assertTrue(count.isVisible());
        assertTrue(colors.isVisible());
        assertTrue(animation.isVisible());

        set(mode, JumpCircleColorMode.SYNC);
        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());
    }

    @Test
    void numericRangesMatchSoup() {
        JumpCirclesSettings settings = new JumpCirclesSettings();

        assertEquals(0.1, setting(settings, "appearduration").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "appearduration").maximum());
        assertEquals(0.1, setting(settings, "existduration").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "existduration").maximum());
        assertEquals(0.1, setting(settings, "disappearduration").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "disappearduration").maximum());
        assertEquals(0.5, setting(settings, "rotatespeed").minimum());
        assertEquals(5.0, setting(settings, "rotatespeed").maximum());
        assertEquals(0.5, setting(settings, "circlescale").minimum());
        assertEquals(3.0, setting(settings, "circlescale").maximum());
    }

    @Test
    void textureAndAnimationEnumIdsMatchSoup() {
        assertEquals(4, JumpCircleTexture.values().length);
        assertEquals(
            "kuruma_features_client:textures/circles/default.png",
            JumpCircleTexture.DEFAULT.texture().toString()
        );
        assertEquals(3, JumpCircleAnimationType.values().length);
        assertTrue(JumpCircleAnimationType.BOTH.fade());
        assertTrue(JumpCircleAnimationType.BOTH.scale());
        assertFalse(JumpCircleAnimationType.FADE.scale());
        assertFalse(JumpCircleAnimationType.SCALE.fade());
    }

    private static Setting<?> setting(JumpCirclesSettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
