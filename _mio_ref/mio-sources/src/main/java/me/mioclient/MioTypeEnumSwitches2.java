package me.mioclient;

class MioTypeEnumSwitches2 {
   static final int[] m$$N560NUUZzbWwXL06nljenUhjSrdl5YXeamQ7MPSPo4IoOTfDBAJzfPTi6Bag0Yrtsr8sLxIUC8dzohtJF144AmOXt2OsAiBAz;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 5177723295723846612L;
      long[] var4 = new long[9];
      int var8 = 0;
      String var9 = "X\u00fc^\u0094\u00f2\u0094\u0001\u00e8\u0093\u00d1\u0098\u0015\u00f2\u0094\u0001\u00e9\u00b6\u00f0\u0012c\u009a\u00e2\u0084+\u00ae\"\u00c4\u00f7\u00f2\u0094\u0001\u00e8\u008dV\u00aa\u001b\u00f2\u0094\u0001\u00e9\u00a9^'\u0096\u009a\u00e2{\u00c4\u00ec\u0087\u00a4\u0001\u009a\u00e2\u0084+";
      int var10 = "X\u00fc^\u0094\u00f2\u0094\u0001\u00e8\u0093\u00d1\u0098\u0015\u00f2\u0094\u0001\u00e9\u00b6\u00f0\u0012c\u009a\u00e2\u0084+\u00ae\"\u00c4\u00f7\u00f2\u0094\u0001\u00e8\u008dV\u00aa\u001b\u00f2\u0094\u0001\u00e9\u00a9^'\u0096\u009a\u00e2{\u00c4\u00ec\u0087\u00a4\u0001\u009a\u00e2\u0084+"
         .length();
      int var7 = 0;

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
                     protectionSeed = (int)var4[7];
                     long var2 = 4403742233172801196L;
                     long var24 = 9025725782318957206L;
                     byte var25 = -1;
                     long var0 = 4637843391287309370L;
                     protectionSeed = 1752595002;
                     m$$N560NUUZzbWwXL06nljenUhjSrdl5YXeamQ7MPSPo4IoOTfDBAJzfPTi6Bag0Yrtsr8sLxIUC8dzohtJF144AmOXt2OsAiBAz = new int[MioEnum1200.values().length];

                     try {
                        MioEnum1200 var15 = MioEnum1200.OVERWORLD;
                        m$$N560NUUZzbWwXL06nljenUhjSrdl5YXeamQ7MPSPo4IoOTfDBAJzfPTi6Bag0Yrtsr8sLxIUC8dzohtJF144AmOXt2OsAiBAz[var15.ordinal()] = 1;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        MioEnum1200 var16 = MioEnum1200.THE_NETHER;
                        m$$N560NUUZzbWwXL06nljenUhjSrdl5YXeamQ7MPSPo4IoOTfDBAJzfPTi6Bag0Yrtsr8sLxIUC8dzohtJF144AmOXt2OsAiBAz[var16.ordinal()] = (
                                 (int)var4[0] >>> (int)var4[5] & (int)var4[2] ^ protectionSeed >>> (int)var4[8] & (int)var4[6]
                              )
                              << (int)var4[8]
                           | ((int)var4[3] & (int)var4[6]) - (protectionSeed & (int)var4[6]) & (int)var4[6];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        MioEnum1200 var17 = MioEnum1200.THE_END;
                        m$$N560NUUZzbWwXL06nljenUhjSrdl5YXeamQ7MPSPo4IoOTfDBAJzfPTi6Bag0Yrtsr8sLxIUC8dzohtJF144AmOXt2OsAiBAz[var17.ordinal()] = (
                                 (int)var4[1] >>> (int)var4[8] & (int)var4[6] ^ protectionSeed >>> (int)var4[8] & (int)var4[6]
                              )
                              << (int)var4[8]
                           | ((int)var4[4] & (int)var4[6]) - (protectionSeed & (int)var4[6]) & (int)var4[6];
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

                  var9 = "\u008d\u00f0\u00b5\u008ee\u0011`,\u00f5\u00fb-\u00b3\u009a\u00e2{\u00c4";
                  var10 = "\u008d\u00f0\u00b5\u008ee\u0011`,\u00f5\u00fb-\u00b3\u009a\u00e2{\u00c4".length();
                  var7 = 0;
            }

            int var23 = var7;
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
      a[0] = "\u007fo;\t\u0011Qqf|\u0001\u0016J<g1@=}eOp\b3\b]gPW\u0014y}nD\u00026\u0006$Mq\u000f\u0001o`=b\u0010MPpy}21{\\ls#:qP=`\u000e:qJNr\u000e\u0019makA#9iW}|\\5wCh~%2\t m}2NgfZ_\b\u001fX&_\")4[F3P)9";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "`]!t{CnTf||X#U+=u]kZD/d\u001bzq@xa[YB?}POK\u007f>pu@H[gATX>\fBZjEGH\u007f\\d}:}fw}tbwk}U_k\tASvf9]kKdaCj=\\PiXVKk~okbG!HMxA;ty\u0018ei])u";
      a[4] = "TD/$l\"fg!-+*a|l,fkhy$#\tyy?5\b\r.|\u007f\u0016;r+Mk\u0004\u0006s&hd\u0007\"*\u0017I|qu\u000f\fwa\b12\nyYu\u0004+!`P-\u000e&+H{$p\f\u0005kBv$&\u001dyE\f\u0013p\nMM\u0017/\u0006=cK$\u001b\nwUi78v\"d<*\u0010\u0010\u007fh3";
      a[5] = "b9Dngvi6U!\u0006xb=Q{";
      a[6] = "Nmye\u0019\u001c\u001eht5)^\u001dbc1R O=~#\u0010LO?uf)";
      a[7] = "8\u0004\\d\u0010 h\u0001Q4 {x\u0003Z;Ix\u0002V[;]ek\u0005J,\u0011\u001c";
      a[8] = "\u0004pZ:\u0007G\u0015sd\u0018xB4C\u0005!SYXHYsBz:V[\u0013e]\u0001i\u0001r\u0001z\u0002`\u0015rez_r-\u0011Md5/\u001b\u0013uw\fy\u0019.~\u0004\u000f.*'r]*h(0eU8N<1cjTX /|\u0005\u0007h\u0016$\u0000y\u0002O4\fR\u00034I$!v}\u0015+$:\\v%\u0012]q\u0007\u0007Y+\u0002+A\u0005e+\u0004,AC\fx\u0015;\r:";
   }
}
