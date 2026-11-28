package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

class cV extends df {
   private final String a;
   private final cV.a b;
   private String c;
   private Runnable d;
   private boolean e;

   cV(String var1, String var2, cV.a var3) {
      this.compiled$init$5e8b4e89$421(var1, var2, var3);
   }

   native cV a(Runnable var1);

   native void a(String var1);

   native void a(boolean var1);

   private native float a();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(cV.class, 373);
   }

   static enum a {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(cV.a.class, 372);
         compiled$clinit$68f1d506();
      }
   }
}
