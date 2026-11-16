package dev.kuruma.api.client;

import java.util.List;
import java.util.function.Consumer;

/**
 * Commands the client answers itself, typed as {@code /name ...}: they never reach the server.
 * Without Fabric API the game has no client command registry, so these are taken out of the
 * commands the player sends. Client thread.
 */
public interface ClientCommands {

    /**
     * @param handler given the words after the name; it reports to the player itself
     * @throws IllegalArgumentException if the name is taken
     */
    void register(String name, Consumer<List<String>> handler);

    void unregister(String name);

    /** Called by the hooks module with a command about to be sent, without the slash. {@code true} when handled here. */
    boolean handle(String command);
}
