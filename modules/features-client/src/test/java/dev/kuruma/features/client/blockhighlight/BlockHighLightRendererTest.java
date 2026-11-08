package dev.kuruma.features.client.blockhighlight;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BlockHighLightRendererTest {
    @Test
    void rendererStartsInactive() {
        BlockHighLightRenderer renderer = renderer();

        assertFalse(renderer.active());
        renderer.setActive(true);
        assertTrue(renderer.active());
        renderer.setActive(false);
        assertFalse(renderer.active());
    }

    @Test
    void boxesAreCachedPerShape() {
        BlockHighLightRenderer renderer = renderer();
        VoxelShape shape = Shapes.box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

        List<AABB> first = renderer.boxes(shape);
        List<AABB> second = renderer.boxes(shape);

        assertSame(first, second);
        assertEquals(1, first.size());
        assertEquals(new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0), first.get(0));
    }

    @Test
    void emptyShapeHasNoBoxes() {
        assertTrue(renderer().boxes(Shapes.empty()).isEmpty());
    }

    private static BlockHighLightRenderer renderer() {
        return new BlockHighLightRenderer(new TestTheme());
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
