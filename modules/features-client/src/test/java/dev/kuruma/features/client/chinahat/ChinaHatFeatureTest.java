package dev.kuruma.features.client.chinahat;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.social.FriendService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChinaHatFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        ChinaHatFeature feature = new ChinaHatFeature(new TestTheme(), new NoFriends());

        assertEquals("chinahat", feature.id());
        assertEquals(FeatureCategory.VISUALS, feature.category());
        assertEquals("module.chinahat.name", feature.nameKey());
        assertEquals("module.chinahat.desc", feature.descriptionKey());
        assertEquals(7, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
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
