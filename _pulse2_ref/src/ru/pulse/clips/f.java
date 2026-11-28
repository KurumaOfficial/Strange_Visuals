package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.concurrent.ExecutorService;

public final class f {
   private static final f a;
   private static final long b = 3000L;
   private final ExecutorService c;
   private volatile List<f.a> d;
   private volatile boolean e;
   private volatile boolean f;
   private long g;

   public static native f a();

   private f() {
      this.compiled$init$2b98a138$223();
   }

   public native List<f.a> b();

   public native boolean c();

   native f.a a(String var1);

   native f.a d();

   native float b(String var1);

   private static native List<f.a> a(ClipsNative.Api var0);

   static {
      NativeMethodLookup.lookup(f.class, 193);
      compiled$clinit$2b98a138();
   }

   public record a() {
      private final String a;
      private final String b;
      private final boolean c;

      public a(String var1, String var2, boolean var3) {
         this.compiled$init$27f537f5$222(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(f.a.class, 192);
      }
   }
}
