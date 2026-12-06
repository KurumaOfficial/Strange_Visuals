package dev.kuruma.core.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.kuruma.api.client.ClientCommands;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.localization.LocalizationService;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.commands.SharedSuggestionProvider;

/**
 * {@code .friend add <name>}, {@code remove <name>}, {@code list} and {@code clear}: the friends
 * list from the chat, besides the menu. Replies go through {@code reply}, in the client's language.
 */
public final class FriendCommand implements Consumer<List<String>> {

    private final Friends friends;
    private final Supplier<LocalizationService> localization;
    private final Consumer<String> reply;

    public FriendCommand(Friends friends, Supplier<LocalizationService> localization, Consumer<String> reply) {
        this.friends = friends;
        this.localization = localization;
        this.reply = reply;
    }

    /** The words the chat offers: players online to add, friends to remove. */
    public static LiteralArgumentBuilder<SharedSuggestionProvider> syntax(Friends friends) {
        return literal("friend")
            .then(literal("add").then(name().suggests((context, builder) ->
                SharedSuggestionProvider.suggest(context.getSource().getOnlinePlayerNames().stream()
                    .filter(player -> !friends.isFriend(player)), builder))))
            .then(literal("remove").then(name().suggests((context, builder) ->
                SharedSuggestionProvider.suggest(friends.names(), builder))))
            .then(literal("list").executes(ClientCommands.END))
            .then(literal("clear").executes(ClientCommands.END));
    }

    private static LiteralArgumentBuilder<SharedSuggestionProvider> literal(String word) {
        return LiteralArgumentBuilder.literal(word);
    }

    private static RequiredArgumentBuilder<SharedSuggestionProvider, String> name() {
        return RequiredArgumentBuilder.<SharedSuggestionProvider, String>argument("name", StringArgumentType.word())
            .executes(ClientCommands.END);
    }

    private void say(String key, Object... args) {
        String text = localization.get().get(key);
        try {
            text = String.format(Locale.ROOT, text, args);
        } catch (java.util.IllegalFormatException e) {
            // A translation that does not take the arguments is shown as written.
        }
        reply.accept(text);
    }

    @Override
    public void accept(List<String> args) {
        String action = args.isEmpty() ? "" : args.get(0).toLowerCase(Locale.ROOT);
        switch (action) {
            case "add" -> {
                if (args.size() != 2) {
                    say("message.friend.usage");
                } else if (friends.add(args.get(1))) {
                    say("message.friend.added", args.get(1));
                } else {
                    say("message.friend.already", args.get(1));
                }
            }
            case "remove", "del" -> {
                if (args.size() != 2) {
                    say("message.friend.usage");
                } else if (friends.remove(args.get(1))) {
                    say("message.friend.removed", args.get(1));
                } else {
                    say("message.friend.notfound", args.get(1));
                }
            }
            case "list" -> say(friends.names().isEmpty() ? "message.friend.empty" : "message.friend.list",
                String.join(", ", friends.names()));
            case "clear" -> {
                friends.clear();
                say("message.friend.cleared");
            }
            default -> say("message.friend.usage");
        }
    }
}
