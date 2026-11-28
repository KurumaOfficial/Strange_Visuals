package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;

public final class dY {
   private static final String b = "open_key";
   private static final int c = 1450;
   private static final int d = 225;
   private static final int e = 43;
   private static boolean f;
   private static int g;
   private static int h;
   private static int i;
   public static final dM.a a;

   private dY() {
   }

   private static native void e();

   public static native void a(int var0, int var1);

   public static native void a();

   public static native boolean b();

   public static native String[] c();

   public static native String d();

   private static native String d(int var0);

   public static native boolean a(int var0);

   public static native boolean b(int var0);

   private static native boolean e(int var0);

   private static native boolean f(int var0);

   private static native boolean g(int var0);

   private static native boolean a(long var0, int var2);

   public static native boolean a(Minecraft var0, int var1, int var2);

   private static native void a(KeyBindsScreen var0);

   public static native void c(int var0);

   static {
      NativeMethodLookup.lookup(dY.class, 487);
      compiled$clinit$5e8b4eab();
   }
}
