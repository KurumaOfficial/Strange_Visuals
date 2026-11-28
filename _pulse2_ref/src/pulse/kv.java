package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class kv extends Screen implements jY, qw {
   private static final Color a;
   private static final Color b;
   private static final Color c;
   private static final Color d;
   private static final Color g;
   private static final Color h;
   private static final float i = 8.0F;
   private static final float j = 306.0F;
   private static final float k = 150.0F;
   private static final float l = 24.0F;
   private static final float m = 6.0F;
   private static final float n = 32.0F;
   private static final float o = 24.0F;
   private static final float p = 6.0F;
   private static final float q = 16.0F;
   private final aG[] r;
   private final aG s;
   private List<kt.a> t;
   private List<aG> u;
   private final List<kv.a> v;

   public kv() {
      super(Component.translatable("menu.game"));
      this.compiled$init$5e8b4fa1$1318();
   }

   protected native void init();

   private static native float a(ou var0, String var1);

   private static native float a(ou var0);

   public native void removed();

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void a(int var1, int var2, float var3);

   public native void a(int var1, int var2, float var3, float var4);

   private native void a(ob var1, PoseStack var2, float var3, float var4, int var5, int var6);

   private native void a(
      ob var1, PoseStack var2, float var3, float var4, float var5, String var6, String var7, aG var8, boolean var9, int var10, int var11, Runnable var12
   );

   private native void a(ob var1, PoseStack var2, float var3, float var4, String var5, aG var6, int var7, int var8, Runnable var9);

   private native void a(ob var1, PoseStack var2, float var3);

   private native void a(float var1, float var2, PoseStack var3);

   private native void a();

   private native void b();

   private native void c();

   public native boolean mouseClicked(MouseButtonEvent var1, boolean var2);

   public native boolean isPauseScreen();

   static {
      NativeMethodLookup.lookup(kv.class, 1232);
      compiled$clinit$5e8b4fa1();
   }

   private static final class a {
      final float a;
      final float b;
      final float c;
      final float d;
      final Runnable e;

      a(float var1, float var2, float var3, float var4, Runnable var5) {
         this.compiled$init$68f5f01e$1317(var1, var2, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(kv.a.class, 1231);
      }
   }
}
