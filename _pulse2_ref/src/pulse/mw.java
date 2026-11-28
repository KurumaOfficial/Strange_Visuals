package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

@kB(
   a = "Block Overlay",
   b = "Красиво выделяет блок на который наведен игрок",
   c = kz.VISUALS,
   d = "Выделяет блок, на который наведён прицел: рисует контур и заливку, а стандартная рамка блока заменяется. Настройки: `Обводка` с `Толщина линий`; `Заливка` с типом `Обычная` и `Прозрачность заливки` или типом `Шейдер` с видами Небула, Звёзды, Паутина и Плазма; `Режим анимации` (Нет, Пульсация, Волна); `Цвет`. Работает только в мире, когда блок под прицелом. Команды в чат не отправляет."
)
public class mw extends kA {
   private final qJ c;
   private final qz d;
   private final qH g;
   private final qJ h;
   private final qz i;
   private final qG j;
   private final qH k;
   private final qG l;
   private final qH m;
   private final qH n;
   private final qJ o;
   private final qG p;
   private final qJ q;
   private final qL r;
   private static final double s = 0.002;
   private RenderType t;
   private boolean u;
   private boolean v;
   private BlockPos w;
   private BlockState x;
   private double y;
   private double z;
   private double A;

   public mw() {
      this.compiled$init$5e8b4fe0$1451();
   }

   @EventHandler
   public native void a(bR var1);

   public native void p();

   private native void a(PoseStack var1, BlockPos var2, BlockState var3, double var4, double var6, double var8);

   private native void a(PoseStack var1, AABB var2, Color var3);

   private native void b(PoseStack var1, AABB var2, Color var3);

   private native void a(PoseStack var1, AABB var2, Color var3, float var4);

   private static native void a(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11
   );

   private native void b(PoseStack var1, AABB var2, Color var3, float var4);

   private native RenderType a(String var1);

   private native void a(RenderType var1, PoseStack var2, AABB var3, Color var4);

   private static native void a(
      VertexConsumer var0,
      Matrix4f var1,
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
      float var16,
      float var17,
      float var18
   );

   private static native void b(
      VertexConsumer var0,
      Matrix4f var1,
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
      float var16,
      float var17,
      float var18
   );

   private static native void a(
      VertexConsumer var0,
      Matrix4f var1,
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
      float var16,
      float var17
   );

   private native AABB a(AABB var1, Vec3 var2, float var3);

   private native AABB a(AABB var1, double var2);

   private native Color q();

   static {
      NativeMethodLookup.lookup(mw.class, 1360);
   }
}
