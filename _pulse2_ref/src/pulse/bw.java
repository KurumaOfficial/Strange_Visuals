package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.audio.SoundBuffer;
import java.util.Map;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import net.minecraft.client.sounds.ChannelAccess;

public final class bw {
   private static final int a = 30000;
   private static final int b = 12582912;
   private static final Map<String, SoundBuffer> c;
   private static final Map<String, bw.b> d;
   private static volatile ChannelAccess e;
   private static volatile boolean f;

   public static native void a();

   private static native ChannelAccess c();

   private bw() {
   }

   public static native SoundBuffer a(String var0);

   public static native void b();

   public static native void a(String var0, byte[] var1, String var2);

   public static native bw.a a(byte[] var0, String var1, String var2) throws Exception;

   private static native bw.c a(byte[] var0, String var1) throws Exception;

   private static native AudioInputStream a(byte[] var0) throws Exception;

   private static native SoundBuffer a(bw.c var0);

   static {
      NativeMethodLookup.lookup(bw.class, 263);
      compiled$clinit$5e8b4e8b();
   }

   public record a() {
      private final SoundBuffer a;
      private final int b;

      public a(SoundBuffer var1, int var2) {
         this.compiled$init$68f1dc88$298(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native SoundBuffer a();

      public native int b();

      static {
         NativeMethodLookup.lookup(bw.a.class, 260);
      }
   }

   private record b() {
      private final byte[] a;
      private final String b;

      private b(byte[] var1, String var2) {
         this.compiled$init$68f1dc89$299(var1, var2);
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
         NativeMethodLookup.lookup(bw.b.class, 261);
      }
   }

   private record c() {
      private final byte[] a;
      private final AudioFormat b;

      private c(byte[] var1, AudioFormat var2) {
         this.compiled$init$68f1dc8a$300(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native byte[] a();

      public native AudioFormat b();

      static {
         NativeMethodLookup.lookup(bw.c.class, 262);
      }
   }
}
