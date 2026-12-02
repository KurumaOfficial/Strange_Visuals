package dev.kuruma.menu.screens;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** Servers are asked once each, and only while they have not been asked (ADR-0285). */
final class ServerPollingTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private static ServerData server(String name) {
        return new ServerData(name, name + ".example", ServerData.Type.OTHER);
    }

    @Test
    void asksEachPendingServerOnceAndMarksItPinging() {
        ServerData a = server("a");
        ServerData b = server("b");
        List<ServerData> asked = new ArrayList<>();
        assertEquals(2, ServerPolling.startPending(List.of(a, b), asked::add));
        assertEquals(List.of(a, b), asked);
        assertEquals(ServerData.State.PINGING, a.state());
        assertEquals(ServerData.State.PINGING, b.state());
        // the next tick: nothing is asked again
        assertEquals(0, ServerPolling.startPending(List.of(a, b), asked::add));
        assertEquals(2, asked.size());
    }

    @Test
    void leavesAnsweredServersAndMissingEntriesAlone() {
        ServerData done = server("done");
        done.setState(ServerData.State.SUCCESSFUL);
        ServerData down = server("down");
        down.setState(ServerData.State.UNREACHABLE);
        ServerData fresh = server("fresh");
        List<ServerData> asked = new ArrayList<>();
        assertEquals(1, ServerPolling.startPending(Arrays.asList(done, null, down, fresh), asked::add));
        assertEquals(List.of(fresh), asked);
        assertEquals(ServerData.State.SUCCESSFUL, done.state());
        assertEquals(ServerData.State.UNREACHABLE, down.state());
    }
}
