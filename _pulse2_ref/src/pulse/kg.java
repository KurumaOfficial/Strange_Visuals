package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class kg implements jY {
   private static final kg a;
   private final Map<Integer, String> b;
   private boolean c;
   private static final int d = 4;
   private final List<Integer> g;
   private boolean h;
   private int i;
   private final Map<Integer, ke> j;
   private final List<ke> k;
   private static final String l = "format";
   private static final int m = 2;

   public static native kg a();

   private native void d();

   private native void e();

   private kg() {
      this.compiled$init$5e8b4f92$1276();
   }

   private static native boolean a(int var0, int var1);

   public native List<ke> a(int var1);

   public native ke b(int var1);

   public native boolean c(int var1);

   public native List<ke> b();

   public native void a(int var1, String var2);

   public native void b(int var1, String var2);

   public native void a(ke var1);

   public native void d(int var1);

   public native void c();

   private native void f(int var1);

   private native void g(int var1);

   public native void e(int var1);

   private native void a(String var1);

   private native Path f();

   private native void g();

   private native void h();

   private native void i();

   static {
      NativeMethodLookup.lookup(kg.class, 1193);
      compiled$clinit$5e8b4f92();
   }
}
