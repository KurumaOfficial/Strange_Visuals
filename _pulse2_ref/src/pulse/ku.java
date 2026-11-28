package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class ku extends Screen implements jY, qw {
   private static final Color a;
   private static final Color b;
   private static final Color c;
   private static final Color d;
   private static final Color g;
   private static final Color h;
   private static final float i = 8.0F;
   private static final float j = 150.0F;
   private static final float k = 24.0F;
   private static final float l = 6.0F;
   private static final float m = 16.0F;
   private static final float n = 32.0F;
   private static final float o = 6.0F;
   private static final float p = 16.0F;
   private final Screen q;
   private final Runnable r;
   private final aG s;
   private final aG t;
   private float u;
   private float v;
   private float w;

   public ku(Screen var1, Runnable var2) {
      super(Component.literal(kh.a("Подтверждение выхода")));
      this.compiled$init$5e8b4fa0$1316(var1, var2);
   }

   private static native float a(ou var0, String var1);

   private static native float a(ou var0);

   public native void removed();

   public native void onClose();

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void a(int var1, int var2, float var3);

   public native void a(int var1, int var2, float var3, float var4);

   private native void a(ob var1, PoseStack var2, float var3, float var4, int var5, int var6);

   private native void a(ob var1, PoseStack var2, float var3, float var4, String var5, String var6, aG var7, boolean var8, int var9, int var10);

   private native void a(PoseStack var1, float var2);

   private native void a(float var1, float var2, PoseStack var3);

   public native boolean mouseClicked(MouseButtonEvent var1, boolean var2);

   public native boolean isPauseScreen();

   static {
      NativeMethodLookup.lookup(ku.class, 1230);
      compiled$clinit$5e8b4fa0();
   }
}
