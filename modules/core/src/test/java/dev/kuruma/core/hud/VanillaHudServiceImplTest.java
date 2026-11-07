package dev.kuruma.core.hud;

import dev.kuruma.api.hud.VanillaHudElement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VanillaHudServiceImplTest {
    @Test
    void hidesAndRestoresIndependentLayers() {
        VanillaHudServiceImpl service = new VanillaHudServiceImpl();

        service.setHidden(VanillaHudElement.HOTBAR, true);
        service.setHidden(VanillaHudElement.STATUS_BARS, true);

        assertTrue(service.isHidden(VanillaHudElement.HOTBAR));
        assertTrue(service.isHidden(VanillaHudElement.STATUS_BARS));
        assertFalse(service.isHidden(VanillaHudElement.EXPERIENCE_LEVEL));

        service.setHidden(VanillaHudElement.HOTBAR, false);
        assertFalse(service.isHidden(VanillaHudElement.HOTBAR));
        assertTrue(service.isHidden(VanillaHudElement.STATUS_BARS));

        service.setHidden(VanillaHudElement.STATUS_BARS, false);
        assertFalse(service.isHidden(VanillaHudElement.STATUS_BARS));
    }

    @Test
    void repeatedWritesAreIdempotent() {
        VanillaHudServiceImpl service = new VanillaHudServiceImpl();

        service.setHidden(VanillaHudElement.EXPERIENCE_LEVEL, true);
        service.setHidden(VanillaHudElement.EXPERIENCE_LEVEL, true);
        assertTrue(service.isHidden(VanillaHudElement.EXPERIENCE_LEVEL));

        service.setHidden(VanillaHudElement.EXPERIENCE_LEVEL, false);
        service.setHidden(VanillaHudElement.EXPERIENCE_LEVEL, false);
        assertFalse(service.isHidden(VanillaHudElement.EXPERIENCE_LEVEL));
    }
}
