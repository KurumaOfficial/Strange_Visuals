package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.FogValue;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.render.AtmosphericFogBlend;
import java.lang.ref.WeakReference;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/**
 * Replaces atmospheric fog with the overriding distance and colour.
 *
 * <p>The values {@code setupFog} writes into the fog buffer are rewritten just before they are
 * stored. Style 1 uses its fixed start and replaces the render-distance fog. Style 4 blends its
 * spherical fog with the existing limits. Style 6 recolours the fog and keeps, sets or removes its
 * distances (ADR-0124). Fog in fluids and under blindness or darkness stays vanilla.
 */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @Unique
    private final AtmosphericFogBlend kuruma$blend = new AtmosphericFogBlend();
    @Unique
    private WeakReference<ClientLevel> kuruma$level = new WeakReference<>(null);

    @ModifyArgs(
        method = "setupFog",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
        )
    )
    private void kuruma$fog(Args args) {
        FogValue fog = RuntimeBridge.override(OverrideSlots.FOG);
        if (fog == null && !kuruma$blend.active()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level != kuruma$level.get()) {
            kuruma$blend.reset();
            kuruma$level = new WeakReference<>(minecraft.level);
        }
        if (!atmospheric(minecraft.gameRenderer.getMainCamera())) {
            kuruma$blend.reset();
            return;
        }
        Vector4f color = args.get(2);
        if (fog == null || fog.style4()) {
            if (kuruma$blend.apply(fog, System.nanoTime(), color, args.get(3), args.get(4), args.get(5), args.get(6))) {
                args.set(3, kuruma$blend.start());
                args.set(4, kuruma$blend.end());
            }
            return;
        }
        kuruma$blend.reset();
        if (fog.style6() != FogValue.Style6.NONE) {
            style6(fog, color, args);
            return;
        }
        int argb = fog.color();
        color.set((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f,
            (argb >>> 24) / 255.0f);
        args.set(3, fog.start());
        args.set(4, fog.distance());
        args.set(5, Float.MAX_VALUE);
        args.set(6, Float.MAX_VALUE);
    }

    /**
     * The sixth style's fog: the colour unless its alpha is 0; then vanilla's distances, its own
     * range from 0 with the sky and clouds ending there (render-distance fog kept), or none.
     */
    private static void style6(FogValue fog, Vector4f color, Args args) {
        int argb = fog.color();
        if (argb >>> 24 != 0) {
            color.set((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f, 1.0f);
        }
        if (fog.style6() == FogValue.Style6.RANGE) {
            args.set(3, 0.0f);
            args.set(4, fog.distance());
            args.set(7, fog.distance());
            args.set(8, fog.distance());
        } else if (fog.style6() == FogValue.Style6.CLEAR) {
            for (int i = 3; i <= 8; i++) {
                args.set(i, Float.MAX_VALUE);
            }
        }
    }

    /** No Fluid (ADR-0128): in water or lava the fog is chosen as in the open air. */
    @org.spongepowered.asm.mixin.injection.Inject(method = "getFogType", at = @At("HEAD"), cancellable = true)
    private void kuruma$fluidFog(Camera camera,
                                 org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<FogType> callback) {
        var hidden = RuntimeBridge.override(OverrideSlots.HIDDEN_OVERLAYS);
        if (hidden != null && hidden.effects().contains(OverrideSlots.OverlayEffect.FLUID_FOG)) {
            FogType type = camera.getFluidInCamera();
            if (type == FogType.WATER || type == FogType.LAVA) {
                callback.setReturnValue(FogType.ATMOSPHERIC);
            }
        }
    }

    private static boolean atmospheric(Camera camera) {
        if (camera.getFluidInCamera() != FogType.NONE) {
            return false;
        }
        return !(camera.entity() instanceof LivingEntity living)
            || !living.hasEffect(MobEffects.BLINDNESS) && !living.hasEffect(MobEffects.DARKNESS);
    }
}
