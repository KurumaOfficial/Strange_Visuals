package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;

@kB(
   a = "Nimb",
   b = "Отображает нимб над головой игрока",
   c = kz.VISUALS,
   d = "Рисует светящийся нимб над головой вашего персонажа; нимб появляется только над вами, у других игроков его нет. Если на голове надет шлем, нимб автоматически опускается ниже. Настройка `Толщина кольца` задаёт ширину кольца, `Внутренний радиус` размер внутренней окружности, `Высота` положение над головой. Цвет задаётся настройкой `Цвет`, и прозрачность цвета гасит нимб целиком."
)
public class mO extends kA {
   private final qH c;
   private final qH d;
   private final qH g;
   private final qJ h;
   private final qL i;
   private static final int j = 72;
   private static final float[] k;
   private static final float[] l;

   public mO() {
      this.compiled$init$5e8b4fb8$1477();
   }

   @EventHandler
   public native void a(cj var1);

   private static native void a(VertexConsumer var0, Pose var1, float var2, float var3, float var4, float var5, float var6, float var7);

   private static native void a(
      VertexConsumer var0,
      Pose var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14
   );

   private static native void a(
      VertexConsumer var0,
      Pose var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   );

   private native float a(LivingEntity var1);

   private native Color p();

   static {
      NativeMethodLookup.lookup(mO.class, 1385);
      compiled$clinit$5e8b4fb8();
   }
}
