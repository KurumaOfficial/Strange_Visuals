package dev.kuruma.features.client.mcp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

final class McpHttpServerTest {

    private static final String TOKEN = "test-token-for-kuruma-mcp-0123456789";
    private static final String MODERN = "2026-07-28";
    private static final String LEGACY = "2025-11-25";
    private static final String READ = "minecraft_get_video_settings";
    private static final String WRITE = "minecraft_set_video_setting";
    private static final String READ_FEATURES = "kuruma_get_feature_settings";
    private static final String WRITE_FEATURE = "kuruma_set_feature_setting";

    private final TestSettings settings = new TestSettings();
    private final TestFeatures features = new TestFeatures();
    private HttpClient http;
    private McpHttpServer server;

    @BeforeEach
    void bindToLocalPort() throws IOException {
        http = HttpClient.newHttpClient();
        server = McpHttpServer.start(0, TOKEN, new McpProtocol("test", new McpTools(settings, features)));
    }

    @AfterEach
    void closeLocalPort() {
        if (server != null) {
            server.close();
        }
        if (http != null) {
            http.close();
        }
    }

    @Test
    void discoversAndCallsToolsUsingModernMetadataAndHeaders() throws IOException, InterruptedException {
        JsonObject discovery = result(modern("server/discover", null, ""));
        assertEquals("complete", discovery.get("resultType").getAsString());
        assertEquals(MODERN, discovery.getAsJsonArray("supportedVersions").get(0).getAsString());
        assertTrue(discovery.getAsJsonObject("capabilities").has("tools"));

        JsonObject listing = result(modern("tools/list", null, ""));
        assertEquals(5, listing.getAsJsonArray("tools").size());
        JsonObject initial = result(modern("tools/call", READ, "\"name\":\"" + READ + "\","));
        assertEquals(60, initial.getAsJsonObject("structuredContent").get("max_fps").getAsInt());
        JsonObject write = result(modern("tools/call", WRITE, "\"name\":\"" + WRITE
            + "\",\"arguments\":{\"setting\":\"max_fps\",\"value\":90},"));
        assertEquals(60, write.getAsJsonObject("structuredContent").get("previous_value").getAsInt());
        assertEquals(90, write.getAsJsonObject("structuredContent").get("value").getAsInt());
        assertEquals(90, settings.cap.get());
    }

    @Test
    void resolvesFeatureToolsThroughTheSameTransport() throws IOException, InterruptedException {
        JsonObject initial = result(modern("tools/call", READ_FEATURES, "\"name\":\"" + READ_FEATURES + "\","))
            .getAsJsonObject("structuredContent");
        assertFalse(initial.get("usepreset").getAsBoolean());
        JsonObject updated = result(modern("tools/call", WRITE_FEATURE, "\"name\":\"" + WRITE_FEATURE + "\","
            + "\"arguments\":{\"feature\":\"aspectratio\",\"setting\":\"usepreset\",\"value\":true},"))
            .getAsJsonObject("structuredContent");
        assertTrue(features.preset.get());
        assertTrue(updated.get("value").getAsBoolean());
        assertEquals("scheduled", updated.get("persistence").getAsString());
        JsonObject rejected = result(modern("tools/call", WRITE_FEATURE, "\"name\":\"" + WRITE_FEATURE + "\","
            + "\"arguments\":{\"feature\":\"aspectratio\",\"setting\":\"usepreset\",\"value\":false,\"other\":true},"));
        assertTrue(rejected.get("isError").getAsBoolean());
        assertTrue(features.preset.get());
    }

    @Test
    void negotiatesLegacyAndAcceptsInitializedNotification() throws IOException, InterruptedException {
        JsonObject init = result(send(post("""
            {"jsonrpc":"2.0","id":1,"method":"initialize","params":{
              "protocolVersion":"2025-11-25","capabilities":{},"clientInfo":{"name":"test","version":"1"}}}
            """)));
        assertEquals(LEGACY, init.get("protocolVersion").getAsString());
        assertTrue(init.getAsJsonObject("capabilities").has("tools"));
        HttpResponse<String> initialized = send(post("{\"jsonrpc\":\"2.0\",\"method\":\"notifications/initialized\"}")
            .header("MCP-Protocol-Version", LEGACY));
        assertEquals(202, initialized.statusCode());
        assertTrue(initialized.body().isEmpty());

        String request = "{\"jsonrpc\":\"2.0\",\"id\":\"read\",\"method\":\"tools/call\",\"params\":{\"name\":\"" + READ + "\"}}";
        assertTrue(result(send(post(request).header("MCP-Protocol-Version", LEGACY))).has("structuredContent"));
        JsonObject olderResult = result(send(post(request)));
        assertFalse(olderResult.has("structuredContent"));
        assertTrue(olderResult.has("content"));
        assertEquals(405, send(base().GET()).statusCode());
    }

