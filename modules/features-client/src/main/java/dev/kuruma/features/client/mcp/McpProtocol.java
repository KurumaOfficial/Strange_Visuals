package dev.kuruma.features.client.mcp;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class McpProtocol {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/mcp");
    private static final String MODERN = "2026-07-28";
    private static final List<String> LEGACY = List.of("2025-11-25", "2025-06-18", "2025-03-26");
    private static final String PREFIX = "io.modelcontextprotocol/";
    private static final String INSTRUCTIONS = "Inspect Minecraft video settings, current FPS and supported Kuruma feature settings. "
        + "Use the reported schema when choosing a value. Kuruma feature changes are saved by the normal configuration cycle.";

    private final String version;
    private final McpTools tools;

    McpProtocol(String version, McpTools tools) {
        this.version = version;
        this.tools = tools;
    }

    Reply handle(JsonElement message, RequestHeaders headers) {
        if (!(message instanceof JsonObject request) || !"2.0".equals(McpJson.string(request, "jsonrpc"))) {
            return Reply.error(400, null, -32600, "Invalid request");
        }
        JsonElement id = request.get("id");
        String method = McpJson.string(request, "method");
        if (id == null && method != null && !request.has("result") && !request.has("error")) {
            return notification(request, method, headers);
        }
        if (!validId(id)) {
            return Reply.error(400, null, -32600, "Invalid request id");
        }
        if (method == null || request.has("result") || request.has("error")) {
            return Reply.error(400, id, -32600, "Invalid request");
        }
        JsonObject params = McpJson.object(request, "params");
        if (params == null && request.has("params")) {
            return Reply.error(400, id, -32602, "Params must be an object");
        }
        return request(method, params == null ? new JsonObject() : params, id, headers);
    }

    private Reply request(String method, JsonObject params, JsonElement id, RequestHeaders headers) {
        JsonObject meta = McpJson.object(params, "_meta");
        boolean modern = "server/discover".equals(method) || MODERN.equals(headers.version())
            || (meta != null && meta.has(PREFIX + "protocolVersion"));
        if (modern) {
            Reply validation = validateModern(method, params, meta, id, headers);
            if (validation != null) {
                return validation;
            }
        } else if (headers.version() != null && !LEGACY.contains(headers.version())) {
            return Reply.error(400, id, -32602, "Unsupported legacy protocol version");
        }
        try {
            JsonObject result = switch (method) {
                case "server/discover" -> discover();
                case "initialize" -> modern ? null : initialize(params);
                case "ping" -> new JsonObject();
                case "tools/list" -> tools.list();
                case "tools/call" -> tools.call(params, modern || !"2025-03-26".equals(headers.version())
                    && headers.version() != null);
                default -> null;
            };
            if (result == null) {
                return Reply.error(modern ? 404 : 200, id, -32601, "Method not found");
            }
            if (modern) {
                result.addProperty("resultType", "complete");
                JsonObject serverMeta = new JsonObject();
                serverMeta.add(PREFIX + "serverInfo", serverInfo());
                result.add("_meta", serverMeta);
            }
            return Reply.result(id, result);
        } catch (IllegalArgumentException failure) {
            return Reply.error(400, id, -32602, failure.getMessage());
        } catch (RuntimeException failure) {
            LOGGER.warn("Minecraft MCP request {} failed", method, failure);
            return Reply.error(200, id, -32603, "Minecraft MCP request failed");
        }
    }

    private static Reply notification(JsonObject request, String method, RequestHeaders headers) {
        JsonObject params = McpJson.object(request, "params");
        if ((request.has("params") && params == null) || MODERN.equals(headers.version())) {
            return new Reply(400, null);
        }
        if (headers.version() != null && !LEGACY.contains(headers.version())) {
            return new Reply(400, null);
        }
        return new Reply(method.startsWith("notifications/") ? 202 : 400, null);
    }

    private static Reply validateModern(String method, JsonObject params, JsonObject meta, JsonElement id,
                                       RequestHeaders headers) {
        String requested = meta == null ? null : McpJson.string(meta, PREFIX + "protocolVersion");
        if (requested == null || McpJson.object(meta, PREFIX + "clientCapabilities") == null) {
            return Reply.error(400, id, -32602, "Required MCP metadata is missing");
        }
        if (!requested.equals(headers.version()) || !method.equals(headers.method())) {
            return Reply.error(400, id, -32020, "MCP version or method header mismatch");
        }
        if (!MODERN.equals(requested)) {
            Reply reply = Reply.error(400, id, -32022, "Unsupported protocol version");
            JsonObject data = new JsonObject();
            data.add("supported", versions());
            data.addProperty("requested", requested);
            reply.body().getAsJsonObject("error").add("data", data);
            return reply;
        }
        String nameField = switch (method) {
            case "tools/call", "prompts/get" -> "name";
            case "resources/read" -> "uri";
            default -> null;
        };
        if (nameField != null) {
            String name = McpJson.string(params, nameField);
            if (name == null || !name.equals(decodeName(headers.name()))) {
                return Reply.error(400, id, -32020, "Mcp-Name header mismatch");
            }
        }
        return null;
    }

    private static String decodeName(String header) {
        String prefix = "=?base64?";
        if (header == null || !header.startsWith(prefix) || !header.endsWith("?=")) {
            return header;
        }
        try {
            byte[] decoded = Base64.getDecoder().decode(header.substring(prefix.length(), header.length() - 2));
            return new String(decoded, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException failure) {
            return null;
        }
    }

    private static boolean validId(JsonElement id) {
        if (!(id instanceof JsonPrimitive primitive)) {
            return false;
        }
        if (primitive.isString()) {
            return true;
        }
        try {
            return primitive.isNumber() && primitive.getAsBigDecimal().stripTrailingZeros().scale() <= 0;
        } catch (NumberFormatException | ArithmeticException failure) {
            return false;
        }
    }

    private JsonObject initialize(JsonObject params) {
        String requested = McpJson.string(params, "protocolVersion");
        JsonObject clientInfo = McpJson.object(params, "clientInfo");
        if (requested == null || McpJson.object(params, "capabilities") == null || clientInfo == null
            || McpJson.string(clientInfo, "name") == null || McpJson.string(clientInfo, "version") == null) {
            throw new IllegalArgumentException("Initialize requires protocolVersion, capabilities and clientInfo");
        }
        JsonObject result = capabilities();
        result.addProperty("protocolVersion", LEGACY.contains(requested) ? requested : LEGACY.getFirst());
        result.add("serverInfo", serverInfo());
        return result;
    }

    private JsonObject discover() {
        JsonObject result = capabilities();
        result.add("supportedVersions", versions());
        return result;
    }

    private static JsonArray versions() {
        JsonArray versions = new JsonArray();
        versions.add(MODERN);
        LEGACY.forEach(versions::add);
        return versions;
    }

    private static JsonObject capabilities() {
        JsonObject result = new JsonObject();
        JsonObject capabilities = new JsonObject();
        capabilities.add("tools", new JsonObject());
        result.add("capabilities", capabilities);
        result.addProperty("instructions", INSTRUCTIONS);
        return result;
    }

    private JsonObject serverInfo() {
        JsonObject result = new JsonObject();
        result.addProperty("name", "kuruma-minecraft");
        result.addProperty("title", "Kuruma Minecraft");
        result.addProperty("version", version);
        return result;
    }

    record RequestHeaders(String version, String method, String name) {
    }

    record Reply(int status, JsonObject body) {
        static Reply error(int status, JsonElement id, int code, String message) {
            JsonObject body = envelope(id);
            JsonObject error = new JsonObject();
            error.addProperty("code", code);
            error.addProperty("message", message);
            body.add("error", error);
            return new Reply(status, body);
        }

        static Reply result(JsonElement id, JsonObject result) {
            JsonObject body = envelope(id);
            body.add("result", result);
            return new Reply(200, body);
        }

        private static JsonObject envelope(JsonElement id) {
            JsonObject body = new JsonObject();
            body.addProperty("jsonrpc", "2.0");
            body.add("id", id == null ? JsonNull.INSTANCE : id);
            return body;
        }
    }
}
