package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;

public final class aH {
   private static final float c = 5.0F;
   private static final float d = 9.0F;
   public static final float a = 12.0F;
   public static final float b = 6.0F;

   private aH() {
   }

   public static native float a(ou var0, String var1);

   public static native float a(ou var0);

   public static native Color a(Color var0, float var1);

   public static native Color a(Color var0, int var1);

   public static native Color a(Color var0, Color var1, float var2);

   public static native Color b(Color var0, float var1);

   public static native boolean a(double var0, double var2, float var4, float var5, float var6, float var7);

   public static native void a();

   public static native void b();

   public static native void a(boolean var0);

   public static native float a(float var0, float var1, float var2);

   public static native String b(ou var0, String var1, float var2);

   public static native List<String> c(ou var0, String var1, float var2);

   public static native float a(PoseStack var0, ob var1, ou var2, String var3, float var4, float var5, float var6, float var7, Color var8);

   public static native float a(ou var0, String var1, float var2, float var3);

   public static native void a(
      PoseStack var0, ob var1, float var2, float var3, float var4, float var5, float var6, Color var7, boolean var8, boolean var9, boolean var10, boolean var11
   );

   private static native float[] a(float var0, float var1, float var2, float var3, float var4, float var5);

   private static native float[] a(float var0, float var1, float var2, float var3, float var4, float var5, float[] var6);

   private static native float b(float var0, float var1, float var2);

   public static native void a(PoseStack var0, ob var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8, float var9);

   public static native void a(PoseStack var0, ob var1, float var2, float var3, float var4, float var5, aH.a var6, Color var7);

   public static native float c();

   public static native void a(PoseStack var0, float var1, float var2, float var3, Color var4);

   public static native float b(ou var0, String var1);

   public static native float a(PoseStack var0, ob var1, float var2, float var3, ou var4, String var5, Color var6, Color var7, float var8);

   static {
      NativeMethodLookup.lookup(aH.class, 162);
   }

   public static enum a {
      a,
      b;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(aH.a.class, 161);
         compiled$clinit$68f0b7ba();
      }
   }
}
