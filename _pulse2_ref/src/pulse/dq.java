package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class dq extends dt {
   private static final Color[] a;
   private static final int x = 6;
   private static final float y = 10.0F;
   private static final float z = 2.0F;
   private df A;
   private Supplier<Color> B;
   private Consumer<Color> C;

   public dq() {
      this.compiled$init$5e8b4ec3$477();
   }

   @Override
   public native df d();

   public native df b();

   public native void a(df var1, Supplier<Color> var2, Consumer<Color> var3);

   @Override
   public native void c();

   @Override
   public native void c(float var1, float var2);

   static {
      NativeMethodLookup.lookup(dq.class, 430);
      compiled$clinit$5e8b4ec3();
   }

   private class a extends df {
      private final Color b;

      a(Color var2) {
         Objects.requireNonNull(dq.this);
         super(10.0F, 10.0F);
         this.compiled$init$68f2aec0$476(dq.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(dq.a.class, 429);
      }
   }
}
