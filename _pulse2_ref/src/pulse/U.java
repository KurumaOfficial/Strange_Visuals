package pulse;

import aethereal.NativeMethodLookup;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class U {
   private static final DateTimeFormatter a;
   private final U.a b;
   private String c;
   private String d;
   private final String e;
   private String f;
   private String g;
   private String h;
   private boolean i;

   public U(U.a var1, String var2) {
      this(var1, var2, null, LocalDate.now().format(a));
   }

   public U(U.a var1, String var2, String var3, String var4) {
      this.compiled$init$72889f5f$91(var1, var2, var3, var4);
   }

   public native U.a a();

   public native String b();

   public native void a(String var1);

   public native String c();

   public native void b(String var1);

   public native String d();

   native boolean e();

   native void a(boolean var1);

   public native String f();

   public native void c(String var1);

   native String g();

   native void d(String var1);

   public native boolean h();

   native String i();

   native void e(String var1);

   public native String j();

   native void a(String var1, String var2);

   public native String k();

   static {
      NativeMethodLookup.lookup(U.class, 88);
      compiled$clinit$72889f5f();
   }

   public static enum a {
      a,
      b;

      private final String c;

      private a(String var3) {
         this.compiled$init$72de485c$89(var1, var2, var3);
      }

      public native String a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(U.a.class, 87);
         compiled$clinit$72de485c();
      }
   }
}
