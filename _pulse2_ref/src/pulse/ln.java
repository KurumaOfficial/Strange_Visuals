package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

@kB(
   a = "FC Helper",
   b = "Предпросмотр зоны действия донат-предметов",
   c = kz.UTILITIES,
   d = "Показывает зоны действия донат-предметов, когда они в основной или левой руке: шаровой молнии, кома слизи, черепашьего захвата, паутины судьбы, стана и магнитного шара. Каждая зона обводится рамкой: зелёной, если в ней есть чужой игрок (друзья не учитываются), и белой, если нет. У шаровой молнии зелёный цвет означает игрока с элитрами. Для каждого предмета есть отдельный переключатель. Ничего за игрока не делает."
)
public class ln extends kA {
   private final qz c;
   private final qz d;
   private final qz g;
   private final qz h;
   private final qz i;
   private final qz j;

   public ln() {
      this.compiled$init$5e8b4fb8$1368();
   }

   @EventHandler
   public native void a(ci var1);

   private native void a(PoseStack var1, float var2);

   private native void b(PoseStack var1, float var2);

   private native void a(PoseStack var1);

   private native void b(PoseStack var1);

   private native void c(PoseStack var1, float var2);

   private native void d(PoseStack var1, float var2);

   private native Vec3 a(float var1);

   private native boolean a(AABB var1);

   private native boolean b(AABB var1);

   private native boolean a(List<BlockPos> var1);

   static {
      NativeMethodLookup.lookup(ln.class, 1279);
   }
}
