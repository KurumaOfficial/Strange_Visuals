package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Quaternionf;

public class be {
   private static final ThreadLocal<Quaternionf> a;

   public static native void a(bh var0, PoseStack var1);

   public static native void b(bh var0, PoseStack var1);

   public static native void c(bh var0, PoseStack var1);

   public static native void d(bh var0, PoseStack var1);

   public static native void e(bh var0, PoseStack var1);

   public static native void a(bi var0, PoseStack var1);

   public static native void b(bi var0, PoseStack var1);

   public static native void c(bi var0, PoseStack var1);

   static {
      NativeMethodLookup.lookup(be.class, 234);
      compiled$clinit$5e8b4e79();
   }
}
