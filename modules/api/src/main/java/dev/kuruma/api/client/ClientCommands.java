package dev.kuruma.api.client;

import java.util.List;
import java.util.function.Consumer;

/**
 * Client-only commands. A registered name without a prefix is entered as {@code /name ...};
 * a registered name starting with a dot is entered directly into chat. Matched commands are
 * taken out of outgoing messages before they reach the server. Client thread.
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
