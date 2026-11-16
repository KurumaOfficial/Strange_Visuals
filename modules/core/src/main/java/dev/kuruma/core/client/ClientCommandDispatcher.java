package dev.kuruma.core.client;

import dev.kuruma.api.client.ClientCommands;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Answers registered client commands by their first word, case ignored. */
public final class ClientCommandDispatcher implements ClientCommands {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/commands");

    private final Map<String, Consumer<List<String>>> handlers = new ConcurrentHashMap<>();

    @Override
    public void register(String name, Consumer<List<String>> handler) {
        Objects.requireNonNull(handler, "handler");
        if (handlers.putIfAbsent(name.toLowerCase(Locale.ROOT), handler) != null) {
            throw new IllegalArgumentException("Client command already registered: " + name);
        }
    }

    @Override
    public void unregister(String name) {
        handlers.remove(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public boolean handle(String command) {
        String[] words = command.trim().split("\\s+");
        if (words.length == 0) {
            return false;
        }
        Consumer<List<String>> handler = handlers.get(words[0].toLowerCase(Locale.ROOT));
        if (handler == null) {
            return false;
        }
        try {
            handler.accept(List.of(Arrays.copyOfRange(words, 1, words.length)));
        } catch (RuntimeException e) {
            LOGGER.error("Client command {} failed", words[0], e);
        }
        return true;
    }
}
