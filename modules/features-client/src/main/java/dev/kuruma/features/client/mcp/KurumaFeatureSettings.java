package dev.kuruma.features.client.mcp;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;

final class KurumaFeatureSettings implements McpTools.FeatureSettings {

    private static final List<AllowedFeature> ALLOWED = List.of(
        new AllowedFeature("aspectratio", List.of("usepreset", "preset", "factor", "customratio", "stretchstrength", "style5ratio")),
        new AllowedFeature("optimization", List.of("automin", "fastgraphics", "ambientocclusion", "mipmap", "biomeblend",
            "distortion", "foveffects", "darkness", "damagetilt", "nearbychunks", "particles", "clouds", "entities",
            "viewdistance", "simulation", "shadows", "vsync", "hudblur", "screenshaders", "handshaders", "moduleparticles",
            "particlemultiplier", "worldeffects", "trailbloom")),
        new AllowedFeature("screenfilters", List.of("saturation", "exposure", "gamma", "contrast", "brightness", "vignette",
            "grain", "tint", "tintstrength")),
        new AllowedFeature("elementblur", List.of("elements"))
    );
    private static final List<String> FEATURE_IDS = ALLOWED.stream().map(AllowedFeature::id).toList();

    private final McpClientThread clientThread;
    private final FeatureCatalog features;
    private final BooleanSupplier writableConfig;

    KurumaFeatureSettings(McpClientThread clientThread, FeatureCatalog features, BooleanSupplier writableConfig) {
        this.clientThread = clientThread;
        this.features = features;
        this.writableConfig = writableConfig;
    }

    @Override
    public List<String> featureIds() {
        return FEATURE_IDS;
    }

    @Override
    public JsonObject read() {
        return clientThread.call(game -> readOnClient());
    }

    @Override
    public JsonObject write(String feature, String setting, JsonElement value) {
        return clientThread.call(game -> writeOnClient(feature, setting, value));
    }

    JsonObject readOnClient() {
        boolean writable = writableConfig.getAsBoolean();
        JsonObject entries = new JsonObject();
        for (AllowedFeature allowed : ALLOWED) {
            features.find(allowed.id()).ifPresent(feature -> entries.add(allowed.id(), describe(feature, allowed, writable)));
        }
        JsonObject result = new JsonObject();
        result.addProperty("config_writable", writable);
        result.add("features", entries);
        return result;
    }

    JsonObject writeOnClient(String featureId, String settingId, JsonElement value) {
        int index = FEATURE_IDS.indexOf(featureId);
        if (index < 0 || !ALLOWED.get(index).settings().contains(settingId)) {
            throw new IllegalArgumentException("Unsupported Kuruma feature or setting. Use kuruma_get_feature_settings to list them.");
        }
        Feature feature = features.find(featureId)
            .orElseThrow(() -> new IllegalArgumentException("This Kuruma feature is not installed"));
        Setting<?> setting = feature.setting(settingId).filter(KurumaFeatureSettings::supported)
            .orElseThrow(() -> new IllegalArgumentException("This Kuruma setting is unavailable"));
        if (!writableConfig.getAsBoolean()) {
            throw new McpTools.ToolFailure("The Kuruma configuration is read-only");
        }
        if (!setting.isVisible()) {
            throw new IllegalArgumentException("This setting is hidden by the current configuration");
        }
        JsonPrimitive previous = encode(setting.value());
        apply(setting, value);
        JsonPrimitive actual = encode(setting.value());
        boolean changed = !actual.equals(previous);
        JsonObject result = new JsonObject();
        result.addProperty("feature", featureId);
        result.addProperty("setting", settingId);
        result.add("previous_value", previous);
        result.add("value", actual);
        result.addProperty("changed", changed);
        result.addProperty("persistence", changed ? "scheduled" : "unchanged");
        return result;
    }

