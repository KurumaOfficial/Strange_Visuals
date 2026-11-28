package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.network.chat.Component;
import org.json.JSONArray;
import org.json.JSONObject;

public final class T {
   public static native String a(Component var0);

   public static native String a(String var0);

   public static native String a(Component var0, int var1);

   public static native String a(String var0, int var1);

   public static native String a(JSONObject var0, String var1);

   public static native boolean b(JSONObject var0, String var1);

   public static native int a(JSONObject var0, String var1, int var2, int var3, int var4);

   public static native boolean a(String var0, String... var1);

   public static native Object a(double var0);

   public static native JSONArray a(Iterable<?> var0);

   private T() {
   }

   static {
      NativeMethodLookup.lookup(T.class, 86);
   }
}
