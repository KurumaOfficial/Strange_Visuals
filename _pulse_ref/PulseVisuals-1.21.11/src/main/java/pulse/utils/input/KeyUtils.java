package pulse.utils.input;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public final class KeyUtils {
   public static String a(int var0) {
      if (var0 == -1 || var0 == 0) {
         return "";
      } else if (var0 > 1450) {
         int var2 = var0 - 1450;
         return "M" + var2;
      } else {
         String var1 = GLFW.glfwGetKeyName(var0, 0);
         if (var1 != null) {
            return var1.toUpperCase();
         } else {
            switch (var0) {
               case 32:
                  return "SPACE";
               case 256:
                  return "ESC";
               case 257:
                  return "ENTER";
               case 258:
                  return "TAB";
               case 259:
                  return "BACK";
               case 260:
                  return "INS";
               case 261:
                  return "DEL";
               case 262:
                  return "RIGHT";
               case 263:
                  return "LEFT";
               case 264:
                  return "DOWN";
               case 265:
                  return "UP";
               case 266:
                  return "PGUP";
               case 267:
                  return "PGDN";
               case 268:
                  return "HOME";
               case 269:
                  return "END";
               case 280:
                  return "CAPS";
               case 290:
                  return "F1";
               case 291:
                  return "F2";
               case 292:
                  return "F3";
               case 293:
                  return "F4";
               case 294:
                  return "F5";
               case 295:
                  return "F6";
               case 296:
                  return "F7";
               case 297:
                  return "F8";
               case 298:
                  return "F9";
               case 299:
                  return "F10";
               case 300:
                  return "F11";
               case 301:
                  return "F12";
               case 340:
                  return "LSHIFT";
               case 341:
                  return "LCTRL";
               case 342:
                  return "LALT";
               case 344:
                  return "RSHIFT";
               case 345:
                  return "RCTRL";
               case 346:
                  return "RALT";
               default:
                  return "KEY_" + var0;
            }
         }
      }
   }

   @Generated
   private KeyUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
