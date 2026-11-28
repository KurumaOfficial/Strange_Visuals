package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.json.JSONArray;
import org.json.JSONObject;

final class qM {
   private static final long a = 10000L;
   private static final long b = 15000L;
   private static final long c = 3000L;
   private static final double d = 8.0;
   private static final double e = 64.0;
   private static final int f = 64;
   private static final int g = 48;
   private static final int h = 96;
   private static final int i = 128;
   private final qQ j;
   private final Int2ObjectOpenHashMap<qM.d> k;
   private final Map<String, qM.b> l;
   private final Int2ObjectOpenHashMap<List<qM.a>> m;
   private final ArrayList<qM.c> n;
   private JSONObject o;
   private long p;
   private long q;

   qM(qQ var1) {
      this.compiled$init$5e8b5032$1797(var1);
   }

   native void a();

   native void b();

   private static native Minecraft d();

   private native qM.d a(Entity var1, long var2);

   native void a(Entity var1);

   native void b(Entity var1);

   native void a(ClientboundDamageEventPacket var1, boolean var2);

   native JSONObject a(Entity var1, boolean var2);

   native JSONObject a(long var1);

   native JSONArray c();

   native void b(long var1);

   private native void a(qM.d var1, long var2);

   private native void a(long var1, boolean var3);

   private native void b(long var1, boolean var3);

   static native String a(String var0);

   static {
      NativeMethodLookup.lookup(qM.class, 1673);
   }

   private static final class a {
      final String a;
      int b;
      long c;

      a(String var1) {
         this.compiled$init$68f8106f$1792(var1);
      }

      static {
         NativeMethodLookup.lookup(qM.a.class, 1669);
      }
   }

   private static final class b {
      String a;
      String b;
      String c;
      String d;
      String e;
      int f;
      long g;
      long h;
      Vec3 i;
      Vec3 j;
   }

   private record c() {
      private final long a;
      private final String b;
      private final JSONObject c;

      private c(long var1, String var3, JSONObject var4) {
         this.compiled$init$68f81071$1794(var1, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long a();

      public native String b();

      public native JSONObject c();

      static {
         NativeMethodLookup.lookup(qM.c.class, 1670);
      }
   }

   private static final class d {
      final Entity a;
      final boolean b;
      int c;
      int d;
      long e;
      long f;
      long g;
      boolean h;
      String i;
      JSONObject j;
      long k;
      Vec3 l;
      boolean m;
      long n;
      final ArrayList<qM.e> o;

      d(Entity var1) {
         this.compiled$init$68f81072$1795(var1);
      }

      native long a();

      native void a(qM.e var1);

      static {
         NativeMethodLookup.lookup(qM.d.class, 1671);
      }
   }

   private record e() {
      private final long a;
      private final boolean b;
      private final boolean c;
      private final float d;
      private final String e;
      private final boolean f;
      private final float g;
      private final String h;

      private e(long var1, boolean var3, boolean var4, float var5, String var6, boolean var7, float var8, String var9) {
         this.compiled$init$68f81073$1796(var1, var3, var4, var5, var6, var7, var8, var9);
      }

      native JSONObject a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native long b();

      public native boolean c();

      public native boolean d();

      public native float e();

      public native String f();

      public native boolean g();

      public native float h();

      public native String i();

      static {
         NativeMethodLookup.lookup(qM.e.class, 1672);
      }
   }
}
