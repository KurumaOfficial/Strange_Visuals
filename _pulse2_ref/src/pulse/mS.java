package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.awt.Color;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix4f;

@kB(
   a = "See Invisible",
   b = "Помечает невидимых игроков без брони анимированным кругом на полу",
   c = kz.VISUALS,
   d = "Отмечает поблизости невидимых игроков без брони светящимся цветным кругом на полу с полупрозрачным свечением вверх. Метка плавно появляется и исчезает. Видна только тебе. Настройки: `Цвет` и `Прозрачность`, которые меняют и круг, и свечение. Своего персонажа и мёртвых игроков не отмечает. Условий по серверам или рангам в коде нет."
)
public class mS extends kA {
   private static final float c = 0.6F;
   private static final float d = 0.02F;
   private static final float g = 2.0F;
   private static final int h = 6;
   private final qJ i;
   private final qL j;
   private final qH k;
   private final Map<Player, Z> l;
   private double m;
   private long n;
   private static final float[] o;
   private static final float[] p;

   public mS() {
      this.compiled$init$5e8b4fbc$1481();
   }

   @EventHandler
   public native void a(ci var1);

   private native boolean a(Player var1);

   private native void a(VertexConsumer var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10);

   private native void b(VertexConsumer var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10);

   private native void a(VertexConsumer var1, Pose var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

   private static native void a(
      VertexConsumer var0, Pose var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   );

   private native Color p();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mS.class, 1388);
      compiled$clinit$5e8b4fbc();
   }
}
