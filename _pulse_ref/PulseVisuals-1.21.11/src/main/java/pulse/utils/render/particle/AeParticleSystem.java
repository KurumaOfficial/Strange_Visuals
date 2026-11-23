package pulse.utils.render.particle;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import pulse.utils.render.world.ParticleLayers;

@Environment(EnvType.CLIENT)
public final class AeParticleSystem {
   private static final int a = 4000;
   private static final List<AeParticle> b = new ArrayList<>();
   private static final List<AeParticle> c = new ArrayList<>();

   private AeParticleSystem() {
   }

   public static void a(AeParticle var0) {
      if (b.size() + c.size() < 4000) {
         c.add(var0);
      }
   }

   public static void a() {
      b.clear();
      c.clear();
   }

   public static int b() {
      return b.size();
   }

   public static boolean c() {
      return b.size() + c.size() >= 4000;
   }

   public static void d() {
      if (!c.isEmpty()) {
         b.addAll(c);
         c.clear();
      }

      Iterator var0 = b.iterator();

      while (var0.hasNext()) {
         AeParticle var1 = (AeParticle)var0.next();
         var1.c();
         if (var1.h) {
            var0.remove();
         }
      }
   }

   public static void a(MatrixStack var0) {
      if (!b.isEmpty()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.gameRenderer != null) {
            Camera var2 = var1.gameRenderer.getCamera();
            if (var2 != null) {
               Vec3d var3 = var2.getCameraPos();
               double var4 = var3.x;
               double var6 = var3.y;
               double var8 = var3.z;
               float var10 = var1.getRenderTickCounter().getTickProgress(false);
               Matrix4f var11 = var0.peek().getPositionMatrix();
               Immediate var12 = var1.getBufferBuilders().getEntityVertexConsumers();
               boolean var13 = false;
               VertexConsumer var14 = var12.getBuffer(ParticleLayers.I);

               for (AeParticle var16 : b) {
                  if (var16.a() == AeParticle.Layer.a) {
                     var16.b(var14, var11, var2, var10, var4, var6, var8);
                     var13 = true;
                  }
               }

               if (var13) {
                  var12.draw(ParticleLayers.I);
               }

               boolean var19 = false;
               VertexConsumer var20 = var12.getBuffer(ParticleLayers.G);

               for (AeParticle var18 : b) {
                  if (var18.a() == AeParticle.Layer.b) {
                     var18.a(var20, var11, var2, var10, var4, var6, var8);
                     var19 = true;
                  }
               }

               if (var19) {
                  var12.draw(ParticleLayers.G);
               }
            }
         }
      }
   }
}
