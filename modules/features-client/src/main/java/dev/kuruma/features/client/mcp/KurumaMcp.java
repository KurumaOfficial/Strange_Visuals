package dev.kuruma.features.client.mcp;

import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.runtime.McpIntegration;
import java.io.IOException;
import java.util.function.BooleanSupplier;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Starts the optional local MCP endpoint when Minecraft is launched with its token. */
public final class KurumaMcp implements McpIntegration {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/mcp");
    private static final int DEFAULT_PORT = 32187;

    private final McpClientThread clientThread = new McpClientThread();
    private McpHttpServer server;
    private boolean started;
    private boolean closed;

    @Override
    public synchronized void start(FeatureCatalog features, BooleanSupplier writableConfig) {
        if (started || closed) {
            return;
        }
        started = true;
        String token = System.getenv("KURUMA_MCP_TOKEN");
        if (token == null) {
            return;
        }
        if (!token.matches("[a-zA-Z0-9_-]{32,128}")) {
            LOGGER.warn("MCP requires KURUMA_MCP_TOKEN to contain 32–128 base64url characters");
            return;
        }
        // HttpServer's dispatcher inherits the daemon status of its starting thread.
        Thread.ofPlatform().daemon().name("kuruma-mcp-start")
            .start(() -> startServer(token, features, writableConfig));
    }

    private synchronized void startServer(String token, FeatureCatalog features, BooleanSupplier writableConfig) {
        if (closed) {
            return;
        }
        try {
            String portSetting = System.getenv("KURUMA_MCP_PORT");
            int port = portSetting == null ? DEFAULT_PORT : Integer.parseInt(portSetting);
            if (port < 1024 || port > 65535) {
                throw new IllegalArgumentException("KURUMA_MCP_PORT must be between 1024 and 65535");
            }
            String version = FabricLoader.getInstance().getModContainer("kuruma_features_client")
                .orElseThrow().getMetadata().getVersion().getFriendlyString();
            McpProtocol protocol = new McpProtocol(version, new McpTools(new MinecraftVideoSettings(clientThread, features),
                new KurumaFeatureSettings(clientThread, features, writableConfig)));
            server = McpHttpServer.start(port, token, protocol);
            LOGGER.info("MCP listening at http://127.0.0.1:{}/mcp", port);
        } catch (IOException | RuntimeException | LinkageError failure) {
            LOGGER.warn("Could not start Minecraft MCP", failure);
        }
    }

    @Override
    public synchronized void close() {
        closed = true;
        clientThread.close();
        if (server != null) {
            server.close();
            server = null;
        }
    }
}
