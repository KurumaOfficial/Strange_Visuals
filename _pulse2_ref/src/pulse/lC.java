package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.apache.logging.log4j.Logger;

@kB(
   a = "Optimization",
   b = "Повышает FPS: порты оптимизационных модов",
   c = kz.UTILITIES
)
public class lC extends kA {
   private static final Logger c;
   private static final boolean d;
   private static final boolean g;
   private static final boolean h;
   private static final boolean i;
   private static final boolean j;
   private static final boolean k;
   private static final boolean l;
   private static final boolean m;
   private static final long n = 250L;
   private static final long o = 3000L;
   private static final double p = 64.0;
   private static final int q = 256;
   private static final int r = 96;
   private static final int s = 64;
   private static final double t = 4096.0;
   private static final long u = 3L;
   private static final int v = 4;
   private final qJ w;
   private final qz x;
   private final qH y;
   private final qJ z;
   private final qz A;
   private final qz B;
   private final qz C;
   private final qH D;
   private final qJ E;
   private final qz F;
   private final qH G;
   private final qH H;
   private final qz I;
   private final qJ J;
   private final qz K;
   private final qH L;
   private final qz M;
   private final qJ N;
   private final qz O;
   private final qH P;
   private final qH Q;
   private final qz R;
   private final qH S;
   private final qJ T;
   private final qz U;
   private final qz V;
   private final qz W;
   private final qz X;
   private final qJ Y;
   private final qz Z;
   private final qz aa;
   private final qJ ab;
   private final qz ac;
   private final qH ad;
   private final qJ ae;
   private final qz af;
   private final qH ag;
   private final qz ah;
   private final qH ai;
   private final qz aj;
   private final qH ak;
   private final qz al;
   private final qz am;
   private final qz an;
   private final qz ao;
   private final qH ap;
   private final qz aq;
   private final qz ar;
   private final qz as;
   private final qJ at;
   private final qz au;
   private volatile boolean av;
   private final Int2ObjectOpenHashMap<lC.a> aw;
   private final Long2ObjectOpenHashMap<lC.a> ax;
   private final Long2ObjectOpenHashMap<lC.a> ay;
   private int az;
   private mn aA;
   private final ml aB;
   private final ml aC;
   private final ml aD;
   private long aE;
   private int aF;
   private long aG;
   private Vec3 aH;
   private int aI;
   private int aJ;
   private int aK;
   private final Long2IntOpenHashMap aL;
   private final Long2IntOpenHashMap aM;
   private long aN;

   public lC() {
      this.compiled$init$5e8b4f8d$1392();
   }

   private static native boolean a(String var0);

   @Override
   public native void e();

   @Override
   public native void a(jb.a var1);

   @Override
   public native void f();

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(bW var1);

   @EventHandler
   public native void a(cs var1);

   @EventHandler
   public native void a(bY var1);

   private native void x();

   public native int b(int var1);

   public native boolean a(Entity var1);

   public native boolean a(BlockPos var1, BlockEntityType<?> var2);

   public native boolean p();

   public native boolean a(double var1, double var3, double var5);

   public native boolean a(ItemEntity var1);

   private native boolean a(Entity var1, Long2IntOpenHashMap var2);

   public native boolean q();

   public native Integer a(Vec3 var1);

   public native void a(Vec3 var1, int var2);

   public native boolean r();

   public native boolean s();

   public native boolean a(BlockPos var1);

   public native boolean a(Particle var1);

   public native boolean t();

   public native boolean u();

   public native int c(int var1);

   private native mn b(Vec3 var1);

   private native boolean a(AABB var1, Vec3 var2);

   private native boolean a(BlockPos var1, Vec3 var2);

   private native boolean b(BlockPos var1, Vec3 var2);

   private native boolean b(AABB var1, Vec3 var2);

   private native boolean a(Vec3 var1, Vec3 var2);

   static {
      NativeMethodLookup.lookup(lC.class, 1305);
      compiled$clinit$5e8b4f8d();
   }

   private static final class a {
      final long a;
      final boolean b;

      a(long var1, boolean var3) {
         this.compiled$init$68f5a50a$1391(var1, var3);
      }

      static {
         NativeMethodLookup.lookup(lC.a.class, 1304);
      }
   }
}
