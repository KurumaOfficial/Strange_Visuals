package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kuruma.hooks.ChatStacking;
import dev.kuruma.hooks.ChatTimestamps;
import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Tells the runtime of every message added to the chat (before it is stacked or shown), stacks
 * repeated messages and keeps the sent-message history, when a feature asks.
 */
@Mixin(ChatComponent.class)
abstract class ChatComponentMixin {

    @Inject(method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
        at = @At("HEAD"))
    private void kuruma$receive(Component message, MessageSignature signature, GuiMessageTag tag, CallbackInfo callbackInfo) {
        dev.kuruma.hooks.RuntimeBridge.chatReceived(message, signature != null, tag != null);
    }

    /** The newest line now sits at the bottom of the shown chat; its slide starts from here. */
    @Inject(method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
        at = @At("TAIL"))
    private void kuruma$shown(Component message, MessageSignature signature, GuiMessageTag tag, CallbackInfo callbackInfo) {
        ChatComponentAccessor chat = (ChatComponentAccessor) (Object) this;
        List<GuiMessage.Line> lines = chat.kuruma$trimmedMessages();
        if (!lines.isEmpty()) {
            dev.kuruma.hooks.RuntimeBridge.chatLineAdded(lines.get(0), chat.kuruma$width());
        }
    }

    @ModifyVariable(method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
        at = @At("STORE"))
    private GuiMessage kuruma$group(GuiMessage message) {
        GuiMessage grouped = ChatStacking.group((ChatComponent) (Object) this, message);
        ChatTimestamps.remember(grouped);
        return grouped;
    }

    @WrapOperation(method = "addMessageToDisplayQueue", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/GuiMessage;splitLines(Lnet/minecraft/client/gui/Font;I)Ljava/util/List;"))
    private List<FormattedCharSequence> kuruma$showTime(GuiMessage message, Font font, int width,
                                                       Operation<List<FormattedCharSequence>> original) {
        return original.call(dev.kuruma.hooks.ChatEmojis.display(ChatTimestamps.display(message)), font, width);
    }

    @ModifyConstant(method = {"addMessageToDisplayQueue", "addMessageToQueue", "addRecentChat"}, constant = @Constant(intValue = 100))
    private int kuruma$historyLimit(int vanilla) {
        return ChatStacking.historyLimit(vanilla);
    }

    @Inject(method = "addRecentChat", at = @At("HEAD"))
    private void kuruma$trimHistory(String message, CallbackInfo callbackInfo) {
        ChatStacking.trimSentHistory(((ChatComponent) (Object) this).getRecentChat());
    }

    @Inject(method = "clearMessages", at = @At("HEAD"))
    private void kuruma$beforeClear(boolean clearHistory, CallbackInfo callbackInfo) {
        ChatStacking.beforeClear((ChatComponent) (Object) this, clearHistory);
    }

    @WrapOperation(method = "clearMessages", at = @At(value = "INVOKE", target = "Ljava/util/List;clear()V"),
        require = 3)
    private void kuruma$keepReceived(List<?> received, Operation<Void> original,
                                     @Local(argsOnly = true) boolean clearHistory) {
        if (!ChatStacking.keepReceived(clearHistory)) {
            original.call(received);
        }
    }

    @Inject(method = "clearMessages", at = @At("TAIL"))
    private void kuruma$afterClear(boolean clearHistory, CallbackInfo callbackInfo) {
        ChatComponent chat = (ChatComponent) (Object) this;
        if (ChatStacking.keepReceived(clearHistory)) {
            chat.resetChatScroll();
        }
        ChatStacking.afterClear(chat);
    }
}
