package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateAdvancementsPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.json.JSONArray;
import org.json.JSONObject;

@io(
   a = true
)
public class qQ extends in {
   private static final int b = 32;
   private static final int c = 24;
   private static final long d = 5000L;
   private static final long e = 3000L;
   private static final long f = 10000L;
   private static final long g = 400L;
   private static final long h = 3000L;
   private static final long i = 600000L;
   private static final int j = 64;
   private static final int k = 54;
   private static final Pattern l;
   private static volatile qQ m;
   private final qS n;
   final qT a;
   private final qM o;
   private final qO p;
   private volatile String q;
   private String r;
   private String s;
   private boolean t;
   private long u;
   private long v;
   private long w;
   private long x;
   private long y;
   private long z;
   private long A;
   private boolean B;
   private int C;
   private static volatile String D;
   private static volatile long E;
   private static volatile String F;
   private static volatile String G;
   private final Object2IntOpenHashMap<String> H;
   private final Object2IntOpenHashMap<String> I;
   private final Object2IntOpenHashMap<String> J;
   private String K;
   private static final long L = 1000L;
   private static final int M = 256;
   private final ArrayDeque<qQ.e> N;
   private qQ.e O;
   private qQ.e P;
   private int Q;
   private Player R;
   private InteractionHand S;
   private final ArrayDeque<qQ.b> T;
   private String U;
   private long V;
   private final Map<String, qQ.g> W;
   private static final Pattern X;
   private Set<String> Y;
   private long Z;
   private Screen aa;
   private long ab;
   private boolean ac;
   private final Int2ObjectOpenHashMap<qQ.f> ad;
   private long ae;
   private boolean af;
   private long ag;
   private LocalPlayer ah;
   private static final ConcurrentLinkedQueue<qQ.d> ai;
   private final Set<String> aj;
   private static final ConcurrentLinkedQueue<qQ.c> ak;
   private final List<qQ.a> al;
   private final long[] am;
   private final double[] an;
   private final double[] ao;
   private final double[] ap;
   private int aq;
   private int ar;
   private AbstractContainerMenu as;
   private String at;
   private String au;
   private String av;
   private Object2IntOpenHashMap<String> aw;
   private static final int ax = 150;
   private int ay;
   private int az;

   public qQ() {
      this.compiled$init$5e8b5036$1812();
   }

   @Override
   public native void a();

   private static native qQ e();

   private native void a(Throwable var1);

   private static native Minecraft f();

   private native qP g();

   native qP d();

   private native boolean h();

   private native int i();

   private static native String j();

   private native void a(long var1);

   private native void a(String var1, String var2, boolean var3, long var4);

   private native void k();

   native void a(String var1, JSONObject var2, boolean var3);

   @EventHandler(
      priority = 200
   )
   private native void a(bX var1);

   @EventHandler(
      priority = 200
   )
   private native void a(bY var1);

   @EventHandler(
      priority = 200
   )
   private native void a(cs var1);

   @EventHandler(
      priority = 200
   )
   private native void a(bP var1);

   @EventHandler(
      priority = 200
   )
   private native void a(bU var1);

   @EventHandler(
      priority = 200
   )
   private native void a(ca var1);

   @EventHandler
   private native void a(cr var1);

   private native void m();

   private native void n();

   private native void b(long var1);

   private static native boolean a(Minecraft var0, BlockPos var1, BlockState var2, boolean var3);

   private native void a(qQ.e var1);

   private static native JSONObject a(Object2IntOpenHashMap<String> var0);

   private native JSONObject c(boolean var1);

   private native void d(boolean var1);

   private native void a(Minecraft var1);

   private native void c(long var1);

   private native void b(Component var1);

   private native void b(Minecraft var1);

   private native String f(String var1);

   private native qQ.a a(String var1, int[] var2);

   private native void a(qQ.a var1, String var2, String var3, int var4, boolean var5);

   private native void a(Minecraft var1, qQ.a var2, int var3);

   private native JSONArray o();

   native JSONObject a(String var1, long var2, long var4);

   private native boolean g(String var1);

   private static native boolean a(char var0);

   public static native void a(Component var0, boolean var1);

   public static native void a(String var0, Component var1);

   public static native void a(ClientboundPlayerCombatKillPacket var0);

   public static native void a(ClientboundEntityEventPacket var0);

   public static native void a(ClientboundDamageEventPacket var0);

   public static native void a(ClientboundUpdateAdvancementsPacket var0);

   public static native void a(Component var0);

   public static native void a(String var0, String var1);

   public static native void a(Player var0, Entity var1, InteractionHand var2);

   public static native void a(BlockPos var0);

   public static native void b(boolean var0);

   public static native void a(Player var0, InteractionHand var1, BlockHitResult var2);

   public static native void a(InteractionResult var0);

   public static native void a(Player var0, InteractionHand var1);

   public static native void b(InteractionResult var0);

   public static native void a(String var0, int[] var1, int var2, String var3, String var4);

   public static native void a(ClientboundUpdateMobEffectPacket var0);

   public static native void a(ClientboundTakeItemEntityPacket var0);

   public static native void a(String var0);

   private static native String h(String var0);

   public static native void b(String var0);

   public static native void a(int var0, int var1, int var2, ContainerInput var3, Player var4);

   public static native void a(int var0, int var1);

   public static native void a(ItemStack var0, boolean var1);

   public static native void c(String var0);

   public static native void d(String var0);

   static {
      NativeMethodLookup.lookup(qQ.class, 1685);
      compiled$clinit$5e8b5036();
   }

   private static final class a {
      String a;
      String b;
      int[] c;
      String d;
      String e;
      long f;
      long g;
      long h;
      long i;
      long j;
      boolean k;
      JSONArray l;
   }

   private record b() {
      private final long a;
      private final String b;
      private final String c;
      private final JSONObject d;

      private b(long var1, String var3, String var4, JSONObject var5) {
         this.compiled$init$68f81f74$1806(var1, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long a();

      public native String b();

      public native String c();

      public native JSONObject d();

      static {
         NativeMethodLookup.lookup(qQ.b.class, 1680);
      }
   }

   private record c() {
      private final String a;
      private final int[] b;
      private final int c;
      private final String d;
      private final String e;

      private c(String var1, int[] var2, int var3, String var4, String var5) {
         this.compiled$init$68f81f75$1807(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native int[] b();

      public native int c();

      public native String d();

      public native String e();

      static {
         NativeMethodLookup.lookup(qQ.c.class, 1681);
      }
   }

   private record d() {
      private final String a;
      private final long b;

      private d(String var1, long var2) {
         this.compiled$init$68f81f76$1808(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native long b();

      static {
         NativeMethodLookup.lookup(qQ.d.class, 1682);
      }
   }

   private static final class e {
      boolean a;
      long b;
      BlockPos c;
      BlockState d;
      BlockPos e;
      BlockState f;
      String g;
      String h;
      String i;
      ItemStack j;
      boolean k;
   }

   private record f() {
      private final Sheep a;
      private final long b;

      private f(Sheep var1, long var2) {
         this.compiled$init$68f81f78$1810(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Sheep a();

      public native long b();

      static {
         NativeMethodLookup.lookup(qQ.f.class, 1683);
      }
   }

   private record g() {
      private final long a;
      private final String b;

      private g(long var1, String var3) {
         this.compiled$init$68f81f79$1811(var1, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long a();

      public native String b();

      static {
         NativeMethodLookup.lookup(qQ.g.class, 1684);
      }
   }
}
