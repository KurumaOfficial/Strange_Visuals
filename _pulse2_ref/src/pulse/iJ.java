package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStackTemplate;
import org.json.JSONObject;

public final class iJ {
   private static final List<AdvancementHolder> a;
   private static boolean b;

   private iJ() {
   }

   public static native void a(JSONObject var0);

   public static native void a(int var0);

   private static native AdvancementType a(String var0, String var1);

   private static native ItemStackTemplate a(String var0);

   private static native void a(Minecraft var0, AdvancementHolder var1);

   private static native String b(String var0);

   static {
      NativeMethodLookup.lookup(iJ.class, 1089);
      compiled$clinit$5e8b4f37();
   }
}
