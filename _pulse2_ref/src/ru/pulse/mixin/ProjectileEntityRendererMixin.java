package ru.pulse.mixin;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mt;
import ru.pulse.mixin.accessor.PersistentProjectileEntityInvoker;

@Mixin({ArrowRenderer.class})
public class ProjectileEntityRendererMixin {
   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/projectile/arrow/AbstractArrow;Lnet/minecraft/client/renderer/entity/state/ArrowRenderState;F)V"},
      at = {@At("TAIL")}
   )
   private void pulse$applyArrowNametag(AbstractArrow var1, ArrowRenderState var2, float var3, CallbackInfo var4) {
      mt var5 = kC.D;
      if (var5.l() && ((PersistentProjectileEntityInvoker)var1).pulse$isInGround() && var1.hasCustomName()) {
         var2.nameTag = var1.getCustomName();
         var2.nameTagAttachment = new Vec3(0.0, var1.getBbHeight() - 0.5, 0.0);
      }
   }
}
