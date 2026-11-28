package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;
import java.util.function.Consumer;

public class fr extends fz {
   private static final cP z;
   private static final float A = 0.35F;
   private static final double B = 0.35;
   private final qA C;
   private final fr.b D;
   private final Z E;
   private final Z F;
   private Consumer<fr> G;
   private boolean H;

   public fr(qA var1) {
      super(var1);
      this.compiled$init$5e8b4f02$741(var1);
   }

   public native qA b();

   public native fr a(Consumer<fr> var1);

   public native void a(boolean var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native float j();

   public native df d();

   static {
      NativeMethodLookup.lookup(fr.class, 692);
      compiled$clinit$5e8b4f02();
   }

   private static class a extends df {
      private final qL a;
      private final Z b;
      private Boolean c;

      a(qL var1) {
         super(cJ.db / 2.0F, cJ.da);
         this.compiled$init$68f39b3f$739(var1);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fr.a.class, 690);
      }
   }

   private class b extends df {
      b() {
         Objects.requireNonNull(fr.this);
         super(cJ.cZ, cJ.da);
         this.compiled$init$68f39b40$740(fr.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native Color a(float var1);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fr.b.class, 691);
      }
   }
}
