package dev.kuruma.features.client.killeffect;

import dev.kuruma.api.feature.FeatureCategory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class KillEffectFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        KillEffectFeature feature = new KillEffectFeature(
            new TestTheme(),
            new TestFriends()
        );

        assertEquals("killeffect", feature.id());
        assertEquals(FeatureCategory.OTHER, feature.category());
        assertEquals(19, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
    }

    @Test
    void targetFilterMatchesSoup() {
        assertEquals(true, KillTargetType.BOTH.allows(true));
        assertEquals(true, KillTargetType.BOTH.allows(false));
        assertEquals(true, KillTargetType.PLAYER.allows(true));
        assertEquals(false, KillTargetType.PLAYER.allows(false));
        assertEquals(false, KillTargetType.MOBS.allows(true));
        assertEquals(true, KillTargetType.MOBS.allows(false));
    }

    @Test
    void soundTypesAreNamespaced() {
        assertEquals(7, KillSoundType.values().length);
        assertEquals("kill_sounds/neptune", KillSoundType.NEPTUNE.path());
        assertEquals(
            "minecraft:kill_sounds/neptune",
            KillSoundType.NEPTUNE.location().toString()
        );
        assertEquals(
            "setting.killeffect.soundtype.final_blink.name",
            KillSoundType.FINAL_BLINK.translationKey()
        );
    }

    private static final class TestFriends implements dev.kuruma.api.social.FriendService {
        @Override
        public boolean isFriend(java.util.UUID playerId) {
            return false;
        }
    }

    private static final class TestTheme implements dev.kuruma.api.theme.ThemeService {
        @Override
        public dev.kuruma.api.theme.ThemePalette palette() {
            return dev.kuruma.api.theme.ThemePalettes.DARK;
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
            dev.kuruma.api.theme.ThemePalette palette,
            int[] clientColors,
            float fadeSpeed
        ) {
        }
    }
}
