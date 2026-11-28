package pulse;

import aethereal.NativeMethodLookup;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class aX {
   private static final DateTimeFormatter a;
   private static final String b = "pulse_config_v1";
   private final String c;
   private final int d;
   private final String e;
   private final long f;
   private String g;
   private String h;
   private long i;

   private aX(String var1, String var2, int var3, String var4, long var5, String var7, long var8) {
      this.compiled$init$5e8b4e4d$256(var1, var2, var3, var4, var5, var7, var8);
   }

   public static native aX a(String var0);

   public static native aX a(String var0, String var1);

   public static native aX a(String var0, String var1, int var2, String var3, long var4, String var6, long var7);

   public native boolean a();

   public native void b();

   public native String c();

   public native int d();

   public native String e();

   public native long f();

   public native LocalDateTime g();

   public native String h();

   public native void b(String var1);

   public native String i();

   public native void c(String var1);

   public native long j();

   public native LocalDateTime k();

   static {
      NativeMethodLookup.lookup(aX.class, 220);
      compiled$clinit$5e8b4e4d();
   }
}
