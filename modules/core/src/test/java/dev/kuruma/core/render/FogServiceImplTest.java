package dev.kuruma.core.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FogServiceImplTest {
    @Test
    void startsInactiveWithSoupDefaults() {
        FogServiceImpl service = new FogServiceImpl();

        assertFalse(service.active());
        assertEquals(100.0f, service.distance());
        assertEquals(0xFFFFFFFF, service.color());
    }

    @Test
    void applyStoresStateAndSplitsComponents() {
        FogServiceImpl service = new FogServiceImpl();
        service.apply(true, 50.0f, 0x80FF0000);

        assertTrue(service.active());
        assertEquals(50.0f, service.distance());
        assertEquals(0x80FF0000, service.color());
        assertEquals(1.0f, service.red());
        assertEquals(0.0f, service.green());
        assertEquals(0.0f, service.blue());
        assertEquals(128.0f / 255.0f, service.alpha());
    }

    @Test
    void applyClampsDistanceToSoupRange() {
        FogServiceImpl service = new FogServiceImpl();

        service.apply(true, 5.0f, 0xFFFFFFFF);
        assertEquals(20.0f, service.distance());

        service.apply(true, 500.0f, 0xFFFFFFFF);
        assertEquals(200.0f, service.distance());
    }

    @Test
    void resetRestoresVanillaFog() {
        FogServiceImpl service = new FogServiceImpl();
        service.apply(true, 42.0f, 0xFF112233);

        service.reset();

        assertFalse(service.active());
        assertEquals(100.0f, service.distance());
        assertEquals(0xFFFFFFFF, service.color());
    }

    @Test
    void soupDefaultColorComponents() {
        FogServiceImpl service = new FogServiceImpl();
        service.apply(true, 100.0f, 0xFFD97757);

        assertEquals(217.0f / 255.0f, service.red());
        assertEquals(119.0f / 255.0f, service.green());
        assertEquals(87.0f / 255.0f, service.blue());
        assertEquals(1.0f, service.alpha());
    }
}
