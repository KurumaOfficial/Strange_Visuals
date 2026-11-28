package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.util.List;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class nA {
   public static final VertexFormat a;
   public static final VertexFormat b;
   public static final int c = 24;
   private static final int d = 9;
   private static final int e = 1048576;
   private static final List<nA.c> f;
   private static final List<nA.c> g;
   private static final ThreadLocal<nA.d> h;
   private static final List<Long> i;
   private static final List<Integer> j;
   private static int k;
   private static int l;
   private static nD.a m;

   private nA() {
   }

   public static native void a();

   public static native boolean a(VertexFormat var0);

   public static native nA.c a(Model var0, Object var1, Pose var2, int var3, int var4, int var5, TextureAtlasSprite var6, VertexFormat var7);

   public static native void b();

   public static native boolean a(nA.c var0, VertexConsumer var1);

   private static native long a(int var0);

   private static native void a(nA.c var0);

   private static native int a(float var0);

   private static native int a(nA.c var0, nA.d var1, int var2);

   static {
      NativeMethodLookup.lookup(nA.class, 1433);
      compiled$clinit$5e8b4fc9();
   }

   private static final class a {
      final float[] a;
      final int[] b;
      final float[] c;
      final float[] d;
      final int[] e;

      a(Cube var1) {
         this.compiled$init$68f68646$1523(var1);
      }

      static {
         NativeMethodLookup.lookup(nA.a.class, 1429);
      }
   }

   private static final class b {
      final ModelPart[] a;
      final int[] b;
      final int[] c;
      final boolean[] d;
      final nA.a[][] e;

      b(ModelPart var1) {
         this.compiled$init$68f68647$1524(var1);
      }

      private native void a(ModelPart var1, List<ModelPart> var2, List<Integer> var3);

      static {
         NativeMethodLookup.lookup(nA.b.class, 1430);
      }
   }

   public static final class c {
      nA.b a;
      Pose b;
      int c;
      int d;
      int e;
      TextureAtlasSprite f;
      VertexFormat g;
      int h;
      float[] i;
      byte[] j;
      int k;
      long l;

      public c() {
         this.compiled$init$68f68648$1525();
      }

      static {
         NativeMethodLookup.lookup(nA.c.class, 1431);
      }
   }

   private static final class d {
      final PoseStack a;
      final Quaternionf b;
      final Vector3f c;
      float[] d;
      long e;

      private d() {
         this.compiled$init$68f68649$1526();
      }

      static {
         NativeMethodLookup.lookup(nA.d.class, 1432);
      }
   }
}
