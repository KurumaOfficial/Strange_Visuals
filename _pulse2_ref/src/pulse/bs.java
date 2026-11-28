package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.phys.Vec3;

public class bs {
   private static bs a;
   private final bf b;
   private final bt c;
   private static final long d = 10000L;
   private final Map<Integer, Vec3> e;
   private final Map<Integer, Long> f;
   private static final float g = 180.0F / (float)Math.PI;

   public bs() {
      this.compiled$init$5e8b4e87$294();
   }

   public static native bs a();

   public native void a(bp var1, AbstractClientPlayer var2, PoseStack var3, SubmitNodeCollector var4, int var5, PlayerModel var6, float var7);

   private native float a(bp var1, PlayerModel var2);

   private native void a(ModelPart var1);

   public native void b();

   private native boolean a(AbstractClientPlayer var1);

   static {
      NativeMethodLookup.lookup(bs.class, 256);
   }
}
