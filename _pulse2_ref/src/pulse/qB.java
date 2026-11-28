package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.function.Supplier;

public class qB extends qD {
   public static final int a = 1;
   public static final int b = 3600;
   public static final int c = 60;
   public static final int d = 100;
   private final List<qB.a> e;

   public static native int a(int var0);

   public qB(String var1) {
      super(var1, qD.a.a, "", "");
      this.compiled$init$5e8b5027$1763(var1);
   }

   @Override
   public native void a(String var1);

   @Override
   public native void c_();

   public native List<qB.a> d();

   @Override
   public native boolean m_();

   public native void a(String var1, int var2);

   public native void b(int var1);

   public native void f();

   private native String g();

   private static native String c(String var0);

   private native void d(String var1);

   private native void e(String var1);

   public native qB a(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qB.class, 1655);
   }

   public static final class a {
      private String a;
      private int b;

      public a(String var1, int var2) {
         this.compiled$init$68f7e724$1762(var1, var2);
      }

      public native String a();

      public native int b();

      public native void a(String var1);

      public native void a(int var1);

      static {
         NativeMethodLookup.lookup(qB.a.class, 1654);
      }
   }
}
