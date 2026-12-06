package dev.kuruma.core.client;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.kuruma.api.client.ClientCommands;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import net.minecraft.commands.SharedSuggestionProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Answers registered client commands by their first word, case ignored, and keeps their syntax in a
 * brigadier dispatcher of its own for the chat's suggestions. The dispatcher is built again on every
 * change, as brigadier cannot take a command out. Client thread.
 */
public final class ClientCommandDispatcher implements ClientCommands {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/commands");
    private static final Pattern NAME = Pattern.compile("[a-z0-9_-]+");
    private static final String WORDS = "words";

    private record Entry(LiteralCommandNode<SharedSuggestionProvider> syntax, Consumer<List<String>> handler) {
    }

    private final Map<String, Entry> entries = new LinkedHashMap<>();
    private volatile CommandDispatcher<SharedSuggestionProvider> syntax = new CommandDispatcher<>();

    @Override
    public void register(String name, Consumer<List<String>> handler) {
        String key = key(name);
        register(LiteralArgumentBuilder.<SharedSuggestionProvider>literal(key).executes(END)
            .then(RequiredArgumentBuilder.<SharedSuggestionProvider, String>argument(WORDS, StringArgumentType.greedyString())
                .executes(END)), handler);
    }

    @Override
    public void register(LiteralArgumentBuilder<SharedSuggestionProvider> syntax, Consumer<List<String>> handler) {
        Objects.requireNonNull(syntax, "syntax");
        Objects.requireNonNull(handler, "handler");
        String key = key(syntax.getLiteral());
        if (!key.equals(syntax.getLiteral())) {
            throw new IllegalArgumentException("A client command's literal is its lower-case name: " + syntax.getLiteral());
        }
        if (entries.putIfAbsent(key, new Entry(syntax.build(), handler)) != null) {
            throw new IllegalArgumentException("Client command already registered: " + key);
        }
        rebuild();
    }

    @Override
    public void unregister(String name) {
        if (entries.remove(name.toLowerCase(Locale.ROOT)) != null) {
            rebuild();
        }
    }

    @Override
    public boolean handle(String command) {
        if (command.isEmpty() || Character.isWhitespace(command.charAt(0))) {
            return false;
        }
        String[] words = command.strip().split("\\s+");
        Entry entry = entries.get(words[0].toLowerCase(Locale.ROOT));
        if (entry == null) {
            return false;
        }
        try {
            entry.handler().accept(List.of(Arrays.copyOfRange(words, 1, words.length)));
        } catch (RuntimeException e) {
            LOGGER.error("Client command {} failed", words[0], e);
        }
        return true;
    }

    @Override
    public boolean claims(String typed) {
        if (typed == null || !typed.startsWith(".")) {
            return false;
        }
        String rest = typed.substring(1);
        int space = indexOfWhitespace(rest);
        if (space == -1) {
            String start = rest.toLowerCase(Locale.ROOT);
            return entries.keySet().stream().anyMatch(name -> name.startsWith(start));
        }
        return space > 0 && entries.containsKey(rest.substring(0, space).toLowerCase(Locale.ROOT));
    }

    @Override
    public CommandDispatcher<SharedSuggestionProvider> syntax() {
        return syntax;
    }

    /** The registered names, in registration order. */
    public List<String> names() {
        return List.copyOf(entries.keySet());
    }

    private void rebuild() {
        CommandDispatcher<SharedSuggestionProvider> fresh = new CommandDispatcher<>();
        for (Entry entry : entries.values()) {
            fresh.getRoot().addChild(entry.syntax());
        }
        syntax = fresh;
    }

    private static String key(String name) {
        Objects.requireNonNull(name, "name");
        String key = name.toLowerCase(Locale.ROOT);
        if (!NAME.matcher(key).matches()) {
            throw new IllegalArgumentException("Not a client command name (no dot, letters, digits, _ or -): " + name);
        }
        return key;
    }

    private static int indexOfWhitespace(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (Character.isWhitespace(text.charAt(i))) {
                return i;
            }
        }
        return -1;
    }
}
