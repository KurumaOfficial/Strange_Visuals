package pulse;

import aethereal.NativeMethodLookup;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class aI {
   private static final DateTimeFormatter a;
   private String b;
   private final String c;
   private final LocalDateTime d;
   private final String e;
   private boolean f;
   private final boolean g;
   private final int h;
   private final String i;
   private String j;

   public aI(String var1, String var2, LocalDateTime var3) {
      this.compiled$init$5e8b4e3e$190(var1, var2, var3);
   }

   public aI(String var1, String var2) {
      this(var1, var2, LocalDateTime.now());
   }

   public aI(int var1, String var2, String var3, String var4, LocalDateTime var5) {
      this.compiled$init$5e8b4e3e$192(var1, var2, var3, var4, var5);
   }

   public native String a();

   public native void a(String var1);

   public native String b();

   public native void b(String var1);

   public native String c();

   public native LocalDateTime d();

   public native String e();

   public native boolean f();

   public native void a(boolean var1);

   public native boolean g();

   public native int h();

   public native String i();

   static {
      NativeMethodLookup.lookup(aI.class, 163);
      compiled$clinit$5e8b4e3e();
   }
}
