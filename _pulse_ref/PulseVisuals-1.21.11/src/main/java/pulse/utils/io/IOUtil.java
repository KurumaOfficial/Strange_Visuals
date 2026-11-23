package pulse.utils.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class IOUtil {
   public static String a(InputStream var0) {
      BufferedReader var1 = b(var0);
      StringBuilder var2 = new StringBuilder();

      while (true) {
         String var3;
         try {
            if ((var3 = var1.readLine()) == null) {
               return var2.toString();
            }
         } catch (IOException var5) {
            throw new RuntimeException(var5);
         }

         var2.append(var3).append("\n");
      }
   }

   public static BufferedReader b(InputStream var0) {
      return new BufferedReader(new InputStreamReader(var0));
   }

   public static void a(OutputStream var0, String var1) {
      try {
         a(var0).write(var1);
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
   }

   public static BufferedWriter a(OutputStream var0) {
      return new BufferedWriter(new OutputStreamWriter(var0));
   }
}
