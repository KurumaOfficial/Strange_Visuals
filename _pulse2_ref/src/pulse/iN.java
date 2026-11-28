package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;

@io(
   a = true
)
public class iN extends in implements jY {
   private static final long a = 600000L;
   private static final Set<Integer> b;
   private static final long c = 5000L;
   private static final long d = 2000L;
   private static final Pattern g;
   private final List<iP> h;
   private iP i;
   private static final long j = 1000L;
   private volatile long k;
   private boolean l;
   private boolean m;
   private boolean n;
   private boolean o;
   private long p;
   private String[] q;
   private long r;
   private String s;
   private volatile String t;
   private int u;
   private static final String[] v;
   private static final long w = 1000L;
   private int x;
   private String y;
   private long z;
   private Object A;

   public iN() {
      this.compiled$init$5e8b4f3b$1182();
   }

   @EventHandler
   private native void a(cf var1);

   @EventHandler
   private native void a(cr var1);

   @EventHandler
   private native void a(cs var1);

   private native boolean F();

   @Override
   public native void d();

   public native void a(int var1);

   public native void a(String var1, String var2);

   public native void a(String var1, int var2, String var3);

   public native void a(String var1, int var2);

   public native void b(int var1);

   @Override
   public native void e();

   private native void G();

   public native String c(int var1);

   public native void f();

   public native void a(String var1, int[] var2, int var3);

   public native void b(String var1, int var2);

   public native void d(int var1);

   public native int g();

   public native String h();

   public native boolean i();

   public native int j();

   public native String k();

   private native void H();

   public native boolean l();

   private native String I();

   private native boolean J();

   private native boolean K();

   public native iO a(String var1);

   private native String b(String var1);

   @Generated
   public native List<iP> m();

   @Generated
   public native iP n();

   @Generated
   public native long o();

   @Generated
   public native boolean p();

   @Generated
   public native boolean q();

   @Generated
   public native boolean r();

   @Generated
   public native boolean s();

   @Generated
   public native long t();

   @Generated
   public native String[] u();

   @Generated
   public native long v();

   @Generated
   public native String w();

   @Generated
   public native String x();

   @Generated
   public native int y();

   @Generated
   public native String z();

   @Generated
   public native long A();

   @Generated
   public native Object B();

   static {
      NativeMethodLookup.lookup(iN.class, 1096);
      compiled$clinit$5e8b4f3b();
   }
}
