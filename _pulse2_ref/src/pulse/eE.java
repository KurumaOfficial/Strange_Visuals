package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class eE extends da {
   private static final cP a;
   private static final cP x;
   private final Z y;
   private boolean z;
   private qG A;
   private Object B;

   public eE() {
      super();
      this.compiled$init$5e8b4eb6$608();
   }

   public native qG a();

   public native Object b();

   public native boolean d();

   public native float e();

   public native void a(qG var1, Object var2);

   public native void g();

   private native void h();

   private native void a(int var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eE.class, 561);
      compiled$clinit$5e8b4eb6();
   }

   private class a extends dc {
      private final int x;
      private final eJ y;
      private final Z z;
      private Boolean A;

      a(String var2, int var3) {
         Objects.requireNonNull(eE.this);
         super();
         this.compiled$init$68f27df3$607(eE.this, var2, var3);
      }

      private native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eE.a.class, 560);
      }
   }
}
