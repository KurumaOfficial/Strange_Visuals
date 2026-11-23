package me.mioclient;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public class MioType0761 {
   private static int protectionSeed = 1589164417;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public static byte[] m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(byte[] var0, int var1) {
      try {

      String var4 = recoveredText$0();
      Cipher var2 = Cipher.getInstance(var4);
      int var5 = ((-418714903 + var1 >>> 15 | -418714903 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      SecretKey var10002 = MioType1074.m$$BIFPbMQKtDGViRd5w1Tgr2hQcGccQSQm6In3Ni6y6B4kQHEu2MezwWu8RPFyVg7Ysbv7BmHyGaxXLLw3zHsNXwNhLgjYjbXr6(var5);
      int var6 = (-828959134 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      IvParameterSpec var10 = MioType1074.m$$ykdUT8P2mfEeQLYDwj2dDxr1vjOLl9OYnaeefJA0Za5Oy5YA5LCrQQ5o5japDTDBHtT5exUi9n9VhilreOPZAg7z5kXe1S1Nl(var6);
      SecretKey var9 = var10002;
      byte var8 = 1;
      Cipher var7 = var2;
      var7.init(var8, var9, var10);
      byte[] var12 = var0;
      Cipher var11 = var2;
      byte[] var3 = var11.doFinal(var12);
      int var14 = (751828040 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      byte[] var13 = var3;
      m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var13, var14);
      return var3;
   
      } catch (Throwable $sourceException32) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException32);
      }
}

   public static byte[] m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(byte[] var0, int var1) {
      try {

      String var3 = recoveredText$0();
      Cipher var2 = Cipher.getInstance(var3);
      int var10001 = (65538 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      int var4 = ((-1949275482 + (protectionSeed ^ var1) ^ 29) >>> 10 | (-1949275482 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 20) ^ 3103836;
      SecretKey var10002 = MioType1074.m$$BIFPbMQKtDGViRd5w1Tgr2hQcGccQSQm6In3Ni6y6B4kQHEu2MezwWu8RPFyVg7Ysbv7BmHyGaxXLLw3zHsNXwNhLgjYjbXr6(var4);
      int var5 = ((-2078743116 + (protectionSeed - var1) >>> 6 | -2078743116 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var6 = Integer.reverseBytes(var5) ^ protectionSeed;
      IvParameterSpec var10 = MioType1074.m$$ykdUT8P2mfEeQLYDwj2dDxr1vjOLl9OYnaeefJA0Za5Oy5YA5LCrQQ5o5japDTDBHtT5exUi9n9VhilreOPZAg7z5kXe1S1Nl(var6);
      SecretKey var9 = var10002;
      int var8 = var10001;
      Cipher var7 = var2;
      var7.init(var8, var9, var10);
      int var12 = (
            (((1218409499 ^ protectionSeed + var1) >>> 7 | (1218409499 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((1218409499 ^ protectionSeed + var1) >>> 7 | (1218409499 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      byte[] var11 = var0;
      m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var11, var12);
      byte[] var14 = var0;
      Cipher var13 = var2;
      return var13.doFinal(var14);
   
      } catch (Throwable $sourceException33) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException33);
      }
}

   private static void m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(byte[] var0, int var1) {
      if (var0 != null) {
         int var2 = 0;

         for (int var3 = var0.length - 1; var3 > var2; var2++) {
            byte var4 = var0[var3];
            var0[var3] = var0[var2];
            var0[var2] = var4;
            var3--;
         }
      }
   }

   static {
      String[] var0 = new String[]{
         "XI1\u00eb\\\u00f5\u00e3\u009b\u0007\u00f2\u00f9/!\u008c\u00d6\u00af\u00f3t\u00f8\u00ad",
         "\u00d2\u00db`\u00b9v\u00bf\u00a6\u00d2\u00af\u00db\u00ec\n\u0083(\u0082;y\u00e6\u00a9\u00ff"
      };
      a = var0;
      String[] var1 = new String[2];
      b = var1;
      long[] var2 = new long[]{
         3212798288083508072L,
         953838775930323159L,
         -2583164833010511096L,
         8609084559782382121L,
         7349647980450167617L,
         -2271595610848991201L,
         8645389638268866443L,
         -7807778815182763104L,
         6069824392946656310L,
         -6277779101865116296L,
         5339734487041693282L,
         371352228082047458L,
         -6952156089005864014L,
         -4668161311254135601L,
         3599478796715324236L,
         -3419646336808214003L,
         6037582581015028125L,
         -968423221116113978L,
         -7172677223446347402L,
         2640035009731163702L,
         -2120147810058033760L,
         564919112306869798L,
         1893004752731800877L,
         -8838875333800816205L,
         363514994826177720L,
         -2462147247221857982L,
         -9145627830135759753L,
         7839648863171934200L,
         -992817994496908319L,
         -1362533133824133758L,
         2784778354858086925L,
         1303654878662614526L,
         6665595591785925537L,
         1030072933903907449L
      };
      c = var2;
      Integer[] var3 = new Integer[34];
      d = var3;
      Object[] var4 = new Object[]{
         "qf]\u0013r.\u007fo\u001a\u001bu52nWZJ/)u\u0017\u0007# .kD'M\teF\n\u0004w\u0006kQ\t7P\u000bmZ \b( {:&:}\u0006Yd\u0011L+\u0000[i\u0017\u000fU9lG\u0001-A\u0010mLC<]$Lw\u0005*n\u0018Ze\u0004'A3Z1\u000bHX%~N\u0017=HrWy0\u000f\"9IyB(L",
         "\u0003\t",
         int.class,
         void.class,
         "\\|v+2\u0016Ru1#5\r\u001ft|b8;\u0000^!.jHRS1\u007f\u0018!sL21\u0011\t{.!\u0015lJhs+\b/@Is\u001bs,L\u007f+=2jNHX\u0015u\u0013I\u0001K)\u0000\r\u0014CLl'b\u0003Uakq7IBP1\u000b\u001c\u0003Z-\u0015\n(@Zh\u000f\u00058<tS2,\u0001\u0017z|5\n1",
         "]Ahf<aTRgw0 \u0019s{d6*Ck{~",
         "S?2[=\u000fZ,=J1N\u0017-4_&\u000fp(\u0014[7@T;0_7rI;'",
         "\u001bkRqY4\u0012x]`Uu_IM`I\u007f\u0003",
         "i~?r-\u0018f|<aj\u001fz1\u0002vz",
         "OH6z\u0005;@J5iB<\\\u00073kN+\u000bh,|D:L](v{)WH-~_-Wz0~H",
         "S;D\u0017-4X4UXP,K3\\\u0011",
         "#'",
         "a\u0010",
         "TN{}eS_Aj2\u0002QJJjy9",
         "p?!8Jr~6f0Mi37+qf^j\u001fj9h+R7JfOZr>^3m%+\u001dk>ZLomx!\u0016s\u007f)g\u0003jXS<i\u0012aR_mz?aRE\u001eh?BNn;[\u0012bJX-fmnTL8d\u0014i*/=g\u0003\u0015Di\nE9D{)\u000f8\u0018oxIcJ\u0018b",
         long.class,
         "\u0002Y-N\u0002\t\tV<\u0001c\u0007\u0002]8[",
         "\u0001K\u0014`\\BI_\t_V\u000e\u0017R\u0011\u000eYd}R\u001dn\tyYP\u001f\u0004\bewU>\u001e\\O\u0001\u00153\u001cJM[S\u0002/Cm]r\u0004&}\u0018B\u0011=\u001ba\u001fT})&^d\nD\u0004gniGG8eM_UTI#pBCR\u001e\u0004\u000ebjJ#8N\u0012\u0000Q\u0017:\nGAT\u001d\"k\u001f_oxoIPVQC3Z\u001fZ-A<VXJJ\u001b/N\u0019;\u0017\u001c#AH\u0006\u001c\u00030\t\"",
         "6$d=$}dascG-fgJg<>b}`lG}7bqo,):!v\u0001z}d'h>(8sy\u000b",
         "B\u0016By\u0001}\b\u0000\u0010h{}THb[5@\u0012!qY\u0007T7:I@\u0017%\u0007]tu\u0001\"\u0018=CU\u0010s!?q\u007fEY\u001e_n{EiF.\u0014y\"X5\u0019\u0012_\u0016j\u0007;U*!@6\u0015vuDI\u0003\u000eV%1}8\u0015gs\u000bH< W!\tX\u0003\"xe=x<\u000bJK\u0019r(\u001e\u0016\u001aB{\u001d\u001eY}\u0018h\u0005_(&@jG\u000fDf\u0000'\u0018d",
         "DY\u0001U\u00044\u000eOSD~4R\u0007\u001aU\u0012\f\"\u001b3\f\u001b?3F2r/\u001d\u0001IQZ2!\u0004\u0012\u0015T9\u0015\u001a\u001a,g\u00188\u0013F\u0005t7i,BVq\u000fl/bVr5+'rVQC3\u0017S'j2\u001b>W7\u000b\u0013!#JZPO\u000f\u001eJ\u000fL\u0013\u0016&y\"YA#CH;[G\nGm\u000f6G2\u001bQ\u001aQ\u001d!\u0003\u0010k\n\u0006)\u001aS\u0010X@a\u001b+",
         "\b0\u0019XydZu\u000e\u0006\u001a7RA\u0017\u0002s?5?\f\u0016w'\u000ec\u001fY{[\u0005u\u0004\tf`YfK\u0005\u001a",
         "\u0000\u0014\u0000!\\n\u0018S\u001dp7\u0000-Q4OV9\u0006JXD\nk\u0017i:Z\b\u000b0N\u0001eRjTi\u0002lFj0i_~~\t\u0018w5#H\u000b d\fuJ6+\u0017\u000f\"y?'N*d{(0F8Bo)6yTTs7)\u0016\u0007dE<Uj\u0002Cg\u0014\u0007\u00104Ew9#n\u0015'w\"\te%\u001e^ QS\u0018ePnP\u0011e'T7\u0013X\u0002}G/R)",
         "_\\`JQ*\r\u0019w\u00142t\u0004\u0002sv\u000bv\u0007\u0019~\u0011Qe\u001fX\u000fK@wR\u0007f\u0014Ht\rc1\u001b[n[\u000fvKB\u007fbYk\n@\u007f_Rt\u0019\b\u0015",
         "TEV\u0018zv\u0005@U\u000f\u0019t\b\u0001\\\u0007bc/\u000eM\u0010b\u000e\\\u001cT\u0007hi\u0006\u000fLF\u00197\u0006\u001aK\f~m\u0015\u0002\n}"
      };
      e = var4;
      String[] var5 = new String[25];
      var5[2] = "java/lang/Integer";
      var5[3] = "java/lang/Void";
      var5[15] = "java/lang/Long";
      f = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AES/CBC/PKCS5Padding";
   }
}
