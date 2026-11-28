package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;

public final class pk {
   private static final long a = 120000000L;
   private static float b;
   private static float c;
   private static long d;
   private static float e;
   private static long f;
   private static final List<pk.a> g;

   private pk() {
   }

   public static native void a(pk.a var0);

   public static native void b(pk.a var0);

   public static native float a();

   public static native void a(float var0, float var1);

   public static native void a(float var0);

   private static native float b();

   public static native void a(PoseStack var0);

   private static native double a(double var0, double var2, double var4);

   static {
      NativeMethodLookup.lookup(pk.class, 1538);
      compiled$clinit$5e8b5031();
   }

   public interface a {
      float a();

      float b();

      float c();
   }
}
