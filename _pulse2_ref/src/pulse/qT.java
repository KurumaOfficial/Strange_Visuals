package pulse;

import aethereal.NativeMethodLookup;
import java.util.Comparator;
import java.util.IdentityHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.pulse.mixin.accessor.PlayerListHudAccessor;

final class qT {
   static final int a = 500;
   static final int b = 32;
   private static final long c = 5000L;
   private static final long d = 600000L;
   private static final Comparator<PlayerScoreEntry> e;
   private String f;
   private long g;
   private IdentityHashMap<PlayerInfo, qT.a> h;
   private IdentityHashMap<PlayerInfo, qT.a> i;
   private String j;
   private long k;
   private String l;
   private long m;
   private String n;
   private String o;
   private long p;
   private static final long q = -3750763034362895579L;

   qT() {
      this.compiled$init$5e8b5039$1824();
   }

   native void a();

   native String a(Minecraft var1);

   native String b(Minecraft var1);

   private static native long a(long var0, String var2);

   private static native long a(long var0);

   private static native PlayerListHudAccessor f(Minecraft var0);

   native JSONObject a(Minecraft var1, qP var2, boolean var3);

   native JSONObject a(Minecraft var1, boolean var2, boolean var3);

   native JSONObject c(Minecraft var1);

   private static native JSONObject a(Minecraft var0, DisplaySlot var1);

   native JSONArray d(Minecraft var1);

   native JSONArray a(Minecraft var1, int var2, boolean var3);

   static native JSONObject e(Minecraft var0);

   static {
      NativeMethodLookup.lookup(qT.class, 1696);
      compiled$clinit$5e8b5039();
   }

   private static final class a {
      Component a;
      PlayerTeam b;
      Component c;
      Component d;
      long e;
   }
}
