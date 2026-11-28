package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class dA extends dt {
   private static final cP a;
   private static final cP x;
   private df y;

   public dA() {
      this.compiled$init$5e8b4e93$494();
   }

   public native df b();

   @Override
   public native df d();

   public native void c(df var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(dA.class, 448);
      compiled$clinit$5e8b4e93();
   }

   private class a extends dc {
      private final dO x;
      private final eJ y;
      private final Z z;
      private Boolean A;

      a(dO var2) {
         Objects.requireNonNull(dA.this);
         super();
         this.compiled$init$68f1fa90$493(dA.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(dA.a.class, 447);
      }
   }
}
