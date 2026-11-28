package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import java.util.function.IntSupplier;

public class ei extends dc {
   private static final float a = 4.0F;
   private static final float x = 4.0F;
   private final eJ y;
   private final eJ z;
   private final IntSupplier A;
   private final boolean B;
   private final Z C;
   private boolean D;
   private Color E;

   public ei(String var1, String var2, Color var3, IntSupplier var4) {
      this(var1, var2, var3, var4, false);
   }

   private ei(String var1, String var2, Color var3, IntSupplier var4, boolean var5) {
      super();
      this.compiled$init$5e8b4eda$562(var1, var2, var3, var4, var5);
   }

   public static native ei a(String var0, IntSupplier var1);

   public native ei a(Color var1);

   public native boolean a();

   @Override
   public native void c();

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(ei.class, 516);
   }

   private class a extends df {
      a() {
         Objects.requireNonNull(ei.this);
         super(7.0F, 7.0F);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ei.a.class, 515);
      }
   }
}
