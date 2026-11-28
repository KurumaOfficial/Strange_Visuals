package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class qx extends Screen implements jY, qw {
   private final Screen a;
   private final qx.a b;
   private static final int c = 200;
   private static final int d = 20;

   public qx(Screen var1, qx.a var2) {
      super(Component.literal(kh.a("Доступно обновление")));
      this.compiled$init$5e8b505d$1755(var1, var2);
   }

   protected native void init();

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native boolean shouldCloseOnEsc();

   public native void onClose();

   static {
      NativeMethodLookup.lookup(qx.class, 1650);
   }

   public static class a {
      public final boolean a;
      public final String b;
      public final String c;
      public final String d;
      public final boolean e;
      public final String f;
      public final String g;

      public a(boolean var1, String var2, String var3, String var4, boolean var5, String var6, String var7) {
         this.compiled$init$68f8b1da$1754(var1, var2, var3, var4, var5, var6, var7);
      }

      static {
         NativeMethodLookup.lookup(qx.a.class, 1649);
      }
   }
}
