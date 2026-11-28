package pulse;

import aethereal.NativeMethodLookup;
import java.util.regex.Pattern;
import org.json.JSONObject;

record an() {
   private final int a;
   private final String b;
   private final int c;
   private final int d;
   private final an.a e;
   private static final Pattern f;
   private static final Pattern g;

   an(int var1, String var2, int var3, int var4, an.a var5) {
      this.compiled$init$5e8b4e63$139(var1, var2, var3, var4, var5);
   }

   static native an a(byte[] var0, String var1, long var2, boolean var4) throws am;

   static native void a(String var0, boolean var1) throws am;

   private static native int a(JSONObject var0, String var1) throws am;

   private static native am a(String var0);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int a();

   public native String b();

   public native int c();

   public native int d();

   public native an.a e();

   static {
      NativeMethodLookup.lookup(an.class, 134);
      compiled$clinit$5e8b4e63();
   }

   record a() {
      private final String a;
      private final String b;
      private final long c;
      private final String d;

      a(String var1, String var2, long var3, String var5) {
         this.compiled$init$68f14660$138(var1, var2, var3, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native long c();

      public native String d();

      static {
         NativeMethodLookup.lookup(an.a.class, 133);
      }
   }
}
