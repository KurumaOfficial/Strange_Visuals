package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0077 implements MioContract1193, MioContract1450 {
   MODULES("Modules") {
      @Override
      public JsonElement toJson() {
         JsonObject var1 = new JsonObject();
         JsonObject var9 = var1;
         var var8 = this;
         var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9);
         ModuleManager var10 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var11 = (List)var10.getRegistry();
         Iterator var2 = var11.iterator();

         while (true) {
            Iterator var12 = var2;
            if (!var12.hasNext()) {
               return var1;
            }

            Iterator var13 = var2;
            Module var3 = (Module)var13.next();
            if (!(var3 instanceof MioType1768) && !(var3 instanceof FontsModule)) {
               JsonObject var4 = new JsonObject();
               String var10001 = recoveredText$0();
               Module var14 = var3;
               boolean var15 = var14.isToggled();
               Boolean var18 = var15;
               String var17 = var10001;
               JsonObject var16 = var4;
               var16.addProperty(var17, var18);
               JsonObject var5 = new JsonObject();
               int var20 = 2029360860;
               Module var19 = var3;
               List var21 = var19.getRegistry(var20);
               Iterator var6 = var21.iterator();

               while (true) {
                  Iterator var22 = var6;
                  if (!var22.hasNext()) {
                     JsonObject var33 = var5;
                     if (!MioType1380.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33)) {
                        var10001 = recoveredText$1();
                        JsonObject var36 = var5;
                        String var35 = var10001;
                        JsonObject var34 = var4;
                        var34.add(var35, var36);
                     }

                     Module var37 = var3;
                     var10001 = var37.getConfigName();
                     JsonObject var40 = var4;
                     String var39 = var10001;
                     JsonObject var38 = var1;
                     var38.add(var39, var40);
                     break;
                  }

                  Iterator var23 = var6;
                  MioType0042 var7 = (MioType0042)var23.next();
                  if (!(var7 instanceof MioType1595)) {
                     int var25 = -751463738;
                     MioType0042 var24 = var7;
                     if (!var24.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var25)) {
                        int var27 = -214931411;
                        MioType0042 var26 = var7;
                        if (!var26.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var27)) {
                           MioType0042 var28 = var7;
                           var10001 = var28.getConfigName();
                           MioType0042 var29 = var7;
                           JsonElement var32 = var29.toJson();
                           String var31 = var10001;
                           JsonObject var30 = var5;
                           var30.add(var31, var32);
                        }
                     }
                  }
               }
            }
         }
      }

      @Override
      public void fromJson(JsonElement var1) {
         MioType1198 var10000 = MioType1198.m$$wuj2AlWLoQtKqi7TfqP9s2HQMfyPHyMBQh1eYFLnVeV3SiEvuYdGUj1ux8W5c0TsyjZlWKPQFpifvJRGfNKg5JwtVd3lIn92P;
         JsonElement var2 = var1;
         JsonObject var10001 = var2.getAsJsonObject();
         int var5 = 821815748;
         JsonObject var4 = var10001;
         MioType1198 var3 = var10000;
         var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var5);
         super.fromJson(var1);
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "enabled";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "settings";
      }
   },
   BINDS("Binds") {
      @Override
      public JsonElement toJson() {
         JsonObject var1 = new JsonObject();
         JsonObject var6 = var1;
         var var5 = this;
         var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6);
         ModuleManager var7 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var8 = (List)var7.getRegistry();
         Iterator var2 = var8.iterator();

         while (true) {
            Iterator var9 = var2;
            if (!var9.hasNext()) {
               return var1;
            }

            Iterator var10 = var2;
            Module var3 = (Module)var10.next();
            if (!(var3 instanceof MioType1768)) {
               JsonObject var4 = new JsonObject();
               String var10001 = recoveredText$0();
               Module var11 = var3;
               Keybind var10002 = var11.getKeybind();
               int var13 = -1423410056;
               Keybind var12 = var10002;
               int var14 = var12.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var13);
               Integer var17 = var14;
               String var16 = var10001;
               JsonObject var15 = var4;
               var15.addProperty(var16, var17);
               var10001 = recoveredText$1();
               Module var18 = var3;
               var10002 = var18.getKeybind();
               int var20 = -789644938;
               Keybind var19 = var10002;
               Keybind.MioEnum1293 var21 = var19.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var20);
               String var22 = var21.name();
               String var25 = var22.toLowerCase();
               String var24 = var10001;
               JsonObject var23 = var4;
               var23.addProperty(var24, var25);
               var10001 = recoveredText$2();
               Module var26 = var3;
               var10002 = var26.getKeybind();
               int var28 = -235941614;
               Keybind var27 = var10002;
               boolean var29 = var27.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var28);
               Boolean var32 = var29;
               String var31 = var10001;
               JsonObject var30 = var4;
               var30.addProperty(var31, var32);
               Module var33 = var3;
               var10001 = var33.getConfigName();
               JsonObject var36 = var4;
               String var35 = var10001;
               JsonObject var34 = var1;
               var34.add(var35, var36);
            }
         }
      }

      @Override
      public void fromJson(JsonElement var1) {
         MioType1198 var10000 = MioType1198.m$$wuj2AlWLoQtKqi7TfqP9s2HQMfyPHyMBQh1eYFLnVeV3SiEvuYdGUj1ux8W5c0TsyjZlWKPQFpifvJRGfNKg5JwtVd3lIn92P;
         JsonElement var2 = var1;
         JsonObject var10001 = var2.getAsJsonObject();
         int var5 = -1447994129;
         JsonObject var4 = var10001;
         MioType1198 var3 = var10000;
         var3.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var4, var5);
         super.fromJson(var1);
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "key";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "state";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "mouse";
      }
   },
   HUD("Hud") {
      @Override
      public JsonElement toJson() {
         JsonObject var1 = new JsonObject();
         JsonObject var6 = var1;
         var var5 = this;
         var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6);
         ModuleManager var7 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var8 = (List)var7.getRegistry();
         Iterator var2 = var8.iterator();

         while (true) {
            Iterator var9 = var2;
            if (!var9.hasNext()) {
               return var1;
            }

            Iterator var10 = var2;
            Module var3 = (Module)var10.next();
            Module var12 = var3;
            var var11 = this;
            if (var11.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var12)) {
               Module var13 = var3;
               JsonElement var14 = var13.toJson();
               JsonObject var4 = var14.getAsJsonObject();
               String[] var16 = new String[]{recoveredText$0(), recoveredText$1(), recoveredText$2()};
               JsonObject var15 = var4;
               MioType1380.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15, var16);
               Module var17 = var3;
               String var10001 = var17.getConfigName();
               JsonObject var20 = var4;
               String var19 = var10001;
               JsonObject var18 = var1;
               var18.add(var19, var20);
            }
         }
      }

      @Override
      public void fromJson(JsonElement var1) {
         ModuleManager var5 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var6 = (List)var5.getRegistry();
         Iterator var2 = var6.iterator();

         while (true) {
            Iterator var7 = var2;
            if (!var7.hasNext()) {
               return;
            }

            Iterator var8 = var2;
            Module var3 = (Module)var8.next();
            Module var10 = var3;
            var var9 = this;
            if (var9.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var10)) {
               try {
                  JsonElement var11 = var1;
                  JsonObject var10000 = var11.getAsJsonObject();
                  Module var12 = var3;
                  String var14 = var12.getConfigName();
                  JsonObject var13 = var10000;
                  JsonElement var15 = var13.get(var14);
                  JsonObject var4 = var15.getAsJsonObject();
                  String[] var17 = new String[]{recoveredText$0(), recoveredText$1(), recoveredText$2()};
                  JsonObject var16 = var4;
                  MioType1380.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16, var17);
                  JsonObject var19 = var4;
                  Module var18 = var3;
                  var18.fromJson(var19);
               } catch (Exception var20) {
               }
            }
         }
      }

      private boolean m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Module var1) {
         return var1 instanceof MioType1768 || var1 instanceof HUDModule;
      }

      private static Exception a(Exception var0) {
         return var0;
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "key";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "state";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "mouse";
      }
   },
   COLORS("Colors") {
      private static final String c = "settings";

      @Override
      public JsonElement toJson() {
         JsonObject var1 = new JsonObject();
         JsonObject var9 = var1;
         var var8 = this;
         var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9);
         ModuleManager var10 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var11 = (List)var10.getRegistry();
         Iterator var2 = var11.iterator();

         while (true) {
            Iterator var12 = var2;
            if (!var12.hasNext()) {
               return var1;
            }

            Iterator var13 = var2;
            Module var3 = (Module)var13.next();
            if (!(var3 instanceof MioType1768)) {
               JsonObject var4 = new JsonObject();
               JsonObject var5 = new JsonObject();
               int var15 = 2029360860;
               Module var14 = var3;
               List var16 = var14.getRegistry(var15);
               Iterator var6 = var16.iterator();

               while (true) {
                  Iterator var17 = var6;
                  if (!var17.hasNext()) {
                     JsonObject var28 = var5;
                     String var27 = c;
                     JsonObject var26 = var4;
                     var26.add(var27, var28);
                     JsonObject var29 = var4;
                     if (!MioType1380.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29)) {
                        Module var30 = var3;
                        String var34 = var30.getConfigName();
                        JsonObject var33 = var4;
                        String var32 = var34;
                        JsonObject var31 = var1;
                        var31.add(var32, var33);
                     }
                     break;
                  }

                  Iterator var18 = var6;
                  MioType0042 var7 = (MioType0042)var18.next();
                  if (var7 instanceof MioType1595) {
                     int var20 = -214931411;
                     MioType0042 var19 = var7;
                     if (!var19.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var20)) {
                        MioType0042 var21 = var7;
                        String var10001 = var21.getConfigName();
                        MioType0042 var22 = var7;
                        JsonElement var25 = var22.toJson();
                        String var24 = var10001;
                        JsonObject var23 = var5;
                        var23.add(var24, var25);
                     }
                  }
               }
            }
         }
      }

      @Override
      public void fromJson(JsonElement var1) {
         MioType1198 var10000 = MioType1198.m$$wuj2AlWLoQtKqi7TfqP9s2HQMfyPHyMBQh1eYFLnVeV3SiEvuYdGUj1ux8W5c0TsyjZlWKPQFpifvJRGfNKg5JwtVd3lIn92P;
         JsonElement var2 = var1;
         JsonObject var10001 = var2.getAsJsonObject();
         Predicate<Module> lambdaLocal5 = var0 -> false;
         JsonObject var4 = var10001;
         MioType1198 var3 = var10000;
         var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, lambdaLocal5);
         super.fromJson(var1);
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }
   },
   VISUALS("Visuals") {
      private static final Set m$$BfO8PUkvETzoWg7nUXIcgxmyckGEPDwfNNeulZAzKPs6gMpvLgW5xGim0QkRZK4ppRwtisdVeqsmXVYbwJ7GRwTe7VUysD33K;
      private static final String[] c;
      private static final String[] d;
      private static final long[] g;
      private static final Integer[] h;
      private static final Object[] k;
      private static final String[] l;

      @Override
      public JsonElement toJson() {
         JsonObject var1 = new JsonObject();
         JsonObject var11 = var1;
         var var10 = this;
         var10.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var11);
         ModuleManager var12 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var13 = (List)var12.getRegistry();
         Iterator var2 = var13.iterator();

         while (true) {
            Iterator var14 = var2;
            if (!var14.hasNext()) {
               return var1;
            }

            Iterator var15 = var2;
            Module var3 = (Module)var15.next();
            if (!(var3 instanceof MioType1768)) {
               JsonObject var4 = new JsonObject();
               Module var17 = var3;
               var var16 = this;
               boolean var5 = var16.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var17);
               boolean var6 = var3 instanceof LogoutSpotsModule;
               if (var5 && !var6) {
                  String var10001 = recoveredText$0();
                  Module var18 = var3;
                  boolean var19 = var18.isToggled();
                  Boolean var22 = var19;
                  String var21 = var10001;
                  JsonObject var20 = var4;
                  var20.addProperty(var21, var22);
               }

               JsonObject var7 = new JsonObject();
               int var24 = 2029360860;
               Module var23 = var3;
               List var25 = var23.getRegistry(var24);
               Iterator var8 = var25.iterator();

               while (true) {
                  Iterator var26 = var8;
                  if (!var26.hasNext()) {
                     String var46 = recoveredText$1();
                     JsonObject var39 = var7;
                     String var38 = var46;
                     JsonObject var37 = var4;
                     var37.add(var38, var39);
                     JsonObject var40 = var4;
                     if (!MioType1380.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var40)) {
                        Module var41 = var3;
                        var46 = var41.getConfigName();
                        JsonObject var44 = var4;
                        String var43 = var46;
                        JsonObject var42 = var1;
                        var42.add(var43, var44);
                     }
                     break;
                  }

                  Iterator var27 = var8;
                  MioType0042 var9 = (MioType0042)var27.next();
                  int var29 = -214931411;
                  MioType0042 var28 = var9;
                  if (!var28.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var29)) {
                     MioType0042 var31 = var9;
                     var var30 = this;
                     if (var30.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var31) || var5) {
                        MioType0042 var32 = var9;
                        String var45 = var32.getConfigName();
                        MioType0042 var33 = var9;
                        JsonElement var36 = var33.toJson();
                        String var35 = var45;
                        JsonObject var34 = var7;
                        var34.add(var35, var36);
                     }
                  }
               }
            }
         }
      }

      @Override
      public void fromJson(JsonElement var1) {
         MioType1198 var10000 = MioType1198.m$$wuj2AlWLoQtKqi7TfqP9s2HQMfyPHyMBQh1eYFLnVeV3SiEvuYdGUj1ux8W5c0TsyjZlWKPQFpifvJRGfNKg5JwtVd3lIn92P;
         JsonElement var2 = var1;
         JsonObject var10001 = var2.getAsJsonObject();
         Predicate<Module> lambdaLocal5 = this::m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji;
         JsonObject var4 = var10001;
         MioType1198 var3 = var10000;
         var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, lambdaLocal5);
         super.fromJson(var1);
      }

      boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(Module var1) {
         if (var1 instanceof MioType1768) {
            return true;
         }

         Set var10000 = m$$BfO8PUkvETzoWg7nUXIcgxmyckGEPDwfNNeulZAzKPs6gMpvLgW5xGim0QkRZK4ppRwtisdVeqsmXVYbwJ7GRwTe7VUysD33K;
         Class var3 = var1.getClass();
         Set var2 = var10000;
         if (var2.contains(var3)) {
            return true;
         }

         int var5 = -595181626;
         Module var4 = var1;
         if (var4.getCategory(var5) != MioEnum1311.RENDER) {
            int var7 = -595181626;
            Module var6 = var1;
            if (var6.getCategory(var7) != MioEnum1311.HUD) {
               return false;
            }
         }

         return true;
      }

      boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0042 var1) {
         MioType0042 var2 = var1;
         String var10000 = var2.getName();
         String var4 = recoveredText$2();
         String var3 = var10000;
         if (var3.equalsIgnoreCase(var4)) {
            return true;
         }

         MioType0042 var5 = var1;
         var10000 = var5.getName();
         String var7 = recoveredText$3();
         String var6 = var10000;
         if (var6.equalsIgnoreCase(var7)) {
            return true;
         }

         MioType0042 var8 = var1;
         var10000 = var8.getName();
         String var10 = recoveredText$4();
         String var9 = var10000;
         if (!var9.equalsIgnoreCase(var10)) {
            MioType0042 var11 = var1;
            var10000 = var11.getName();
            String var13 = recoveredText$5();
            String var12 = var10000;
            if (!var12.equalsIgnoreCase(var13)) {
               return var1 instanceof MioType1595;
            }
         }

         return true;
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }

      private static void c() {
         k[0] = "+\u001bjX)O5\u0013p\u0017KS2\u000e";
         k[1] = "7[:U\t\u0017<T+\u001ah\u00197_/@";
         k[2] = "$4\u0010w7z/;\u00018Jb<<\bq";
         k[3] = boolean.class;
         l[3] = "java/lang/Boolean";
         k[4] = "rJi3Vq|C.;Qj1BczG+Ngs\u0012\fvqJ>gN{NH\u0013,UIPV#\u0014qUhd\u0004\u000euWxz>foWQg\u0003.U/Fcw\f\bOf}.*zD~\u001d\u001e/rM&e\u0013m\u0007r/F**\u000bhmBul{rPM\u0013'\u0006p^{\u0012oUmz\u001b\u0003\u0019L";
         k[5] = "\r6k>d*\u0003?,6c1N>awL\u0015Sb\u0007\u0015e'2k\u000b\u0016=&\u000e\u0004<;cv\u0015j1\u001fZ&,?'\u0001i)U;\u000eew\u000b\u000e?!+9\u0011#<'!8s+<=7c.(\u001e\u000b\u0001c0Xf44Gp\u0003\u0018r\u00038u\u0011\u0000r\u0019N5X\u0012*\u0012_68'(\u0010hqW?}\u0005U";
         k[6] = int.class;
         l[6] = "java/lang/Integer";
         k[7] = "\u0012/urW&\u001c&2zP=Q'\u007f;U/& nY|\u0000\u0019\u001f\rYx\u0011\u0007-\u0003J\\!%{\rO_\u007f\u001c9\u0012oH\r\u0014\u001f,O_=\u0019 \tP\u007f\u0006\u0013\u001f5-R\u000b'{\u0018&}\u0013+}0w\r\"9(\n\\U;8\b/fh\u001c*\u001e\u0016NR,9#\u0001sz\u001e\u0007\u00045FG-\u001a\u0002<Iy";
         k[8] = "$.+?W\u007f:&1p*o:";
         k[9] = "?84#JW47%l&T:5'#\n";
         k[10] = "H\u0019\u00132b\u0018V\u0011\t}\u0005\u0019G\n\u0004'#\u001f";
         k[11] = "/\u0010Eo$\u0005!\u0019\u0002g#\u001el\u0018O&\u007f)&F!5\u0005\f0G\bZ43\f;^4)\u000b\u0000\u0013%M\u0017_7\u0019,k%[\u00139?k\u001bY&\u00002a\u0001\u000e$%(v\u0004<\u0003 ?s=\u000f\n\u0012\u0013;\u001dS\u0012\u0019\u0019d\u001f$\u0017\u001b\u0019L7\u0004+'R4*\u0000\u0005\u0017\rv&8\u000e\u0018Rn\u0000(\r\u0013XD}Nw";
         k[12] = "G\u0012tB\rmI\u001b3J\nv\u0004\u001a~\u000b\u001eC\\#0\u001eT{m\u0004\u0018WPdA$\t{7tF\u0004*|,d_\u001c i\u0017Na\u001fkZ\u0017qOB,M\u0005D]91h\u000fNCN\bl3VE#\u0015\\#j_5bX4um>kN2e\u0018\u0002\u000ec<tD\u0006>]\\H\u001a\u0015\u0003VP:\u00120\u0018^>";
         k[13] = "tw\u000fG$gj\u007f\u0015\bI}rz\u001cE~{qx";
         k[14] = "&\u000f5\fU\u0019(\u0006r\u0004R\u0002e\u0007?E\f!\u00050o;\u000f\u0017\u000e\u0000\"\u0016\u000fOyXs\np\f!\u001aO/j\u0019x/S&t\u00069\rh/O\u001f2'W\u0002U;\u0011\u001ap\u0014f\u0018s\u0002+\u0012\b\u001e\u000f\u0006)0]#?>]U}\u001d\u0004\t\u007f\u0011zD\u00119C$d&\u00022\"'u=\u0004R-\u0006M\u000e&\u0005|(X";
         k[15] = "d\u001fr>V\u001cj\u001656Q\u0007'\u0017xwO+bL\u0014\u0018\u0007'Y\u0018-;g%{#\f\u0001R\u001bZ>&7YD;9\u00122\u000b'f\"+;]7z)\f\u001ax\u0003~ 4\u0006r;{*\u00112^<f\r+\u0012W5p\bo\u001fl6X=%`x4@.?6R\u0001zB\u0016ep =49\u000bR)0\u0019\u000e4n";
         k[16] = "<K\fYx`0C\r\u00121h,K\u000fYU|0J$\u001bzb:J\u0015";
         k[17] = "fe\u001cPN\rjm\u001d\u001b\u0007\u0005ve\u001fPc\u0011jd>\u001cC\u0007f~";
         k[18] = void.class;
         l[18] = "java/lang/Void";
         k[19] = "=b\u007fI\u0005X3k8A\u0002C~ju\u0000^t44\u001b\u0013$Q\"52|\u0015n\u001eId\u0012\bV\u0012a\u001fk6\u0002%k\u0016M\u0004\u0006\u0001K\u0005M:\u00044r\bG S6W\u0012P%a\u0011R\u0005U\u001cR\u0018`)\u001d<\u000e\u0000k#B>y\u0005i#j\u0016Y9Uh\u0012\u000b]\u0017e7P\u0007e\u001cjhH!u\u001fabb\\";
         k[20] = "\u0013x\u001f\u000b#9\u001dqX\u0003$\"Pp\u0015B$g5,]\u000e~\u000e\u0013.\u0002T,5:U^\nreKQaV.5IKg_\f?Gnt\u000fza'wAQ}\u000e\u0015sa$r\u0005\u0011Y\u0005+%f\tjV2!::y[5\u001caM*x\t\b\u0015\u0010vf\u0000+\u0004Mn\u0001\u0003s/:r\u0005\n{4H(vT/";
         k[21] = "\b}Np2Z\u0006t\tx5AKuD9<Z(-S\u007foY\u0012zTD>\r.|Px1P\u000bW1%2Q!n\txmL\"V\u0017d:\u0002!W+_<v\u001d!YI\u0017z\u0015^//)\u00062|\u0013$.z-)\u0004n\u0019[\u000eI6(\rC\nm/[jV\u0011H1~ky. :g\u000bx\nq\b|\u000e";
         k[22] = "&U$YT?8]>\u0016\u001c?\"W&Q\u0015$bd ]\u001e#/U&]";
         k[23] = "\u0005\"\u000e\u007f\u0019rR%\u00105b{S;,*\ruE;\f6b(Q9\n{\biE)\u0014G\u0007n\u0004+\u0018 \fiBG";
         k[24] = ">\u000eq\n\u0004#c\b#\bv/i\u0005c\u00151?\u0000[~\u0006H6kQu\u001e\u0017Q>\u000eq\n\u0004#c\b#\bv";
         k[25] = "/w\u0015}\u0013\u0014~(]{j\f}9QESQ/2Iz\u0015\u0010t%-";
         k[26] = "umdD\u0007\\>,g\u0018j\u0004i\u007fh@*\u001f4\u000f;\u0002(\u000f%jw\u001c6(<:\u007f;Z\u001c\u0000\u001fm\u00053\"\u000b?J@5_\u0007.m\u0000Q-\u0015l8\u0004T:>\u000ed;,\u0003\u0019\u0010L\u001c+9~3c3P \u001f\b\u007fAR*}\u0013]\u00125\u0000\t\u000fb\u0003'_\u00059Y\u0006\b\u0002=-d?4\nt1g}Q\u0004=k}\u001b\u0006\u0003#!\u0006G\n\u001f{4mM\u0001\u0007$S";
         k[27] = "{H=^\u000b\u000e,O#\u0014p\u0007-Q\u000e\u000f\f\u0005/J?\u0017pT/S9Z\u001a\u0015;C'fL\u0015%M5\u0006\u0012\u000exWE";
         k[28] = "!r.\u0018=?xn;_^/|o\u001dL1!jo=P^q~o>C</v#5!";
         k[29] = "#-kyF|,g0)$if0F\u0019tl\u0014r4)IA\u000eN[y~f\u000ePO\u001cVb8CF\u0004aK3RC\u0007\u001c<:Ac\u001cvtzE9~[v\u0014Zj\u001db}u@P\rUR4U9\u0005Ga\u0005pD\u001b_T*gL?N\\.W@:gp5\"5\u0005iF\u0000Qh'^a\u0014mjC\u0018c4`5)Yw$~\tyDrt{bsOj+\u001c";
         k[30] = "r6\"@\u0003T%1<\nxS2\u000f=\u0017\u0017V$?ZB\u0018Lw41H\u0013T(S";
         k[31] = " \fB\"H\u0004$\u0006\u001cf:E.*\u0002{\\9#\u0006\u0018~GU*\u0012\u001d#:";
         k[32] = "p\u001a~\u0010\"q\u007fP%@@ntWWM&oxDZC%l\u0019\u0012{\u001a0qaBdU)\u0001";
         k[33] = "\u0018`,\t\u001eOH\u007fc\u0010nZXzu\u001d\u0015vNa{\u0003\u0003|H|qyWP\u0011wl\u0001\u0007O^n\u001cC\u000eI\u001f`wI\u0005Q@\u0007";
         k[34] = "q\u0007w}b\\g\t%{\r\u0004v\u0006\u0018;j]j\u001a`ku\u0012sjrll\u000fg\u0006{xiR\u001a\u0001f`h\u0011 V\"s<m";
         k[35] = "jx#P\"x!9 \fO vj1T\u0016\u0005f\u0002z\t)(+w8\u0004\u0016*\u0006<#6\b46\u0004\u0007*0\u0006\u0011\u001e\u0003( \u0018+v\u0019(\t\u0005\u0016>#P\u001e\u0001b\u001c~0>\u001f;:\f;&\u007f\u000b?\u00042~\u0007\u0006}q\rw$?:}\u00175 `|\r\r\b/\u00067p\u000f\u0006\u0019\u0007\u007f#\u0012\"y\u0016\t:i&t8|#\u0019)>c,AS/;d!*Y$#;F";
         k[36] = "ASg\"<cQ\fh#V6\u0003EU\u0013\u00078}To\u000f02O\n`37.a8P6\u001a)s\u00075>+ic\"P/\u001a5W\u0000q,\u001f\u0018@,ph7/R;1.o,D;8\f3\u0016d8Kk\r/\u0010\u0014h\f<>h2x\n\u0006\nu\fO85\u0001T,n\n*\bA\u0017rli\u0015e\bLS=>@\u0016fb+0\u0012\u0010\t=9hM\rdc(4\u001fib-46SS5i'b/";
         k[37] = "N+\u0012\u0015\rI\u001ftZ\u0013tW\u0018nl@\u0004Kq/JSJP\u001a%AK\u00157";
         k[38] = "WO1\u00172?\\Hw{;62\f0D'<\rJq\u001f0X\u000b\u000e4\u00008gMOo\u0017\\a\t\np\u001fc'HQg{ec\rNoD#\"VY\u000bBggIQ4\u0004&<^52@c#V\nt\u0001842\f0D'<\rJq\u001f0XWO1\u00172?\\Hw{";
         k[39] = "=U\"\u001e6\u00037\u0006dJSVk\u0010\u001fL6T\u0006U>\u0015#I~\u0005!Z:9";
         k[40] = "JJu\u0014H9\u0014KcTy+\u0010Ox@\u0018&\f)=\u0012F;\u0013\u0016{S\u001d,w\u0013dWG'\u001c\u0019oO\u0018@";
         k[41] = "\u0013Ghj\t7\u0018@.\u0006\u0006,\u001bG;z\u0000*v\u0002l>_)\bS3vYP";
         k[42] = "\u0003\u007f4\u000e8TTx*DC]Uf\u0007Q%\\Yu\n_&_8#+\u00063B@s4I*2";
         k[43] = "7[{[\n};[y\bgqw\u0013f^>Tg{-\u0003\u0001y*\u000eo\u000e>{\u0007Et< e7}P \u0018W\u0010gT\"\bI*\u000fN\"!T\u0017GtZ6Pce):\u0016N:C[1\u000e.\nFS8VV\u0007\u0004&\u0007_u>C*\u001d\u001dqa\u0005Z\u0007 ~\u0007N'\u0005.H\u0006\u0006t\u0018\n(\u0017pmc\fy4@yR\u001awfF\u0016\b\u0019v>C,_]ej?";
         k[44] = "s\u007fepv\u001aeq7v\u0019Bt~Ru~Suhv~\u0019\u0012\u007f\"z\u007faB`mc\u000f'Dw`x}zB%b\ndgI}n03#Z)\u0012";
         k[45] = "]/J_\u000f\u001c_hG\u0002d\u0010\u001c:\u007fy5\u001eb+Ee\u0002\u0014PuJY\u0005\b~Gz\\(\u000flx\u001fT\u0019O|]zE(\u0013H\u007f[F->_SZ\u0002\u0005\tMD\u001bD]\n[D\u0012f\u00010{Ga\u0001?\t\u000fkBf\u000e\u0018wMR`4,jseR\u0007'KSD`\u0018.^hX\u0006[3zwf9\u000f\u0018_iL\b\u0019\u0016\ro#\u0003\u0004\u000b\u000eqH\t\u000f\u0013Q\u0016";
         k[46] = "X2#^JCQ&&\u00037@_ \u000bGuTU:\u0005VUBY BWZ@M3sAT\u0012K\\";
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "enabled";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "settings";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "render";
      }

      // $VF: synthetic method
      private static String recoveredText$3() {
         return "linewidth";
      }

      // $VF: synthetic method
      private static String recoveredText$4() {
         return "colormode";
      }

      // $VF: synthetic method
      private static String recoveredText$5() {
         return "rendermode";
      }

      static {
         String[] var22 = new String[]{
            "=\u00fe\u00cebJ\u00d8j\u00cb",
            "\u008c\u00839\u00b1\u0006}E",
            "IcJ\u0081\u00da\u00df\b_\u00e6",
            "\u00cf\u00fe\u00abr\u00b3\u00d4\u00d2\u00c9\u00fe\u00de",
            "\u00f4\u001b\u0011B\u00f6\u00e8#-\u00e4",
            "\u0094\u00b6\u00c0{\u00de\u00f5"
         };
         c = var22;
         String[] var23 = new String[6];
         d = var23;
         long[] var24 = new long[]{4958021487836062394L, -981830906701804066L, -7010904384112363416L, 8890550781130460212L};
         g = var24;
         Integer[] var25 = new Integer[4];
         h = var25;
         Object[] var26 = new Object[]{
            "+\u001bjX)O5\u0013p\u0017KS2\u000e",
            "7[:U\t\u0017<T+\u001ah\u00197_/@",
            "$4\u0010w7z/;\u00018Jb<<\bq",
            boolean.class,
            "rJi3Vq|C.;Qj1BczG+Ngs\u0012\fvqJ>gN{NH\u0013,UIPV#\u0014qUhd\u0004\u000euWxz>foWQg\u0003.U/Fcw\f\bOf}.*zD~\u001d\u001e/rM&e\u0013m\u0007r/F**\u000bhmBul{rPM\u0013'\u0006p^{\u0012oUmz\u001b\u0003\u0019L",
            "\r6k>d*\u0003?,6c1N>awL\u0015Sb\u0007\u0015e'2k\u000b\u0016=&\u000e\u0004<;cv\u0015j1\u001fZ&,?'\u0001i)U;\u000eew\u000b\u000e?!+9\u0011#<'!8s+<=7c.(\u001e\u000b\u0001c0Xf44Gp\u0003\u0018r\u00038u\u0011\u0000r\u0019N5X\u0012*\u0012_68'(\u0010hqW?}\u0005U",
            int.class,
            "\u0012/urW&\u001c&2zP=Q'\u007f;U/& nY|\u0000\u0019\u001f\rYx\u0011\u0007-\u0003J\\!%{\rO_\u007f\u001c9\u0012oH\r\u0014\u001f,O_=\u0019 \tP\u007f\u0006\u0013\u001f5-R\u000b'{\u0018&}\u0013+}0w\r\"9(\n\\U;8\b/fh\u001c*\u001e\u0016NR,9#\u0001sz\u001e\u0007\u00045FG-\u001a\u0002<Iy",
            "$.+?W\u007f:&1p*o:",
            "?84#JW47%l&T:5'#\n",
            "H\u0019\u00132b\u0018V\u0011\t}\u0005\u0019G\n\u0004'#\u001f",
            "/\u0010Eo$\u0005!\u0019\u0002g#\u001el\u0018O&\u007f)&F!5\u0005\f0G\bZ43\f;^4)\u000b\u0000\u0013%M\u0017_7\u0019,k%[\u00139?k\u001bY&\u00002a\u0001\u000e$%(v\u0004<\u0003 ?s=\u000f\n\u0012\u0013;\u001dS\u0012\u0019\u0019d\u001f$\u0017\u001b\u0019L7\u0004+'R4*\u0000\u0005\u0017\rv&8\u000e\u0018Rn\u0000(\r\u0013XD}Nw",
            "G\u0012tB\rmI\u001b3J\nv\u0004\u001a~\u000b\u001eC\\#0\u001eT{m\u0004\u0018WPdA$\t{7tF\u0004*|,d_\u001c i\u0017Na\u001fkZ\u0017qOB,M\u0005D]91h\u000fNCN\bl3VE#\u0015\\#j_5bX4um>kN2e\u0018\u0002\u000ec<tD\u0006>]\\H\u001a\u0015\u0003VP:\u00120\u0018^>",
            "tw\u000fG$gj\u007f\u0015\bI}rz\u001cE~{qx",
            "&\u000f5\fU\u0019(\u0006r\u0004R\u0002e\u0007?E\f!\u00050o;\u000f\u0017\u000e\u0000\"\u0016\u000fOyXs\np\f!\u001aO/j\u0019x/S&t\u00069\rh/O\u001f2'W\u0002U;\u0011\u001ap\u0014f\u0018s\u0002+\u0012\b\u001e\u000f\u0006)0]#?>]U}\u001d\u0004\t\u007f\u0011zD\u00119C$d&\u00022\"'u=\u0004R-\u0006M\u000e&\u0005|(X",
            "d\u001fr>V\u001cj\u001656Q\u0007'\u0017xwO+bL\u0014\u0018\u0007'Y\u0018-;g%{#\f\u0001R\u001bZ>&7YD;9\u00122\u000b'f\"+;]7z)\f\u001ax\u0003~ 4\u0006r;{*\u00112^<f\r+\u0012W5p\bo\u001fl6X=%`x4@.?6R\u0001zB\u0016ep =49\u000bR)0\u0019\u000e4n",
            "<K\fYx`0C\r\u00121h,K\u000fYU|0J$\u001bzb:J\u0015",
            "fe\u001cPN\rjm\u001d\u001b\u0007\u0005ve\u001fPc\u0011jd>\u001cC\u0007f~",
            void.class,
            "=b\u007fI\u0005X3k8A\u0002C~ju\u0000^t44\u001b\u0013$Q\"52|\u0015n\u001eId\u0012\bV\u0012a\u001fk6\u0002%k\u0016M\u0004\u0006\u0001K\u0005M:\u00044r\bG S6W\u0012P%a\u0011R\u0005U\u001cR\u0018`)\u001d<\u000e\u0000k#B>y\u0005i#j\u0016Y9Uh\u0012\u000b]\u0017e7P\u0007e\u001cjhH!u\u001fabb\\",
            "\u0013x\u001f\u000b#9\u001dqX\u0003$\"Pp\u0015B$g5,]\u000e~\u000e\u0013.\u0002T,5:U^\nreKQaV.5IKg_\f?Gnt\u000fza'wAQ}\u000e\u0015sa$r\u0005\u0011Y\u0005+%f\tjV2!::y[5\u001caM*x\t\b\u0015\u0010vf\u0000+\u0004Mn\u0001\u0003s/:r\u0005\n{4H(vT/",
            "\b}Np2Z\u0006t\tx5AKuD9<Z(-S\u007foY\u0012zTD>\r.|Px1P\u000bW1%2Q!n\txmL\"V\u0017d:\u0002!W+_<v\u001d!YI\u0017z\u0015^//)\u00062|\u0013$.z-)\u0004n\u0019[\u000eI6(\rC\nm/[jV\u0011H1~ky. :g\u000bx\nq\b|\u000e",
            "&U$YT?8]>\u0016\u001c?\"W&Q\u0015$bd ]\u001e#/U&]",
            "\u0005\"\u000e\u007f\u0019rR%\u00105b{S;,*\ruE;\f6b(Q9\n{\biE)\u0014G\u0007n\u0004+\u0018 \fiBG",
            ">\u000eq\n\u0004#c\b#\bv/i\u0005c\u00151?\u0000[~\u0006H6kQu\u001e\u0017Q>\u000eq\n\u0004#c\b#\bv",
            "/w\u0015}\u0013\u0014~(]{j\f}9QESQ/2Iz\u0015\u0010t%-",
            "umdD\u0007\\>,g\u0018j\u0004i\u007fh@*\u001f4\u000f;\u0002(\u000f%jw\u001c6(<:\u007f;Z\u001c\u0000\u001fm\u00053\"\u000b?J@5_\u0007.m\u0000Q-\u0015l8\u0004T:>\u000ed;,\u0003\u0019\u0010L\u001c+9~3c3P \u001f\b\u007fAR*}\u0013]\u00125\u0000\t\u000fb\u0003'_\u00059Y\u0006\b\u0002=-d?4\nt1g}Q\u0004=k}\u001b\u0006\u0003#!\u0006G\n\u001f{4mM\u0001\u0007$S",
            "{H=^\u000b\u000e,O#\u0014p\u0007-Q\u000e\u000f\f\u0005/J?\u0017pT/S9Z\u001a\u0015;C'fL\u0015%M5\u0006\u0012\u000exWE",
            "!r.\u0018=?xn;_^/|o\u001dL1!jo=P^q~o>C</v#5!",
            "#-kyF|,g0)$if0F\u0019tl\u0014r4)IA\u000eN[y~f\u000ePO\u001cVb8CF\u0004aK3RC\u0007\u001c<:Ac\u001cvtzE9~[v\u0014Zj\u001db}u@P\rUR4U9\u0005Ga\u0005pD\u001b_T*gL?N\\.W@:gp5\"5\u0005iF\u0000Qh'^a\u0014mjC\u0018c4`5)Yw$~\tyDrt{bsOj+\u001c",
            "r6\"@\u0003T%1<\nxS2\u000f=\u0017\u0017V$?ZB\u0018Lw41H\u0013T(S",
            " \fB\"H\u0004$\u0006\u001cf:E.*\u0002{\\9#\u0006\u0018~GU*\u0012\u001d#:",
            "p\u001a~\u0010\"q\u007fP%@@ntWWM&oxDZC%l\u0019\u0012{\u001a0qaBdU)\u0001",
            "\u0018`,\t\u001eOH\u007fc\u0010nZXzu\u001d\u0015vNa{\u0003\u0003|H|qyWP\u0011wl\u0001\u0007O^n\u001cC\u000eI\u001f`wI\u0005Q@\u0007",
            "q\u0007w}b\\g\t%{\r\u0004v\u0006\u0018;j]j\u001a`ku\u0012sjrll\u000fg\u0006{xiR\u001a\u0001f`h\u0011 V\"s<m",
            "jx#P\"x!9 \fO vj1T\u0016\u0005f\u0002z\t)(+w8\u0004\u0016*\u0006<#6\b46\u0004\u0007*0\u0006\u0011\u001e\u0003( \u0018+v\u0019(\t\u0005\u0016>#P\u001e\u0001b\u001c~0>\u001f;:\f;&\u007f\u000b?\u00042~\u0007\u0006}q\rw$?:}\u00175 `|\r\r\b/\u00067p\u000f\u0006\u0019\u0007\u007f#\u0012\"y\u0016\t:i&t8|#\u0019)>c,AS/;d!*Y$#;F",
            "ASg\"<cQ\fh#V6\u0003EU\u0013\u00078}To\u000f02O\n`37.a8P6\u001a)s\u00075>+ic\"P/\u001a5W\u0000q,\u001f\u0018@,ph7/R;1.o,D;8\f3\u0016d8Kk\r/\u0010\u0014h\f<>h2x\n\u0006\nu\fO85\u0001T,n\n*\bA\u0017rli\u0015e\bLS=>@\u0016fb+0\u0012\u0010\t=9hM\rdc(4\u001fib-46SS5i'b/",
            "N+\u0012\u0015\rI\u001ftZ\u0013tW\u0018nl@\u0004Kq/JSJP\u001a%AK\u00157",
            "WO1\u00172?\\Hw{;62\f0D'<\rJq\u001f0X\u000b\u000e4\u00008gMOo\u0017\\a\t\np\u001fc'HQg{ec\rNoD#\"VY\u000bBggIQ4\u0004&<^52@c#V\nt\u0001842\f0D'<\rJq\u001f0XWO1\u00172?\\Hw{",
            "=U\"\u001e6\u00037\u0006dJSVk\u0010\u001fL6T\u0006U>\u0015#I~\u0005!Z:9",
            "JJu\u0014H9\u0014KcTy+\u0010Ox@\u0018&\f)=\u0012F;\u0013\u0016{S\u001d,w\u0013dWG'\u001c\u0019oO\u0018@",
            "\u0013Ghj\t7\u0018@.\u0006\u0006,\u001bG;z\u0000*v\u0002l>_)\bS3vYP",
            "\u0003\u007f4\u000e8TTx*DC]Uf\u0007Q%\\Yu\n_&_8#+\u00063B@s4I*2",
            "7[{[\n};[y\bgqw\u0013f^>Tg{-\u0003\u0001y*\u000eo\u000e>{\u0007Et< e7}P \u0018W\u0010gT\"\bI*\u000fN\"!T\u0017GtZ6Pce):\u0016N:C[1\u000e.\nFS8VV\u0007\u0004&\u0007_u>C*\u001d\u001dqa\u0005Z\u0007 ~\u0007N'\u0005.H\u0006\u0006t\u0018\n(\u0017pmc\fy4@yR\u001awfF\u0016\b\u0019v>C,_]ej?",
            "s\u007fepv\u001aeq7v\u0019Bt~Ru~Suhv~\u0019\u0012\u007f\"z\u007faB`mc\u000f'Dw`x}zB%b\ndgI}n03#Z)\u0012",
            "]/J_\u000f\u001c_hG\u0002d\u0010\u001c:\u007fy5\u001eb+Ee\u0002\u0014PuJY\u0005\b~Gz\\(\u000flx\u001fT\u0019O|]zE(\u0013H\u007f[F->_SZ\u0002\u0005\tMD\u001bD]\n[D\u0012f\u00010{Ga\u0001?\t\u000fkBf\u000e\u0018wMR`4,jseR\u0007'KSD`\u0018.^hX\u0006[3zwf9\u000f\u0018_iL\b\u0019\u0016\ro#\u0003\u0004\u000b\u000eqH\t\u000f\u0013Q\u0016",
            "X2#^JCQ&&\u00037@_ \u000bGuTU:\u0005VUBY BWZ@M3sAT\u0012K\\"
         };
         k = var26;
         String[] var27 = new String[47];
         var27[3] = "java/lang/Boolean";
         var27[6] = "java/lang/Integer";
         var27[18] = "java/lang/Void";
         l = var27;
         Class<KillEffectsModule> var21 = KillEffectsModule.class;
         Class<SwingModule> var20 = SwingModule.class;
         Class<NotificationsModule> var19 = NotificationsModule.class;
         Class<ColorsModule> var18 = ColorsModule.class;
         Class<HUDModule> var17 = HUDModule.class;
         Class<FontsModule> var16 = FontsModule.class;
         Class<UIModule> var15 = UIModule.class;
         m$$BfO8PUkvETzoWg7nUXIcgxmyckGEPDwfNNeulZAzKPs6gMpvLgW5xGim0QkRZK4ppRwtisdVeqsmXVYbwJ7GRwTe7VUysD33K = new HashSet<>(
            List.of(var15, var16, var17, var18, var19, var20, var21)
         );
      }
   },
   MACRO("Macro") {
      @Override
      public JsonElement toJson() {
         MioType0509 var1 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         return var1.toJson();
      }

      @Override
      public void fromJson(JsonElement var1) {
         MioType0509 var4 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         synchronized ((List)var4.getRegistry()) {
            MioType0509 var5 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
            List var6 = (List)var5.getRegistry();
            var6.clear();
            JsonElement var8 = var1;
            MioType0509 var7 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
            var7.fromJson(var8);
         }
      }
   },
   ALL("All") {
      @Override
      public JsonElement toJson() {
         ModuleManager var1 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         JsonElement var2 = var1.toJson();
         return var2.getAsJsonObject();
      }
   };

   private final String m$$oHbqQAiCX9e4SzJ3b8rZc4FkWcs4MrbUSRz4xmWuIpcFkTsdo7QMF5fOn7r9YLLMk9meSqCmkXa5eCteabh1xmi3Z81CTjX4w;
   private final Path m$$ptUWc8SxvUpRLEwo2wHkkYGrJlIqEw5sZtvsVxMCxULuNMvzl7lI15XJKvRAqW8gzhj22TM5QxyEMA5vGqEgaIQpmZIFEVOzh;

   MioEnum0077(String var3) {
      this.m$$oHbqQAiCX9e4SzJ3b8rZc4FkWcs4MrbUSRz4xmWuIpcFkTsdo7QMF5fOn7r9YLLMk9meSqCmkXa5eCteabh1xmi3Z81CTjX4w = var3;
      Path var10001 = MioType0151.m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f;
      String var4 = var3;
      String var6 = var4.toLowerCase();
      Path var5 = var10001;
      this.m$$ptUWc8SxvUpRLEwo2wHkkYGrJlIqEw5sZtvsVxMCxULuNMvzl7lI15XJKvRAqW8gzhj22TM5QxyEMA5vGqEgaIQpmZIFEVOzh = var5.resolve(var6);
   }

   public Path m$$HdjXM5DtoEmDSNvbKuVFt1ZWaOwCtcznQKymFIa7xDN7MOSDreEy6czWa6jCrMVKdssldEfMs2ZF7GY8Hvu7fZkWFskiikKA6() {
      return this.m$$ptUWc8SxvUpRLEwo2wHkkYGrJlIqEw5sZtvsVxMCxULuNMvzl7lI15XJKvRAqW8gzhj22TM5QxyEMA5vGqEgaIQpmZIFEVOzh;
   }

   public static MioEnum0077 m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(String var0) {
      for (MioEnum0077 var4 : values()) {
         MioEnum0077 var5 = var4;
         String var10000 = var5.getName();
         String var7 = var0;
         String var6 = var10000;
         if (var6.equalsIgnoreCase(var7)) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public String getName() {
      return this.m$$oHbqQAiCX9e4SzJ3b8rZc4FkWcs4MrbUSRz4xmWuIpcFkTsdo7QMF5fOn7r9YLLMk9meSqCmkXa5eCteabh1xmi3Z81CTjX4w;
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var3 = var1;
      ModuleManager var2 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      var2.fromJson(var3);
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(JsonObject var1) {
      String var10001 = recoveredText$0();
      String var4 = recoveredText$1();
      String var3 = var10001;
      JsonObject var2 = var1;
      var2.addProperty(var3, var4);
      var10001 = recoveredText$2();
      MioEnum0077 var5 = this;
      String var10002 = var5.getName();
      Locale var7 = Locale.ROOT;
      String var6 = var10002;
      String var10 = var6.toLowerCase(var7);
      String var9 = var10001;
      JsonObject var8 = var1;
      var8.addProperty(var9, var10);
   }

   // $VF: synthetic method
   private static MioEnum0077[] m$$fnydLyxuhq4FEX8x8yVEZ81RqErh2Zvi8aIT09yZj0PJPeg0fAg2O6FDqt1E2huEltjaaNo8wmbiPP0XON4S4RZqT5a2RoJHi() {
      return new MioEnum0077[]{MODULES, BINDS, HUD, COLORS, VISUALS, MACRO, ALL};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "client";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "mio-fabric";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "category";
   }
}
