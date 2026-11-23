package me.mioclient;

class AutoArmorModuleEnumSwitches {
   static final int[] m$$tt5QzPHRf3n5hPF2rBxBh9eV4CQCoID1WzBqHLTtMqg2OfjNvfdFz4qsYbMZ15wyKoAb52p0DJ2HrWcQCCi6RbFTrYtxJQeq1;
   private static int protectionSeed;
   private static final Object[] a = new Object[9];
   private static final String[] b = new String[9];

   static {
recoveredInitializationExit: {

      a();
      long var9 = 9065118380646067594L;
      long[] var8 = new long[9];
      int var12 = 0;
      String var13 = "U\u00d2\u00eePf\u00d0\u0012u\u0099\u00c0C\u00e8]E\u00ed\u009a\u00e5\u00f6m\u00f1f\u0015\u0003E,}\u00d9\u00ec]E\u0012u<\u009a\"*f\u00d0\u0012u^\u001f7if\u0015\u0003EDN\u00b3\u009c]E\u00ed\u009a";
      int var14 = "U\u00d2\u00eePf\u00d0\u0012u\u0099\u00c0C\u00e8]E\u00ed\u009a\u00e5\u00f6m\u00f1f\u0015\u0003E,}\u00d9\u00ec]E\u0012u<\u009a\"*f\u00d0\u0012u^\u001f7if\u0015\u0003EDN\u00b3\u009c]E\u00ed\u009a"
         .length();
      int var11 = 0;

      label58:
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
            long var35 = var10002 ^ var9;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var35;
                  if (var11 >= var14) {
                     protectionSeed = (int)var8[7];
                     long var1 = 3057769281466264837L;
                     long[] var0 = new long[3];
                     int var4 = 0;
                     String var5 = "*o`\u00f5\u00f2\u00e4\u00c7\u001e|\u00b3W\u00b4pO\u00e1\u0088\u00d5\u0090\u009f\n\r\u001a\u00a1\u0082";
                     int var6 = "*o`\u00f5\u00f2\u00e4\u00c7\u001e|\u00b3W\u00b4pO\u00e1\u0088\u00d5\u0090\u009f\n\r\u001a\u00a1\u0082".length();
                     int var3 = 0;

                     do {
                        int var30 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var30, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var30 = var4++;
                        var35 = (
                              (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L
                           )
                           ^ var1;
                        var10003 = -1;
                        var0[var30] = var35;
                     } while (var3 < var6);

                     long var17 = var0[1];
                     protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var17);
                     m$$tt5QzPHRf3n5hPF2rBxBh9eV4CQCoID1WzBqHLTtMqg2OfjNvfdFz4qsYbMZ15wyKoAb52p0DJ2HrWcQCCi6RbFTrYtxJQeq1 = new int[MioEnum0139.values().length];

                     try {
                        MioEnum0139 var19 = MioEnum0139.NONE;
                        m$$tt5QzPHRf3n5hPF2rBxBh9eV4CQCoID1WzBqHLTtMqg2OfjNvfdFz4qsYbMZ15wyKoAb52p0DJ2HrWcQCCi6RbFTrYtxJQeq1[var19.ordinal()] = 1;
                     } catch (NoSuchFieldError var26) {
                     }

                     try {
                        MioEnum0139 var20 = MioEnum0139.ALL;
                        m$$tt5QzPHRf3n5hPF2rBxBh9eV4CQCoID1WzBqHLTtMqg2OfjNvfdFz4qsYbMZ15wyKoAb52p0DJ2HrWcQCCi6RbFTrYtxJQeq1[var20.ordinal()] = (
                                 (int)(var0[0] - (protectionSeed >>> (int)var8[6] & (int)var8[3]) - (protectionSeed & (int)var8[8])) & (int)var8[8]
                              )
                              << (int)var8[1]
                           | (int)(var0[2] - (protectionSeed >>> (int)var8[1] & (int)var8[8]) + (protectionSeed & (int)var8[8])) & (int)var8[8];
                     } catch (NoSuchFieldError var25) {
                     }

                     try {
                        MioEnum0139 var21 = MioEnum0139.LEGS;
                        m$$tt5QzPHRf3n5hPF2rBxBh9eV4CQCoID1WzBqHLTtMqg2OfjNvfdFz4qsYbMZ15wyKoAb52p0DJ2HrWcQCCi6RbFTrYtxJQeq1[var21.ordinal()] = (
                              ~(
                                    (((int)var8[0] & (int)var8[8]) << (int)var8[1] | (int)var8[4] >>> (int)var8[1] & (int)var8[8])
                                       - (~protectionSeed & (int)var8[8])
                                 )
                                 ^ protectionSeed >>> (int)var8[1] & (int)var8[8]
                           )
                           - (protectionSeed & (int)var8[8]);
                     } catch (NoSuchFieldError var24) {
                     }

                     try {
                        MioEnum0139 var22 = MioEnum0139.SMART;
                        m$$tt5QzPHRf3n5hPF2rBxBh9eV4CQCoID1WzBqHLTtMqg2OfjNvfdFz4qsYbMZ15wyKoAb52p0DJ2HrWcQCCi6RbFTrYtxJQeq1[var22.ordinal()] = (
                                 (int)var8[2] >>> (int)var8[1] & (int)var8[8] ^ protectionSeed >>> (int)var8[1] & (int)var8[8]
                              )
                              << (int)var8[1]
                           | ((int)var8[5] & (int)var8[8]) - (protectionSeed & (int)var8[8]) & (int)var8[8];
                     } catch (NoSuchFieldError var23) {
                     }

                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var10001] = var35;
                  if (var11 < var14) {
                     continue label58;
                  }

                  var13 = "\u008c\u008f+\u00ff\u00a2\u00bc\u00b9\u00a0\u00f7\b\u00e3u]E\u0012u";
                  var14 = "\u008c\u008f+\u00ff\u00a2\u00bc\u00b9\u00a0\u00f7\b\u00e3u]E\u0012u".length();
                  var11 = 0;
            }

            int var29 = var11;
            var11 += 8;
            var15 = var13.substring(var29, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      a[0] = "!5%;o?/<b3h$b=/rC\u0013;\u0015n:Mf\u0003=Nej\u0017#4Z0Hhz\u0017o=\u007f\u0001>g|\"3>.#c\u0000O\u0015\u00026m\u0011D\u001f\u000eg~<D\u001f\u0014\u0014l<g\u0003?1_\u0011G\u0007\t'bnK\u0019\u001d2`\u0017Lg~7c\u00000\t8\u0000A:a6x\u0005<\u001bJ5\u0018iN\u001bG";
      a[1] = long.class;
      b[1] = "java/lang/Long";
      a[2] = int.class;
      b[2] = "java/lang/Integer";
      a[3] = "HW3\nE4F^t\u0002B/\u000b_9C\u0018\u001c`|~_M1\u001deM\rU\"\u0017h*\u0011\u001e3DEO*V\tP\u0007d\u0001b+`Zi\"E+OEv\u001fh:\u0013[_+]!]pN\u0015z\u000e\u0011hH.\u001e\nA\u0004\u007f\u0013U,@YJ\u000b@:IU|\u000eg/Ucs.g1\u0011~MVN\u001cH^q$o";
      a[4] = "\u0019zKzJg+YEs\ro,B\br@.vqcQ\u00072#\\\u001eH4`;O\u0014ES|p^Gh6G8dS*\u001dl\fFcw\u0010O+FLh\u000fr\u0006W\u0010v&F3L^]7x\u0014c\u0012E1CpgB)\u0006~;ACt3f.WJx\u0005c\tBVN\nC\t\\\u0012S4; qKs\bI\u0001\r";
      a[5] = "\u0017F[\u0012}\u001f\u001cIJ]\u001c\u0011\u0017BN\u0007";
      a[6] = "\u0006%8>\r%G<n1p5U$*0\u000bK\u0006>*>J7_&=$p";
      a[7] = "uQ'zL\u0003n\u0017j\u0018\u007f*o{\nyF\u0001t\u0017\u0001%\u0014\u0010Wu\u001f't7pN }\u0015SWM)i\u00157W\u0010;Qv\u001fIzfgt'ZC0eI,)@gV@ pe!TW7xw\u0007@V1G\u001b\u0011\\H.(H!jCRTM\u0006Hk\u0000.{\u0000XF$PZbX]\u000e[j[!\u0013\tw\u0014drN\u000b(*b{N\n}RdvJ\u0005\u0017";
      a[8] = "YT\u00180i*\u0018MN?\u0014#\u0019]\u00165} c\b\u00140p.\u001b\u000e\u00194\u007fD";
   }
}
