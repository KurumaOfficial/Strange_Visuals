package me.mioclient;

class AntiPhaseModuleEnumSwitches {
   static final int[] m$$nbob9nKUDjxnjDt0uL4V8d310mIAFR96DcFxNkNz6RcXpKjflyGAmCkKYcGTM0R0kJTv0PDLChokvtllle14R0Z4e6i0Xuldy;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var9 = 7431580065846783355L;
      long[] var8 = new long[7];
      int var12 = 0;
      String var13 = "#\u009f\u00c9y\u0018\u00ab\u0012\u0084_-\u00a4X\u00b18#N\u0017\u00da\u0080x\u00b18#N\u00cf\u00a1r\u00a9\u0018\u00aacWa\u00d52Y\u0018\u00ab\u00edk";
      int var14 = "#\u009f\u00c9y\u0018\u00ab\u0012\u0084_-\u00a4X\u00b18#N\u0017\u00da\u0080x\u00b18#N\u00cf\u00a1r\u00a9\u0018\u00aacWa\u00d52Y\u0018\u00ab\u00edk"
         .length();
      int var11 = 0;

      label66:
      while (true) {
         int var10001 = var11;
         var11 += 8;
         byte[] var15 = var13.substring(var10001, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var8;
         var10001 = var12++;
         long var10002 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var41 = var10002 ^ var9;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var41;
                  if (var11 >= var14) {
                     protectionSeed = (int)var8[3];
                     long var1 = 1342888592645042281L;
                     long[] var0 = new long[5];
                     int var4 = 0;
                     String var5 = "\u0012\u00a2\u00e6\u000fa\u0088\u00fe[\u0012\u00a2\u00e6\u000fa\u0088\u00fe[P)\u001b\u00e3NA\u00db\u009c";
                     int var6 = "\u0012\u00a2\u00e6\u000fa\u0088\u00fe[\u0012\u00a2\u00e6\u000fa\u0088\u00fe[P)\u001b\u00e3NA\u00db\u009c".length();
                     int var3 = 0;

                     label56:
                     while (true) {
                        int var32 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var32, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var0;
                        var32 = var4++;
                        var10002 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        var10003 = -1;

                        while (true) {
                           var41 = var10002 ^ var1;
                           switch (var10003) {
                              case 0:
                                 var10000[var32] = var41;
                                 if (var3 >= var6) {
                                    long var17 = var0[2];
                                    protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
                                       var17
                                    );
                                    m$$nbob9nKUDjxnjDt0uL4V8d310mIAFR96DcFxNkNz6RcXpKjflyGAmCkKYcGTM0R0kJTv0PDLChokvtllle14R0Z4e6i0Xuldy = new int[MioEnum0319.values().length];

                                    try {
                                       MioEnum0319 var19 = MioEnum0319.LADDER;
                                       m$$nbob9nKUDjxnjDt0uL4V8d310mIAFR96DcFxNkNz6RcXpKjflyGAmCkKYcGTM0R0kJTv0PDLChokvtllle14R0Z4e6i0Xuldy[var19.ordinal()] = 1;
                                    } catch (NoSuchFieldError var26) {
                                    }

                                    try {
                                       MioEnum0319 var20 = MioEnum0319.SCAFFOLDING;
                                       m$$nbob9nKUDjxnjDt0uL4V8d310mIAFR96DcFxNkNz6RcXpKjflyGAmCkKYcGTM0R0kJTv0PDLChokvtllle14R0Z4e6i0Xuldy[var20.ordinal()] = (
                                                (int)(var0[1] - (protectionSeed & (int)var8[6])) & (int)var8[0]
                                             )
                                             << (int)var8[5]
                                          | (int)((protectionSeed >>> (int)var8[4] & (int)var8[0]) - var0[3]) & (int)var8[0];
                                    } catch (NoSuchFieldError var25) {
                                    }

                                    try {
                                       MioEnum0319 var21 = MioEnum0319.VINE;
                                       m$$nbob9nKUDjxnjDt0uL4V8d310mIAFR96DcFxNkNz6RcXpKjflyGAmCkKYcGTM0R0kJTv0PDLChokvtllle14R0Z4e6i0Xuldy[var21.ordinal()] = (
                                                (int)var8[1] >>> (int)var8[4] & (int)var8[0] ^ protectionSeed >>> (int)var8[4] & (int)var8[0]
                                             )
                                             << (int)var8[4]
                                          | ((int)var8[2] & (int)var8[0]) - (protectionSeed & (int)var8[0]) & (int)var8[0];
                                    } catch (NoSuchFieldError var24) {
                                    }

                                    try {
                                       MioEnum0319 var22 = MioEnum0319.ITEMFRAME;
                                       m$$nbob9nKUDjxnjDt0uL4V8d310mIAFR96DcFxNkNz6RcXpKjflyGAmCkKYcGTM0R0kJTv0PDLChokvtllle14R0Z4e6i0Xuldy[var22.ordinal()] = (
                                                (int)(var0[0] - (protectionSeed & (int)var8[0])) & (int)var8[0]
                                             )
                                             << (int)var8[4]
                                          | (int)((protectionSeed >>> (int)var8[4] & (int)var8[0]) - var0[4]) & (int)var8[0];
                                    } catch (NoSuchFieldError var23) {
                                    }

                                    break recoveredInitializationExit;
                                 }
                                 break;
                              default:
                                 var10000[var32] = var41;
                                 if (var3 < var6) {
                                    continue label56;
                                 }

                                 var5 = "\u0012\u00a2\u00e6\u000fa\u0088\u0099\u00f8\u0012\u00a2\u00e6\u000fa\u0088\u0099\u00e6";
                                 var6 = "\u0012\u00a2\u00e6\u000fa\u0088\u0099\u00f8\u0012\u00a2\u00e6\u000fa\u0088\u0099\u00e6".length();
                                 var3 = 0;
                           }

                           int var34 = var3;
                           var3 += 8;
                           var7 = var5.substring(var34, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var0;
                           var32 = var4++;
                           var10002 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var10003 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var10001] = var41;
                  if (var11 < var14) {
                     continue label66;
                  }

                  var13 = "\u0089O\u00ce\u00b1\u0018\u00ab\u00edk\u001b\u00857\u00f0\u0018\u00ab\u0012\u0084";
                  var14 = "\u0089O\u00ce\u00b1\u0018\u00ab\u00edk\u001b\u00857\u00f0\u0018\u00ab\u0012\u0084".length();
                  var11 = 0;
            }

            int var31 = var11;
            var11 += 8;
            var15 = var13.substring(var31, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var8;
            var10001 = var12++;
            var10002 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var10003 = 0;
         }
      }
   
}
}

