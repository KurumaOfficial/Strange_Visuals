package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0354 {
   FUTURE("Future") {
      @Override
      public List m$$7IJ1t60doeOCMDDaZXBtB1SBy9Wzg5VTMvmJs6X1uvxywEWsm7YaqBBFM8zZ5ZwKrOZqDHqCOjIoyMmIxzcqmWtiPao4QgmOr() {
      try {

         String var10 = recoveredText$0();
         String var1 = System.getProperty(var10);
         String var12 = File.separator;
         String var11 = var1;
         if (!var11.endsWith(var12)) {
            var1 = var1 + File.separator;
         }

         String var10001 = recoveredText$1();
         Object[] var14 = new Object[]{File.separator};
         String var13 = var10001;
         var1 = var1 + var13.formatted(var14);
         File var2 = new File(var1);
         File var15 = var2;
         if (var15.exists()) {
            File var16 = var2;
            if (var16.isFile()) {
               FileInputStream var3 = new FileInputStream(var2);
               FileInputStream var17 = var3;
               byte[] var4 = var17.readAllBytes();
               FileInputStream var18 = var3;
               var18.close();
               if (var4.length == 0) {
                  return Collections.emptyList();
               }

               ArrayList var5 = new ArrayList();
               Gson var10000 = MioContract1416.m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
               var10001 = new String(var4, StandardCharsets.UTF_8);
               Class<JsonArray> var21 = JsonArray.class;
               String var20 = var10001;
               Gson var19 = var10000;
               JsonArray var6 = var19.fromJson(var20, var21);
               int var7 = 0;

               while (true) {
                  JsonArray var22 = var6;
                  if (var7 >= var22.size()) {
                     return var5;
                  }

                  int var24 = var7;
                  JsonArray var23 = var6;
                  JsonElement var25 = var23.get(var24);
                  JsonObject var8 = var25.getAsJsonObject();
                  String var27 = recoveredText$2();
                  JsonObject var26 = var8;
                  if (var26.has(var27)) {
                     String var29 = recoveredText$2();
                     JsonObject var28 = var8;
                     JsonElement var30 = var28.get(var29);
                     String var9 = var30.getAsString();
                     String var32 = var9;
                     ArrayList var31 = var5;
                     if (!var31.contains(var32)) {
                        String var34 = var9;
                        ArrayList var33 = var5;
                        var33.add(var34);
                     }
                  }

                  var7++;
               }
            }
         }

         throw new FileNotFoundException();
      
      } catch (Throwable $sourceException6) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException6);
      }
}

      private static CrashException a(CrashException var0) {
         return var0;
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "user.home";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "Future%sfriends.json";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "friend-label";
      }
   },
   RUSHERHACK("RusherHack") {
      @Override
      public List m$$7IJ1t60doeOCMDDaZXBtB1SBy9Wzg5VTMvmJs6X1uvxywEWsm7YaqBBFM8zZ5ZwKrOZqDHqCOjIoyMmIxzcqmWtiPao4QgmOr() {
      try {

         String var10002 = File.separator;
         String var10003 = File.separator;
         File var1 = new File(recoveredText$0() + var10002 + recoveredText$1() + var10003 + recoveredText$2());
         File var10 = var1;
         if (var10.exists()) {
            File var11 = var1;
            if (var11.isFile()) {
               FileInputStream var2 = new FileInputStream(var1);
               FileInputStream var12 = var2;
               byte[] var3 = var12.readAllBytes();
               FileInputStream var13 = var2;
               var13.close();
               if (var3.length == 0) {
                  return Collections.emptyList();
               }

               ArrayList var4 = new ArrayList();
               Gson var10000 = MioContract1416.m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
               String var10001 = new String(var3, StandardCharsets.UTF_8);
               Class<JsonArray> var16 = JsonArray.class;
               String var15 = var10001;
               Gson var14 = var10000;
               JsonArray var5 = var14.fromJson(var15, var16);
               int var6 = 0;

               while (true) {
                  JsonArray var17 = var5;
                  if (var6 >= var17.size()) {
                     return var4;
                  }

                  int var19 = var6;
                  JsonArray var18 = var5;
                  JsonElement var20 = var18.get(var19);
                  JsonObject var7 = var20.getAsJsonObject();
                  String var22 = recoveredText$3();
                  JsonObject var21 = var7;
                  if (var21.has(var22)) {
                     String var24 = recoveredText$4();
                     JsonObject var23 = var7;
                     if (var23.has(var24)) {
                        String var26 = recoveredText$3();
                        JsonObject var25 = var7;
                        JsonElement var27 = var25.get(var26);
                        String var8 = var27.getAsString();
                        String var29 = recoveredText$4();
                        JsonObject var28 = var7;
                        JsonElement var30 = var28.get(var29);
                        String var9 = var30.getAsString();
                        String var37 = recoveredText$5();
                        String var32 = var9;
                        String var31 = var37;
                        if (var31.equalsIgnoreCase(var32)) {
                           String var34 = var8;
                           ArrayList var33 = var4;
                           if (!var33.contains(var34)) {
                              String var36 = var8;
                              ArrayList var35 = var4;
                              var35.add(var36);
                           }
                        }
                     }
                  }

                  var6++;
               }
            }
         }

         throw new FileNotFoundException();
      
      } catch (Throwable $sourceException7) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException7);
      }
}

      private static CrashException a(CrashException var0) {
         return var0;
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "rusherhack";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "config";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "relations.json";
      }

      // $VF: synthetic method
      private static String recoveredText$3() {
         return "username";
      }

      // $VF: synthetic method
      private static String recoveredText$4() {
         return "state";
      }

      // $VF: synthetic method
      private static String recoveredText$5() {
         return "FRIEND";
      }
   },
   METEOR("Meteor") {
      @Override
      public List m$$7IJ1t60doeOCMDDaZXBtB1SBy9Wzg5VTMvmJs6X1uvxywEWsm7YaqBBFM8zZ5ZwKrOZqDHqCOjIoyMmIxzcqmWtiPao4QgmOr() {
      try {

         String var10002 = File.separator;
         File var1 = new File(recoveredText$0() + var10002 + recoveredText$1());
         File var4 = var1;
         if (var4.exists()) {
            File var5 = var1;
            if (var5.isFile()) {
               File var6 = var1;
               if (var6.length() != 0L) {
                  ArrayList var2 = new ArrayList();
                  File var7 = var1;
                  Path var8 = var7.toPath();
                  NbtCompound var3 = NbtIo.read(var8);
                  String var10 = recoveredText$2();
                  NbtCompound var9 = var3;
                  Optional var10000 = var9.getList(var10);
                  Consumer<NbtList> lambdaLocal12 = var1x -> {
                     NbtList var6x = var1x;
                     Iterator var2x = ((AbstractList)var6x).iterator();

                     while (true) {
                        Iterator var7x = var2x;
                        if (!var7x.hasNext()) {
                           return;
                        }

                        Iterator var8x = var2x;
                        NbtElement var3x = (NbtElement)var8x.next();
                        NbtCompound var4x = (NbtCompound)var3x;
                        String var10x = recoveredText$3();
                        NbtCompound var9x = var4x;
                        if (var9x.contains(var10x)) {
                           String var10001 = recoveredText$3();
                           String var13 = "";
                           String var12x = var10001;
                           NbtCompound var11x = var4x;
                           String var5x = var11x.getString(var12x, var13);
                           String var15 = var5x;
                           List var14 = var2;
                           if (!var14.contains(var15)) {
                              String var17 = var5x;
                              List var16 = var2;
                              var16.add(var17);
                           }
                        }
                     }
                  };
                  Optional var11 = var10000;
                  var11.ifPresent(lambdaLocal12);
                  return var2;
               }
            }
         }

         throw new FileNotFoundException();
      
      } catch (Throwable $sourceException8) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException8);
      }
}

      private static CrashException a(CrashException var0) {
         return var0;
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "meteor-client";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "friends.nbt";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "friends";
      }

      // $VF: synthetic method
      private static String recoveredText$3() {
         return "name";
      }
   };

   private final String m$$tVUwxInJsY5cJ8CaXmI7AbBHcB7KEhVwHrmqCFttRXs0tn8c9kMQWqYsKKZMANNM53lC4U1Ukf1wUgXmuPDlnEWsyJH3mVHGb;

   MioEnum0354(String var3) {
      this.m$$tVUwxInJsY5cJ8CaXmI7AbBHcB7KEhVwHrmqCFttRXs0tn8c9kMQWqYsKKZMANNM53lC4U1Ukf1wUgXmuPDlnEWsyJH3mVHGb = var3;
   }

   public String m$$TkHRpmtgreADzwkNpspBjCsB0Yxtvn2e0kR0AeHq9tk4k8owYKKmrL8RcUmI1BXFes8XCcE8XewoJRbrUP2cHXlMrpLSCUx3E() {
      return this.m$$tVUwxInJsY5cJ8CaXmI7AbBHcB7KEhVwHrmqCFttRXs0tn8c9kMQWqYsKKZMANNM53lC4U1Ukf1wUgXmuPDlnEWsyJH3mVHGb;
   }

   public List m$$7IJ1t60doeOCMDDaZXBtB1SBy9Wzg5VTMvmJs6X1uvxywEWsm7YaqBBFM8zZ5ZwKrOZqDHqCOjIoyMmIxzcqmWtiPao4QgmOr() {
      return Collections.emptyList();
   }

   // $VF: synthetic method
   private static MioEnum0354[] m$$x6F0Ui6Mb14UTjW62IBpnSawgLK7hQOXyAMsW0SV4EKulYukGNEzemOxc6OR4NrVZgmu7Dv5eoD0wGhbd7AQdtIiCk5EQ2CQY() {
      return new MioEnum0354[]{FUTURE, RUSHERHACK, METEOR};
   }
}
