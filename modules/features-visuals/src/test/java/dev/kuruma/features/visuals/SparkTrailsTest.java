package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/** The sixth style's star sparks against the reference's life, fades and limits (ADR-0126). */
final class SparkTrailsTest {

    @Test
    void aSparkFadesInOverItsFirstTicksAndOutOverItsLast() {
        SparkTrails.Spark spark = new SparkTrails.Spark(new Vector3f(), new Vector3f(), 0xFFFFFFFF, 0.3f, false, 60, 6, 20, true);
        spark.age = 1;
        assertEquals(0.0f, spark.shown(0.0f), 1e-6f);
        spark.age = 4;
        assertEquals(0.5f, spark.shown(0.0f), 1e-6f);
        spark.age = 31;
        assertEquals(1.0f, spark.shown(0.0f), 1e-6f);
        spark.age = 51;
        assertEquals(0.5f, spark.shown(0.0f), 1e-6f);
    }

    @Test
    void sparksLiveTheirTicksAndAtMostFourThousandAreBorn() {
        SparkTrails sparks = new SparkTrails();
        sparks.add(new Vector3f(), new Vector3f(0.1f, 0, 0), 0xFFFFFFFF, 0.3f, false, 3, 1, 1);
        sparks.tick();
        sparks.tick();
        assertEquals(1, sparks.size());
        sparks.tick();
        assertEquals(0, sparks.size());
        for (int i = 0; i < SparkTrails.CAPACITY + 10; i++) {
            sparks.add(new Vector3f(), new Vector3f(), 0xFFFFFFFF, 0.3f, false);
        }
        assertEquals(SparkTrails.CAPACITY, sparks.size());
    }

    @Test
    void aSparklingSparkShedsThreeSmallSparksATick() {
        SparkTrails sparks = new SparkTrails();
        sparks.add(new Vector3f(), new Vector3f(0, 0.1f, 0), 0xFFFFFFFF, 0.36f, true, 60, 6, 20);
        sparks.tick();
        assertEquals(4, sparks.size());
        sparks.tick();
        assertTrue(sparks.size() >= 7);
    }
}
