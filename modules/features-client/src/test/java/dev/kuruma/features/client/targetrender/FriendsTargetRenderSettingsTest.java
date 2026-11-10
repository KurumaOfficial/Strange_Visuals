package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FriendsTargetRenderSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        FriendsTargetRenderSettings settings = new FriendsTargetRenderSettings();

        assertEquals(21, settings.all().size());
        assertEquals(TargetColorMode.CUSTOM, settings.colorMode());
        assertEquals(TargetColorCount.SOLO, settings.colorCount());
        assertEquals(TargetRenderType.LEGACY, settings.renderType());
        assertEquals(TargetLegacyTexture.CAPTURE, settings.legacyTexture());
        assertFalse(settings.optimalAim());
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
        assertEquals(FriendsTargetPriority.FRIEND, settings.priority());
        assertEquals(
            List.of(FriendsTargetShowOn.FRIENDS),
            settings.showOn().selected()
        );
        assertEquals(5.0f, settings.followTime());
        assertEquals(0.7f, settings.speedMod());
        assertEquals(128.0f, settings.maxDistance());
    }

    @Test
    void settingIdsMatchSoupNames() {
        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "rendertype",
                "legacytexture",
                "optimalaim",
                "legacysize",
                "ghoststexture",
                "ghostsblend",
                "ghostslength",
                "ghoststrajectory",
                "ghostsradiusmodifier",
                "ghostsendsize",
                "ghostsstartsize",
                "ghostscount",
                "ghostssubdivision",
                "priority",
                "showon",
                "followtime",
                "speedmod",
                "maxdistance"
            ),
            new FriendsTargetRenderSettings()
                .all()
                .stream()
                .map(Setting::id)
                .toList()
        );
    }

    @Test
    void visibilityFollowsSoupGroups() {
        FriendsTargetRenderSettings settings = new FriendsTargetRenderSettings();
        Setting<?> colorMode = setting(settings, "colormode");
        Setting<?> colorCount = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");
        Setting<?> renderType = setting(settings, "rendertype");
        Setting<?> legacyTexture = setting(settings, "legacytexture");
        Setting<?> ghostTexture = setting(settings, "ghoststexture");

        assertTrue(colorCount.isVisible());
        assertTrue(colors.isVisible());
        assertTrue(legacyTexture.isVisible());
        assertFalse(ghostTexture.isVisible());

        set(colorMode, TargetColorMode.SYNC);
        assertFalse(colorCount.isVisible());
        assertFalse(colors.isVisible());

        set(renderType, TargetRenderType.GHOSTS);
        assertFalse(legacyTexture.isVisible());
        assertTrue(ghostTexture.isVisible());
    }

    @Test
    void rangesAndTypesMatchSoup() {
        FriendsTargetRenderSettings settings = new FriendsTargetRenderSettings();

        assertEquals(0.5, setting(settings, "legacysize").minimum(), 1.0e-6);
        assertEquals(1.5, setting(settings, "legacysize").maximum(), 1.0e-6);
        assertEquals(0.5, setting(settings, "ghostslength").minimum(), 1.0e-6);
        assertEquals(1.5, setting(settings, "ghostslength").maximum(), 1.0e-6);
        assertEquals(0.5, setting(settings, "ghostsradiusmodifier").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "ghostsradiusmodifier").maximum(), 1.0e-6);
        assertEquals(0.1, setting(settings, "ghostsendsize").minimum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "ghostsendsize").maximum(), 1.0e-6);
        assertEquals(0.1, setting(settings, "ghostsstartsize").minimum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "ghostsstartsize").maximum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "ghostscount").minimum(), 1.0e-6);
        assertEquals(8.0, setting(settings, "ghostscount").maximum(), 1.0e-6);
        assertEquals(1.0, setting(settings, "ghostssubdivision").minimum(), 1.0e-6);
        assertEquals(8.0, setting(settings, "ghostssubdivision").maximum(), 1.0e-6);
        assertEquals(0.0, setting(settings, "followtime").minimum(), 1.0e-6);
        assertEquals(10.0, setting(settings, "followtime").maximum(), 1.0e-6);
        assertEquals(0.5, setting(settings, "speedmod").minimum(), 1.0e-6);
        assertEquals(2.0, setting(settings, "speedmod").maximum(), 1.0e-6);
        assertEquals(16.0, setting(settings, "maxdistance").minimum(), 1.0e-6);
        assertEquals(128.0, setting(settings, "maxdistance").maximum(), 1.0e-6);

        assertEquals(SettingType.ENUM, setting(settings, "rendertype").type());
        assertEquals(SettingType.MULTI_COLOR, setting(settings, "gradientcolors").type());
        assertEquals(SettingType.MULTI_SELECT, setting(settings, "showon").type());
    }

    @Test
    void enumPoolsMatchSoup() {
        assertEquals(3, FriendsTargetPriority.values().length);
        assertEquals(2, FriendsTargetShowOn.values().length);
    }

    @Test
    void styleSnapshotUsesTheConfiguredGhosts() {
        FriendsTargetRenderSettings settings = new FriendsTargetRenderSettings();
        set(setting(settings, "rendertype"), TargetRenderType.GHOSTS);
        set(setting(settings, "ghostscount"), 6.0f);

        TargetRenderStyle style = settings.style();

        assertEquals(TargetRenderType.GHOSTS, style.renderType());
        assertEquals(6.0f, style.ghostCount());
        assertFalse(style.staticMode());
    }

    private static Setting<?> setting(FriendsTargetRenderSettings settings, String id) {
        return settings.all()
            .stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
