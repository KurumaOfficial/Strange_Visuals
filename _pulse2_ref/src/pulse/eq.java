package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class eq extends dc {
   public static final cP a;
   public static final cP x;
   public static final cP y;
   private static final float z = 6.0F;
   private static final float A = 8.0F;
   private final ej B;
   private final eJ C;
   private final eq.a D;
   private final dc E;
   private final eH F;
   private final eJ G;
   private final dc H;
   private dL I;
   private boolean J;
   private BooleanSupplier K;
   private Consumer<Integer> L;
   private final Z M;
   private Boolean N;

   public eq(float var1, float var2, ej.a var3) {
      super();
      this.compiled$init$5e8b4ee2$577(var1, var2, var3);
   }

   public native eq a(dL var1);

   public native dL a();

   public native ej b();

   public native eq a(boolean var1);

   public native eq e(boolean var1);

   public native eq a(String var1, String var2, Color var3);

   public native eq a(Color var1);

   public native eq c(df var1);

   public native eq b(BooleanSupplier var1);

   public native boolean d();

   public native eq a(Consumer<Integer> var1);

   public static native eI a(String var0, Runnable var1);

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eq.class, 530);
      compiled$clinit$5e8b4ee2();
   }

   private static class a extends df {
      private Color a;

      a() {
         super(3.0F, 3.0F);
         this.compiled$init$68f3231f$576();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eq.a.class, 529);
      }
   }
}
