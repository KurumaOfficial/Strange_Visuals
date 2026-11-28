package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.audio.SoundBuffer;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.sounds.ChannelAccess;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import net.minecraft.world.entity.player.Player;

public final class nJ {
   private static final double a = 3.0;
   private static final double b = 5.0;
   private static final Map<Integer, nJ.a> c;
   private static final Map<Integer, SoundBuffer> d;
   private static final Map<Integer, Integer> e;
   private static final Map<String, nJ.b> f;
   private static volatile ChannelAccess g;
   private static volatile boolean h;

   public static native void a();

   private nJ() {
   }

   public static native void a(int var0, byte[] var1, String var2);

   private static native SoundBuffer a(int var0, ChannelAccess var1);

   public static native void b();

   public static native void a(String var0);

   public static native void c();

   private static native void a(nJ.b var0);

   public static native int a(int var0);

   public static native void a(String var0, int var1);

   private static native float a(Minecraft var0, double var1);

   private static native Player a(Minecraft var0, String var1);

   private static native ChannelAccess a(Minecraft var0);

   static {
      NativeMethodLookup.lookup(nJ.class, 1446);
      compiled$clinit$5e8b4fd2();
   }

   private record a() {
      private final byte[] a;
      private final String b;

      private a(byte[] var1, String var2) {
         this.compiled$init$68f6a80f$1540(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native byte[] a();

      public native String b();

      static {
         NativeMethodLookup.lookup(nJ.a.class, 1445);
      }
   }

   private static final class b {
      volatile ChannelHandle a;
      volatile boolean b;
   }
}
