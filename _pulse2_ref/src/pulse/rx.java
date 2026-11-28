package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

final class rx {
   private static final String[] a;

   private rx() {
   }

   private static native Minecraft a();

   static native List<rz> a(rs var0);

   private static native rz a(int var0, String var1, String var2);

   private static native boolean b();

   private static native void c();

   private static native void d();

   private static native cO e();

   private static native void a(int var0);

   private static native void a(kA var0, boolean var1);

   private static native void a(rw var0, String... var1);

   private static native void f();

   private static native rr a(df var0);

   private static native Supplier<rr> a(Function<cO, Object> var0);

   private static native Object a(cO var0);

   private static native eL a(cO var0, kA var1);

   private static native Supplier<rr> a(String var0);

   private static native Supplier<rr> b(String var0);

   private static native String a(KeyMapping var0);

   static {
      NativeMethodLookup.lookup(rx.class, 1738);
      compiled$clinit$5e8b507c();
   }

   private static final class a {
      private float[] a;
      private boolean b;

      native void a();

      native boolean b();

      static {
         NativeMethodLookup.lookup(rx.a.class, 1737);
      }
   }
}
