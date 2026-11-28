package pulse;

import aethereal.NativeMethodLookup;

public record j() {
   private final boolean a;
   private final int b;
   private final int c;
   private final int d;
   private final String e;

   public j(boolean var1, int var2, int var3, int var4, String var5) {
      this.compiled$init$72889f74$21(var1, var2, var3, var4, var5);
   }

   public static native j a(Object var0);

   public native String a();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native boolean b();

   public native int c();

   public native int d();

   public native int e();

   public native String f();

   static {
      NativeMethodLookup.lookup(j.class, 20);
   }
}
