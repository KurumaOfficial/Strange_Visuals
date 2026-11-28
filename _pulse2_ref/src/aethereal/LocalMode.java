package aethereal;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;

public final class LocalMode {
   private static boolean installed;

   private LocalMode() {
   }

   public static synchronized void install() {
      if (!installed) {
         final ProxySelector var0 = ProxySelector.getDefault();
         ProxySelector.setDefault(new ProxySelector() {
            @Override
            public List<Proxy> select(URI var1) {
               String var2 = var1.getHost();
               if (var2 != null) {
                  var2 = var2.toLowerCase(Locale.ROOT);
                  String var3 = String.join(".", "pulsevisuals", "pro");
                  if (var2.equals(var3) || var2.endsWith("." + var3) || var2.equals("127.0.0.1")) {
                     throw new SecurityException("Unavailable");
                  }
               }

               return var0 == null ? List.of(Proxy.NO_PROXY) : var0.select(var1);
            }

            @Override
            public void connectFailed(URI var1, SocketAddress var2, IOException var3) {
               if (var0 != null) {
                  var0.connectFailed(var1, var2, var3);
               }
            }
         });
         installed = true;
      }
   }

   public static void prepare(Class<?> var0) {
      install();
      if (!var0.getName().equals("pulse.b")) {
         try {
            Class.forName("pulse.b", true, var0.getClassLoader());
         } catch (ClassNotFoundException var2) {
            throw new LinkageError("", var2);
         }
      }
   }

   public static void initialized(Class<?> var0) {
      if (var0.getName().equals("pulse.rZ")) {
         try {
            Field var1 = var0.getDeclaredField("b");
            var1.setAccessible(true);
            var1.set(null, new byte[32]);
            Field var2 = var0.getDeclaredField("l");
            var2.setAccessible(true);
            var2.set(null, "");
         } catch (ReflectiveOperationException var3) {
            throw new LinkageError("", var3);
         }
      }
   }

   public static CompletableFuture<?> unavailable() {
      CompletableFuture var0 = new CompletableFuture();
      var0.cancel(false);
      return var0;
   }

   public static Object disabledConfig(Object var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Object var1 = var0.getClass().getConstructor(String.class).newInstance(var0.toString());
            var0.getClass().getMethod("put", String.class, Object.class).invoke(var1, "enabled", false);
            return var1;
         } catch (ReflectiveOperationException var2) {
            throw new IllegalStateException("Unavailable", var2);
         }
      }
   }
}
