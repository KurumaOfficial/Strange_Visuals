package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FireValue;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.Setting;
import java.util.Set;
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
        assertEquals(1.0f, ratio());

        setting(feature, "factor").set(1.5f);
        assertEquals(1.5f, ratio());

        setting(feature, "usepreset").set(true);
        assertEquals(16.0f / 9.0f, ratio());

        setting(feature, "preset").set(AspectPreset.CLASSIC_4_3);
        assertEquals(4.0f / 3.0f, ratio());

        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.ASPECT_RATIO));
    }

    @Test
    void systemUsesAnAbsoluteRatioRoundedToTenths() {
        AspectRatioFeature feature = new AspectRatioFeature();
        Setting<Float> stretch = setting(feature, "stretchstrength");
        feature.onEnable(services);
        assertFalse(stretch.isVisible());

        setting(feature, "usepreset").set(true);
        setting(feature, "preset").set(AspectPreset.SYSTEM);
        assertTrue(stretch.isVisible());
        assertFalse(setting(feature, "customratio").isVisible());
        assertEquals(1.0f, ratio());

        stretch.set(1.74f);
        assertEquals(1.7f, ratio());
        stretch.set(0.04f);
        assertEquals(0.1f, ratio());
        stretch.set(10.4f);
        assertEquals(10.0f, ratio());

        setting(feature, "preset").set(AspectPreset.CUSTOM);
        stretch.set(5.0f);
        assertFalse(stretch.isVisible());
        assertEquals(2.0f, ratio());
        feature.onDisable(services);
        stretch.set(3.0f);
        assertNull(overrides.get(OverrideSlots.ASPECT_RATIO));
    }

    @Test
    void linkenUsesItsOwnRatioRangeAndStep() {
        AspectRatioFeature feature = new AspectRatioFeature();
        Setting<Float> linkenRatio = setting(feature, "linkenratio");
        Setting<AspectPreset> preset = setting(feature, "preset");
        feature.onEnable(services);
        assertFalse(linkenRatio.isVisible());
        setting(feature, "stretchstrength").set(2.6f);
        setting(feature, "usepreset").set(true);
        preset.set(AspectPreset.LINKEN);
        assertTrue(linkenRatio.isVisible());
        assertEquals(1.75f, ratio());
        linkenRatio.set(1.77f);
        assertEquals(1.75f, ratio());
        linkenRatio.set(1.78f);
        assertEquals(1.8f, ratio());
        linkenRatio.set(0f);
        assertEquals(0.1f, ratio());
        linkenRatio.set(8.0f);
        assertEquals(5.0f, ratio());

        preset.set(AspectPreset.SYSTEM);
        assertFalse(linkenRatio.isVisible());
        assertEquals(2.6f, ratio());
        feature.onDisable(services);
        linkenRatio.set(3.5f);
        assertNull(overrides.get(OverrideSlots.ASPECT_RATIO));
    }

    private float ratio() {
        return overrides.get(OverrideSlots.ASPECT_RATIO).ratio(1.0f);
    }

    @Test
    void theSixthStyleHasItsOwnRatioInHundredths() {
        AspectRatioFeature feature = new AspectRatioFeature();
        Setting<Float> style6 = setting(feature, "style6ratio");
        feature.onEnable(services);
        assertFalse(style6.isVisible());
        setting(feature, "usepreset").set(true);
        setting(feature, "preset").set(AspectPreset.STYLE6);
        assertTrue(style6.isVisible());
        assertEquals(1.78f, ratio());
        style6.set(0.2f);
        assertEquals(0.5f, ratio());
        style6.set(3.4f);
        assertEquals(3.0f, ratio());
        style6.set(2.333f);
        assertEquals(2.33f, ratio(), 1e-6f);
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.ASPECT_RATIO));
    }

    @Test
    void aSmoothChangeGlidesFromTheWindowWithAQuarticEaseOut() {
        long[] now = {0L};
        RatioTransition transition = new RatioTransition(() -> now[0]);
        transition.restartFromWindow(4.0f / 3.0f);
        assertEquals(16.0f / 9.0f, transition.ratio(16.0f / 9.0f), 1e-6f);
        now[0] = RatioTransition.DURATION_NANOS / 2;
        float half = (float) (16.0 / 9.0 + (4.0 / 3.0 - 16.0 / 9.0) * (1.0 - Math.pow(0.5, 4)));
        assertEquals(half, transition.ratio(16.0f / 9.0f), 1e-5f);
        now[0] = RatioTransition.DURATION_NANOS;
        assertEquals(4.0f / 3.0f, transition.ratio(16.0f / 9.0f), 1e-6f);

        // A new target starts from the value on screen, not from the old target.
        now[0] = 1_000_000_000L;
        transition.glide(1.0f);
        now[0] += RatioTransition.DURATION_NANOS / 4;
        float quarter = (float) (4.0 / 3.0 + (1.0 - 4.0 / 3.0) * RatioTransition.easeOutQuart(0.25));
        assertEquals(quarter, transition.ratio(2.0f), 1e-5f);
        transition.glide(2.0f);
        now[0] += RatioTransition.DURATION_NANOS;
        assertEquals(2.0f, transition.ratio(5.0f), 1e-6f);
        transition.snap(1.5f);
        assertEquals(1.5f, transition.ratio(5.0f));
    }

    @Test
    void noFireLowersAndFadesTheFlamesByDefault() {
        NoRenderFeature feature = new NoRenderFeature();
        feature.onEnable(services);
        assertEquals(new FireValue(false, -0.2f, 0.5f), overrides.get(OverrideSlots.FIRE_OVERLAY));

        setting(feature, "hidefire").set(true);
        assertEquals(true, overrides.get(OverrideSlots.FIRE_OVERLAY).hidden());
    }

    @Test
    void noRenderHidesStrangesOverlaysByDefault() {
        NoRenderFeature feature = new NoRenderFeature();
        feature.onEnable(services);
        assertEquals(new OverrideSlots.HiddenOverlays(true, true, true, true, false), overrides.get(OverrideSlots.HIDDEN_OVERLAYS));

        setting(feature, "scoreboard").set(true);
        assertEquals(true, overrides.get(OverrideSlots.HIDDEN_OVERLAYS).scoreboard());

        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.HIDDEN_OVERLAYS));
    }

    @Test
    void systemOverlayPresetHasIndependentSettingsAndClearsItsOverrides() {
        NoRenderFeature feature = new NoRenderFeature();
        feature.onEnable(services);
        setting(feature, "variant").set(NoRenderFeature.Variant.SYSTEM);
        assertFalse(setting(feature, "hidefire").isVisible());
        assertEquals(new FireValue(true, 0f, 1f), overrides.get(OverrideSlots.FIRE_OVERLAY));
        assertEquals(new OverrideSlots.HiddenOverlays(false, true, false, false, true, Set.of(OverlayEffect.WALK_BOB,
            OverlayEffect.NAUSEA, OverlayEffect.ATTACK_INDICATOR, OverlayEffect.STATUS_EFFECTS, OverlayEffect.SCOREBOARD,
            OverlayEffect.BOSS_BARS, OverlayEffect.AIR_BUBBLES)), overrides.get(OverrideSlots.HIDDEN_OVERLAYS));
        setting(feature, "systemprecipitation").set(true);
        assertTrue(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().contains(OverlayEffect.PRECIPITATION));

        setting(feature, "variant").set(NoRenderFeature.Variant.CUSTOM);
        assertEquals(new FireValue(false, -0.2f, 0.5f), overrides.get(OverrideSlots.FIRE_OVERLAY));
        assertTrue(overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects().isEmpty());
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.HIDDEN_OVERLAYS));
        assertNull(overrides.get(OverrideSlots.FIRE_OVERLAY));
    }

    @Test
    void cleanHudHidesOnlyTheSlotsAndClosedChatAlongsideOtherSystemSettings() {
        NoRenderFeature feature = new NoRenderFeature();
        feature.onEnable(services);
        setting(feature, "variant").set(NoRenderFeature.Variant.SYSTEM);
        var original = overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects();
        assertFalse(original.contains(OverlayEffect.HOTBAR_SLOTS));
        setting(feature, "systemcleanhud").set(true);
        var active = overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects();
        assertTrue(active.containsAll(original));
        assertTrue(active.contains(OverlayEffect.HOTBAR_SLOTS));
        assertTrue(active.contains(OverlayEffect.INACTIVE_CHAT));
        assertEquals(original.size() + 2, active.size());
        setting(feature, "systemcleanhud").set(false);
        assertEquals(original, overrides.get(OverrideSlots.HIDDEN_OVERLAYS).effects());
        feature.onDisable(services);
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(Feature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }
}
