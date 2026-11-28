package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import org.json.JSONObject;

public final class o {
   public static final String a = "text";
   public static final String b = "command";
   public static final String c = "module";
   private static final String f = "none";
   private static final int g = 256;
   static final String d = "команды входа с паролем помощник не сохраняет - добавьте её в кейбинд менеджере сами";
   static final String e = "на клавише команда входа с паролем - помощник её не трогает, измените её в кейбинд менеджере сами";

   static native S a(JSONObject var0, P var1);

   private static native Integer a(String var0);

   private static native boolean b(String var0);

   private static native String c(String var0);

   private static native String a(String var0, String var1);

   private static native String a(int var0);

   private static native List<String> b(int var0);

   private static native String c(int var0);

   private static native boolean d(String var0);

   private static native String a(String var0, boolean var1);

   public static native p.a a(String var0, String var1, String var2);

   public static native boolean b(String var0, String var1, String var2);

   public static native String c(String var0, String var1, String var2);

   public static native boolean a(String var0, String var1, String var2, String var3);

   private o() {
   }

   static {
      NativeMethodLookup.lookup(o.class, 27);
   }
}
