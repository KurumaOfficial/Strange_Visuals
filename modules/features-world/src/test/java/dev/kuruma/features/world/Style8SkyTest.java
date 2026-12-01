package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.SkyShader;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

/** The eighth style's procedural sky in SkyColor (ADR-0216). */
class Style8SkyTest {

    private final FakeOverrides overrides = new FakeOverrides();
    private final TestServices services = new TestServices();

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(SkyColorFeature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }

    @Test
    void elevenLooksInTheReferencesOrderWithItsRangesAndDefaults() {
        assertEquals(List.of("VEIL", "FACET", "INKWELL", "HALO", "DRIFT", "CIRRUS", "RIFT", "LATTICE", "TIDE", "NEBULA",
            "CORONA"), Arrays.stream(SkyColorFeature.Style8Look.values()).map(Enum::name).toList());
        SkyColorFeature sky = new SkyColorFeature();
        assertEquals(SkyColorFeature.SkyShaderVariant.STYLE6, setting(sky, "skyshadervariant").value());
        assertEquals(SkyColorFeature.Style8Look.VEIL, setting(sky, "style8look").value());
        assertRange(sky, "style8speed", 1.0f, 0.1f, 3.0f, 0.05f);
        assertRange(sky, "style8opacity", 1.0f, 0.0f, 1.0f, 0.01f);
        assertRange(sky, "style8stars", 0.75f, 0.0f, 1.0f, 0.01f);
        assertRange(sky, "style8scale", 1.0f, 0.4f, 2.5f, 0.05f);
        assertEquals(0xFFAFC6FF, (int) setting(sky, "style8color").value());
    }

    private static void assertRange(SkyColorFeature sky, String id, float value, float min, float max, float step) {
        FloatSetting setting = (FloatSetting) sky.setting(id).orElseThrow();
        assertEquals(value, setting.get(), id);
        assertEquals(min, setting.min(), id);
        assertEquals(max, setting.max(), id);
        setting.set(min + step * 1.4f);
        assertEquals(min + step, setting.get(), 1e-5f, id + " snaps to its step");
        setting.set(value);
    }

    @Test
    void theStyleChoosesWhichSettingsShowAndWhichSkyIsPainted() {
        SkyColorFeature sky = new SkyColorFeature();
        Setting<Boolean> shader = setting(sky, "skyshader");
        Setting<SkyColorFeature.SkyShaderVariant> style = setting(sky, "skyshadervariant");
        String[] eighth = {"style8look", "style8speed", "style8opacity", "style8stars", "style8scale", "style8color"};
        String[] sixth = {"skyshadermode", "skyshaderspeed"};
        assertFalse(style.isVisible());
        for (String id : eighth) {
            assertFalse(sky.setting(id).orElseThrow().isVisible(), id);
        }
        shader.set(true);
        assertTrue(style.isVisible());
        for (String id : sixth) {
            assertTrue(sky.setting(id).orElseThrow().isVisible(), id);
        }
        for (String id : eighth) {
            assertFalse(sky.setting(id).orElseThrow().isVisible(), id);
        }
        style.set(SkyColorFeature.SkyShaderVariant.STYLE8);
        for (String id : sixth) {
            assertFalse(sky.setting(id).orElseThrow().isVisible(), id);
        }
        for (String id : eighth) {
            assertTrue(sky.setting(id).orElseThrow().isVisible(), id);
        }

        services.put(Overrides.class, overrides);
        sky.onEnable(services);
        sky.onTick(services);
        SkyShader painted = overrides.get(OverrideSlots.SKY_SHADER);
        assertNotNull(painted);
        SkyShader.Style8 look = painted.style8();
        assertEquals(new SkyShader.Style8(0, 1.0f, 0.75f, 1.0f, 0xAFC6FF), look);
        setting(sky, "style8look").set(SkyColorFeature.Style8Look.CORONA);
        setting(sky, "style8scale").set(2.5f);
        assertEquals(10, painted.style8().look());
        assertEquals(2.5f, painted.style8().scale());
        style.set(SkyColorFeature.SkyShaderVariant.STYLE6);
        assertNull(painted.style8());
        sky.onDisable(services);
        assertNull(overrides.get(OverrideSlots.SKY_SHADER));
    }
}
