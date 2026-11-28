package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Matrix4f;

@kB(
   a = "Fog Blur",
   b = "Размывает дальние пиксели мира по глубине, создавая эффект тумана",
   c = kz.VISUALS,
   d = "Размывает всё, что дальше заданного расстояния, создавая туман, и работает только в мире: рука и эффекты клиента остаются резкими. Главные настройки: `Дистанция тумана` задаёт, с какого расстояния начинается размытие, `Сила размытия` от 1 до 20, `Цвет` задаёт подкраску дали, где прозрачность цвета определяет силу подкраски. Если `Цвет` следует за цветом клиента, подкраска слабее. Отдельных условий по серверу или рангу нет."
)
public class mD extends kA {
   private static final float c = 0.3F;
   private final qH d;
   private final qH g;
   private final qL h;

   public mD() {
      this.compiled$init$5e8b4fad$1459();
   }

   public native void a(Matrix4f var1, Matrix4f var2);

   public native void p();

   static {
      NativeMethodLookup.lookup(mD.class, 1368);
   }
}
