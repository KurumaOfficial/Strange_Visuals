package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class jL extends jK {
   private static final float l = 4.0F;
   private static final float m = 10.0F;
   private static final float n = 6.0F;
   private static final float o = 1.0F;
   private static final float p = 4.0F;
   private static final float q = 12.0F;
   private static final int r = 14;
   private static final int s = 13;
   private final String t;
   private boolean u;
   private final Z v;

   public jL(String var1, boolean var2) {
      this.compiled$init$5e8b4f58$1255(var1, var2);
   }

   public native String n();

   public native boolean o();

   public native void a(boolean var1);

   private native String p();

   @Override
   public native float a();

   @Override
   public native float b();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7);

   private static native Color a(Color var0, Color var1, float var2);

   static {
      NativeMethodLookup.lookup(jL.class, 1171);
   }
}
