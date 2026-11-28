package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;

@kB(
   a = "Hit Counter",
   b = "Считает удары подряд по одной цели и показывает серию с полосой окна",
   c = kz.HUD
)
public class kI extends kA {
   private final qz c;
   private final qH d;
   private final qz g;
   private final qG h;
   private final qz i;
   private final qA j;
   private static final int k = 2;
   private static final long l = 600L;
   private static final float m = 1.5F;
   private static final float n = 3.5F;
   private static final float o = 2.0F;
   private static final float p = 22.0F;
   private static final float q = 1.5F;
   private static final float r = 34.0F;
   private static final Color s;
   private static final Color t;
   private static final Color u;
   private static final Color v;
   private int w;
   private int x;
   private long y;
   private boolean z;
   private int A;
   private int B;
   private long C;
   private int D;
   private final Z E;
   private final Z F;
   private float G;

   public kI() {
      this.compiled$init$5e8b4f74$1332();
   }

   @Override
   public native void e();

   @Override
   public native void f();

   @EventHandler
   private native void a(bP var1);

   @EventHandler
   private native void a(cr var1);

   @EventHandler
   private native void a(cd var1);

   @EventHandler
   private native void a(cb var1);

   @EventHandler
   private native void a(cs var1);

   private native void a(Entity var1);

   private native void c(boolean var1);

   private native boolean b(Entity var1);

   @EventHandler
   private native void a(ck var1);

   private native void a(ob var1, PoseStack var2, Color var3, float var4, float var5);

   private static native void a(ou var0, String var1, float var2, float var3, Color var4, float var5, PoseStack var6);

   private static native float a(ou var0);

   private native Color r();

   private static native Color a(Color var0, float var1);

   static {
      NativeMethodLookup.lookup(kI.class, 1246);
      compiled$clinit$5e8b4f74();
   }
}
