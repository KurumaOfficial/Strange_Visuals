package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class fi extends da {
   private final Z a;
   private boolean x;
   private Runnable y;
   private final fw z;
   private final fC A;
   private final fC B;
   private final fi.a C;

   public fi() {
      super();
      this.compiled$init$5e8b4ef9$701();
   }

   private native da a(String var1);

   public native fi a(Runnable var1);

   public native boolean a();

   public native void b();

   public native void d();

   public native void e();

   public native float g();

   public native boolean h();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fi.class, 651);
   }

   private static class a extends da {
      private static final int a = 1;
      private static final int x = 15;
      private final eJ y;
      private final Z z;
      private float A;

      a() {
         super();
         this.compiled$init$68f37976$700();
      }

      private native float a();

      @Override
      public native void c();

      static {
         NativeMethodLookup.lookup(fi.a.class, 650);
      }

      private class a extends df {
         private boolean b;

         a() {
            Objects.requireNonNull(a.this);
            super();
            this.compiled$init$79faf8b3$699(a.this);
         }

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native boolean a_(float var1, float var2, int var3);

         @Override
         public native boolean b_(float var1, float var2, int var3);

         private native void a(float var1);

         static {
            NativeMethodLookup.lookup(fi.a.a.class, 649);
         }
      }
   }
}
