package pulse.ui.clickgui.keybind;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.keybind.overlay.KeyOverlay;
import pulse.utils.render.Render;

@Environment(EnvType.CLIENT)
public class KeyboardElement {
   public static final float a = 434.0F;
   public static final float b = 152.0F;
   public static final float c = 16.0F;
   private static final float d = 8.0F;
   private static final float e = 24.0F;
   private static final float f = 4.0F;
   private static final int g = -1;
   private final KeybindManagerScreen h;
   private final List<KeyboardKey> i = new ArrayList<>();
   private float j;
   private float k = 8.0F;

   public KeyboardElement(KeybindManagerScreen var1) {
      this.h = var1;
      this.c();
   }

   private void a() {
      this.j = 8.0F;
   }

   private void a(String var1, int var2, float var3) {
      this.a(var1, var2, var3, var2 != -1);
   }

   private void a(String var1, int var2, float var3, boolean var4) {
      float var5 = var3 / 2.0F;
      this.i.add(new KeyboardKey(var1, var2, var4, this.j, this.k, var5, 24.0F));
      this.j += var5 + 4.0F;
   }

   private void b() {
      this.k += 28.0F;
   }

   private void c() {
      this.a();
      this.a("`", 96, 48.0F);
      this.a("1", 49, 48.0F);
      this.a("2", 50, 48.0F);
      this.a("3", 51, 48.0F);
      this.a("4", 52, 48.0F);
      this.a("5", 53, 48.0F);
      this.a("6", 54, 48.0F);
      this.a("7", 55, 48.0F);
      this.a("8", 56, 48.0F);
      this.a("9", 57, 48.0F);
      this.a("0", 48, 48.0F);
      this.a("-", 45, 48.0F);
      this.a("=", 61, 48.0F);
      this.a("BACK", 259, 108.0F);
      this.b();
      this.a();
      this.a("TAB", 258, 88.0F);
      this.a("Q", 81, 48.0F);
      this.a("W", 87, 48.0F);
      this.a("E", 69, 48.0F);
      this.a("R", 82, 48.0F);
      this.a("T", 84, 48.0F);
      this.a("Y", 89, 48.0F);
      this.a("U", 85, 48.0F);
      this.a("I", 73, 48.0F);
      this.a("O", 79, 48.0F);
      this.a("P", 80, 48.0F);
      this.a("[", 91, 48.0F);
      this.a("]", 93, 48.0F);
      this.a("\\", 92, 68.0F);
      this.b();
      this.a();
      this.a("CAPS", 280, 96.0F);
      this.a("A", 65, 48.0F);
      this.a("S", 83, 48.0F);
      this.a("D", 68, 48.0F);
      this.a("F", 70, 48.0F);
      this.a("G", 71, 48.0F);
      this.a("H", 72, 48.0F);
      this.a("J", 74, 48.0F);
      this.a("K", 75, 48.0F);
      this.a("L", 76, 48.0F);
      this.a(";", 59, 48.0F);
      this.a("'", 39, 48.0F);
      this.a("ENTER", 257, 116.0F);
      this.b();
      this.a();
      this.a("SHIFT", 340, 112.0F);
      this.a("Z", 90, 48.0F);
      this.a("X", 88, 48.0F);
      this.a("C", 67, 48.0F);
      this.a("V", 86, 48.0F);
      this.a("B", 66, 48.0F);
      this.a("N", 78, 48.0F);
      this.a("M", 77, 48.0F);
      this.a(",", 44, 48.0F);
      this.a(".", 46, 48.0F);
      this.a("/", 47, 48.0F);
      this.a("SHIFT", 344, 156.0F);
      this.b();
      this.a();
      this.a("CTRL", 341, 81.0F);
      this.a("FN", -1, 48.0F);
      this.a("ALT", 342, 72.0F);
      this.a("", 32, 314.0F);
      this.a("ALT", 346, 72.0F);
      this.a("FN", -1, 48.0F);
      this.a("MENU", 348, 64.0F);
      this.a("CTRL", 345, 81.0F);
      this.b();
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      KbUtil.a(var1, var2, var3, var4, 434.0F, 152.0F, 16.0F, KbUtil.a(KbColors.a, var7), false, true, true, false);

      for (KeyboardKey var10 : this.i) {
         var10.a(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   public float[] a(float var1, float var2, int var3) {
      for (KeyboardKey var5 : this.i) {
         if (var5.c && var5.b == var3) {
            return new float[]{var1 + var5.d + var5.f / 2.0F, var2 + var5.e + var5.g};
         }
      }

      return null;
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      for (KeyboardKey var6 : this.i) {
         if (var6.a(var1, var2, var3, var4, true)) {
            float var7 = var1 + var6.d + var6.f / 2.0F;
            float var8 = var2 + var6.e + var6.g;
            this.h.a(new KeyOverlay(this.h, var6.b, var7, var8));
            return true;
         }
      }

      return false;
   }
}
