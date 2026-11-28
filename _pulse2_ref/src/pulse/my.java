package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Quaternionf;

@kB(
   a = "China Hat",
   b = "Отображает шляпу на голове игрока: китайскую или ведьмину",
   c = kz.VISUALS,
   d = "Рисует шляпу на голове вашего персонажа. `Форма` - «Китайская» (конус) или «Ведьмы» (широкие поля и высокая тулья). `Высота`, `Прозрачность` и `Обводка` меняют внешний вид, цвет задаётся настройкой `Цвет`. Если на голове надет шлем или другой предмет брони, шляпа опускается ниже. Шляпа видна только вам: другим игрокам она не отображается, так как это чисто локальный эффект."
)
public class my extends kA {
   private final qG c;
   private final qH d;
   private final qH g;
   private final qz h;
   private final qJ i;
   private final qL j;
   private static final float k = 0.06981317F;
   private static final float l = (float) Math.PI;
   private static final int m = 180;
   private static final float n = 0.0055555557F;
   private final float[] o;
   private final Quaternionf p;
   private final Quaternionf q;
   private float[] r;
   private int s;
   private Pose t;
   private double u;
   private boolean v;
   private static final int w = 48;
   private static final int x = 16;

   public my() {
      this.compiled$init$5e8b4fe2$1454();
   }

   @EventHandler
   public native void a(bW var1);

   @EventHandler
   public native void a(cj var1);

   @EventHandler
   public native void a(ct var1);

   private native void a(oK var1, Pose var2, float var3, float var4, Color var5);

   private static native void a(
      VertexConsumer var0,
      Pose var1,
      float[] var2,
      float[] var3,
      float[] var4,
      float[] var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   );

   private static native void a(VertexConsumer var0, Pose var1, float[] var2, float var3);

   private static native void a(float[] var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8);

   private static native float a(float var0);

   private native float a(LivingEntity var1);

   private native Color p();

   static {
      NativeMethodLookup.lookup(my.class, 1363);
   }
}
