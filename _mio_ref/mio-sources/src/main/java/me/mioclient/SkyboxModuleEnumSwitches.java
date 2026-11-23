package me.mioclient;

class SkyboxModuleEnumSwitches {
   static final int[] m$$rQr1yl90GcgOCLZlC1zjXBdPOM2G9hMqPUy9KwoR1zVWkhvYKwdQ01VvHEbvXD9gNYjKpluOudmNdAQ4c6ZqbQh8IEncTf7NW;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 3473767444690515984L;
      long[] var4 = new long[12];
      int var8 = 0;
      String var9 = "\u00d7\u00a4x\u0096\r\u00188\tMn\u00ff\u00e6\r\u00188\u0017\u009c\r\u0004&\r\u00188\u001d\u00d9\u00e2\u0003\u000b\u00e1\u009c\u00ff\u0013\u00c5\u0017\u0016c\r\u0018\u00c7\u00ef\u00bd\u00d5\u00f7\u001a\r\u00188\u0017\u00b7\u009b)R\u00f2\u00ed\u00d6\u00feE\u00d2\u0000\u0091\r\u00188\t\u00f2D\u00b26\r\u00188\u0018\u00dd4.\u00ae\r\u00188\u0003";
      int var10 = "\u00d7\u00a4x\u0096\r\u00188\tMn\u00ff\u00e6\r\u00188\u0017\u009c\r\u0004&\r\u00188\u001d\u00d9\u00e2\u0003\u000b\u00e1\u009c\u00ff\u0013\u00c5\u0017\u0016c\r\u0018\u00c7\u00ef\u00bd\u00d5\u00f7\u001a\r\u00188\u0017\u00b7\u009b)R\u00f2\u00ed\u00d6\u00feE\u00d2\u0000\u0091\r\u00188\t\u00f2D\u00b26\r\u00188\u0018\u00dd4.\u00ae\r\u00188\u0003"
         .length();
      int var7 = 0;

      label39:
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
            long var26 = var10002 ^ var5;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var26;
                  if (var7 >= var10) {
                     protectionSeed = (int)var4[6];
                     long var2 = 4905649328640626964L;
                     long var22 = 8658578561986720383L;
                     byte var23 = -1;
                     long var0 = 4340675373273834347L;
                     protectionSeed = -1251538888;
                     m$$rQr1yl90GcgOCLZlC1zjXBdPOM2G9hMqPUy9KwoR1zVWkhvYKwdQ01VvHEbvXD9gNYjKpluOudmNdAQ4c6ZqbQh8IEncTf7NW = new int[MioEnum1200.values().length];

                     try {
                        MioEnum1200 var15 = MioEnum1200.OVERWORLD;
                        m$$rQr1yl90GcgOCLZlC1zjXBdPOM2G9hMqPUy9KwoR1zVWkhvYKwdQ01VvHEbvXD9gNYjKpluOudmNdAQ4c6ZqbQh8IEncTf7NW[var15.ordinal()] = 1;
                     } catch (NoSuchFieldError var18) {
                     }

                     try {
                        MioEnum1200 var16 = MioEnum1200.THE_NETHER;
                        m$$rQr1yl90GcgOCLZlC1zjXBdPOM2G9hMqPUy9KwoR1zVWkhvYKwdQ01VvHEbvXD9gNYjKpluOudmNdAQ4c6ZqbQh8IEncTf7NW[var16.ordinal()] = (
                              (((int)var4[3] >>> (int)var4[1] | (int)var4[10] << (int)var4[0]) ^ -1422376512) - (protectionSeed & (int)var4[4])
                                    >>> (int)var4[2]
                                 | (((int)var4[10] >>> (int)var4[5] | (int)var4[10] << (int)var4[7]) ^ -1422376512) - (protectionSeed & (int)var4[11])
                                    << (int)var4[9]
                           )
                           ^ protectionSeed >>> (int)var4[8];
                     } catch (NoSuchFieldError var17) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var26;
                  if (var7 < var10) {
                     continue label39;
                  }

                  var9 = "\u00e4\u00d6(S\u00e1\u009c\u00ff\u0013\u00a6g\u00ce\u0094\r\u0018\u00c7\u00ef";
                  var10 = "\u00e4\u00d6(S\u00e1\u009c\u00ff\u0013\u00a6g\u00ce\u0094\r\u0018\u00c7\u00ef".length();
                  var7 = 0;
            }

            int var21 = var7;
            var7 += 8;
            var11 = var9.substring(var21, var7).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      a[0] = "\u0013\u001d\u0004&db\u001d\u0014C.cyP\u0015\u000eoHN\t=O'F;1\u0015oxaJ\u0011\u001c{-C5H?N t\\\fO]?8c\u001c\u000bB\u001dDH0\u001eL\fOB<O_!OB&<M!l^\r\u0019~\fLZ;\u000fCs@D/\u001aA\nG:L\u001fB\u001d;T\n(`'jkJ-\u001d\u0006Ah*Ao\u0006L";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "oy\u0011;||apV3{g,q\u001brrbd~t`c$uUp7fdVf\u000f2WpD[\u000e?r\u007fG\u007fW\u000eSg1(r\u0015mzHlO\u0013cB5YV8zKmS[2R`d-q\u001cqY6y[\u0004c^LN\r\u0013WVWr{$yPdFwnOrwe\u000b;~'jMmfr";
      a[4] = "o+2\u0000i\u0001]\b<\t.\tZ\u0013q\bcHS\u00169\u0007\fZBP(,\b\rG\u0010\u000b\u001fw\bv\u0004\u0019\"v\u0005S\u000b\u001a\u0006/4r\u0013lQ\n/L\u000e\u0015\u00157)B6h .\u0002[?0*#\bs\u00149T\t&P-k\u0000#>B*\u00117u)v\"\n\u000b\u0003\u001eX$9?\u000fTn\u0006*\u001cs\u0001_S74\u0015\\S\\";
      a[5] = ".>*\u0002%\u0002%1;MD\f.:?\u0017";
      a[6] = "~)c&p/>g>%\fk-sx%w\u0015\u007f|y8~-#j=/\f";
      a[7] = "4]TF_\u0013t\u0013\tE#Nt\u000fSNJM\u000eZ_MIU>[\b\u0016O)";
      a[8] = "t!\u0018\u007fGD!/\u001d\u0018(<2\f.y\u0011\u0017)`%%C\u0006\n\u0002;'#!-9\u0004}BE\n:\riB!\ng\u001fQ!\t\u0014\rBg#1\u00074\u0014e\u001e:t7CV\u00176-\u0012\u0005T\u0000!%\u0000#@\u0001'\u001al5\\\u001f8u?\u0005j\u0014D\t:\"H<\u0016s\f$X\u00112\r-FX\n\u0018\u0006\u001d\u007f!D@{e\u0005c\u001b\t(]Fu\u001f\u00126mG\"D\u0014J";
   }
}
