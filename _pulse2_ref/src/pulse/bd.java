package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.NativeImage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public final class bd {
   public static final String a = "skin";
   private static final int b = 64;
   private static final int c = 65536;
   private static final int d = 8000;
   private static final long e = 60000L;
   private static final int f = 256;
   private static final ConcurrentHashMap<Integer, bd.a> g;
   private static final ExecutorService h;
   private static volatile String i;

   private bd() {
   }

   public static native PlayerSkin a(GameProfile var0, PlayerSkin var1);

   public static native boolean a();

   private static native Integer a(GameProfile var0);

   public static native void a(int var0);

   private static native bd.b b(int var0);

   private static native void a(bd.a var0);

   private static native void a(bd.a var0, int var1);

   private static native void a(bd.a var0, int var1, NativeImage var2, bd.b var3);

   private static native void b(bd.a var0, int var1);

   private static native void b(bd.a var0);

   private static native void b();

   private static native boolean a(byte[] var0);

   private static native int a(byte[] var0, int var1);

   private static native void a(NativeImage var0, int var1, int var2, int var3, int var4);

   static {
      NativeMethodLookup.lookup(bd.class, 233);
      compiled$clinit$5e8b4e78();
   }

   private static final class a {
      final int a;
      final Identifier b;
      volatile bd.b c;
      volatile boolean d;
      volatile boolean e;
      volatile long f;
      volatile long g;
      volatile int h;

      a(int var1) {
         this.compiled$init$68f19535$267(var1);
      }

      static {
         NativeMethodLookup.lookup(bd.a.class, 231);
      }
   }

   private record b() {
      private final Identifier a;
      private final PlayerModelType b;
      private final String c;

      private b(Identifier var1, PlayerModelType var2, String var3) {
         this.compiled$init$68f19536$268(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Identifier a();

      public native PlayerModelType b();

      public native String c();

      static {
         NativeMethodLookup.lookup(bd.b.class, 232);
      }
   }
}
