package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

@kB(
   a = "Custom Hand",
   b = "Настраивает отображение руки игрока",
   c = kz.VISUALS,
   d = "Меняет вид руки от первого лица. `Анимация` задаёт движение при ударе, `Скорость анимации` и `Сила взмаха` его усиливают. `Шейдер`, `Обводка` и `След руки` добавляют цветное свечение и шлейф за рукой. Положение и размер рук действуют даже при выключенном модуле. Если включён Hand Animations, рука рисуется им, и анимации этого модуля к ней не применяются."
)
public class mB extends kA {
   public final qG c;
   public final qH d;
   public final qH g;
   private final qJ z;
   public final qz h;
   public final qz i;
   public final qG j;
   public final qz k;
   public final qH l;
   public final qH m;
   public final qH n;
   public final qH o;
   public final qz p;
   public final qL q;
   private final qJ A;
   public final qH r;
   public final qH s;
   public final qH t;
   public final qH u;
   private final qJ B;
   public final qH v;
   public final qH w;
   public final qH x;
   public final qH y;

   public mB() {
      this.compiled$init$5e8b4fab$1457();
   }

   public native void a(PoseStack var1, float var2, Runnable var3, boolean var4);

   public native boolean p();

   public native qH c(boolean var1);

   public native qH d(boolean var1);

   public native qH e(boolean var1);

   public native qH f(boolean var1);

   public native float g(boolean var1);

   public native int q();

   public native Color r();

   static {
      NativeMethodLookup.lookup(mB.class, 1366);
   }
}
