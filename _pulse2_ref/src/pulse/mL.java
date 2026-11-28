package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.awt.Color;
import java.util.Objects;
import java.util.Queue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Camera;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

@kB(
   a = "Jump Circles",
   b = "Отображает круги при прыжке игрока",
   c = kz.VISUALS,
   d = "Показывает эффект при прыжке; вид задаёт `Режим прыжка`: `Только круг`, `Только частицы`, `Круг + частицы`, `Блоковая волна`, `Шейдер волна`, `Иней` (узор на земле) или `Лотос`. Настройки видны только для выбранного режима. `Показывать от первого лица` отключает эффект при виде от первого лица. На слабом компьютере количество частиц автоматически уменьшается вдвое. Иней и лотос после смены режима доигрывают. Серверных условий нет."
)
public class mL extends kA {
   private final qG c;
   private final qz d;
   private final qJ g;
   private final qH h;
   private final qH i;
   private final qH j;
   private final qH k;
   private final qH l;
   private final qJ m;
   private final qH n;
   private final qH o;
   private final qL p;
   private final qJ q;
   private final qG r;
   private final qG s;
   private final qH t;
   private final qH u;
   private final qH v;
   private final qH w;
   private final qL x;
   private final qJ y;
   private final qH z;
   private final qH A;
   private final qH B;
   private final qz C;
   private final qH D;
   private final qz E;
   private final qH F;
   private final qL G;
   private final qJ H;
   private final qH I;
   private final qH J;
   private final qL K;
   private final qJ L;
   private final qH M;
   private final qH N;
   private final qL O;
   private final Identifier P;
   private final Queue<mL.b> Q;
   private final Queue<mL.a> R;
   private final Queue<mL.c> S;
   private final Queue<mL.d> T;
   private final pu U;
   private static final float[][] V;
   private static final int[] W;
   private final float[] X;
   private final pV Y;
   private final oS Z;

   public mL() {
      this.compiled$init$5e8b4fb5$1473();
   }

   @EventHandler
   public native void a(cc var1);

   @EventHandler
   public native void a(ci var1);

   private native Color p();

   private native Color q();

   private native Identifier r();

   private native float a(float var1);

   private native void b(ci var1);

   private static native void a(
      VertexConsumer var0, Pose var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   );

   private static native void a(
      VertexConsumer var0,
      Pose var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   );

   private native Color s();

   private native void a(ci var1, Vec3 var2);

   private native void a(ci var1, Camera var2);

   private static native float a(long var0, float var2, long var3);

   private native void a(float var1, float var2, float var3, float var4);

   @Override
   public native void a(jb.a var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mL.class, 1381);
      compiled$clinit$5e8b4fb5();
   }

   private class a {
      final Vec3 a;
      final Z b;
      final Z c;

      a(Vec3 var2, float var3, float var4) {
         Objects.requireNonNull(mL.this);
         super();
         this.compiled$init$68f63b32$1469(mL.this, var2, var3, var4);
      }

      native boolean a();

      native boolean b();

      native float c();

      native float d();

      static {
         NativeMethodLookup.lookup(mL.a.class, 1377);
      }
   }

   private static class b {
      final Vec3 a;
      final long b;

      b(Vec3 var1, long var2) {
         this.compiled$init$68f63b33$1470(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(mL.b.class, 1378);
      }
   }

   private record c() {
      private final Vec3 a;
      private final long b;
      private final float c;

      private c(Vec3 var1, long var2, float var4) {
         this.compiled$init$68f63b34$1471(var1, var2, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vec3 a();

      public native long b();

      public native float c();

      static {
         NativeMethodLookup.lookup(mL.c.class, 1379);
      }
   }

   private record d() {
      private final Vec3 a;
      private final long b;
      private final float c;

      private d(Vec3 var1, long var2, float var4) {
         this.compiled$init$68f63b35$1472(var1, var2, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vec3 a();

      public native long b();

      public native float c();

      static {
         NativeMethodLookup.lookup(mL.d.class, 1380);
      }
   }
}
