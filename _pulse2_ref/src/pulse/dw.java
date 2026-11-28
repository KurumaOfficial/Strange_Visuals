package pulse;

import aethereal.NativeMethodLookup;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class dw extends dt {
   private final eJ a;
   private final eT x;
   private final String y;
   private final en z;
   private final BiConsumer<String, Consumer<String>> A;
   private String B;
   private String C;

   public dw(String var1, String var2, String var3, BiConsumer<String, Consumer<String>> var4) {
      this.compiled$init$5e8b4ec9$484(var1, var2, var3, var4);
   }

   public native void a(String var1);

   @Override
   protected native void a();

   @Override
   public native ds.a i();

   private native void b();

   @Override
   public native void c();

   static {
      NativeMethodLookup.lookup(dw.class, 437);
   }
}
