package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Objects;
import java.util.function.Consumer;

public class fl extends da {
   private static final SimpleDateFormat a;
   private static final cP x;
   private final de y;
   private final eU z;
   private final fl.c[] A;
   private final eH B;
   private final eJ C;
   private final eJ D;
   private final eH E;
   private final eJ F;
   private final eI G;
   private final dc H;
   private final fl.a I;
   private final fl.f J;
   private aR K;
   private Consumer<aR> L;
   private Consumer<aR> M;
   private boolean N;
   private fl.c O;
   private static final int P = 30000000;

   public fl() {
      super();
      this.compiled$init$5e8b4efc$722();
   }

   public native df a();

   private native boolean i();

   public native void a(Consumer<aR> var1);

   public native void b(Consumer<aR> var1);

   private native void j();

   public native void a(aR var1);

   public native boolean b();

   private native void a(fl.c var1);

   @Override
   public native void c();

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   private static native Boolean a(Z var0, Boolean var1, boolean var2);

   private static native Color a(Z var0, Boolean var1, float var2);

   static {
      NativeMethodLookup.lookup(fl.class, 673);
      compiled$clinit$5e8b4efc();
   }

   private class a extends df {
      a() {
         Objects.requireNonNull(fl.this);
         super(cJ.ca, cJ.ca);
         this.compiled$init$68f384b9$714(fl.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fl.a.class, 665);
      }
   }

   private class b extends dc {
      b() {
         Objects.requireNonNull(fl.this);
         super();
         this.compiled$init$68f384ba$715(fl.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fl.b.class, 666);
      }
   }

   private class c extends dc {
      private final int x;
      private final Z y;
      private Boolean z;
      private final fl.d A;
      private String B;

      c(int var2) {
         Objects.requireNonNull(fl.this);
         super();
         this.compiled$init$68f384bb$716(fl.this, var2);
      }

      private native int b();

      private native void a(int var1);

      native void a(char var1);

      @Override
      native void a();

      private native void d();

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fl.c.class, 667);
      }
   }

   private static class d extends df {
      private static final float a = 1.2F;
      private String b;
      private boolean c;
      private Color d;

      d() {
         this.compiled$init$68f384bc$717();
      }

      native void a(String var1, boolean var2, Color var3);

      private static native ou a();

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fl.d.class, 668);
      }
   }

   private class e extends df {
      private final aR.a b;
      private final Z c;
      private Boolean d;

      e(aR.a var2) {
         Objects.requireNonNull(fl.this);
         super(cJ.ca, cJ.ca);
         this.compiled$init$68f384bd$718(fl.this, var2);
      }

      private native boolean a();

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native Color a(Color var1, Color var2, float var3);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fl.e.class, 669);
      }
   }

   private class f extends da {
      private final Z x;
      private Boolean y;

      private f() {
         Objects.requireNonNull(fl.this);
         super();
         this.compiled$init$68f384be$719(fl.this);
      }

      @Override
      native void a();

      @Override
      protected native void b(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fl.f.class, 670);
      }
   }

   private class g extends dc {
      private final Z x;
      private Boolean y;

      private g() {
         Objects.requireNonNull(fl.this);
         super();
         this.compiled$init$68f384bf$720(fl.this);
      }

      @Override
      public native void c();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fl.g.class, 671);
      }
   }

   private class h extends df {
      private final Color b;
      private final Z c;
      private Boolean d;

      h(Color var2) {
         Objects.requireNonNull(fl.this);
         super(cJ.ca, cJ.ca);
         this.compiled$init$68f384c0$721(fl.this, var2);
      }

      private native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native Color a(Color var1, Color var2, float var3);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fl.h.class, 672);
      }
   }
}
