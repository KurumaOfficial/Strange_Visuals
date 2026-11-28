package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Supplier;

public abstract class qK<T> {
   private final String a;
   private final String b;
   private T c;
   private T d;
   private T e;
   private T f;
   private Supplier<Boolean> g;

   public native String p();

   public native String q();

   public native Supplier<Boolean> r();

   public native T s();

   public native T c();

   public native void a(T var1);

   public qK(String var1, String var2, T var3) {
      this.compiled$init$5e8b5030$1788(var1, var2, var3);
   }

   public qK(String var1, String var2, T var3, T var4, T var5) {
      this(var1, var2, (T)var3);
      this.compiled$init$5e8b5030$1789(var1, var2, var3, var4, var5);
   }

   public native void c_();

   public native void b();

   public native qK<T> b(Supplier<Boolean> var1);

   public native boolean h_();

   static {
      NativeMethodLookup.lookup(qK.class, 1667);
   }
}
