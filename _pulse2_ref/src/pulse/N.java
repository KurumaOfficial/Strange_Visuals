package pulse;

import aethereal.NativeMethodLookup;
import java.util.regex.Pattern;

public final class N {
   public static final char a = '■';
   public static final String b = "[координаты скрыты]";
   private static final String c = "[-+−]?\\d{1,9}(?:\\.\\d+)?";
   private static final String d = "\\s*[:=]?\\s*";
   private static final String e = "[\\s,;/|]*";
   private static final Pattern f;
   private static final Pattern g;
   private static final Pattern h;
   private static final Pattern i;

   public static native boolean a(int var0);

   public static native boolean a(String var0);

   public static native String b(String var0);

   public static native String a(String var0, int var1);

   public static native String a(String var0, boolean var1);

   public static native String c(String var0);

   public static native String d(String var0);

   private N() {
   }

   static {
      NativeMethodLookup.lookup(N.class, 81);
      compiled$clinit$72889f58();
   }
}
