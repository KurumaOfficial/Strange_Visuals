package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

@io(
   a = true
)
public final class iM extends in implements jY {
   private static final float a = 10.0F;
   private static final float b = 1.0F;
   private static final float c = 3.0F;
   private static final int d = 13;
   private static final float g = 1.5F;
   private static final float h = 0.5F;
   private static final float i = 0.55F;
   private static final float j = 3.0F;
   private static final float k = 55.0F;
   private static final float l = 0.6F;
   private static final float m = 0.3F;
   private static final double n = 1.8;
   private static final float o = 0.3F;
   private static final double p = 0.2;
   private static final long q = 50L;
   private static final EquipmentSlot[] r;
   private static final int[] s;
   private final Map<Integer, iM.c> t;
   private long u;

   public iM() {
      this.compiled$init$5e8b4f3a$1181();
   }

   @EventHandler(
      priority = -100
   )
   public native void a(cl var1);

   private static native re a(List<re> var0, String var1);

   private native void a(List<AbstractClientPlayer> var1, List<re> var2);

   public static native List<rg.a> a(rl.a var0, long var1);

   private native void a(iM.c var1, AbstractClientPlayer var2, int var3, long var4);

   private static native void a(Map<String, iM.a> var0, List<iM.b> var1);

   private native void a(iM.c var1, AbstractClientPlayer var2, float var3, long var4);

   private native boolean a(AbstractClientPlayer var1, float var2);

   private native boolean a(Vec3 var1, Vec3 var2);

   private static native float[] b(AbstractClientPlayer var0, float var1);

   private static native float c(AbstractClientPlayer var0, float var1);

   private static native void a(PoseStack var0, Map<String, iM.a> var1, float var2, float var3, boolean var4, float var5, float var6);

   public static native float a(float var0);

   public static native void a(PoseStack var0, ItemStack var1, String var2, Color var3, float var4, float var5, boolean var6, float var7, float var8);

   private static native float b(float var0);

   public static native String a(long var0);

   private static native Color c(float var0);

   private static native float a(ItemStack var0);

   static {
      NativeMethodLookup.lookup(iM.class, 1095);
      compiled$clinit$5e8b4f3a();
   }

   private static final class a {
      final String a;
      ItemStack b;
      String c;
      Color d;
      final Z e;
      final Z f;
      boolean g;

      a(String var1) {
         this.compiled$init$68f46d77$1178(var1);
      }

      static {
         NativeMethodLookup.lookup(iM.a.class, 1092);
      }
   }

   private record b() {
      private final String a;
      private final ItemStack b;
      private final String c;
      private final Color d;

      private b(String var1, ItemStack var2, String var3, Color var4) {
         this.compiled$init$68f46d78$1179(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native ItemStack b();

      public native String c();

      public native Color d();

      static {
         NativeMethodLookup.lookup(iM.b.class, 1093);
      }
   }

   private static final class c {
      final Map<String, iM.a> a;
      final Map<String, iM.a> b;
      final Z c;
      boolean d;
      boolean e;
      long f;
      long g;

      private c() {
         this.compiled$init$68f46d79$1180();
      }

      static {
         NativeMethodLookup.lookup(iM.c.class, 1094);
      }
   }
}
