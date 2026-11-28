package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;

public final class aV {
   private static final long a = 250L;
   private static final Object b;
   private static final Map<Object, long[]> c;

   private aV() {
   }

   public static native void a(Object var0, boolean var1);

   public static native void a(Object var0);

   public static native void a(int var0, int var1, int var2, int var3);

   public static native void a(PoseStack var0, float var1, float var2, float var3, float var4);

   private static native void a();

   static {
      NativeMethodLookup.lookup(aV.class, 210);
      compiled$clinit$5e8b4e4b();
   }
}
