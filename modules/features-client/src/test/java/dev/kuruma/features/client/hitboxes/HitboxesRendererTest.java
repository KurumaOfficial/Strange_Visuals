package dev.kuruma.features.client.hitboxes;

import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitboxesRendererTest {
    private static final int CUSTOM = 0xFF112233;
    private static final int CUSTOM_FRIEND = 0xFF445566;
    private static final int SYNC = 0xFFE91E63;
    private static final int SYNC_FRIEND = 0xFF4ADE80;

    @Test
    void rendererStartsInactive() {
        HitboxesRenderer renderer = renderer();

        assertFalse(renderer.active());
        renderer.setActive(true);
        assertTrue(renderer.active());
        renderer.setActive(false);
        assertFalse(renderer.active());
    }

    @Test
    void customColorsUseFriendLookup() {
        assertEquals(
            CUSTOM,
            HitboxesRenderer.resolveColor(false, HitboxColorMode.CUSTOM, CUSTOM, CUSTOM_FRIEND, SYNC, SYNC_FRIEND)
        );
        assertEquals(
            CUSTOM_FRIEND,
            HitboxesRenderer.resolveColor(true, HitboxColorMode.CUSTOM, CUSTOM, CUSTOM_FRIEND, SYNC, SYNC_FRIEND)
        );
    }

    @Test
    void syncColorsUseThemeColors() {
        assertEquals(
            SYNC,
            HitboxesRenderer.resolveColor(false, HitboxColorMode.SYNC, CUSTOM, CUSTOM_FRIEND, SYNC, SYNC_FRIEND)
        );
        assertEquals(
            SYNC_FRIEND,
            HitboxesRenderer.resolveColor(true, HitboxColorMode.SYNC, CUSTOM, CUSTOM_FRIEND, SYNC, SYNC_FRIEND)
        );
    }

    private static HitboxesRenderer renderer() {
        return new HitboxesRenderer(new HitboxesSettings(), new TestTheme(), new NoFriends());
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
            return new int[]{SYNC};
        }

        @Override
        public int primaryClientColor() {
            return SYNC;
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
