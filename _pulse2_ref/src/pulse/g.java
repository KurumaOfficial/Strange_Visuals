package pulse;

import aethereal.NativeMethodLookup;

public record g() {
   private final String b;
   private final String c;
   private final String d;
   public static final g a;

   public g(String var1, String var2, String var3) {
      this.compiled$init$72889f71$16(var1, var2, var3);
   }

   public native String a();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String b();

   public native String c();

   public native String d();

   static {
      NativeMethodLookup.lookup(g.class, 14);
      compiled$clinit$72889f71();
   }
}
