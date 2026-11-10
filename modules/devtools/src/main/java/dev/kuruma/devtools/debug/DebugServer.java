package dev.kuruma.devtools.debug;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Local HTTP + MCP control API for the debug bundle.
 *
 * <p>Binds to {@code 127.0.0.1} only and requires the generated token in the
 * {@code X-Kuruma-Token} header (or {@code ?token=} query parameter). Commands are executed on the
 * Minecraft client thread.</p>
 */
public final class DebugServer {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/debug");
    private static final Gson GSON = new Gson();
    private static final SecureRandom RANDOM = new SecureRandom();

    private final DebugCommandExecutor executor;
    private final DebugLogBuffer logs;
    private final DebugFrameLogger frameLogger;
    private final String token;
    private final int port;
    private final ExecutorService executorService;
    private HttpServer server;

    public DebugServer(
        DebugCommandExecutor executor,
        DebugLogBuffer logs,
        DebugFrameLogger frameLogger
    ) {
        this.executor = executor;
        this.logs = logs;
        this.frameLogger = frameLogger;
        this.token = System.getProperty("kuruma.debug.api.token", randomToken());
        this.port = Integer.getInteger("kuruma.debug.api.port", 8765);
        this.executorService = Executors.newFixedThreadPool(2, runnable -> {
            Thread thread = new Thread(runnable, "kuruma-debug-api");
            thread.setDaemon(true);
            return thread;
        });
    }

    public void start() {
        try {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
            server.createContext("/", this::handle);
            server.setExecutor(executorService);
            server.start();
            LOGGER.info(
                "Kuruma debug API: http://127.0.0.1:{} token={}",
                port,
                token
            );
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot start Kuruma debug API on port " + port, exception);
        }
        Runtime.getRuntime().addShutdownHook(new Thread(this::stop, "kuruma-debug-api-stop"));
    }

    void stop() {
        if (server != null) {
            server.stop(0);
            server = null;
        }
        executorService.shutdownNow();
    }

