package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class bk {
   private static final float a = 0.001F;
   private static final float b = 5.0E-4F;
   private static final int c = 0;
   private static final int d = 1;
   private static final int e = 2;
   private static final int f = 3;
   private static final int g = 4;
   private static final int h = 5;
   private static final int i = 6;
   private static final int j = 7;

   public static native bj a(String var0);

   private static native bj a(JsonObject var0);

   private static native bh a(JsonObject var0, int var1, int var2);

   private static native bi a(JsonObject var0, int var1, int var2, Float var3);

   private static native void a(bi var0, float[] var1, float[] var2, float var3, boolean var4, JsonObject var5, int var6, int var7);

   private static native bl a(float[][] var0, JsonElement var1, bk.a var2, boolean var3, int var4, int var5);

   private static native bl a(float[][] var0, JsonArray var1, float[] var2, bk.a var3, boolean var4, int var5, int var6);

   private static native float[][] a(float[][] var0, bk.a var1, boolean var2, boolean var3);

   private static native float[][] a(float[][] var0);

   private static native float[][] b(float[][] var0);

   private static native float[][] c(float[][] var0);

   private static native float[][] d(float[][] var0);

   private static native float[][] e(float[][] var0);

   private static native float[][] f(float[][] var0);

   private static native bl a(float[][] var0, float var1, float var2, float var3, float var4, int var5, float var6, float var7, boolean var8, bk.a var9);

   private static native float[] a(int var0, float var1, float var2, float var3, float var4);

   private static native float[] a(JsonObject var0, String var1, float[] var2);

   static {
      NativeMethodLookup.lookup(bk.class, 247);
   }

   private static enum a {
      a,
      b,
      c,
      d,
      e,
      f;

      final String g;
      final float h;
      final float i;
      final float j;

      private a(String var3, float var4, float var5, float var6) {
         this.compiled$init$68f1af7c$283(var1, var2, var3, var4, var5, var6);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(bk.a.class, 246);
         compiled$clinit$68f1af7c();
      }
   }
}
