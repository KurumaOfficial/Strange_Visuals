package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FogValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.setting.Setting;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** The world features against the reference's settings and their override values. */
class WorldFeaturesTest {

    private static final int ACCENT = 0xFFE91E63;

    private final FakeOverrides overrides = new FakeOverrides();
    private final TestServices services = new TestServices();
    private int accent = ACCENT;

    @BeforeEach
    void services() {
        services.put(Overrides.class, overrides);
        services.put(ClientTheme.class, new ClientTheme() {
            @Override
            public int accent(int offset) {
                return accent;
            }

            @Override
            public dev.kuruma.api.client.Palette palette() {
                throw new UnsupportedOperationException();
            }
        });
    }

    @Test
    void fogFollowsTheAccentUntilACustomColourIsChosen() {
        FogFeature fog = new FogFeature();
        fog.onEnable(services);
        assertEquals(new FogValue(100.0f, ACCENT), overrides.get(OverrideSlots.FOG));

        setting(fog, "customfogcolor").set(true);
        fog.onTick(services);
        assertEquals(new FogValue(100.0f, 0xFFD97757), overrides.get(OverrideSlots.FOG));

        setting(fog, "fogdistance").set(20.0f);
        fog.onTick(services);
        assertEquals(20.0f, overrides.get(OverrideSlots.FOG).distance());

        fog.onDisable(services);
        assertNull(overrides.get(OverrideSlots.FOG));
    }

    @Test
    void fogIsNotReplacedWhileNothingChanges() {
        FogFeature fog = new FogFeature();
        fog.onEnable(services);
        int writes = overrides.writes;
        fog.onTick(services);
        fog.onTick(services);
        assertEquals(writes, overrides.writes);

        accent = 0xFF3574F0;
        fog.onTick(services);
        assertEquals(0xFF3574F0, overrides.get(OverrideSlots.FOG).color());
    }

    @Test
    void style4FogScalesItsOwnRangesAndPreservesStyle1Settings() {
        FogFeature fog = new FogFeature();
        setting(fog, "fogdistance").set(40.0f);
        setting(fog, "variant").set(FogFeature.Variant.STYLE4);
        fog.onEnable(services);
        assertEquals(new FogValue(0.0f, 29.0f / (1.0f / 2.4f), 0xFFFFFFFF, true), overrides.get(OverrideSlots.FOG));

        setting(fog, "style4density").set(0.01f);
        setting(fog, "style4start").set(50);
        fog.onTick(services);
        assertEquals(new FogValue(29.0f, 29.0f, 0xFFFFFFFF, true), overrides.get(OverrideSlots.FOG));

        setting(fog, "variant").set(FogFeature.Variant.STYLE1);
        fog.onTick(services);
        assertEquals(new FogValue(40.0f, ACCENT), overrides.get(OverrideSlots.FOG));
    }

    @Test
    void style6FogRecoloursSetsItsRangeOrRemovesTheFog() {
        FogFeature fog = new FogFeature();
        setting(fog, "variant").set(FogFeature.Variant.STYLE6);
        fog.onEnable(services);
        assertEquals(FogValue.style6(FogValue.Style6.VANILLA, 0.0f, ACCENT), overrides.get(OverrideSlots.FOG));

        setting(fog, "style6customrange").set(true);
        fog.onTick(services);
        FogValue range = overrides.get(OverrideSlots.FOG);
        assertEquals(FogValue.Style6.RANGE, range.style6());
        assertEquals(0.3f * 250.0f, range.distance());
        assertEquals(0.0f, range.start());

        setting(fog, "style6clientcolor").set(false);
        setting(fog, "style6range").set(1.0f);
        fog.onTick(services);
        assertEquals(FogValue.style6(FogValue.Style6.RANGE, 250.0f, 0xFFFFFFFF), overrides.get(OverrideSlots.FOG));

        setting(fog, "style6remove").set(true);
        fog.onTick(services);
        assertEquals(FogValue.Style6.CLEAR, overrides.get(OverrideSlots.FOG).style6());

        setting(fog, "style6customize").set(false);
        fog.onTick(services);
        assertEquals(FogValue.style6(FogValue.Style6.CLEAR, Float.MAX_VALUE, 0), overrides.get(OverrideSlots.FOG));

        setting(fog, "style6remove").set(false);
        fog.onTick(services);
        assertNull(overrides.get(OverrideSlots.FOG));
    }

    @Test
    void lightUsesTheAccentWithoutAlpha() {
        LightFeature light = new LightFeature();
        light.onEnable(services);
        assertEquals(ACCENT & 0xFFFFFF, overrides.get(OverrideSlots.LIGHT_COLOR));
        light.onDisable(services);
        assertNull(overrides.get(OverrideSlots.LIGHT_COLOR));
    }

