package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public final class ib {
   private static final TagKey<Biome> a;
   private static final int b = 4;
   private static final int c = 5;
   private static final int d = 40;
   private static int e;
   private static float f;
   private static float g;
   private static boolean h;
   private static boolean i;
   private static boolean j;
   private static boolean k;
   private static int l;
   private static int m;
   private static int n;
   private static boolean o;

   public native void a(Minecraft var1);

   public static native int a();

   public static native float b();

   public static native float c();

   public static native void a(boolean var0);

   public static native void d();

   public static native void e();

   private static native void f();

   private static native boolean b(Minecraft var0);

   static {
      NativeMethodLookup.lookup(ib.class, 1021);
      compiled$clinit$5e8b4f4f();
   }
}
