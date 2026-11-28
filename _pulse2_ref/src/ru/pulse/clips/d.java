package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import net.minecraft.resources.Identifier;
import org.json.JSONObject;

public final class d {
   private static final d c;
   private static final DateTimeFormatter d;
   public static final int a = 384;
   public static final int b = 216;
   private final List<a> e;
   private final Map<String, JSONObject> f;
   private final ExecutorService g;
   private boolean h;
   private int i;
   private int j;

   public static native d a();

   private d() {
      this.compiled$init$2b98a136$219();
   }

   public native List<a> b();

   public native int c();

   public native Path d();

   private native Path h();

   public native Path a(a.a var1);

   public native void e();

   private native a a(Path var1);

   private native void i();

   public native a a(Path var1, a.a var2, long var3, String var5, String var6);

   public native void a(a var1);

   public native void a(a var1, String var2);

   public native void a(a var1, boolean var2);

   public native void b(a var1);

   public native long f();

   public native int a(long var1, a var3);

   private native void e(a var1);

   private native Path f(a var1);

   public native Identifier c(a var1);

   private native void g(a var1);

   public native void g();

   public native void d(a var1);

   public native void a(Runnable var1);

   private native void j();

   private native void h(a var1);

   private native void k();

   static {
      NativeMethodLookup.lookup(d.class, 189);
      compiled$clinit$2b98a136();
   }
}
