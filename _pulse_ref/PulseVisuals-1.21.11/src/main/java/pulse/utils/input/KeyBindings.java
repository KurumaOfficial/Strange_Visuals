package pulse.utils.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil.Type;

@Environment(EnvType.CLIENT)
public class KeyBindings {
   public static KeyBinding a;
   public static KeyBinding b;
   public static KeyBinding c;
   public static KeyBinding d;

   public static void a() {
      if (a == null) {
         a = KeyBindingHelper.registerKeyBinding(new KeyBinding("Open Click GUI", Type.KEYSYM, 344, Category.MISC));
         b = KeyBindingHelper.registerKeyBinding(new KeyBinding("Колесо эмоций", Type.KEYSYM, 66, Category.MISC));
         d = KeyBindingHelper.registerKeyBinding(new KeyBinding("Колесо фраз", Type.KEYSYM, 86, Category.MISC));
         c = KeyBindingHelper.registerKeyBinding(new KeyBinding("Граффити", Type.KEYSYM, 71, Category.MISC));
      }
   }

   public static boolean a(int var0, int var1, int var2) {
      return a == null ? var0 == 344 : a.matchesKey(new KeyInput(var0, var1, var2));
   }
}
