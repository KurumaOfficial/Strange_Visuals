package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Map;

final class dV extends da {
   private static final float a = 128.0F;
   private static final float x = 5.0F;
   private static final float y = 4.0F;
   private static final float z = 32.0F;
   private static final float A = 6.0F;
   private static final int B = 8;
   private static final Map<String, String> C;
   private static int D;
   private final dD E;
   private final boolean F;
   private final nk G;
   private final String H;
   private final eJ I;
   private final eJ J;
   private final eJ K;
   private final eH L;
   private final ek M;
   private long N;

   private dV(dD var1, boolean var2, nk var3, String var4) {
      super();
      this.compiled$init$5e8b4ea8$527(var1, var2, var3, var4);
   }

   static native df a(dD var0, boolean var1);

   private static native String a(nk var0);

   static native String a(String var0);

   private static native String b(String var0);

   private static native nl a();

   private native nk a(nl var1);

   private native void b();

   private native Color d();

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(dV.class, 481);
      compiled$clinit$5e8b4ea8();
   }
}
