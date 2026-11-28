package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import pulse.Z;
import pulse.jY;
import pulse.kh;
import pulse.nN;
import pulse.ob;

public final class k extends Screen implements jY, nN {
   private static final float g = 16.0F;
   private static final float h = 920.0F;
   private static final float i = 540.0F;
   private static final float j = 12.0F;
   private static final float k = 12.0F;
   private static final float l = 16.0F;
   private static final Color m;
   private static final Color n;
   final m a;
   private final Screen o;
   private final Z p;
   private final Z q;
   private k.a r;
   final j b;
   final n c;
   final l d;
   private final i s;
   private String t;
   private String u;
   private String v;
   private Runnable w;
   private final Z x;
   private boolean y;
   private String z;
   private long A;

   public k(Screen var1) {
      super(Component.literal(kh.a("Откаты")));
      this.compiled$init$2b98a13d$231(var1);
   }

   protected native void init();

   native k.a a();

   native void a(k.a var1);

   native void a(ru.pulse.clips.a var1);

   native void a(String var1, String var2, String var3, Runnable var4);

   private native void c();

   native void a(String var1);

   public native boolean b();

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   @Override
   public native void a(int var1, int var2, float var3);

   private native ob d();

   public native boolean mouseClicked(MouseButtonEvent var1, boolean var2);

   public native boolean mouseReleased(MouseButtonEvent var1);

   public native boolean mouseScrolled(double var1, double var3, double var5, double var7);

   public native boolean keyPressed(KeyEvent var1);

   public native boolean charTyped(CharacterEvent var1);

   public native void onClose();

   public native void removed();

   protected native void extractMenuBackground(GuiGraphicsExtractor var1);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native boolean isPauseScreen();

   static {
      NativeMethodLookup.lookup(k.class, 200);
      compiled$clinit$2b98a13d();
   }

   static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(k.a.class, 199);
         compiled$clinit$27f54aba();
      }
   }
}
