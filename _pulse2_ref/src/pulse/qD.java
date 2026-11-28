package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.Supplier;

public class qD extends qK<String> {
   private final qD.a a;
   private final String b;
   private Integer c;
   private Integer d;

   public qD(String var1, String var2, qD.a var3, String var4, String var5) {
      super(var1, var2, var4);
      this.compiled$init$5e8b5029$1767(var1, var2, var3, var4, var5);
   }

   public qD(String var1, qD.a var2, String var3, String var4) {
      this(var1, "", var2, var3, var4);
   }

   public qD(String var1, String var2) {
      this(var1, "", qD.a.a, var2, "");
   }

   public qD(String var1, qD.a var2, String var3) {
      this(var1, "", var2, var3, "");
   }

   public native qD a(int var1, int var2);

   public native boolean j();

   public native int k();

   public native int l();

   public native int m();

   public native void a(String var1);

   private native String c(String var1);

   public native String h();

   public native void b(String var1);

   public native qD.a n();

   public native String o();

   public native boolean m_();

   public native qD c(Supplier<Boolean> var1);

   static {
      NativeMethodLookup.lookup(qD.class, 1659);
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(qD.a.class, 1658);
         compiled$clinit$68f7eea6();
      }
   }
}
