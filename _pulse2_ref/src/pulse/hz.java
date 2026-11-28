package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;

public final class hz {
   private static boolean a;
   private static InteractionHand b;
   private static boolean c;
   private static boolean d;
   private static long e;
   private static long f;
   private static long g;
   private static long h;
   private static InteractionHand i;

   private hz() {
   }

   public static native void a();

   public static native long b();

   public static native void a(InteractionHand var0);

   public static native long c();

   public static native InteractionHand d();

   public static native long e();

   public static native void a(Minecraft var0);

   public static native void f();

   public static native void g();

   public static native void b(InteractionHand var0);

   public static native boolean h();

   public static native boolean i();

   public static native InteractionHand j();

   public static native long k();

   public static native InteractionHand l();

   public static native InteractionHand m();

   public static native boolean n();

   public static native void o();

   private static native boolean b(Minecraft var0);

   private static native boolean p();

   static {
      NativeMethodLookup.lookup(hz.class, 959);
      compiled$clinit$5e8b4f48();
   }
}
