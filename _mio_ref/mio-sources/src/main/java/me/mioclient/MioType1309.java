package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MioType1309 extends MioType0758 {
   private final HttpClient m$$TQSN0mIoVdP08TRQ6yb8Fu4qMB8TmT83lFnTGssFzrR2sFt5buODrihNSdXNkFYpa7E3wQD1EynUIohnuWNoEwyIMVJ1IEcC9 = HttpClient.newHttpClient();
   private static final Pattern m$$A8tAacHqkC2fwzhq5cVkx9OaOuY1FRW1roQqyFU1cwiHmpgP4jHJkWXZRNb2QLUXmmoRLRpDGuzs8o1TDDlHtTIW09a3BueoR = Pattern.compile(
      "[a-zA-Z0-9_]{1,16}"
   );
   private static int protectionSeed = 187941186;
   private static final String[] c;
   private static final String[] d;
   private static final long[] i;
   private static final Integer[] j;
   private static final long[] m;
   private static final Long[] n;
   private static final Object[] s;
   private static final String[] t;

   public MioType1309(String var1) {
      super(var1);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
   }

   public java.util.concurrent.CompletableFuture m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(String string, String string2, int n) {
        java.util.concurrent.CompletableFuture completableFuture = new java.util.concurrent.CompletableFuture();
        Runnable runnable = () -> {
            block10: {
                String string3;
                String string4;
                java.util.regex.Pattern pattern;
                java.util.regex.Matcher matcher;
                String string5;
                int recoveredLambda1815_n;
                String string6;
                if (!(string2 == null || (string6 = string2).isEmpty() || (recoveredLambda1815_n = (string5 = string2).length()) >= 3 && recoveredLambda1815_n <= 16 && (matcher = (pattern = m$$A8tAacHqkC2fwzhq5cVkx9OaOuY1FRW1roQqyFU1cwiHmpgP4jHJkWXZRNb2QLUXmmoRLRpDGuzs8o1TDDlHtTIW09a3BueoR).matcher(string4 = string2)).matches())) {
                    RuntimeException runtimeException = new RuntimeException(MioType1309.recoveredText$4());
                    java.util.concurrent.CompletableFuture completableFuture2 = completableFuture;
                    completableFuture2.completeExceptionally(runtimeException);
                    return;
                }
                String string7 = string;
                if (string2 != null && !(string3 = string2).isEmpty()) {
                    string7 = new me.mioclient.MioType1511().m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)string7).m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1309.recoveredText$5());
                    string7 = new me.mioclient.MioType1511().m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)string2).m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)string7).m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1309.recoveredText$6());
                }
                boolean bl = false;
                for (int i = 0; i < 2; ++i) {
                    try {
                        java.net.http.HttpResponse<String> httpResponse;
                        java.net.URI uRI = new java.net.URI(new me.mioclient.MioType1511().m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Object)string7).m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1309.recoveredText$7()));
                        java.net.http.HttpRequest.Builder builder = java.net.http.HttpRequest.newBuilder();
                        java.net.http.HttpRequest.Builder builder2 = builder.uri(uRI);
                        String string8 = MioType1309.recoveredText$9();
                        String string9 = MioType1309.recoveredText$8();
                        java.net.http.HttpRequest.Builder builder3 = builder2.GET();
                        String string10 = MioType1309.recoveredText$11();
                        String string11 = MioType1309.recoveredText$10();
                        java.net.http.HttpRequest.Builder builder4 = builder3.header(string9, string8);
                        long l = 10L;
                        java.time.Duration duration = java.time.Duration.ofSeconds(l);
                        java.net.http.HttpRequest.Builder builder5 = builder4.header(string11, string10);
                        java.net.http.HttpRequest.Builder builder6 = builder5.timeout(duration);
                        java.net.http.HttpRequest httpRequest = builder6.build();
                        java.net.http.HttpResponse.BodyHandler<String> bodyHandler = java.net.http.HttpResponse.BodyHandlers.ofString();
                        java.net.http.HttpRequest httpRequest2 = httpRequest;
                        java.net.http.HttpClient httpClient = this.m$$TQSN0mIoVdP08TRQ6yb8Fu4qMB8TmT83lFnTGssFzrR2sFt5buODrihNSdXNkFYpa7E3wQD1EynUIohnuWNoEwyIMVJ1IEcC9;
                        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.SECONDS;
                        long l2 = 20L;
                        java.util.concurrent.CompletableFuture<java.net.http.HttpResponse<String>> completableFuture3 = httpClient.sendAsync(httpRequest2, bodyHandler);
                        java.util.concurrent.CompletableFuture<java.net.http.HttpResponse<String>> completableFuture4 = completableFuture3.orTimeout(l2, timeUnit);
                        java.net.http.HttpResponse<String> httpResponse2 = httpResponse = completableFuture4.join();
                        if (httpResponse2.statusCode() == 204) {
                            String string12;
                            Object[] objectArray = new Object[]{string2 != null && !(string12 = string2).isEmpty() ? MioType1309.recoveredText$13() : ""};
                            String string13 = MioType1309.recoveredText$12();
                            RuntimeException runtimeException = new RuntimeException(string13.formatted(objectArray));
                            java.util.concurrent.CompletableFuture completableFuture5 = completableFuture;
                            completableFuture5.completeExceptionally(runtimeException);
                            return;
                        }
                        java.net.http.HttpResponse<String> httpResponse3 = httpResponse;
                        if (httpResponse3.statusCode() == 429) {
                            RuntimeException runtimeException = new RuntimeException(MioType1309.recoveredText$14());
                            java.util.concurrent.CompletableFuture completableFuture6 = completableFuture;
                            completableFuture6.completeExceptionally(runtimeException);
                            return;
                        }
                        java.net.http.HttpResponse<String> httpResponse4 = httpResponse;
                        if (httpResponse4.statusCode() != 200) {
                            Object[] objectArray = new Object[1];
                            java.net.http.HttpResponse<String> httpResponse5 = httpResponse;
                            int n2 = httpResponse5.statusCode();
                            objectArray[0] = n2;
                            Object[] objectArray2 = objectArray;
                            String string14 = MioType1309.recoveredText$15();
                            RuntimeException runtimeException = new RuntimeException(string14.formatted(objectArray2));
                            java.util.concurrent.CompletableFuture completableFuture7 = completableFuture;
                            completableFuture7.completeExceptionally(runtimeException);
                            return;
                        }
                        java.net.http.HttpResponse<String> httpResponse6 = httpResponse;
                        Class<com.google.gson.JsonObject> clazz = com.google.gson.JsonObject.class;
                        String string15 = httpResponse6.body();
                        com.google.gson.Gson gson = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
                        com.google.gson.JsonObject jsonObject = gson.fromJson(string15, clazz);
                        bl = true;
                        com.google.gson.JsonObject jsonObject2 = jsonObject;
                        java.util.concurrent.CompletableFuture completableFuture8 = completableFuture;
                        completableFuture8.complete(jsonObject2);
                        return;
                    }
                    catch (Exception exception) {
                        try {
                            long l = 1000L;
                            Thread.sleep(l);
                        }
                        catch (Exception exception2) {
                            // empty catch block
                        }
                        continue;
                    }
                }
                if (bl) break block10;
                RuntimeException runtimeException = new RuntimeException(MioType1309.recoveredText$16());
                java.util.concurrent.CompletableFuture completableFuture9 = completableFuture;
                completableFuture9.completeExceptionally(runtimeException);
            }
        };
        java.util.concurrent.CompletableFuture.runAsync(runnable);
        return completableFuture;
    }

   public static String m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(int var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      int var7 = -108494198;
      int var10001 = (Integer.reverseBytes(var7) ^ var1 - 37) + 43 << 16;
      int var8 = -108494198;
      int var9 = (var10001 | (Integer.reverseBytes(var8) ^ var1 - 37) + 43 >>> 16) ^ 187941227;
      int var3 = var0 / (Integer.reverse(var9) - 37);
      int var4 = var0
         / (1709300763 - (-187941187 | var1) ^ var1 >>> 1)
         % (
            (
                  (((-326450793 ^ protectionSeed + var1) >>> 7 | (-326450793 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((-326450793 ^ protectionSeed + var1) >>> 7 | (-326450793 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed
         );
      int var5 = var0
         / ((16842812 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216)
         % (((-1290017691 + var1 >>> 5 | -1290017691 + var1 << 27) ^ var1 >>> 8) - protectionSeed);
      int var6 = var0 % ((((-1007059157 ^ var1 + 4) + 19 >>> 19 | (-1007059157 ^ var1 + 4) + 19 << 13) ^ protectionSeed) - 4);
      if (var3 > 0) {
         int var11 = var3;
         StringBuilder var10 = var2;
         var10.append(var11);
         String var44 = recoveredText$0();
         Object[] var10002 = new Object[1];
         int var13 = ((-1112426299 + var1 >>> 15 | -1112426299 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         int var12 = var3;
         var10002[0] = m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(var12, var13);
         Object[] var15 = var10002;
         String var14 = var44;
         String var17 = var14.formatted(var15);
         StringBuilder var16 = var2;
         var16.append(var17);
      }

      if (var3 > 0 || var4 > 0) {
         int var19 = var4;
         StringBuilder var18 = var2;
         var18.append(var19);
         String var45 = recoveredText$1();
         Object[] var48 = new Object[1];
         int var21 = (-1505050598 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
         int var20 = var4;
         var48[0] = m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(var20, var21);
         Object[] var23 = var48;
         String var22 = var45;
         String var25 = var22.formatted(var23);
         StringBuilder var24 = var2;
         var24.append(var25);
      }

      if (var3 > 0 || var4 > 0 || var5 > 0) {
         int var27 = var5;
         StringBuilder var26 = var2;
         var26.append(var27);
         String var46 = recoveredText$2();
         Object[] var49 = new Object[1];
         int var28 = ((-28898537 + (protectionSeed - var1) >>> 6 | -28898537 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var30 = Integer.reverseBytes(var28) ^ protectionSeed;
         int var29 = var5;
         var49[0] = m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(var29, var30);
         Object[] var32 = var49;
         String var31 = var46;
         String var34 = var31.formatted(var32);
         StringBuilder var33 = var2;
         var33.append(var34);
      }

      int var36 = var6;
      StringBuilder var35 = var2;
      var35.append(var36);
      String var47 = recoveredText$3();
      Object[] var50 = new Object[1];
      int var38 = ((-1112426299 + var1 >>> 15 | -1112426299 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      int var37 = var6;
      var50[0] = m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(var37, var38);
      Object[] var40 = var50;
      String var39 = var47;
      String var42 = var39.formatted(var40);
      StringBuilder var41 = var2;
      var41.append(var42);
      StringBuilder var43 = var2;
      return var43.toString();
   }

   public static String m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(int var0, int var1) {
      return var0 == 1 ? "" : "s";
   }

   private static Exception b(Exception var0) {
      return var0;
   }

   private static void e() {
      s[0] = "\ft#h/A\u0000|\"#fI\u001ct h\u000f]\u0000u";
      s[1] = "*oPB'\u001e!`A\rZ\u00062gHD";
      s[2] = "\n_rAJj\u0001Pc\u000e'j\u0001Mw";
      s[3] = "'*\"_aS,%3\u0010\u0000]'.7J";
      s[4] = "D\u0015i\r8\u001cO\u001axB_\u001eZ\u0011x\td";
      s[5] = int.class;
      t[5] = "java/lang/Integer";
      s[6] = "u-ROq\u0017z8\nF+\roblZ+\tM)U[:\nkhf[6\u0015{)V";
      s[7] = "\\\u0002\u001ezgxS\u0017Fs=bFM o=fd\u0006\u0019n,eB";
      s[8] = "\u001b\\%\n{Y\u0014I}\u0003!C\u0001\u0013\u001b\u001f!G#X \u001b:Y\u0002Xw):S\bu2\u00051[\u0014O ";
      s[9] = "\u00197/EB\u0018\u0016\"wL\u0018\u0002\u0003x\u0011P\u0018\u0006!3*T\u0003\u0018\u00003}f\u0003\u0012\n\u001e8J\b\u001a\u0016$";
      s[10] = "6CIMtj(KS\u0002(z;GG\u0002\n~(VZ^4";
      s[11] = "H{\u0001\u0011{FCt\u0010^\u0016BCh$\u0015$_Gt\u0014\u0015";
      s[12] = "?\u001d(2,k!\u00152}p{2\u0019&}O\u007f!\u001f66p";
      s[13] = boolean.class;
      t[13] = "java/lang/Boolean";
      s[14] = "\u0004$B\u0004z!\u001a,XK7;\u0000&A\u0017&1\u00001\u001a&;9\u001e)Q\u001156\u0002 r\u0010 !\u001c ";
      s[15] = "{pHkF\u0003p\u007fY$<\u0007c~Ik\n\u0003t";
      s[16] = "*UG!Y^)YTn3_2UE)\u0018D";
      s[17] = long.class;
      t[17] = "java/lang/Long";
      s[18] = " _ZdJW>W@+\u0007M$]Yw\u0016G$J\u0002Q\rO/kBl\u0010";
      s[19] = "\u001d\u0006\u0019\u0016[M\u0012\u0013A\"'j";
      s[20] = "v[:<Hm}T+s2in_-9";
      s[21] = void.class;
      t[21] = "java/lang/Void";
      s[22] = "R\u000b\u0005\tFe'+\u000e\u0006W*F%\u0005\rSp2";
      s[23] = "M\n;/A)B\u001fc&\u001b3WE\u0005:\u001b7d\u0007$+\u00013";
      s[24] = "|Y+\u0017U\u0004sLs\u001e\u000f\u001ef\u0016\u0015\u0002\u000f\u001aD].\u0006\u0014\u0004e]";
      s[25] = "vw\u0001r\u0006\b}x\u0010=z\u0011rx\u0016qD\u0001";
      s[26] = "fO\u0011U+zm@\u0000\u001aVb~G\tSGceB\u0003Qw";
      s[27] = "55j<\u0016\u0015;<-4\u0011\u000ev=`u\u0014-\u0002c\u00055/\u001b\u0014;!'>4\"it>H\u0016\u001e&\u0011:\u0005\u0010\u000b5\b 9\u001fh\u0016q5\u0007)\n\u001e>f'Jm=\u0002\u000bO+j8\u0014\u0002\u000f\u00192\u0017\u001e`\t3\n>4\u001c51\u001a'15.\u001e, \u0006fO9\u0015>\u000b\u000b7O4i\u000b\u0017(Mo91h\u001e";
      s[28] = "uGM?`\"{N\n7g96OGvL\u000eog\u0006>B{WO&ae\nwF24Gu.e\u00079p\u001cj\u0015\u0014&<#zQ\u000b\u0004@\bVD\u0005\u0015K\u0002Z\u0015\u00168K\u0002@f\u00048h\u001ekC7\u0015H\u001a]U\njD\u0004I@\b\u0013Cz*E\u000b\u0004?\u0014lr)>n+,wT\u001fE(L\u001b&\u001fH";
      s[29] = "\u0001Lk1KbVB*L\u0018}]FS7\u0011a:\\/.O6PD~pv>T\u001fn'Il\u0001Y~LLk\nE|\"\u0018dU\u0013\u0011";
      s[30] = "F\bvB\u007f}\r\u0015m_\u0004{\u0015\u0011hQCk|Nh\f5:B\u0013dN4\u0005F\bvB\u007f}\r\u0015m_\u0004";
      s[31] = "\u000e\u0019<G;FIBiOJQO\u001eh@J\u0006\n\u001daE2\u0000R\u0018j,";
      s[32] = "BpB;'M\u0011kZ%HH\u0014mT=%W}!\u00038#\u0010\u0013i\u0003>(-M}\u0006;)\\MjG<H";
      s[33] = "(o\u001aY(\b.7\u001fRA\u0016x(2I \u0014y:\u00024}\u0016%<\tI:Mp4x";
      s[34] = "\u001d2\u0002E83\u000e \u0013\u001d@6\u0013>\u0007C-!\u0019\u0016\u000fL-%\b:\u0018A)9\u0010*\u007fN<`\u0010a\r^2#\u0004[NL1,NaN\\ et";
      s[35] = "\u0005\n;^\u0003x\u0016\u0018*\u0006{t\u000b\u0002 <Az\\\u0005+R\u0015u\u0003SF";
      s[36] = "\u0011f\u001a\bE\u0014V=O\u00004\u0015LeG\u0004I\u0015-jH\u0012\u0004\u0010_jD\u001bHi\u0011f\u001a\bE\u0014V=O\u00004";
      s[37] = "\u0007t3\\\bO\u0018px\u00184t!n\u00122UM\nu~9\t\u001f\u001bV\u001c'\u000b\u007f<q'\u0018Q\u001eXV$\u0011E\u001e<Vy\u0003}}\u0014H\u0013^K\u007f,[*\bIB'()_zK+q\f\u0019x\\<y\u001e?l]:Fr)pC%)!\u0019FHYU$>d`\u000b/\u00128tM/Q3ZtV\u0005Z\u0003c_I\u001e-rY\n]\u0018*CXI\u0016T)}\u0005ETU\u0016";
      s[38] = "Y\u0006mh]rQ\u00184h7d@\u0018<~[\rG^3!\u0006g_\u000fm\u0018Vk\u0004\u0010;g^u]\u0010Q";
      s[39] = "\u0012K(\u000f?\u0007YV3\u0012D\u0005EH&\u000b?\u0012(\r6Au@\u0016P:\u0003t\u007f\u0013K{@{ANG9AD";
      s[40] = "5/\n\u0000u\u0016-~T9%\u0007\u0007t\u0010E5|{z\u0019H~F{j\b\u0001D";
      s[41] = "\"`@9h\u001e\"dR1\u0015\b>3N n8%6_].\u000erk\rcs\u00020j2";
      s[42] = "!2d'?)fi1/N4p=8!4Tbj6u\u007f>z;hL1j\u007fme&);!Th*~?l)/q+7\u001d";
      s[43] = "\tk\u000f\u0000}?\u0005+W\u001d\u0013c\u000b%r\u0002o}->S\u0013uyf5\u0003Cmk\\9C\u001bp\u0005";
      s[44] = "iUB\u0001L'iQP\t1 n\u0003Ae\u000b&9\t]\u000b_)f_0";
      s[45] = "l1 \u0013\u00145\u007f#1Kl!x>\u0014\n\u001d=nX=\b\u00001jh/I\u0007?\u000514\f\u000e#k\"&\u001dV[";
      s[46] = "D\u0002pb>w\u000f\u001fk\u007fEu\u0013\u0001~f>b4\u000eoq>\u000fE\u0002#-z1\u0018\u000ea,E4\u0003O\"#{i\u000f\r#\u001c";
      s[47] = "S4\t`\u00112\u0012}\u000bg 6\u0000\u001d\u001bdA7\u0001FYsF!P!XuI5n";
      s[48] = "jT\u0016vk=jCWq\n)3DDpg7Z\tDa{v`\tTp2L";
      s[49] = "$\u000b\u0002WjK7\u0019\u0013\u000f\u0012N*\u0007\u0007Q\u007fY bEY\"C \f\u0011V}\u0015MS\u0014Dc\u001fwS\u0004U*%";
      s[50] = "\u0007\u0003g|Jt\u000f\u001d>| b\u001e\u001d6jL\u000b]\u0018k=\u001f5\u0000\u0014)< j\u0000Y+f_b\u001e\u0000+\f";
      s[51] = "hAp.\u0018}{Sav`t{tl)\rt|T\r'\u000fh:\u00197r\u001bn=(f>Zon\u0012kt\fs\u0001Ad1\u0002koRv Z\u0013";
      s[52] = "\u0013r?-7\u0016\u000b#a\u0014b\u0011\n#!t\u0006G\u0011|l+8\u001a\u001d>m\u0014";
      s[53] = "L\u00030\n$\u0000D\u001di\nN\u0003J>p\u0000/\u0019BesD,F\u001c\u000fk\u0015r\u007f";
      s[54] = "a9\u0010\u001b\u007f\u0014&bE\u0013\u000e&\u0010\u0003 LhY6.]\u000b3\f>_";
      s[55] = "\u0016\u001e}s\u0019%QE({h%P\u0019MtU)\u001b\nsy\f;Fxq~X3[\u00056%\r;*";
      s[56] = "\u001c\u001aob^\u0015O\u0001w|1\u001eD\u001ejeU\u0018#\u0004,f\bDI\u001c}81JB\u0006tkQ\u0019Y\u001ej\u0004";
      s[57] = "(\b9\u001aj}tH3AWo![7RW\u007f*Ma\u001bm*>Kf*:i+TeQk,{\rZ";
      s[58] = "F3\u001asp\u0016^bDJ/\u001bCh\u00116=\u0011U\r\u0016!}\u001aBt\u0019%,\u001a9rF(xMSj\u0017vA";
      s[59] = "J>\u0014NE1F~LS+pHiEyPzCd)\r\u0013iHfQ\u000bKlC\u000f\u0017]M{\u001bh\u0016[Bo%f@MIsKuR\\\u0011\u000b";
      s[60] = "\u00101([\b@\u0010=!\u0017qU\u0014\b4\u0000\u0016T\u0016(Y\u0000\u001eIAbcU\nOFS3\t\u0000\u0002\u0003!3\u0005\tNz";
      s[61] = "0SjX\u001c\u00077\u00179\u0018~\u001b~G#R/#\u0016S?F:G)%l\\\u0000\u00116;<H%\u0004\u0019V\u001fJN%\u0010\u0019\u0013q\u0018\u000ecV(\u001e.E8\u0000.O'$\u0010\u0004?r\u0010\u0017?\u0012\u0010]B\u00196\u0007)\u007f\u000e3\u001cWi~\u0011N\u0014\u0005?Y3:\u0013\u0016\u001e~\u0003/\u0017\nhe\u0014\u0015-%\u000fnG4\u000e\u0010\u0018#E\u0003bZm\u001d\u0018\u000f [R\u0018\u0003NcTlE\u000f\fbk-\u001d\u001cGc\u00015LB~";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return " day%s, ";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return " hour%s, ";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return " minute%s and ";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return " second%s";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Invalid username provided.";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\u0001?playerName=";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "https://api.2b2t.vc/\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "User-Agent";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "MioClient/2.0";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "Accept";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "application/json";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "No data%s.";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return " for player";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "You are being rate limited, please try again later.";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Invalid server response code: %d.";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "Failed to fetch data.";
   }

   static {
      String[] var26 = new String[]{
         "\u00d1\u0099\u00a0\\\u00f0\u00f6\u00f1\u00d2\u00db\u00e7",
         "\u00a4.\u00d1TR\u00af\u00e7\u00c8",
         "\u00c4\u00c5\u008ez\u0005k%\t9v\u0099\u00a1\u0094i\\\u0005k\u0019;2-\u00ady\u0094\u00a3u",
         "\u00e8\u00a4\u0096\u0093<0\u0003,\u00dd\ts\u00c5*",
         "x\u0087\bR\u00bb\u001c_\u009f@\u00b2O\u00f1\u00ca\u00bd\u00a0\u00f2\\vQkg\u00e1\u00c1\u0088\u0019\u008f\u00c69\u0001o;m\u00dd\u0085\u0086\r\u0086\"\u00ccs\u00daB\u00b9kS\u00a2/\u00c1\u00cd\u00b0^",
         "\u0084\u0093\u0081\u00f8\u00b9[\u00059\u000b\u009dE\u00e3\u00de\u00f5\u009d\u00e4\u00e9\u0010\u00b5\u0095\u00b8",
         "\u00a1|\u0093i7\u00b1\u00ca\u00e9g\u0092",
         "\nm\u0000\u00d3\u00a6\u001b2\u00e5\u00dd",
         "]\u00b7\u00bd4c\u00a2\u00e90\u00a6G\u00bbW. ,J\u00c4\u0006!\u00b24\u00a7@\u00c9\u00a2r?\u00a95\u00dc\u00fe\u00dbp",
         ":V\u0016~\u00ddW\u0093\u00ce\u00f5\u0084T\u00b8w",
         "W$\u00d7\u0096\u00edP\u0098q7\u00bb\u00cc\u00daP\u00e2B/",
         "\u00d5\u00ae\u00a7\u00e2=D\u00940\u00ae\t\u0002b\u008f\u008b\u00c9W\u00a6\u0080",
         "~\u00c2",
         "!\u00fai\u00f1\u001c\u00e9=\u00e2\u001d\u00fd\u00df\u00f5\u00d2=",
         "\u00c29\u0013\u00ff\u00c0\u00b3Pi\u0092\u0005v",
         "\u00a5E\u00be\u00c2\u00a8\u00e5",
         "\u0018|\u00e4\u00ae\u00bdP^\u0096\u0080\b\u00f4@@\u00a2\u009a{R*\u00d6i\u000e",
         "\u00e2\u00b0\u0017\u0006\u0012>\rj\u009c"
      };
      c = var26;
      String[] var27 = new String[18];
      d = var27;
      long[] var28 = new long[]{
         -9137725721838438259L,
         -3012737750549607974L,
         7593781388214193453L,
         -7021045119003084645L,
         -1773193295675413364L,
         -2758306469531442211L,
         5899505328580934868L,
         3921398961047579224L,
         -6870608660369388159L,
         8602506181433121503L,
         -8849548195435144923L,
         -5789772669817628271L,
         -8586367738686643411L,
         -1167464496395512198L,
         7950235141227715318L,
         -3454307872563139986L,
         7877562478460308530L,
         4646683466135358807L,
         8241807901211523820L,
         -6568815662525446213L,
         -1324899377473618727L,
         6962865130736803173L,
         -1481881248783988113L,
         -4795278848487315426L,
         1609166368742038667L,
         6028833252593468918L,
         5232996391909860134L,
         -8857349783223930115L,
         1793342442778202358L,
         3242980569866895413L,
         -6300797675428085036L,
         -8245179238960166344L,
         -7608786720451417228L,
         -2435952948315193090L,
         -1773865586793611417L,
         3840984236075871450L,
         4789517919810063060L,
         -5853457886642157231L,
         -7994676839116820468L,
         6060679459685828580L,
         7890308754445882856L,
         1396912861164018124L,
         5451981034263779368L,
         -7969048802715013498L,
         1951473224557907695L,
         4006922109858821481L,
         6928062133788376117L,
         -2072469472401885360L,
         -2436212894517993527L,
         8088446396201998522L,
         -4952404127558957355L,
         -8018439658574654756L,
         4357209600212319820L,
         6584769614814866929L,
         5884919216499059411L,
         -4662796490938082215L,
         -4999911066568066107L,
         2156774693413810146L,
         -2986266276893662176L,
         -2245306597400690676L,
         4300252938321040974L,
         -5306440828696516994L,
         8786941638025399593L,
         7398970685036942175L,
         1313615613082992992L
      };
      i = var28;
      Integer[] var29 = new Integer[65];
      j = var29;
      long[] var30 = new long[]{
         7088292008976977684L, 4260625490182573943L, 6203370520400722314L, 4205667769091187498L, 5935268057480902996L, 3395452293890071633L
      };
      m = var30;
      Long[] var31 = new Long[6];
      n = var31;
      Object[] var32 = new Object[]{
         "\ft#h/A\u0000|\"#fI\u001ct h\u000f]\u0000u",
         "*oPB'\u001e!`A\rZ\u00062gHD",
         "\n_rAJj\u0001Pc\u000e'j\u0001Mw",
         "'*\"_aS,%3\u0010\u0000]'.7J",
         "D\u0015i\r8\u001cO\u001axB_\u001eZ\u0011x\td",
         int.class,
         "u-ROq\u0017z8\nF+\roblZ+\tM)U[:\nkhf[6\u0015{)V",
         "\\\u0002\u001ezgxS\u0017Fs=bFM o=fd\u0006\u0019n,eB",
         "\u001b\\%\n{Y\u0014I}\u0003!C\u0001\u0013\u001b\u001f!G#X \u001b:Y\u0002Xw):S\bu2\u00051[\u0014O ",
         "\u00197/EB\u0018\u0016\"wL\u0018\u0002\u0003x\u0011P\u0018\u0006!3*T\u0003\u0018\u00003}f\u0003\u0012\n\u001e8J\b\u001a\u0016$",
         "6CIMtj(KS\u0002(z;GG\u0002\n~(VZ^4",
         "H{\u0001\u0011{FCt\u0010^\u0016BCh$\u0015$_Gt\u0014\u0015",
         "?\u001d(2,k!\u00152}p{2\u0019&}O\u007f!\u001f66p",
         boolean.class,
         "\u0004$B\u0004z!\u001a,XK7;\u0000&A\u0017&1\u00001\u001a&;9\u001e)Q\u001156\u0002 r\u0010 !\u001c ",
         "{pHkF\u0003p\u007fY$<\u0007c~Ik\n\u0003t",
         "*UG!Y^)YTn3_2UE)\u0018D",
         long.class,
         " _ZdJW>W@+\u0007M$]Yw\u0016G$J\u0002Q\rO/kBl\u0010",
         "\u001d\u0006\u0019\u0016[M\u0012\u0013A\"'j",
         "v[:<Hm}T+s2in_-9",
         void.class,
         "R\u000b\u0005\tFe'+\u000e\u0006W*F%\u0005\rSp2",
         "M\n;/A)B\u001fc&\u001b3WE\u0005:\u001b7d\u0007$+\u00013",
         "|Y+\u0017U\u0004sLs\u001e\u000f\u001ef\u0016\u0015\u0002\u000f\u001aD].\u0006\u0014\u0004e]",
         "vw\u0001r\u0006\b}x\u0010=z\u0011rx\u0016qD\u0001",
         "fO\u0011U+zm@\u0000\u001aVb~G\tSGceB\u0003Qw",
         "55j<\u0016\u0015;<-4\u0011\u000ev=`u\u0014-\u0002c\u00055/\u001b\u0014;!'>4\"it>H\u0016\u001e&\u0011:\u0005\u0010\u000b5\b 9\u001fh\u0016q5\u0007)\n\u001e>f'Jm=\u0002\u000bO+j8\u0014\u0002\u000f\u00192\u0017\u001e`\t3\n>4\u001c51\u001a'15.\u001e, \u0006fO9\u0015>\u000b\u000b7O4i\u000b\u0017(Mo91h\u001e",
         "uGM?`\"{N\n7g96OGvL\u000eog\u0006>B{WO&ae\nwF24Gu.e\u00079p\u001cj\u0015\u0014&<#zQ\u000b\u0004@\bVD\u0005\u0015K\u0002Z\u0015\u00168K\u0002@f\u00048h\u001ekC7\u0015H\u001a]U\njD\u0004I@\b\u0013Cz*E\u000b\u0004?\u0014lr)>n+,wT\u001fE(L\u001b&\u001fH",
         "\u0001Lk1KbVB*L\u0018}]FS7\u0011a:\\/.O6PD~pv>T\u001fn'Il\u0001Y~LLk\nE|\"\u0018dU\u0013\u0011",
         "F\bvB\u007f}\r\u0015m_\u0004{\u0015\u0011hQCk|Nh\f5:B\u0013dN4\u0005F\bvB\u007f}\r\u0015m_\u0004",
         "\u000e\u0019<G;FIBiOJQO\u001eh@J\u0006\n\u001daE2\u0000R\u0018j,",
         "BpB;'M\u0011kZ%HH\u0014mT=%W}!\u00038#\u0010\u0013i\u0003>(-M}\u0006;)\\MjG<H",
         "(o\u001aY(\b.7\u001fRA\u0016x(2I \u0014y:\u00024}\u0016%<\tI:Mp4x",
         "\u001d2\u0002E83\u000e \u0013\u001d@6\u0013>\u0007C-!\u0019\u0016\u000fL-%\b:\u0018A)9\u0010*\u007fN<`\u0010a\r^2#\u0004[NL1,NaN\\ et",
         "\u0005\n;^\u0003x\u0016\u0018*\u0006{t\u000b\u0002 <Az\\\u0005+R\u0015u\u0003SF",
         "\u0011f\u001a\bE\u0014V=O\u00004\u0015LeG\u0004I\u0015-jH\u0012\u0004\u0010_jD\u001bHi\u0011f\u001a\bE\u0014V=O\u00004",
         "\u0007t3\\\bO\u0018px\u00184t!n\u00122UM\nu~9\t\u001f\u001bV\u001c'\u000b\u007f<q'\u0018Q\u001eXV$\u0011E\u001e<Vy\u0003}}\u0014H\u0013^K\u007f,[*\bIB'()_zK+q\f\u0019x\\<y\u001e?l]:Fr)pC%)!\u0019FHYU$>d`\u000b/\u00128tM/Q3ZtV\u0005Z\u0003c_I\u001e-rY\n]\u0018*CXI\u0016T)}\u0005ETU\u0016",
         "Y\u0006mh]rQ\u00184h7d@\u0018<~[\rG^3!\u0006g_\u000fm\u0018Vk\u0004\u0010;g^u]\u0010Q",
         "\u0012K(\u000f?\u0007YV3\u0012D\u0005EH&\u000b?\u0012(\r6Au@\u0016P:\u0003t\u007f\u0013K{@{ANG9AD",
         "5/\n\u0000u\u0016-~T9%\u0007\u0007t\u0010E5|{z\u0019H~F{j\b\u0001D",
         "\"`@9h\u001e\"dR1\u0015\b>3N n8%6_].\u000erk\rcs\u00020j2",
         "!2d'?)fi1/N4p=8!4Tbj6u\u007f>z;hL1j\u007fme&);!Th*~?l)/q+7\u001d",
         "\tk\u000f\u0000}?\u0005+W\u001d\u0013c\u000b%r\u0002o}->S\u0013uyf5\u0003Cmk\\9C\u001bp\u0005",
         "iUB\u0001L'iQP\t1 n\u0003Ae\u000b&9\t]\u000b_)f_0",
         "l1 \u0013\u00145\u007f#1Kl!x>\u0014\n\u001d=nX=\b\u00001jh/I\u0007?\u000514\f\u000e#k\"&\u001dV[",
         "D\u0002pb>w\u000f\u001fk\u007fEu\u0013\u0001~f>b4\u000eoq>\u000fE\u0002#-z1\u0018\u000ea,E4\u0003O\"#{i\u000f\r#\u001c",
         "S4\t`\u00112\u0012}\u000bg 6\u0000\u001d\u001bdA7\u0001FYsF!P!XuI5n",
         "jT\u0016vk=jCWq\n)3DDpg7Z\tDa{v`\tTp2L",
         "$\u000b\u0002WjK7\u0019\u0013\u000f\u0012N*\u0007\u0007Q\u007fY bEY\"C \f\u0011V}\u0015MS\u0014Dc\u001fwS\u0004U*%",
         "\u0007\u0003g|Jt\u000f\u001d>| b\u001e\u001d6jL\u000b]\u0018k=\u001f5\u0000\u0014)< j\u0000Y+f_b\u001e\u0000+\f",
         "hAp.\u0018}{Sav`t{tl)\rt|T\r'\u000fh:\u00197r\u001bn=(f>Zon\u0012kt\fs\u0001Ad1\u0002koRv Z\u0013",
         "\u0013r?-7\u0016\u000b#a\u0014b\u0011\n#!t\u0006G\u0011|l+8\u001a\u001d>m\u0014",
         "L\u00030\n$\u0000D\u001di\nN\u0003J>p\u0000/\u0019BesD,F\u001c\u000fk\u0015r\u007f",
         "a9\u0010\u001b\u007f\u0014&bE\u0013\u000e&\u0010\u0003 LhY6.]\u000b3\f>_",
         "\u0016\u001e}s\u0019%QE({h%P\u0019MtU)\u001b\nsy\f;Fxq~X3[\u00056%\r;*",
         "\u001c\u001aob^\u0015O\u0001w|1\u001eD\u001ejeU\u0018#\u0004,f\bDI\u001c}81JB\u0006tkQ\u0019Y\u001ej\u0004",
         "(\b9\u001aj}tH3AWo![7RW\u007f*Ma\u001bm*>Kf*:i+TeQk,{\rZ",
         "F3\u001asp\u0016^bDJ/\u001bCh\u00116=\u0011U\r\u0016!}\u001aBt\u0019%,\u001a9rF(xMSj\u0017vA",
         "J>\u0014NE1F~LS+pHiEyPzCd)\r\u0013iHfQ\u000bKlC\u000f\u0017]M{\u001bh\u0016[Bo%f@MIsKuR\\\u0011\u000b",
         "\u00101([\b@\u0010=!\u0017qU\u0014\b4\u0000\u0016T\u0016(Y\u0000\u001eIAbcU\nOFS3\t\u0000\u0002\u0003!3\u0005\tNz",
         "0SjX\u001c\u00077\u00179\u0018~\u001b~G#R/#\u0016S?F:G)%l\\\u0000\u00116;<H%\u0004\u0019V\u001fJN%\u0010\u0019\u0013q\u0018\u000ecV(\u001e.E8\u0000.O'$\u0010\u0004?r\u0010\u0017?\u0012\u0010]B\u00196\u0007)\u007f\u000e3\u001cWi~\u0011N\u0014\u0005?Y3:\u0013\u0016\u001e~\u0003/\u0017\nhe\u0014\u0015-%\u000fnG4\u000e\u0010\u0018#E\u0003bZm\u001d\u0018\u000f [R\u0018\u0003NcTlE\u000f\fbk-\u001d\u001cGc\u00015LB~"
      };
      s = var32;
      String[] var33 = new String[62];
      var33[5] = "java/lang/Integer";
      var33[13] = "java/lang/Boolean";
      var33[17] = "java/lang/Long";
      var33[21] = "java/lang/Void";
      t = var33;
   }
}
