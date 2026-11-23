package me.mioclient;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;

public class DirectionModule extends MioType1768 {
   private final MioType0042 m$$lmH3yXHrx6o6q0Y2Kk9zGqhH7l3lfGJLHd5yicuQTKHr915XRJXHzfNmkDIMcmQOPPwpDG8fweu3a9Up7E2cT0689dK4xNwjR;
   private final MioType0042 m$$Zgy5HOOYJ5D3LLvJyjyfuA2cHiOcJ7T5OOQxe76037mZb7DSJWlFWnxhXQELpIRTMWGNHJMiZfyCI1ygdCZsrQWAoPp2irUqK;
   private static int protectionSeed = -2081542162;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final Object[] q;
   private static final String[] r;

   public DirectionModule() {
      super(recoveredText$0(), recoveredText$1());
      String var10004 = recoveredText$2();
      boolean var1 = false;
      MioType1316 var3 = new MioType1316(var10004, var1);
      DirectionModule var2 = this;
      this.m$$lmH3yXHrx6o6q0Y2Kk9zGqhH7l3lfGJLHd5yicuQTKHr915XRJXHzfNmkDIMcmQOPPwpDG8fweu3a9Up7E2cT0689dK4xNwjR = var2.add(var3);
      var10004 = recoveredText$3();
      boolean var4 = true;
      MioType1316 var6 = new MioType1316(var10004, var4);
      DirectionModule var5 = this;
      this.m$$Zgy5HOOYJ5D3LLvJyjyfuA2cHiOcJ7T5OOQxe76037mZb7DSJWlFWnxhXQELpIRTMWGNHJMiZfyCI1ygdCZsrQWAoPp2irUqK = var5.add(var6);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(new MioType0983(this, new MioType1532(() -> {
         int var2x = -2027488931;
         DirectionModule var1x = this;
         String var3x = var1x.m$$Z9SRP4dTUETEM33k1817G2QOQ97mSFVNCgzA2AW10A5tQy1PR3ini5pxKCabJVSN9eXXtPcq2dVX3xnEEfGs712GnXKVEcnxW(var2x);
         return Text.literal(var3x);
      }, ((java.util.function.Supplier<java.lang.Boolean>) (() -> {
         boolean var0 = true;
         return var0;
      })))));
      this.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.BOTTOM_LEFT);
   }

   private String m$$Z9SRP4dTUETEM33k1817G2QOQ97mSFVNCgzA2AW10A5tQy1PR3ini5pxKCabJVSN9eXXtPcq2dVX3xnEEfGs712GnXKVEcnxW(int var1) {
      GameRenderer var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var6 = var5.getCamera();
      float var10000 = var6.getYaw();
      int var7 = ((-46135667 + (protectionSeed - var1) >>> 6 | -46135667 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var9 = Integer.reverseBytes(var7) ^ protectionSeed;
      float var8 = var10000;
      int var2 = MioType0626.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var8, var9);
      int var11 = var2;
      DirectionModule var10 = this;
      String var3 = var10.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var11);
      Formatting var12 = Formatting.WHITE;
      String var28 = String.valueOf(var12);
      String var10001 = recoveredText$4();
      int var13 = (-1317442939 ^ var1 << 3) + 8646191 ^ var1;
      Object[] var10002 = new Object[Integer.reverse(var13) - protectionSeed];
      int var15 = (1308294201 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
      DirectionModule var14 = this;
      var10002[0] = var14.m$$OyqmzSYjV52sm3gW4eECcp5oOaoGWswsto20o2pzKb0bQbRYmiByHjHcc3601Ff8fb48j1aid3wNenUp0fSBvSyIBFOok4zfK(var15);
      int var16 = 2103710155;
      int var10007 = (Integer.reverseBytes(var16) ^ var1 - 37) + 43 << 16;
      int var17 = 2103710155;
      int var18 = (var10007 | (Integer.reverseBytes(var17) ^ var1 - 37) + 43 >>> 16) ^ -2081542121;
      int var21 = Integer.reverse(var18) - 37;
      int var20 = var2;
      DirectionModule var19 = this;
      var10002[1] = var19.m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ(var20, var21);
      Object[] var23 = var10002;
      String var22 = var10001;
      String var4 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22.formatted(var23))
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
      String var24 = var3;
      if (!var24.isEmpty()) {
         Formatting var25 = Formatting.WHITE;
         String var29 = String.valueOf(var25);
         var10001 = recoveredText$6();
         Object[] var27 = new Object[]{var4};
         String var26 = var10001;
         var4 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26.formatted(var27))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
      }

      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
   }

   private String m$$G3mXPd4ccrcYOktpxdk3wIgwpe2NAIcY5cJZqoscg4aUH05UIMvSMaNYyJ3b41SDHUZBWXctQxBZXh1IaoYeWYSmXFCO8BWyZ(int var1, int var2) {
      return switch (var1) {
         case 0 -> recoveredText$7();
         case 1 -> recoveredText$8();
         case 2 -> recoveredText$9();
         case 3 -> recoveredText$10();
         case 4 -> recoveredText$11();
         case 5 -> recoveredText$12();
         case 6 -> recoveredText$13();
         case 7 -> recoveredText$14();
         default -> recoveredText$15();
      };
   }

   private String m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(int var1) {
      MioType0042 var2 = this.m$$Zgy5HOOYJ5D3LLvJyjyfuA2cHiOcJ7T5OOQxe76037mZb7DSJWlFWnxhXQELpIRTMWGNHJMiZfyCI1ygdCZsrQWAoPp2irUqK;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3) {
         return "";
      }

      return switch (var1) {
         case 0 -> recoveredText$16();
         case 1 -> recoveredText$17();
         case 2 -> recoveredText$18();
         case 3 -> recoveredText$19();
         case 4 -> recoveredText$20();
         case 5 -> recoveredText$21();
         case 6 -> recoveredText$22();
         case 7 -> recoveredText$23();
         default -> throw new IllegalStateException(recoveredText$24());
      };
   }

   private String m$$OyqmzSYjV52sm3gW4eECcp5oOaoGWswsto20o2pzKb0bQbRYmiByHjHcc3601Ff8fb48j1aid3wNenUp0fSBvSyIBFOok4zfK(int var1) {
      GameRenderer var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var5 = var4.getCamera();
      float var6 = var5.getYaw();
      float var2 = MathHelper.wrapDegrees(var6);
      GameRenderer var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var8 = var7.getCamera();
      float var3 = var8.getPitch();
      MioType0042 var9 = this.m$$lmH3yXHrx6o6q0Y2Kk9zGqhH7l3lfGJLHd5yicuQTKHr915XRJXHzfNmkDIMcmQOPPwpDG8fweu3a9Up7E2cT0689dK4xNwjR;
      Boolean var10 = (Boolean)var9.getValue();
      if (var10) {
         String var10000 = recoveredText$25();
         Object[] var10001 = new Object[(-1611005958 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)];
         float var11 = var2;
         var10001[0] = var11;
         float var12 = var3;
         var10001[1] = var12;
         Object[] var14 = var10001;
         String var13 = var10000;
         return var13.formatted(var14);
      } else {
         int var15 = (int)var2;
         return String.valueOf(var15);
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00a2\u00e5\u0018J\u00b0\u00e4\u0016R\u007f",
         "\u00d8\u00e3\r\u00beu\u00f3+\u001a\u00e4\t\u00bc\u00e7\u0007\u001b",
         "\u00e2\u00ad2\u00cd8",
         "\u00a3\u009e8%\u00b4\u001b\u0092\u00fdk",
         "\u00e0\u00f9\u00b1\u0002\u00ba\u0017",
         "\u009f\u0011",
         "\u00ec S\u00b9",
         "\u00ea\u0095",
         "\u00ce\u00a4q\u00ecP",
         "\u00ed|Hy]\u0082\u00ab\u009e\u00c8",
         "\u00bf\u008f\u0002\u0007\u0014_\u0086u\u00e9",
         ">}",
         "\u00db@",
         "@\u0082\u0096i",
         "\u00a6\u0082",
         "t\u000f\u008f\u00bfY",
         "\u00e2\u0088\u00f4o\u00e0",
         "$x\u00c8\u00f9\u00aa",
         "v\u0019",
         "\u00a6\u0082\u00ba.)",
         "\u00b5\u00d3\u0089%\u0091\u00d8\u0013",
         "'*0|+\u001bF\u00eem\u0018",
         "\u0013\u007f\u00d2ba\u00c6\u00a0\u00d2\u00a4\u00d7",
         "X\u00b5\u00c2\u00929q",
         "\u00ab\u00ae\u00cb\u00f4&#\u00a2\u00f1~",
         "\u0096y\u00edu\u001d|",
         "\u009f\"\u0006\u00b2\u0094"
      };
      g = var0;
      String[] var1 = new String[27];
      h = var1;
      long[] var2 = new long[]{
         -373571996549790834L,
         -4762639872444791901L,
         3022365849503607240L,
         7170423591598845573L,
         8455842961616068032L,
         -6901178232074562322L,
         -8043829095020288776L,
         654054688875845253L,
         6152321306462185838L,
         6390450205481747861L,
         -5558506038937147454L,
         7651234581707531330L,
         8926208942180302863L,
         8334943746618618259L,
         3599077060910803753L,
         -6481747134135157623L,
         7191392089601415897L,
         -1713153069843952182L,
         -890310866776932035L,
         1926161872922102581L,
         -242414217543268040L,
         -2739715709966523474L,
         7655446539041643112L,
         8115999040372032673L,
         6712180103201873965L,
         -2918474752008573397L,
         633705704694010647L,
         -4641235808717004121L,
         -3208706683338292179L,
         5348455902619634852L,
         2920475266281477971L,
         5020585439856625758L,
         9095370191393453706L,
         -4416510912726474119L,
         -9039653879775771599L
      };
      m = var2;
      Integer[] var3 = new Integer[35];
      n = var3;
      Object[] var4 = new Object[]{
         "mZii(kfUx&DhhWzih",
         boolean.class,
         "dDm(s/jM* t4'Lga*\u0017G{7\u001f)!LKz2)y;\u0013+.V:cQ\u0017\u000bL/:d\u000b\u0002R0{F0\u000bi)pl\u000f&s\rSQ(0@.1Is6.(MMq\u0014{\u0015}u\u0005q[+FB'5\\rSr\u001b\u0000B\u0010@yz\u0003S\u000bF\u0019u\"k8dN$\f~",
         "p\u000eAe|W{\u0001P*\u001dYp\nTp",
         "(s1\u001bYj&zv\u0013^qk{;RuF2Sz\u001a{3\n{ZE\\B*rN\u0010~=sQ{\u001dIT7!h\u0002\u0005k'ew y@\u000bpy1rJ\u0007!j\u001crJ\u001dRx\u001cQV6wK1qR\u0000avN}L\u0014tt7z2wqw \u0006\\1FU\u001aWcqC(;|`\u0011/Z;q",
         long.class,
         int.class,
         "/\u0010\u0011;Jf/\u0010\u0006gFi5[\u0006yF|2*W \u0011>",
         "foB}\u007f\u0003m`S2\u0002\u001b~gZ{",
         "\u0001\r\u001d2~D\u0001\r\nnrK\u001bF\npr^\u001c7\\.&\u001d",
         "\u0013\u0016CTW7\u001d\u001f\u0004\\P,P\u001eI\u001dK\t\u0012E.\u0000]\u0017&\u001c\u001c\rX9=\u0018\u0001}\u000b\u0015<7\u0015kI=L\u0006'SSk\u000b\u0006?k\u0007+N\u0007]]k\u0011\u0014$\u0000_\u0007m1\u001b$LO\u001c\u001f?:\u000fL>\u001c'=qxo9;\u0007a{\t9J:]\u00063.\u0005\u0005\u000e\u007f1\u001dC7Huo\u001c\u0010\b\u000fQ",
         "\u0006\u0003Gyg&\u0006\u0003P%k)\u001cHP;k<\u001b9\u0007f2{",
         float.class,
         "[\bAA\u0018W[\bV\u001d\u0014XACV\u0003\u0014MF2\u0006ZF\f",
         "`(A\u0019\f\u0000\u0015\bJ\u0016\u001dOt\u0006A\u001d\u0019\u0015\u0000",
         "5[P\u001d\u0015\u00155[GA\u0019\u001a/\u0010G_\u0019\u000f(a\u0013\u0006O",
         "ij\u0001\u0001UVbe\u0010N=Vlj\u0003",
         "ktj\u000f*k`{{@Miup{\u000bv",
         "gx\u0015-yaiqR%~z$p\u001fd];p[s\u0017 \\]RL&TBd(\u0002)_IE)y\u0019h[I*U$_=r(K'ti3p\u007f\b]Jb~y1@<BsH1jhoH\u000f('DHjl&xT9|trDM?~Z\u0003UcGh\u007f\u0003^7`ss,fG[Um+U",
         "`O0\u0012\u0011ynFw\u001a\u0016b#G:[9F>\u001b\\9\u0010t_\u0012P:Huc}g\u0017\u0016%x\u0013j3/uAF|-\u001cz8BUI\u0002XcFz\u0007LBNE|\rM FEf\u001b\u0016}EgP-\u0016c5\u001fo\u00182#na)/M&|y)5;f5kq>*eU^s<\u001d\":F&) ",
         "a\u0006\niws#[\u001e5\r)r\u001a4lh\u001c\u0006ZG<f65g<4q4.Z\u0018lr\r1I\u0003:7\n\u0017w\u0010\u00060'\u001cd\u00020v'1\n\u0012\nMtck:\u0012s\u0017\u001b_=\u0006|\u000ee\\GnV\u0000\u001ek)\u001dR\u001c5J\"'G\u001e\u000eVB\u0016d+\u000f[$\u0006V)\u000ex0\u0010=\u0006\u0001G)W1r3HA,i1!X{k3! \f\u00003p306F(n*7I\u0006hcp^",
         "2\tT\u0017\u007fW(SDfjP0\u0015G!z9mSK\u0016v\u0000&W\u0013\u0005\u0014_5\u0016[\rzEo\u0006*",
         "}9\u0015,D6'!\u001e9!>/=\u001c&M\f{pGz\u0019[r1\r.\u001dk,!\u0002y!",
         "JN\u001d\fa8\u001aH\u0006\u0018\u0005>JDcP|7HH\u001aQ;fZ(Z\u0010e9FQ[W4+&",
         "@qgQh1Ab`\u0004S2\u001coy\n?\u0000H.\"\\hWAch\u0002og\u001fsgUSg\u0001bvQc9\u0011m!m",
         "VqpGkyL+`6jpWtc_fIYts[\u0000.\u000bq~T9e\u000f)m6",
         "z5^g:_8hJ;@\u0005i)U\u00072\u0004|us\u0014?\u000fyc\u00143\u0006^}x\u007f\b>\u0019ybfa{P=G` \u0004\u001e\t=\u0010\u0006?)\baV\u0018\n\"t\u007fP4!05cl;!\u0019u\\sb%\u001bzhm=\u0005\\*ZL>\":)jQ5y\u0003\u001cHw\u0003~Z\t=~h?'$[SY|^({\u0015\"$\u001d:k/d?\u0003#lP$\u007f\u000ey\u0005",
         "v\u0007!86\u0018tLguLC&J>b qw\rb:t&vI=c%Y6\t09L\u0018)U4at\u001crS,\u0005",
         "V5WK*'\u0016uZ\u0011C&\u0002.I@\u00046kp^Ds%\u0005)[B%XV5WK*'\u0016uZ\u0011C",
         "p\\R,`&1\tYp\u000e\u0013\u000fHa\u001ao*$S\r\u00113x5po\u000f1\u0018\u0012WT0kyvpW9\u007fy\u0012p\n+G\u001a:n`vq\u0018\u0002}Y s%\t\u000eZw@,\u0005W\u007f1B;\u0012_m\u0017V:\u0014`\u0001\u0001J$\u000b\u000fR1|/wsW\u0016^\u0007%\ta\u0010N*\u0001w@rN1+|pK5:0\u000bH,u1p\\0w0,5\nK/s>%0",
         "vhT\u007f:/,p_j_'$l]u3\u0015p!\u0006(nBy`L}cr'pC*_",
         "5.\u000e)\u001c+>m\np-73n\u000emV ^,]zSw%t\u001ehCMb.\u000ei\u00176:m\u001cy-",
         ">ss\u0006Xp~3~\\1advu\tMsn`\u0010\t\rejmj[]qb\f-\u001fRijsm__3\u0003",
         "*\u001eG\u0003)LhCS_S\u00169\u0002qL*\u0016gug_\rN/US\u0006<,)C{v8\u000b(IqT4<JUIF/\u0014/\u0016Q\u0007+\u0001VD\u000eW\n\u0019O\u007fS\\\u0019\u0002ULvV8H+\u0016\u000fs=C{D\n\r1J|OZ\u0006,5xHkEk\u001dNdHf\"2_`qZ0Og@u=oMxP\fF7\u000ej@6\u0000,\u0010sGI@l\u001d).",
         "e.tZP\u000ba) D>Qa)+RRc5dw\f\u000e43-\"X[Yi5)M>",
         "i\u0002\nrd`2^\u0000;\t#j\u0005\u0013fN3\u0003Q\u001ezfa3\u000f\u000eu1]i\u0002\nrd`2^\u0000;\t",
         "\u0012-@\u001d\u000bqRmMGboT\u001fF\u0003\u001e\u007f/k\u0018\u001a\u0012l\u0016 \u001cB\u0001\u000e",
         "q\fT\u0000E\"hSG\r/~6FV'hI^5{\u0014TT$U\u0011\bE$a7j\b\u0013BzPR\u0019oRCTA\u000bexe\u000bQ6nrt3t1tDbQl/LRC\u000ejZmJW\u0001l\u0004lDB\nd,kk%\nu\u0000sRf\u0006eZ\u007f!H3R\u0015lPp\u0001eZR&H;uk\u001fkk\u0005\u0017[A{dR+W\u0011vdPP\u000fRdtj\u0017UBe \u0011O\u0016Pu\u001a",
         "IsQ\u0000\u0012P\t3\\Z{Q\u001dhO\u000b<At0\f\u000b\u0005\u0015\u000fhO\u0019\u0015/IsQ\u0000\u0012P\t3\\Z{",
         "\u001b]\u0011zO1\u001a\u001a@h/'OX/}K5O$K~Fx_J\u0012{@.\"",
         "3\u001d0\u0002G<q@$^=f \u0001\u0013\rfYT\u0011-``NP`\u0004\u0007\u0006`5\u001dx\u0003r9Uj\u0018\r\u0002fWc\u001fzvl~d{ub:4d|@dr5u\u001b\u0007\\em\u00109L~HeG\u0003bfE=@\u0011lA[gT{PcS7]'qpmCV~\u0005\u0007Lj}\u0002bphj]\u001e<\u0001=aS{GY~sCA\u0001B`jD>A\u0002m0-",
         "wZ\u0003C\u001c7|\u0019\u0007\u001a-+q\u001a\u0003\u0007V<V\u0015\u0012\u0010VQ Z\u0003\u0003\u0017*x\u0019\u0011\u0013-m\"\t\u0010GV5a\u001b\u0000}"
      };
      q = var4;
      String[] var5 = new String[42];
      var5[1] = "java/lang/Boolean";
      var5[5] = "java/lang/Long";
      var5[6] = "java/lang/Integer";
      var5[12] = "java/lang/Float";
      r = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Direction";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "facing";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Precise";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Prefix";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "%s, %s";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return " (%s)";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "+Z";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "-X +Z";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "-X";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "-X -Z";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "-Z";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "+X -Z";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "+X";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "+X +Z";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Waiting...";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "South";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "SouthWest";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "West";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "NorthWest";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "North";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "NorthEast";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return "East";
   }

   // $VF: synthetic method
   private static String recoveredText$23() {
      return "SouthEast";
   }

   // $VF: synthetic method
   private static String recoveredText$24() {
      return "Invalid index.";
   }

   // $VF: synthetic method
   private static String recoveredText$25() {
      return "%.1f, %.1f";
   }
}
