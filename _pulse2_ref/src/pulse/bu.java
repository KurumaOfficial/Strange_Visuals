package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;

final class bu implements AutoCloseable {
   private final boolean a;
   private RandomAccessFile b;
   private SocketChannel c;

   private bu(boolean var1) {
      this.compiled$init$5e8b4e89$296(var1);
   }

   static native bu a();

   private static native Path a(int var0);

   native void a(int var1, String var2) throws IOException;

   native String b() throws IOException;

   private native byte[] b(int var1) throws IOException;

   @Override
   public native void close();

   private native void c();

   static {
      NativeMethodLookup.lookup(bu.class, 258);
   }
}
