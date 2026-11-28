package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class fg extends dc {
   private static final cP a;
   private final eJ x;
   private final Runnable y;
   private final Runnable z;

   public fg(aK var1, String var2, String var3, String var4, Color var5, Runnable var6, Runnable var7) {
      super();
      this.compiled$init$5e8b4ef7$690(var1, var2, var3, var4, var5, var6, var7);
   }

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fg.class, 639);
      compiled$clinit$5e8b4ef7();
   }
}
