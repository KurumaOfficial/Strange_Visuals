package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class eW extends df {
   private static final double a = 0.2;
   private final Z b;
   private boolean c;
   private Boolean d;
   private Runnable e;

   public eW() {
      super(cJ.L, cJ.M);
      this.compiled$init$5e8b4ec8$642();
   }

   public native eW a(boolean var1);

   public native boolean a();

   public native eW a(Runnable var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private static native Color a(Color var0, Color var1, float var2);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eW.class, 593);
   }
}
