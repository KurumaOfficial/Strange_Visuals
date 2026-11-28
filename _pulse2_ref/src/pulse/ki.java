package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import org.json.JSONObject;

public record ki() {
   private final boolean s;
   private final String t;
   private final int u;
   private final String v;
   private final List<Integer> w;
   private final int x;
   private final int y;
   private final int z;
   private final int A;
   private final List<ki.a> B;
   private final List<String> C;
   private final int D;
   private final int E;
   public static final String a = "ready";
   public static final String b = "pending";
   public static final String c = "cracking";
   public static final String d = "NO_SUBSCRIPTION";
   public static final String e = "RATE_LIMITED";
   public static final String f = "WORLD_MISMATCH";
   public static final String g = "BAD_REQUEST";
   public static final String h = "UNAVAILABLE";
   public static final String i = "SESSION_EXPIRED";
   public static final String j = "dungeon";
   public static final String k = "village";
   public static final String l = "stronghold";
   public static final String m = "mineshaft";
   public static final String n = "catacombs";
   public static final String o = "other";
   public static final List<String> p;
   public static final String q = "surface";
   public static final String r = "underground";
   private static final int F = 10;
   private static final int G = 10;
   private static final int H = 200;
   private static final int I = 30000000;

   public ki(
      boolean var1,
      String var2,
      int var3,
      String var4,
      List<Integer> var5,
      int var6,
      int var7,
      int var8,
      int var9,
      List<ki.a> var10,
      List<String> var11,
      int var12,
      int var13
   ) {
      this.compiled$init$5e8b4f94$1282(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   public static native ki a(String var0, int var1);

   public static native ki a(JSONObject var0);

   private static native ki.a b(JSONObject var0);

   private static native int a(JSONObject var0, String var1);

   public static native String a(String var0);

   public native List<String> a();

   public native int b();

   public native boolean c();

   public native List<ki.a> b(String var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native boolean d();

   public native String e();

   public native int f();

   public native String g();

   public native List<Integer> h();

   public native int i();

   public native int j();

   public native int k();

   public native int l();

   public native List<ki.a> m();

   public native List<String> n();

   public native int o();

   public native int p();

   static {
      NativeMethodLookup.lookup(ki.class, 1197);
      compiled$clinit$5e8b4f94();
   }

   public record a() {
      private final String a;
      private final int b;
      private final int c;
      private final int d;
      private final int e;
      private final int f;
      private final String g;
      private final String h;
      private final int i;
      private final int j;

      public a(String var1, int var2, int var3, int var4, int var5, int var6, String var7) {
         this(var1, var2, var3, var4, var5, var6, var7, "", Integer.MIN_VALUE, Integer.MIN_VALUE);
      }

      public a(String var1, int var2, int var3, int var4, int var5, int var6, String var7, String var8, int var9, int var10) {
         this.compiled$init$68f5bf51$1281(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      }

      public native boolean a();

      public native boolean b();

      public native String c();

      public native boolean d();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String e();

      public native int f();

      public native int g();

      public native int h();

      public native int i();

      public native int j();

      public native String k();

      public native String l();

      public native int m();

      public native int n();

      static {
         NativeMethodLookup.lookup(ki.a.class, 1196);
      }
   }
}
