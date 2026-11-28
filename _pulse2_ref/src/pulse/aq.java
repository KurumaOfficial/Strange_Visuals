package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.LongConsumer;

final class aq {
   private static final int a = 101010256;
   private static final int b = 33639248;
   private static final int c = 22;
   private static final int d = 46;
   private static final int e = 65535;
   private static final int f = 50000;
   private static final int g = 400;
   private static final int h = 3;
   private static final int i = 61440;
   private static final int j = 32768;
   private static final int k = 16384;
   private static final int l = 1024;
   private static final Set<String> m;

   private aq() {
   }

   static native long a(Path var0, Path var1, long var2, BooleanSupplier var4, LongConsumer var5) throws am, IOException;

   static native void a(Path var0) throws IOException;

   static native void b(Path var0) throws IOException;

   static native boolean a(String var0);

   private static native List<aq.a> a(Path var0, long var1) throws am, IOException;

   private static native ByteBuffer a(FileChannel var0, long var1, int var3) throws IOException, am;

   private static native String a(ByteBuffer var0, int var1, int var2) throws am;

   static native void b(String var0) throws am;

   private static native am c(String var0);

   static {
      NativeMethodLookup.lookup(aq.class, 143);
      compiled$clinit$5e8b4e66();
   }

   private record a() {
      private final String a;
      private final int b;
      private final long c;
      private final int d;
      private final boolean e;
      private final boolean f;

      private a(String var1, int var2, long var3, int var5, boolean var6, boolean var7) {
         this.compiled$init$68f151a3$150(var1, var2, var3, var5, var6, var7);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native int b();

      public native long c();

      public native int d();

      public native boolean e();

      public native boolean f();

      static {
         NativeMethodLookup.lookup(aq.a.class, 142);
      }
   }
}
