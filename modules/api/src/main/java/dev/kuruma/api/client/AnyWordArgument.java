package dev.kuruma.api.client;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;

/**
 * A client command's argument that is one word of any characters up to the next space, for names
 * brigadier's own word would refuse (Cyrillic, symbols). Only describes a word for the chat's
 * suggestions ({@link ClientCommands}); the handler checks it.
 */
public final class AnyWordArgument implements ArgumentType<String> {

    private static final AnyWordArgument INSTANCE = new AnyWordArgument();

    private AnyWordArgument() {
    }

    public static AnyWordArgument anyWord() {
        return INSTANCE;
    }

    @Override
    public String parse(StringReader reader) throws CommandSyntaxException {
        int start = reader.getCursor();
        while (reader.canRead() && !Character.isWhitespace(reader.peek())) {
            reader.skip();
        }
        if (reader.getCursor() == start) {
            throw CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(reader);
        }
        return reader.getString().substring(start, reader.getCursor());
    }

    @Override
    public List<String> getExamples() {
        return List.of("home", "база", "#FF8800");
    }
}
