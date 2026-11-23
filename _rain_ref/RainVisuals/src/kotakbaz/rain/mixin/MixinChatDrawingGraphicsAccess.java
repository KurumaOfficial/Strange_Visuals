package kotakbaz.rain.mixin;

import kotakbaz.rain.ui.chat.ChatLineOffset;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(
        targets = {
            "net.minecraft.client.gui.hud.ChatHud$Hud",
            "net.minecraft.client.gui.hud.ChatHud$Interactable"
        })
public class MixinChatDrawingGraphicsAccess {
    @ModifyArg(
            method = {"fill", "indicator"},
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"),
            index = 0)
    private int rain$offsetFillLeft(int i) {
        return ChatLineOffset.offsetX(i);
    }

    @ModifyArg(
            method = {"fill", "indicator"},
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"),
            index = 2)
    private int rain$offsetFillRight(int i) {
        return ChatLineOffset.offsetX(i);
    }

    @ModifyArg(
            method = "text",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/font/DrawnTextConsumer;text(Lnet/minecraft/client/font/Alignment;IILnet/minecraft/client/font/DrawnTextConsumer$Transformation;Lnet/minecraft/text/OrderedText;)V"),
            index = 1)
    private int rain$offsetMessageX(int i) {
        return ChatLineOffset.offsetX(i);
    }
}
