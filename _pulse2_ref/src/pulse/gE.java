package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class gE {
   private static final gE a;
   private final gG b;
   private final gH c;
   private final gC d;
   private final gF e;

   private gE() {
      this.compiled$init$5e8b4ef4$943();
   }

   public static native gE a();

   public native void a(ResourceManager var1);

   public native void a(Minecraft var1);

   public native Identifier a(ItemStack var1, Player var2);

   public native gx a(Identifier var1);

   public native boolean a(ItemStack var1, LocalPlayer var2, HumanoidArm var3, PoseStack var4, SubmitNodeCollector var5, int var6, float var7, boolean var8);

   public native int a(Player var1, ItemStack var2);

   static {
      NativeMethodLookup.lookup(gE.class, 863);
      compiled$clinit$5e8b4ef4();
   }
}
