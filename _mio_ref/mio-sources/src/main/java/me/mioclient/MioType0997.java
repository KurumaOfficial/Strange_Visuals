package me.mioclient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.lwjgl.opengl.GL20;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public final class MioType0997 implements MioContract1416 {
   private static final Pattern m$$fpSEAeeXgodeasqwtOqJZUxEXvZUuJLYw4szzAzoeHK4Ya2jyMi9WgmvqqqV5WYwgwvKOgnkrzbAvvFH2dnyZLrwXYoGB6tDk = Pattern.compile(
      "0\\((\\d+)\\)"
   );
   private static int protectionSeed = -859461975;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType0997() {
   }

   public static String m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(String var0, int var1, int var2) {
      String var15 = "\n";
      String var14 = var0;
      String[] var3 = var14.split(var15);
      StringBuilder var4 = new StringBuilder();
      int var16 = var1;
      String var5 = GL20.glGetShaderInfoLog(var16);
      String var17 = var5;
      if (var17.isEmpty()) {
         return recoveredText$0();
      }

      String var19 = "\n";
      String var18 = var5;

      for (String var9 : var18.split(var19)) {
         String var21 = var9;
         Pattern var20 = m$$fpSEAeeXgodeasqwtOqJZUxEXvZUuJLYw4szzAzoeHK4Ya2jyMi9WgmvqqqV5WYwgwvKOgnkrzbAvvFH2dnyZLrwXYoGB6tDk;
         Matcher var10 = var20.matcher(var21);
         Matcher var22 = var10;
         if (!var22.find()) {
            String var24 = recoveredText$1();
            StringBuilder var23 = var4;
            StringBuilder var10000 = var23.append(var24);
            String var26 = var9;
            StringBuilder var25 = var10000;
            var10000 = var25.append(var26);
            String var28 = "\n";
            StringBuilder var27 = var10000;
            var27.append(var28);
         } else {
            byte var30 = 1;
            Matcher var29 = var10;
            String var11 = var29.group(var30);

            try {
               String var31 = var11;
               int var12 = Integer.parseInt(var31) - 1;
               if (var12 >= 0 && var12 < var3.length) {
                  String var32 = var3[var12];
                  String var13 = var32.trim();
                  String var33 = var13;
                  if (!var33.isEmpty()) {
                     String var35 = recoveredText$2();
                     StringBuilder var34 = var4;
                     StringBuilder var62 = var34.append(var35);
                     String var37 = var11;
                     StringBuilder var36 = var62;
                     var62 = var36.append(var37);
                     String var39 = recoveredText$3();
                     StringBuilder var38 = var62;
                     var62 = var38.append(var39);
                     String var41 = var13;
                     StringBuilder var40 = var62;
                     var62 = var40.append(var41);
                     String var43 = "\n";
                     StringBuilder var42 = var62;
                     var42.append(var43);
                     String var44 = var13;
                     int var47 = var44.length();
                     String var46 = "^";
                     StringBuilder var45 = var4;
                     var62 = var45.repeat(var46, var47);
                     String var49 = "\n";
                     StringBuilder var48 = var62;
                     var48.append(var49);
                  }
               }

               String var51 = var9;
               StringBuilder var50 = var4;
               StringBuilder var67 = var50.append(var51);
               String var53 = recoveredText$4();
               StringBuilder var52 = var67;
               var52.append(var53);
            } catch (NumberFormatException var59) {
               String var55 = var9;
               StringBuilder var54 = var4;
               StringBuilder var61 = var54.append(var55);
               String var57 = "\n";
               StringBuilder var56 = var61;
               var56.append(var57);
            }
         }
      }

      StringBuilder var58 = var4;
      return var58.toString();
   }

   public static void m$$owxw802ZkHsnEpxlvx4rt8cCNOzAEItEclfyybBbX7i1coojcnq0mEB12mAlDn1kF4KaPnusrwOHBBkJaU0t2H19rezWxzkLs(String var0, int var1) {
      Logger var10000 = m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ;
      int var2 = (100146515 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
      Marker var10001 = m$$KpRcOq2OKNQmIf7NilNqg8p1Ca0BqeCRbiJagcOMzcdbpieolLREGeZO4noeB1BC9nVX3aSIUMJjJ3fGxhJ3gtsO4aBBiOfRo(var2);
      String var5 = var0;
      Marker var4 = var10001;
      Logger var3 = var10000;
      var3.info(var4, var5);
   }

   public static void m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(String var0, int var1) {
      Logger var10000 = m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ;
      int var2 = (100146515 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
      Marker var10001 = m$$KpRcOq2OKNQmIf7NilNqg8p1Ca0BqeCRbiJagcOMzcdbpieolLREGeZO4noeB1BC9nVX3aSIUMJjJ3fGxhJ3gtsO4aBBiOfRo(var2);
      String var5 = var0;
      Marker var4 = var10001;
      Logger var3 = var10000;
      var3.error(var4, var5);
   }

   private static Marker m$$KpRcOq2OKNQmIf7NilNqg8p1Ca0BqeCRbiJagcOMzcdbpieolLREGeZO4noeB1BC9nVX3aSIUMJjJ3fGxhJ3gtsO4aBBiOfRo(int var0) {
      String var1 = recoveredText$5();
      return MarkerFactory.getMarker(var1);
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static void a() {
      g[0] = ",>]6\u00145\"7\u001a>\u0013.o6W\u007f'\n\t\r$2\u001b\u0010'?E/78\u0005\u0010\u0019/\u0012\u001e*6\u001e\u00153h\u0010\u0002=\u001fE\u0011/\u001c\n+-\b73\u0007\u001f/\u001d\n6J>\u000b\f\u0018\fC>$\u000e nF/D\u0012\u0012\u0010;\f)\u001f/c\u0004\u001f*(\u0012c1\u001f\u001bb\u000e\u0003GlH8p#\u001b+\tk\u00029*>\u0018";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = "\u000e5I\u007f{=\u0007sD\u007fE0\u0013,K#";
      g[3] = "\f\u001aX\u0014\u007f6\u0005\\U\u0014@5\u0004\u000fZH";
      g[4] = ":)f\\v\u00021&w\u0013\u000b\u001a\"!~Z";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "Nj\u0001BE\u0010Pb\u001b\r\u0019\u0000Cn\u000f\r&\u0004Ph\u001fF\u0019";
      g[7] = "\f2U\u007f\u0004<\u0012:O0X,\u00016[0z(\u0012'FlD";
      g[8] = "vETB\u0014v}JE\ryr}VqFKoyJAF";
      g[9] = "\u0018-at\u0016\u0003m\rj{\u0007L\u0010\u0015y|\u000e\u0005x";
      g[10] = "H8\u0003W\u0015LM-\bW\u0016KB$\u0003\u0015W|kxT";
      g[11] = boolean.class;
      h[11] = "java/lang/Boolean";
      g[12] = "7r-0i7<}<\u007f\u0014//z56\u0005.4\u007f?45";
      g[13] = "?3*c}z4<;,\u001ax!7;g!";
      g[14] = "k(/\u000b?dbn\"\u000b\u0001iv1-W\nig.'W5";
      g[15] = "q\u0015DnxW\u007f\u001c\u0003f\u007fL2\u001dN'T{k5\u000foZ\u000eS\u001d/0}\u007fs\u0014;e_\u0000*7\u000ehhinG\u001dw$V~\u0003\u0002UX}R\u0016\fDSw^G\u001fiSwD4\ripko\u0011>DPoY\u0007\u0003;\\qM\u0012\u0001B[\u000f.\u0017\u0002U'ah  ov^(%]N]]HI/NP";
      g[16] = long.class;
      h[16] = "java/lang/Long";
      g[17] = "\u0000\\r\u0011T~\u000bSc^5p\u0000Xg\u0004";
      g[18] = ")\tIm\u0010\u001a~\u0005X\u0001\u0015Fj(J[\u001b-?QuB63#*\\>6\u000b\"-Kn@\u0012\u007f [9:\u0013+ hk\u0011(/\u0004YF5\u0018-\u0007Xy\u0011\u0007!\u000fv[=%+9u=\u0016\r+!\u000bK;[ 5b:\u00191\u00076wC\u0012(}\u0005}q\u0010(}\u0004Nz7V/!x`7\u0004\u001c\f28L\u0010|\u000b^f\f\u0007$k\b8H\u0004}W\r1\u000f\u0013F";
      g[19] = "d\u001eO.Q\u00177BOd/@\"H[m/\u0016dU\u001cuCH$BD\u0015\u0014\u0016hLAq_F:U&";
      g[20] = "0g$880w)\"5_+ek)224\f)y86vno\" 8N0&+i!vcz+#_";
      g[21] = "l\u0019M^i\u0018h\u001bM\u001e\u0013J,\fV\\\u0013\u001doN_\u001d/\u0018f\tH&(\u001ef\u0015VBcN4\f1\u001dv\u00199\u000f^VvWkv";
      g[22] = "\"^JFc2i\u000e\u0018_\u0004-a\u0003\u001bY\u0004m W\u0019B`&p\u0005\u0000%:/a\u0001AEzky]z";
      g[23] = "\u000f_\u0001\u001cq\u0015\u000b]\u0001\\\u000bKS^\u001ad1\u0013\r^FX4\u001aJI}_2\u001aVW\u0019\u0014bHO0F\u00015EL_\r\u0001{\u00175";
      g[24] = "`N5^JV<\u0014jT1P;8cCj_6\u001bcEpY1\u0010JX^?fKt\u0005QS8\u000bc]1\u0004fGmXUO6\u0015t?";
      g[25] = "R\u001c?\u00060~\u0001@?LN(\u000fK:=~,_N'Tw)\u0013BV";
      g[26] = " \u001d\u00045\u000b\"kMV,l\"vB[*\fF\"\u0018Nl\f*|XY4l";
      g[27] = "L=\u0005fu'Un\ns\u0019qH\u007f#ec}Hyf7 .Fd\u0002|p|_\u0003\\5!p\u001e?Y<fg%";
      g[28] = ".dd'@,x59#2\u0004\u0000&XHS=+=4C\u000fo:\u001eV]\r\u000f\u001d9mbWny\u001enkCn\u001d\u001e3y{\r5\u0000Y$M\u000f\r\u0013`rO2\u0006`c%|;\n9Fc~,\u001d1TEj-\u001b\u000e8Sv3\u0004akc@8x\u001dnDb\u0010*gXBr=\u000e\u0019y r&$\u0012I\u0019X,\u007f7vtCi#/\t \u000e,~>e~N;&^";
      g[29] = " :\u00078-\u001a*#\u00183G\u001cw\u0000\u0002(&\u0006\u007f[Ekw\u0003w?\u000e;%\u001a\u0010";
      g[30] = "jGv\u0003x`-\tp\u000e\u001fu1Rh\b{sV\f)Y|y2Gy\u000be\u001ejGv\u0003x`-\tp\u000e\u001f";
      g[31] = "\u007fl'-!\u00134<u4F\u000b>4rN}Nt6p*6\u001e&/\u0017";
      g[32] = "mhvv\"Egqi}HV%qbz$?f0?\u007f/[-`mfH\u000f<pev2\u0005%on\u001c";
      g[33] = "~\u001cv\u0016hw5L$\u000f\u000fr>h#\rsbE\u0015,Dlb,\u001c)\b`\u0013";
      g[34] = "+~\u001daaH!g\u0002j\u000bHvg\tbw2%$\u000eb3Pc\u007f\u0016l\u000b\u000b'e^kgUgr\u0006\u000b;Sbu\u000eq1J}~d";
      g[35] = "\u0018\u0001e*.xD\u0005v?\u001ff@\u001af+^xU`&\u007f/}N\u0004m/}d)Y!<%~E\u0007a+}\u001e";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "No log provided by driver.";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "[INTERNAL] ";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Line ";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return ": ";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "\n\n";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Shaders";
   }

   static {
      String[] var22 = new String[]{
         "\u00f5\u00b4",
         "q\u00d8v\u001a\u00e6\u00d9f",
         "L\u00b4.x\u008e\u0089s\u00ca8HM\u00e2u}\"F\u00ce\u0095\u00d7\u0080\u00ac\u0091\u00df\u00131\u0085",
         "m\u00db\u00d3O\u00b8e\u00b4\u00f5]\u008aN",
         "\u0091\u00a7,\u000b\u00f4(b\u00c4^\u00bd",
         "\u00bb\u00e0",
         "\u0099\u00b2\u0098w\u0090"
      };
      c = var22;
      String[] var23 = new String[7];
      d = var23;
      long[] var24 = new long[]{
         -7969355351598507272L,
         -7215497563660307973L,
         -928763608221196031L,
         -4095870083394222746L,
         729017909243700428L,
         -3294996026049398659L,
         -4303570300064059137L,
         3687598775080148565L,
         3863060442691336017L,
         9195556838129382801L,
         -8745268036575355675L,
         2004764505276792441L,
         -6129341113999939330L
      };
      e = var24;
      Integer[] var25 = new Integer[13];
      f = var25;
      Object[] var26 = new Object[]{
         ",>]6\u00145\"7\u001a>\u0013.o6W\u007f'\n\t\r$2\u001b\u0010'?E/78\u0005\u0010\u0019/\u0012\u001e*6\u001e\u00153h\u0010\u0002=\u001fE\u0011/\u001c\n+-\b73\u0007\u001f/\u001d\n6J>\u000b\f\u0018\fC>$\u000e nF/D\u0012\u0012\u0010;\f)\u001f/c\u0004\u001f*(\u0012c1\u001f\u001bb\u000e\u0003GlH8p#\u001b+\tk\u00029*>\u0018",
         int.class,
         "\u000e5I\u007f{=\u0007sD\u007fE0\u0013,K#",
         "\f\u001aX\u0014\u007f6\u0005\\U\u0014@5\u0004\u000fZH",
         ":)f\\v\u00021&w\u0013\u000b\u001a\"!~Z",
         void.class,
         "Nj\u0001BE\u0010Pb\u001b\r\u0019\u0000Cn\u000f\r&\u0004Ph\u001fF\u0019",
         "\f2U\u007f\u0004<\u0012:O0X,\u00016[0z(\u0012'FlD",
         "vETB\u0014v}JE\ryr}VqFKoyJAF",
         "\u0018-at\u0016\u0003m\rj{\u0007L\u0010\u0015y|\u000e\u0005x",
         "H8\u0003W\u0015LM-\bW\u0016KB$\u0003\u0015W|kxT",
         boolean.class,
         "7r-0i7<}<\u007f\u0014//z56\u0005.4\u007f?45",
         "?3*c}z4<;,\u001ax!7;g!",
         "k(/\u000b?dbn\"\u000b\u0001iv1-W\nig.'W5",
         "q\u0015DnxW\u007f\u001c\u0003f\u007fL2\u001dN'T{k5\u000foZ\u000eS\u001d/0}\u007fs\u0014;e_\u0000*7\u000ehhinG\u001dw$V~\u0003\u0002UX}R\u0016\fDSw^G\u001fiSwD4\ripko\u0011>DPoY\u0007\u0003;\\qM\u0012\u0001B[\u000f.\u0017\u0002U'ah  ov^(%]N]]HI/NP",
         long.class,
         "\u0000\\r\u0011T~\u000bSc^5p\u0000Xg\u0004",
         ")\tIm\u0010\u001a~\u0005X\u0001\u0015Fj(J[\u001b-?QuB63#*\\>6\u000b\"-Kn@\u0012\u007f [9:\u0013+ hk\u0011(/\u0004YF5\u0018-\u0007Xy\u0011\u0007!\u000fv[=%+9u=\u0016\r+!\u000bK;[ 5b:\u00191\u00076wC\u0012(}\u0005}q\u0010(}\u0004Nz7V/!x`7\u0004\u001c\f28L\u0010|\u000b^f\f\u0007$k\b8H\u0004}W\r1\u000f\u0013F",
         "d\u001eO.Q\u00177BOd/@\"H[m/\u0016dU\u001cuCH$BD\u0015\u0014\u0016hLAq_F:U&",
         "0g$880w)\"5_+ek)224\f)y86vno\" 8N0&+i!vcz+#_",
         "l\u0019M^i\u0018h\u001bM\u001e\u0013J,\fV\\\u0013\u001doN_\u001d/\u0018f\tH&(\u001ef\u0015VBcN4\f1\u001dv\u00199\u000f^VvWkv",
         "\"^JFc2i\u000e\u0018_\u0004-a\u0003\u001bY\u0004m W\u0019B`&p\u0005\u0000%:/a\u0001AEzky]z",
         "\u000f_\u0001\u001cq\u0015\u000b]\u0001\\\u000bKS^\u001ad1\u0013\r^FX4\u001aJI}_2\u001aVW\u0019\u0014bHO0F\u00015EL_\r\u0001{\u00175",
         "`N5^JV<\u0014jT1P;8cCj_6\u001bcEpY1\u0010JX^?fKt\u0005QS8\u000bc]1\u0004fGmXUO6\u0015t?",
         "R\u001c?\u00060~\u0001@?LN(\u000fK:=~,_N'Tw)\u0013BV",
         " \u001d\u00045\u000b\"kMV,l\"vB[*\fF\"\u0018Nl\f*|XY4l",
         "L=\u0005fu'Un\ns\u0019qH\u007f#ec}Hyf7 .Fd\u0002|p|_\u0003\\5!p\u001e?Y<fg%",
         ".dd'@,x59#2\u0004\u0000&XHS=+=4C\u000fo:\u001eV]\r\u000f\u001d9mbWny\u001enkCn\u001d\u001e3y{\r5\u0000Y$M\u000f\r\u0013`rO2\u0006`c%|;\n9Fc~,\u001d1TEj-\u001b\u000e8Sv3\u0004akc@8x\u001dnDb\u0010*gXBr=\u000e\u0019y r&$\u0012I\u0019X,\u007f7vtCi#/\t \u000e,~>e~N;&^",
         " :\u00078-\u001a*#\u00183G\u001cw\u0000\u0002(&\u0006\u007f[Ekw\u0003w?\u000e;%\u001a\u0010",
         "jGv\u0003x`-\tp\u000e\u001fu1Rh\b{sV\f)Y|y2Gy\u000be\u001ejGv\u0003x`-\tp\u000e\u001f",
         "\u007fl'-!\u00134<u4F\u000b>4rN}Nt6p*6\u001e&/\u0017",
         "mhvv\"Egqi}HV%qbz$?f0?\u007f/[-`mfH\u000f<pev2\u0005%on\u001c",
         "~\u001cv\u0016hw5L$\u000f\u000fr>h#\rsbE\u0015,Dlb,\u001c)\b`\u0013",
         "+~\u001daaH!g\u0002j\u000bHvg\tbw2%$\u000eb3Pc\u007f\u0016l\u000b\u000b'e^kgUgr\u0006\u000b;Sbu\u000eq1J}~d",
         "\u0018\u0001e*.xD\u0005v?\u001ff@\u001af+^xU`&\u007f/}N\u0004m/}d)Y!<%~E\u0007a+}\u001e"
      };
      g = var26;
      String[] var27 = new String[36];
      var27[1] = "java/lang/Integer";
      var27[5] = "java/lang/Void";
      var27[11] = "java/lang/Boolean";
      var27[16] = "java/lang/Long";
      h = var27;
   }
}
