package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntSupplier;
import java.util.function.IntUnaryOperator;

public class eo extends dc {
   private static final cP a;
   private final IntSupplier x;
   private final IntConsumer y;
   private final IntFunction<String> z;
   private final IntUnaryOperator A;
   private final eo.a B;

   public eo(String var1, IntSupplier var2, IntConsumer var3, IntFunction<String> var4, IntUnaryOperator var5) {
      super();
      this.compiled$init$5e8b4ee0$574(var1, var2, var3, var4, var5);
   }

   static {
      NativeMethodLookup.lookup(eo.class, 527);
      compiled$clinit$5e8b4ee0();
   }

   private class a extends dc implements ds.a {
      private final eJ x;
      private final Z y;
      private Boolean z;
      private final kc.a A;

      a() {
         Objects.requireNonNull(eo.this);
         super();
         this.compiled$init$68f31b9d$573(eo.this);
      }

      private native boolean a();

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean a(int var1, int var2);

      @Override
      public native boolean b(int var1);

      @Override
      public native boolean a(char var1);

      @Override
      public native boolean g();

      @Override
      public native boolean d();

      static {
         NativeMethodLookup.lookup(eo.a.class, 526);
      }
   }
}
