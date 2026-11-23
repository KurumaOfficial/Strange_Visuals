package dev.kuruma.features.client.mcp;

import com.google.gson.JsonObject;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class McpClientThread {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/mcp");
    private static final long GAME_TIMEOUT_MILLIS = 5000;

    private final long timeoutMillis;
    private final AtomicReference<Pending> pending = new AtomicReference<>();
    private volatile boolean closed;

    McpClientThread() {
        this(GAME_TIMEOUT_MILLIS);
    }

    McpClientThread(long timeoutMillis) {
        this.timeoutMillis = timeoutMillis;
    }

    JsonObject call(Function<Minecraft, JsonObject> operation) {
        Minecraft game = Minecraft.getInstance();
        if (game == null || game.options == null || !game.isRunning()) {
            throw new McpTools.ToolFailure("Minecraft is starting or stopping. Try again when the game is ready.");
        }
        return dispatch(game::execute, () -> {
            if (!game.isRunning()) {
                throw stopped();
            }
            return operation.apply(game);
        });
    }

    JsonObject dispatch(Consumer<Runnable> enqueue, Supplier<JsonObject> operation) {
        if (closed) {
            throw stopped();
        }
        Pending task = new Pending();
        if (!pending.compareAndSet(null, task)) {
            throw new McpTools.ToolFailure("Minecraft already has a pending MCP operation. Retry when it is ready.");
        }
        try {
            enqueue.accept(() -> execute(task, operation));
        } catch (RuntimeException | Error failure) {
            pending.compareAndSet(task, null);
            throw failure;
        }
        if (closed) {
            task.stop();
        }
        return await(task);
    }

    private void execute(Pending task, Supplier<JsonObject> operation) {
        JsonObject outcome = null;
        RuntimeException error = null;
        try {
            if (!task.claimed.compareAndSet(false, true)) {
                return;
            }
            if (closed) {
                throw stopped();
            }
            outcome = operation.get();
        } catch (RuntimeException failure) {
            error = failure;
        } finally {
            // A timed-out task still occupies Minecraft's queue until the client consumes it.
            pending.compareAndSet(task, null);
        }
        if (error == null) {
            task.result.complete(outcome);
        } else {
            task.result.completeExceptionally(error);
        }
    }

    private JsonObject await(Pending task) {
        try {
            return task.result.get(timeoutMillis, TimeUnit.MILLISECONDS);
        } catch (InterruptedException failure) {
            task.stop();
            Thread.currentThread().interrupt();
            throw stopped();
        } catch (TimeoutException failure) {
            if (task.claimed.compareAndSet(false, true)) {
                throw new McpTools.ToolFailure("Minecraft did not start the requested operation. Try again when ready.");
            }
            LOGGER.warn("A Minecraft MCP operation started but did not finish within the response timeout", failure);
            throw new McpTools.ToolFailure("Minecraft started the operation but has not responded. Read the current value before retrying.");
        } catch (ExecutionException failure) {
            if (failure.getCause() instanceof RuntimeException cause) {
                throw cause;
            }
            throw new IllegalStateException("Minecraft settings operation failed", failure);
        }
    }

    void close() {
        closed = true;
        Pending task = pending.get();
        if (task != null) {
            task.stop();
        }
    }

    private static McpTools.ToolFailure stopped() {
        return new McpTools.ToolFailure("Minecraft MCP is shutting down");
    }

    private static final class Pending {
        private final CompletableFuture<JsonObject> result = new CompletableFuture<>();
        private final AtomicBoolean claimed = new AtomicBoolean();

        void stop() {
            if (claimed.compareAndSet(false, true)) {
                result.completeExceptionally(stopped());
            }
        }
    }
}
