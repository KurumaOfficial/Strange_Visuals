package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class qG extends qK<Integer> {
   private final String[] a;
   private final boolean b;
   private final Set<Integer> c;

   public qG(String var1, String var2, String[] var3, int var4) {
      super(var1, var2, var4);
      this.compiled$init$5e8b502c$1777(var1, var2, var3, var4);
   }

   public qG(String var1, String[] var2, int var3) {
      this(var1, "", var2, var3);
   }

   public qG(String var1, String[] var2, String var3) {
      this(var1, "", var2, a(var2, var3));
   }

   public qG(String var1, String var2, String[] var3, int[] var4) {
      super(var1, var2, var4.length > 0 ? var4[0] : 0);
      this.compiled$init$5e8b502c$1780(var1, var2, var3, var4);
   }

   public qG(String var1, String[] var2, int[] var3) {
      this(var1, "", var2, var3);
   }

   private static native int a(String[] var0, String var1);

   public native String[] b_();

   public native List<String> g();

   public native boolean h();

   public native String d();

   public native void a(String var1);

   public native Set<Integer> i();

   public native boolean a(int var1);

   public native void b(int var1);

   public native void a(Set<Integer> var1);

   public native boolean b(String var1);

   public native boolean c(int var1);

   public native boolean c(String var1);

   public native qG a(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qG.class, 1662);
   }
}
