package me.mioclient;

import java.util.Map;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil.Key;

public class MioType0312 extends KeyBinding {
   private static final String m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA = "mio-wrapper-keybind";
   private boolean m$$hBADbMy100FQjyFmYJJSq95jdeB84KKyukPU66dji0XzOaZMFzU6zBjqKRwp8p2Kx4Y6vJfrSp1qsszHJW2We8o8gECos9eLP;

   public MioType0312() {
      super(recoveredText$0(), 0, Category.MISC);
      Map var10000 = KEYS_BY_ID;
      String var2 = recoveredText$0();
      Map var1 = var10000;
      var1.remove(var2);
   }

   public boolean isPressed() {
      return this.m$$hBADbMy100FQjyFmYJJSq95jdeB84KKyukPU66dji0XzOaZMFzU6zBjqKRwp8p2Kx4Y6vJfrSp1qsszHJW2We8o8gECos9eLP;
   }

   public void setPressed(boolean var1) {
      this.m$$hBADbMy100FQjyFmYJJSq95jdeB84KKyukPU66dji0XzOaZMFzU6zBjqKRwp8p2Kx4Y6vJfrSp1qsszHJW2We8o8gECos9eLP = var1;
   }

   public void registerBinding(Key var1) {
   }

   // javac emits the super forwarder; the build restores its captured flags.

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "mio-wrapper-keybind";
   }
}
