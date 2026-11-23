package me.mioclient;

class NewChunksModuleEnumSwitches {
   static final int[] m$$LzDy8Tlri26bC90ki5OfETGpM03TSVIFRYgzcnBHd26X00518Z0eLOaLj0bC87nIAdRx0wjKBsRtQVAoTCXNs6J1Rjq4roJFI;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 1716577432092171647L;
      long[] var4 = new long[24];
      int var8 = 0;
      String var9 = "t]\u00db\u00beeN]g\u00f5s\u00ec\u00fe\u00dc\u00e0^\u0087G\u0099\u00f1\u00b2eN]oi\u001a\t\"eN]\u0080\u00db\u00f3\tieN]n\u00ee:\u00e0\u00f3\u0093M\u00f3\u00c5\u00a3\u009a9\u00daeN\u00a2\u0080?\u00b9\u00f6$\u00dc\u00e0^\u0087Gx\u00a3\u00d4eN]f\u00fak\u001b]\u0093M\u00f3\u00c5\u000b\u00a1\u0088VeN]p\u0091\u009af\u00d5eN]x\u0017]I\u00cceN]nw}\u00f4Kug8\u009b[\u00e8$\u00d0eN]\u0080\u00d2C\u0090OeN]o\u00be\u007f\u009e\u0081eN\u00a2\u0080\u00c7\u0010\u00afeeN]w':\u0015\u0001eN]w\u00f8\u007f\u00d8\u00c5\u00ac}T\u00b4h\u00c38\u00f8eN]p\u00d9\u00c4\u0080\r\u009a\u00bd<*";
      int var10 = "t]\u00db\u00beeN]g\u00f5s\u00ec\u00fe\u00dc\u00e0^\u0087G\u0099\u00f1\u00b2eN]oi\u001a\t\"eN]\u0080\u00db\u00f3\tieN]n\u00ee:\u00e0\u00f3\u0093M\u00f3\u00c5\u00a3\u009a9\u00daeN\u00a2\u0080?\u00b9\u00f6$\u00dc\u00e0^\u0087Gx\u00a3\u00d4eN]f\u00fak\u001b]\u0093M\u00f3\u00c5\u000b\u00a1\u0088VeN]p\u0091\u009af\u00d5eN]x\u0017]I\u00cceN]nw}\u00f4Kug8\u009b[\u00e8$\u00d0eN]\u0080\u00d2C\u0090OeN]o\u00be\u007f\u009e\u0081eN\u00a2\u0080\u00c7\u0010\u00afeeN]w':\u0015\u0001eN]w\u00f8\u007f\u00d8\u00c5\u00ac}T\u00b4h\u00c38\u00f8eN]p\u00d9\u00c4\u0080\r\u009a\u00bd<*"
         .length();
      int var7 = 0;