   private static void a() {
      a[0] = "e[\\\"\u0005ykR\u001b*\u0002b&SVk.A{v\u0017{\u001bPaS7#\u0002'd\n5*:'xF!\u0004\u000by}G\u001e'(X`W\u0000~\u0005G`n\u0003\u0007^pFg1>Y`C\\9\u0019\u001f}^\u000b\u0003,]_C\b!8=Bzs\u001a~$.1\b\u0010\u0002.T_\fA\u001e\u001cf[K\u0011!+/AQ!v&";
      a[1] = "z%&\u0018k$H\u0006(\u0011,,O\u001de\u0010amc>85 }V/\"\u0010\u0000%OX'I\u0002,wX;\u0005\u0016\u0002F\u0006>\u0004)!e'#\u00147xH8#-4\u0001\u0013\u000f\u0005$\u00068\u0014\u001f\u0000\u001f\u000e\u001fR\u0002\u001dH4*\u0010 \u0000K\u0016>p=90-xiQrK'\u0004c+\u001cOv\u0018Q\u0019\u0018\b&'fP\u0002\u0012\u0016pkR";
      a[2] = "{\rt\u0019\u0014wu\u00043\u0011\u0013l8\u0005~P8[a-?\u00186.Y\u0005\u001fG\u0011_y\f\u000b\u00123  />\u001f\u0004Id_-\u0000Hvt\u001b2\"4]X\u000e<3?WT_/\u001e?WN,=\u001e\u001cKe\t\u000e3<OS\u001f3L0QG\n157/$\u000f2\"KAb8\u0010\u0018\u001a~\"=m91}BQ\u001f9<";
      a[3] = long.class;
      b[3] = "java/lang/Long";
      a[4] = int.class;
      b[4] = "java/lang/Integer";
      a[5] = "ASbU\u0012>J\\s\u001as0AWw@";
      a[6] = "&1\u0001\u00029&\"3\u0007i;('q\u0001\u0012ExxvRWu+\"mTi";
      a[7] = "<iQ\"M%8kWIV855Z UBbk^#@!`-\f81";
      a[8] = "\bA\f4m\u0016TO\u00144\u001d)u[7^|\u0010^@[U BOc9K\"\"hD\u0002txC\fc\u0001}lChc\\oT @}62b\"xn\u000fd`\u001fs\u001d\f3S\u0016\u007fD)uQ\u0001hL;SE\u0000nsWEY\u001eq\u001c\u0004uo\u0015\r`\u0001RM=_\u001a7T]\u0010{d\u00166]\u000bQo&\u000f'FJ\u001a\u0000u#\u0006Z^f4\"\u0019[R\u00056dK@#";
   }
}
