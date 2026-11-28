package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.InteractionHand;

public final class hu {
   private static boolean a;
   private static boolean b;
   private static boolean c;
   private static boolean d;
   private static boolean e;
   private static long f;
   private static long g;
   private static int h;
   private static int i;

   private hu() {
   }

   public static native void a();

   public static native void a(InteractionHand var0);

   public static native void a(long var0, int var2);

   public static native void a(InteractionHand var0, long var1, int var3);

   public static native void b();

   public static native void b(InteractionHand var0);

   public static native boolean c();

   public static native boolean c(InteractionHand var0);

   public static native void a(boolean var0);

   public static native boolean d();

   public static native long e();

   public static native long d(InteractionHand var0);

   public static native int f();

   public static native int e(InteractionHand var0);

   public static native void g();

   public static native void f(InteractionHand var0);

   static {
      NativeMethodLookup.lookup(hu.class, 949);
      compiled$clinit$5e8b4f43();
   }
}
