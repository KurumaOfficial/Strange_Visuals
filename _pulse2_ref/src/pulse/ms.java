package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.util.Map;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

public final class ms {
   private static final String a = "pulse";
   private static final String b = "armor_tint/";
   private static final int c = 26;
   private static final Map<Identifier, Identifier> d;
   private static final Map<Identifier, RenderType> e;

   private ms() {
   }

   public static native Identifier a(Identifier var0);

   public static native RenderType b(Identifier var0);

   private static native Identifier c(Identifier var0);

   private static native int a(int var0);

   static {
      NativeMethodLookup.lookup(ms.class, 1357);
      compiled$clinit$5e8b4fdc();
   }

   private static final class a extends ReloadableTexture {
      private final Identifier a;

      a(Identifier var1, Identifier var2) {
         super(var1);
         this.compiled$init$68f6cd99$1446(var1, var2);
      }

      public native TextureContents loadContents(ResourceManager var1) throws IOException;

      static {
         NativeMethodLookup.lookup(ms.a.class, 1356);
      }
   }
}
