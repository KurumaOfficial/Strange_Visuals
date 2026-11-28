package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Crosshair",
   b = "Настраивает отображение прицела",
   c = kz.VISUALS,
   d = "Меняет прицел в игре. Выбор активного прицела задаётся строкой «Прицел» в панели модуля, а рисовать свои прицелы можно в редакторе меню. Показывается только от первого лица. `Динамический` раздвигает прицел после удара и сводит его по мере перезарядки атаки. `Менять цвет при наводке` красит прицел в красный, когда он наведён на живое существо. Пока в редакторе открыт предпросмотр «В игре», прицел рисует меню, а не модуль."
)
public class mz extends kA {
   public static final Color c;
   private static final int d = 4;
   private final nl g;
   private final qz h;
   private final qz i;
   private final qH j;
   private final qH k;
   private final qH l;
   private final qz m;
   private final qz n;
   private final qL o;

   public mz() {
      this.compiled$init$5e8b4fe3$1455();
   }

   public native nl p();

   @EventHandler(
      priority = -200
   )
   private native void a(ck var1);

   public native void a(PoseStack var1, nk var2, float var3);

   public native int a(float var1);

   public native Color c(boolean var1);

   private native String q();

   private native nk r();

   private static native void a(boolean[] var0, int var1, int var2);

   private static native boolean b(boolean[] var0, int var1, int var2);

   private static native boolean c(boolean[] var0, int var1, int var2);

   private static native int a(int var0, int var1);

   private native boolean s();

   static {
      NativeMethodLookup.lookup(mz.class, 1364);
      compiled$clinit$5e8b4fe3();
   }
}
