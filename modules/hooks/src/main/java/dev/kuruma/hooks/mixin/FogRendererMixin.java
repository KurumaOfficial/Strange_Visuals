package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FogValue;
import dev.kuruma.hooks.RuntimeBridge;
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
 * Replaces atmospheric fog with the overriding distance and colour.
 *
 * <p>The values {@code setupFog} writes into the fog buffer are rewritten just before they are
 * stored: the fog starts {@value #START} blocks away and is opaque at the chosen distance, and the
 * render-distance fog is pushed out of the way. As in the reference, fog under water or lava, in
 * powder snow, and under blindness or darkness stays vanilla, and without an override the call is
 * untouched.
 */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    private static final float START = 2.0f;

    @ModifyArgs(
        method = "setupFog",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
        )
    )
    private static void kuruma$fog(Args args) {
        FogValue fog = RuntimeBridge.override(OverrideSlots.FOG);
        if (fog == null || !atmospheric()) {
            return;
        }
        int argb = fog.color();
        Vector4f color = args.get(2);
        color.set((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f,
            (argb >>> 24) / 255.0f);
        args.set(3, START);
        args.set(4, fog.distance());
        args.set(5, Float.MAX_VALUE);
        args.set(6, Float.MAX_VALUE);
    }

    private static boolean atmospheric() {
        Camera camera = Minecraft.getInstance().gameRenderer.getMainCamera();
        if (camera.getFluidInCamera() != FogType.NONE) {
            return false;
        }
        return !(camera.entity() instanceof LivingEntity living)
            || !living.hasEffect(MobEffects.BLINDNESS) && !living.hasEffect(MobEffects.DARKNESS);
    }
}
