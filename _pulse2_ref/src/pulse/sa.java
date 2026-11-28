package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;

public final class sa {
   private static final String a = "sound.properties";
   private static final String b = "emoteMusic";
   private static final String c = "phraseVoice";
   private static volatile double d;
   private static volatile double e;
   private static volatile boolean f;

   private sa() {
   }

   public static native double a();

   public static native double b();

   public static native void a(double var0);

   public static native void b(double var0);

   private static native double c(double var0);

   private static native void c();

   private static native double a(String var0, double var1);

   private static native void d();

   private static native Path e();

   static {
      NativeMethodLookup.lookup(sa.class, 1783);
      compiled$clinit$5e8b5084();
   }
}
