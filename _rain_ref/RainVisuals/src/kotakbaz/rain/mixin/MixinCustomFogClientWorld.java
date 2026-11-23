package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.CustomFogModule;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.world.ClientWorld;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRendering.class)
public class MixinCustomFogClientWorld {
    @Inject(method = "updateRenderState", at = @At("RETURN"))
    private void rain$modifySkyColor(
            ClientWorld clientworld,
            float f,
            Camera camera,
            SkyRenderState skyrenderstate,
            CallbackInfo callbackinfo) {
        skyrenderstate.skyColor = CustomFogModule.INSTANCE.fogSkyArgb(skyrenderstate.skyColor);
    }
}
