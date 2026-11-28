package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class eP extends da {
   private static final String a = "Поиск";
   private static final String x = "Начните искать в поле \"Поиск\"";
   private final de y;
   private final eU z;
   private final eP.c A;
   private final da B;
   private final eJ C;
   private eP.d D;
   private final Z E;
   private final Z F;
   private float G;
   private float H;
   private boolean I;
   private Consumer<kA> J;
   private Consumer<kA> K;
   private Consumer<kz> L;

   public eP() {
      super();
      this.compiled$init$5e8b4ec1$630();
   }

   public native eP a(Consumer<kA> var1);

   public native eP b(Consumer<kA> var1);

   public native eP c(Consumer<kz> var1);

   @Override
   public native void a();

   public native void a(eP.d var1);

   public native void b();

   public native float d();

   private native float e();

   private native void g();

   private native eQ h();

   private native String i();

   private native String j();

   private native void a(kA var1);

   private native void b(kA var1);

   private native void a(kz var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   @Override
   public native void c(float var1, float var2);

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   private native float k();

   static {
      NativeMethodLookup.lookup(eP.class, 582);
   }

   private static class a extends dc {
      a() {
         super();
         this.compiled$init$68f2a73e$627();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eP.a.class, 579);
      }
   }

   private static class b extends dc {
      private b() {
         super();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eP.b.class, 580);
      }
   }

   private class c extends da {
      private c() {
         Objects.requireNonNull(eP.this);
         super();
      }

      private native float a();

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eP.c.class, 581);
      }
   }

   public interface d {
      String a();

      String b();

      List<df> a(String var1, Runnable var2);

      String a(String var1);

      void b(String var1);
   }
}
