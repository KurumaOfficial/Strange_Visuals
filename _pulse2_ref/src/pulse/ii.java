package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

public final class ii {
   private static final long a = 1250000000L;
   private static final long b = 900000000L;
   private static ii.a c;
   private static ii.a d;
   private static ii.a e;
   private static ii.a f;
   private static InteractionHand g;
   private static long h;
   private static long i;
   private static long j;
   private static long k;

   private ii() {
   }

   public static native void a(InteractionHand var0, ii.b var1);

   public static native void a(InteractionHand var0, ii.b var1, BlockHitResult var2);

   public static native void b(InteractionHand var0, ii.b var1, BlockHitResult var2);

   public static native ii.a a();

   public static native InteractionHand b();

   public static native long c();

   public static native boolean a(long var0);

   public static native ii.a d();

   public static native ii.a e();

   public static native void a(ii.a var0);

   public static native ii.a f();

   public static native void a(InteractionHand var0, long var1);

   public static native void a(InteractionHand var0);

   public static native void b(InteractionHand var0);

   public static native boolean b(InteractionHand var0, long var1);

   public static native void g();

   private static native void h();

   private static native ii.a a(ii.a var0, long var1, long var3);

   private static native ii.a a(ii.a var0, ii.a var1);

   private static native void a(InteractionHand var0, ii.a var1);

   private static native void c(InteractionHand var0);

   private static native ii.a d(InteractionHand var0);

   private static native void b(InteractionHand var0, ii.a var1);

   private static native void e(InteractionHand var0);

   private static native ii.a f(InteractionHand var0);

   private static native ii.a b(ii.a var0, ii.a var1);

   private static native void c(InteractionHand var0, long var1);

   static {
      NativeMethodLookup.lookup(ii.class, 1033);
      compiled$clinit$5e8b4f56();
   }

   public record a() {
      private final InteractionHand a;
      private final ii.b b;
      private final BlockHitResult c;
      private final boolean d;
      private final long e;

      public a(InteractionHand var1, ii.b var2, BlockHitResult var3, boolean var4, long var5) {
         this.compiled$init$68f4d693$1117(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native InteractionHand a();

      public native ii.b b();

      public native BlockHitResult c();

      public native boolean d();

      public native long e();

      static {
         NativeMethodLookup.lookup(ii.a.class, 1031);
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ii.b.class, 1032);
         compiled$clinit$68f4d694();
      }
   }
}
