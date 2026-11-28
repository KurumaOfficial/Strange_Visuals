package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class dF {
   private static final String a = "blocked";
   private Function<String, String> b;
   private BiConsumer<String, String> c;
   private boolean d;
   private final Map<String, String> e;
   private int f;

   public dF() {
      this.compiled$init$5e8b4e98$500();
   }

   public native void a(Function<String, String> var1, BiConsumer<String, String> var2);

   public native boolean a(String var1);

   public native void a(String var1, String var2);

   public native void b(String var1);

   public native Map<String, String> a();

   public native int b();

   private static native String c(String var0);

   private native void c();

   private native void d();

   static {
      NativeMethodLookup.lookup(dF.class, 454);
   }
}
