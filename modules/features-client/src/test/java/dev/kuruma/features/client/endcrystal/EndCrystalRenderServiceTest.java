package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.client.perf.AllocationProbe;
import dev.kuruma.render.PaletteColor;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EndCrystalRenderServiceTest {
    @Test
    void startsInactiveAndCanBeCleared() {
        EndCrystalRenderService service = service();

        assertFalse(service.active());
        service.setActive(true);
        assertTrue(service.active());
        service.clearTracking();
        service.setActive(false);
        assertFalse(service.active());
    }

    @Test
    void singleWaveColorIsStatic() {
        assertEquals(0xFFFF0000, PaletteColor.wave(
            new int[]{0xFFFF0000},
            1,
            12_345L,
            1.0f,
            0
        ));
    }

    @Test
    void twoColorWaveFoldsAtHalfCycle() {
        int[] colors = new int[]{0xFFFF0000, 0xFF0000FF};

        assertEquals(0xFFFF0000, PaletteColor.wave(colors, 2, 0L, 1.0f, 0));
        assertEquals(0xFF7F007F, PaletteColor.wave(colors, 2, 8L * 90L, 1.0f, 0));
        assertEquals(0xFF0000FF, PaletteColor.wave(colors, 2, 8L * 180L, 1.0f, 0));
    }

    @Test
    void vertexGradientUsesAngleOffset() {
        int[] colors = new int[]{0xFFFF0000, 0xFF00FF00, 0xFF0000FF};

        assertEquals(0xFFFF0000, PaletteColor.vertex(colors, 3, 0, 0L, 1.0f));
        assertEquals(0xFF00FF00, PaletteColor.vertex(colors, 3, 0, 8L * 120L, 1.0f));
        assertEquals(0xFF007F7F, PaletteColor.vertex(colors, 3, 0, 8L * 180L, 1.0f));
    }

    @Test
    void alphaFadeScalesExistingAlpha() {
        assertEquals(0x7FFF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 0.5f));
        assertEquals(0x00FF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 2.0f));
        assertEquals(0x40FF0000, EndCrystalRenderService.applyAlpha(0x80FF0000, 0.5f));
        assertEquals(0x00FF0000, EndCrystalRenderService.applyAlpha(0x01FF0000, 0.5f));
    }

    @Test
    void poseSnapshotPreservesEveryChannelIncludingLayerScale() {
        EndCrystalModel model = testModel();
        float[] expected = new float[EndCrystalRenderService.POSE_CHANNELS];
        fillDistinctChannels(model.base, 0);
        fillDistinctChannels(model.outerGlass, 100);
        fillDistinctChannels(model.innerGlass, 200);
        fillDistinctChannels(model.cube, 300);
        model.innerGlass.xScale = 0.875f;
        model.innerGlass.yScale = 0.875f;
        model.innerGlass.zScale = 0.875f;
        model.cube.xScale = 0.765625f;
        model.cube.yScale = 0.765625f;
        model.cube.zScale = 0.765625f;
        EndCrystalRenderService.capturePose(model, expected);

        clearChannels(model.base);
        clearChannels(model.outerGlass);
        clearChannels(model.innerGlass);
        clearChannels(model.cube);
        EndCrystalRenderService.restorePose(model, expected);

        float[] actual = new float[EndCrystalRenderService.POSE_CHANNELS];
        EndCrystalRenderService.capturePose(model, actual);
        assertArrayEquals(expected, actual);
        assertEquals(0.875f, model.innerGlass.xScale);
        assertEquals(0.765625f, model.cube.zScale);
    }

    @Test
    void trackingReusesSlotsForUnchangedPositions() {
        EndCrystalRenderService service = service();
        EndCrystalModel model = testModel();

        service.trackPose(1.5, 64.0, 3.5, model);
        service.trackPose(1.5, 64.0, 3.5, model);
        assertEquals(1, service.trackedCrystals());

        service.trackPose(1.5, 64.0, 4.5, model);
        assertEquals(2, service.trackedCrystals());

        service.clearTracking();
        assertEquals(0, service.trackedCrystals());
    }

    @Test
    void steadyStateTrackingDoesNotAllocate() {
        EndCrystalRenderService service = service();
        EndCrystalModel model = testModel();
        service.trackPose(1.5, 64.0, 3.5, model);

        AllocationProbe.assertNoAllocation(
            "EndCrystalRenderService.trackPose",
            () -> service.trackPose(1.5, 64.0, 3.5, model)
        );
    }

    @Test
    void manualAnimationMatchesVanillaSetupAnim() {
        EndCrystalModel vanillaModel = testModel();
        EndCrystalModel manualModel = testModel();
        EndCrystalRenderService service = service();
        EndCrystalRenderState state = new EndCrystalRenderState();

        for (float age : new float[]{0.0f, 0.25f, 1.0f, 7.5f, 31.4159f, 1234.5f, -3.0f}) {
            state.ageInTicks = age;
            vanillaModel.setupAnim(state);
            service.animateModel(manualModel, age);

            float[] expected = new float[EndCrystalRenderService.POSE_CHANNELS];
            float[] actual = new float[EndCrystalRenderService.POSE_CHANNELS];
            EndCrystalRenderService.capturePose(vanillaModel, expected);
            EndCrystalRenderService.capturePose(manualModel, actual);
            assertArrayEquals(expected, actual, "animation age " + age);
        }
    }

    @Test
    void steadyStateAnimationDoesNotAllocate() {
        EndCrystalRenderService service = service();
        EndCrystalModel model = testModel();
        service.animateModel(model, 3.5f);

        AllocationProbe.assertNoAllocation(
            "EndCrystalRenderService.animateModel",
            () -> service.animateModel(model, 3.5f)
        );
    }

    private static void fillDistinctChannels(ModelPart part, int seed) {
        part.x = seed + 0.5f;
        part.y = seed + 1.5f;
        part.z = seed + 2.5f;
        part.xRot = seed + 3.5f;
        part.yRot = seed + 4.5f;
        part.zRot = seed + 5.5f;
        part.xScale = seed + 6.5f;
        part.yScale = seed + 7.5f;
        part.zScale = seed + 8.5f;
    }

    private static void clearChannels(ModelPart part) {
        part.x = 0.0f;
        part.y = 0.0f;
        part.z = 0.0f;
        part.xRot = 0.0f;
        part.yRot = 0.0f;
        part.zRot = 0.0f;
        part.xScale = 1.0f;
        part.yScale = 1.0f;
        part.zScale = 1.0f;
    }

    private static EndCrystalModel testModel() {
        ModelPart cube = new ModelPart(List.of(), Map.of());
        cube.setInitialPose(PartPose.ZERO.withScale(0.765625f));
        ModelPart innerGlass = new ModelPart(List.of(), Map.of("cube", cube));
        innerGlass.setInitialPose(PartPose.ZERO.withScale(0.875f));
        ModelPart outerGlass = new ModelPart(List.of(), Map.of("inner_glass", innerGlass));
        outerGlass.setInitialPose(PartPose.offset(0.0f, 24.0f, 0.0f));
        ModelPart base = new ModelPart(List.of(), Map.of());
        ModelPart root = new ModelPart(
            List.of(),
            Map.of("base", base, "outer_glass", outerGlass)
        );
        return new EndCrystalModel(root);
    }

    private static EndCrystalRenderService service() {
        return new EndCrystalRenderService(new EndCrystalSettings(), new TestTheme());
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
