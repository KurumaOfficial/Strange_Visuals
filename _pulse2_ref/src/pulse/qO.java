package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.objects.Object2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.json.JSONArray;
import org.json.JSONObject;

final class qO {
   private static final String[] a;
   private static final int b = 0;
   private static final int c = 1;
   private static final int d = 2;
   private static final int e = 3;
   private static final int f = 4;
   private static final int g = 5;
   private static final int h = 6;
   private static final int i = 7;
   private static final int j = 8;
   private static final int k = 9;
   private static final int l = 10;
   private static final int m = 11;
   private static final double n = 10.0;
   private static final int o = 2;
   private static final Set<String> p;
   private static final Set<String> q;
   private static final long r = 5000L;
   private static final long s = 30000L;
   private static final int t = 64;
   private static final int u = 256;
   private final qQ v;
   private final double[] w;
   private boolean x;
   private double y;
   private double z;
   private double A;
   private boolean B;
   private ResourceKey<Level> C;
   private boolean D;
   private int E;
   private int F;
   private int G;
   private int H;
   private float I;
   private int J;
   private final Object2IntOpenHashMap<String> K;
   private final Object2IntOpenHashMap<String> L;
   private int M;
   private double N;
   private final Object2IntOpenHashMap<String> O;
   private final Object2DoubleOpenHashMap<String> P;
   private final Object2IntOpenHashMap<String> Q;
   private String R;
   private long S;
   private final Object2IntOpenHashMap<String> T;
   private final Object2IntOpenHashMap<String> U;
   private final Object2IntOpenHashMap<String> V;
   private final Object2IntOpenHashMap<String> W;
   private final Object2IntOpenHashMap<String> X;
   private final Object2IntOpenHashMap<String> Y;
   private final Object2IntOpenHashMap<String> Z;
   private final Object2IntOpenHashMap<String> aa;
   private final Object2IntOpenHashMap<String> ab;
   private final Object2IntOpenHashMap<String> ac;
   private final Object2IntOpenHashMap<String> ad;
   private static final Object2IntOpenHashMap<String> ae;
   private final JSONArray af;
   private final JSONArray ag;
   private final JSONArray ah;
   private final JSONArray ai;
   private final JSONArray aj;
   private long ak;
   private long al;
   private long am;
   private long an;
   private long ao;

   qO(qQ var1) {
      this.compiled$init$5e8b5034$1801(var1);
   }

   private static native Minecraft e();

   private native boolean c(String var1);

   native void a();

   native void b();

   native void a(LocalPlayer var1, long var2);

   native void a(Entity var1);

   native void a(ClientboundDamageEventPacket var1);

   private static native String b(Entity var0);

   native String a(long var1);

   native void a(ClientboundUpdateMobEffectPacket var1);

   native void a(ClientboundTakeItemEntityPacket var1);

   native void a(Player var1, ItemStack var2);

   native void a(ItemStack var1, boolean var2);

   native void a(int var1, int var2, int var3, ContainerInput var4, Player var5);

   native void a(int var1, int var2, Player var3);

   native String a(BlockState var1);

   native String a(BlockState var1, BlockPos var2);

   native void a(String var1, String var2, BlockPos var3);

   native void a(ItemStack var1, BlockPos var2);

   native void a(ItemStack var1);

   private static native String b(ItemStack var0);

   native void a(String var1);

   private static native int f();

   private static native boolean a(String var0, String var1);

   static native void b(String var0);

   static native void c();

   native void d();

   private native void a(String var1, Object2IntOpenHashMap<String> var2);

   private native void a(String var1, String var2, JSONArray var3);

   private static native JSONArray a(JSONArray var0);

   private static native JSONObject a(Object2IntOpenHashMap<String> var0);

   static native JSONObject[] a(Object2IntOpenHashMap<String> var0, Object2IntOpenHashMap<String> var1);

   static {
      NativeMethodLookup.lookup(qO.class, 1676);
      compiled$clinit$5e8b5034();
   }
}
