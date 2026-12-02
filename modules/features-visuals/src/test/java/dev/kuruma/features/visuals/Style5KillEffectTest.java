package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.Setting;
import java.util.Random;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class Style5KillEffectTest {

    private static final float EPS = 1e-6f;

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void theVariantHasItsModeAndComesLast() {
        var feature = new KillEffectFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<KillEffectFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style5").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(KillEffectFeature.Variant.STYLE5);
        assertTrue(group.isVisible());
        assertFalse(feature.setting("effect").orElseThrow().isVisible());
        assertEquals(Style5KillEffect.Mode.LIGHTNING, feature.setting("style5mode").orElseThrow().value());
        var values = KillEffectFeature.Variant.values();
        // The ninth style's ash burst was added after it (ADR-0313).
        assertEquals(KillEffectFeature.Variant.STYLE5, values[values.length - 2]);
        assertEquals(KillEffectFeature.Variant.STYLE9, values[values.length - 1]);
        assertEquals(6, Style5KillEffect.Mode.values().length);
    }

    @Test
    void smootherStepIsTheQuinticCurve() {
        assertEquals(0f, Style5KillEffect.smootherStep(-1f), EPS);
        assertEquals(0.5f, Style5KillEffect.smootherStep(0.5f), EPS);
        assertEquals(1f, Style5KillEffect.smootherStep(2f), EPS);
        assertEquals(0.10351562f, Style5KillEffect.smootherStep(0.25f), EPS);
    }

    @Test
    void theHashGivesNumbersFromZeroToOneAndIsStable() {
        Random random = new Random(7);
        for (int i = 0; i < 1000; i++) {
            float value = Style5KillEffect.unit(random.nextLong());
            assertTrue(value >= 0f && value < 1f);
        }
        assertEquals(Style5KillEffect.unit(42L), Style5KillEffect.unit(42L));
        assertEquals(0f, Style5KillEffect.unit(0L));
    }

    @Test
    void aBoltFlickersBrightAtFirstThenDiesAway() {
        assertEquals(0.9f, Style5KillEffect.boltFade(0f, 8f), EPS);
        assertTrue(Style5KillEffect.boltFade(1.4f, 8f) >= 0.9f);
        float late = Style5KillEffect.boltFade(7.9f, 8f);
        assertTrue(late < 0.02f, "fade " + late);
        float mid = Style5KillEffect.boltFade(3f, 8f);
        float flicker = 0.55f + 0.45f * (float) Math.sin(3 * 7.3);
        float tail = 1f - Style5KillEffect.smootherStep((3f / 8f - 0.35f) / 0.65f);
        assertEquals(tail * flicker, mid, EPS);
    }

    @Test
    void theGroundBoltRisesInNineSteps() {
        var bolt = Style5KillEffect.groundBolt(new Random(5), 10, 64, -3);
        double[] p = bolt.points();
        assertEquals(30, p.length);
        assertEquals(10, p[0]);
        assertEquals(64, p[1]);
        assertEquals(-3, p[2]);
        Random check = new Random(5);
        float height = 9f + check.nextFloat() * 4f;
        assertEquals(64.0 + height, p[28], 1e-9);
        for (int i = 1; i < 10; i++) {
            double spread = i < 9 ? 0.55 : 0.55 * 0.4;
            assertTrue(Math.abs(p[i * 3] - 10) <= spread);
            assertTrue(p[i * 3 + 1] > p[i * 3 - 2]);
        }
        assertEquals(12, bolt.branches().length);
    }

    @Test
    void theStormStrikesFromOneHundredTwentyBlocksDownToTheSpot() {
        var bolt = Style5KillEffect.skyStrike(new Random(11), 0.5, 70, 0.5);
        double[] p = bolt.points();
        assertEquals(190, p[1], 1e-9);
        int last = p.length - 3;
        assertEquals(0.5, p[last]);
        assertEquals(70, p[last + 1]);
        assertEquals(0.5, p[last + 2]);
        for (int i = 3; i < last; i += 3) {
            double step = p[i - 2] - p[i + 1];
            assertTrue(step >= 6 && step <= 16, "step " + step);
        }
        assertEquals(30, bolt.branches().length);
    }

    @Test
    void theSameSeedGivesTheSameBolt() {
        long seed = Style5KillEffect.seed(1.25, -7.5, 21, 1234L);
        assertEquals(Double.doubleToLongBits(1.25) ^ Long.rotateLeft(Double.doubleToLongBits(-7.5), 21) ^ 1234L, seed);
        var first = Style5KillEffect.groundBolt(new Random(seed), 1.25, 60, -7.5);
        var second = Style5KillEffect.groundBolt(new Random(seed), 1.25, 60, -7.5);
        assertEquals(java.util.Arrays.toString(first.points()), java.util.Arrays.toString(second.points()));
        assertEquals(java.util.Arrays.toString(first.branches()), java.util.Arrays.toString(second.branches()));
    }

    @Test
    void theSpiralBuildsUpwardFromTheSpot() {
        float[] out = new float[5];
        assertTrue(Style5KillEffect.strandPoint(0, 0f, 0f, 0.1f, 0.96f, 1f, 0f, 1f, out));
        assertEquals(0.1f, out[0], EPS);
        assertEquals(0f, out[1], EPS);
        assertEquals(0.96f * 0.75f, out[3], EPS);
        assertEquals((int) (0.35f * 255f), (int) out[4]);
        assertTrue(Style5KillEffect.strandPoint(106, 0f, 0f, 0.1f, 0.96f, 1f, 0f, 1f, out));
        assertEquals(15f, out[1], EPS);
        // Above the head of a strand still building, nothing.
        assertFalse(Style5KillEffect.strandPoint(80, 0f, 0f, 0.1f, 0.96f, 1f, 0f, 0.5f, out));
    }

    @Test
    void burstAndSoulsStayInsideTheirRadius() {
        float[] out = new float[5];
        for (int i = 0; i < Style5KillEffect.BURST_PARTICLES; i++) {
            if (Style5KillEffect.burstPoint(99L, i, 1.65f, 0.85f, 1f, out)) {
                double length = Math.sqrt(out[0] * out[0] + out[2] * out[2]);
                assertTrue(length <= 1.65 * 1.25 + 1e-3);
                assertTrue(out[4] > 3 && out[4] <= 255);
            }
        }
        for (int i = 0; i < Style5KillEffect.SOULS; i++) {
            if (Style5KillEffect.soul(99L, i, 0.5f, 1f, out)) {
                assertTrue(out[1] >= 0.1f + 0.5f * 2.1f - EPS && out[1] <= 0.1f + 0.5f * 3.1f + EPS);
                assertTrue(out[3] >= 0.42f * 0.7f - EPS && out[3] <= 0.42f * 1.2f + EPS);
            }
        }
        assertFalse(Style5KillEffect.soul(99L, 0, 0.5f, 0f, out));
    }
}
