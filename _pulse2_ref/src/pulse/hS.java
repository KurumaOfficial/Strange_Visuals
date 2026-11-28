package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class hS {
   private static boolean a;
   private static long b;
   private static Screen c;
   private static boolean d;

   private hS() {
   }

   public static native void a(float var0);

   public static native boolean a(Screen var0);

   public static native void b(Screen var0);

   public static native void a(Minecraft var0);

   public static native void a(Minecraft var0, Screen var1);

   private static native boolean c(Screen var0);

   static {
      NativeMethodLookup.lookup(hS.class, 996);
   }
}
