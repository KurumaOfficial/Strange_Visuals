package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public final class cy {
   private static final cy b;
   public static final boolean a = false;
   private static final int c = 100;
   private static final long d = 4194304L;
   private static final int e = 256;
   private static final int f = 8;
   private final Map<String, cx> g;
   private volatile List<cx> h;
   private volatile long i;
   private volatile boolean j;

   private cy() {
      this.compiled$init$5e8b4eac$378();
   }

   public static native cy a();

   public native Path b();

   public native List<cx> c();

   public native boolean d();

   public native void e();

   private static native boolean a(String var0);

   private native void f();

   private native void a(Path var1, String var2) throws Exception;

   public static native void a(String var0, String var1, int var2, cw.a var3, Consumer<cx> var4);

   private static native int[] a(BufferedImage[] var0);

   private static native BufferedImage a(BufferedImage var0);

   private static native NativeImage b(BufferedImage var0);

   private native void g();

   private static native String b(String var0);

   static {
      NativeMethodLookup.lookup(cy.class, 331);
      compiled$clinit$5e8b4eac();
   }
}
