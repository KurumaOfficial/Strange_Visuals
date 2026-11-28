package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public final class kj {
   private static final kj a;
   private static final int b = 8;
   private static final long c = 3000L;
   private static final long d = 10000L;
   private ki e;
   private km.a f;
   private String g;
   private long h;
   private boolean i;
   private boolean j;
   private static final List<String> k;
   private long l;

   public static native kj a();

   private kj() {
   }

   public native boolean b();

   public native boolean c();

   public native int d();

   public native ki e();

   public native String f();

   public native void g();

   public native void h();

   private native void a(km.a var1, int var2, int var3);

   private native void a(km.a var1, int var2, int var3, ki var4);

   static {
      NativeMethodLookup.lookup(kj.class, 1198);
      compiled$clinit$5e8b4f95();
   }
}
