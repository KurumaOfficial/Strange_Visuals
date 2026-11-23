package pulse.ui.clickgui.common.settings;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.render.Render;

@Environment(EnvType.CLIENT)
public interface SettingElement {
   String a();

   float b();

   void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9);

   boolean a(float var1, float var2, float var3, int var4, int var5);

   default boolean b(float var1, float var2, float var3, int var4, int var5) {
      return false;
   }

   default void a(int var1, int var2) {
   }

   default void a(int var1, int var2, double var3, double var5) {
   }

   default boolean a(int var1, int var2, int var3) {
      return false;
   }

   default boolean a(char var1, int var2) {
      return false;
   }

   default boolean a_() {
      return false;
   }

   default void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10) {
   }

   default boolean j() {
      return false;
   }

   default boolean l() {
      return false;
   }

   default boolean d() {
      return true;
   }
}
