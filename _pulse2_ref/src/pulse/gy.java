package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3f;

public final class gy {
   private static final Map<Identifier, gw> a;
   private static final Map<Identifier, gw> b;
   private static final Map<Identifier, Identifier> c;
   private static final Map<Identifier, Identifier> d;
   private static final Map<Identifier, List<gy.a>> e;

   private gy() {
   }

   public static native void a(ResourceManager var0);

   public static native gw a(Identifier var0);

   public static native Identifier b(Identifier var0);

   public static native Identifier c(Identifier var0);

   public static native Identifier a(ItemStack var0, Player var1);

   public static native Collection<Identifier> a();

   public static native gw d(Identifier var0);

   private static native void b(ResourceManager var0);

   private static native void c(ResourceManager var0);

   private static native gw a(JsonObject var0);

   private static native gw b(JsonObject var0);

   private static native void a(JsonArray var0, String var1, Map<String, Vector3f> var2, Map<String, String> var3, Map<Integer, String> var4, gw var5);

   private static native Vector3f a(JsonObject var0, String var1, Vector3f var2);

   private static native void d(ResourceManager var0);

   private static native Identifier a(String var0);

   private static native boolean a(Player var0, ItemStack var1, Identifier var2);

   static {
      NativeMethodLookup.lookup(gy.class, 844);
      compiled$clinit$5e8b4f28();
   }

   private static final class a {
      private final Identifier a;
      private final Identifier b;

      private a(Identifier var1, Identifier var2) {
         this.compiled$init$68f429e5$924(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(gy.a.class, 843);
      }
   }
}
