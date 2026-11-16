package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Slides new chat lines in from the left (BetterMinecraft): each line's text and tag icon are
 * drawn moved by the line's offset. The target is the chat's anonymous per-line drawer.
 */
@Mixin(targets = "net.minecraft.client.gui.components.ChatComponent$1")
abstract class ChatComponentLineMixin {

    @WrapOperation(method = "accept", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;handleMessage(IFLnet/minecraft/util/FormattedCharSequence;)Z"))
    private boolean kuruma$slideText(ChatComponent.ChatGraphicsAccess access, int y, float opacity, FormattedCharSequence text,
                                            Operation<Boolean> original, @Local(argsOnly = true) GuiMessage.Line line) {
        int offset = RuntimeBridge.chatLineOffset(line);
        if (offset == 0) {
            return original.call(access, y, opacity, text);
        }
        access.updatePose(pose -> pose.translate(offset, 0));
        boolean result = original.call(access, y, opacity, text);
        access.updatePose(pose -> pose.translate(-offset, 0));
        return result;
    }

    @WrapOperation(method = "accept", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;handleTagIcon(IIZLnet/minecraft/client/GuiMessageTag;Lnet/minecraft/client/GuiMessageTag$Icon;)V"))
    private void kuruma$slideIcon(ChatComponent.ChatGraphicsAccess access, int x, int y, boolean hovered, GuiMessageTag tag,
                                         GuiMessageTag.Icon icon, Operation<Void> original, @Local(argsOnly = true) GuiMessage.Line line) {
        original.call(access, x + RuntimeBridge.chatLineOffset(line), y, hovered, tag, icon);
    }
}
