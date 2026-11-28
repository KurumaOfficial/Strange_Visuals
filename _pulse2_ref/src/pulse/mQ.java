package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

@kB(
   a = "Particles",
   b = "Создаёт частицы при выполнении условий",
   c = kz.VISUALS,
   d = "Выпускает частицы в одном из двух случаев, который выбирает `Условия`: при ударе по живому существу (кроме себя) или когда у игрока срабатывает тотем. Вне этих событий ничего не появляется. По умолчанию действуют общие настройки: `Тип частиц`, `Количество`, `Размер`, `Цвет`, `Градиент`. Галка `Индивидуальные настройки` задаёт отдельные для удара и тотема. На слабом компьютере клиент сам уменьшает количество частиц."
)
public class mQ extends kA {
   private final qJ c;
   private final qG d;
   private final qz g;
   private final qJ h;
   private final qG i;
   private final qG j;
   private final qH k;
   private final qH l;
   private final qH m;
   private final qH n;
   private final qH o;
   private final qH p;
   private final qH q;
   private final qL r;
   private final qz s;
   private final qA t;
   private final qJ u;
   private final qG v;
   private final qG w;
   private final qH x;
   private final qH y;
   private final qH z;
   private final qH A;
   private final qL B;
   private final qz C;
   private final qA D;
   private final qJ E;
   private final qG F;
   private final qG G;
   private final qH H;
   private final qH I;
   private final qH J;
   private final qH K;
   private final qL L;
   private long M;
   private Vec3 N;
   private boolean O;
   private LivingEntity P;

   public mQ() {
      this.compiled$init$5e8b4fba$1479();
   }

   @EventHandler
   public native void a(bP var1);

   @EventHandler
   public native void a(cq var1);

   @EventHandler
   public native void a(bW var1);

   private native int a(String var1);

   private native float b(String var1);

   private native int c(String var1);

   private native double d(String var1);

   private native String e(String var1);

   private native Identifier g(String var1);

   @Override
   public native void a(jb.a var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mQ.class, 1386);
   }
}
