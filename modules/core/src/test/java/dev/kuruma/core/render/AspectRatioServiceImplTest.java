package dev.kuruma.core.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AspectRatioServiceImplTest {
    @Test
    void startsInactive() {
        AspectRatioServiceImpl service = new AspectRatioServiceImpl();

        assertFalse(service.active());
        assertEquals(1.0f, service.ratio());
    }

    @Test
    void applyStoresState() {
        AspectRatioServiceImpl service = new AspectRatioServiceImpl();
        service.apply(true, 2.3333333f);

        assertTrue(service.active());
        assertEquals(2.3333333f, service.ratio());
    }

    @Test
    void resetRestoresVanillaState() {
        AspectRatioServiceImpl service = new AspectRatioServiceImpl();
        service.apply(true, 0.5f);

        service.reset();

        assertFalse(service.active());
        assertEquals(1.0f, service.ratio());
    }
}
