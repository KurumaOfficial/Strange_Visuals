package dev.kuruma.core.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LightServiceImplTest {
    @Test
    void startsInactiveWithVanillaWhite() {
        LightServiceImpl service = new LightServiceImpl();

        assertFalse(service.active());
        assertEquals(0xFFFFFFFF, service.color());
    }

    @Test
    void applyStoresStateAndComponents() {
        LightServiceImpl service = new LightServiceImpl();
        service.apply(true, 0x80FF0000);

        assertTrue(service.active());
        assertEquals(0x80FF0000, service.color());
        assertEquals(1.0f, service.red());
        assertEquals(0.0f, service.green());
        assertEquals(0.0f, service.blue());
    }

    @Test
    void resetRestoresVanillaState() {
        LightServiceImpl service = new LightServiceImpl();
        service.apply(true, 0xFF112233);

        service.reset();

        assertFalse(service.active());
        assertEquals(0xFFFFFFFF, service.color());
    }

    @Test
    void soupDefaultColorComponents() {
        LightServiceImpl service = new LightServiceImpl();
        service.apply(true, 0xFFD97757);

        assertEquals(217.0f / 255.0f, service.red());
        assertEquals(119.0f / 255.0f, service.green());
        assertEquals(87.0f / 255.0f, service.blue());
    }
}
