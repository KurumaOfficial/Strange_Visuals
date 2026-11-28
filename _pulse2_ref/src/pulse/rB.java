package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public final class rB {
   public static final String a = "PulseTutorial";
   private static final String b = "Pulse - обучение";
   private static final int c = -61;
   private static final int d = 9;
   private static final int e = 12;
   private static final double f = 2.2;
   private static boolean g;
   private static long h;
   private static Object i;
   private static boolean j;
   private static long k;
   private static long l;
   private static boolean m;

   private rB() {
   }

   private static native Minecraft l();

   public static native boolean a();

   public static native boolean b();

   public static native boolean c();

   public static native void d();

   public static native void e();

   public static native void f();

   private static native String m();

   private static native void a(Minecraft var0);

   private static native boolean b(Minecraft var0);

   public static native Entity g();

   public static native void h();

   public static native void i();

   public static native void j();

   public static native boolean k();

   private static native void a(String... var0);

   static {
      NativeMethodLookup.lookup(rB.class, 1748);
   }
}