    @Test
    void rejectsMissingCredentialsAndExternalOrigin() throws IOException, InterruptedException {
        HttpRequest unauthorized = HttpRequest.newBuilder(endpoint()).GET().build();
        assertEquals(401, http.send(unauthorized, HttpResponse.BodyHandlers.ofString()).statusCode());
        assertEquals(403, send(post("{}").header("Origin", "https://example.invalid")).statusCode());
    }

    @Test
    void rejectsWrongRoutingHeadersAndUnsupportedVersion() throws IOException, InterruptedException {
        HttpResponse<String> mismatch = modern("tools/call", READ, "\"name\":\"" + WRITE + "\",");
        assertEquals(400, mismatch.statusCode());
        assertEquals(-32020, error(mismatch).get("code").getAsInt());
        HttpResponse<String> unsupported = modern("server/discover", null, "", "2099-01-01");
        assertEquals(400, unsupported.statusCode());
        assertEquals(-32022, error(unsupported).get("code").getAsInt());
        assertEquals(MODERN, error(unsupported).getAsJsonObject("data").getAsJsonArray("supported").get(0).getAsString());
    }

    @Test
    void rejectsMalformedAndOversizedPayloads() throws IOException, InterruptedException {
        assertEquals(-32700, error(send(post("{jsonrpc:2.0}"))).get("code").getAsInt());
        assertEquals(-32600, error(send(post("[]"))).get("code").getAsInt());
        assertEquals(413, send(post("x".repeat(16385))).statusCode());
    }

    @Test
    void returnsActionableFailureWithoutCallingUnlistedSettings() throws IOException, InterruptedException {
        JsonObject rejected = result(modern("tools/call", WRITE, "\"name\":\"" + WRITE
            + "\",\"arguments\":{\"setting\":\"sensitivity\",\"value\":90},"));
        assertTrue(rejected.get("isError").getAsBoolean());
        assertEquals(60, settings.cap.get());
    }

    private HttpResponse<String> modern(String method, String headerName, String params)
        throws IOException, InterruptedException {
        return modern(method, headerName, params, MODERN);
    }

    private HttpResponse<String> modern(String method, String headerName, String params, String version)
        throws IOException, InterruptedException {
        String body = """
            {"jsonrpc":"2.0","id":1,"method":"%s","params":{%s"_meta":{
              "io.modelcontextprotocol/protocolVersion":"%s","io.modelcontextprotocol/clientCapabilities":{}}}}
            """.formatted(method, params, version);
        HttpRequest.Builder request = post(body).header("MCP-Protocol-Version", version).header("Mcp-Method", method);
        if (headerName != null) {
            request.header("Mcp-Name", headerName);
        }
        return send(request);
    }

    private HttpRequest.Builder post(String body) {
        return base().header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(body));
    }

    private HttpRequest.Builder base() {
        return HttpRequest.newBuilder(endpoint()).timeout(Duration.ofSeconds(5))
            .header("Authorization", "Bearer " + TOKEN)
            .header("Accept", "application/json, text/event-stream");
    }

    private URI endpoint() {
        return URI.create("http://127.0.0.1:" + server.port() + "/mcp");
    }

    private HttpResponse<String> send(HttpRequest.Builder request) throws IOException, InterruptedException {
        return http.send(request.build(), HttpResponse.BodyHandlers.ofString());
    }

    private static JsonObject result(HttpResponse<String> response) {
        assertEquals(200, response.statusCode(), response.body());
        return JsonParser.parseString(response.body()).getAsJsonObject().getAsJsonObject("result");
    }

    private static JsonObject error(HttpResponse<String> response) {
        return JsonParser.parseString(response.body()).getAsJsonObject().getAsJsonObject("error");
    }

    private static final class TestSettings implements McpTools.VideoSettings {
        private final AtomicInteger cap = new AtomicInteger(60);

        @Override
        public List<String> settingIds() {
            return List.of("max_fps");
        }

        @Override
        public JsonObject read() {
            JsonObject result = new JsonObject();
            result.addProperty("max_fps", cap.get());
            return result;
        }

        @Override
        public JsonObject performance() {
            return new JsonObject();
        }

        @Override
        public JsonObject write(String id, JsonElement value) {
            JsonObject result = new JsonObject();
            result.addProperty("previous_value", cap.getAndSet(value.getAsInt()));
            result.addProperty("value", cap.get());
            return result;
        }
    }

    private static final class TestFeatures implements McpTools.FeatureSettings {
        private final AtomicBoolean preset = new AtomicBoolean();

        @Override
        public List<String> featureIds() {
            return List.of("aspectratio");
        }

        @Override
        public JsonObject read() {
            JsonObject result = new JsonObject();
            result.addProperty("usepreset", preset.get());
            return result;
        }

        @Override
        public JsonObject write(String feature, String setting, JsonElement value) {
            assertEquals("aspectratio", feature);
            assertEquals("usepreset", setting);
            preset.set(value.getAsBoolean());
            JsonObject result = new JsonObject();
            result.addProperty("value", preset.get());
            result.addProperty("persistence", "scheduled");
            return result;
        }
    }
}
