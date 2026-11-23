package me.mioclient;

import net.minecraft.world.GameMode;

class NameTagsModuleEnumSwitches {
   static final int[] m$$98QwPd2hkiZWCpo4CybwGtvAAY5XH1654tQAU1dCTmEWcPgG7hSOpVUm3hy8FyMzVi7k6GNGF2IDaWcgC5EDQApBL3dyQi2lx;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 5134170616841559977L;
      long[] var4 = new long[25];
      int var8 = 0;
      String var9 = "S\u00c3H-\u00e7=\u0087\u0099!\u00b6Q\u009fY\u0016\u00df\u0089\u000frk\u00b9Y\u0016\u00df\u00af\u0016\u0091X2Y\u0016 V\u0089\f\u009bP\u0010\u0013\u00e5\u00a7\u00d8Pn\u00ccY\u0016\u00df\u00a6\u00f4\u00b65\u00b3\u0010\u0013\u00e5\u00a7\u00df!\u008bQY\u0016\u00df\u00b2\u00d9\u00be\u0081\u00cbY\u0016\u00df\u00aee\u00fa.\u00a3Y\u0016\u00df\u00b8+O<\u00e1Y\u0016\u00df\u00bcZ\u00bc#\u00fcY\u0012V\u00f4\u001e\u00c8\u00ae\u00e8Y\u0016 V\u0091\u00fbsU\u0019\u008aN\u00cfF\u00daH\u0003Y\u0016\u00df\u00b8r\u00e6@\u00b6\u0019\u008aN\u00cf\u00a3\u00d9\u0018\rY\u0016\u00df\u00a2a\u00cb\u00a6\u0084Y\u0016\u00df\u00af]\u0016\u00b0tY\u0016\u00df\u00b0^Z\u00a7\u0006Y\u0016\u00df\u00a1$\u0080O:\u00e7=\u0087\u0099<\u00d0\u000e\u00a0Y\u0016\u00df\u00ae\u00f4(\u00c9+Y\u0016\u00df\u00a6";
      int var10 = "S\u00c3H-\u00e7=\u0087\u0099!\u00b6Q\u009fY\u0016\u00df\u0089\u000frk\u00b9Y\u0016\u00df\u00af\u0016\u0091X2Y\u0016 V\u0089\f\u009bP\u0010\u0013\u00e5\u00a7\u00d8Pn\u00ccY\u0016\u00df\u00a6\u00f4\u00b65\u00b3\u0010\u0013\u00e5\u00a7\u00df!\u008bQY\u0016\u00df\u00b2\u00d9\u00be\u0081\u00cbY\u0016\u00df\u00aee\u00fa.\u00a3Y\u0016\u00df\u00b8+O<\u00e1Y\u0016\u00df\u00bcZ\u00bc#\u00fcY\u0012V\u00f4\u001e\u00c8\u00ae\u00e8Y\u0016 V\u0091\u00fbsU\u0019\u008aN\u00cfF\u00daH\u0003Y\u0016\u00df\u00b8r\u00e6@\u00b6\u0019\u008aN\u00cf\u00a3\u00d9\u0018\rY\u0016\u00df\u00a2a\u00cb\u00a6\u0084Y\u0016\u00df\u00af]\u0016\u00b0tY\u0016\u00df\u00b0^Z\u00a7\u0006Y\u0016\u00df\u00a1$\u0080O:\u00e7=\u0087\u0099<\u00d0\u000e\u00a0Y\u0016\u00df\u00ae\u00f4(\u00c9+Y\u0016\u00df\u00a6"
         .length();
      int var7 = 0;

