package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class FriendsTargetRenderFeatureTest {
    private static final FriendService NO_FRIENDS = playerId -> false;

    @Test
    void featureExposesSoupMetadata() {
        TargetRenderFeature targetRender = new TargetRenderFeature(new TestTheme());
        FriendsTargetRenderFeature feature = new FriendsTargetRenderFeature(
            new TestTheme(),
            NO_FRIENDS,
            targetRender
        );

        assertEquals("friendstargetrender", feature.id());
        assertEquals(FeatureCategory.VISUALS, feature.category());
        assertEquals(21, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
    }

    @Test
    void enableAndDisableAreIdempotent() {
        TargetRenderFeature targetRender = new TargetRenderFeature(new TestTheme());
        FriendsTargetRenderFeature feature = new FriendsTargetRenderFeature(
            new TestTheme(),
            NO_FRIENDS,
            targetRender
        );

        feature.onEnable();
        feature.onEnable();
        feature.onDisable();
        feature.onDisable();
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
        public void apply(
            ThemePalette palette,
            int[] clientColors,
            float fadeSpeed
        ) {
        }
    }
}
