package me.mioclient;

import net.minecraft.world.Difficulty;

class MioTypeEnumSwitches15 {
   static final int[] m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 8719500881921780675L;
      long[] var4 = new long[17];
      int var8 = 0;
      String var9 = "J9\f5\u00ad\u00a7+\u00d8:s\u00d3&\u00ea\u009bY\u00ece\u00da\u0006\u0094\u0003]\u00a8\u00d2\u0097\u0086fp\u00ad\u00a7+\u00dc\u00f2\u000e\u00feW\u00ad\u00a7+\u00c4\u00ee\u00dc\u001b\u0001\u00ad\u00a7+\u00c8\u00ee(\u000f\u009e\u00ad\u00a7\u00d4<\u0005\u0091\u009c\u0015\u00ad\u00a7+\u00d6\u00d9\u0089-\u0002\u00ad\u00a7+\u00d8\u00b5\u00bc$\u00e6\u00ad\u00a7+\u00d3\u00db%\u00d2\u00b0\u0003]\u00a8\u00d2\u0099\u000eb$\u00ad\u00a7+\u00dc\u00b3-\u001c\u001e\u00ea\u009bY\u00ec\u00d9\u00a7e$\u00ad\u00a7\u00d4<n\u0095Cb\u00ad\u00a7+\u00c4";
      int var10 = "J9\f5\u00ad\u00a7+\u00d8:s\u00d3&\u00ea\u009bY\u00ece\u00da\u0006\u0094\u0003]\u00a8\u00d2\u0097\u0086fp\u00ad\u00a7+\u00dc\u00f2\u000e\u00feW\u00ad\u00a7+\u00c4\u00ee\u00dc\u001b\u0001\u00ad\u00a7+\u00c8\u00ee(\u000f\u009e\u00ad\u00a7\u00d4<\u0005\u0091\u009c\u0015\u00ad\u00a7+\u00d6\u00d9\u0089-\u0002\u00ad\u00a7+\u00d8\u00b5\u00bc$\u00e6\u00ad\u00a7+\u00d3\u00db%\u00d2\u00b0\u0003]\u00a8\u00d2\u0099\u000eb$\u00ad\u00a7+\u00dc\u00b3-\u001c\u001e\u00ea\u009bY\u00ec\u00d9\u00a7e$\u00ad\u00a7\u00d4<n\u0095Cb\u00ad\u00a7+\u00c4"
         .length();
      byte var7 = 0;

      label45:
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
            long var28 = var10002 ^ var5;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var28;
                  if (var7 >= var10) {
                     protectionSeed = (int)var4[16];
                     long var2 = 4589530591907096021L;
                     long var24 = 3909699752337756216L;
                     byte var25 = -1;
                     long var0 = 716990381906949613L;
                     protectionSeed = -1359052015;
                     m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e = new int[Difficulty.values().length];

                     try {
                        Difficulty var15 = Difficulty.PEACEFUL;
                        m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e[((Enum)var15).ordinal()] = 1;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        Difficulty var16 = Difficulty.EASY;
                        m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e[((Enum)var16).ordinal()] = (
                                 (int)var4[10] ^ protectionSeed
                              )
                              >>> (protectionSeed & (int)var4[11])
                           | ((int)var4[2] ^ protectionSeed) << (int)var4[15] - (protectionSeed & (int)var4[3]);
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        Difficulty var17 = Difficulty.HARD;
                        m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e[((Enum)var17).ordinal()] = (
                              (((int)var4[1] >>> 5 | (int)var4[12] << (int)var4[8]) ^ protectionSeed << (int)var4[4]) - (protectionSeed & (int)var4[13])
                                    >>> (int)var4[5]
                                 | (((int)var4[12] >>> 5 | (int)var4[12] << (int)var4[0]) ^ protectionSeed << (int)var4[14]) - (protectionSeed & (int)var4[6])
                                    << (int)var4[7]
                           )
                           ^ protectionSeed >>> (int)var4[9];
                     } catch (NoSuchFieldError var18) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var28;
                  if (var7 < var10) {
                     continue label45;
                  }

                  var9 = "W\u008d \b\u00ad\u00a7+\u00e3\u00b5\u00dd\u00c0\u00a0RQ.\u0080";
                  var10 = "W\u008d \b\u00ad\u00a7+\u00e3\u00b5\u00dd\u00c0\u00a0RQ.\u0080".length();
                  var7 = 0;
            }

            byte var23 = var7;
            var7 += 8;
            var11 = var9.substring(var23, var7).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      a[0] = "*-`]Zm$$'U]vi%j\u0014vA0\r+\\x4\b%\u000b\u0003_E(,\u001fV}:q\u000f*[JS5\u007f9D\u0006l%;&fzG\t.(wqM\u0005\u007f;ZqM\u001f\f)ZRQ4)\u001awrU\u0002?'\b~K\u0016*%qy5u/&f\u0005[3\u0018\u0004\\Tds\u001dy}\u007fg\u0013q\u000b}r";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "\u001f6(:>\u0018\u001f6?f2\u0017\u0005}?x2\u0002\u0002\fm&eF";
      a[4] = "8<Wj2Z\u000e\u0019Wj%\u0006\u0002\u0016M!%\u0018\u0002\u0003JPwFUG\u0002";
      a[5] = "ADL0a\u0010JK]\u007f\u0000\u001eA@Y%";
      a[6] = "\u0014\u0005}Q)|L\u0006%TPyT\n~W9z._a\f<`@\u0017gN4\u001e";
      a[7] = "Qm^h*DJ!R\t\u0004pCL}h=[X v4oJ{Bh6\u000fm\\yWln\t{z^xnm{'L@\rEeM\u0011v\u000f}vtGt2v\u0005w\u0010G;z\\RVE,mT@pQ-kk,fM3t\u0004\u007fV{8\bxzqY\u0010Z\u0002LwI=~|m\u0015I&Tw],0<F]mGy/\u000e\\\u001d\u0015wkXEs]q)P;";
      a[8] = "V)Wc {\u000e*\u000ffYg\u0005.Hn\"\u0019WzP37e\u0005;\u0004aY";
   }
}
