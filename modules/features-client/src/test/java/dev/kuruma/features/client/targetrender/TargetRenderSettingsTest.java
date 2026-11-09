package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TargetRenderSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        TargetRenderSettings settings = new TargetRenderSettings();

        assertEquals(20, settings.all().size());
        assertEquals(TargetColorMode.SYNC, settings.colorMode());
        assertEquals(TargetColorCount.SOLO, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(TargetRenderType.LEGACY, settings.renderType());
        assertEquals(TargetLegacyTexture.CAPTURE, settings.legacyTexture());
        assertFalse(settings.optimalAim());
        assertFalse(settings.staticMode());
        assertEquals(1.0f, settings.legacySize());
        assertEquals(TargetGhostTexture.SOFT, settings.ghostTexture());
        assertEquals(TargetGhostBlend.PLASMA, settings.ghostBlend());
        assertEquals(1.3f, settings.ghostLength());
        assertEquals(TargetGhostTrajectory.STANDARD, settings.ghostTrajectory());
        assertEquals(1.6f, settings.ghostRadiusModifier());
        assertEquals(0.1f, settings.ghostEndSize());
        assertEquals(0.7f, settings.ghostStartSize());
        assertEquals(4.0f, settings.ghostCount());
        assertEquals(5.0f, settings.ghostSubdivision());
        assertEquals(0.0f, settings.followTime());
        assertEquals(0.5f, settings.speedMod());
        assertEquals(64.0f, settings.maxDistance());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new TargetRenderSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "rendertype",
                "legacytexture",
                "optimalaim",
                "staticmode",
                "legacysize",
                "ghoststexture",
                "ghostsblend",
                "ghostslength",
                "ghoststrajectory",
                "ghostsradiusmodifier",
                "ghostsstartsize",
                "ghostsendsize",
                "ghostscount",
                "ghostssubdivision",
                "followtime",
                "speedmod",
                "maxdistance"
            ),
            ids
        );
    }

    @Test
    void visibilityFollowsRenderingMode() {
        TargetRenderSettings settings = new TargetRenderSettings();
        Setting<?> mode = setting(settings, "rendertype");
        Setting<?> legacy = setting(settings, "legacytexture");
        Setting<?> ghost = setting(settings, "ghoststexture");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> follow = setting(settings, "followtime");

        assertTrue(legacy.isVisible());
        assertFalse(ghost.isVisible());
        assertFalse(colors.isVisible());
        assertTrue(follow.isVisible());

        set(mode, TargetRenderType.GHOSTS);
        assertFalse(legacy.isVisible());
        assertTrue(ghost.isVisible());

        set(mode, TargetRenderType.CIRCLE);
        assertFalse(legacy.isVisible());
        assertFalse(ghost.isVisible());

        set(setting(settings, "colormode"), TargetColorMode.CUSTOM);
        assertTrue(colors.isVisible());
    }

    @Test
    void numericRangesMatchSoup() {
        TargetRenderSettings settings = new TargetRenderSettings();

        assertEquals(0.5, setting(settings, "legacysize").minimum());
        assertEquals(1.5, setting(settings, "legacysize").maximum());
        assertEquals(0.5, setting(settings, "ghostslength").minimum());
        assertEquals(1.5, setting(settings, "ghostslength").maximum());
        assertEquals(0.5, setting(settings, "ghostsradiusmodifier").minimum());
        assertEquals(2.0, setting(settings, "ghostsradiusmodifier").maximum());
        assertEquals(1.0, setting(settings, "ghostscount").minimum());
        assertEquals(8.0, setting(settings, "ghostscount").maximum());
        assertEquals(0.0, setting(settings, "followtime").minimum());
        assertEquals(10.0, setting(settings, "followtime").maximum());
        assertEquals(0.5, setting(settings, "speedmod").minimum());
        assertEquals(2.0, setting(settings, "speedmod").maximum());
        assertEquals(16.0, setting(settings, "maxdistance").minimum());
        assertEquals(128.0, setting(settings, "maxdistance").maximum());
    }

    @Test
    void texturesUseKurumaNamespace() {
        assertEquals(
            "kuruma_features_client:textures/targetrender/legacy/capture.png",
            TargetLegacyTexture.CAPTURE.texture().toString()
        );
        assertEquals(
            "kuruma_features_client:textures/targetrender/ghost/bloom_soft.png",
            TargetGhostTexture.SOFT.texture().toString()
        );
        assertEquals(10, TargetLegacyTexture.values().length);
    }

    private static Setting<?> setting(TargetRenderSettings settings, String id) {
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
