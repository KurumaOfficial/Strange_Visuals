package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public class es extends dc {
   private static final cP a;
   private static final cP x;
   private final List<es.a> y;
   private int z;
   private IntConsumer A;

   public es() {
      super();
      this.compiled$init$5e8b4ee4$581();
   }

   public native es a(String var1, String var2, IntSupplier var3);

   public native es a(IntConsumer var1);

   public native int a();

   public native void a(int var1);

   public native void a(int var1, boolean var2);

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static {
      NativeMethodLookup.lookup(es.class, 534);
      compiled$clinit$5e8b4ee4();
   }

   private class a extends dc {
      private final int x;
      private final eH y;
      private final eJ z;
      private final eJ A;
      private final IntSupplier B;
      private final Z C;
      private Boolean D;

      a(int var2, String var3, String var4, IntSupplier var5) {
         Objects.requireNonNull(es.this);
         super();
         this.compiled$init$68f32aa1$580(es.this, var2, var3, var4, var5);
      }

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(es.a.class, 533);
      }
   }
}
