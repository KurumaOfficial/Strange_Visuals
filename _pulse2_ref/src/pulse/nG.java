package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public final class nG {
   public static final double a = 6.0;
   private static final Map<Object, nG.b> b;
   private static long c;
   private static final PoseStack d;

   private nG() {
   }

   public static native boolean a(Object var0, long var1, Vec3 var3, SubmitNodeCollector var4);

   public static native double a(BlockPos var0, Vec3 var1);

   public static native void a(Object var0, Vec3 var1, SubmitNodeCollector var2, Consumer<SubmitNodeCollector> var3);

   private static native Object a(Class<?> var0, Object var1, nG.b var2, Method var3, int var4);

   private static native void a(nG.b var0, Method var1, int var2, Method var3, Object[] var4);

   private static native void a(nG.b var0, Vec3 var1, SubmitNodeCollector var2);

   private static native Object a(Method var0, Object var1, Object[] var2);

   static {
      NativeMethodLookup.lookup(nG.class, 1442);
      compiled$clinit$5e8b4fcf();
   }

   private record a() {
      private final Method a;
      private final Object[] b;
      private final Method c;
      private final Object[] d;
      private final Pose e;

      private a(Method var1, Object[] var2, Method var3, Object[] var4, Pose var5) {
         this.compiled$init$68f69ccc$1535(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Method a();

      public native Object[] b();

      public native Method c();

      public native Object[] d();

      public native Pose e();

      static {
         NativeMethodLookup.lookup(nG.a.class, 1440);
      }
   }

   private static final class b {
      final List<nG.a> a;
      final double b;
      final double c;
      final double d;
      boolean e;

      b(Vec3 var1) {
         this.compiled$init$68f69ccd$1536(var1);
      }

      static {
         NativeMethodLookup.lookup(nG.b.class, 1441);
      }
   }
}
