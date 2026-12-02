package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FogBlurKernelTest {

    @Test
    void usesFourResolutionTiersAndKeepsConstantColors() {
        assertEquals(0.85f, FogBlurKernel.scale(5));
        assertEquals(0.70f, FogBlurKernel.scale(6));
        assertEquals(0.55f, FogBlurKernel.scale(10));
        assertEquals(0.45f, FogBlurKernel.scale(14));
        var kernel = new FogBlurKernel();
        for (int strength = 1; strength <= 14; strength++) {
            for (boolean paired : new boolean[] {false, true}) {
                kernel.compute(strength, FogBlurKernel.scale(strength), paired);
                float mass = kernel.center();
                for (int tap = 0; tap < kernel.count(); tap++) {
                    assertTrue(kernel.weight(tap) > 0);
                    mass += 2 * kernel.weight(tap);
                }
                assertEquals(1f, mass, 1e-6f);
            }
        }
    }

    @Test
    void pairedSamplesPreserveWeightsIncludingTheUnpairedEdge() {
        var full = new FogBlurKernel();
        var paired = new FogBlurKernel();
        for (int strength = 1; strength <= 14; strength++) {
            float scale = FogBlurKernel.scale(strength);
            full.compute(strength, scale, false);
            paired.compute(strength, scale, true);
            assertEquals((full.count() + 1) / 2, paired.count());
            assertEquals(full.center(), paired.center(), 1e-6f);
            for (int sample = 0; sample < paired.count(); sample++) {
                int index = sample * 2;
                float offset = paired.offset(sample) - full.offset(index);
                float weight = paired.weight(sample);
                assertEquals(full.weight(index), weight * (1 - offset), 1e-6f);
                assertEquals(index + 1 < full.count() ? full.weight(index + 1) : 0f, weight * offset, 1e-6f);
            }
        }
    }

    /**
     * The numbers {@code tools/verify/fog_blur_port_check.py} feeds the shader from its own port of this kernel; if the
     * kernel changes, the script's port changes with it.
     */
    @Test
    void keepsTheValuesTheVerificationScriptPorts() {
        var kernel = new FogBlurKernel();
        kernel.compute(6, FogBlurKernel.scale(6), true);
        assertEquals(6, kernel.count());
        assertEquals(0.075420f, kernel.center(), 1e-6f);
        assertEquals(1.487143f, kernel.offset(0), 1e-5f);
        assertEquals(3.470029f, kernel.offset(1), 1e-5f);
        assertEquals(0.144558f, kernel.weight(0), 1e-5f);
        assertEquals(0.121959f, kernel.weight(1), 1e-5f);
        kernel.compute(6, FogBlurKernel.scale(6), false);
        assertEquals(12, kernel.count());
        assertEquals(0.074138f, kernel.weight(0), 1e-5f);
        kernel.compute(14, FogBlurKernel.scale(14), true);
        assertEquals(10, kernel.count());
        assertEquals(0.047976f, kernel.center(), 1e-6f);
        assertEquals(0.094311f, kernel.weight(0), 1e-5f);
    }
}
