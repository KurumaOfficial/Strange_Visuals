package dev.kuruma.features.client.chinahat;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChinaHatRendererTest {
    @Test
    void darkenMatchesSoupSteps() {
        assertEquals(0xFF909090, ChinaHatRenderer.darken(0xFFA0A0A0, 1));
        assertEquals(0xFF000000, ChinaHatRenderer.darken(0xFF000000, 3));
        assertEquals(0x80909090, ChinaHatRenderer.darken(0x80A0A0A0, 1));
    }

    @Test
    void alphaReplacementClamps() {
        assertEquals(0xFFFF0000, ChinaHatRenderer.withAlpha(0x80FF0000, 1.0f));
        assertEquals(0x66FF0000, ChinaHatRenderer.withAlpha(0xFFFF0000, 0.4f));
        assertEquals(0x00FF0000, ChinaHatRenderer.withAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, ChinaHatRenderer.withAlpha(0xFFFF0000, 2.0f));
    }

    @Test
    void otherPlayersNeedFriendsAndTheFriendSwitch() {
        assertTrue(ChinaHatRenderer.shouldRenderOther(true, true));
        assertFalse(ChinaHatRenderer.shouldRenderOther(true, false));
        assertFalse(ChinaHatRenderer.shouldRenderOther(false, true));
        assertFalse(ChinaHatRenderer.shouldRenderOther(false, false));
    }

    @Test
    void syncGradientUsesThemeColor() {
        ChinaHatSettings settings = new ChinaHatSettings();
        ChinaHatRenderer renderer = renderer(settings);

        assertEquals(0xFFE91E63, renderer.gradientColor(0.0f));
        assertEquals(0xFFE91E63, renderer.gradientColor(127.0f));
    }

    @Test
    void customGradientInterpolatesPalette() {
        ChinaHatSettings settings = new ChinaHatSettings();
        set(setting(settings, "colormode"), HatColorMode.CUSTOM);
        set(setting(settings, "colorcount"), HatColorCount.QUARTET);
        set(setting(settings, "gradientcolors"), new MultiColor(
            0xFFFF0000,
            0xFF0000FF,
            0xFF00FF00,
            0xFFFFFF00
        ));
        ChinaHatRenderer renderer = renderer(settings);

        assertEquals(0xFFFF0000, renderer.gradientColor(0.0f));
        assertEquals(0xFF0000FF, renderer.gradientColor(90.0f));
        assertEquals(0xFF00FF00, renderer.gradientColor(180.0f));
        assertEquals(0xFFFFFF00, renderer.gradientColor(270.0f));
        assertEquals(0xFF7F007F, renderer.gradientColor(45.0f));
    }

    private static ChinaHatRenderer renderer(ChinaHatSettings settings) {
        return new ChinaHatRenderer(settings, new TestTheme(), new NoFriends());
    }

    private static Setting<?> setting(ChinaHatSettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }

    private static final class NoFriends implements FriendService {
        @Override
        public boolean isFriend(UUID playerId) {
            return false;
        }
    }

    private static final class TestTheme implements ThemeService {
        @Override
        public ThemePalette palette() {
            return ThemePalettes.DARK;
        }

        @Override
        public int[] clientColors() {
            return new int[]{0xFFE91E63};
        }

        @Override
        public int primaryClientColor() {
            return 0xFFE91E63;
        }

        @Override
        public float fadeSpeed() {
            return 1.0f;
        }

        @Override
        public void apply(ThemePalette palette, int[] clientColors, float fadeSpeed) {
        }
    }
}
