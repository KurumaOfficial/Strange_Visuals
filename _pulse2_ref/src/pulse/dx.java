package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public class dx extends da {
   private final dl a;
   private final ej x;
   private final eJ y;
   private final dx.a z;
   private final er A;
   private final dx.c B;
   private final dx.c C;
   private final dx.c D;
   private final dx.b E;
   private final dx.b F;
   private final dx.b G;
   private final dx.b H;
   private final eJ I;
   private final eJ J;
   private final ek K;
   private final ek L;
   private dL M;
   private dG N;

   public dx(dl var1) {
      super();
      this.compiled$init$5e8b4eca$488(var1);
   }

   public native void a(dG var1, dL var2);

   private native void b();

   private native void d();

   @Override
   public native void c();

   static {
      NativeMethodLookup.lookup(dx.class, 441);
   }

   private static class a extends df {
      private Color a;

      a() {
         super(3.0F, 3.0F);
         this.compiled$init$68f2c907$485();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(dx.a.class, 438);
      }
   }

   private class b extends dc {
      private final eJ a;
      private final eJ x;

      b(String var2, boolean var3) {
         Objects.requireNonNull(dx.this);
         super();
         this.compiled$init$68f2c908$486(dx.this, var2, var3);
      }

      native dx.b a(String var1);

      native dx.b b(String var1);

      static {
         NativeMethodLookup.lookup(dx.b.class, 439);
      }
   }

   private class c extends da {
      private final cP a;
      private final eH x;
      private final eJ y;
      private final BooleanSupplier z;
      private final Runnable A;
      private final Z B;
      private Boolean C;
      private boolean D;

      c(String var2, String var3, BooleanSupplier var4, Runnable var5) {
         Objects.requireNonNull(dx.this);
         super();
         this.compiled$init$68f2c909$487(dx.this, var2, var3, var4, var5);
      }

      native void a(boolean var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(dx.c.class, 440);
      }
   }
}
