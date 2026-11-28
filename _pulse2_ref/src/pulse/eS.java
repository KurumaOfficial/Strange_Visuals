package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class eS extends dc {
   private static final cP a;
   private final eJ x;
   private final Z y;
   private Boolean z;
   private boolean A;
   private Runnable B;

   public eS(String var1) {
      super();
      this.compiled$init$5e8b4ec4$637(var1);
   }

   public native eS a(boolean var1);

   public native boolean a();

   public native eS a(Runnable var1);

   public native String b();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eS.class, 588);
      compiled$clinit$5e8b4ec4();
   }
}
