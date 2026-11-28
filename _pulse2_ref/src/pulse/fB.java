package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class fB extends fz {
   private static final int z = 16;
   private final qD A;
   private final de B;
   private final eU C;
   private boolean D;

   public fB(qD var1) {
      super(var1);
      this.compiled$init$5e8b4ed2$765(var1);
   }

   private native boolean a(char var1, String var2, int var3);

   private static native boolean a(char var0);

   private static native boolean b(char var0);

   private native boolean b(String var1);

   private native String b();

   private native void d();

   private native void j();

   private native void k();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   protected native void i();

   @Override
   public native boolean a();

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   static {
      NativeMethodLookup.lookup(fB.class, 717);
   }

   private class a extends dc {
      private a() {
         Objects.requireNonNull(fB.this);
         super();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fB.a.class, 716);
      }
   }
}
