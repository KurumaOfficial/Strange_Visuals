package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class dK {
   private static final String a = "notify.dm";
   private static final String b = "notify.muted";
   private static final char c = '\n';
   private Function<String, String> d;
   private BiConsumer<String, String> e;
   private boolean f;
   private boolean g;
   private final Set<String> h;

   public dK() {
      this.compiled$init$5e8b4e9d$510();
   }

   public native void a(Function<String, String> var1, BiConsumer<String, String> var2);

   public native boolean a();

   public native void a(boolean var1);

   public native boolean a(String var1);

   public native void a(String var1, boolean var2);

   private native void b();

   private native void c();

   static {
      NativeMethodLookup.lookup(dK.class, 464);
   }
}
