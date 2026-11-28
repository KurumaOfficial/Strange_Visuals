package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.util.Map;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadataNode;
import net.minecraft.resources.Identifier;

public final class oG {
   private static final Map<String, oG> a;
   private static final int b = 640;
   private static final int c = 2;
   private static final int d = 1;
   private static final int e = 80;
   private final String f;
   private volatile boolean g;
   private volatile boolean h;
   private volatile oG.a i;
   private Identifier[] j;
   private int[] k;
   private int l;
   private boolean m;

   private oG(String var1) {
      this.compiled$init$5e8b4fee$1603(var1);
   }

   public static native oG a(String var0);

   public native void a();

   public native Identifier b();

   private native void c();

   private native oG.a d() throws Exception;

   private static native NativeImage a(BufferedImage var0, int var1, int var2);

   private static native void a(int[] var0, int var1, int var2, int var3, int var4);

   private static native void a(int[] var0, int[] var1, int var2, int var3, int var4, boolean var5);

   private static native void a(BufferedImage var0, int var1, int var2, int var3, int var4);

   private static native BufferedImage a(BufferedImage var0);

   private static native int[] a(ImageReader var0);

   private static native oG.b a(ImageReader var0, int var1);

   private static native IIOMetadataNode a(IIOMetadataNode var0, String var1);

   private static native int b(String var0);

   private static native String c(String var0);

   static {
      NativeMethodLookup.lookup(oG.class, 1502);
      compiled$clinit$5e8b4fee();
   }

   private static final class a {
      final NativeImage[] a;
      final int[] b;
      final int c;

      a(NativeImage[] var1, int[] var2, int var3) {
         this.compiled$init$68f7112b$1601(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(oG.a.class, 1500);
      }
   }

   private static final class b {
      int a;
      int b;
      int c;
      String d;

      private b() {
         this.compiled$init$68f7112c$1602();
      }

      static {
         NativeMethodLookup.lookup(oG.b.class, 1501);
      }
   }
}
