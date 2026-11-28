package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;

@kB(
   a = "Hit Range",
   b = "Рисует на полу под игроками круг радиусом атаки: зелёный - есть досягаемая цель, красный - нет",
   c = kz.VISUALS,
   d = "Рисует круг на полу под каждым игроком с радиусом его дальности удара: зелёный, если в этом радиусе есть другой живой игрок, которого можно ударить, и красный, если нет. Свой круг и чужие включаются отдельно, чужие видны только рядом. Невидимые игроки без полной брони круга не получают. Главные настройки: `Цель в радиусе`, `Нет цели`, `Толщина линии`, `Заливка`. Команд и денег не касается."
)
public class mI extends kA {
   private final qz c;
   private final qz d;
   private static final double g = 10.0;
   private final qJ h;
   private final qz i;
   private final qH j;
   private final qH k;
   private final qH l;
   private final qJ m;
   private final qA n;
   private final qA o;

   public mI() {
      this.compiled$init$5e8b4fb2$1465();
   }

   @EventHandler
   public native void a(ci var1);

   private native void a(VertexConsumer var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10);

   private native double a(Player var1);

   private native boolean a(Player var1, double var2, List<Player> var4);

   static {
      NativeMethodLookup.lookup(mI.class, 1373);
   }
}
