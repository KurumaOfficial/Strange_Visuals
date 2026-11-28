package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

@io(
   a = true
)
public class ix extends in implements jY {
   private static final double b = 5.0;
   private static final float c = 0.008F;
   private static final float d = 1.0F;
   private static final float g = 0.55F;
   private static final double h = 64.0;
   private static final long i = 30000L;
   private static final long j = 5000L;
   public static volatile boolean a;
   private long k;
   private boolean l;
   private boolean m;
   private int n;
   private final eF o;
   private BlockPos p;
   private Direction q;
   private static final double r = 18.0;
   private Vec3 s;
   private Vec3 t;
   private Vec3 u;
   private long v;
   private final eF.a w;

   public ix() {
      this.compiled$init$5e8b4f65$1149();
   }

   @Override
   public native void a();

   private native void d();

   private native void e();

   private native void b(boolean var1);

   private native void f();

   private native void g();

   private static native cx a(int var0);

   private native boolean h();

   private native void a(String var1);

   private native void i();

   @EventHandler
   public native void a(cd var1);

   @EventHandler
   public native void a(ce var1);

   @EventHandler
   public native void a(ci var1);

   private static native Vec3 a(BlockPos var0, Direction var1);

   private static native Vec3 a(Direction var0, Direction var1);

   private native void a(Vec3 var1, Vec3 var2, Vec3 var3);

   private native void a(PoseStack var1, Vec3 var2, BlockPos var3, Direction var4, Direction var5, cx var6, float var7);

   private native void a(PoseStack var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, boolean var6, cx var7, float var8);

   public native void a(PoseStack var1);

   static {
      NativeMethodLookup.lookup(ix.class, 1062);
      compiled$clinit$5e8b4f65();
   }
}
