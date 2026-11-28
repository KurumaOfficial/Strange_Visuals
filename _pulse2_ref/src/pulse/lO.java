package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Zoom",
   b = "Плавный зум с регулировкой колесиком мыши",
   c = kz.UTILITIES,
   d = "Приближает картинку, пока зажата `Кнопка зума` (по умолчанию C). Колесо мыши во время зажатия меняет силу зума, а `Стартовый FOV` (по умолчанию 50, от 5 до 120) задаёт, насколько приблизить сразу. Чувствительность мыши уменьшается вместе с приближением. Пока зум зажат, выбранный слот хотбара не меняется. Если открыт чат, инвентарь или другое меню, зум не работает и отпускается."
)
public class lO extends kA {
   private final qF g;
   private final qH h;
   private double i;
   private double j;
   private double k;
   private double l;
   private double m;
   private boolean n;
   private boolean o;
   private int p;
   private int q;
   private long r;
   private static final double s = 0.02;
   public static volatile boolean c;
   public static volatile double d;
   private long t;

   public lO() {
      this.compiled$init$5e8b4f99$1407();
   }

   @Override
   public native void e();

   @Override
   public native void f();

   private native void q();

   @EventHandler
   public native void a(cm var1);

   @EventHandler
   public native void a(cb var1);

   @EventHandler
   public native void a(ce var1);

   private native double a(double var1, double var3, double var5);

   private native boolean b(double var1, double var3, double var5);

   static {
      NativeMethodLookup.lookup(lO.class, 1320);
      compiled$clinit$5e8b4f99();
   }
}
