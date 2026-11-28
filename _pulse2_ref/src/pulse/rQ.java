package pulse;

import aethereal.NativeMethodLookup;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.OutputStream;

public class rQ {
   public static native String a(InputStream var0);

   public static native BufferedReader b(InputStream var0);

   public static native void a(OutputStream var0, String var1);

   public static native BufferedWriter a(OutputStream var0);

   static {
      NativeMethodLookup.lookup(rQ.class, 1770);
   }
}
