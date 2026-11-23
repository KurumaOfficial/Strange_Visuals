package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.PerspectiveModule;
import kotakbaz.rain.module.modules.render.ZoomModule;

import net.minecraft.client.Mouse;
import net.minecraft.client.network.ClientPlayerEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Mouse.class)
public class MixinPerspectiveMouse {
    @Redirect(
            method = "updateMouse",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"))
    private void rain$redirectLookUpdate(
            ClientPlayerEntity clientplayerentity, double d0, double d1) {
        double d2 = ZoomModule.INSTANCE.adjustMouseSensitivity(d0);
        double d3 = ZoomModule.INSTANCE.adjustMouseSensitivity(d1);
        if (PerspectiveModule.INSTANCE.isPerspectiveActive()) {
            PerspectiveModule.INSTANCE.rotateCamera(d2, d3);
        } else {
            clientplayerentity.changeLookDirection(d2, d3);
        }
    }
}
