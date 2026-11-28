package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class gW {
   private static final BlockPos a;
   private static final EnumMap<InteractionHand, Float> b;
   private static final EnumMap<InteractionHand, Long> c;
   private static final Map<Block, BlockEntity> d;
   private static float e;

   private gW() {
   }

   public static native boolean a(ItemStack var0);

   public static native boolean a(ItemStack var0, InteractionHand var1, PoseStack var2, SubmitNodeCollector var3, int var4);

   static native boolean a(BlockState var0, float var1, PoseStack var2, SubmitNodeCollector var3, int var4);

   private static native boolean b(ItemStack var0);

   private static native BlockState c(ItemStack var0);

   private static native BlockEntity a(BlockState var0);

   static {
      NativeMethodLookup.lookup(gW.class, 888);
      compiled$clinit$5e8b4f06();
   }
}
