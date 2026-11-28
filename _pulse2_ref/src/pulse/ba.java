package pulse;

import aethereal.LocalConfigs;
import aethereal.NativeMethodLookup;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import org.json.JSONArray;
import org.json.JSONObject;

public class ba {
   private static int a;
   private static int b;
   private static int c;
   private static int d;
   private static int e;
   private static int f;
   private static int g;
   private final rm h;
   private final Map<String, ba.a> i;
   private final List<ba.b> j;
   private volatile aW k;
   private volatile String l;
   private volatile int m;
   private volatile boolean n;
   private volatile boolean o;
   private volatile String p;
   private volatile boolean q;
   private final AtomicLong r;
   private static final int s = 29;
   private volatile Runnable t;

   public ba(rm var1) {
      this.compiled$init$5e8b4e75$261(var1);
      LocalConfigs.initialize(this);
   }

   public native void a(JSONObject var1);

   public native void a(aW var1, Runnable var2, Consumer<String> var3);

   public native void a(String var1, Runnable var2, Consumer<String> var3);

   public native void a(aW var1, String var2, Runnable var3, Consumer<String> var4);

   public native void b(String var1, Runnable var2, Consumer<String> var3);

   public native void a(String var1, String var2, Runnable var3, Consumer<String> var4);

   public native void c(String var1, Runnable var2, Consumer<String> var3);

   public native void a(String var1, int var2, Integer var3, Integer var4, Consumer<String> var5, Consumer<String> var6);

   public native void d(String var1, Runnable var2, Consumer<String> var3);

   public native List<ba.b> a();

   public native void a(int var1, Consumer<aW> var2, Consumer<String> var3);

   public native void a(Runnable var1);

   public native void a(JSONArray var1);

   public native aW b();

   public native String c();

   public native ba.a a(String var1);

   public native Collection<ba.a> d();

   public native boolean e();

   public native void f();

   private native void a(long var1);

   public native boolean g();

   public native boolean a(aW var1);

   private native JSONObject a(String var1, aW var2, boolean var3, long var4);

   private static native boolean c(JSONObject var0);

   private native JSONObject b(String var1);

   public native void a(String var1, int var2);

   private native void i();

   public native void h();

   public native String b(JSONObject var1);

   private native boolean j();

   private native void b(Runnable var1);

   static {
      NativeMethodLookup.lookupPatched(ba.class, 225);
      compiled$clinit$5e8b4e75();
   }

   public static class a {
      public int a;
      public String b;
      public String c;
      public boolean d;
      public int e;
      public long f;
      public long g;

      public static native ba.a a(JSONObject var0);

      static {
         NativeMethodLookup.lookup(ba.a.class, 223);
      }
   }

   public static class b {
      public int a;
      public String b;
      public String c;
      public String d;
      public String e;
      public int f;
      public long g;

      public static native ba.b a(JSONObject var0);

      static {
         NativeMethodLookup.lookup(ba.b.class, 224);
      }
   }
}
