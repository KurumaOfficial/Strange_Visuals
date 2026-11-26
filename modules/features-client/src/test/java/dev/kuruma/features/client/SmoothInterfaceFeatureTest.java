package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import net.minecraft.client.CameraType;
import org.junit.jupiter.api.Test;

final class SmoothInterfaceFeatureTest {

    @Test
    void showsPerspectiveSettingOnlyWhenCameraTweaksDoesNotOwnPlacement() {
        var feature = new SmoothInterfaceFeature();
        var cameraTweaks = new CameraTweaksFeature();
        var services = new TestServices();
        var overrides = new FakeOverrides();
        services.put(Overrides.class, overrides);
        feature.onInstalled(services);
        var perspective = (BooleanSetting) feature.setting("smoothcamera").orElseThrow();
        var transition = (BooleanSetting) cameraTweaks.setting("smoothtransition").orElseThrow();
        assertTrue(perspective.isVisible());
        perspective.set(false);

        cameraTweaks.onEnable(services);
        assertSame(cameraTweaks, overrides.get(OverrideSlots.CAMERA_PLACEMENT));
        assertFalse(perspective.isVisible());
        transition.set(false);
        assertFalse(perspective.isVisible());

        feature.onEnable(services);
        feature.onDisable(services);
        assertFalse(perspective.isVisible());
        cameraTweaks.onDisable(services);
        assertTrue(perspective.isVisible());
        assertFalse(perspective.get());
    }

    @Test
    void startupRegistersWithoutClientOptionsAndSeedsTheFirstAvailablePerspective() {
        var feature = new SmoothInterfaceFeature();
        var services = new TestServices();
        var overrides = new FakeOverrides();
        services.put(Overrides.class, overrides);

        feature.onEnable(services);
        feature.onTick(services);
        assertSame(feature, overrides.get(OverrideSlots.INTERFACE_MOTION));
        assertEquals(1.0f, feature.cameraDistance());

        feature.updatePerspective(CameraType.FIRST_PERSON);
        assertEquals(0.0f, feature.cameraDistance());
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.INTERFACE_MOTION));

        feature.onEnable(services);
        feature.updatePerspective(CameraType.THIRD_PERSON_BACK);
        assertEquals(1.0f, feature.cameraDistance());
    }

    @Test
    void retargetsHotbarFromItsCurrentPositionAndResetsWhenToggled() {
        var feature = new SmoothInterfaceFeature();
        var enabled = (BooleanSetting) feature.setting("smoothhotbar").orElseThrow();
        var duration = (FloatSetting) feature.setting("hotbarspeed").orElseThrow();
        assertFalse(duration.isVisible());
        assertEquals(3.5f, feature.hotbarPosition(null, 5, 3.5f));

        enabled.set(true);
        assertTrue(duration.isVisible());
        assertEquals(100, duration.get());
        duration.set(204);
        assertEquals(200, duration.get());
        assertEquals(0, feature.animateHotbar(0, 0));
        assertEquals(0, feature.animateHotbar(8, 10_000_000));
        assertEquals(6, feature.animateHotbar(8, 110_000_000));
        assertEquals(6, feature.animateHotbar(2, 110_000_000));
        assertEquals(3, feature.animateHotbar(2, 210_000_000));
        assertEquals(2, feature.animateHotbar(2, 310_000_000));

        enabled.set(false);
        assertEquals(8, feature.hotbarPosition(null, 8, 8));
        enabled.set(true);
        assertEquals(8, feature.animateHotbar(8, 410_000_000));
    }
}
