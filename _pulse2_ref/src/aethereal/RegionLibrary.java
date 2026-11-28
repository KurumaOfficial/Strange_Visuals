package aethereal;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

final class RegionLibrary {
   private RegionLibrary() {
   }

   private static void extract(String var0, Path var1) throws IOException {
      Path var2 = var1.resolve(var0);

      try (InputStream var3 = RegionLibrary.class.getResourceAsStream("/" + var0)) {
         if (var3 == null) {
            throw new IOException("Missing native resource: " + var0);
         }

         Files.copy(var3, var2);
      }

      var2.toFile().deleteOnExit();
   }

   static void load() {
      try {
         Path var0 = Files.createTempDirectory("pulse-");
         var0.toFile().deleteOnExit();
         extract("pulse.bin", var0);
         extract("pulse.dll", var0);
         System.load(var0.resolve("pulse.dll").toAbsolutePath().toString());
      } catch (IOException var2) {
         UnsatisfiedLinkError var1 = new UnsatisfiedLinkError("Cannot extract Pulse native resources");
         var1.initCause(var2);
         throw var1;
      }
   }
}
