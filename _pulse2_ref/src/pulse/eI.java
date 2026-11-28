package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class eI extends dc {
   public static final cP x;
   private final eH a;
   private final float y;
   private cP z;
   private cP A;
   private cP B;
   private final Z C;
   private Boolean D;
   private boolean E;
   private Runnable F;

   public eI(String var1, float var2, float var3, int var4) {
      super();
      this.compiled$init$5e8b4eba$614(var1, var2, var3, var4);
   }

   public eI(df var1, float var2, float var3) {
      super();
      this.compiled$init$5e8b4eba$615(var1, var2, var3);
   }

   public native eI a(cP var1);

   public native eI b(cP var1);

   public native eI c(cP var1);

   public native eI a(boolean var1);

   public native boolean a();

   public native eI a(Runnable var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eI.class, 567);
      compiled$clinit$5e8b4eba();
   }
}
