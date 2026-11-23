package me.mioclient.mixin;

import java.util.Map;
import java.util.SequencedMap;
import me.mioclient.MioContract0882;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Immediate.class)
public class MioType1891 implements MioContract0882 {
   @Shadow
   @Nullable
   public RenderLayer currentLayer;
   @Shadow
   @Final
   public Map pending;
   @Shadow
   @Final
   public SequencedMap layerBuffers;
   private static int protectionSeed;

   @Override
   public void mio$cleanAll() {
      if (this.currentLayer != null) {
         m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
            (BufferBuilder)this.pending.remove(this.currentLayer)
         );
         this.currentLayer = null;
      }

      for (RenderLayer var2 : ((java.util.Set<net.minecraft.client.render.RenderLayer>) (java.util.Set) (this.layerBuffers.keySet()))) {
         BufferBuilder var3 = (BufferBuilder)this.pending.remove(var2);
         m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(var3);
      }
   }

   @Unique
   private static void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(BufferBuilder var0) {
      if (var0 != null) {
         BuiltBuffer var1 = var0.endNullable();
         if (var1 != null) {
            var1.close();
         }
      }
   }
}
