package dev.kuruma.hooks.mixin;

import dev.kuruma.core.KurumaCore;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Dispatches mouse buttons into the Kuruma client runtime.
 *
 * <p>Mouse codes share the module-bind space with keyboard codes, matching Soup's
 * {@code key < 8} mouse convention. Only events for the active game window are forwarded.</p>
 */
@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Inject(method = "onButton", at = @At("HEAD"))
    private void kuruma$dispatchMouseButton(
        long window,
        MouseButtonInfo button,
        int action,
        CallbackInfo callbackInfo
    ) {
        if (window == Minecraft.getInstance().getWindow().handle()) {
            KurumaCore.onMouseButton(button.button(), action);
        }
    }
}
