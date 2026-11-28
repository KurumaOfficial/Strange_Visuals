package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public class el extends da {
   private static final cP a;
   private static final float x = 8.0F;
   private static final float y = 6.0F;
   private static final float z = 8.0F;
   private static final float A = 2.0F;
   private final eJ B;
   private final eT C;
   private final BooleanSupplier D;
   private final Runnable E;
   private final dc F;
   private final Z G;
   private Boolean H;
   private boolean I;
   private final Color J;

   public el(String var1, String var2, BooleanSupplier var3, Runnable var4) {
      this(var1, var2, var3, var4, 12, cB.t);
   }

   public el(String var1, String var2, BooleanSupplier var3, Runnable var4, int var5, Color var6) {
      super();
      this.compiled$init$5e8b4edd$569(var1, var2, var3, var4, var5, var6);
   }

   public native el a();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(el.class, 522);
      compiled$clinit$5e8b4edd();
   }

   private class a extends df {
      a() {
         Objects.requireNonNull(el.this);
         super(8.0F, 8.0F);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(el.a.class, 521);
      }
   }
}
