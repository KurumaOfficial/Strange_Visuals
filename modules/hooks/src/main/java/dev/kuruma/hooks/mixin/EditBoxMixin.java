package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EditBox.class)
abstract class EditBoxMixin {

    @ModifyExpressionValue(method = {"renderWidget", "findClickedPositionInText", "updateTextPosition", "getScreenX",
        "createNarrationMessage"}, at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/gui/components/EditBox;value:Ljava/lang/String;", ordinal = 0))
    private String kuruma$displayValue(String value) {
        return RuntimeBridge.maskChatInput((EditBox) (Object) this, value);
    }

    @ModifyExpressionValue(method = "scrollTo", at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/gui/components/EditBox;value:Ljava/lang/String;"))
    private String kuruma$scrollValue(String value) {
        return RuntimeBridge.maskChatInput((EditBox) (Object) this, value);
    }

    @ModifyExpressionValue(method = "renderWidget", at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/gui/components/EditBox;suggestion:Ljava/lang/String;", ordinal = 0))
    private String kuruma$suggestion(String suggestion) {
        return suggestion != null && RuntimeBridge.hideAuthSuggestions((EditBox) (Object) this) ? null : suggestion;
    }
}
