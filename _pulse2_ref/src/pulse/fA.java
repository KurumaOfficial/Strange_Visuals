package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class fA extends fz {
   private final qH z;
   private final Z A;
   private float B;
   private final eJ C;
   private final fA.a D;

   public fA(qH var1) {
      super(var1);
      this.compiled$init$5e8b4ed1$763(var1);
   }

   @Override
   public native boolean b(float var1, float var2);

   private native String b();

   private native float d();

   @Override
   public native void c();

   private native float j();

   static {
      NativeMethodLookup.lookup(fA.class, 714);
   }

   private class a extends df {
      private boolean b;

      a() {
         Objects.requireNonNull(fA.this);
         super();
         this.compiled$init$68f2e34e$762(fA.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean b_(float var1, float var2, int var3);

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void a(float var1);

      static {
         NativeMethodLookup.lookup(fA.a.class, 713);
      }
   }
}
