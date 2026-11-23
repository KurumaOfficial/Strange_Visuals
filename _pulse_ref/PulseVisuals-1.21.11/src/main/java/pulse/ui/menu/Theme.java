package pulse.ui.menu;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public enum Theme {
   a("calma", "Calma"),
   b("blueberry", "Blueberry"),
   c("christmas", "Christmas"),
   d("fire", "Fire"),
   e("cherry", "Cherry"),
   f("summer", "Summer");

   public static final Theme g = e;
   private final String h;
   private final String i;

   private Theme(String var3, String var4) {
      this.h = var3;
      this.i = var4;
   }

   public String a() {
      return this.h;
   }

   public String b() {
      return this.i;
   }

   public String c() {
      return "/assets/pulse/textures/themes/" + this.h + ".png";
   }

   public String d() {
      return "/assets/pulse/backgrounds/" + this.h + ".gif";
   }

   public static Theme a(String var0) {
      for (Theme var4 : values()) {
         if (var4.h.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return g;
   }

   private static Theme[] e() {
      return new Theme[]{a, b, c, d, e, f};
   }
}
