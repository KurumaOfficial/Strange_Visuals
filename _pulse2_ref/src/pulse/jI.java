package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.Identifier;

public class jI extends jK {
   private static final float l = 5.0F;
   private static final float m = 12.0F;
   private static final int n = 32;
   private static final float o = 8.0F;
   private static final float p = 2.0F;
   private static final float q = 4.0F;
   private static final int r = 14;
   private final Z s;
   private final Z t;
   private boolean u;
   private boolean v;
   private int w;
   private int x;
   private String y;
   private String z;

   public jI() {
      this.compiled$init$5e8b4f55$1252();
   }

   private native boolean n();

   private native boolean o();

   private native ou p();

   private native String q();

   private native void r();

   private native int s();

   private native int t();

   private native float a(String var1, String var2);

   @Override
   public native float a();

   @Override
   public native float b();

   private native void u();

   @Override
   public native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7);

   private native float a(PoseStack var1, ob var2, ou var3, float var4, float var5, String var6, String var7, float var8);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native Identifier v();

   static {
      NativeMethodLookup.lookup(jI.class, 1168);
   }
}
