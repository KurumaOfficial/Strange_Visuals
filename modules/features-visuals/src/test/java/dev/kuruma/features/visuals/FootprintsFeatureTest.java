package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FootprintsFeatureTest {

    @Test
    void printFadesInOverTheFirstFifthAndOutOverTheLast() {
        assertEquals(0.0f, FootprintsFeature.opacity(0.0f), 1e-6f);
        assertEquals(0.5f, FootprintsFeature.opacity(0.1f), 1e-6f);
        assertEquals(1.0f, FootprintsFeature.opacity(0.5f), 1e-6f);
        assertEquals(0.5f, FootprintsFeature.opacity(0.9f), 1e-5f);
        assertEquals(0.0f, FootprintsFeature.opacity(1.2f), 1e-6f);
    }

    @Test
    void printTurnsByMotionThenByWhereThePlayerWent() {
        assertEquals(0.0f, FootprintsFeature.yaw(0.0, 0.2, 5.0, 0.0), 1e-5f);
        assertEquals(90.0f, FootprintsFeature.yaw(-0.2, 0.0, 0.0, 0.0), 1e-5f);
        assertEquals(-90.0f, FootprintsFeature.yaw(0.0, 0.0, 1.5, 0.0), 1e-5f);
        assertEquals(0.0f, FootprintsFeature.yaw(0.0, 0.0, 0.0, 0.0), 1e-6f);
    }
}
