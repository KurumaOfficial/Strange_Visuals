package ru.pulse.mixin.optimization;

import java.util.Map;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.nq;
import pulse.nw;

@Mixin({EntityRenderDispatcher.class})
public abstract class EntityRendererLookupMixin {
   @Shadow
   private Map<EntityType<?>, EntityRenderer<?, ?>> renderers;

   @Inject(
      method = {"getRenderer(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/client/renderer/entity/EntityRenderer;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$cached(Entity var1, CallbackInfoReturnable<EntityRenderer<?, ?>> var2) {
      if (nw.c && ((nq)var1).pulse$rendererMap() == this.renderers) {
         var2.setReturnValue((EntityRenderer)((nq)var1).pulse$renderer());
      }
   }

   @Inject(
      method = {"getRenderer(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/client/renderer/entity/EntityRenderer;"},
      at = {@At("RETURN")}
   )
   private void pulse$keep(Entity var1, CallbackInfoReturnable<EntityRenderer<?, ?>> var2) {
      if (!(var1 instanceof AbstractClientPlayer)) {
         if (nw.c && this.renderers.get(var1.getType()) == var2.getReturnValue()) {
            ((nq)var1).pulse$setRenderer(var2.getReturnValue(), this.renderers);
         }
      }
   }
}
