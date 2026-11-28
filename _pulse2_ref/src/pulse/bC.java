package pulse;

import aethereal.NativeMethodLookup;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class bC {
   private bC() {
   }

   public static native bF a(InputStream var0) throws IOException;

   public static native List<bF.b> a(String var0, bF var1);

   public static native bB a(InputStream var0, String var1) throws IOException;

   private static native BufferedReader b(InputStream var0);

   private static native bC.c a(String[] var0);

   private static native bC.a a(String var0);

   private static native int a(String[] var0, int var1);

   private static native boolean b(String var0);

   static {
      NativeMethodLookup.lookup(bC.class, 281);
   }

   private record a() {
      private final int a;
      private final int b;
      private final int c;

      private a(int var1, int var2, int var3) {
         this.compiled$init$68f11954$315(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native int c();

      static {
         NativeMethodLookup.lookup(bC.a.class, 277);
      }
   }

   private record b() {
      private final String a;
      private final float b;

      private b(String var1, float var2) {
         this.compiled$init$68f11955$316(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native float b();

      static {
         NativeMethodLookup.lookup(bC.b.class, 278);
      }
   }

   private record c() {
      private final String a;
      private final String b;
      private final float[] c;

      private c(String var1, String var2, float[] var3) {
         this.compiled$init$68f11956$317(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native float[] c();

      static {
         NativeMethodLookup.lookup(bC.c.class, 279);
      }
   }

   private static final class d {
      final float a;
      final float b;
      final float c;
      final List<bC.b> d;

      d(float var1, float var2, float var3) {
         this.compiled$init$68f11957$318(var1, var2, var3);
      }

      static {
         NativeMethodLookup.lookup(bC.d.class, 280);
      }
   }
}
