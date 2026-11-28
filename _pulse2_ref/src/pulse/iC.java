package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import meteordevelopment.orbit.EventHandler;

@io
public class iC extends in implements jY {
   private static final float d = 5.0F;
   public static final float a = 6.0F;
   public static final float b = 4.0F;
   private static final float g = 8.0F;
   private static final int h = 16;
   private static final float i = 4.0F;
   private static final float j = 0.5F;
   public static final float c = 2.0F;
   private static final int k = 14;
   private static final int l = 13;
   private static final long m = 1000L;
   private long n;
   private Object o;
   private boolean p;
   private int q;
   private String r;
   private String s;
   private final Comparator<aR> t;

   public iC() {
      this.compiled$init$5e8b4f30$1156();
   }

   private static native float b(float var0);

   @EventHandler
   public native void a(ch var1);

   @EventHandler(
      priority = -100
   )
   public native void a(cl var1);

   private native void d();

   private native double a(aR var1);

   private native boolean a(aR var1, int var2, String var3, String var4);

   private native void a(PoseStack var1, ob var2, aR var3, float var4, boolean var5, int var6, String var7, String var8);

   public static native float a(String var0, List<String> var1, float var2);

   public static native float a(float var0);

   public static native void a(
      PoseStack var0, ob var1, float var2, float var3, String var4, String var5, List<String> var6, Color var7, boolean var8, float var9, float var10
   );

   private native String b(aR var1);

   private native String a(double var1);

   static {
      NativeMethodLookup.lookup(iC.class, 1069);
   }
}
