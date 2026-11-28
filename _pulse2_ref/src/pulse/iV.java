package pulse;

import aethereal.NativeMethodLookup;
import com.wmedia.lyrics.Lyrics;

public class iV {
   private static final long a = 1500L;
   private static final long b = 30000L;
   private static volatile boolean c;
   private static boolean d;
   private volatile String e;
   private volatile Lyrics f;
   private volatile boolean g;
   private volatile boolean h;
   private volatile long i;
   private long j;

   public iV() {
      this.compiled$init$5e8b4f43$1193();
   }

   public native void a(String var1, String var2, String var3, float var4, boolean var5);

   public native Lyrics a();

   public native boolean b();

   public native long c();

   private native void d();

   private static native void e();

   static {
      NativeMethodLookup.lookup(iV.class, 1106);
      compiled$clinit$5e8b4f43();
   }
}
