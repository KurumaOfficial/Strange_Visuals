package me.mioclient;

class SpeedMineModuleEnumSwitches {
   static final int[] m$$ku1K6YFzxX958GBW7NY22kitqdJeD7bhvLtgXEaEJjFx4exntg8oNYLBZGY2UsM9t1fHM2TvpcHeqm2z59oxmZrC1cqza2DcL;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var5 = 1413491173250137020L;
      long[] var4 = new long[20];
      int var8 = 0;
      String var9 = "\u0094\u0018\u00b4\u00ff\u00aa\u00b9{\u00ad\u00ff\u008c\u009d\u00a3\u00f7\u00b5\u00ed(LaP\u00d4\u00aa\u00b8T\u00ff\u00f1s\u009b1\u00aa\u00b9{\u00b3\u00af/KW\u00aa\u00b9{\u00a5H\bWT\u000f\u00e8\u00d4\b\u00b0A\u00fc\u00a4\u00aa\u00b9{\u00ac\u00d30\u00dcg\u00aa\u00b9{\u00b4\u0085\u008cK\u008d\u00aa\u00b9{\u00bb\u00e2e\u00d8\u000f\u00aa\u00b9{\u00a9\u00d3O\u00038\u00aa\u00b9{\u00b3\u00ca,#Z\u00aa\u00b9{\u00bb\u00fe{\u0086$\u00aa\u00b9{\u00ad\u0080\u009f\u00b6s\u00aa\u00b9{\u00b7\u00b2\u0000x\u00e6\u00f7\u00b5\u00ed(s\u0001\u0094\u00b9\u00aa\u00b9{\u00a7\u00d5{\u00b0C\u000f\u00e8\u00d4\b\u00da?\u00e6\u008d\u00aa\u00b9\u0084C";
      int var10 = "\u0094\u0018\u00b4\u00ff\u00aa\u00b9{\u00ad\u00ff\u008c\u009d\u00a3\u00f7\u00b5\u00ed(LaP\u00d4\u00aa\u00b8T\u00ff\u00f1s\u009b1\u00aa\u00b9{\u00b3\u00af/KW\u00aa\u00b9{\u00a5H\bWT\u000f\u00e8\u00d4\b\u00b0A\u00fc\u00a4\u00aa\u00b9{\u00ac\u00d30\u00dcg\u00aa\u00b9{\u00b4\u0085\u008cK\u008d\u00aa\u00b9{\u00bb\u00e2e\u00d8\u000f\u00aa\u00b9{\u00a9\u00d3O\u00038\u00aa\u00b9{\u00b3\u00ca,#Z\u00aa\u00b9{\u00bb\u00fe{\u0086$\u00aa\u00b9{\u00ad\u0080\u009f\u00b6s\u00aa\u00b9{\u00b7\u00b2\u0000x\u00e6\u00f7\u00b5\u00ed(s\u0001\u0094\u00b9\u00aa\u00b9{\u00a7\u00d5{\u00b0C\u000f\u00e8\u00d4\b\u00da?\u00e6\u008d\u00aa\u00b9\u0084C"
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
                     protectionSeed = (int)var4[2];
                     long var2 = 7509605379428995954L;
                     long var24 = 8001414133390499108L;
                     byte var25 = -1;
                     long var0 = 521785942201962070L;
                     protectionSeed = -750197068;
                     m$$ku1K6YFzxX958GBW7NY22kitqdJeD7bhvLtgXEaEJjFx4exntg8oNYLBZGY2UsM9t1fHM2TvpcHeqm2z59oxmZrC1cqza2DcL = new int[MioEnum1507.values().length];

                     try {
                        MioEnum1507 var15 = MioEnum1507.NONE;
                        m$$ku1K6YFzxX958GBW7NY22kitqdJeD7bhvLtgXEaEJjFx4exntg8oNYLBZGY2UsM9t1fHM2TvpcHeqm2z59oxmZrC1cqza2DcL[var15.ordinal()] = 1;
                     } catch (NoSuchFieldError var20) {
                     }

