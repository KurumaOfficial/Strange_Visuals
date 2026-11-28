package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.IntUnaryOperator;

public class em extends dc {
   private static final cP a;
   private final dM.a x;
   private final IntUnaryOperator y;

   public em(String var1, dM.a var2, IntUnaryOperator var3) {
      super();
      this.compiled$init$5e8b4ede$571(var1, var2, var3);
   }

   static {
      NativeMethodLookup.lookup(em.class, 524);
      compiled$clinit$5e8b4ede();
   }

   private class a extends dc implements ds.a {
      private final eJ x;
      private int y;

      a() {
         Objects.requireNonNull(em.this);
         super();
         this.compiled$init$68f3141b$570(em.this);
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
      public native void b(int var1, int var2, int var3);

      @Override
      public native boolean b(int var1);

      private native void b(int var1, int var2);

      @Override
      public native boolean a(char var1);

      @Override
      public native boolean g();

      @Override
      public native boolean f();

      @Override
      public native boolean d();

      static {
         NativeMethodLookup.lookup(em.a.class, 523);
      }
   }
}