    private void handle(HttpExchange exchange) throws IOException {
        try {
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendEmpty(exchange, 204);
                return;
            }
            String path = exchange.getRequestURI().getPath();
            if ("/health".equals(path)) {
                JsonObject health = new JsonObject();
                health.addProperty("ok", true);
                health.addProperty("variant", "debug");
                health.addProperty("frameLog", frameLogger.logFile().toAbsolutePath().toString());
                sendJson(exchange, 200, health);
                return;
            }
            if (!authorized(exchange)) {
                sendJson(exchange, 401, error("Invalid or missing debug token"));
                return;
            }

            if ("/state".equals(path)) {
                sendJson(exchange, 200, onClient(executor::state));
                return;
            }
            if ("/logs".equals(path)) {
                int limit = queryInt(exchange, "limit", 200);
                JsonObject response = new JsonObject();
                response.addProperty("ok", true);
                response.addProperty("sequence", logs.sequence());
                JsonArray lines = new JsonArray();
                for (String line : logs.snapshot(limit)) {
                    lines.add(line);
                }
                response.add("lines", lines);
                sendJson(exchange, 200, response);
                return;
            }
            if ("/command".equals(path)) {
                JsonObject body = readJson(exchange);
                String command = body.has("command") ? body.get("command").getAsString() : "";
                sendJson(exchange, 200, onClient(() -> executor.execute(command, body)));
                return;
            }
            if ("/mcp".equals(path)) {
                JsonObject request = readJson(exchange);
                sendJson(exchange, 200, handleMcp(request));
                return;
            }
            JsonObject root = new JsonObject();
            root.addProperty("name", "kuruma-debug");
            root.addProperty("state", "/state");
            root.addProperty("command", "/command");
            root.addProperty("logs", "/logs");
            root.addProperty("mcp", "/mcp");
            sendJson(exchange, 200, root);
        } catch (RuntimeException exception) {
            LOGGER.error("Kuruma debug API request failed", exception);
            sendJson(exchange, 500, error(exception.getMessage()));
        } finally {
            exchange.close();
        }
    }

    private JsonObject handleMcp(JsonObject request) {
        String method = request.has("method") ? request.get("method").getAsString() : "";
        JsonElement id = request.get("id");
        JsonObject response = new JsonObject();
        response.addProperty("jsonrpc", "2.0");
        if (id != null) {
            response.add("id", id);
        }

        switch (method) {
            case "initialize" -> {
                JsonObject result = new JsonObject();
                result.addProperty("protocolVersion", "2024-11-05");
                JsonObject capabilities = new JsonObject();
                capabilities.add("tools", new JsonObject());
                result.add("capabilities", capabilities);
                JsonObject serverInfo = new JsonObject();
                serverInfo.addProperty("name", "kuruma-debug");
                serverInfo.addProperty("version", "0.1.0");
                result.add("serverInfo", serverInfo);
                response.add("result", result);
            }
            case "tools/list" -> {
                JsonObject result = new JsonObject();
                result.add("tools", tools());
                response.add("result", result);
            }
            case "tools/call" -> {
                JsonObject params = request.has("params") ? request.getAsJsonObject("params") : new JsonObject();
                String name = params.has("name") ? params.get("name").getAsString() : "";
                JsonObject arguments = params.has("arguments")
                    ? params.getAsJsonObject("arguments")
                    : new JsonObject();
                String command = switch (name) {
                    case "kuruma_get_state" -> "state";
                    case "kuruma_open_menu" -> "open_menu";
                    case "kuruma_close_menu" -> "close_menu";
                    case "kuruma_open_chat" -> "open_chat";
                    case "kuruma_set_setting" -> "set_setting";
                    case "kuruma_set_feature" -> "set_feature";
                    case "kuruma_set_bind" -> "set_bind";
                    case "kuruma_select_slot" -> "select_slot";
                    case "kuruma_server_command" -> "server_command";
                    case "kuruma_click" -> "click";
                    case "kuruma_key" -> "key";
                    case "kuruma_screenshot" -> "screenshot";
                    case "kuruma_get_logs" -> "logs";
                    default -> "";
                };
                if (command.isEmpty()) {
                    response.add("error", rpcError(-32602, "Unknown tool: " + name));
                } else {
                    JsonObject commandResult = onClient(() -> executor.execute(command, arguments));
                    JsonArray content = new JsonArray();
                    JsonObject text = new JsonObject();
                    text.addProperty("type", "text");
                    text.addProperty("text", GSON.toJson(commandResult));
                    content.add(text);
                    JsonObject result = new JsonObject();
                    result.add("content", content);
                    result.addProperty("isError", !commandResult.has("ok") || !commandResult.get("ok").getAsBoolean());
                    response.add("result", result);
                }
            }
            case "ping" -> response.add("result", new JsonObject());
            case "notifications/initialized" -> response.add("result", new JsonObject());
            default -> response.add("error", rpcError(-32601, "Method not found: " + method));
        }
        return response;
    }

    private JsonArray tools() {
        JsonArray tools = new JsonArray();
        tools.add(tool("kuruma_get_state", "Read Kuruma frame, screen, theme and feature state."));
        tools.add(tool("kuruma_open_menu", "Open the Kuruma menu."));
        tools.add(tool("kuruma_close_menu", "Close the current screen."));
        tools.add(tool(
            "kuruma_set_setting",
            "Set a feature setting value.",
            stringProperty("feature"),
            stringProperty("setting"),
            anyProperty("value")
        ));
        tools.add(tool(
            "kuruma_set_feature",
            "Enable or disable a feature and persist the state.",
            stringProperty("feature"),
            anyProperty("enabled")
        ));
        tools.add(tool(
            "kuruma_set_bind",
            "Set or clear (key=-1) a feature module bind.",
            stringProperty("feature"),
            anyProperty("key")
        ));
        tools.add(tool(
            "kuruma_select_slot",
            "Select a hotbar slot without using the item.",
            anyProperty("slot")
        ));
        tools.add(tool(
            "kuruma_server_command",
            "Send a vanilla server command from the local player.",
            stringProperty("value")
        ));
        tools.add(tool(
            "kuruma_click",
            "Click at GUI coordinates.",
            numberProperty("x"),
            numberProperty("y"),
            numberProperty("button")
        ));
        tools.add(tool(
            "kuruma_key",
            "Send a GLFW key press.",
            numberProperty("key"),
            numberProperty("action")
        ));
        tools.add(tool(
            "kuruma_open_chat",
            "Open the vanilla chat screen."
        ));
        tools.add(tool(
            "kuruma_screenshot",
            "Capture a PNG screenshot and return its path.",
            stringProperty("path")
        ));
        tools.add(tool(
            "kuruma_get_logs",
            "Read the recent debug log ring.",
            numberProperty("limit")
        ));
        return tools;
    }

    private JsonObject tool(String name, String description, JsonObject... properties) {
        JsonObject tool = new JsonObject();
        tool.addProperty("name", name);
        tool.addProperty("description", description);
        JsonObject schema = new JsonObject();
        schema.addProperty("type", "object");
        JsonObject props = new JsonObject();
        for (JsonObject property : properties) {
            props.add(property.get("name").getAsString(), property.get("schema").getAsJsonObject());
        }
        schema.add("properties", props);
        tool.add("inputSchema", schema);
        return tool;
    }

    private JsonObject stringProperty(String name) {
        JsonObject schema = new JsonObject();
        schema.addProperty("type", "string");
        JsonObject property = new JsonObject();
        property.addProperty("name", name);
        property.add("schema", schema);
        return property;
    }

    private JsonObject numberProperty(String name) {
        JsonObject schema = new JsonObject();
        schema.addProperty("type", "number");
        JsonObject property = new JsonObject();
        property.addProperty("name", name);
        property.add("schema", schema);
        return property;
    }

    private JsonObject anyProperty(String name) {
        JsonObject schema = new JsonObject();
        schema.addProperty("description", "Boolean, number, string, enum name or 4-color array.");
        JsonObject property = new JsonObject();
        property.addProperty("name", name);
        property.add("schema", schema);
        return property;
    }

    private JsonObject onClient(java.util.function.Supplier<JsonObject> action) {
        CompletableFuture<JsonObject> future = new CompletableFuture<>();
        Minecraft.getInstance().execute(() -> {
            try {
                future.complete(action.get());
            } catch (RuntimeException exception) {
                future.completeExceptionally(exception);
            }
        });
        try {
            return future.get(5, TimeUnit.SECONDS);
        } catch (Exception exception) {
            LOGGER.error("Kuruma debug command failed", exception);
            return error(exception.getMessage());
        }
    }

    private boolean authorized(HttpExchange exchange) {
        Headers headers = exchange.getRequestHeaders();
        String provided = headers.getFirst("X-Kuruma-Token");
        if (provided == null) {
            String query = exchange.getRequestURI().getQuery();
            if (query != null) {
                for (String part : query.split("&")) {
                    int split = part.indexOf('=');
                    if (split > 0 && "token".equals(part.substring(0, split))) {
                        provided = part.substring(split + 1);
                        break;
                    }
                }
            }
        }
        return token.equals(provided);
    }

    private JsonObject readJson(HttpExchange exchange) throws IOException {
        byte[] bytes = exchange.getRequestBody().readAllBytes();
        if (bytes.length == 0) {
            return new JsonObject();
        }
        return JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8)).getAsJsonObject();
    }

    private int queryInt(HttpExchange exchange, String name, int fallback) {
        String query = exchange.getRequestURI().getQuery();
        if (query != null) {
            for (String part : query.split("&")) {
                int split = part.indexOf('=');
                if (split > 0 && name.equals(part.substring(0, split))) {
                    try {
                        return Integer.parseInt(part.substring(split + 1));
                    } catch (NumberFormatException exception) {
                        LOGGER.warn("Invalid debug query parameter '{}': {}", name, part, exception);
                        return fallback;
                    }
                }
            }
        }
        return fallback;
    }

    private void sendJson(HttpExchange exchange, int status, JsonElement body) throws IOException {
        byte[] bytes = GSON.toJson(body).getBytes(StandardCharsets.UTF_8);
        Headers headers = exchange.getResponseHeaders();
        headers.set("Content-Type", "application/json; charset=utf-8");
        headers.set("Access-Control-Allow-Origin", "*");
        headers.set("Access-Control-Allow-Headers", "Content-Type, X-Kuruma-Token");
        headers.set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }

    private void sendEmpty(HttpExchange exchange, int status) throws IOException {
        Headers headers = exchange.getResponseHeaders();
        headers.set("Access-Control-Allow-Origin", "*");
        headers.set("Access-Control-Allow-Headers", "Content-Type, X-Kuruma-Token");
        headers.set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.sendResponseHeaders(status, -1);
    }

    private JsonObject error(String message) {
        JsonObject error = new JsonObject();
        error.addProperty("ok", false);
        error.addProperty("error", message == null ? "unknown error" : message);
        return error;
    }

    private JsonObject rpcError(int code, String message) {
        JsonObject error = new JsonObject();
        error.addProperty("code", code);
        error.addProperty("message", message);
        return error;
    }

    private static String randomToken() {
        return Long.toHexString(RANDOM.nextLong());
    }
}