    private JsonObject describe(Feature feature, AllowedFeature allowed, boolean writable) {
        JsonObject entries = new JsonObject();
        for (String id : allowed.settings()) {
            feature.setting(id).filter(KurumaFeatureSettings::supported)
                .ifPresent(setting -> entries.add(id, describeSetting(setting, writable)));
        }
        JsonObject result = new JsonObject();
        result.addProperty("category", feature.category().name().toLowerCase(Locale.ROOT));
        result.addProperty("enabled", features.isEnabled(feature.id()));
        result.add("settings", entries);
        return result;
    }

    private static JsonObject describeSetting(Setting<?> setting, boolean writable) {
        boolean visible = setting.isVisible();
        JsonObject result = new JsonObject();
        result.add("value", encode(setting.value()));
        result.add("default", encode(setting.defaultValue()));
        result.addProperty("visible", visible);
        result.addProperty("writable", visible && writable);
        result.add("schema", schema(setting));
        return result;
    }

    private static boolean supported(Setting<?> setting) {
        return setting.isPersistent() && (setting instanceof BooleanSetting || setting instanceof FloatSetting
            || setting instanceof EnumSetting<?>);
    }

    private static JsonObject schema(Setting<?> setting) {
        JsonObject schema = new JsonObject();
        switch (setting) {
            case BooleanSetting bool -> schema.addProperty("type", "boolean");
            case FloatSetting decimal -> {
                schema.addProperty("type", "number");
                schema.addProperty("minimum", decimal.min());
                schema.addProperty("maximum", decimal.max());
            }
            case EnumSetting<?> choices -> {
                schema.addProperty("type", "string");
                JsonArray values = new JsonArray();
                choices.options().forEach(option -> values.add(option.name()));
                schema.add("enum", values);
            }
            default -> throw new IllegalStateException("Unsupported Kuruma setting type");
        }
        return schema;
    }

    private static JsonPrimitive encode(Object value) {
        return switch (value) {
            case Boolean flag -> new JsonPrimitive(flag);
            case Float number -> new JsonPrimitive(number);
            case Enum<?> choice -> new JsonPrimitive(choice.name());
            default -> throw new IllegalStateException("Unsupported Kuruma setting value");
        };
    }

    private static void apply(Setting<?> setting, JsonElement input) {
        if (!(input instanceof JsonPrimitive primitive)) {
            throw new IllegalArgumentException("Expected a primitive JSON value");
        }
        switch (setting) {
            case BooleanSetting flag -> {
                if (!primitive.isBoolean()) {
                    throw new IllegalArgumentException("Expected a JSON Boolean");
                }
                flag.set(primitive.getAsBoolean());
            }
            case FloatSetting decimal -> decimal.set(decimalInput(decimal, primitive));
            case EnumSetting<?> choice -> setChoice(choice, McpJson.string(primitive));
            default -> throw new IllegalStateException("Unsupported Kuruma setting type");
        }
    }

    private static float decimalInput(FloatSetting setting, JsonPrimitive input) {
        if (!input.isNumber()) {
            throw new IllegalArgumentException("Expected a finite JSON number");
        }
        BigDecimal number;
        try {
            number = input.getAsBigDecimal();
        } catch (NumberFormatException failure) {
            throw new IllegalArgumentException("Expected a finite JSON number", failure);
        }
        BigDecimal min = new BigDecimal(Float.toString(setting.min()));
        BigDecimal max = new BigDecimal(Float.toString(setting.max()));
        if (number.compareTo(min) < 0 || number.compareTo(max) > 0) {
            throw new IllegalArgumentException("Expected a number from " + min + " to " + max);
        }
        return number.floatValue();
    }

    private static <E extends Enum<E>> void setChoice(EnumSetting<E> setting, String value) {
        for (E option : setting.options()) {
            if (option.name().equals(value)) {
                setting.set(option);
                return;
            }
        }
        throw new IllegalArgumentException("Expected one of the exact option IDs reported by kuruma_get_feature_settings");
    }

    private record AllowedFeature(String id, List<String> settings) {
    }
}
