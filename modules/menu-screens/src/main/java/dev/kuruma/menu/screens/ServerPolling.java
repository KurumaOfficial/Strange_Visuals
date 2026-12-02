package dev.kuruma.menu.screens;

import java.net.UnknownHostException;
import java.util.function.Consumer;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.network.EventLoopGroupHolder;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Asking the servers of a list the way the game's own list does (ADR-0285). The game starts the question
 * from the row it draws for a server; the screens of styles 5 and 8 draw no such rows, so they ask the same
 * pinger themselves, once for every server still in the state {@code INITIAL}, with the same states and the
 * same texts when the name cannot be found or the server does not answer.
 */
public final class ServerPolling {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/servers");

    private ServerPolling() {
    }

    /**
     * Marks every server not yet asked as being asked and hands it to {@code ask}; servers in any other state
     * are left alone, so a server is asked once however often this is called.
     *
     * @return how many servers were started
     */
    public static int startPending(Iterable<ServerData> servers, Consumer<ServerData> ask) {
        int started = 0;
        for (ServerData data : servers) {
            if (data == null || data.state() != ServerData.State.INITIAL) {
                continue;
            }
            data.setState(ServerData.State.PINGING);
            data.ping = -1L;
            data.motd = CommonComponents.EMPTY;
            data.status = CommonComponents.EMPTY;
            ask.accept(data);
            started++;
        }
        return started;
    }

    /** Asks every pending server of the vanilla list screen, each on a worker thread (finding the address can block). */
    public static void askPending(JoinMultiplayerScreen vanilla, Minecraft minecraft, Iterable<ServerData> servers) {
        startPending(servers, data -> Util.backgroundExecutor().execute(() -> ask(vanilla, minecraft, data)));
    }

    private static void ask(JoinMultiplayerScreen vanilla, Minecraft minecraft, ServerData data) {
        try {
            vanilla.getPinger().pingServer(data, () -> minecraft.execute(() -> vanilla.getServers().save()), () -> {
                data.setState(data.protocol == SharedConstants.getCurrentVersion().protocolVersion()
                    ? ServerData.State.SUCCESSFUL : ServerData.State.INCOMPATIBLE);
                minecraft.execute(() -> vanilla.getServers().save());
            }, EventLoopGroupHolder.remote(minecraft.options.useNativeTransport()));
        } catch (UnknownHostException e) {
            // A name that does not exist is the player's own entry; the row says so.
            data.setState(ServerData.State.UNREACHABLE);
            data.motd = Component.translatable("multiplayer.status.cannot_resolve").withColor(0xFFFF5555);
        } catch (Exception e) {
            LOGGER.warn("Could not ask the server '{}' for its status", data.ip, e);
            data.setState(ServerData.State.UNREACHABLE);
            data.motd = Component.translatable("multiplayer.status.cannot_connect").withColor(0xFFFF5555);
        }
    }
}
