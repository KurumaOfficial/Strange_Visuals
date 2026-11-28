package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import org.joml.Vector3f;
import org.joml.Vector3fc;

@kB(
   a = "World Customizer",
   b = "Настройка мира",
   c = kz.VISUALS,
   d = "Меняет мир: туман, небо и цветокоррекцию. `Убрать туман` полностью вырезает туман, включая туман Нижнего мира и слепоты. `Цвет` подкрашивает небо и туман, а его прозрачность задаёт силу подмены: 100% меняет цвет полностью. `Включить шейдер` добавляет анимированное небо, режим выбирается в `Режим`, а `Скорость` двигает его. `Включить цветокоррекцию` даёт `Оттенок`, `Vibrance` и `Exposure`. Выключение модуля перезагружает отрисовку мира."
)
public class mZ extends kA {
   private final qJ c;
   private final qz d;
   private final qz g;
   private final qz h;
   private final qH i;
   private final qJ j;
   private final qz k;
   private final qJ l;
   private final qL m;
   private static final String[] n;
   private final qJ o;
   private final qz p;
   private final qG q;
   private final qH r;
   private final qJ s;
   private final qz t;
   private final qA u;
   private final qH v;
   private final qH w;
   private float x;
   private long y;

   public mZ() {
      this.compiled$init$5e8b4fc3$1494();
   }

   public native boolean p();

   public native boolean q();

   public native boolean r();

   public native float s();

   public native float t();

   public native boolean u();

   public native int b(int var1);

   private static native int a(int var0, int var1, float var2);

   public native Vector3f a(Vector3fc var1);

   private native Color z();

   public native boolean v();

   public native int w();

   public native float x();

   public native float y();

   @EventHandler
   public native void a(co var1);

   private native float A();

   @Override
   public native void e();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mZ.class, 1400);
      compiled$clinit$5e8b4fc3();
   }
}
