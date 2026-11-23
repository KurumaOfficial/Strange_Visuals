package pulse.utils.animation.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class Easings {
   public static final double a = 1.7015793203676497;
   public static final double b = 2.5949081973343766;
   public static final double c = 2.7015782197805507;
   public static final double d = 2.094395221756327;
   public static final double e = 1.3962634694743186;
   public static final Easing f = var0 -> var0;
   public static final Easing g = a(2);
   public static final Easing h = b(2);
   public static final Easing i = c(2.0);
   public static final Easing j = a(3);
   public static final Easing k = b(3);
   public static final Easing l = c(3.0);
   public static final Easing m = a(4);
   public static final Easing n = b(4);
   public static final Easing o = c(4.0);
   public static final Easing p = a(5);
   public static final Easing q = b(5);
   public static final Easing r = c(5.0);
   public static final Easing s = var0 -> 1.0 - Math.cos(var0 * 3.1415928973532594 / 2.0);
   public static final Easing t = var0 -> Math.sin(var0 * 3.1415928973532594 / 2.0);
   public static final Easing u = var0 -> -(Math.cos(3.1415928973532594 * var0) - 1.0) / 2.0;
   public static final Easing v = var0 -> 1.0 - Math.sqrt(1.0 - Math.pow(var0, 2.0));
   public static final Easing w = var0 -> Math.sqrt(1.0 - Math.pow(var0 - 1.0, 2.0));
   public static final Easing x = var0 -> var0 < 0.5
      ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * var0, 2.0))) / 2.0
      : (Math.sqrt(1.0 - Math.pow(-2.0 * var0 + 2.0, 2.0)) + 1.0) / 2.0;
   public static final Easing y = var0 -> var0 != 0.0 && var0 != 1.0
      ? Math.pow(-2.0, 10.0 * var0 - 10.0) * Math.sin((var0 * 10.0 - 10.75) * 2.094395221756327)
      : var0;
   public static final Easing z = var0 -> var0 != 0.0 && var0 != 1.0
      ? Math.pow(2.0, -10.0 * var0) * Math.sin((var0 * 10.0 - 0.75) * 2.094395221756327) + 1.0
      : var0;
   public static final Easing A = var0 -> {
      if (var0 != 0.0 && var0 != 1.0) {
         return var0 < 0.5
            ? -(Math.pow(2.0, 20.0 * var0 - 10.0) * Math.sin((20.0 * var0 - 11.125) * 1.3962634694743186)) / 2.0
            : Math.pow(2.0, -20.0 * var0 + 10.0) * Math.sin((20.0 * var0 - 11.125) * 1.3962634694743186) / 2.0 + 1.0;
      } else {
         return var0;
      }
   };
   public static final Easing B = var0 -> var0 != 0.0 ? Math.pow(2.0, 10.0 * var0 - 10.0) : var0;
   public static final Easing C = var0 -> var0 != 1.0 ? 1.0 - Math.pow(2.0, -10.0 * var0) : var0;
   public static final Easing D = var0 -> {
      if (var0 != 0.0 && var0 != 1.0) {
         return var0 < 0.5 ? Math.pow(2.0, 20.0 * var0 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var0 + 10.0)) / 2.0;
      } else {
         return var0;
      }
   };
   public static final Easing E = var0 -> 2.7015782197805507 * Math.pow(var0, 3.0) - 1.7015793203676497 * Math.pow(var0, 2.0);
   public static final Easing F = var0 -> 1.0 + 2.7015782197805507 * Math.pow(var0 - 1.0, 3.0) + 1.7015793203676497 * Math.pow(var0 - 1.0, 2.0);
   public static final Easing G = var0 -> var0 < 0.5
      ? Math.pow(2.0 * var0, 2.0) * (7.189819245870183 * var0 - 2.5949081973343766) / 2.0
      : (Math.pow(2.0 * var0 - 2.0, 2.0) * (3.594908584531737 * (var0 * 2.0 - 2.0) + 2.5949081973343766) + 2.0) / 2.0;
   public static final Easing H = var0 -> {
      double var2 = 7.5625;
      double var4 = 2.75;
      if (var0 < 1.0 / var4) {
         return var2 * Math.pow(var0, 2.0);
      } else if (var0 < 2.0 / var4) {
         return var2 * Math.pow(var0 - 1.5 / var4, 2.0) + 0.75;
      } else {
         return var0 < 2.5 / var4 ? var2 * Math.pow(var0 - 2.25 / var4, 2.0) + 0.9375 : var2 * Math.pow(var0 - 2.625 / var4, 2.0) + 0.984375;
      }
   };
   public static final Easing I = var0 -> 1.0 - H.ease(1.0 - var0);
   public static final Easing J = var0 -> var0 < 0.5 ? (1.0 - H.ease(1.0 - 2.0 * var0)) / 2.0 : (1.0 + H.ease(2.0 * var0 - 1.0)) / 2.0;

   private Easings() {
   }

   public static Easing a(double var0) {
      return var2 -> Math.pow(var2, var0);
   }

   public static Easing a(int var0) {
      return a((double)var0);
   }

   public static Easing b(double var0) {
      return var2 -> 1.0 - Math.pow(1.0 - var2, var0);
   }

   public static Easing b(int var0) {
      return b((double)var0);
   }

   public static Easing c(double var0) {
      return var2 -> var2 < 0.5 ? Math.pow(2.0, var0 - 1.0) * Math.pow(var2, var0) : 1.0 - Math.pow(-2.0 * var2 + 2.0, var0) / 2.0;
   }
}
