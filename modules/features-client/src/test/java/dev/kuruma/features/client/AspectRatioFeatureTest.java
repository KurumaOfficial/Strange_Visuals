package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Aspect ratio and no-fire against the reference's settings. */
class AspectRatioFeatureTest {

    private final FakeOverrides overrides = new FakeOverrides();
    private final TestServices services = new TestServices();

    @BeforeEach
    void services() {
        services.put(Overrides.class, overrides);
    }

    @Test
    void theFactorIsTheRatioUntilAPresetIsUsed() {
        AspectRatioFeature feature = new AspectRatioFeature();
        feature.onEnable(services);
        assertEquals(1.0f, overrides.get(OverrideSlots.ASPECT_RATIO));

        setting(feature, "factor").set(1.5f);
        assertEquals(1.5f, overrides.get(OverrideSlots.ASPECT_RATIO));

        setting(feature, "usepreset").set(true);
        assertEquals(16.0f / 9.0f, overrides.get(OverrideSlots.ASPECT_RATIO));

        setting(feature, "preset").set(AspectPreset.CLASSIC_4_3);
        assertEquals(4.0f / 3.0f, overrides.get(OverrideSlots.ASPECT_RATIO));

        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.ASPECT_RATIO));
    }

    @Test
    void noFireLowersAndFadesTheFlamesByDefault() {
        NoFireFeature feature = new NoFireFeature();
        feature.onEnable(services);
        assertEquals(new FireValue(false, -0.2f, 0.5f), overrides.get(OverrideSlots.FIRE_OVERLAY));

        setting(feature, "hidefire").set(true);
        assertEquals(true, overrides.get(OverrideSlots.FIRE_OVERLAY).hidden());
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(Feature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }
}
