package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.kC;
import pulse.nw;

@Mixin({EntityRenderDispatcher.class})
public class EntityRenderDispatcherMixin {
   @ModifyReturnValue(
      method = {"shouldRender(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/culling/Frustum;DDDF)Z"},
      at = {@At("RETURN")}
   )
   private <E extends Entity> boolean pulse$shouldRender(boolean var1, E var2, Frustum var3, double var4, double var6, double var8, float var10) {
      return var1 && (nw.z || !kC.A.a(var2) && !kC.aC.a(var2));
   }
}
