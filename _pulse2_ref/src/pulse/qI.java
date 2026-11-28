package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.function.Supplier;

public class qI extends qD {
   private final List<qI.a> a;

   public qI(String var1) {
      super(var1, qD.a.a, "", "");
      this.compiled$init$5e8b502e$1786(var1);
   }

   @Override
   public native void a(String var1);

   public native List<qI.a> d();

   @Override
   public native boolean m_();

   public native void a(int var1, int var2, int var3, int var4);

   public native void a(int var1);

   public native void g();

   private native String i();

   private native void c(String var1);

   public native qI a(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qI.class, 1665);
   }

   public static final class a {
      private int a;
      private int b;
      private int c;
      private int d;

      public a(int var1, int var2, int var3, int var4) {
         this.compiled$init$68f8016b$1785(var1, var2, var3, var4);
      }

      public native int a();

      public native int b();

      public native int c();

      public native int d();

      public native void a(int var1);

      public native void b(int var1);

      public native void c(int var1);

      public native void d(int var1);

      static {
         NativeMethodLookup.lookup(qI.a.class, 1664);
      }
   }
}
