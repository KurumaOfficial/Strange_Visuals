package dev.kuruma.features.hud.gps;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import dev.kuruma.api.localization.LocalizationService;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

import java.util.Objects;

/**
 * Registers Soup's client-side {@code /gps} command tree.
 */
final class GpsCommandRegistrar {
    private GpsCommandRegistrar() {
    }

    static void register(GpsState state, LocalizationService localization) {
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(localization, "localization");
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(
                ClientCommandManager.literal("gps")
                    .then(
                        ClientCommandManager.literal("clear").executes(context -> {
                            state.clear();
                            feedback(
                                context.getSource(),
                                localization.get("message.gps.cleared")
                            );
                            return 1;
                        })
                    )
                    .then(
                        ClientCommandManager.argument("x", IntegerArgumentType.integer())
                            .then(
                                ClientCommandManager.argument("y", IntegerArgumentType.integer())
                                    .then(
                                        ClientCommandManager.argument(
                                            "z",
                                            IntegerArgumentType.integer()
                                        ).executes(context -> {
                                            int x = IntegerArgumentType.getInteger(context, "x");
                                            int y = IntegerArgumentType.getInteger(context, "y");
                                            int z = IntegerArgumentType.getInteger(context, "z");
                                            state.set(x, y, z, false);
                                            feedback(
                                                context.getSource(),
                                                localization.get(
                                                    "message.gps.set",
                                                    x,
                                                    y,
                                                    z
                                                )
                                            );
                                            return 1;
                                        })
                                    )
                                    .executes(context -> {
                                        int x = IntegerArgumentType.getInteger(context, "x");
                                        int z = IntegerArgumentType.getInteger(context, "y");
                                        state.set(x, 0, z, true);
                                        feedback(
                                            context.getSource(),
                                            localization.get(
                                                "message.gps.setnoheight",
                                                x,
                                                z
                                            )
                                        );
                                        return 1;
                                    })
                            )
                    )
            )
        );
    }

    private static void feedback(FabricClientCommandSource source, String message) {
        source.sendFeedback(Component.literal("§a" + message));
    }
}
