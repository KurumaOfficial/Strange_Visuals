package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.ChatStacking;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Tells the runtime of every message added to the chat (before it is stacked or shown), stacks
 * repeated messages and keeps the sent-message history, when a feature asks.
 */
@Mixin(ChatComponent.class)
abstract class ChatComponentMixin {

    @Inject(method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
        at = @At("HEAD"), cancellable = true)
    private void kuruma$stack(Component message, MessageSignature signature, GuiMessageTag tag, CallbackInfo callbackInfo) {
        if (!ChatStacking.restacking()) {
            dev.kuruma.hooks.RuntimeBridge.chatReceived(message, signature != null, tag != null);
        }
        if (ChatStacking.message((ChatComponent) (Object) this, message, signature, tag)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "clearMessages", at = @At("HEAD"))
    private void kuruma$beforeClear(boolean clearHistory, CallbackInfo callbackInfo) {
        ChatStacking.beforeClear((ChatComponent) (Object) this, clearHistory);
    }

    @Inject(method = "clearMessages", at = @At("TAIL"))
    private void kuruma$afterClear(boolean clearHistory, CallbackInfo callbackInfo) {
        ChatStacking.afterClear((ChatComponent) (Object) this);
    }
}
