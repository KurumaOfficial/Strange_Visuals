package me.mioclient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public final class MioType1088 {
   private static final String m$$AWcQx49jPldmLu6v5wDdpxSe7Nd1yjiFMjl6zP7wrOZ89ZouLbYBxBJH3U3YoWuDuBVBSvMNJVfFNo7acDn942RavkfTTj7MS = "\"";
   private volatile Map m$$nk6Numy9guEUZLDfTW0E6XkEkXSb7FMP4MNvZ7FwU3aeL5jBxMcRLEudqwE1R0jorU6I8jkqisJ31uEdyHmjpqsXviFRPdgCl = Collections.emptyMap();

   public MioType1088() {
      UIModule.MioEnum0938 var1 = UIModule.MioEnum0938.ENGLISH;
      InputStream var3 = var1.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0();
      MioType1088 var2 = this;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(InputStream var1) {
      try {
         BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8));

         try {
            BufferedReader var5 = var2;
            Map var6 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
            this.m$$nk6Numy9guEUZLDfTW0E6XkEkXSb7FMP4MNvZ7FwU3aeL5jBxMcRLEudqwE1R0jorU6I8jkqisJ31uEdyHmjpqsXviFRPdgCl = Collections.unmodifiableMap(var6);
         } catch (Throwable var12) {
            try {
               BufferedReader var8 = var2;
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }

            throw var12;
         }

         BufferedReader var7 = var2;
         var7.close();
      } catch (IOException var13) {
      }
   }

   public String m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(String var1, int var2) {
      String var4 = var1;
      Map var3 = this.m$$nk6Numy9guEUZLDfTW0E6XkEkXSb7FMP4MNvZ7FwU3aeL5jBxMcRLEudqwE1R0jorU6I8jkqisJ31uEdyHmjpqsXviFRPdgCl;
      return (String)var3.get(var4);
   }

   public String m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1, String var2) {
      String var5 = var2;
      String var4 = var1;
      Map var3 = this.m$$nk6Numy9guEUZLDfTW0E6XkEkXSb7FMP4MNvZ7FwU3aeL5jBxMcRLEudqwE1R0jorU6I8jkqisJ31uEdyHmjpqsXviFRPdgCl;
      return ((java.lang.String) (java.lang.Object) (var3.getOrDefault(var4, var5)));
   }

   private static Map m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BufferedReader var0) {
      try {

      HashMap var1 = new HashMap();
      String var2 = "";

      while (true) {
         BufferedReader var7 = var0;
         String var3;
         if ((var3 = var7.readLine()) == null) {
            return var1;
         }

         String var8 = var3;
         var3 = var8.trim();
         String var9 = var3;
         if (!var9.isEmpty()) {
            byte var11 = 0;
            String var10 = var3;
            if (var10.charAt(var11) != '#') {
               byte var13 = 0;
               String var12 = var3;
               if (var12.charAt(var13) != ';') {
                  byte var15 = 0;
                  String var14 = var3;
                  if (var14.charAt(var15) == '[') {
                     String var16 = var3;
                     int var18 = var16.length() - 1;
                     String var17 = var3;
                     if (var17.charAt(var18) == ']') {
                        String var19 = var3;
                        if (var19.length() > 2) {
                           String var20 = var3;
                           int var23 = var20.length() - 1;
                           byte var22 = 1;
                           String var21 = var3;
                           var2 = new MioType1511()
                              .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var21.substring(var22, var23)
                              )
                              .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$0());
                           continue;
                        }
                     }
                  }

                  byte var25 = 61;
                  String var24 = var3;
                  int var4 = var24.indexOf(var25);
                  if (var4 != -1) {
                     int var28 = var4;
                     byte var27 = 0;
                     String var26 = var3;
                     String var29 = var26.substring(var27, var28);
                     String var5 = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29.trim())
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
                     int var31 = var4 + 1;
                     String var30 = var3;
                     String var32 = var30.substring(var31);
                     String var6 = var32.trim();
                     String var33 = var6;
                     if (var33.length() >= 2) {
                        String var35 = "\"";
                        String var34 = var6;
                        if (var34.startsWith(var35)) {
                           String var37 = "\"";
                           String var36 = var6;
                           if (var36.endsWith(var37)) {
                              String var38 = var6;
                              int var41 = var38.length() - 1;
                              byte var40 = 1;
                              String var39 = var6;
                              var6 = var39.substring(var40, var41);
                           }
                        }
                     }

                     byte var43 = 92;
                     String var42 = var6;
                     if (var42.indexOf(var43) != -1) {
                        String var10001 = recoveredText$2();
                        String var46 = "\n";
                        String var45 = var10001;
                        String var44 = var6;
                        var6 = var44.replace(var45, var46);
                     }

                     byte var48 = 60;
                     String var47 = var6;
                     if (var47.indexOf(var48) != -1) {
                        String var61 = recoveredText$3();
                        Formatting var49 = Formatting.RED;
                        String var52 = var49.toString();
                        String var51 = var61;
                        String var50 = var6;
                        String var10000 = var50.replace(var51, var52);
                        var61 = recoveredText$4();
                        Formatting var53 = Formatting.YELLOW;
                        String var56 = var53.toString();
                        String var55 = var61;
                        String var54 = var10000;
                        var6 = var54.replace(var55, var56);
                     }

                     String var59 = var6;
                     String var58 = var5;
                     HashMap var57 = var1;
                     var57.put(var58, var59);
                  }
               }
            }
         }
      }
   
      } catch (Throwable $sourceException3) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException3);
      }
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "\u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "\\n";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "<red>";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "<yellow>";
   }
}
