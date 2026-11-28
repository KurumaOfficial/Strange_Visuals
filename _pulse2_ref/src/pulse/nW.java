package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public final class nW {
   private static final int a = 16;
   private static final int b = 64;
   private static final int c = 1;
   private static final int d = 1024;
   private static final int e = 15728880;
   private static GpuTexture f;
   private static GpuTextureView g;
   private static GpuTexture h;
   private static GpuTextureView i;
   private static final Projection j;
   private static ProjectionMatrixBuffer k;
   private static final Map<nW.b, nW.a> l;
   private static int m;
   private static int n;
   private static int o;
   private static boolean p;
   private static boolean q;
   private static long r;
   private static final long s = Long.MIN_VALUE;
   @Nullable
   private static FogRenderer t;
   @Nullable
   private static GpuBuffer u;

   private nW() {
   }

   public static native void a();

   public static native void a(PoseStack var0, ItemStack var1, float var2, float var3, float var4, float var5);

   private static native boolean b(PoseStack var0, ItemStack var1, float var2, float var3, float var4, float var5);

   private static native long a(Minecraft var0);

   private static native boolean a(Minecraft var0, nW.a var1);

   private static native boolean b(Minecraft var0);

   @Nullable
   private static native GpuBuffer a(GameRenderer var0);

   private static native boolean a(TrackingItemStackRenderState var0, nW.a var1);

   private static native boolean a(TrackingItemStackRenderState var0);

   private static native nW.a a(int var0);

   private static native boolean c();

   private static native boolean a(Minecraft var0, TrackingItemStackRenderState var1, nW.a var2);

   public static native void a(ItemStack var0, float var1, float var2, float var3, float var4);

   public static native void b(ItemStack var0, float var1, float var2, float var3, float var4);

   public static native void b();

   static {
      NativeMethodLookup.lookup(nW.class, 1462);
      compiled$clinit$5e8b4fdf();
   }

   private static final class a {
      final int a;
      final int b;
      final int c;
      long d;
      boolean e;
      long f;
      double g;
      @Nullable
      GpuBuffer h;
      byte i;

      a(int var1, int var2, int var3) {
         this.compiled$init$68f6d8dc$1559(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(nW.a.class, 1460);
      }
   }

   private record b() {
      private final Object a;
      private final int b;

      private b(Object var1, int var2) {
         this.compiled$init$68f6d8dd$1560(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Object a();

      public native int b();

      static {
         NativeMethodLookup.lookup(nW.b.class, 1461);
      }
   }
}
