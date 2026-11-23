package kotakbaz.rain.mixin;

import kotakbaz.rain.ui.chat.ChatLineOffset;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(targets = "net.minecraft.client.gui.hud.ChatHud$Interactable")
public class MixinChatDrawingFocusedGraphicsAccess {
    @ModifyArg(
            method = "indicatorIcon",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/hud/MessageIndicator$Icon;draw(Lnet/minecraft/client/gui/DrawContext;II)V"),
            index = 1)
    private int rain$offsetTagIconX(int i) {
        return ChatLineOffset.offsetX(i);
    }
}
