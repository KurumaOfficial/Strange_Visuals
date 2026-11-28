package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

@kB(
   a = "Body Glow",
   b = "Глоу на энтити",
   c = kz.VISUALS,
   d = "Рисует мягкое свечение вокруг тела живых существ: игроков, мобов и других сущностей, которые видны на экране. Настройки: `Размер` (от 1.5 до 3.0) задаёт ширину свечения, `Прозрачность` от 0 до 1 задаёт яркость, `Цвет` меняет цвет свечения. Невидимые существа без свечения. Если свечения не видно, проверь, что `Прозрачность` не стоит на нуле. Особых условий, серверов или рангов модуль не требует."
)
public class mx extends kA {
   private static final Identifier c;
   private final qH d;
   private final qH g;
   private final qJ h;
   private final qL i;
   private final List<mx.a> j;

   public mx() {
      this.compiled$init$5e8b4fe1$1453();
   }

   @EventHandler
   public native void a(cj var1);

   private static native int a(float[] var0, int var1, Matrix4f var2, Vector3f var3, float var4, float var5, float var6);

   private native Color p();

   static {
      NativeMethodLookup.lookup(mx.class, 1362);
      compiled$clinit$5e8b4fe1();
   }

   private record a() {
      private final Vector3f a;
      private final float b;
      private final float c;

      private a(Vector3f var1, float var2, float var3) {
         this.compiled$init$68f6e05e$1452(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vector3f a();

      public native float b();

      public native float c();

      static {
         NativeMethodLookup.lookup(mx.a.class, 1361);
      }
   }
}
