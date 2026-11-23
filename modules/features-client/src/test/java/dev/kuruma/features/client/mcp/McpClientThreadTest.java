package dev.kuruma.features.client.mcp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.Queue;
import org.junit.jupiter.api.Test;

final class McpClientThreadTest {

    @Test
    void runsNormalOperationsAndReleasesTheAdmissionAfterErrors() {
        McpClientThread client = new McpClientThread();
        JsonObject snapshot = new JsonObject();
        assertSame(snapshot, client.dispatch(Runnable::run, () -> snapshot));
        IllegalStateException rejected = new IllegalStateException("dispatch error");
        assertSame(rejected, assertThrows(IllegalStateException.class, () -> client.dispatch(Runnable::run, () -> {
            throw rejected;
        })));
        assertSame(snapshot, client.dispatch(Runnable::run, () -> snapshot));
    }

    @Test
    void timeoutRetainsOneQueueSlotUntilMinecraftDrainsTheCanceledTask() {
        McpClientThread client = new McpClientThread(1);
        Queue<Runnable> pending = new ArrayDeque<>();
        McpTools.ToolFailure timeout = assertThrows(McpTools.ToolFailure.class,
            () -> client.dispatch(pending::add, () -> fail("Canceled operation reached the client")));
        assertEquals("Minecraft did not start the requested operation. Try again when ready.", timeout.getMessage());
        McpTools.ToolFailure busy = assertThrows(McpTools.ToolFailure.class,
            () -> client.dispatch(pending::add, () -> fail("A second operation entered the queue")));
        assertEquals("Minecraft already has a pending MCP operation. Retry when it is ready.", busy.getMessage());
        assertEquals(1, pending.size());
        pending.remove().run();
        JsonObject snapshot = new JsonObject();
        assertSame(snapshot, client.dispatch(Runnable::run, () -> snapshot));
    }

    @Test
    void closingCancelsQueuedOperationsAndRejectsSubsequentWork() {
        McpClientThread client = new McpClientThread();
        Queue<Runnable> pending = new ArrayDeque<>();
        McpTools.ToolFailure close = assertThrows(McpTools.ToolFailure.class, () -> client.dispatch(task -> {
            pending.add(task);
            client.close();
        }, () -> fail("Closed operation reached the client")));
        assertEquals("Minecraft MCP is shutting down", close.getMessage());
        assertEquals(1, pending.size());
        pending.remove().run();
        assertThrows(McpTools.ToolFailure.class,
            () -> client.dispatch(task -> fail("Closed dispatcher accepted new work"), JsonObject::new));
    }
}
