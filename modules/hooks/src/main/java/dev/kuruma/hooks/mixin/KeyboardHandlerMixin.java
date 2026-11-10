package dev.kuruma.hooks.mixin;

import dev.kuruma.core.KurumaCore;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Dispatches keyboard presses into the Kuruma client runtime.
 *
 * <p>Only presses for the active game window are forwarded. The runtime decides which key opens the
 * menu and which module binds toggle; mouse buttons use the separate {@code MouseHandler} hook.</p>
 */
@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {
    @Inject(method = "keyPress", at = @At("HEAD"))
    private void kuruma$dispatchKeyPress(long window, int action, KeyEvent event, CallbackInfo callbackInfo) {
        if (window == Minecraft.getInstance().getWindow().handle()) {
            KurumaCore.onKeyPressed(event.key(), action);
        }
    }
}
