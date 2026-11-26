package dev.kuruma.features.client.mcp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

final class KurumaFeatureSettingsTest {

    private final TestFeature feature = new TestFeature();
    private final AtomicBoolean writable = new AtomicBoolean(true);
    private final KurumaFeatureSettings settings = new KurumaFeatureSettings(new McpClientThread(),
        new TestCatalog(feature, false), writable::get);

    @Test
    void describesOnlyAllowedPersistentOptionsAndReportsVisibilityAndState() {
        JsonObject features = settings.readOnClient().getAsJsonObject("features");
        assertEquals(1, features.size());
        JsonObject aspectRatio = features.getAsJsonObject("aspectratio");
        assertFalse(aspectRatio.get("enabled").getAsBoolean());
        JsonObject options = aspectRatio.getAsJsonObject("settings");
        assertTrue(options.getAsJsonObject("factor").get("writable").getAsBoolean());
        assertFalse(options.getAsJsonObject("preset").get("visible").getAsBoolean());
        assertFalse(options.getAsJsonObject("preset").get("writable").getAsBoolean());
        assertEquals("STYLE5", options.getAsJsonObject("preset").getAsJsonObject("schema")
            .getAsJsonArray("enum").get(1).getAsString());
        assertFalse(options.has("unlisted"));
        assertFalse(options.has("stretchstrength"));
        assertFalse(options.has("customratio"));
    }

    @Test
    void appliesTypedValuesAndReportsWhatTheSettingActuallyStored() {
        AtomicInteger changes = new AtomicInteger();
        feature.style5.addListener(value -> changes.incrementAndGet());
        JsonObject booleanWrite = write("usepreset", new JsonPrimitive(true));
        assertFalse(booleanWrite.get("previous_value").getAsBoolean());
        assertTrue(booleanWrite.get("value").getAsBoolean());
        assertEquals("scheduled", booleanWrite.get("persistence").getAsString());
        assertEquals("STYLE5", write("preset", new JsonPrimitive("STYLE5")).get("value").getAsString());

        JsonObject decimalWrite = write("style5ratio", new JsonPrimitive(1.78));
        assertEquals(1.75f, decimalWrite.get("previous_value").getAsFloat());
        assertEquals(1.80f, decimalWrite.get("value").getAsFloat());
        assertEquals("scheduled", decimalWrite.get("persistence").getAsString());
        JsonObject repeated = write("style5ratio", new JsonPrimitive(1.78));
        assertFalse(repeated.get("changed").getAsBoolean());
        assertEquals("unchanged", repeated.get("persistence").getAsString());
        assertEquals(1, changes.get());
    }

    @Test
    void validationRejectsChangesWithoutCoercingResettingOrRunningActions() {
        assertThrows(IllegalArgumentException.class, () -> write("usepreset", new JsonPrimitive("true")));
        assertThrows(IllegalArgumentException.class, () -> write("preset", new JsonPrimitive("STYLE5")));
        assertThrows(IllegalArgumentException.class, () -> write("unlisted", new JsonPrimitive(true)));
        assertThrows(IllegalArgumentException.class, () -> write("stretchstrength", new JsonPrimitive(1.0)));
        assertThrows(IllegalArgumentException.class, () -> write("customratio", new JsonPrimitive(true)));
        assertThrows(IllegalArgumentException.class, () -> write("factor", JsonParser.parseString("1.50000000001")));
        assertThrows(IllegalArgumentException.class, () -> write("factor", new JsonPrimitive(Double.NaN)));
        assertFalse(feature.preset.get());
        assertEquals(1.0f, feature.factor.get());
        assertEquals(0, feature.actions.get());
        write("usepreset", new JsonPrimitive(true));
        assertThrows(IllegalArgumentException.class, () -> write("preset", new JsonPrimitive("style5")));
        assertEquals(Aspect.NATIVE, feature.aspect.value());
    }

    @Test
    void allowsReadWhenConfigurationIsReadOnlyAndKeepsChangesOut() {
        writable.set(false);
        JsonObject report = settings.readOnClient();
        assertFalse(report.get("config_writable").getAsBoolean());
        assertFalse(report.getAsJsonObject("features").getAsJsonObject("aspectratio").getAsJsonObject("settings")
            .getAsJsonObject("usepreset").get("writable").getAsBoolean());
        assertThrows(McpTools.ToolFailure.class, () -> write("usepreset", new JsonPrimitive(true)));
        assertFalse(feature.preset.get());
    }

    @Test
    void activeOptimizationBlocksEvenUnrelatedVanillaWritesBeforeTouchingOptions() {
        Feature optimization = new Feature("optimization", FeatureCategory.OTHER) { };
        MinecraftVideoSettings video = new MinecraftVideoSettings(new McpClientThread(), new TestCatalog(optimization, true));
        assertThrows(McpTools.ToolFailure.class, () -> video.writeOnClient(null, "max_fps", new JsonPrimitive(120)));
        assertThrows(McpTools.ToolFailure.class, () -> video.writeOnClient(null, "vsync", new JsonPrimitive(false)));
    }

    private JsonObject write(String id, JsonElement value) {
        return settings.writeOnClient("aspectratio", id, value);
    }

    private enum Aspect { NATIVE, STYLE5 }

    private static final class TestFeature extends Feature {
        private final AtomicInteger actions = new AtomicInteger();
        private final BooleanSetting preset = settings().bool("usepreset", false);
        private final EnumSetting<Aspect> aspect = settings().when(preset::get).enumValue("preset", Aspect.class, Aspect.NATIVE);
        private final FloatSetting factor = settings().when(() -> !preset.get()).floating("factor", 1f, 0.5f, 1.5f);
        private final FloatSetting style5 = settings().when(() -> preset.get() && aspect.value() == Aspect.STYLE5)
            .steppedFloat("style5ratio", 1.75f, 0.1f, 5f, 0.05f);

        private TestFeature() {
            super("aspectratio", FeatureCategory.OTHER);
            settings().bool("unlisted", false);
            settings().unpersisted().floating("stretchstrength", 1f, 0.1f, 2.0f);
            settings().action("customratio", actions::incrementAndGet);
        }
    }

    private record TestCatalog(Feature feature, boolean enabled) implements FeatureCatalog {
        @Override
        public List<Feature> all() {
            return List.of(feature);
        }

        @Override
        public Optional<Feature> find(String id) {
            return feature.id().equals(id) ? Optional.of(feature) : Optional.empty();
        }

        @Override
        public boolean isEnabled(String id) {
            return feature.id().equals(id) && enabled;
        }

        @Override
        public boolean isSuspended(String id) {
            return false;
        }

        @Override
        public boolean setEnabled(String id, boolean enabled) {
            throw new UnsupportedOperationException();
        }

        @Override
        public boolean toggle(String id) {
            throw new UnsupportedOperationException();
        }

        @Override
        public int bind(String id) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void setBind(String id, int code) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void addListener(FeatureListener listener) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void removeListener(FeatureListener listener) {
            throw new UnsupportedOperationException();
        }
    }
}
