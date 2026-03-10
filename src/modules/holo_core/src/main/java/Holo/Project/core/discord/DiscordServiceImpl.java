/**
 * Real Discord IPC implementation of {@link Holo.Project.api.discord.DiscordService}.
 *
 * <h2>How it works</h2>
 * <p>Discord opens a local named pipe / Unix socket that any application can
 * connect to without a native library. This class implements Discord's open
 * IPC protocol (binary framing over the pipe) using only Java standard APIs.</p>
 *
 * <h3>Lifecycle:</h3>
 * <ol>
 *   <li>A daemon thread ({@code Holo-Discord-IPC}) starts 5 s after construction
 *       to avoid blocking MC startup.</li>
 *   <li>It connects to {@code \\.\pipe\discord-ipc-N} (Windows) or
 *       {@code /tmp/discord-ipc-N} (Unix), tries indices 0–9.</li>
 *   <li>On READY: parses username/avatar hash, starts async avatar CDN download.</li>
 *   <li>Sets Rich Presence (1:1 оригинал — seasonal image, start timestamp, two buttons).</li>
 *   <li>Updates presence every 15 s (1:1 оригинал {@code DiscordDaemonThread}).</li>
 *   <li>On disconnect: retries after 30 s.</li>
 * </ol>
 *
 * <h3>Avatar loading:</h3>
 * <p>Async via {@link java.net.http.HttpClient} from
 * {@code https://cdn.discordapp.com/avatars/{id}/{hash}.png?size=128}.
 * Registered as a {@link net.minecraft.client.texture.DynamicTexture} on the MC main thread.</p>
 *
 * <h3>Fallback (Discord not running):</h3>
 * <ul>
 *   <li>{@link #isOnline()} → {@code false}</li>
 *   <li>{@link #getAvatarTexture()} → {@code null} (UserComponent shows static USER icon)</li>
 *   <li>{@link #getRole()} → delegates to {@link Holo.Project.api.role.RoleService}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.discord;

import Holo.Project.api.discord.DiscordService;
import Holo.Project.api.role.RoleService;
import Holo.Project.api.util.HoloLogger;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class DiscordServiceImpl implements DiscordService {

    // ─── Timing constants (1:1 original DiscordDaemonThread) ─────────────────────
    /** Delay before the first connection attempt — lets MC finish its startup. */
    private static final long INITIAL_DELAY_MS         = 5_000L;
    /** Interval between reconnection attempts when Discord is not running. */
    private static final long RECONNECT_INTERVAL_MS    = 30_000L;
    /** Presence update interval (1:1 original: {@code Thread.sleep(15000)}). */
    private static final long PRESENCE_INTERVAL_MS     = 15_000L;

    // ─── Dependencies ─────────────────────────────────────────────────────────────
    private final RoleService roleService;

    // ─── Session state ────────────────────────────────────────────────────────────
    /** Unix timestamp (seconds) when the game session started — used for "elapsed time" in RPC. */
    private final long startTimestamp = System.currentTimeMillis() / 1000L;

    // ─── Thread-safe service state ────────────────────────────────────────────────
    private final AtomicBoolean  connected     = new AtomicBoolean(false);
    private final AtomicReference<Identifier> avatarTexture = new AtomicReference<>(null);

    // ─── HTTP client (reused across avatar requests) ───────────────────────────────
    private final HttpClient httpClient = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(5))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build();

    // ─── Lifecycle ────────────────────────────────────────────────────────────────
    private volatile boolean shutdownRequested = false;
    private Thread workerThread;

    /**
     * Creates the service and immediately starts the background IPC worker thread.
     *
     * @param roleService role service for {@link #getRole()} delegation; not {@code null}
     */
    public DiscordServiceImpl(@NotNull RoleService roleService) {
        this.roleService = roleService;
        startWorkerThread();
    }

    // ─── Worker thread ────────────────────────────────────────────────────────────

    private void startWorkerThread() {
        workerThread = new Thread(this::workerLoop, "Holo-Discord-IPC");
        workerThread.setDaemon(true);
        workerThread.start();
    }

    private void workerLoop() {
        // Give MC time to finish loading before we try to contact Discord
        if (!sleepMs(INITIAL_DELAY_MS)) return;

        while (!shutdownRequested) {
            try (DiscordIPCClient ipc = new DiscordIPCClient()) {

                if (!ipc.connect()) {
                    HoloLogger.debug("Discord IPC: Discord is not running, retry in {}s",
                        RECONNECT_INTERVAL_MS / 1000);
                    if (!sleepMs(RECONNECT_INTERVAL_MS)) return;
                    continue;
                }

                JsonObject ready = ipc.handshake();
                if (ready == null) {
                    HoloLogger.warn("Discord IPC: handshake failed — READY not received");
                    if (!sleepMs(RECONNECT_INTERVAL_MS)) return;
                    continue;
                }

                onReady(ready);
                connected.set(true);
                HoloLogger.info("Discord IPC: connected, sending initial Rich Presence");

                // Set initial presence
                ipc.sendActivity(startTimestamp);

                // Poll loop — send updated presence every 15 s (1:1 original)
                while (!shutdownRequested && ipc.isConnected()) {
                    if (!sleepMs(PRESENCE_INTERVAL_MS)) return;
                    if (shutdownRequested) break;
                    ipc.sendActivity(startTimestamp);
                }

            } catch (Exception e) {
                HoloLogger.debug("Discord IPC: disconnected — {}", e.getMessage());
            }

            connected.set(false);
            if (!shutdownRequested) {
                if (!sleepMs(RECONNECT_INTERVAL_MS)) return;
            }
        }

        connected.set(false);
        HoloLogger.debug("Discord IPC: worker stopped");
    }

    // ─── READY handling ───────────────────────────────────────────────────────────

    private void onReady(@NotNull JsonObject readyData) {
        JsonObject user = readyData.getAsJsonObject("user");
        if (user == null) return;

        String userId     = DiscordIPCClient.getStr(user, "id");
        String username   = DiscordIPCClient.getStr(user, "username");
        String avatarHash = DiscordIPCClient.getStr(user, "avatar");

        HoloLogger.info("Discord IPC: authenticated as {} (id={})", username, userId);

        if (userId != null && avatarHash != null && !avatarHash.isEmpty()) {
            loadAvatarAsync(userId, avatarHash);
        }
    }

    // ─── Avatar download ──────────────────────────────────────────────────────────

    /**
     * Downloads the Discord avatar from CDN on a background thread, then registers
     * it as a {@link DynamicTexture} on MC's main render thread.
     *
     * <p>URL format matches original:
     * {@code https://cdn.discordapp.com/avatars/{userId}/{avatarHash}.png}</p>
     */
    private void loadAvatarAsync(@NotNull String userId, @NotNull String avatarHash) {
        String url = "https://cdn.discordapp.com/avatars/" + userId + "/" + avatarHash
            + ".png?size=128";

        CompletableFuture.runAsync(() -> {
            try {
                HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(10))
                    .GET()
                    .build();

                HttpResponse<InputStream> resp =
                    httpClient.send(req, HttpResponse.BodyHandlers.ofInputStream());

                if (resp.statusCode() != 200) {
                    HoloLogger.warn("Discord IPC: avatar CDN returned HTTP {}", resp.statusCode());
                    return;
                }

                byte[] bytes;
                try (InputStream body = resp.body()) {
                    bytes = body.readAllBytes();
                }

                // Texture creation must happen on MC's main render thread
                MinecraftClient mc = MinecraftClient.getInstance();
                if (mc != null) {
                    mc.execute(() -> registerAvatarTexture(bytes));
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (Exception e) {
                HoloLogger.warn("Discord IPC: avatar download failed — {}", e.getMessage());
            }
        });
    }

    /**
     * Creates and registers the avatar texture. Must be called on the MC main thread.
     */
    private void registerAvatarTexture(byte[] bytes) {
        try {
            NativeImage img = NativeImage.read(new ByteArrayInputStream(bytes));
            NativeImageBackedTexture tex = new NativeImageBackedTexture(img);
            Identifier id = Identifier.of("holo_core", "dynamic/discord_avatar");
            MinecraftClient.getInstance()
                .getTextureManager()
                .registerTexture(id, tex);
            avatarTexture.set(id);
            HoloLogger.info("Discord IPC: avatar texture registered ({})", id);
        } catch (Exception e) {
            HoloLogger.warn("Discord IPC: avatar texture registration failed — {}", e.getMessage());
        }
    }

    // ─── DiscordService ───────────────────────────────────────────────────────────

    /**
     * {@inheritDoc}
     *
     * <p>Delegates to {@link RoleService#getRole(String)} with the current MC session username.
     * Role data currently comes from {@code holo/roles.json}; a future improvement could
     * read guild roles from Discord's API.</p>
     */
    @Override
    @NotNull
    public String getRole() {
        MinecraftClient mc = MinecraftClient.getInstance();
        String username = null;
        if (mc != null && mc.getSession() != null) {
            username = mc.getSession().getUsername();
        }
        return roleService.getRole(username);
    }

    /**
     * {@inheritDoc}
     *
     * <p>Returns {@code true} while the IPC connection to Discord is active.</p>
     */
    @Override
    public boolean isOnline() {
        return connected.get();
    }

    /**
     * {@inheritDoc}
     *
     * <p>Returns {@code null} until the avatar has been downloaded and registered,
     * then returns the {@link Identifier} of the {@link DynamicTexture}.</p>
     */
    @Override
    @Nullable
    public Identifier getAvatarTexture() {
        return avatarTexture.get();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isConnected() {
        return connected.get();
    }

    /**
     * {@inheritDoc}
     *
     * <p>Signals the IPC worker thread to stop cleanly. Should be called on client shutdown.</p>
     */
    @Override
    public void shutdown() {
        shutdownRequested = true;
        if (workerThread != null) {
            workerThread.interrupt();
        }
    }

    // ─── Utilities ────────────────────────────────────────────────────────────────

    /**
     * Sleeps for the specified duration. Returns {@code false} if interrupted
     * (caller should exit the worker loop).
     */
    private static boolean sleepMs(long ms) {
        try {
            Thread.sleep(ms);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
}
