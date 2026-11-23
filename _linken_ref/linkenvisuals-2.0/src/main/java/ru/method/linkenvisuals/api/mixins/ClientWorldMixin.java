package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.modules.impl.render.SkyChanger;

@Mixin(ClientWorld.class)
public abstract class ClientWorldMixin {

    @Inject(method = "getSkyColor(Lnet/minecraft/util/math/Vec3d;F)I", at = @At("RETURN"), cancellable = true)
    private void linkenvisuals$skyChanger(Vec3d cameraPos, float tickDelta, CallbackInfoReturnable<Integer> cir) {
        SkyChanger skyChanger = LinkenVisuals.getInstance().getModuleManager().getModule(SkyChanger.class);
        if (skyChanger != null && skyChanger.isToggled()) {
            cir.setReturnValue(skyChanger.applySkyColor(cir.getReturnValue()));
        }
    }
}
