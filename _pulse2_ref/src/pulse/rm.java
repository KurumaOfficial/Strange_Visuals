package pulse;

import aethereal.LocalConfigs;
import aethereal.NativeMethodLookup;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.function.Consumer;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONArray;
import org.json.JSONObject;

public class rm extends WebSocketListener implements Runnable, ro {
   private static final long B = 60000L;
   private static final SecureRandom C;
   private static volatile PublicKey D;
   public static final int a = 1;
   public static final int b = 2;
   private final Map E;
   private final Map<String, Long> F;
   private int G;
   private final ConcurrentLinkedQueue H;
   private final Map I;
   private final ConcurrentHashMap<String, CompletableFuture<JSONObject>> J;
   public final rp c;
   public final ba d;
   public OkHttpClient e;
   public ScheduledExecutorService f;
   private volatile WebSocket K;
   private ScheduledFuture L;
   private ScheduledFuture M;
   private volatile int N;
   private volatile int O;
   private volatile int P;
   private volatile int Q;
   private volatile int R;
   private volatile int S;
   private volatile long T;
   private volatile long U;
   private volatile long V;
   private volatile long W;
   private volatile long X;
   public volatile String g;
   public volatile String h;
   public volatile String i;
   public volatile String j;
   public volatile String k;
   public volatile String l;
   public volatile String m;
   public volatile boolean n;
   private volatile boolean Y;
   private volatile boolean Z;
   private final Set<WebSocket> aa;
   private volatile int ab;
   public volatile String o;
   public volatile String p;
   public volatile String q;
   public volatile String r;
   public volatile String s;
   public volatile String t;
   public volatile String u;
   public volatile String v;
   public volatile String w;
   public volatile String x;
   private volatile byte[] ac;
   private volatile byte[] ad;
   private volatile byte[] ae;
   private volatile JSONArray af;
   private volatile JSONArray ag;
   private volatile JSONArray ah;
   private volatile JSONArray ai;
   private volatile boolean aj;
   private volatile double ak;
   private volatile List al;
   private volatile Set am;
   private volatile String an;
   private volatile String ao;
   private volatile long ap;
   private volatile String aq;
   private volatile boolean ar;
   private volatile boolean as;
   private volatile int at;
   private volatile int au;
   private volatile int av;
   private volatile String aw;
   private volatile String ax;
   private static final int ay = 1001;
   private static final int az = 1002;
   private final ConcurrentLinkedQueue<rm.b> aA;
   private static final long aB = 10000L;
   public static final int y = 15;
   public static final int z = 16;
   private static final String aC = "Нет связи с сервером";
   private static final String aD = "Сервер не ответил, попробуйте ещё раз";
   private volatile int aE;
   private volatile int aF;
   private volatile boolean aG;
   private volatile int aH;
   private final ConcurrentLinkedQueue<rm.d> aI;
   private final ConcurrentLinkedQueue<rm.d> aJ;
   private final ConcurrentLinkedQueue<rm.c> aK;
   private final ConcurrentLinkedQueue<Consumer<String>> aL;
   private final ConcurrentLinkedQueue<String> aM;
   private volatile rm.e aN;
   private final Object aO;
   private final Object aP;
   private volatile int aQ;
   private volatile boolean aR;
   private volatile int aS;
   private volatile int aT;
   private volatile int aU;
   private volatile int aV;
   private volatile int aW;
   private volatile int aX;
   private volatile String aY;
   private volatile double aZ;
   private volatile double ba;
   private volatile double bb;
   private volatile int bc;
   private volatile boolean bd;
   private volatile String be;
   private volatile boolean bf;
   private volatile long bg;
   private volatile int bh;
   private volatile boolean bi;
   private volatile double bj;
   private volatile double bk;
   private volatile double bl;
   private volatile String bm;
   private volatile String bn;
   private final ConcurrentLinkedQueue<JSONObject> bo;
   public static final String A = "Сервер Pulse не ответил";
   private volatile int bp;
   private static final int bq = 83;
   private static final int br = 84;
   private volatile long bs;
   private volatile ScheduledFuture<?> bt;
   private static volatile rm bu;

   public native boolean a();

   private native boolean a(WebSocket var1);

   private native boolean b(WebSocket var1);

   private native void c(WebSocket var1);

   private rm() {
      this.compiled$init$5e8b5071$1855();
   }

   private static native PublicKey R();

   public native boolean b();

   public native boolean c();

   public native int d();

   public native boolean e();

   public native boolean f();

   public native boolean g();

   public native JSONArray h();

   public native double i();

   public native boolean j();

   public native boolean k();

   public native rp l();

   public native JSONArray m();

   public native JSONArray n();

   public native JSONArray o();

   public native long p();

   public native long q();

   public native String r();

   public native String s();

   public native String t();

   public native String u();

   public native byte[] v();

   public native long w();

   public native String x();

   public native int y();

   public native boolean z();

   public native String A();

   public native List<String> a(String var1);

   public native boolean a(String var1, String var2);

   @Override
   public native void run();

   private native void g(int var1);

   public native void a(int var1, JSONObject var2, Consumer<JSONObject> var3);

   public native boolean B();

   public native CompletableFuture<JSONObject> a(int var1, JSONObject var2);

   private native boolean S();

   public native void b(String var1);

   private native void T();

   private native void a(rm.b var1);

   private static native void a(rm.b var0, JSONObject var1, String var2);

   private native void U();

   private native void V();

   private native void W();

   private native void X();

   private native void Y();

   private native void Z();

   private native JSONObject h(int var1);

   private native void aa();

   private native void ab();

   private native void ac();

   private native JSONObject ad();

   private native JSONObject i(int var1);

   private native void ae();

   private native void af();

   private static native boolean a(JSONObject var0, String var1);

