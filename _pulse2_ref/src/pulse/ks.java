package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

final class ks {
   private static final Color a;
   private static final Color b;
   private static final Color c;
   private static final Color d;
   private static final Color e;
   private static final Color f;
   private static final Identifier g;
   private static final Identifier h;
   private static final Identifier i;
   private static final Identifier j;
   private static final Identifier k;
   private static final float l = 8.0F;
   private static final float m = 8.0F;
   private static final float n = 16.0F;
   private static final float o = 2.0F;
   private static final float p = 2.0F;
   private static final float q = 9.0F;
   private static final float r = 8.0F;
   private static final float s = 4.0F;
   private static final float t = 16.0F;
   private static final float u = 12.0F;
   private static final float v = 5.0F;
   private static final float w = 6.0F;
   private static final int x = 9;
   private static final List<Object[]> y;

   private ks() {
   }

   static native void a(ob var0, PoseStack var1, float var2, float var3);

   private static native void a(PoseStack var0, List<rg.a> var1, float var2, float var3, boolean var4);

   private static native List<ks.a> a();

   private static native ItemStack a(rl.a var0, int var1);

   private static native ItemStack[] a(rl.a var0);

   private static native ItemStack b(rl.a var0);

   private static native ItemStack[] c(rl.a var0);

   private static native ItemStack[] d(rl.a var0);

   private static native float b();

   private static native float c();

   private static native void a(ob var0, PoseStack var1, ks.a var2, float var3, float var4, float var5, float var6);

   private static native void a(ob var0, PoseStack var1, ks.a var2, float var3, float var4);

   private static native void a(ob var0, Identifier var1, float var2, float var3, PoseStack var4);

   private static native void a(ob var0, PoseStack var1, ItemStack var2, float var3, float var4);

   static native void a(GuiGraphicsExtractor var0, float var1);

   private static native void a(GuiGraphicsExtractor var0, ItemStack var1, float var2, float var3, float var4);

   static {
      NativeMethodLookup.lookup(ks.class, 1227);
      compiled$clinit$5e8b4f9e();
   }

   private record a() {
      private final String a;
      private final float b;
      private final float c;
      private final float d;
      private final int e;
      private final ItemStack[] f;
      private final ItemStack g;
      private final ItemStack[] h;
      private final ItemStack[] i;
      private final List<rg.a> j;

      private a(
         String var1, float var2, float var3, float var4, int var5, ItemStack[] var6, ItemStack var7, ItemStack[] var8, ItemStack[] var9, List<rg.a> var10
      ) {
         this.compiled$init$68f5e4db$1312(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native float b();

      public native float c();

      public native float d();

      public native int e();

      public native ItemStack[] f();

      public native ItemStack g();

      public native ItemStack[] h();

      public native ItemStack[] i();

      public native List<rg.a> j();

      static {
         NativeMethodLookup.lookup(ks.a.class, 1226);
      }
   }
}
