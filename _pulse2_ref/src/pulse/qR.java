package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONString;

final class qR {
   private static final EquipmentSlot[] a;
   private static final String[] b;
   private static final int c = 12;
   private static final Map<Item, Character> d;

   private qR() {
   }

   static native double a(double var0);

   static native double b(double var0);

   static native JSONArray a(Vec3 var0);

   static native String a(ItemStack var0);

   static native Object a(Component var0);

   static native JSONObject a(ItemStack var0, String var1, boolean var2);

   static native JSONArray a(LivingEntity var0, boolean var1);

   static native String a(LivingEntity var0);

   private static native char b(ItemStack var0);

   static native JSONObject a(Player var0, boolean var1);

   static native JSONObject a(Minecraft var0, qT var1, boolean var2);

   static {
      NativeMethodLookup.lookup(qR.class, 1687);
      compiled$clinit$5e8b5037();
   }

   static final class a implements JSONString {
      private final Component a;
      private final Provider b;
      private volatile String c;

      a(Component var1, Provider var2) {
         this.compiled$init$68f82334$1813(var1, var2);
      }

      public native String toJSONString();

      @Override
      public native String toString();

      static {
         NativeMethodLookup.lookup(qR.a.class, 1686);
      }
   }
}
