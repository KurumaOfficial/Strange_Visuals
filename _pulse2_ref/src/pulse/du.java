package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;

public class du extends dt {
   private static final cP a;
   private static final cP x;
   private final dl y;
   private dG z;
   private dD A;
   private float B;
   private float C;

   public du(dl var1) {
      this.compiled$init$5e8b4ec7$482(var1);
   }

   public native void a(dG var1, dD var2, float var3, float var4);

   public native float b();

   public native float m();

   public native boolean n();

   private native void F();

   private native void G();

   private native void H();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(du.class, 435);
      compiled$clinit$5e8b4ec7();
   }

   private class a extends dc {
      private final eJ x;
      private final Color y;
      private final Runnable z;

      a(String var2, Color var3, Runnable var4) {
         Objects.requireNonNull(du.this);
         super();
         this.compiled$init$68f2bdc4$481(du.this, var2, var3, var4);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(du.a.class, 434);
      }
   }
}
