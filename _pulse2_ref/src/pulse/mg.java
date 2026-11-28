package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public record mg() {
   private final String a;
   private final md b;
   private final long c;
   private final List<mf> d;

   public mg(String var1, md var2, long var3, List<mf> var5) {
      this.compiled$init$5e8b4fd0$1433(var1, var2, var3, var5);
   }

   public native int a();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native String b();

   public native md c();

   public native long d();

   public native List<mf> e();

   static {
      NativeMethodLookup.lookup(mg.class, 1343);
   }
}
