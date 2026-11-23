package dev.kuruma.features.client.mcp;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

final class McpTools {

    private static final String READ = "minecraft_get_video_settings";
    private static final String PERFORMANCE = "minecraft_get_performance";
    private static final String WRITE = "minecraft_set_video_setting";
    private static final String READ_FEATURES = "kuruma_get_feature_settings";
    private static final String WRITE_FEATURE = "kuruma_set_feature_setting";
    private static final List<String> TOOL_NAMES = List.of(READ, PERFORMANCE, WRITE, READ_FEATURES, WRITE_FEATURE);
    private static final int CALLS_PER_SECOND = 12;

    private final VideoSettings settings;
    private final FeatureSettings features;
    private long windowStarted = System.nanoTime();
    private int calls;

    McpTools(VideoSettings settings, FeatureSettings features) {
        this.settings = settings;
        this.features = features;
    }

    JsonObject list() {
        JsonArray tools = new JsonArray();
        tools.add(tool(READ_FEATURES, "Read the current settings and enabled state of supported Kuruma features.", true, schema()));
        tools.add(tool(WRITE_FEATURE, "Change one supported Kuruma feature setting. Configuration is saved by the client "
            + "after the change. Read the setting's schema before changing it.", false, featureChangeSchema()));
        tools.add(tool(PERFORMANCE, "Read Minecraft's latest FPS, effective FPS limit and throttle reason, and "
            + "effective render distance.", true, schema()));
        tools.add(tool(READ, "Read the current value and allowed values for each exposed Minecraft video option.",
            true, schema()));
        tools.add(tool(WRITE, "Set and save one Minecraft video option. Read its schema first. The result includes "
            + "the previous value so you can restore it.", false, changeSchema()));
        JsonObject result = new JsonObject();
        result.add("tools", tools);
        return result;
    }

    JsonObject call(JsonObject params, boolean structured) {
        String name = McpJson.string(params, "name");
        JsonObject arguments = McpJson.object(params, "arguments");
        if (name == null || (arguments == null && params.has("arguments"))) {
            throw new IllegalArgumentException("Tool call requires a name and object arguments");
        }
        if (!TOOL_NAMES.contains(name)) {
            throw new IllegalArgumentException("Unknown tool");
        }
        if (!tryCall()) {
            return content("Too many Minecraft tool calls. Retry in one second.", null);
        }
        JsonObject input = arguments == null ? new JsonObject() : arguments;
        try {
            JsonObject data = switch (name) {
                case READ -> noArguments(input, settings::read);
                case PERFORMANCE -> noArguments(input, settings::performance);
                case WRITE -> writeVideo(input);
                case READ_FEATURES -> noArguments(input, features::read);
                case WRITE_FEATURE -> writeFeature(input);
                default -> throw new IllegalStateException("Unregistered tool");
            };
            return content(data.toString(), structured ? data : null, false);
        } catch (IllegalArgumentException | ToolFailure failure) {
            return content(failure.getMessage(), null);
        }
    }

    private synchronized boolean tryCall() {
        long now = System.nanoTime();
        if (now - windowStarted >= TimeUnit.SECONDS.toNanos(1)) {
            windowStarted = now;
            calls = 0;
        }
        if (calls == CALLS_PER_SECOND) {
            return false;
        }
        calls++;
        return true;
    }

    private static JsonObject noArguments(JsonObject input, Supplier<JsonObject> operation) {
        if (!input.isEmpty()) {
            throw new IllegalArgumentException("This tool takes no arguments");
        }
        return operation.get();
    }

    private JsonObject writeVideo(JsonObject input) {
        String setting = McpJson.string(input, "setting");
        JsonElement value = input.get("value");
        if (input.size() != 2 || setting == null || value == null || !value.isJsonPrimitive()) {
            throw new IllegalArgumentException("Supply a setting name and one string, Boolean or numeric value");
        }
        if (!settings.settingIds().contains(setting)) {
            throw new IllegalArgumentException("Unknown video setting. Use minecraft_get_video_settings for allowed settings.");
        }
        return settings.write(setting, value);
    }

    private JsonObject writeFeature(JsonObject input) {
        String feature = McpJson.string(input, "feature");
        String setting = McpJson.string(input, "setting");
        JsonElement value = input.get("value");
        if (input.size() != 3 || feature == null || setting == null || value == null || !value.isJsonPrimitive()) {
            throw new IllegalArgumentException("Supply feature and setting names and one string, Boolean or numeric value");
        }
        return features.write(feature, setting, value);
    }

    private JsonObject changeSchema() {
        JsonObject properties = new JsonObject();
        properties.add("setting", choices(settings.settingIds()));
        properties.add("value", settingValue());
        return requiredSchema(properties);
    }

    private JsonObject featureChangeSchema() {
        JsonObject properties = new JsonObject();
        properties.add("feature", choices(features.featureIds()));
        properties.add("setting", type("string"));
        properties.add("value", settingValue());
        return requiredSchema(properties);
    }

    private static JsonObject choices(List<String> options) {
        JsonObject result = type("string");
        JsonArray names = new JsonArray();
        options.forEach(names::add);
        result.add("enum", names);
        return result;
    }

    private static JsonObject settingValue() {
        JsonObject value = new JsonObject();
        JsonArray types = new JsonArray();
        types.add("boolean");
        types.add("number");
        types.add("string");
        value.add("type", types);
        value.addProperty("description", "Use the type and range reported for the selected option.");
        return value;
    }

    private static JsonObject requiredSchema(JsonObject properties) {
        JsonObject result = schema();
        result.add("properties", properties);
        JsonArray required = new JsonArray();
        properties.keySet().forEach(required::add);
        result.add("required", required);
        return result;
    }

    private static JsonObject tool(String name, String description, boolean readOnly, JsonObject inputSchema) {
        JsonObject tool = new JsonObject();
        tool.addProperty("name", name);
        tool.addProperty("description", description);
        tool.add("inputSchema", inputSchema);
        JsonObject annotations = new JsonObject();
        annotations.addProperty("readOnlyHint", readOnly);
        annotations.addProperty("destructiveHint", false);
        annotations.addProperty("idempotentHint", true);
        annotations.addProperty("openWorldHint", false);
        tool.add("annotations", annotations);
        return tool;
    }

    private static JsonObject schema() {
        JsonObject result = type("object");
        result.addProperty("additionalProperties", false);
        return result;
    }

    private static JsonObject type(String name) {
        JsonObject result = new JsonObject();
        result.addProperty("type", name);
        return result;
    }

    private static JsonObject content(String message, JsonObject data) {
        return content(message, data, true);
    }

    private static JsonObject content(String message, JsonObject data, boolean error) {
        JsonObject text = new JsonObject();
        text.addProperty("type", "text");
        text.addProperty("text", message);
        JsonArray content = new JsonArray();
        content.add(text);
        JsonObject result = new JsonObject();
        result.add("content", content);
        if (data != null) {
            result.add("structuredContent", data);
        }
        if (error) {
            result.addProperty("isError", true);
        }
        return result;
    }

    interface VideoSettings {
        List<String> settingIds();

        JsonObject read();

        JsonObject performance();

        JsonObject write(String id, JsonElement value);
    }

    interface FeatureSettings {
        List<String> featureIds();

        JsonObject read();

        JsonObject write(String feature, String setting, JsonElement value);
    }

    static final class ToolFailure extends RuntimeException {
        private static final long serialVersionUID = 1L;

        ToolFailure(String message) {
            super(message);
        }
    }
}
