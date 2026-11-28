package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import org.json.JSONObject;

public final class kk {
   public static final int a = 89;
   private static final kk b;
   private static final int c = 256;
   private static final int d = 8;
   private static final int e = 64;
   private static final int f = 3;
   private static final int g = 40;
   private static final int h = 10;
   private static final double i = 2.0;
   private static final int j = 40;
   private static final int k = 60;
   private static final long l = 3000L;
   private static final long m = 15000L;
   private static final int n = 128;
   private static final long o = 60000L;
   private static final int p = 40;
   private static final int q = 5;
   private static final int r = 2;
   private static final int s = 32;
   private static final int t = 256;
   private final Minecraft u;
   private ClientLevel v;
   private boolean w;
   private boolean x;
   private boolean y;
   private long z;
   private int A;
   private km.a B;
   private long C;
   private int D;
   private final Long2ObjectOpenHashMap<kk.d> E;
   private final ArrayList<kk.d> F;
   private final ArrayDeque<kk.d> G;
   private final Long2ObjectLinkedOpenHashMap<kk.c> H;
   private final LongOpenHashSet I;
   private km.a J;
   private final km K;
   private final kk.a L;
   private final ArrayList<km.b> M;
   private List<km.d> N;
   private long O;
   private long P;
   private int Q;
   private boolean R;
   private km.a S;
   private km.a T;
   private boolean U;
   private km.a V;
   private long W;
   private int X;
   private ExecutorService Y;

   public static native kk a();

   private kk() {
      this.compiled$init$5e8b4f96$1288();
   }

   public native void b();

   public native boolean c();

   public native boolean d();

   public native kk.b e();

   public native int f();

   public native km.a g();

   private native void a(BlockEntity var1, ClientLevel var2);

   private native void a(ClientLevel var1, LevelChunk var2);

   private native void h();

   private native void a(ClientLevel var1);

   private native void i();

   private native void j();

   private native void a(kk.d var1, boolean var2);

   private static native boolean a(LocalPlayer var0, kk.d var1);

   private native void a(LocalPlayer var1);

   private native void a(kk.d var1);

   private native void b(kk.d var1, boolean var2);

   private native void a(km.b var1);

   private native void b(kk.d var1);

   private native void b(LocalPlayer var1);

   private native int a(int var1, int var2, int var3);

   private native kk.c a(long var1);

   private native void a(int var1, int var2, long var3, kk.c var5);

   private native void k();

   private native void a(km.a var1, JSONObject var2);

   private native void b(km.a var1, JSONObject var2);

   private native void l();

   private native void a(km.a var1, List<km.d> var2, JSONObject var3);

   private synchronized native ExecutorService m();

   static {
      NativeMethodLookup.lookup(kk.class, 1204);
      compiled$clinit$5e8b4f96();
   }

   private static final class a implements kn.a {
      final MutableBlockPos a;
      private final long[] b;
      private final LevelChunk[] c;
      private int d;
      private int e;
      private ClientLevel f;
      private int g;
      private int h;

      private a() {
         this.compiled$init$68f5c6d3$1284();
      }

      native void a(ClientLevel var1);

      native void a();

      native LevelChunk a(int var1, int var2);

      @Override
      public native int a(int var1, int var2, int var3);

      static {
         NativeMethodLookup.lookup(kk.a.class, 1200);
      }
   }

   public static enum b {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(kk.b.class, 1201);
         compiled$clinit$68f5c6d4();
      }
   }

   private static final class c {
      final Holder<Biome>[] a;
      int b;

      private c() {
         this.compiled$init$68f5c6d5$1286();
      }

      static {
         NativeMethodLookup.lookup(kk.c.class, 1202);
      }
   }

   private static final class d {
      final long a;
      final int b;
      final int c;
      final int d;
      String e;
      int f;
      int g;
      int h;
      int i;
      int j;
      boolean k;
      int l;
      boolean m;

      d(long var1, int var3, int var4, int var5) {
         this.compiled$init$68f5c6d6$1287(var1, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(kk.d.class, 1203);
      }
   }
}
