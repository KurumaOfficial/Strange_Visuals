package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.awt.Color;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

final class pA {
   static final int a = 5;
   static final float[] b;
   static final float[] c;
   static final float[] d;
   static final float[] e;
   private static final Matrix4f f;
   private static final Matrix4f g;

   private pA() {
   }

   static native Vec3 a();

   static native Matrix4f a(double var0, double var2, double var4);

   static native Matrix4f b();

   static native Matrix4fc c();

   static native float a(Level var0, double var1, double var3, double var5);

   static native float a(Vec3 var0, double var1, double var3, double var5, double var7, double var9);

   static native void a(Identifier var0, float var1);

   static native float a(float var0, float var1, float var2);

   static native float b(float var0, float var1, float var2);

   static native int a(Color var0, float var1);

   static native int b(Color var0, float var1);

   private static native float[] a(float var0, float var1, float var2, float var3);

   private static native float[] a(double var0, double var2);

   static {
      NativeMethodLookup.lookup(pA.class, 1568);
      compiled$clinit$5e8b5007();
   }

   private static native float[] sphere(int var0, int var1);

   record a() {
      private final int a;
      private final int b;
      private final int c;
      private final float d;
      private final BlockState e;
      private final float f;

      a(int var1, int var2, int var3, float var4, BlockState var5, float var6) {
         this.compiled$init$68f76f04$1669(var1, var2, var3, var4, var5, var6);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native int c();

      public native float d();

      public native BlockState e();

      public native float f();

      static {
         NativeMethodLookup.lookup(pA.a.class, 1565);
      }
   }

   static final class b {
      private float[] a;
      private int b;

      b() {
         this.compiled$init$68f76f05$1670();
      }

      native void a(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13
      );

      private native void a(float var1, float var2, float var3, float var4);

      native float[] a();

      static {
         NativeMethodLookup.lookup(pA.b.class, 1566);
      }
   }

   static final class c {
      final int a;
      final List<pA.a> b;
      private float[] c;
      private final int d;
      private GpuBuffer e;

      private c(int var1, float[] var2, List<pA.a> var3) {
         this.compiled$init$68f76f06$1671(var1, var2, var3);
      }

      static native pA.c a(ClientLevel var0, double var1, double var3, double var5, int var7, int var8);

      private static native float a(ClientLevel var0, int var1, int var2, int var3, MutableBlockPos var4);

      private static native boolean a(ClientLevel var0, BlockPos var1);

      private static native float b(ClientLevel var0, BlockPos var1);

      native void a(RenderPipeline var1, Matrix4fc var2, Consumer<RenderPass> var3);

      native void a();

      static {
         NativeMethodLookup.lookup(pA.c.class, 1567);
      }
   }
}
