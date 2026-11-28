package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public final class jh {
   public static final float a = 5.0F;
   public static final float b = 6.0F;
   public static final float c = 4.0F;
   public static final float d = 4.0F;
   public static final float e = 9.0F;
   public static final float f = 1.0F;
   public static final float g = 8.0F;
   public static final float h = 8.0F;
   public static final float i = 2.0F;
   public static final float j = 4.0F;
   public static final float k = 2.0F;
   public static final float l = 4.0F;
   public static final float m = 4.0F;
   public static final float n = 0.5F;
   public static final float o = 8.0F;
   public static final int p = 16;
   public static final float q = 4.0F;
   public static final int r = 14;
   public static final int s = 13;
   public static final int t = 13;
   public static final int u = 15;
   public static final float v = 4.0F;
   public static final float w = 12.0F;

   private jh() {
   }

   public static native ou a(int var0, float var1);

   public static native void a(ob var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8);

   public static native void a(ob var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, Color var9);

   public static native void a(ob var0, PoseStack var1, float var2, float var3, float var4, Color var5, float var6, float var7);

   public static native void a(
      ob var0, PoseStack var1, ou var2, String var3, float var4, float var5, float var6, Color var7, Color var8, float var9, float var10
   );

   public static native void a(PoseStack var0, ou var1, int var2, String var3, float var4, float var5, float var6, Color var7, float var8, float var9);

   public static native String a(ItemStack var0);

   public static native String a(String var0);

   public static native float a(int var0, String var1, float var2);

   public static native float b(int var0, String var1, float var2);

   private static native void a(PoseStack var0, ou var1, String var2, float var3, float var4, float var5);

   public static native float a(ou var0, String var1, float var2);

   public static native float b(ou var0, String var1, float var2);

   public static native void a(ob var0, PoseStack var1, Identifier var2, float var3, float var4, Color var5, float var6, float var7);

   public static native void a(ob var0, PoseStack var1, float var2, float var3, float var4, float var5);

   public static native float a(float var0);

   public static native void a(ob var0, PoseStack var1, String var2, String var3, float var4, float var5, float var6, float var7, float var8);

   public static native Color a(Color var0, float var1);

   public static native float b(float var0);

   static {
      NativeMethodLookup.lookup(jh.class, 1123);
   }
}
