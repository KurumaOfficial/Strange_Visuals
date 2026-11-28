package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class gR {
   private static final String a = "beryl";
   private static final EnumMap<InteractionHand, gR.a> b;
   private static final EnumMap<InteractionHand, Float> c;
   private static final EnumMap<InteractionHand, Long> d;
   private static final float e = 0.6F;
   private static final float f = (float) Math.PI;

   private gR() {
   }

   public static native boolean a(ItemStack var0);

   public static native boolean a(ItemStack var0, InteractionHand var1, PoseStack var2, SubmitNodeCollector var3, int var4);

   private static native EntityType<?> a(BoatItem var0);

   private static native EntityType<?> a(EntityType<?> var0);

   private static native boolean b(ItemStack var0);

   private static native void a(InteractionHand var0, EntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, Minecraft var4, gX.a var5, int var6);

   private static native gX.a c(ItemStack var0);

   private static native void a(EntityRenderState var0, PoseStack var1);

   private static native void a(EntityRenderState var0, PoseStack var1, boolean var2);

   private static native void b(EntityRenderState var0, PoseStack var1);

   static {
      NativeMethodLookup.lookup(gR.class, 879);
      compiled$clinit$5e8b4f01();
   }

   private static final class a {
      private Item a;
      private AbstractBoat b;
      private AbstractBoat c;

      native AbstractBoat a(BoatItem var1, ItemStack var2, Minecraft var3);

      native AbstractBoat a();

      private native AbstractBoat a(Minecraft var1, BoatItem var2, AbstractBoat var3);

      static {
         NativeMethodLookup.lookup(gR.a.class, 878);
      }
   }
}
