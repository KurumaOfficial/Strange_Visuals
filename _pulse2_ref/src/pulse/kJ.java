package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;

@kB(
   a = "Hits",
   b = "Считает удары подряд по одной цели и показывает серию с полосой окна",
   c = kz.HUD,
   d = "Показывает на экране счётчик серии ударов подряд по одной цели, начиная со второго удара. Удар засчитывается, когда сервер подтверждает урон, поэтому при лагах счёт может запаздывать. По умолчанию считаются только игроки, это настраивается в `Только игроки`. Серия сбрасывается, если за время из `Окно серии, сек` не было ударов или цель сменилась. С включённым `Обрывать при промахе` удар в пустоту обрывает серию, и счётчик краснеет. `Масштаб` меняет размер."
)
public class kJ extends kA {
   private final qz c;
   private final qH d;
   private final qz g;
   private final qH h;
   private static final int i = 2;
   private static final long j = 600L;
   private int k;
   private int l;
   private long m;
   private boolean n;
   private int o;
   private long p;
   private int q;
   private long r;

   public kJ() {
      this.compiled$init$5e8b4f75$1333();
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

   private native void v();

   private native boolean b(Entity var1);

   public native int p();

   public native int q();

   public native float r();

   public native boolean s();

   public native long t();

   static {
      NativeMethodLookup.lookup(kJ.class, 1247);
   }
}
