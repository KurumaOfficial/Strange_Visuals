package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public record k() {
   private final n a;
   private final List<k.a> b;
   private final g c;

   public k(n var1, List<k.a> var2, g var3) {
      this.compiled$init$72889f75$23(var1, var2, var3);
   }

   public native String a();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native n b();

   public native List<k.a> c();

   public native g d();

   static {
      NativeMethodLookup.lookup(k.class, 22);
   }

   public record a() {
      private final boolean a;
      private final String b;

      public a(boolean var1, String var2) {
         this.compiled$init$72de9af2$22(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native String b();

      static {
         NativeMethodLookup.lookup(k.a.class, 21);
      }
   }
}
