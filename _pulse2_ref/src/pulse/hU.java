package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class hU {
   private static boolean a;
   private static boolean b;
   private static boolean c;
   private static BlockPos d;
   private static Direction e;
   private static Vec3 f;
   private static long g;
   private static long h;
   private static long i;
   private static BlockPos j;
   private static Direction k;
   private static Vec3 l;
   private static BlockState m;
   private static long n;

   private hU() {
   }

   public static native void a();

   public static native void b();

   public static native void a(BlockPos var0);

   public static native void a(BlockPos var0, Direction var1);

   public static native void a(BlockPos var0, Direction var1, Vec3 var2);

   public static native void b(BlockPos var0);

   public static native void b(BlockPos var0, Direction var1);

   public static native void b(BlockPos var0, Direction var1, Vec3 var2);

   public static native void c(BlockPos var0, Direction var1, Vec3 var2);

   public static native void c();

   public static native boolean d();

   public static native boolean e();

   public static native boolean f();

   public static native hU.a g();

   public static native hU.a a(long var0);

   public static native BlockPos h();

   public static native Direction i();

   public static native BlockState j();

   public static native long k();

   public static native boolean l();

   public static native boolean b(long var0);

   private static native BlockState c(BlockPos var0);

   private static native boolean a(BlockState var0);

   private static native void a(BlockPos var0, Direction var1, Vec3 var2, BlockState var3);

   static {
      NativeMethodLookup.lookup(hU.class, 1004);
      compiled$clinit$5e8b4f23();
   }

   public record a() {
      private final BlockPos a;
      private final Direction b;
      private final BlockState c;
      private final Vec3 d;

      public a(BlockPos var1, Direction var2, BlockState var3, Vec3 var4) {
         this.compiled$init$68f41720$1088(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native BlockPos a();

      public native Direction b();

      public native BlockState c();

      public native Vec3 d();

      static {
         NativeMethodLookup.lookup(hU.a.class, 1003);
      }
   }
}
