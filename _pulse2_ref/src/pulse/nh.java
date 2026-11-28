package pulse;

import aethereal.NativeMethodLookup;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.zip.DataFormatException;

public final class nh {
   public static final String a = "pulse:crosshair:";
   private static final int b = 2;
   private static final int c = 0;
   private static final int d = 1;
   private static final int e = 16384;

   private nh() {
   }

   public static native String a(nk var0);

   public static native nk a(String var0);

   public static native String b(String var0);

   private static native boolean a(char var0);

   public static native String b(nk var0);

   public static native nk c(String var0);

   static native byte[] c(nk var0);

   private static native void a(DataOutputStream var0, nk var1) throws IOException;

   private static native void a(DataInputStream var0, nk var1) throws IOException;

   private static native int a(int var0);

   private static native nk a(DataInputStream var0) throws IOException;

   private static native byte[] a(byte[] var0);

   private static native byte[] b(byte[] var0) throws DataFormatException;

   static {
      NativeMethodLookup.lookup(nh.class, 1408);
   }
}
