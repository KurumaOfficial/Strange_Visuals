package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public class dz extends dt {
   private final dl a;
   private final ej x;
   private final eJ y;
   private final dz.a z;
   private final eJ A;
   private final eJ B;
   private final ek C;
   private final ek D;
   private final ek E;
   private final ek F;
   private final ek G;
   private final ek H;
   private dL I;
   private dJ J;

   public dz(dl var1) {
      this.compiled$init$5e8b4ecc$492(var1);
   }

   public native void a(dL var1, dJ var2);

   @Override
   public native void c();

   private native void b();

   private native void m();

   private native void n();

   private native void F();

   private native void G();

   private native void H();

   static {
      NativeMethodLookup.lookup(dz.class, 446);
   }

   private static class a extends df {
      private Color a;

      a() {
         super(3.0F, 3.0F);
         this.compiled$init$68f2d089$491();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(dz.a.class, 445);
      }
   }
}
