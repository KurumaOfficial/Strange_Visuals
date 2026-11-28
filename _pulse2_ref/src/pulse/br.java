package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class br extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final String[] a;
   private static final List<bp> b;
   private final bs c;

   public br(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
      this.compiled$init$5e8b4e86$293(var1);
   }

   public native void a(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6);

   private native AbstractClientPlayer a(Minecraft var1, int var2);

   private native List<bp> a(AbstractClientPlayer var1);

   static {
      NativeMethodLookup.lookup(br.class, 254);
      compiled$clinit$5e8b4e86();
   }
}
