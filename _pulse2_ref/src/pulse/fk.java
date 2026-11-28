package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class fk extends da implements jY {
   private static final long a = 250L;
   private static final int x = 90;
   private static String y;
   private final eJ z;
   private final eT A;
   private final fk.a B;
   private final fk.a C;
   private final dc D;
   private final fk.b E;
   private final Map<String, eS> F;
   private final eO G;
   private final ex H;
   private final da I;
   private final eJ J;
   private final eT K;
   private ki L;
   private List<String> M;
   private ki N;
   private String O;
   private List<ki.a> P;
   private long Q;
   private final LongOpenHashSet R;
   private int S;
   private int T;
   private static final String U = "Сид вычисляется — обычно это занимает несколько минут. Список появится сам";

   public fk() {
      super();
      this.compiled$init$5e8b4efb$713();
   }

   private native eS a(String var1);

   public native boolean a(double var1);

   @Override
   public native void a();

   @Override
   public native void c();

   private native void e();

   private native void g();

   private static native long a(int var0, int var1);

   private static native String h();

   private static native String a(kj var0, ki var1);

   private static native String a(ki var0);

   private static native String b(int var0);

   private static native String a(String var0, kj var1);

   static native String a(int var0);

   private native String b(ki var1);

   private native String c(ki var1);

   private static native String a(ki.a var0);

   private static native void c(ki.a var0);

   private native void i();

   static {
      NativeMethodLookup.lookup(fk.class, 664);
      compiled$clinit$5e8b4efb();
   }

   private static class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;
      private boolean B;

      a(String var1, String var2, Runnable var3) {
         super();
         this.compiled$init$68f380f8$706(var1, var2, var3);
      }

      native void a(String var1);

      native void a(boolean var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fk.a.class, 657);
         compiled$clinit$68f380f8();
      }
   }

   private static class b extends da {
      private List<eS> a;
      private float x;
      private int y;

      private b() {
         super();
         this.compiled$init$68f380f9$707();
      }

      native void a(List<eS> var1);

      @Override
      public native void c();

      private native void e(float var1);

      static {
         NativeMethodLookup.lookup(fk.b.class, 658);
      }
   }

   private record c() {
      private final Color a;
      private final aR.a b;

      private c(Color var1, aR.a var2) {
         this.compiled$init$68f380fa$708(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Color a();

      public native aR.a b();

      static {
         NativeMethodLookup.lookup(fk.c.class, 659);
      }
   }

   private class d extends dc implements ex.a, ex.b {
      private static final cP x;
      private static final cP y;
      private final ki.a z;
      private final long A;
      private final eJ B;
      private final eJ C;
      private final fk.d.a D;
      private final fk.d.b E;
      private int F;

      d(ki.a var2) {
         Objects.requireNonNull(fk.this);
         super();
         this.compiled$init$68f380fb$711(fk.this, var2);
      }

      native void b();

      private native int d();

      private native String e();

      private native String g();

      @Override
      public native boolean a();

      @Override
      public native void a(float var1, float var2, float var3, float var4);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fk.d.class, 662);
         compiled$clinit$68f380fb();
      }

      private class a extends dc {
         private final eJ a;
         private Color x;

         a(fk.d var1) {
            Objects.requireNonNull(var1);
            super();
            this.compiled$init$7a1732f8$709(var1);
         }

         native void a(String var1, Color var2);

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         static {
            NativeMethodLookup.lookup(fk.d.a.class, 660);
         }
      }

      private class b extends df {
         b() {
            Objects.requireNonNull(d.this);
            super(cJ.F, cJ.F);
            this.compiled$init$7a1732f9$710(d.this);
         }

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native boolean a_(float var1, float var2, int var3);

         static {
            NativeMethodLookup.lookup(fk.d.b.class, 661);
         }
      }
   }

   private static class e extends dc {
      private e() {
         super();
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(fk.e.class, 663);
      }
   }
}
