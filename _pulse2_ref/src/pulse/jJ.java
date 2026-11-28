package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class jJ extends jK {
   private static final float l = 4.0F;
   private static final float m = 8.0F;
   private static final int n = 16;
   private static final float o = 2.0F;
   private static final float p = 10.5F;
   private static final float q = 4.0F;
   private static final float r = 4.0F;
   private static final float s = 12.0F;
   private static final int t = 14;
   private static final int u = 14;
   private static final int v = 13;
   private final String w;
   private final String x;
   private final String y;

   public jJ(String var1, String var2, String var3) {
      this.compiled$init$5e8b4f56$1253(var1, var2, var3);
   }

   private native Color n();

   private native String o();

   private native String p();

   @Override
   public native float a();

   @Override
   public native float b();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7);

   static {
      NativeMethodLookup.lookup(jJ.class, 1169);
   }
}
