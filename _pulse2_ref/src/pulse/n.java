package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.UUID;

public final class n {
   private static final int a = 48;
   private final String b;
   private String c;
   private long d;
   private Long e;
   private final List<h> f;
   private int g;

   n() {
      this(UUID.randomUUID().toString(), System.currentTimeMillis());
   }

   n(String var1, long var2) {
      this.compiled$init$72889f78$28(var1, var2);
   }

   public native String a();

   public native String b();

   native void a(String var1);

   public native Long c();

   native void a(Long var1);

   public native long d();

   native void e();

   public native List<h> f();

   public native int g();

   native void a(h var1);

   native void b(h var1);

   native void b(String var1);

   static {
      NativeMethodLookup.lookup(n.class, 26);
   }
}