   private static native String a(JSONObject var0);

   private static native void a(Consumer<String> var0, JSONObject var1);

   private static native void a(ConcurrentLinkedQueue<rm.d> var0);

   private native void ag();

   private native void ah();

   private native void ai();

   private native void aj();

   private native void ak();

   private native void al();

   private native void am();

   private native void an();

   private native void ao();

   public native long C();

   public native void a(long var1, Consumer<JSONObject> var3);

   public native void a(long var1);

   private native void ap();

   private native void b(JSONObject var1);

   public native void D();

   public native void a(int var1);

   public native void a(int var1, boolean var2);

   public native void b(int var1);

   public native void E();

   public native void c(int var1);

   public native void a(int var1, Consumer<String> var2);

   public native void a(String var1, boolean var2);

   public native void a(String var1, boolean var2, Consumer<String> var3);

   public native void F();

   public native void a(Consumer<String> var1);

   public native void d(int var1);

   public native void b(int var1, Consumer<String> var2);

   public native void a(List<Integer> var1, Consumer<String> var2);

   public native void a(double var1, double var3, double var5, String var7);

   public native void a(double var1, double var3, double var5, String var7, String var8);

   public native void G();

   public native void c(String var1);

   public native void e(int var1);

   public native void b(int var1, boolean var2);

   public native void a(int var1, int var2, int var3, int var4, int var5, int var6, String var7);

   public native void a(double var1, double var3, double var5);

   public native void c(int var1, boolean var2);

   public native void a(String var1, boolean var2, long var3, int var5, boolean var6);

   private native void aq();

   private native void ar();

   private native void as();

   private native void at();

   private native void au();

   private native void av();

   private native void aw();

   private native void ax();

   public native void H();

   public native void a(String var1, String var2, String var3, String var4);

   public native String b(String var1, String var2);

   private native void a(JSONObject var1, int var2);

   private native void a(int var1, long var2);

   private native void j(int var1);

   private static native String ay();

   public native void c(String var1, String var2);

   public native void I();

   public native void J();

   public native void d(String var1);

   public native void e(String var1);

   public native void K();

   public native void L();

   public native boolean f(String var1);

   public native boolean M();

   public native Integer d(String var1, String var2);

   public native int g(String var1);

   public native void N();

   public native boolean O();

   private native boolean az();

   public native void h(String var1);

   public native void P();

   public native JSONObject a(int var1, int var2, JSONObject var3);

   private native CompletableFuture<JSONObject> local$native$b$131(int var1, int var2, JSONObject var3);

   @Override
   public native void a(int var1, Set var2);

   @Override
   public native void a(int var1, long var2, List var4);

   public native void onOpen(WebSocket var1, Response var2);

   public native void onMessage(WebSocket var1, String var2);

   private native void b(JSONObject var1, String var2);

   private native void a(JSONArray var1);

   private native void b(JSONArray var1);

   private native void a(JSONArray var1, JSONObject var2);

   private native void a(String var1, int var2, boolean var3);

   private native void a(int var1, String var2, String var3, Integer var4);

   private native void c(JSONObject var1);

   private native void a(int var1, String var2);

   public native void e(String var1, String var2);

   private native void f(String var1, String var2);

   private native void b(int var1, String var2);

   private native void g(String var1, String var2);

   private native void aA();

   private native void aB();

   public native void onClosed(WebSocket var1, int var2, String var3);

   public native void onFailure(WebSocket var1, Throwable var2, Response var3);

   private synchronized native void b(long var1);

   private native void aC();

   static native long f(int var0);

   public static native rm Q();

   static {
      NativeMethodLookup.lookup(rm.class, 1725);
      compiled$clinit$5e8b5071();
   }

   private CompletableFuture<JSONObject> b(int var1, int var2, JSONObject var3) {
      return (CompletableFuture<JSONObject>)LocalConfigs.request(var1, var2, var3);
   }

   private class a implements Runnable {
      private a() {
         Objects.requireNonNull(rm.this);
         super();
      }

      @Override
      public native void run();

      static {
         NativeMethodLookup.lookup(rm.a.class, 1719);
      }
   }

   private record b() {
      private final int a;
      private final JSONObject b;
      private final Consumer<JSONObject> c;
      private final long d;

      private b(int var1, JSONObject var2, Consumer<JSONObject> var3, long var4) {
         this.compiled$init$68f8fcef$1850(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native JSONObject b();

      public native Consumer<JSONObject> c();

      public native long d();

      static {
         NativeMethodLookup.lookup(rm.b.class, 1720);
      }
   }

   private record c() {
      private final String a;
      private final boolean b;
      private final Consumer<String> c;

      private c(String var1, boolean var2, Consumer<String> var3) {
         this.compiled$init$68f8fcf0$1851(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native boolean b();

      public native Consumer<String> c();

      static {
         NativeMethodLookup.lookup(rm.c.class, 1721);
      }
   }

   private record d() {
      private final int a;
      private final Consumer<String> b;

      private d(int var1, Consumer<String> var2) {
         this.compiled$init$68f8fcf1$1852(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native Consumer<String> b();

      static {
         NativeMethodLookup.lookup(rm.d.class, 1722);
      }
   }

   private record e() {
      private final List<Integer> a;
      private final Consumer<String> b;

      private e(List<Integer> var1, Consumer<String> var2) {
         this.compiled$init$68f8fcf2$1853(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native List<Integer> a();

      public native Consumer<String> b();

      static {
         NativeMethodLookup.lookup(rm.e.class, 1723);
      }
   }

   private class f implements Runnable {
      private f() {
         Objects.requireNonNull(rm.this);
         super();
      }

      @Override
      public native void run();

      static {
         NativeMethodLookup.lookup(rm.f.class, 1724);
      }
   }
}
