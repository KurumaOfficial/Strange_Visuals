package dev.kuruma.features.client.mcp;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class McpHttpServer implements AutoCloseable {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/mcp");
    private static final Gson JSON = new GsonBuilder().setStrictness(Strictness.STRICT).serializeNulls().create();
    private static final int MAX_REQUEST_BYTES = 16384;
    private static final String ENDPOINT = "/mcp";

    private final HttpServer http;
    private final ExecutorService workers;
    private final String address;
    private final String localhost;
    private final byte[] authorization;
    private final McpProtocol protocol;

    static McpHttpServer start(int port, String token, McpProtocol protocol) throws IOException {
        InetAddress loopback = InetAddress.getByAddress(new byte[] {127, 0, 0, 1});
        HttpServer http = HttpServer.create(new InetSocketAddress(loopback, port), 8);
        McpHttpServer server = new McpHttpServer(http, token, protocol);
        try {
            http.createContext(ENDPOINT, server::handle);
            http.setExecutor(server.workers);
            http.start();
            return server;
        } catch (RuntimeException failure) {
            server.close();
            throw failure;
        }
    }

    private McpHttpServer(HttpServer http, String token, McpProtocol protocol) {
        this.http = http;
        this.protocol = protocol;
        address = "127.0.0.1:" + port();
        localhost = "localhost:" + port();
        authorization = ("Bearer " + token).getBytes(StandardCharsets.UTF_8);
        workers = new ThreadPoolExecutor(2, 2, 0, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(8), task -> {
            Thread worker = new Thread(task, "kuruma-mcp-http");
            worker.setDaemon(true);
            return worker;
        });
    }

    int port() {
        return http.getAddress().getPort();
    }

    private void handle(HttpExchange exchange) {
        try (exchange) {
            if (!ENDPOINT.equals(exchange.getRequestURI().getRawPath()) || exchange.getRequestURI().getQuery() != null) {
                exchange.sendResponseHeaders(404, -1);
            } else if (!allowedAddress(exchange.getRequestHeaders())) {
                exchange.sendResponseHeaders(403, -1);
            } else if (!authorized(exchange.getRequestHeaders())) {
                exchange.getResponseHeaders().set("WWW-Authenticate", "Bearer realm=\"Kuruma MCP\"");
                exchange.sendResponseHeaders(401, -1);
            } else if (!"POST".equals(exchange.getRequestMethod())) {
                exchange.getResponseHeaders().set("Allow", "POST");
                exchange.sendResponseHeaders(405, -1);
            } else {
                handlePost(exchange);
            }
        } catch (IOException failure) {
            LOGGER.warn("Minecraft MCP HTTP exchange failed", failure);
        }
    }

    private boolean allowedAddress(Headers headers) {
        String host = header(headers, "Host");
        String origin = header(headers, "Origin");
        return (address.equals(host) || localhost.equalsIgnoreCase(host))
            && (!headers.containsKey("Origin") || ("http://" + host).equalsIgnoreCase(origin));
    }

    private boolean authorized(Headers headers) {
        String supplied = header(headers, "Authorization");
        if (supplied == null || !supplied.regionMatches(true, 0, "Bearer ", 0, 7)) {
            return false;
        }
        byte[] credentials = ("Bearer " + supplied.substring(7)).getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(authorization, credentials);
    }

    private void handlePost(HttpExchange exchange) throws IOException {
        Headers headers = exchange.getRequestHeaders();
        String type = header(headers, "Content-Type");
        if (type == null || !"application/json".equals(mediaType(type))) {
            exchange.sendResponseHeaders(415, -1);
            return;
        }
        List<String> accept = headers.getOrDefault("Accept", List.of());
        if (!accepts(accept, "application/json") || !accepts(accept, "text/event-stream")) {
            exchange.sendResponseHeaders(406, -1);
            return;
        }
        byte[] request = exchange.getRequestBody().readNBytes(MAX_REQUEST_BYTES + 1);
        if (request.length > MAX_REQUEST_BYTES) {
            exchange.sendResponseHeaders(413, -1);
            return;
        }
        send(exchange, dispatch(headers, request));
    }

    private McpProtocol.Reply dispatch(Headers headers, byte[] request) {
        JsonElement message;
        try {
            String utf8 = StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(request)).toString();
            message = JSON.fromJson(utf8, JsonElement.class);
            if (message == null) {
                return McpProtocol.Reply.error(400, null, -32700, "Parse error");
            }
        } catch (CharacterCodingException | JsonParseException failure) {
            return McpProtocol.Reply.error(400, null, -32700, "Parse error");
        }
        return protocol.handle(message, new McpProtocol.RequestHeaders(header(headers, "MCP-Protocol-Version"),
            header(headers, "Mcp-Method"), header(headers, "Mcp-Name")));
    }

    private static void send(HttpExchange exchange, McpProtocol.Reply reply) throws IOException {
        if (reply.body() == null) {
            exchange.sendResponseHeaders(reply.status(), -1);
            return;
        }
        byte[] body = JSON.toJson(reply.body()).getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(reply.status(), body.length);
        exchange.getResponseBody().write(body);
    }

    private static boolean accepts(List<String> values, String type) {
        return values.stream().flatMap(value -> Arrays.stream(value.split(",")))
            .map(McpHttpServer::mediaType).anyMatch(type::equals);
    }

    private static String mediaType(String value) {
        return value.split(";", 2)[0].strip().toLowerCase(Locale.ROOT);
    }

    private static String header(Headers headers, String name) {
        List<String> values = headers.get(name);
        return values != null && values.size() == 1 ? values.getFirst() : null;
    }

    @Override
    public void close() {
        http.stop(0);
        workers.shutdownNow();
    }
}
