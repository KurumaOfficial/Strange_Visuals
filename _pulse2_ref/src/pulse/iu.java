package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayDeque;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.phys.Vec3;

@io(
   a = true
)
public class iu extends in implements jY {
   private static final double d = 3.0;
   private static final int g = 3;
   private static final long h = 10000L;
   private final ArrayDeque<Long> i;
   public static volatile boolean a;
   public static volatile double b;
   public static volatile double c;
   private static final int j = 7;
   private static final float k = 49.5F;
   private static final float l = 38.0F;
   private static final int m = 14;
   private final List<String> n;
   private final eX o;
   private final eX.a p;
   private boolean q;
   private boolean r;
   private Vec3 s;

   public iu() {
      this.compiled$init$5e8b4f62$1144();
   }

   @Override
   public native void a();

   private native void d();

   @EventHandler
   public native void a(cs var1);

   private native void e();

   private native void f();

   private native boolean g();

   public native void a(PoseStack var1);

   static {
      NativeMethodLookup.lookup(iu.class, 1057);
      compiled$clinit$5e8b4f62();
   }
}
