package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;

@kB(
   a = "Hitbox Customizer",
   b = "Настраивает отображение хитбоксов сущностей",
   c = kz.VISUALS,
   d = "Меняет вид хитбоксов сущностей. `Режим обводки`: `Обычный` - обычная обводка, `Углы` - только уголки, их длину задаёт `Длина углов`. `Заполнять` добавляет заливку, `Линии взгляда` показывают направление взгляда, `Цвет` задаёт цвет. Работает только при включённом модуле. Серверных условий, рангов и других модулей в коде не требуется."
)
public class mJ extends kA {
   public final qG c;
   public final qH d;
   private final qz g;
   private final qz h;
   private final qJ i;
   private final qL j;
   private static final float k = 2.0F;
   private static final int l = 64;

   public mJ() {
      this.compiled$init$5e8b4fb3$1466();
   }

   public native boolean p();

   public native boolean q();

   public native Color r();

   public native boolean s();

   public native float t();

   public native void a(Entity var1, float var2);

   private static native void a(AABB var0, int var1, float var2);

   private static native void a(double var0, double var2, double var4, float var6, float var7, float var8, int var9);

   static {
      NativeMethodLookup.lookup(mJ.class, 1374);
   }
}
