package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.JumpService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JumpCirclesFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        JumpCirclesFeature feature = new JumpCirclesFeature(
            new TestTheme(),
            new TestJumps()
        );

        assertEquals("jumpcircles", feature.id());
        assertEquals(FeatureCategory.VISUALS, feature.category());
        assertEquals("module.jumpcircles.name", feature.nameKey());
        assertEquals("module.jumpcircles.desc", feature.descriptionKey());
        assertEquals(13, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void jumpHookFollowsEnableLifecycle() {
        TestJumps jumps = new TestJumps();
        JumpCirclesFeature feature = new JumpCirclesFeature(new TestTheme(), jumps);

        feature.onEnable();
        assertTrue(jumps.listening);
        jumps.emit(1.0, 2.0, 3.0);
        assertEquals(1, feature.activeCircleCount());

        feature.onDisable();
        assertFalse(jumps.listening);
        assertEquals(0, feature.activeCircleCount());
    }

    private static final class TestJumps implements JumpService {
        private JumpListener listener;
        private boolean listening;

        @Override
        public void listen(JumpListener listener) {
            this.listener = listener;
            this.listening = true;
        }

        @Override
        public void clear() {
            listener = null;
            listening = false;
        }

        @Override
        public void onJump(double x, double y, double z) {
            if (listener != null) {
                listener.onJump(x, y, z);
            }
        }

        void emit(double x, double y, double z) {
            onJump(x, y, z);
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
