package me.mioclient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.screen.Screen;

public class MioType0073 extends MioType0380 {
   private final MioType0042 m$$rJSBIaXiZe3sviuj1DoqKGzFapI5azElx1ZguQJJVG1kqLEStudE4vxtlXrvgGIaxVIlKcy9ccf1JC7ak90mH0JmkzsaL9493;
   private final Screen m$$79KHb7K56RmoXiN8vvmSHyadIcMov5vnsA5DMON9aXJ8cgAFGvXtF7nJTXXIA23wrbyO1hnJkDPpq7sNX7YnUk27CqfU30nYL;
   private static int protectionSeed = 410896242;

   public MioType0073(MioType0042 var1, Screen var2) {
      this.m$$rJSBIaXiZe3sviuj1DoqKGzFapI5azElx1ZguQJJVG1kqLEStudE4vxtlXrvgGIaxVIlKcy9ccf1JC7ak90mH0JmkzsaL9493 = var1;
      this.m$$79KHb7K56RmoXiN8vvmSHyadIcMov5vnsA5DMON9aXJ8cgAFGvXtF7nJTXXIA23wrbyO1hnJkDPpq7sNX7YnUk27CqfU30nYL = var2;
      this.m$$l2VIRoCsjFvOtoXm0Z0v0rI3STceisRLgJSrh5AFuFp6d2Ky1CkdqJ5Asil1dSBPDVGLBm9Zhl9IILv0o5Jn4JBeDNoncXw40(1940029448);
   }

   @Override
   public void m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR() {
      if (this.m$$79KHb7K56RmoXiN8vvmSHyadIcMov5vnsA5DMON9aXJ8cgAFGvXtF7nJTXXIA23wrbyO1hnJkDPpq7sNX7YnUk27CqfU30nYL instanceof MioType0380 var1) {
         var1.m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(-290857686);
      } else {
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(
            this.m$$79KHb7K56RmoXiN8vvmSHyadIcMov5vnsA5DMON9aXJ8cgAFGvXtF7nJTXXIA23wrbyO1hnJkDPpq7sNX7YnUk27CqfU30nYL
         );
      }
   }

   public void onFilesDropped(List var1) {
      for (Path var3 : ((java.util.List<java.nio.file.Path>) (java.util.List) (var1))) {
         if (var3.toFile().getName().endsWith(".ogg")) {
            Path var4 = MioType0151.m$$2sPgCsnTEtAjic5Bp0rIcAQ1mSDqe6bWPdDIv0M7J3HhVptQRhbUwKwP4XUTZLrr9ygVUMQyRv106IrWVk0qlgkKmH090rmxa.resolve("custom");
            var4.toFile().mkdirs();

            try {
               Files.copy(var3, var4.resolve(var3.getFileName()));
            } catch (IOException var6) {
               var6.printStackTrace();
            }
         }
      }

      MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
         .m$$DY5po8t7kDHWz3ed5WkzfZIIWIE46e70p5qgOYmigVAM5uikpHGjIcVN0n4lSyIWJ8PmZMvhSV1sGymIawnslE56MRK2OaZWO(1030562162);
      this.m$$l2VIRoCsjFvOtoXm0Z0v0rI3STceisRLgJSrh5AFuFp6d2Ky1CkdqJ5Asil1dSBPDVGLBm9Zhl9IILv0o5Jn4JBeDNoncXw40(1940029448);
   }

