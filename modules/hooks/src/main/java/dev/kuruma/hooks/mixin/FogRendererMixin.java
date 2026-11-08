package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.FogService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/**
 * Applies the Fog distance and color to the vanilla terrain-fog uniform.
 *
 * <p>Only atmospheric fog is replaced; underwater, lava, powder-snow, blindness and darkness fog
 * keep vanilla values, matching Soup. While the feature is disabled the args are untouched.</p>
 */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
    private static final float CUSTOM_FOG_START = 2.0f;

    @ModifyArgs(
        method = "setupFog",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
        )
    )
    private void kuruma$applyCustomFog(Args args) {
        FogService fog = KurumaCore.fogService();
        if (fog == null || !fog.active()) {
            return;
        }
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        if (camera.getFluidInCamera() != FogType.NONE) {
            return;
        }
        if (camera.entity() instanceof LivingEntity living
            && (living.hasEffect(MobEffects.BLINDNESS) || living.hasEffect(MobEffects.DARKNESS))) {
            return;
        }
        Vector4f color = args.get(2);
        color.set(fog.red(), fog.green(), fog.blue(), fog.alpha());
        args.set(3, CUSTOM_FOG_START);
        args.set(4, fog.distance());
        args.set(5, Float.MAX_VALUE);
        args.set(6, Float.MAX_VALUE);
    }
}
