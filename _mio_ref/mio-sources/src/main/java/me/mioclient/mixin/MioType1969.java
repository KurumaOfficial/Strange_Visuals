package me.mioclient.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.caffeinemc.mods.sodium.client.render.chunk.vertex.format.ChunkVertexEncoder.Vertex;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net/caffeinemc/mods/sodium/client/render/chunk/translucent_sorting/bsp_tree/InnerPartitionBSPNode", remap = false)
public class MioType1969 {
   private static int protectionSeed;

   @Inject(
      method = "interpolateAttributes(FLorg/joml/Vector3fc;Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/format/ChunkVertexEncoder$Vertex;Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/format/ChunkVertexEncoder$Vertex;Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/format/ChunkVertexEncoder$Vertex;Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/format/ChunkVertexEncoder$Vertex;Lnet/caffeinemc/mods/sodium/client/render/chunk/vertex/format/ChunkVertexEncoder$Vertex;)V",
      at = @At(value = "INVOKE_ASSIGN", target = "Lorg/joml/Vector3fc;dot(FFF)F", shift = Shift.AFTER, remap = false),
      cancellable = true,
      remap = false
   )
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      float var0,
      Vector3fc var1,
      Vertex var2,
      Vertex var3,
      Vertex var4,
      Vertex var5,
      Vertex var6,
      CallbackInfo var7,
      @Local(name = "splitPlaneEdgeDot") float var8
   ) {
      if (var8 == 0.0) {
         Vertex.copyVertexTo(var2, var4);
         Vertex.copyVertexTo(var2, var5);
         if (var6 != null) {
            Vertex.copyVertexTo(var2, var6);
         }

         var7.cancel();
      }
   }
}
