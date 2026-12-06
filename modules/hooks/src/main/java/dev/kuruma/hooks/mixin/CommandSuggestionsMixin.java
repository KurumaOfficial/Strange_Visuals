package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.brigadier.CommandDispatcher;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.SharedSuggestionProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

/**
 * The chat offers the client's own commands ({@code .name ...}, {@link dev.kuruma.api.client.ClientCommands})
 * as it offers the game's: while the text is on its way to one, its dot is read as the slash and
 * the client's command tree stands in for the server's, so the list, the usage line and the
 * colours come from vanilla's own code. Other screens and other text are left alone.
 */
@Mixin(CommandSuggestions.class)
abstract class CommandSuggestionsMixin {

    @Shadow
    @Final
    private Screen screen;

    @Shadow
    @Final
    EditBox input;

    @ModifyExpressionValue(method = "updateCommandInfo", at = @At(value = "INVOKE",
        target = "Lcom/mojang/brigadier/StringReader;peek()C", remap = false))
    private char kuruma$dotAsSlash(char peeked) {
        return peeked == '.' && kuruma$clientSyntax() != null ? '/' : peeked;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    @ModifyExpressionValue(method = {"updateCommandInfo", "fillNodeUsage"}, at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;getCommands()Lcom/mojang/brigadier/CommandDispatcher;"))
    private CommandDispatcher<ClientSuggestionProvider> kuruma$clientCommands(CommandDispatcher<ClientSuggestionProvider> commands) {
        CommandDispatcher<SharedSuggestionProvider> client = kuruma$clientSyntax();
        // The client's tree takes any suggestion provider; the chat passes the game's own.
        return client != null ? (CommandDispatcher) client : commands;
    }

    @Unique
    private CommandDispatcher<SharedSuggestionProvider> kuruma$clientSyntax() {
        return screen instanceof ChatScreen ? RuntimeBridge.clientCommandSyntax(input.getValue()) : null;
    }
}
