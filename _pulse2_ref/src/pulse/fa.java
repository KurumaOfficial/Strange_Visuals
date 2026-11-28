package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.resources.Identifier;

public class fa extends da {
   private final Z a;
   private boolean x;
   private final da y;
   private final fa.c z;
   private final dc A;
   private final eJ B;
   private final eT C;
   private final fa.a D;
   private final fa.a E;
   private final fa.a F;
   private final da G;
   private final eJ H;
   private final de I;
   private final eU J;
   private final fa.a K;
   private final fa.a L;
   private final fa.a M;
   private boolean N;
   private aI O;
   private df P;
   private Consumer<aI> Q;
   private Consumer<aI> R;
   private Consumer<aI> S;
   private BiConsumer<aI, String> T;

   public fa() {
      super();
      this.compiled$init$5e8b4ef1$658();
   }

   public native fa a(Consumer<aI> var1);

   public native fa b(Consumer<aI> var1);

   public native fa c(Consumer<aI> var1);

   public native fa a(BiConsumer<aI, String> var1);

   public native boolean a();

   public native boolean b();

   public native aI d();

   public native df e();

   public native void a(aI var1, df var2);

   public native void g();

   public native float h();

   private native void k();

   private native void l();

   private native void m();

   private native void n();

   private native void F();

   private native void G();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(fa.class, 607);
   }

   private class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;

      a(String var2, String var3, Runnable var4) {
         Objects.requireNonNull(fa.this);
         super();
         this.compiled$init$68f35b6e$654(fa.this, var2, var3, var4);
      }

      native void a(String var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fa.a.class, 603);
         compiled$clinit$68f35b6e();
      }
   }

   private class b extends dc {
      b() {
         Objects.requireNonNull(fa.this);
         super();
         this.compiled$init$68f35b6f$655(fa.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fa.b.class, 604);
      }
   }

   private static class c extends df {
      private final Z a;
      private Identifier b;
      private String c;
      private boolean d;

      c() {
         super(cJ.bm, cJ.bm);
         this.compiled$init$68f35b70$656();
      }

      native void a(String var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fa.c.class, 605);
      }
   }

   private class d extends dc {
      private final String a;
      private final eJ x;

      d(String var2) {
         Objects.requireNonNull(fa.this);
         super();
         this.compiled$init$68f35b71$657(fa.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fa.d.class, 606);
      }
   }
}
