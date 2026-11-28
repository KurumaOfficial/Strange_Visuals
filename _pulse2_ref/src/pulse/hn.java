package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.lang.reflect.Field;
import java.util.EnumMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MinecartItem;

public final class hn {
   private static final EnumMap<InteractionHand, hn.a> a;
   private static final EnumMap<InteractionHand, Float> b;
   private static final EnumMap<InteractionHand, Long> c;
   private static final EnumMap<InteractionHand, Float> d;
   private static final EnumMap<InteractionHand, Float> e;
   private static final float f = 0.65F;
   private static final BlockModelRenderState g;
   private static BlockModelResolver h;
   private static final float i = (float) Math.PI;
   private static int j;
   private static Field k;

   private hn() {
   }

   public static native boolean a(ItemStack var0);

   public static native boolean a(ItemStack var0, InteractionHand var1, PoseStack var2, SubmitNodeCollector var3, int var4);

   private static native BlockModelRenderState a(Minecraft var0);

   public static native boolean a(BlockModelRenderState var0);

   private static native boolean b(ItemStack var0);

   private static native boolean c(ItemStack var0);

   private static native EntityType<?> a(MinecartItem var0);

   private static native void a(InteractionHand var0, PoseStack var1, SubmitNodeCollector var2, Minecraft var3, int var4);

   private static native void a(PoseStack var0, SubmitNodeCollector var1, Object var2, AbstractMinecart var3, Minecraft var4, int var5);

   static {
      NativeMethodLookup.lookup(hn.class, 925);
      compiled$clinit$5e8b4f3c();
   }

   private static final class a {
      private Item a;
      private AbstractMinecart b;
      private AbstractMinecart c;

      native AbstractMinecart a(MinecartItem var1, ItemStack var2, Minecraft var3);

      native AbstractMinecart a();

      private native AbstractMinecart a(Minecraft var1, ItemStack var2, AbstractMinecart var3);

      static {
         NativeMethodLookup.lookup(hn.a.class, 924);
      }
   }
}
