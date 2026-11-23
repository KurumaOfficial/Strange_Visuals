package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import net.minecraft.client.CameraType;
import org.junit.jupiter.api.Test;

final class SmoothInterfaceFeatureTest {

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
}