      label51:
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
            long var30 = var10002 ^ var5;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var30;
                  if (var7 >= var10) {
                     protectionSeed = (int)var4[11];
                     long var2 = 6475784903425148559L;
                     long var26 = 2992442138570902810L;
                     byte var27 = -1;
                     long var0 = 8095737418525936533L;
                     protectionSeed = -1727892927;
                     m$$98QwPd2hkiZWCpo4CybwGtvAAY5XH1654tQAU1dCTmEWcPgG7hSOpVUm3hy8FyMzVi7k6GNGF2IDaWcgC5EDQApBL3dyQi2lx = new int[GameMode.values().length];

                     try {
                        GameMode var15 = GameMode.SURVIVAL;
                        m$$98QwPd2hkiZWCpo4CybwGtvAAY5XH1654tQAU1dCTmEWcPgG7hSOpVUm3hy8FyMzVi7k6GNGF2IDaWcgC5EDQApBL3dyQi2lx[((Enum)var15).ordinal()] = 1;
                     } catch (NoSuchFieldError var22) {
                     }

                     try {
                        GameMode var16 = GameMode.CREATIVE;
                        m$$98QwPd2hkiZWCpo4CybwGtvAAY5XH1654tQAU1dCTmEWcPgG7hSOpVUm3hy8FyMzVi7k6GNGF2IDaWcgC5EDQApBL3dyQi2lx[((Enum)var16).ordinal()] = (
                              (((int)var4[4] >>> (int)var4[14] | (int)var4[6] << (int)var4[5]) ^ protectionSeed) - (protectionSeed & (int)var4[3])
                                    << (int)var4[21]
                                 | (((int)var4[6] >>> (int)var4[9] | (int)var4[6] << (int)var4[22]) ^ protectionSeed) - (protectionSeed & (int)var4[12])
                                    >>> (int)var4[18]
                           )
                           ^ protectionSeed << (int)var4[19];
                     } catch (NoSuchFieldError var21) {
                     }

                     try {
                        GameMode var17 = GameMode.ADVENTURE;
                        m$$98QwPd2hkiZWCpo4CybwGtvAAY5XH1654tQAU1dCTmEWcPgG7hSOpVUm3hy8FyMzVi7k6GNGF2IDaWcgC5EDQApBL3dyQi2lx[((Enum)var17).ordinal()] = (
                              (((int)var4[0] >>> 5 | (int)var4[20] << (int)var4[7]) ^ protectionSeed << (int)var4[8]) - (protectionSeed & (int)var4[12])
                                    >>> (int)var4[16]
                                 | (((int)var4[20] >>> 5 | (int)var4[20] << (int)var4[23]) ^ protectionSeed << (int)var4[8]) - (protectionSeed & (int)var4[12])
                                    << (int)var4[10]
                           )
                           ^ protectionSeed >>> (int)var4[24];
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        GameMode var18 = GameMode.SPECTATOR;
                        m$$98QwPd2hkiZWCpo4CybwGtvAAY5XH1654tQAU1dCTmEWcPgG7hSOpVUm3hy8FyMzVi7k6GNGF2IDaWcgC5EDQApBL3dyQi2lx[((Enum)var18).ordinal()] = (
                              (int)var4[13] >>> ((int)var4[17] & (int)var4[8]) | (int)var4[15] << (int)var4[1] - ((int)var4[2] & (int)var4[8])
                           )
                           ^ protectionSeed;
                     } catch (NoSuchFieldError var19) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var30;
                  if (var7 < var10) {
                     continue label51;
                  }

                  var9 = "\u00f8\u009d\u00ab\u00f0Y\u0016\u00df\u00b2\u00fd\u001aa\u00e9Y\u0016\u00df\u00b9";
                  var10 = "\u00f8\u009d\u00ab\u00f0Y\u0016\u00df\u00b2\u00fd\u001aa\u00e9Y\u0016\u00df\u00b9".length();
                  var7 = 0;
            }

            int var25 = var7;
            var7 += 8;
            var11 = var9.substring(var25, var7).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      a[0] = "\u0000v;?95\u000e\u007f|7>.C~1v\u0015\u0019\u001aVp>\u001bl\"~Pa<\u001d\u0002wD4\u001eb[Tq9)\u000b\u001f$b&e4\u000f`}\u0004\u0019\u001f#us\u0015\u0012\u0015/$`8\u0012\u00155Wr81\t\u001erA\u0015\u0011\r(d|j\u001d\u0013<q~\u0013\u001am_t}\u0004f\u0003\u0019C_>7<YF\"\u001f\u001c?9*P\u001f\u0011";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "s`#x\u0011ds`4$\u001dki+4:\u001d~nZfoO9";
      a[4] = "\u0001\b#@\u0004T7-#@\u0013\b;\"9\u000b\u0013\u0016;7>zACipv";
      a[5] = "$2|nIG/=m!(I$6i{";
      a[6] = "*3.&,imew3\u001csj0s>up\u0010eq`bu,!\":`\u0014";
      a[7] = ".i5Lk\u0012i?lY[\u0011}bt_ o/6w_k\u000bsau\r[";
      a[8] = "\u001fKkee\u000bZMZQX\tq%;hs\u0012\u001d.g:b1\u007f0eZE\u0016D\u000f?;!1G\u0006+;E1\u001a\u0014\u0013Xm/pI%ZU<I\u001f'g^OJH\u0014nR\u0016o\u000e\u0016yE\u001e}(\u0002xC!\u0011>\u001ef\\NB\u000e(m 2G)\nErHq/\u001ahV6PM\u001as|=`t\"r'\u0001\u0018N#i|q\u0019\u0017b}}M]D8\u007f\u001c";
   }
}
