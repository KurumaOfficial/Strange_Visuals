package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public class MioType1451 implements MioContract1416, MioContract1450 {
   private static ChatFilterModule m$$R7LGK4M1WGrkmUvOoE9kCNqQgsHNz02OBjMZIy4Z9nYxDZpTnb4iD4RUi4N31Jff6X892wxBtdUxeSPnlUU13ttyfNJtUqt3n;
   private final List m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
   private static int protectionSeed = 1851710538;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1451() {
      ArrayList var1 = new ArrayList();
      this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO = Collections.synchronizedList(var1);
      MioType1451 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
   }

   public boolean m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(String var1, int var2) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         String var8 = var1;
         String var4 = var8.toLowerCase();
         List var9 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         Iterator var5 = var9.iterator();

         String var13;
         do {
            Iterator var10 = var5;
            if (!var10.hasNext()) {
               return false;
            }

            Iterator var11 = var5;
            MioType0248 var6 = (MioType0248)var11.next();
            MioType0248 var12 = var6;
            var13 = var12.a();
         } while (!var13.toLowerCase().equals(var4));

         return true;
      }
   }

   public void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(String var1, String var2, int var3) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         MioType0248 var5 = new MioType0248(var1, var2);
         MioType0248 var8 = var5;
         List var7 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         var7.add(var8);
      }
   }

   public boolean m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(String var1, int var2) {
      MioType0042 var8 = ((ChatFilterModule)NativeBridge.module(ChatFilterModule.class)).m$$G2jM7oMsSb8CHQRIygMuwINECcizoB9VZTuvBM0mQYCINCOFJF5MEFBjscJl9ucXlWpdS6d8GEPMmQFuhWDEXXpaQPWqugvxF;
      Boolean var9 = (Boolean)var8.getValue();
      if (!var9) {
         String var10 = var1;
         var1 = var10.toLowerCase();
      }

      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         List var11 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         Iterator var4 = var11.iterator();

         String var19;
         String var20;
         do {
            Iterator var12 = var4;
            if (!var12.hasNext()) {
               return false;
            }

            Iterator var13 = var4;
            MioType0248 var5 = (MioType0248)var13.next();
            int var15 = ((-372598190 + (protectionSeed ^ var2) ^ 32) >>> 10 | (-372598190 + (protectionSeed ^ var2) ^ 32) << 22) - (var2 << 13) ^ 3531;
            MioType0248 var14 = var5;
            String var6 = var14.m$$mLyKlHXVJqplU52HaoXnoeQ9z7l9CHeFiJqpfbMnjD51nh39YSPoFsJJLlvUcsZqwueGzGmpyGqsCP0jXFFqFLmpuGq9k4ci8(var15);
            MioType0042 var16 = ((ChatFilterModule)NativeBridge.module(ChatFilterModule.class)).m$$G2jM7oMsSb8CHQRIygMuwINECcizoB9VZTuvBM0mQYCINCOFJF5MEFBjscJl9ucXlWpdS6d8GEPMmQFuhWDEXXpaQPWqugvxF;
            Boolean var17 = (Boolean)var16.getValue();
            if (!var17) {
               String var18 = var6;
               var6 = var18.toLowerCase();
            }

            var20 = var6;
            var19 = var1;
         } while (!var19.contains(var20));

         return true;
      }
   }

   public boolean isEmpty(int var1) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         List var4 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         return var4.isEmpty();
      }
   }

   public Stream m$$zl3scvBdjxox9kgakU7GHZUSWJdGbGb8VHS8nFBLbmprBC7BRWHKq4RLn3Z1ANDY4j7Id7A4fjjkJYcGAQrisoc0XWkxwUQ59(int var1) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         List var4 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         Stream var10000 = var4.stream();
         Function<MioType0248, String> lambdaLocal6 = MioType0248::a;
         Stream var5 = var10000;
         return var5.map(lambdaLocal6);
      }
   }

   public Optional m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(String var1, int var2) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         List var5 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         Stream var10000 = var5.stream();
         Predicate<MioType0248> lambdaLocal7 = var1x -> {
            MioType0248 var2x = var1x;
            String var10000x = var2x.a();
            String var4 = var1;
            String var3 = var10000x;
            return var3.equalsIgnoreCase(var4);
         };
         Stream var6 = var10000;
         Stream var8 = var6.filter(lambdaLocal7);
         return var8.findAny();
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0248 var1) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         MioType0248 var5 = var1;
         List var4 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         var4.remove(var5);
      }
   }

   public int m$$N2tp3BBHUIFCO7WMYmipoKeCCnUMi9o56r9iV4GRhlu5sqxxH9P8qhZ6NveMB7bjLh3mDQTn3mohMNDhIh9AxtXLMvvLAyMWc(int var1) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         List var4 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         return var4.size();
      }
   }

   public List m$$mExr5CCSuV9GwHYCqplWcCT1QTHk3ou8xgHjXjxCiNrUEZlDIqYr94Jm3wxNPPQUjYQfL1g6PrYSAjaDKoLB1CbQ7w7fBBdjL(int var1) {
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         ArrayList var3 = new ArrayList();
         List var8 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         Iterator var4 = var8.iterator();

         while (true) {
            Iterator var9 = var4;
            if (!var9.hasNext()) {
               return var3;
            }

            Iterator var10 = var4;
            MioType0248 var5 = (MioType0248)var10.next();
            String var10000 = recoveredText$0();
            Object[] var10001 = new Object[((523558729 + (protectionSeed ^ var1) ^ 14) >>> 10 | (523558729 + (protectionSeed ^ var1) ^ 14) << 22)
                  - (var1 << 13)
               ^ 925855269];
            var10001[0] = Formatting.GRAY;
            MioType0248 var11 = var5;
            var10001[1] = var11.a();
            var10001[(-566234980 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)] = Formatting.RESET;
            int var10003 = (-2138155167 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1183092440;
            int var13 = ((-1879330464 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
            MioType0248 var12 = var5;
            var10001[var10003] = var12.m$$mLyKlHXVJqplU52HaoXnoeQ9z7l9CHeFiJqpfbMnjD51nh39YSPoFsJJLlvUcsZqwueGzGmpyGqsCP0jXFFqFLmpuGq9k4ci8(var13);
            Object[] var15 = var10001;
            String var14 = var10000;
            String var6 = var14.formatted(var15);
            String var17 = var6;
            ArrayList var16 = var3;
            var16.add(var17);
         }
      }
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();
      synchronized (this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO) {
         List var8 = this.m$$eyG1pm2oVNTuajnpVPyUv8L8CyGWx2qJufsxPmqC9H0QZx5nWYHgRJM4oXVuqG3MHgpkQVzzWcZXpFJ4jLeXaLrRZtDW2bWlO;
         Iterator var4 = var8.iterator();

         while (true) {
            Iterator var9 = var4;
            if (!var9.hasNext()) {
               break;
            }

            Iterator var10 = var4;
            MioType0248 var5 = (MioType0248)var10.next();
            JsonObject var6 = new JsonObject();
            String var10001 = recoveredText$1();
            MioType0248 var11 = var5;
            String var14 = var11.a();
            String var13 = var10001;
            JsonObject var12 = var6;
            var12.addProperty(var13, var14);
            var10001 = recoveredText$2();
            int var16 = 788012922;
            MioType0248 var15 = var5;
            String var19 = var15.m$$mLyKlHXVJqplU52HaoXnoeQ9z7l9CHeFiJqpfbMnjD51nh39YSPoFsJJLlvUcsZqwueGzGmpyGqsCP0jXFFqFLmpuGq9k4ci8(var16);
            String var18 = var10001;
            JsonObject var17 = var6;
            var17.addProperty(var18, var19);
            JsonObject var21 = var6;
            JsonArray var20 = var2;
            var20.add(var21);
         }
      }

      String var27 = recoveredText$3();
      JsonArray var24 = var2;
      String var23 = var27;
      JsonObject var22 = var1;
      var22.add(var23, var24);
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 instanceof JsonObject var2) {
         String var10 = recoveredText$3();
         JsonObject var9 = var2;
         if (var9.has(var10)) {
            String var12 = recoveredText$3();
            JsonObject var11 = var2;
            if (var11.get(var12) instanceof JsonArray var4) {
               int var5 = 0;

               while (true) {
                  JsonArray var13 = var4;
                  if (var5 >= var13.size()) {
                     break;
                  }

                  int var15 = var5;
                  JsonArray var14 = var4;
                  JsonElement var16 = var14.get(var15);
                  JsonObject var6 = var16.getAsJsonObject();
                  String var18 = recoveredText$1();
                  JsonObject var17 = var6;
                  if (var17.has(var18)) {
                     String var20 = recoveredText$2();
                     JsonObject var19 = var6;
                     if (var19.has(var20)) {
                        String var22 = recoveredText$1();
                        JsonObject var21 = var6;
                        JsonElement var23 = var21.get(var22);
                        String var7 = var23.getAsString();
                        String var25 = recoveredText$2();
                        JsonObject var24 = var6;
                        JsonElement var26 = var24.get(var25);
                        String var8 = var26.getAsString();
                        int var29 = -557319944;
                        String var28 = var7;
                        MioType1451 var27 = this;
                        if (!var27.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var28, var29)) {
                           int var33 = -1910496538;
                           String var32 = var8;
                           String var31 = var7;
                           MioType1451 var30 = this;
                           var30.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var31, var32, var33);
                        }
                     }
                  }

                  var5++;
               }
            }
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$4();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00a8\u009a\u00d3c\u00fe\u00e4e",
         "\u009aL\u0095\u00b96\u00bf|",
         "h\u00ee\u00a9\u00b3\u0091\u0018\u0089>n\u00c6\u00d8{",
         "\u00f4\u00c9",
         "Z\u00d6\u008d\u00ea5\u00d5",
         "\u0091\u00f9\u00f4\u000f\u001ai",
         "\u00ee\t",
         "T\u00ff\u00e4\u00ee\u00b7N0\u00f9\u0082\u00b7\u00b7\u00a0n\\\u00be"
      };
      c = var0;
      String[] var1 = new String[8];
      d = var1;
      long[] var2 = new long[]{
         -6129914099817705976L,
         -4730690949375344759L,
         7455158625048383287L,
         3900169198365109633L,
         3942795978401387942L,
         5987827124628451307L,
         -6068337497803756468L,
         -1703730784120329747L,
         -6667614836728210116L,
         -1886979933294175353L,
         8206610708162693554L,
         6984438075475004064L,
         126279931565975002L,
         -3103388151518698882L,
         1644653257627909558L,
         -9165345012772527946L,
         2652791579413534558L,
         -4043133607310489699L,
         3779986052320662720L,
         2505643508232993255L,
         -2202239533737181545L,
         -1675663400778958005L,
         6791844233971603586L,
         -4722237568912754161L,
         4262649802232469239L,
         -1931385917809218098L,
         -4771232545790266092L,
         -3506373492960350895L,
         7357275314885549492L,
         1497033721035588579L,
         -4747035188228501532L,
         454866179294779791L,
         -357968391191820018L,
         -5954063973364005394L
      };
      e = var2;
      Integer[] var3 = new Integer[34];
      f = var3;
      Object[] var4 = new Object[]{
         "8\u0001oyx4&\tu6\u001f57\u0012xl93",
         "(<\f]D\u0002#3\u001d\u0012%\f(8\u0019H",
         "q@OG*q\u007fI\bO-j2HE\u000e{VVA\u0012m\u0014[ho\fM3nNQ2\u001d)yUD;`\u0007ok\u00131e;{uN\u0011A\u0005hvt\ng:NJ}+@\u0000)S\u0010Xx/{}a\tf!pVKWZ\u0006gEJ*A\u0017+,A\f\u007f)qDc6d\r)v\u0015\u0010]4jwh\u0013@1",
         int.class,
         "\u0001.\u0003H\r\b\n!\u0012\u0007p\u0010\u0019&\u001bN",
         "}Nk\u001cakvAzS\fov]N\u0018>rrA~\u0018",
         boolean.class,
         "Y0~TF\u0016R?o\u001b*\u0015\\=mT\u0006",
         ">\u0003^X0_ \u000bD\u0017RC'\u0016",
         "qA[\",\u0007\u007fH\u001c*+\u001c2IQku?R~\u0001\u0015v\tYNL8vQ.\u0016\u001d$\t\u0012vT!\u0001\u0013\u0007/a=\b\r\u0018nC\u0006\u00016\u0001ei9,,%FT\u001e:\u001f\u0006$LE<q\u0000XHG\u001e$=hp3{\u0004\u0003SG\u0011?\u0003ZFw-\n\u001d8U|L\t\f#S\u001cC(4\u0010qK\u0012\u0006!",
         "YDWj\u001a\u000fGLM%w\u0015_IDh@\u0013\\KR",
         "\"#{\u001eXs,*<\u0016_ha+qW\bf\u0001sc#ym\u00044$\u0018y/-\u0016d>ii\u000e'\u001b6\u0004W9<\u001d\u0007p{}\u0016\u0002\u000b\u0007$z<\u0017\u0000sk\u000b%\u000f\t~R!1\u000f&ew=\r4DRL:22<~o.\u000e\u001fJTH}\u000e\u001f\u0016`F\u001ct'\u0006\u0006*\u0006\u0002a*rE\u001c\u0011\f\u0002v",
         void.class,
         "rm\u001bu!a~e\u001a>hibm\u0018u\f}~l37#ctl\u0002",
         ")\fB=36%\u0004Cvz>9\fA=\u001e*%\rna&83",
         "U\u001eTu\u0014I[\u0017\u0013}\u0013R\u0016\u0016^<\rD\u007f,/*7qt(\u001b.\u001a\u0016l=\b*;\u001fU\u001e/j-qTI(_\u0004rp.\u0013[J\u0016])\u001ej\bT\u0001/\u0013+\u0014Q\\\u0016\"Q\u001ck\rL;q\u001bpH)6Y9IY\n)n3d~\f7v2Ij\u000b#T:H\f\u001a0I\u001f~n-\u0013n\u001f",
         "0LdF\u0016u<De\r_} LgF;i<MF\n\u001b\u007f0W",
         "}M\u0003^y-cE\u0019\u0011$,eI\u0014Ry\u000bc^\u0010^:",
         "9\u0011!C\u000b0'\u0019;\fj5'\u00198LD)",
         "L\u0010XPm<R\u0018B\u001f%<H\u0012ZX,'\b!\\T' E\u0010ZT",
         "OHHBRSAA\u000fJUH\f@B\u000b~\u007fUh\u0003Cp\nm@#\u001cW{MI7Iu\u0004\u0014j\u0002DBmP\u001a\u0011[\u000eR@^\u000eyrylK\u0000hys`\u001a\u0013Eyszi\u0001EZoQL2hzkgZ\u000f\u0017vusO\rnq\u000b\u0010J\u000ey\reV},C\\Z\u0016xQbwYv\u0014#bz",
         long.class,
         "\u0002hZpP`wHQ\u007fA/\u0016FZtEub",
         "\u0011\u0016M\u0004+8\u000f\u001eWKc8\u0015\u0014O\fj#U1N\u000bf9\u0012\u0018U",
         "\rp\u0014a\u0015\\\tr\u0011yo\u001c]n\u0015g\u0002f\ta\b$W\u0004Vk\u000b%oZKv\u001ds\t\u0003\n2B\u0019",
         "uOZc\u007f\u0005yW\b\u001dw\u0019gH7${\u000e*\fU{q\r+4",
         "xGhg\u0004 !Gtvuzm\u000b`X\u0004\\%gUB7f9CX!O_(@Uz\u0012r\u0018\u0016w#\u0011.\nghR\u0014]8_kv0y#k8%\u0013\u007fz\u0016TG-x\u000f\\G^1{?zng'f>ZhS\u0007P$_tS\fd\n\u007f=~%Q\u000f^KX\u0010g<h|-\u0016#*F5\u001cO#x\u0019ts\u001bz([\u0005'I}=HllN#!'",
         "\n-\"Wq(\u000e/'O\u000biV$)/1.\u000eh5@ew^*D",
         "cFI\fRcgDL\u0014(02Q/MB#c\u0005M\u0012H b=\u0013\u000fU64[JN\u0011i^",
         "S\b2`8f]I)%Z4\u000f\t@&fb\\\u0004/r?2\u001euqx`eS\u000e%e>8b",
         "\u0015a:CIMI`&\u0018xZ[f6\u001d\u0002FLa/\u0010\u0014eK{!}EZLx'GAXI`]@\u0003GRzgD\u0001BJ\u0000",
         "p&w\u0015Smv7dT!MX.M<@ts5!7\u001c&b\u0016C)\u001eFE1x\u0016D'!\u0016{\u001fP'E\u0016&\rhDm\bLP^FU\u001bu\u0006\\{^hvQorR1S\u0017meE9A1ydC\u0006-'ez\\i~\u0017Sq \u0015{0qYroM6atV\u0011lTao|\u001a\\mO##mq\u0006O.}2\u001cW\u001d&\"'s\u0003Dv`V",
         "+s\n\bB#`tT\u0014-'i2\u0001\u0010V\u000b\u007f)\u000f\u000e@\u0001y4\u0005t\u0016vr3\u0007\u001d]q,/hHV7\u007f%\u000e\u0011\u0017s O",
         "0\u0012# k\u00009L9%\fW6\u0010@`0\\&\u0013)+7\u0002:|q?6\u0000k\u0007%\"h]ZL,jj\u000eg\u001d 'v>",
         "-\u001ctp]D\"\u0007\"/&\u001a>KssY\u001ac5\fEI\u0007P\u0016\u0012!z$U\u0004y.g@()\u0006NJ%+).Ad\u0010@\u001e\u0002!T T\u001a\u0006`k#j+%\u007fk1q\u0005yd\u001f\u0000n\rwgX o(pqz=V\u0016\u0018ZY2c]7C\\\u000ft5\"~\u001e/C\u0007\u0017ngB_(u\u001f\u001f\u0015hZp}@\u001fk[H/JNtWu~F\u0003hg",
         "/\u0019,CJ\u00186\nr^!\t%\u0015!eG\u0016D\u0018/VN\ryOvBHg",
         "c/}3nTwk|`WH&|h\u0018\u0015p[mG\u0016/IC>T\u0003kLj2zi\u0013cmk5\u0013j`X!;;\tv[\u0012c!\u000e\u001c`-zi\u0014ngk:0mW4\u001cY=*dX\u000bzj\tDS1E2juw5H\u0013\b|n/W?(W7+I`\t\u0015U\nw\r1u@\u00025Ql\u0011h,j8'\u001660\u0005kk\u00144!j?2DvP9**B`6`kn\u001d\n",
         "Z\t(P`uSW2U\u0007$]\u001bK\u0010;)L\b\"[<wPgzO=u\u0001\u001c.Rc(0",
         "\u0001a7\u000eU*\u0005c2\u0016/q@w+\u001fSwF\u001a3\rBnRk?\u0015\u0010\u0010",
         "#q='qr*/'\"\u0016%%s\u0006&q4$e\"-\u0016wu}\"3\u007f<r#>\\-p+c15fwu\u007f^lz}//c=v03\u001f",
         "m1/i\u000emcc\"yqz>#\u001ej\u0015h>_yi\u000b(k=&c\b)S",
         "I;n|\u0002A@etye\u001fJ.\r<Y\u001d_:dw^CCU1|\u0018\u0010I3h=\\O#",
         "\u000e&\u0013`S^Z;M=bJR>`% ^X$n4\u0000HT>)4\fFD%\u0017=R\\AB",
         "lc^!~=up\u0000<\u0015'nq?!\u007f9b{^pw>e\tT$t-lvM7*0\u0007",
         "JhUPeP\u001eu\u000b\rTD\u0016p&\u0015\u000fW\u0001m\t\u0001T\u0010Gn\u0013\u0001=[@0\u000fn",
         "Rg\u0018{?\u0006\u0019`FgP\u0004\u000e=\u0006n1\t\u0012[Ay=W\u0016*\u000b9aWig\u0001z?\u0005\u000f>@>`o",
         "QlWi$ \u000feS'\u001c-\u000b;Z;u!25Z+qGP'C9v!\tf\u0007f\u001c",
         "\u0005L;c.\u0000\u0011\b:0\u0017\u001c@\u001f!|/<&z'Yn)!w\u001cnPF(I<\u007f/&6LrntAU}\u00188Y\u0003\u0005A\u001e>L\t'm\bKI%WJ,h.#'l1|w\u0018\u0013l{Xx@2w%nQG\u0005L?l&&5O2cp(\u0002H=HGE<H-MpG0J%\u0001,E\u000eO,hgBPSC:+\u001b\u0010\\*q,E\f3y=.G\u001d\\-d~\u0005l\u0003/0qIQR#}my",
         "mY\\X\u0013<4Y@Ibfx\u0015jC\u00018\ttC\u0013]b\u0010SM\u0018\u001a]iHp\\3>5xq\u001e<m4g\u000fl\fx\u000f{kx\u001a\\=]A\\\u0012}\u0013tzX?s\nKWh\"=dD\r\u007f \\\u0005cta\u0018;>Xoq\u0007|%\b}s?Mdb`S'Q/Z]\u0018:giU_#Y?6E^J\u00128hY1",
         "[M\\\"`[_OY:\u001a\u001a\u001aLW3\u007fa\r\\[5q\u001e\u0014O\u0005(\u001a",
         "\u001e_\u000f/>\u001f\u001a]\n7DDXi\f/8T#\u0018\u0012*+OEASnt%",
         "\\\u0000Zq\u0006[P\u0018\b\u000f\bCE=Z\u007f\u0014*\u0002\u0000J`\u0002L[A\u000e?h",
         "# f\r8\b-a}HZNs/yq`\t+ce\u001e4P{!\u0014",
         "\u0005q^FV:\u000b0E\u00034nX`,\u000bP=\n=W_McW\f\u001cV\u0005a\u00041MZH}4",
         "S$\u0004\u001e?G\u0018#Z\u0002P@\u000fb\u0003\u000b,R\u0005tf\f=V\u0019&X\u0007\"A\u0018\u0018]^2R\u0007q\u0016YlNh",
         "};\n\f\u0011\u0005d(T\u0011z\u0014w5\u0017\u000e\u0000zz5\u0019\u001a\u0013J,n\u0007^z\u0011|0\u0004\b\u0005\bon\u0019c",
         "1Z\u001b\u0000v^z]E\u001c\u0019Km\"\u001e\u0003tMA\u000f\u0002\u0011\u0019\f6\u0004\u0005\u0013pG1Z\u0019|"
      };
      g = var4;
      String[] var5 = new String[57];
      var5[3] = "java/lang/Integer";
      var5[6] = "java/lang/Boolean";
      var5[12] = "java/lang/Void";
      var5[21] = "java/lang/Long";
      h = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "%s%s%s: \"%s\"";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "id";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "filter";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "filters";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "chatfilter.json";
   }
}
