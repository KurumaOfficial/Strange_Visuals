package dev.kuruma.hooks.mixin;

import dev.kuruma.render.GuiFrame;
import net.minecraft.client.gui.render.state.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Tells the render module that a GUI frame is finished.
 *
 * <p>Vanilla resets its GUI render state once the frame has been drawn; from then on no element of
 * that frame is referenced and the render module may reuse its pooled elements.
 */
@Mixin(GuiRenderState.class)
public abstract class GuiRenderStateMixin {

    @Inject(method = "reset", at = @At("TAIL"))
    private void kuruma$frameFinished(CallbackInfo callbackInfo) {
        GuiFrame.reset();
    }
}
