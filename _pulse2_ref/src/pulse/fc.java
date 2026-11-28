package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class fc extends da {
   private final Z a;
   private boolean x;
   private Runnable y;

   public fc() {
      super();
      this.compiled$init$5e8b4ef3$668();
   }

   private native da a(String var1);

   public native fc a(Runnable var1);

   public native boolean a();

   public native void b();

   public native void d();

   public native void e();

   public native float g();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fc.class, 617);
   }

   private static class a extends dc {
      private static final cP a;
      private static final cP x;
      private final BooleanSupplier y;
      private final Consumer<Boolean> z;
      private final eJ A;
      private final Z B;
      private Boolean C;

      a(String var1, String var2, BooleanSupplier var3, Consumer<Boolean> var4) {
         super();
         this.compiled$init$68f362f0$667(var1, var2, var3, var4);
      }

      private native float a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fc.a.class, 616);
         compiled$clinit$68f362f0();
      }

      private class a extends df {
         a() {
            Objects.requireNonNull(a.this);
            super(cJ.eg, cJ.eg);
         }

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         static {
            NativeMethodLookup.lookup(fc.a.a.class, 615);
         }
      }
   }
}
