package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.time.LocalDate;

public final class dL {
   private final int a;
   private final String b;
   private final String c;
   private final String d;
   private final String e;
   private final dO f;
   private final String g;
   private final long h;
   private final LocalDate i;
   private final boolean j;
   private final String k;

   public dL(int var1, String var2, String var3, String var4, String var5, dO var6, String var7, long var8, LocalDate var10, boolean var11) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, null);
   }

   public dL(int var1, String var2, String var3, String var4, String var5, dO var6, String var7, long var8, LocalDate var10, boolean var11, String var12) {
      this.compiled$init$5e8b4e9e$512(var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, var12);
   }

   public static native dL a(String var0, LocalDate var1);

   public static native dL a(int var0, String var1);

   public native int a();

   public native String b();

   public native String c();

   public native String d();

   public native String e();

   public native dO f();

   public native String g();

   public native long h();

   public native LocalDate i();

   public native boolean j();

   public native boolean k();

   public native boolean l();

   public native String m();

   public native boolean n();

   public native boolean a(dL var1);

   public native boolean a(String var1);

   public native String o();

   public native String p();

   public native String q();

   public native Color r();

   public native Color s();

   @Override
   public native boolean equals(Object var1);

   @Override
   public native int hashCode();

   static {
      NativeMethodLookup.lookup(dL.class, 465);
   }
}