   private void m$$l2VIRoCsjFvOtoXm0Z0v0rI3STceisRLgJSrh5AFuFp6d2Ky1CkdqJ5Asil1dSBPDVGLBm9Zhl9IILv0o5Jn4JBeDNoncXw40(int var1) {
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU((int)(546494202L ^ var1 >>> 8)).clear();
      synchronized (MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
         .m$$uDBdY09SLTCwxn9gEqY8mleW7Tk6063rv2C1UrAcFdaodG6Y8mgDNOOq87ZT7Oil35ZewsT8ILGGyE7uB2PdQ6fnwQbPZfTMk(
            Integer.reverse(
                  ((Integer.reverseBytes(1687620085) ^ var1 - 37) + 43 << 16 | (Integer.reverseBytes(1687620085) ^ var1 - 37) + 43 >>> 16) ^ 410896283
               )
               - 37
         )) {
         AtomicInteger var3 = new AtomicInteger(0);
         MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
            .m$$uDBdY09SLTCwxn9gEqY8mleW7Tk6063rv2C1UrAcFdaodG6Y8mgDNOOq87ZT7Oil35ZewsT8ILGGyE7uB2PdQ6fnwQbPZfTMk(
               (1471215937 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1643584968
            )
            .stream()
            .map(((java.util.function.Function<me.mioclient.MioType0478, java.lang.String>) (MioType0478::m$$GG1jveGPKTO9fBR5cKTYlcP444LevIMLaz27VLWtpGglBsI6fayOnbHDSTNLaAgqHVshqA3JYmADcy1ogzxTuIuvat1h4EIxB)))
            .filter(((java.util.function.Predicate<java.lang.String>) (var0 -> !var0.isEmpty())))
            .distinct()
            .forEach(
               ((java.util.function.Consumer<java.lang.String>) (var2 -> {
                  MioType0051 var3x = new MioType0051(
                     MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var2)
                  );
                  this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330).add(var3x);
                  var3x.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
                     var3x.getX(-1624988687)
                        + (var3x.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo() + 3)
                           * var3.getAndIncrement(),
                     994767074
                  );
               }))
            );

         for (MioType0478 var5 : ((java.util.Set<me.mioclient.MioType0478>) (java.util.Set) (MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa
            .m$$uDBdY09SLTCwxn9gEqY8mleW7Tk6063rv2C1UrAcFdaodG6Y8mgDNOOq87ZT7Oil35ZewsT8ILGGyE7uB2PdQ6fnwQbPZfTMk(
               ((15657522 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (15657522 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 410896259
            )))) {
            for (MioType0051 var7 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(
               Integer.reverseBytes(((2025555794 + (protectionSeed - var1) >>> 6 | 2025555794 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1)
                  ^ protectionSeed
            )))) {
               if (var7.getName().equalsIgnoreCase(var5.m$$GG1jveGPKTO9fBR5cKTYlcP444LevIMLaz27VLWtpGglBsI6fayOnbHDSTNLaAgqHVshqA3JYmADcy1ogzxTuIuvat1h4EIxB())
                  && !var5.equals(MioEnum0947.HORROR.m$$DkDZGxWb9hte8bzl2ZsXQEylTJGaaG3VcAKQFgxcv5YEVgtsYk6L1ISB6OzhLAhUqWI2SWA3vyZfnUr9Qw17fLq40jiMT0hLZ())) {
                  var7.m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG((int)(519847273L ^ var1 >>> 8))
                     .add(new MioType1291(this, var7, var5));
                  break;
               }
            }
         }

         for (MioType0051 var11 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(
            (((216372119 ^ var1 + 14) + 21 >>> 21 | (216372119 ^ var1 + 14) + 21 << 11) ^ protectionSeed) - 14
         )))) {
            var11.m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG(
                  (
                        (((-1811796136 ^ protectionSeed + var1) >>> 7 | (-1811796136 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                           | (((-1811796136 ^ protectionSeed + var1) >>> 7 | (-1811796136 ^ protectionSeed + var1) << 25) ^ var1) << 29
                     )
                     ^ protectionSeed
               )
               .sort(
                  Comparator.comparing(
                     var0 -> var0 instanceof MioType0695 var1x
                        ? var1x.m$$QPmDWZp1fL0FMGc2CriyUoHRLaPFbX7LuLbiZlzsrbDzv4DcapXG5XExne1ZrfEOpMwKDhE9omMBCflbc5yDg5PALCjH2TYOq()
                        : ""
                  )
               );
         }
      }
   }

   public MioType0042 m$$fQoBlk1VyTVhysaKppCw9OUdq8LzQZFXyDAbCQor50RgbjP4LQ5o4lEqg7NidJOW5jSWoxcoC8nrLWEsGYAWUutYASdqLbPew(int var1) {
      return this.m$$rJSBIaXiZe3sviuj1DoqKGzFapI5azElx1ZguQJJVG1kqLEStudE4vxtlXrvgGIaxVIlKcy9ccf1JC7ak90mH0JmkzsaL9493;
   }
}