    @Test
    void brightSetsTenTimesTheSettingAsGammaFloor() {
        BrightFeature bright = new BrightFeature();
        bright.onEnable(services);
        assertEquals(10.0f, overrides.get(OverrideSlots.MIN_GAMMA));
        setting(bright, "bright").set(0.5f);
        assertEquals(5.0f, overrides.get(OverrideSlots.MIN_GAMMA));
    }

    @Test
    void timeCountsWholeHoursOfTheDayClock() {
        assertEquals(12_000L, TimeFeature.dayTime(12.0f));
        assertEquals(6_000L, TimeFeature.dayTime(6.9f));
        TimeFeature time = new TimeFeature();
        time.onEnable(services);
        assertEquals(12_000L, overrides.get(OverrideSlots.DAY_TIME));
    }

    @Test
    void style4TimePinsAnExactTickAndKeepsTheOlderPresets() {
        TimeFeature feature = new TimeFeature();
        setting(feature, "time").set(7.5f);
        feature.onEnable(services);
        assertEquals(7_000L, overrides.get(OverrideSlots.DAY_TIME));

        setting(feature, "preset").set(TimeFeature.Preset.STYLE4);
        assertEquals(0L, overrides.get(OverrideSlots.DAY_TIME));
        setting(feature, "style4ticks").set(6_007);
        assertEquals(6_007L, overrides.get(OverrideSlots.DAY_TIME));
        setting(feature, "style4ticks").set(24_010);
        assertEquals(24_000L, overrides.get(OverrideSlots.DAY_TIME));

        setting(feature, "preset").set(TimeFeature.Preset.NIGHT);
        assertEquals(18_000L, overrides.get(OverrideSlots.DAY_TIME));
        setting(feature, "preset").set(TimeFeature.Preset.HOURS);
        assertEquals(7_000L, overrides.get(OverrideSlots.DAY_TIME));
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.DAY_TIME));
    }

    @Test
    void skyColorTakesThePresetOrTheChosenColour() {
        SkyColorFeature sky = new SkyColorFeature();
        sky.onEnable(services);
        assertEquals(new OverrideSlots.SkyColorValue(0x87CEEB, 1.0f, false), overrides.get(OverrideSlots.SKY_COLOR));
        setting(sky, "preset").set(SkyColorFeature.Preset.RED);
        sky.onTick(services);
        assertEquals(0xDC5050, overrides.get(OverrideSlots.SKY_COLOR).rgb());
        sky.onDisable(services);
        assertNull(overrides.get(OverrideSlots.SKY_COLOR));
    }

    @Test
    void skyShaderIsItsOwnSwitchWithSevenModesAndASpeed() {
        SkyColorFeature sky = new SkyColorFeature();
        Setting<Boolean> shader = setting(sky, "skyshader");
        Setting<SkyColorFeature.SkyShaderMode> mode = setting(sky, "skyshadermode");
        Setting<Float> speed = setting(sky, "skyshaderspeed");
        assertFalse(shader.value());
        assertFalse(mode.isVisible());
        assertFalse(speed.isVisible());
        assertEquals(1.0f, speed.value());
        assertEquals(SkyColorFeature.SkyShaderMode.NEBULA, mode.value());
        assertEquals(java.util.List.of("NEBULA", "AURORA", "GALAXY", "SUNSET", "LAVA", "COSMOS", "BLACK_HOLE"),
            java.util.Arrays.stream(SkyColorFeature.SkyShaderMode.values()).map(Enum::name).toList());

        sky.onEnable(services);
        assertNull(overrides.get(OverrideSlots.SKY_SHADER));
        shader.set(true);
        sky.onTick(services);
        assertTrue(mode.isVisible());
        assertTrue(speed.isVisible());
        dev.kuruma.api.client.SkyShader painted = overrides.get(OverrideSlots.SKY_SHADER);
        assertEquals(0, painted.mode());
        mode.set(SkyColorFeature.SkyShaderMode.BLACK_HOLE);
        assertEquals(6, painted.mode());
        assertEquals(0.0f, painted.advance());
        // The colour works on beside the shader, with every preset.
        assertEquals(new OverrideSlots.SkyColorValue(0x87CEEB, 1.0f, false), overrides.get(OverrideSlots.SKY_COLOR));
        setting(sky, "preset").set(SkyColorFeature.Preset.STYLE5);
        sky.onTick(services);
        assertTrue(overrides.get(OverrideSlots.SKY_SHADER) == painted);

        shader.set(false);
        sky.onTick(services);
        assertNull(overrides.get(OverrideSlots.SKY_SHADER));
        shader.set(true);
        sky.onTick(services);
        sky.onDisable(services);
        assertNull(overrides.get(OverrideSlots.SKY_SHADER));
        assertNull(overrides.get(OverrideSlots.SKY_COLOR));
    }

    @Test
    void style7SkyReplacesTheSkyWithFourModesItsOwnFogAndTheWallClock() {
        SkyColorFeature sky = new SkyColorFeature();
        Setting<Boolean> shader = setting(sky, "skyshader");
        Setting<SkyColorFeature.SkyShaderVariant> variant = setting(sky, "skyshadervariant");
        Setting<SkyColorFeature.SkyShaderMode> style6Mode = setting(sky, "skyshadermode");
        Setting<SkyColorFeature.Style7SkyMode> mode = setting(sky, "style7skymode");
        Setting<Float> fog = setting(sky, "style7skyfog");
        assertEquals(SkyColorFeature.SkyShaderVariant.STYLE6, variant.value());
        assertEquals(SkyColorFeature.Style7SkyMode.SKY, mode.value());
        assertEquals(1.0f, fog.value());
        assertEquals(java.util.List.of("SKY", "CINEMATIC", "NIGHTFALL", "THEMED"),
            java.util.Arrays.stream(SkyColorFeature.Style7SkyMode.values()).map(Enum::name).toList());
        assertFalse(variant.isVisible());
        shader.set(true);
        assertTrue(variant.isVisible());
        assertTrue(style6Mode.isVisible());
        assertFalse(mode.isVisible());
        assertFalse(fog.isVisible());

        sky.onEnable(services);
        dev.kuruma.api.client.SkyShader painted = overrides.get(OverrideSlots.SKY_SHADER);
        assertFalse(painted.replacesSky());
        variant.set(SkyColorFeature.SkyShaderVariant.STYLE7);
        assertFalse(style6Mode.isVisible());
        assertTrue(mode.isVisible());
        assertTrue(fog.isVisible());
        assertTrue(setting(sky, "skyshaderspeed").isVisible());
        assertTrue(painted.replacesSky());
        assertEquals(0, painted.mode());
        mode.set(SkyColorFeature.Style7SkyMode.THEMED);
        assertEquals(3, painted.mode());
        fog.set(0.4f);
        assertEquals(0.4f, painted.fogStrength());
        sky.onDisable(services);
        assertNull(overrides.get(OverrideSlots.SKY_SHADER));
    }

    @Test
    void style7SkyTimeFollowsTheWallClockWithoutTheSixthStylesLimit() {
        SkyShaderClock clock = new SkyShaderClock();
        clock.advance(1_000, 1.0f, Float.MAX_VALUE);
        assertEquals(2.5f, clock.advance(3_500, 1.0f, Float.MAX_VALUE));
    }

    @Test
    void style5SkyUsesColourOpacityAndKeepsTheOtherModesSettings() {
        SkyColorFeature sky = new SkyColorFeature();
        Setting<Integer> style5 = setting(sky, "style5color");
        Setting<Float> blend = setting(sky, "blend");
        Setting<Boolean> weather = setting(sky, "weather");
        Setting<SkyColorFeature.Preset> mode = setting(sky, "preset");
        blend.set(0.4f);
        weather.set(true);
        assertFalse(style5.isVisible());

        mode.set(SkyColorFeature.Preset.STYLE5);
        sky.onEnable(services);
        assertEquals(new OverrideSlots.SkyColorValue(0x783CC8, 180 / 255f, false), overrides.get(OverrideSlots.SKY_COLOR));
        assertTrue(style5.isVisible());
        assertFalse(blend.isVisible());
        assertFalse(weather.isVisible());

        style5.set(0x00123456);
        sky.onTick(services);
        assertEquals(new OverrideSlots.SkyColorValue(0x123456, 0f, false), overrides.get(OverrideSlots.SKY_COLOR));
        style5.set(0xFF123456);
        sky.onTick(services);
        assertEquals(new OverrideSlots.SkyColorValue(0x123456, 1f, false), overrides.get(OverrideSlots.SKY_COLOR));

        mode.set(SkyColorFeature.Preset.CUSTOM);
        sky.onTick(services);
        assertEquals(new OverrideSlots.SkyColorValue(0x87CEEB, 0.4f, true), overrides.get(OverrideSlots.SKY_COLOR));
    }

    @Test
    void itemPhysicsSetsTheItemScale() {
        ItemPhysicsFeature physics = new ItemPhysicsFeature();
        physics.onEnable(services);
        assertEquals(0.75f, overrides.get(OverrideSlots.ITEM_PHYSICS));
        setting(physics, "itemscale").set(0.5f);
        assertEquals(0.5f, overrides.get(OverrideSlots.ITEM_PHYSICS));
        physics.onDisable(services);
        assertNull(overrides.get(OverrideSlots.ITEM_PHYSICS));
    }

    @Test
    void everyWorldFeatureIsOffByDefault() {
        List<Feature> features = new ArrayList<>();
        new WorldFeatureProvider().registerFeatures(features::add);
        assertEquals(7, features.size());
        for (Feature feature : features) {
            assertFalse(feature.enabledByDefault(), feature.id());
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(Feature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }
}
