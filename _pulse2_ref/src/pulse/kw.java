package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.time.format.DateTimeFormatter;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class kw extends Screen implements jY, qw {
   private static final String a = "https://127.0.0.1/shop";
   private static final String b = "https://127.0.0.1/cases";
   private static final String c = "https://127.0.0.1/wallet";
   private static final Color d;
   private static final Color g;
   private static final Color h;
   private static final Color i;
   private static final Color j;
   private static final Color k;
   private static final Color l;
   private static final Color m;
   private static final Color n;
   private static final Color o;
   private static final Color p;
   private static final Color q;
   private static final Color r;
   private static final Color s;
   private static final Color t;
   private static final float u = 8.0F;
   private static final float v = 6.0F;
   private static final float w = 256.0F;
   private static final float x = 24.0F;
   private static final float y = 6.0F;
   private static final float z = 32.0F;
   private static final float A = 32.0F;
   private static final float B = 24.0F;
   private static final float C = 6.0F;
   private static final float D = 6.0F;
   private static final float E = 8.0F;
   private static final float F = 16.0F;
   private static final float G = 16.0F;
   private static final float H = 4.0F;
   private static final float I = 4.0F;
   private static final DateTimeFormatter J;
   private final PoseStack K;
   private long L;
   private String M;
   private final aG[] N;
   private final aG[] O;
   private final aG P;
   private final aG Q;
   private final aG R;
   private final aG S;
   private final ky T;
   private final kp U;
   private final aG V;
   private final List<kw.a> W;
   private kx X;
   private kx Y;
   private final Z Z;
   private final Z aa;
   private boolean ab;
   private boolean ac;
   private boolean ad;
   private final Z ae;
   private boolean af;

   public kw() {
      super(Component.literal("PulseVisuals"));
      this.compiled$init$5e8b4fa2$1320();
   }

   private static native float a(ou var0, String var1);

   private static native float a(ou var0);

   private static native Color a(Color var0, float var1);

   public native boolean shouldCloseOnEsc();

   public native void removed();

   public native void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public native void a(int var1, int var2, float var3);

   public native void a(int var1, int var2, float var3, float var4);

   private native void a(ob var1, PoseStack var2, float var3, float var4);

   private native void a(ob var1, PoseStack var2, kx var3, float var4, float var5, float var6);

   private native void a(ob var1, PoseStack var2, float var3, float var4, int var5, int var6, boolean var7);

   private native void a(
      ob var1, PoseStack var2, float var3, float var4, String var5, String var6, aG var7, boolean var8, int var9, int var10, boolean var11, Runnable var12
   );

   private native void a(
      ob var1, PoseStack var2, float var3, float var4, String var5, aG var6, int var7, int var8, boolean var9, Color var10, Color var11, Runnable var12
   );

   private native void a(ob var1, PoseStack var2, float var3, float var4, String var5, aG var6, int var7, int var8, boolean var9, Runnable var10);

   private static native float a(String var0);

   private native void a(ob var1, PoseStack var2, int var3, int var4, boolean var5);

   private native Identifier b(String var1);

   private native void a(ob var1, PoseStack var2, float var3);

   private native void b(ob var1, PoseStack var2, float var3, float var4, int var5, int var6, boolean var7);

   private native void a(ob var1, PoseStack var2, float var3, int var4, int var5, boolean var6);

   private static native String a(long var0);

   private static native String a(double var0);

   private native float a(ou var1, String var2, ou var3, String var4);

   private native void a(ob var1, PoseStack var2, float var3, float var4, float var5, String var6, ou var7, String var8, ou var9, Color var10, Color var11);

   public native boolean mouseClicked(MouseButtonEvent var1, boolean var2);

   public native boolean mouseScrolled(double var1, double var3, double var5, double var7);

   public native boolean mouseReleased(MouseButtonEvent var1);

   public native boolean mouseDragged(MouseButtonEvent var1, double var2, double var4);

   public native boolean keyPressed(KeyEvent var1);

   public native boolean charTyped(CharacterEvent var1);

   public native boolean isPauseScreen();

   private native void c(String var1);

   private native void a();

   static {
      NativeMethodLookup.lookup(kw.class, 1234);
      compiled$clinit$5e8b4fa2();
   }

   private static final class a {
      final float a;
      final float b;
      final float c;
      final float d;
      final Runnable e;

      a(float var1, float var2, float var3, float var4, Runnable var5) {
         this.compiled$init$68f5f3df$1319(var1, var2, var3, var4, var5);
      }

      static {
         NativeMethodLookup.lookup(kw.a.class, 1233);
      }
   }
}
