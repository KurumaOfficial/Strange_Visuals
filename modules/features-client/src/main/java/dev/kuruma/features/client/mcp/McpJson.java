package dev.kuruma.features.client.mcp;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

final class McpJson {

    private McpJson() {
    }

    static String string(JsonElement value) {
        return value instanceof JsonPrimitive primitive && primitive.isString() ? primitive.getAsString() : null;
    }

    static String string(JsonObject object, String key) {
        return string(object.get(key));
    }

    static JsonObject object(JsonObject parent, String key) {
        return parent.get(key) instanceof JsonObject object ? object : null;
    }
}
