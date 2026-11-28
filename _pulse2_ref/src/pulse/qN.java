package pulse;

import aethereal.NativeMethodLookup;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class qN {
   static final int a = 512;
   private static final long c = 5000000L;
   private static final long d = 25000000L;
   static final long b = 30000000000L;
   private static final long e = 50000000L;
   private static volatile long f;

   private qN() {
   }

   static native void a(long var0);

   private static native long a();

   static native void a(Pattern var0, String var1);

   static native Matcher b(Pattern var0, String var1);

   static native boolean c(Pattern var0, String var1);

   static {
      NativeMethodLookup.lookup(qN.class, 1675);
      compiled$clinit$5e8b5033();
   }

   private static final class a implements CharSequence {
      private final String a;
      private final long b;
      private int c;

      a(String var1, long var2) {
         this.compiled$init$68f81430$1798(var1, var2);
      }

      @Override
      public native char charAt(int var1);

      @Override
      public native int length();

      @Override
      public native CharSequence subSequence(int var1, int var2);

      @Override
      public native String toString();

      static {
         NativeMethodLookup.lookup(qN.a.class, 1674);
      }
   }

   private static final class b extends RuntimeException {
      b() {
         super(null, null, false, false);
      }
   }
}
