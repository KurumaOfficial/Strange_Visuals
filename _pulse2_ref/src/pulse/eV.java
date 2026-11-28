package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import java.util.function.Consumer;

public class eV extends dc {
   public static final Color[] a;
   private final Z x;
   private boolean y;
   private Consumer<Color> z;

   public eV() {
      super();
      this.compiled$init$5e8b4ec7$641();
   }

   public native eV a(Consumer<Color> var1);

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
      NativeMethodLookup.lookup(eV.class, 592);
      compiled$clinit$5e8b4ec7();
   }

   private class a extends df {
      private final Color b;
      private final Z c;
      private Boolean d;

      a(Color var2) {
         Objects.requireNonNull(eV.this);
         super(cJ.cj, cJ.cj);
         this.compiled$init$68f2bdc4$640(eV.this, var2);
      }

      private native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native Color a(Color var1, Color var2, float var3);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eV.a.class, 591);
      }
   }
}
