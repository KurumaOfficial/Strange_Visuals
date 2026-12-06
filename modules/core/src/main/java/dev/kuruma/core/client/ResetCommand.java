package dev.kuruma.core.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.kuruma.api.client.ClientCommands;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.core.config.FeatureDefaults;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import net.minecraft.commands.SharedSuggestionProvider;

/**
 * {@code .reset features} and {@code .reset all}: every feature back to its defaults, with
 * {@code all} the menu, HUD and start screen styles too. Nothing happens on the first word: it says
 * what would go and waits {@value #CONFIRM_SECONDS} seconds for {@code .reset confirm};
 * {@code .reset cancel} drops it. Replies go through {@code reply}, in the client's language.
 */
public final class ResetCommand implements Consumer<List<String>> {

    static final int CONFIRM_SECONDS = 20;
    private static final long CONFIRM_MILLIS = CONFIRM_SECONDS * 1_000L;

    private enum Scope { FEATURES, ALL }

    private final FeatureDefaults defaults;
    private final Runnable resetStyles;
    private final Supplier<LocalizationService> localization;
    private final Consumer<String> reply;
    private final LongSupplier clock;
    private Scope armed;
    private long armedAt;

    /**
     * @param resetStyles selects each surface's default style
     * @param clock milliseconds
     */
    public ResetCommand(FeatureDefaults defaults, Runnable resetStyles, Supplier<LocalizationService> localization,
                        Consumer<String> reply, LongSupplier clock) {
        this.defaults = defaults;
        this.resetStyles = resetStyles;
        this.localization = localization;
        this.reply = reply;
        this.clock = clock;
    }

    /** The words the chat offers. */
    public static LiteralArgumentBuilder<SharedSuggestionProvider> syntax() {
        return literal("reset").executes(ClientCommands.END)
            .then(literal("features").executes(ClientCommands.END))
            .then(literal("all").executes(ClientCommands.END))
            .then(literal("confirm").executes(ClientCommands.END))
            .then(literal("cancel").executes(ClientCommands.END));
    }

    private static LiteralArgumentBuilder<SharedSuggestionProvider> literal(String word) {
        return LiteralArgumentBuilder.literal(word);
    }

    @Override
    public void accept(List<String> args) {
        String action = args.size() == 1 ? args.getFirst().toLowerCase(Locale.ROOT) : "";
        switch (action) {
            case "features" -> arm(Scope.FEATURES, "message.reset.armed.features");
            case "all" -> arm(Scope.ALL, "message.reset.armed.all");
            case "confirm" -> confirm();
            case "cancel" -> {
                say(armed == null ? "message.reset.nothing" : "message.reset.cancelled");
                armed = null;
            }
            default -> say("message.reset.usage");
        }
    }

    private void arm(Scope scope, String key) {
        armed = scope;
        armedAt = clock.getAsLong();
        say(key, defaults.changed(), CONFIRM_SECONDS);
    }

    private void confirm() {
        Scope scope = armed;
        armed = null;
        if (scope == null) {
            say("message.reset.nothing");
            return;
        }
        if (clock.getAsLong() - armedAt > CONFIRM_MILLIS) {
            say("message.reset.expired");
            return;
        }
        int count = defaults.reset();
        if (scope == Scope.ALL) {
            resetStyles.run();
        }
        say(scope == Scope.ALL ? "message.reset.done.all" : "message.reset.done.features", count);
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
}
