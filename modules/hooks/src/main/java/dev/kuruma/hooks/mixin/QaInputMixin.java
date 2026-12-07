package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import dev.kuruma.hooks.gui.QaScreens;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Supplies a held binding to a scripted scene without sending input to any window. */
@Mixin(InputConstants.class)
abstract class QaInputMixin {

    @Inject(method = "isKeyDown", at = @At("HEAD"), cancellable = true)
    private static void kuruma$sceneKey(Window window, int key, CallbackInfoReturnable<Boolean> info) {
        if (QaScreens.keyHeld(key)) {
            info.setReturnValue(true);
        }
    }
}
