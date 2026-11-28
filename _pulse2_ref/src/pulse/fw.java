package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public class fw extends dc implements fv.a {
   private static final long a = 150L;
   private static final cP x;
   private static final cP y;
   private static final cP z;
   private final IntSupplier A;
   private final IntConsumer B;
   private final eJ C;
   private final eJ D;
   private final Z E;
   private Boolean F;
   private boolean G;
   private long H;
   private final kc.a I;

   public fw(String var1, IntSupplier var2, IntConsumer var3) {
      super();
      this.compiled$init$5e8b4f07$753(var1, var2, var3);
   }

   public native boolean a();

   private native boolean b();

   private native String d();

   private native float e();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a(int var1);

   private native void b(int var1);

   static {
      NativeMethodLookup.lookup(fw.class, 704);
      compiled$clinit$5e8b4f07();
   }

   private class a extends dc {
      a() {
         Objects.requireNonNull(fw.this);
         super();
         this.compiled$init$68f3ae04$752(fw.this);
      }

      @Override
      public native void c();

      @Override
      public native void c(float var1, float var2);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fw.a.class, 703);
      }
   }
}
