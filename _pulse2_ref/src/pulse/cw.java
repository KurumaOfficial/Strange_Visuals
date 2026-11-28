package pulse;

import aethereal.NativeMethodLookup;
import java.awt.image.BufferedImage;
import java.nio.file.Path;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadataNode;

final class cw {
   static final int a = 64;
   private static final int b = 4096;
   private static final int c = 20;
   private static final int d = 100;

   private cw() {
   }

   static native cw.a a(Path var0) throws Exception;

   static native cw.a a(byte[] var0, String var1) throws Exception;

   private static native cw.a a(byte[] var0) throws Exception;

   private static native void b(byte[] var0) throws Exception;

   private static native cw.a c(byte[] var0) throws Exception;

   private static native cw.a d(byte[] var0) throws Exception;

   private static native cw.a a(cw.a var0);

   private static native BufferedImage a(BufferedImage var0);

   private static native void a(BufferedImage var0, int var1, int var2, int var3, int var4);

   private static native int[] a(ImageReader var0);

   private static native cw.b a(ImageReader var0, int var1);

   private static native IIOMetadataNode a(IIOMetadataNode var0, String var1);

   private static native int a(String var0);

   static {
      NativeMethodLookup.lookup(cw.class, 329);
   }

   record a() {
      private final BufferedImage[] a;
      private final int[] b;

      a(BufferedImage[] var1, int[] var2) {
         this.compiled$init$68f250e7$373(var1, var2);
      }

      native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native BufferedImage[] b();

      public native int[] c();

      static {
         NativeMethodLookup.lookup(cw.a.class, 327);
      }
   }

   private static final class b {
      int a;
      int b;
      int c;
      String d;

      private b() {
         this.compiled$init$68f250e8$374();
      }

      static {
         NativeMethodLookup.lookup(cw.b.class, 328);
      }
   }
}
