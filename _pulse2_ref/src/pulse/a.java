package pulse;

import aethereal.LocalMode;
import aethereal.NativeMethodLookup;
import java.util.concurrent.ThreadFactory;
import lombok.Generated;
import org.apache.logging.log4j.Logger;

public class a implements Runnable, ThreadFactory {
   public static final String a = "pulse";
   public static final String b = "2.0.4";
   private static final String d = "https://127.0.0.1";
   private static final String e = "https://127.0.0.1";
   private static final String[] f;
   private static final a g;
   private static final Logger h;
   private static so i;
   private static String j;
   private static String k;
   private static int l;
   private String m;
   private om n;
   private oq o;
   private ob p;
   private boolean q;
   private static final int r = 3;
   static final String c = "pulse.auth.pass";
   private static final long s = 2000L;
   private static final long t = 8000L;
   private boolean u;
   private static boolean v;

   public a() {
      this.compiled$init$72889f6b$9();
   }

   public native void a();

   public native void b();

   @Override
   public native void run();

   @Override
   public native Thread newThread(Runnable var1);

   public static native String c();

   private static native void r();

   public static native void a(String var0);

   public static native void d();

   public static native void e();

   public static native void f();

   public static native String g();

   public static native String h();

   public static native String i();

   private static native boolean b(String var0);

   @Generated
   public static native a j();

   @Generated
   public static native Logger k();

   @Generated
   public static native so l();

   @Generated
   public static native void a(so var0);

   @Generated
   public native oq m();

   @Generated
   public native ob n();

   static {
      NativeMethodLookup.lookup(a.class, 7);
      NativeMethodLookup.patchBound(a.class, 7);
      compiled$clinit$72889f6b();
      so var10000 = new so(0, "Local", "");
      var10000.c("beta_tester");
      i = var10000;
      LocalMode.initialized(a.class);
   }

   private static native void o();

   private static native void p();

   private static native String q();
}
