package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class fC extends dc {
   private static final cP a;
   private static final cP x;
   private final BooleanSupplier y;
   private final Consumer<Boolean> z;
   private final eJ A;
   private final Z B;
   private Boolean C;

   public fC(String var1, BooleanSupplier var2, Consumer<Boolean> var3) {
      super();
      this.compiled$init$5e8b4ed3$767(var1, var2, var3);
   }

   private native float a();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fC.class, 719);
      compiled$clinit$5e8b4ed3();
   }

   private class a extends df {
      a() {
         Objects.requireNonNull(fC.this);
         super(cJ.eg, cJ.eg);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fC.a.class, 718);
      }
   }
}
