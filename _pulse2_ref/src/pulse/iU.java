package pulse;

import aethereal.NativeMethodLookup;
import com.wmedia.MediaInfo;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;

@io(
   a = true
)
public class iU extends in {
   private static final int b = 1000;
   private static final long c = 400L;
   private static final long d = 16L;
   public static final int a = 32;
   private final iX e;
   private final iV f;
   private static final AtomicBoolean g;
   private static final AtomicBoolean h;
   private static Thread i;
   private static Thread j;
   private static final ExecutorService k;
   private static final AtomicReference<iU.a> l;
   private static final AtomicReference<float[]> m;
   private static final AtomicReference<float[]> n;
   private static volatile boolean o;
   private static volatile boolean p;
   private static volatile boolean q;
   private static volatile boolean r;
   private static volatile long s;
   private static volatile long t;
   private boolean u;
   private static final AtomicReference<Float> v;
   private static volatile long w;
   private static final long x = 250000000L;
   private static final float[] y;
   private static final double z = 0.016666666666666666;
   private long A;
   private double B;
   private static final int C = 6;
   private static final int[] D;
   private final float[] E;
   private final float[] F;
   private float G;
   private int H;
   private long I;
   private static final long J = 50L;

   public iU() {
      this.compiled$init$5e8b4f42$1192();
   }

   @Override
   public native void a();

   private static synchronized native void o();

   private static native void p();

   private static native void q();

   private static native void a(float[] var0);

   private static native void r();

   private static native void a(iU.a var0);

   private static native void a(MediaInfo var0, iU.a var1);

   private static native String a(MediaInfo var0);

   @EventHandler
   private native void a(cr var1);

   @Override
   public native void d();

   private native void s();

   private native void t();

   private native void b(float[] var1);

   private native void u();

   private native void v();

   @Override
   public native void e();

   public native void f();

   public native void g();

   public native void a(float var1);

   public native void b(float var1);

   public native void c(float var1);

   public native void d(float var1);

   public native void h();

   public native void a(String var1);

   public static native void i();

   public static native void j();

   private static native void a(Runnable var0);

   private static native boolean w();

   public static native boolean k();

   public static synchronized native void l();

   @Generated
   public native iX m();

   @Generated
   public native iV n();

   static {
      NativeMethodLookup.lookup(iU.class, 1105);
      compiled$clinit$5e8b4f42();
   }

   private static class a implements Cloneable {
      String a;
      String b;
      String c;
      boolean d;
      float e;
      float f;
      byte[] g;
      String h;
      String i;
      byte[] j;
      boolean k;
      boolean l;
      boolean m;
      boolean n;
      List<iW> o;
      boolean p;
      boolean q;
      float r;
      boolean s;
      long t;

      private a() {
         this.compiled$init$68f48b7f$1191();
      }

      native iU.a a();

      static {
         NativeMethodLookup.lookup(iU.a.class, 1104);
      }
   }
}
