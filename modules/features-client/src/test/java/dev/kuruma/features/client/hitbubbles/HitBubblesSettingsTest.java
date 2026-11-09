package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.client.animation.AnimationInterpolation;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitBubblesSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        HitBubblesSettings settings = new HitBubblesSettings();

        assertEquals(14, settings.all().size());
        assertEquals(BubbleColorMode.SYNC, settings.colorMode());
        assertEquals(BubbleColorCount.SOLO, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(BubbleColorAnimation.WAVE, settings.colorAnimation());
        assertEquals(BubbleTexture.PORTAL, settings.bubbleTexture());
        assertEquals(BubbleAnimationType.BOTH, settings.animationType());
        assertEquals(0.3f, settings.appearDuration());
        assertEquals(0.5f, settings.existDuration());
        assertEquals(0.5f, settings.disappearDuration());
        assertEquals(AnimationInterpolation.BOUNCE, settings.appearInterpolation());
        assertEquals(AnimationInterpolation.SMOOTH, settings.disappearInterpolation());
        assertEquals(2.0f, settings.rotateSpeed());
        assertEquals(0.75f, settings.scale());
        assertFalse(settings.onlyCrits());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new HitBubblesSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "coloranimation",
                "bubblestyle",
                "animationtype",
                "appearduration",
                "existduration",
                "disappearduration",
                "appearinterpolation",
                "disappearinterpolation",
                "rotatespeed",
                "scale",
                "onlycrits"
            ),
            ids
        );
    }

    @Test
    void customColorSettingsFollowColorMode() {
        HitBubblesSettings settings = new HitBubblesSettings();
        Setting<?> mode = setting(settings, "colormode");
        Setting<?> count = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> animation = setting(settings, "coloranimation");

        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());

        set(mode, BubbleColorMode.CUSTOM);
        assertTrue(count.isVisible());
        assertTrue(colors.isVisible());
        assertTrue(animation.isVisible());

        set(mode, BubbleColorMode.SYNC);
        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
        assertFalse(animation.isVisible());
    }

    @Test
    void numericRangesMatchSoup() {
        HitBubblesSettings settings = new HitBubblesSettings();

        assertEquals(0.1, setting(settings, "appearduration").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "appearduration").maximum());
        assertEquals(0.1, setting(settings, "existduration").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "existduration").maximum());
        assertEquals(0.1, setting(settings, "disappearduration").minimum(), 1.0e-6);
        assertEquals(3.0, setting(settings, "disappearduration").maximum());
        assertEquals(0.5, setting(settings, "rotatespeed").minimum());
        assertEquals(5.0, setting(settings, "rotatespeed").maximum());
        assertEquals(0.5, setting(settings, "scale").minimum());
        assertEquals(2.0, setting(settings, "scale").maximum());
    }

    @Test
    void textureAndAnimationEnumIdsMatchSoup() {
        assertEquals(4, BubbleTexture.values().length);
        assertEquals(
            "kuruma_features_client:textures/circles/portal.png",
            BubbleTexture.PORTAL.texture().toString()
        );
        assertEquals(3, BubbleAnimationType.values().length);
        assertTrue(BubbleAnimationType.BOTH.fade());
        assertTrue(BubbleAnimationType.BOTH.scale());
        assertTrue(BubbleAnimationType.FADE.fade());
        assertFalse(BubbleAnimationType.FADE.scale());
        assertFalse(BubbleAnimationType.SCALE.fade());
        assertTrue(BubbleAnimationType.SCALE.scale());
    }

    private static Setting<?> setting(HitBubblesSettings settings, String id) {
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