      label57:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var11 = var9.substring(var10001, var7).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var4;
         var10001 = var8++;
         long var10002 = (var11[0] & 255L) << 56
            | (var11[1] & 255L) << 48
            | (var11[2] & 255L) << 40
            | (var11[3] & 255L) << 32
            | (var11[4] & 255L) << 24
            | (var11[5] & 255L) << 16
            | (var11[6] & 255L) << 8
            | var11[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var32 = var10002 ^ var5;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var32;
                  if (var7 >= var10) {
                     protectionSeed = (int)var4[21];
                     long var2 = 6678282097493760518L;
                     long var28 = 6835792867058203413L;
                     byte var29 = -1;
                     long var0 = 176655554101403923L;
                     protectionSeed = -1179778058;
                     m$$LzDy8Tlri26bC90ki5OfETGpM03TSVIFRYgzcnBHd26X00518Z0eLOaLj0bC87nIAdRx0wjKBsRtQVAoTCXNs6J1Rjq4roJFI = new int[MioEnum0792.values().length];

                     try {
                        MioEnum0792 var15 = MioEnum0792.NEW;
                        m$$LzDy8Tlri26bC90ki5OfETGpM03TSVIFRYgzcnBHd26X00518Z0eLOaLj0bC87nIAdRx0wjKBsRtQVAoTCXNs6J1Rjq4roJFI[var15.ordinal()] = 1;
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        MioEnum0792 var16 = MioEnum0792.OLD;
                        m$$LzDy8Tlri26bC90ki5OfETGpM03TSVIFRYgzcnBHd26X00518Z0eLOaLj0bC87nIAdRx0wjKBsRtQVAoTCXNs6J1Rjq4roJFI[var16.ordinal()] = (
                                 (int)var4[1] >>> (int)var4[2] & (int)var4[16] ^ protectionSeed >>> (int)var4[15] & (int)var4[6]
                              )
                              << (int)var4[15]
                           | ((int)var4[7] & (int)var4[6]) - (protectionSeed & (int)var4[6]) & (int)var4[6];
                     } catch (NoSuchFieldError var23) {
                     }

                     try {
                        MioEnum0792 var17 = MioEnum0792.BLOCKS;
                        m$$LzDy8Tlri26bC90ki5OfETGpM03TSVIFRYgzcnBHd26X00518Z0eLOaLj0bC87nIAdRx0wjKBsRtQVAoTCXNs6J1Rjq4roJFI[var17.ordinal()] = (
                                 (int)var4[5] >>> (int)var4[0] & (int)var4[3] ^ protectionSeed & (int)var4[14]
                              )
                              << (int)var4[22]
                           | ((int)var4[9] >>> (int)var4[15] & (int)var4[14] ^ protectionSeed >>> (int)var4[17] & (int)var4[14]) << (int)var4[15]
                           | ((int)var4[9] >>> (int)var4[18] & (int)var4[14] ^ protectionSeed >>> (int)var4[15] & (int)var4[14]) << (int)var4[18]
                           | (int)var4[9] & (int)var4[14] ^ protectionSeed >>> (int)var4[22] & (int)var4[14];
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        MioEnum0792 var18 = MioEnum0792.OVERFLOW;
                        m$$LzDy8Tlri26bC90ki5OfETGpM03TSVIFRYgzcnBHd26X00518Z0eLOaLj0bC87nIAdRx0wjKBsRtQVAoTCXNs6J1Rjq4roJFI[var18.ordinal()] = (int)var4[19]
                           ^ -424144936
                           ^ 1557594619
                           ^ 1935411180;
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        MioEnum0792 var19 = MioEnum0792.PLACEHOLDER;
                        m$$LzDy8Tlri26bC90ki5OfETGpM03TSVIFRYgzcnBHd26X00518Z0eLOaLj0bC87nIAdRx0wjKBsRtQVAoTCXNs6J1Rjq4roJFI[var19.ordinal()] = (
                              (((int)var4[23] >>> (int)var4[12] | (int)var4[13] << (int)var4[20]) ^ protectionSeed) - (protectionSeed & (int)var4[6])
                                    << (int)var4[11]
                                 | (((int)var4[13] >>> (int)var4[4] | (int)var4[13] << (int)var4[10]) ^ protectionSeed) - (protectionSeed & (int)var4[6])
                                    >>> (int)var4[8]
                           )
                           ^ protectionSeed << (int)var4[18];
                     } catch (NoSuchFieldError var20) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var32;
                  if (var7 < var10) {
                     continue label57;
                  }

                  var9 = "1si\u000eeN]g\u00cc\u00f2r\u009eug8\u009b";
                  var10 = "1si\u000eeN]g\u00cc\u00f2r\u009eug8\u009b".length();
                  var7 = 0;
            }

            int var27 = var7;
            var7 += 8;
            var11 = var9.substring(var27, var7).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var4;
            var10001 = var8++;
            var10002 = (var11[0] & 255L) << 56
               | (var11[1] & 255L) << 48
               | (var11[2] & 255L) << 40
               | (var11[3] & 255L) << 32
               | (var11[4] & 255L) << 24
               | (var11[5] & 255L) << 16
               | (var11[6] & 255L) << 8
               | var11[7] & 255L;
            var10003 = 0;
         }
      }
   
}
}

   private static void a() {
      a[0] = "x\nmQ6*v\u0003*Y11;\u0002g\u0018\r),\u001f*{l\u0015p+\u0016\u000b02v\u001a\u0007\u007f\u0010)b\u001a\u0007v\u00185L63E\t/D8\u000fZn\bb\u00015Q:\u0003O-\t~n\u0017!#\u0011]\u0011r\"\u0019wp7\u0012q\u00041K\u000b\u0003r]\u0004}\u0019&z.\bU\u0006![ tx\u0016\u000e #7e:7V(\u001aI\u0006";
      a[1] = "WD\u0003\fq3eg\r\u00056;b|@\u0004{z^dW\u00196\u0019?X\u000b-\nic\u007f\r\u001c\u001b\u001dCd\u0019\u001c\u001b\u0014Kx70/'Zb?>\u00138=E\u0019\u0007)3iN4+\u0015\u001c=ZZ%\r?B?Y\u001fk\u0012d_\n\u0002-)XN\t[\u0018\u001fJk\u0001(\u00147Ul &h\u001aEC[%+\u0007iz-.\u0006+U3";
      a[2] = "!vxBD\u001a/\u007f?JC\u0001b~r\u000bh6;V3CfC\u0003~\u0013\u001cA2#w\u0007IcMzT2DT$>$![\u0018\u001b.`>yd0\u0002u0ho:\u000e$#Eo:\u0014W1EL&?r\u0002hl\"\td?\u0017`<\u001dq=ngB~t>y\u001b,8C\u001cCJ\u0013xFaba\u0010\u0018*\u0013bl";
      a[3] = long.class;
      b[3] = "java/lang/Long";
      a[4] = int.class;
      b[4] = "java/lang/Integer";
      a[5] = "B\u0018@st\nI\u0017Q<\u0015\u0004B\u001cUf";
      a[6] = "\u0006K=\u0015XRW\u00115/\u001aA\r]1Td\u0011\u0002B6M]\u0014\u0014_g/";
      a[7] = "d\u0011\u0019;1\u0001b\u001e\u0005 K>\u0019\u001b0\u0015*\u00072\u0000\\\u001evU##>\u0000t5\u0004\u0004\u0005?.T`#\u00066:T\u0004#[$\u00027,=1y45\u0014.\b/6\b\u001f]\u000bx\u0005\u0001\u0013\u0004.>\u0007\u0016\u0004\f<\u0018\u0013\u0017\u00023P\u000e\u000f\t\u001d\\\u0003>9\u0002a \u0006\u0019\u001b*3Z0\u001f\u000b\u0007\u0017$\u0011}\u000b\u001c=/!DqV\"\u0019\u000e(/Q7\u001da\u007fq\u0005c_X\"'\u00037c";
      a[8] = "aD=Nh/0\u001e5t3/bN:\u001d0U5\u00155JhlhC3\u001eT";
   }
}
