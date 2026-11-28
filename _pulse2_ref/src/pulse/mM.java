package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

@kB(
   a = "Kill Effect",
   b = "Шейдерный 3D-эффект при убийстве",
   c = kz.VISUALS,
   d = "Показывает эффект в месте гибели цели, по которой вы ударили: игрока, животного или моба. Эффект выбирается в `Эффект` из двенадцати вариантов, например «Молния», «Сгорание», «Заморозка» или «Тюремное царство». Кого считать целью, задаётся в `Срабатывать на`, по умолчанию только игроки; `Только в незеритовой броне` оставляет эффект лишь для игроков, на которых надет хотя бы один предмет незеритовой брони. `Звуки` и `Громкость` управляют звуками эффекта, а `Звёздный залп` добавляет вспышку звёзд. Цвета меняются настройками, которые появляются под выбранным эффектом."
)
public class mM extends kA {
   private static final String c = "Игроки";
   private static final String d = "Животные";
   private static final String g = "Мобы";
   private final qJ h;
   private final qG i;
   private final qA j;
   private final qA k;
   private final qA l;
   private final qA m;
   private final qA n;
   private final qA o;
   private final qA p;
   private final qG q;
   private final qA r;
   private final qJ s;
   private final qz t;
   private final qH u;
   private final qJ v;
   private final qG w;
   private final qz x;
   private final qJ y;
   private final qz z;
   private final qA A;
   private final List<mM.a> B;
   private final py C;
   private Entity D;
   private long E;
   private static final long F = 5000L;
   private static boolean G;
   private static final EquipmentSlot[] H;

   public mM() {
      this.compiled$init$5e8b4fb6$1475();
   }

   @EventHandler
   private native void a(bP var1);

   private static native boolean a(LivingEntity var0);

   @EventHandler
   public native void a(cr var1);

   public native boolean a(Entity var1);

   @EventHandler
   public native void a(ci var1);

   private native void a(LevelRenderContext var1);

   private static native float a(float var0, int var1);

   private native void a(PoseStack var1, Vec3 var2, mM.a var3, float var4, Color var5);

   private native void a(
      PoseStack var1,
      Vec3 var2,
      VertexConsumer var3,
      double var4,
      double var6,
      double var8,
      float var10,
      float var11,
      boolean var12,
      float var13,
      float var14,
      float var15,
      float var16,
      int var17
   );

   private native void a(
      PoseStack var1,
      Vec3 var2,
      VertexConsumer var3,
      double var4,
      double var6,
      double var8,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      int var15
   );

   private native void c(Entity var1);

   private static native qn.d a(String var0);

   private static native py.e b(String var0);

   private native Color c(String var1);

   private native Color d(String var1);

   private static native float e(String var0);

   private native void a(mM.a var1);

   private native void p();

   private native void a(double var1, double var3, double var5, SoundEvent var7, SoundSource var8, float var9, float var10);

   private native void a(double var1, double var3, double var5, Holder<SoundEvent> var7, SoundSource var8, float var9, float var10);

   private native double a(Entity var1, double var2);

   private native void a(double var1, double var3, double var5);

   private static native float a(float var0, float var1);

   private native double b(double var1, double var3, double var5);

   private native void a(PoseStack var1, Vec3 var2, mM.a var3, float var4);

   private native void a(
      PoseStack var1,
      Vec3 var2,
      mM.a var3,
      oK var4,
      RenderType var5,
      double var6,
      double var8,
      double var10,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17
   );

   private native void a(PoseStack var1, Vec3 var2, double var3, double var5, double var7, float var9, LivingEntity var10, float var11);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mM.class, 1383);
      compiled$clinit$5e8b4fb6();
   }

   private static class a {
      final double a;
      final double b;
      final double c;
      final double d;
      final long e;
      final int f;
      final String g;
      final LivingEntity h;
      final float i;
      final float j;
      final float k;
      final float l;
      final float m;
      final py.a n;
      final LivingEntity o;
      pG p;
      pK q;
      qn r;
      boolean s;

      a(
         double var1,
         double var3,
         double var5,
         double var7,
         int var9,
         String var10,
         LivingEntity var11,
         float var12,
         float var13,
         float var14,
         float var15,
         float var16,
         py.a var17,
         LivingEntity var18
      ) {
         this.compiled$init$68f63ef3$1474(var1, var3, var5, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
      }

      native void a();

      native float b();

      native boolean c();

      static {
         NativeMethodLookup.lookup(mM.a.class, 1382);
      }
   }
}
