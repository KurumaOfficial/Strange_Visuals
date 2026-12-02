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
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/**
 * Replaces atmospheric fog with the overriding distance and colour.
 *
 * <p>The values {@code setupFog} writes into the fog buffer are rewritten just before they are
 * stored. Style 1 uses its fixed start and replaces the render-distance fog. Style 4 blends its
 * spherical fog with the existing limits. Style 6 recolours the fog and keeps, sets or removes its
 * distances (ADR-0124). Style 8 mixes its colour in and sets every distance from one range (ADR-0192). Vanilla still controls fluids, blindness and darkness; the one change is the lava switch of NoFluid (ADR-0401).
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
        if (fog.style8()) {
            style8(fog, color, args);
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

    /** Style 8's fog: three quarters of the way to its colour, alpha kept; every distance from its range. */
    private static void style8(FogValue fog, Vector4f color, Args args) {
        int rgb = fog.color();
        float share = 0.75f;
        color.set(color.x + ((rgb >> 16 & 0xFF) / 255.0f - color.x) * share,
            color.y + ((rgb >> 8 & 0xFF) / 255.0f - color.y) * share,
            color.z + ((rgb & 0xFF) / 255.0f - color.z) * share, color.w);
        args.set(3, fog.start());
        args.set(4, fog.distance());
        args.set(5, fog.start());
        args.set(6, fog.distance());
        args.set(7, fog.distance() * 1.6f);
        args.set(8, fog.distance() * 1.6f);
    }

    /**
     * With the camera inside lava, the fog type is the atmospheric one when the NoFluid switch for lava is on: the
     * thick lava fog (a few blocks at most) gives way to the world's own fog and colour. Water is not touched.
     */
    @Inject(method = "getFogType", at = @At("RETURN"), cancellable = true)
    private void kuruma$clearLavaFog(Camera camera, CallbackInfoReturnable<FogType> returned) {
        if (returned.getReturnValue() == FogType.LAVA && RuntimeBridge.hideVanillaOverlay(OverrideSlots.OverlayEffect.LAVA_FOG)) {
            returned.setReturnValue(FogType.ATMOSPHERIC);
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
