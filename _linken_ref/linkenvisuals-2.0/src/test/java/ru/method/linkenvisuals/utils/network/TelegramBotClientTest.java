package ru.method.linkenvisuals.utils.network;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TelegramBotClientTest {

    @Test
    void sendDocumentSendsMultipartRequest() throws Exception {
        AtomicReference<String> contentType = new AtomicReference<>("");
        AtomicReference<byte[]> bodyBytes = new AtomicReference<>(new byte[0]);
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/bottest-token/sendDocument", exchange -> {
            contentType.set(exchange.getRequestHeaders().getFirst("Content-Type"));
            bodyBytes.set(exchange.getRequestBody().readAllBytes());
            byte[] response = "{\"ok\":true,\"result\":{}}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });
        server.start();

        Path temp = Files.createTempFile("lv-crash-", ".txt");
        Files.writeString(temp, "crash-line", StandardCharsets.UTF_8);
        try {
            URI base = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/");
            TelegramBotClient client = new TelegramBotClient(HttpClient.newHttpClient(), base);
            TelegramBotClient.SendResult result = client.sendDocument(
                    "test-token",
                    "123456",
                    temp,
                    "caption text",
                    Duration.ofSeconds(5)
            );

            assertTrue(result.success());
            assertEquals(200, result.statusCode());
            assertTrue(contentType.get().contains("multipart/form-data"));

            String body = new String(bodyBytes.get(), StandardCharsets.UTF_8);
            assertTrue(body.contains("name=\"chat_id\""));
            assertTrue(body.contains("123456"));
            assertTrue(body.contains("name=\"caption\""));
            assertTrue(body.contains("caption text"));
            assertTrue(body.contains("name=\"document\""));
            assertTrue(body.contains("filename=\"" + temp.getFileName() + "\""));
            assertTrue(body.contains("crash-line"));
        } finally {
            Files.deleteIfExists(temp);
            server.stop(0);
        }
    }

    @Test
    void sendDocumentReturnsErrorForTelegramFailure() throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/botbad-token/sendDocument", exchange -> {
            byte[] response = "{\"ok\":false,\"description\":\"bad\"}".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });
        server.start();

        Path temp = Files.createTempFile("lv-crash-", ".txt");
        Files.writeString(temp, "oops", StandardCharsets.UTF_8);
        try {
            URI base = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/");
            TelegramBotClient client = new TelegramBotClient(HttpClient.newHttpClient(), base);
            TelegramBotClient.SendResult result = client.sendDocument(
                    "bad-token",
                    "123456",
                    temp,
                    "",
                    Duration.ofSeconds(5)
            );

            assertFalse(result.success());
            assertEquals("telegram_not_ok", result.error());
        } finally {
            Files.deleteIfExists(temp);
            server.stop(0);
        }
    }
}
