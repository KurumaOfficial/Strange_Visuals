package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;

public final class gj {
   private static final String a = "firstperson";
   private static final String b = "dev.tr7zw.firstperson.api.FirstPersonAPI";
   private static final String c = "dev.tr7zw.firstperson.api.ActivationHandler";
   private static boolean d;
   private static boolean e;
   private static boolean f;
   private static boolean g;
   private static int h;
   private static boolean i;
   private static boolean j;
   private static gj.a k;
   private static boolean l;
   private static Method m;
   private static boolean n;
   private static boolean o;

   private gj() {
   }

   public static native boolean a();

   public static native void a(Minecraft var0);

   public static native boolean b();

   public static native boolean b(Minecraft var0);

   public static native boolean c();

   private static native void d();

   private static native boolean c(Minecraft var0);

   private static native void e();

   private static native boolean d(Minecraft var0);

   private static native boolean e(Minecraft var0);

   private static native void f();

   private static native boolean g();

   private static native void a(Minecraft var0, String var1);

   private static native boolean a(String var0);

   static {
      NativeMethodLookup.lookup(gj.class, 810);
      compiled$clinit$5e8b4f19();
   }

   private static enum a {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gj.a.class, 809);
         compiled$clinit$68f3f196();
      }
   }
}