                     try {
                        MioEnum1507 var16 = MioEnum1507.FAST;
                        m$$ku1K6YFzxX958GBW7NY22kitqdJeD7bhvLtgXEaEJjFx4exntg8oNYLBZGY2UsM9t1fHM2TvpcHeqm2z59oxmZrC1cqza2DcL[var16.ordinal()] = (
                              (((int)var4[16] >>> (int)var4[12] | (int)var4[5] << (int)var4[3]) ^ protectionSeed) - (protectionSeed & (int)var4[17])
                                    << (int)var4[8]
                                 | (((int)var4[5] >>> (int)var4[0] | (int)var4[5] << (int)var4[10]) ^ protectionSeed) - (protectionSeed & (int)var4[18])
                                    >>> (int)var4[4]
                           )
                           ^ protectionSeed << (int)var4[7];
                     } catch (NoSuchFieldError var19) {
                     }

                     try {
                        MioEnum1507 var17 = MioEnum1507.INSTANT;
                        m$$ku1K6YFzxX958GBW7NY22kitqdJeD7bhvLtgXEaEJjFx4exntg8oNYLBZGY2UsM9t1fHM2TvpcHeqm2z59oxmZrC1cqza2DcL[var17.ordinal()] = (
                              (((int)var4[1] >>> 5 | (int)var4[14] << (int)var4[19]) ^ protectionSeed << (int)var4[11]) - (protectionSeed & (int)var4[18])
                                    >>> (int)var4[13]
                                 | (((int)var4[14] >>> 5 | (int)var4[14] << (int)var4[15]) ^ protectionSeed << (int)var4[11])
                                       - (protectionSeed & (int)var4[18])
                                    << (int)var4[9]
                           )
                           ^ protectionSeed >>> (int)var4[6];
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

                  var9 = "hN/l\u00aa\u00b9\u0084C\u00a8\u00ea\b;\u00aa\u00b9{\u00a7";
                  var10 = "hN/l\u00aa\u00b9\u0084C\u00a8\u00ea\b;\u00aa\u00b9{\u00a7".length();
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
      a[0] = "\u001e\u0015gd\u0000K\u0010\u001c l\u0007P]\u001dm-\u001bI1<8>\f]+\u0003\u0011^\bR1\u001b\u0018`;\u0010\u0015\u001b$y\u0010m!\u0003#J\bV9#\u001c1\u000eSJ7\u001b8\u001fLA2\u00191[G\u0018'\u001e^'k\u0018(0D9\u0013\u0010G<n?a\u001e<~F0\u0015B;~p&]\u001c\u0015\u0003h0E\u001c1}:\u001aw\u001f6ys%";
      a[1] = int.class;
      b[1] = "java/lang/Integer";
      a[2] = "\r\t:cZ'\u0003\u0000}k]<N\u00010*v\u000b\u0017)qbx~/\u0001Q=_\u000f\u000f\bEh}pV+peJ\u0019\u0012[cz\u0006&\u0002\u001f|Xz\r.\nrIq\u0007\"[adq\u00078(sdR\u001b\u0013\r@Ir\u001f%\u001b}6~\u00011\u000e\u007fOy\u007fR\u000b|X\u0005\u0011\u0014<^bT.T9#C\u007f-4UQCr";
      a[3] = long.class;
      b[3] = "java/lang/Long";
      a[4] = "u\"r\"\u00191G\u0001|+^9@\u001a1*\u0013x\\\u0003]\u000bFkK\u0017G4o\u000bO\u0018],f5|Zy,Z,W'M4]\u001fO\u001cU\u0014bdI\u0019&\u0000emX\u0006-\u0005gd\u001c\rt\u0010`\u000b`!t\u001fN\u0011~Y|pB;x+r\u000b\u0000\u0013w_.\f\u0000%a\u0017p\"}=w\u000fp\u0006\u0003o]=s\u0001\u0007&bU";
      a[5] = "W{<IRV\\t-\u00063XW\u007f)\\";
      a[6] = "\u0003)gJu7\fiy6y>\u0005hjM\u0007m\u0011wk\n?)\u0019(<6";
      a[7] = ",alrf\n#!r\u000es\u0010\"<jgpj6#~k{S5d3\u000e";
      a[8] = ",;\t0-Uz4\u001d~\u0016\u007fQ\"(_wFz9DT+\u0014k\u001a&J)tL=\u001dus\u0015(\u001a\u001e|g\u0015L\u001aCn_vd\u0004)3it\\\u0017\u0010ekIWd\u00132X@[=6tZWL5$RNVJ\nHDRHUe\u001btdC)\u0019\u001eSFk{c(UVF_\u001d\t7V]u\u00169\u000e,K-5\u0006eu\u0014k:yvh_p5@u/\u0012\u0015";
   }
}
