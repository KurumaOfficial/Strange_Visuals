package dev.kuruma.core.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TimeServiceImplTest {
    @Test
    void startsInactive() {
        TimeServiceImpl service = new TimeServiceImpl();

        assertFalse(service.active());
        assertEquals(12.0f, service.hours());
    }

    @Test
    void applyStoresAndClampsHours() {
        TimeServiceImpl service = new TimeServiceImpl();

        service.apply(true, 6.5f);
        assertTrue(service.active());
        assertEquals(6.5f, service.hours());

        service.apply(true, -1.0f);
        assertEquals(0.0f, service.hours());

        service.apply(true, 30.0f);
        assertEquals(24.0f, service.hours());
    }

    @Test
    void resetRestoresServerState() {
        TimeServiceImpl service = new TimeServiceImpl();
        service.apply(true, 18.0f);

        service.reset();

        assertFalse(service.active());
        assertEquals(12.0f, service.hours());
    }
}
