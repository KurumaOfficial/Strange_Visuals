package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public final class ni {
   private static oq a;
   private static boolean b;
   private static int c;

   private ni() {
   }

   public static native void a(PoseStack var0);

   public static native void a();

   public static native void a(PoseStack var0, nk var1, float var2, float var3, float var4, int var5, Color var6);

   public static native void a(nk var0, float var1, float var2, float var3, int var4, Color var5);

   private static native int a(int var0, int var1);

   private static native int b(int var0, int var1);

   static native int a(int var0, Color var1);

   public static native void a(float var0, float var1, float var2, float var3, Color var4);

   public static native void a(float var0, float var1, float var2, float var3, int var4);

   private static native int b();

   static {
      NativeMethodLookup.lookup(ni.class, 1409);
   }
}
