package pulse;

import aethereal.NativeMethodLookup;
import java.util.Random;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public final class pW {
   private static final int a = 0;
   private static final int b = 1;
   private static final int c = 2;
   private static final int d = 3;
   private static final int e = 4;
   private static final int f = 5;
   private static final int g = 6;
   private static final int h = 7;
   private static final String[] i;
   private static final float[] j;
   private static final float k = 2.0F;
   private static final SoundEvent l;
   private static final SoundEvent m;
   private static final SoundEvent n;
   private static final SoundEvent o;
   private final SoundEvent[] p;
   private final pW.a[] q;
   private final float[] r;
   private final float[] s;
   private final float[] t;
   private final Random u;
   private float v;
   private double w;
   private double x;
   private double y;
   private double z;

   public pW() {
      this.compiled$init$5e8b501d$1717();
   }

   public native void a(float var1, qa var2, double var3, double var5, double var7, double var9, float var11, boolean var12);

   public native void a();

   private native void a(SoundManager var1, int var2, float var3, float var4);

   private native void a(float var1, qa var2, double var3, double var5, double var7, float var9, float var10);

   private native void a(SoundEvent var1, float var2, float var3, double var4, double var6, double var8, double var10);

   private native float a(float var1, float var2);

   private static native SoundEvent a(String var0);

   private static native float a(float var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(pW.class, 1612);
      compiled$clinit$5e8b501d();
   }

   private static final class a extends AbstractTickableSoundInstance {
      a(SoundEvent var1, float var2) {
         super(var1, SoundSource.WEATHER, SoundInstance.createUnseededRandom());
         this.compiled$init$68f7c19a$1716(var1, var2);
      }

      public native boolean canStartSilent();

      public native void tick();

      native void a(float var1);

      native void a();

      static {
         NativeMethodLookup.lookup(pW.a.class, 1611);
      }
   }
}
