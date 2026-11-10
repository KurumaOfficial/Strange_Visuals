package dev.kuruma.hooks;

import com.mojang.brigadier.arguments.StringArgumentType;
import dev.kuruma.api.social.FriendManagementService;
import dev.kuruma.core.KurumaCore;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Client-side friend management command.
 *
 * <p>{@code /kuruma friend add|remove|list|clear} edits the persistent friend list without a
 * dedicated screen. The command is registered by the release hooks module, so it is available in
 * production builds as well as the development client.</p>
 */
final class FriendCommand {
    private FriendCommand() {
    }

    static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) ->
            dispatcher.register(
                ClientCommandManager.literal("kuruma")
                    .then(ClientCommandManager.literal("friend")
                        .then(ClientCommandManager.literal("add")
                            .then(ClientCommandManager.argument(
                                "name",
                                StringArgumentType.greedyString()
                            ).executes(commandContext -> {
                                String name = StringArgumentType.getString(
                                    commandContext,
                                    "name"
                                );
                                FriendManagementService friends = friends(commandContext.getSource());
                                if (friends == null) {
                                    return 0;
                                }
                                if (!friends.addFriend(name)) {
                                    commandContext.getSource().sendError(
                                        Component.literal(
                                            "Cannot add '" + name
                                                + "': empty, longer than 32 characters, or already a friend."
                                        )
                                    );
                                    return 0;
                                }
                                commandContext.getSource().sendFeedback(
                                    Component.literal("Added friend " + name + ".")
                                );
                                return 1;
                            }))
                        )
                        .then(ClientCommandManager.literal("remove")
                            .then(ClientCommandManager.argument(
                                "name",
                                StringArgumentType.greedyString()
                            ).executes(commandContext -> {
                                String name = StringArgumentType.getString(
                                    commandContext,
                                    "name"
                                );
                                FriendManagementService friends = friends(commandContext.getSource());
                                if (friends == null) {
                                    return 0;
                                }
                                if (!friends.removeFriend(name)) {
                                    commandContext.getSource().sendError(
                                        Component.literal("Friend '" + name + "' was not found.")
                                    );
                                    return 0;
                                }
                                commandContext.getSource().sendFeedback(
                                    Component.literal("Removed friend " + name + ".")
                                );
                                return 1;
                            }))
                        )
                        .then(ClientCommandManager.literal("list")
                            .executes(commandContext -> {
                                FriendManagementService friends = friends(commandContext.getSource());
                                if (friends == null) {
                                    return 0;
                                }
                                List<String> names = friends.friendNames();
                                if (names.isEmpty()) {
                                    commandContext.getSource().sendFeedback(
                                        Component.literal("Friend list is empty.")
                                    );
                                } else {
                                    commandContext.getSource().sendFeedback(
                                        Component.literal(
                                            "Friends (" + names.size() + "): "
                                                + String.join(", ", names)
                                        )
                                    );
                                }
                                return names.size();
                            })
                        )
                        .then(ClientCommandManager.literal("clear")
                            .executes(commandContext -> {
                                FriendManagementService friends = friends(commandContext.getSource());
                                if (friends == null) {
                                    return 0;
                                }
                                int count = friends.friendNames().size();
                                friends.clearFriends();
                                commandContext.getSource().sendFeedback(
                                    Component.literal("Cleared " + count + " friend(s).")
                                );
                                return count;
                            })
                        )
                    )
            )
        );
    }

    private static FriendManagementService friends(FabricClientCommandSource source) {
        try {
            return KurumaCore.service(FriendManagementService.class);
        } catch (IllegalStateException exception) {
            source.sendError(Component.literal("Kuruma is not initialized yet."));
            return null;
        }
    }
}
