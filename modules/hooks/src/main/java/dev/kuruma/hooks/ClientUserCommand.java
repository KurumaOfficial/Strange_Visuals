package dev.kuruma.hooks;

import com.mojang.brigadier.arguments.StringArgumentType;
import dev.kuruma.api.social.ClientUserManagementService;
import dev.kuruma.core.KurumaCore;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Client-side client-user management command for the tab-list badge list.
 */
final class ClientUserCommand {
    private ClientUserCommand() {
    }

    static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) ->
            dispatcher.register(
                ClientCommandManager.literal("kuruma")
                    .then(ClientCommandManager.literal("clientuser")
                        .then(ClientCommandManager.literal("add")
                            .then(ClientCommandManager.argument(
                                "name",
                                StringArgumentType.greedyString()
                            ).executes(commandContext -> {
                                String name = StringArgumentType.getString(
                                    commandContext,
                                    "name"
                                );
                                ClientUserManagementService users = users(commandContext.getSource());
                                if (users == null) {
                                    return 0;
                                }
                                if (!users.addClientUser(name)) {
                                    commandContext.getSource().sendError(
                                        Component.literal(
                                            "Cannot add '" + name
                                                + "': empty, longer than 32 characters, or already listed."
                                        )
                                    );
                                    return 0;
                                }
                                commandContext.getSource().sendFeedback(
                                    Component.literal("Added client user " + name + ".")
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
                                ClientUserManagementService users = users(commandContext.getSource());
                                if (users == null) {
                                    return 0;
                                }
                                if (!users.removeClientUser(name)) {
                                    commandContext.getSource().sendError(
                                        Component.literal("Client user '" + name + "' was not found.")
                                    );
                                    return 0;
                                }
                                commandContext.getSource().sendFeedback(
                                    Component.literal("Removed client user " + name + ".")
                                );
                                return 1;
                            }))
                        )
                        .then(ClientCommandManager.literal("list")
                            .executes(commandContext -> {
                                ClientUserManagementService users = users(commandContext.getSource());
                                if (users == null) {
                                    return 0;
                                }
                                List<String> names = users.clientUsers();
                                if (names.isEmpty()) {
                                    commandContext.getSource().sendFeedback(
                                        Component.literal("Client-user list is empty.")
                                    );
                                } else {
                                    commandContext.getSource().sendFeedback(
                                        Component.literal(
                                            "Client users (" + names.size() + "): "
                                                + String.join(", ", names)
                                        )
                                    );
                                }
                                return names.size();
                            })
                        )
                        .then(ClientCommandManager.literal("clear")
                            .executes(commandContext -> {
                                ClientUserManagementService users = users(commandContext.getSource());
                                if (users == null) {
                                    return 0;
                                }
                                int count = users.clientUsers().size();
                                users.clearClientUsers();
                                commandContext.getSource().sendFeedback(
                                    Component.literal("Cleared " + count + " client user(s).")
                                );
                                return count;
                            })
                        )
                    )
            )
        );
    }

    private static ClientUserManagementService users(FabricClientCommandSource source) {
        try {
            return KurumaCore.service(ClientUserManagementService.class);
        } catch (IllegalStateException exception) {
            source.sendError(Component.literal("Kuruma is not initialized yet."));
            return null;
        }
    }
}
