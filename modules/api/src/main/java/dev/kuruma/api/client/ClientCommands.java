package dev.kuruma.api.client;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.commands.SharedSuggestionProvider;

/**
 * Client-only commands, entered into chat with a dot: {@code .name words}. A command is registered
 * by its bare name ({@code "gps"}, not {@code ".gps"}): letters, digits, {@code _} and {@code -},
 * case ignored. A message whose first word after the dot is a registered name is taken out before
 * it reaches the server; any other dot message is sent as chat. Slash commands always go to the
 * server. Client thread.
 *
 * <p>While such a command is typed, the chat offers its words, shows its usage and colours its
 * arguments as it does for the game's own commands. That comes from the command's syntax: a
 * brigadier tree whose root literal is the command's name. The tree only describes; nothing in it
 * runs. Mark each node where the command may end with {@link #END}: the input stays red short of
 * one. The handler is given the typed words and checks them itself.
 *
 * <pre>{@code
 * commands.register(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("gps")
 *         .then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("clear").executes(ClientCommands.END)),
 *     this::command);
 * }</pre>
 */
public interface ClientCommands {

    /** Marks a node of a syntax where the command may end. Never run. */
    Command<SharedSuggestionProvider> END = context -> Command.SINGLE_SUCCESS;

    /**
     * Registers a command that takes any words: the chat offers its name and accepts whatever follows.
     *
     * @param handler given the words after the name; it reports to the player itself
     * @throws IllegalArgumentException if the name is taken or not a valid name
     */
    void register(String name, Consumer<List<String>> handler);

    /**
     * Registers a command with the words the chat offers for it.
     *
     * @param syntax the command's tree; its literal is the command's name
     * @param handler given the words after the name; it reports to the player itself
     * @throws IllegalArgumentException if the name is taken or not a valid name
     */
    void register(LiteralArgumentBuilder<SharedSuggestionProvider> syntax, Consumer<List<String>> handler);

    void unregister(String name);

    /** Called by the hooks module with a dot message about to be sent, without the dot. {@code true} when handled here. */
    boolean handle(String command);

    /**
     * Whether text typed into chat is on its way to a client command, so the chat should offer and
     * colour it as one: a lone dot, a dot and the start of a registered name, or a dot, a registered
     * name and a space with anything after it.
     */
    boolean claims(String typed);

    /** Every registered command's syntax, for the chat's suggestions. Read-only: its commands never run. */
    CommandDispatcher<SharedSuggestionProvider> syntax();
}
