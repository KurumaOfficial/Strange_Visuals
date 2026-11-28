package pulse;

import aethereal.NativeMethodLookup;

public record iW() {
   private final String a;
   private final String b;
   private final String c;
   private final String d;
   private final boolean e;
   private final boolean f;

   public iW(String var1, String var2, String var3, String var4, boolean var5, boolean var6) {
      this.compiled$init$5e8b4f44$1194(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String a();

   public native String b();

   public native String c();

   public native String d();

   public native boolean e();

   public native boolean f();

   static {
      NativeMethodLookup.lookup(iW.class, 1107);
   }
}
