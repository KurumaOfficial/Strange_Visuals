package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.util.Deque;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class pv {
   private static final int b = 8;
   public static final RenderPipeline a;
   private static final oS c;
   private static final oN d;
   private static volatile float e;
   private static volatile float f;
   private static volatile float g;
   private static volatile float h;
   private static final Deque<pv.a> i;
   private static volatile int j;

   private pv() {
   }

   private static native int e();

   public static native void a(float var0, float var1, float var2, float var3);

   public static synchronized native void a(Vec3 var0, float var1);

   public static synchronized native void a();

   public static synchronized native boolean b();

   public static native boolean c();

   public static native void d();

   private static native void a(
      Std140Builder var0, Matrix4f var1, Matrix4f var2, float var3, float var4, float var5, float var6, pv.a[] var7, long var8, Vec3 var10
   );

   static {
      NativeMethodLookup.lookup(pv.class, 1551);
      compiled$clinit$5e8b503c();
   }

   private static final class a {
      final Vec3 a;
      final long b;
      final float c;

      a(Vec3 var1, long var2, float var4) {
         this.compiled$init$68f835f9$1653(var1, var2, var4);
      }

      static {
         NativeMethodLookup.lookup(pv.a.class, 1550);
      }
   }
}
