package dev.kuruma.core.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BrightServiceImplTest {
    @Test
    void startsInactive() {
        BrightServiceImpl service = new BrightServiceImpl();

        assertFalse(service.active());
        assertEquals(1.0f, service.brightness());
    }

    @Test
    void applyStoresAndClampsBrightness() {
        BrightServiceImpl service = new BrightServiceImpl();

        service.apply(true, 0.5f);
        assertTrue(service.active());
        assertEquals(0.5f, service.brightness());

        service.apply(true, -2.0f);
        assertEquals(0.0f, service.brightness());

        service.apply(true, 4.0f);
        assertEquals(1.0f, service.brightness());
    }

    @Test
    void resetRestoresVanillaState() {
        BrightServiceImpl service = new BrightServiceImpl();
        service.apply(true, 0.2f);

        service.reset();

        assertFalse(service.active());
        assertEquals(1.0f, service.brightness());
    }
}
