package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONObject;

public final class f implements d {
   static final int a = 87;
   private static final long c = 60000L;
   private static final long d = 5000L;
   private static final long e = 30000L;
   private static final int f = 8000;
   static final int b = 40000;
   private static final String g = "Нет связи с сервером";
   private static final String h = "Сервер не ответил";
   private static final String i = "Связь прервалась.";
   private static final String j = "Не удалось получить ответ.";
   private static f.a k;
   private static ScheduledExecutorService l;
   private static ExecutorService m;
   private long n;

   @Override
   public native d.a a(k var1, d.b var2);

   @Override
   public native void a(Long var1);

   @Override
   public native void a();

   public static native void a(JSONObject var0);

   private static native String b();

   private static synchronized native ScheduledExecutorService c();

   private static synchronized native ExecutorService d();

   static {
      NativeMethodLookup.lookup(f.class, 13);
   }

   private static final class a {
      private final n a;
      private final d.b b;
      private final g c;
      private final String d;
      private Long e;
      private boolean f;
      private String g;
      private boolean h;
      private boolean i;
      private final List<JSONObject> j;
      private boolean k;
      private long l;
      private ScheduledFuture<?> m;
      private int n;

      a(k var1, d.b var2) {
         this.compiled$init$72de882d$14(var1, var2);
      }

      private native JSONObject d();

      private static native String e();

      private native void b(String var1);

      native void a();

      private native void a(String var1, JSONObject var2);

      native void a(JSONObject var1);

      private static native String c(JSONObject var0);

      private native void d(JSONObject var1);

      private native void g();

      private native void h();

      private native void i();

      private native void j();

      private native void k();

      native void a(String var1);

      native void b();

      native void c();

      static {
         NativeMethodLookup.lookup(f.a.class, 12);
      }
   }
}
