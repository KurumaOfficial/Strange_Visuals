package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;

final class gF {
   native boolean a(ItemStack var1, LocalPlayer var2, HumanoidArm var3, PoseStack var4, SubmitNodeCollector var5, int var6, float var7, boolean var8);

   static {
      NativeMethodLookup.lookup(gF.class, 864);
   }
}
