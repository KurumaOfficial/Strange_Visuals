package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.renderpearl.api.textures.GpuTexture;
import java.util.ArrayDeque;
import java.util.Map;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.resources.Identifier;

public final class nF {
   public static final Identifier a;
   private static final int b = 1024;
   private static final int c = 64;
   private static final int d = 16;
   private static final Map<Identifier, nF.b> e;
   private static final ArrayDeque<Integer> f;
   private static nF.c g;
   private static NativeImage h;
   private static Boolean i;

   private nF() {
   }

   public static native TextureAtlasSprite a(Identifier var0);

   private static native nF.b b(Identifier var0);

   static {
      NativeMethodLookup.lookup(nF.class, 1439);
      compiled$clinit$5e8b4fce();
   }

   private static final class a extends TextureAtlasSprite {
      a(Identifier var1, int var2, int var3) {
         super(nF.a, new SpriteContents(var1, new FrameSize(64, 64), nF.h), 1024, 1024, var2, var3, 0);
      }
   }

   private static final class b {
      final int a;
      final TextureAtlasSprite b;
      GpuTexture c;
      long d;

      b(int var1, TextureAtlasSprite var2) {
         this.compiled$init$68f6990c$1532(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(nF.b.class, 1437);
      }
   }

   private static final class c extends AbstractTexture {
      c() {
         this.compiled$init$68f6990d$1533();
      }

      static {
         NativeMethodLookup.lookup(nF.c.class, 1438);
      }
   }
}
