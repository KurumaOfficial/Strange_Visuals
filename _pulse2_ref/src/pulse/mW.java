package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

@kB(
   a = "Totem Effect",
   b = "3D-эффект при сносе тотема",
   c = kz.VISUALS,
   d = "Эффект в момент, когда тотем спасает цель от смерти. `Эффект` выбирает стиль: Феникс, Душа, Сбой, Оковы или Джокер, и у каждого стиля свой цвет в настройках. `Срабатывать на` задаёт, для кого показывать эффект: себя, игроков или мобов. `Скрыть ванильные частицы` убирает стандартное облако тотема, `Звуки` включает звуки эффекта. Команд в чат не шлёт и денег не тратит."
)
public class mW extends kA {
   private static final String c = "Себя";
   private static final String d = "Игроки";
   private static final String g = "Мобы";
   private static final int h = 6;
   private static final int i = 13;
   private static final int[] j;
   private static final double k = 64.0;
   private final qJ l;
   private final qG m;
   private final qA n;
   private final qA o;
   private final qA p;
   private final qA q;
   private final qA r;
   private final qJ s;
   private final qG t;
   private final qJ u;
   private final qz v;
   private final qz w;
   private final List<mW.b> x;
   private final pP y;
   private final Map<Integer, mW.c> z;
   private long A;

   public mW() {
      this.compiled$init$5e8b4fc0$1488();
   }

   @EventHandler
   public native void a(cq var1);

   private native boolean b(Entity var1);

   public native boolean a(Entity var1);

   @EventHandler
   public native void a(cr var1);

   private native void p();

   @EventHandler
   public native void a(ci var1);

   private static native pP.b a(String var0);

   private native Color a(pP.b var1);

   private static native float b(pP.b var0);

   private native void a(mW.b var1, float var2);

   private native void a(mW.b var1, SoundEvent var2, float var3, float var4);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mW.class, 1395);
      compiled$clinit$5e8b4fc0();
   }

   private record a() {
      private final float a;
      private final SoundEvent b;
      private final float c;
      private final float d;

      private a(float var1, SoundEvent var2, float var3, float var4) {
         this.compiled$init$68f6647d$1485(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float a();

      public native SoundEvent b();

      public native float c();

      public native float d();

      static {
         NativeMethodLookup.lookup(mW.a.class, 1392);
      }
   }

   private static class b {
      final LivingEntity a;
      final pP.a b;
      final mW.a[] c;
      final long d;
      double e;
      double f;
      double g;
      float h;
      int i;
      boolean j;

      b(LivingEntity var1, pP.a var2, mW.a[] var3) {
         this.compiled$init$68f6647e$1486(var1, var2, var3);
      }

      native float a();

      native void a(float var1, float var2);

      static {
         NativeMethodLookup.lookup(mW.b.class, 1393);
      }
   }

   private static final class c {
      private final double[] b;
      private int c;
      private int d;
      long a;

      private c() {
         this.compiled$init$68f6647f$1487();
      }

      native void a(double var1, double var3, double var5, long var7);

      native float[] a(double var1, double var3, double var5);

      static {
         NativeMethodLookup.lookup(mW.c.class, 1394);
      }
   }
}
