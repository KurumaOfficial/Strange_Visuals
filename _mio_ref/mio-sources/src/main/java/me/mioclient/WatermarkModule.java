package me.mioclient;

import java.time.LocalDate;
import java.time.Month;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public class WatermarkModule extends MioType1768 {
   private static boolean m$$XMhFIyEvLExqltgXlWUcHRt6KPlTeZNS8vrSlcfp21Ml4X5MOL8nTdtXVZcgixSKAqZjN9xHT6PToS2EI2BhUGs8OmbXo2XSP;
   public final MioType0042 m$$fQoBlk1VyTVhysaKppCw9OUdq8LzQZFXyDAbCQor50RgbjP4LQ5o4lEqg7NidJOW5jSWoxcoC8nrLWEsGYAWUutYASdqLbPew;
   private final MioType0042 m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM;
   private static int protectionSeed;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final Object[] q;
   private static final String[] r;

   public WatermarkModule() {
      super(recoveredText$0());
      String var10004 = recoveredText$1();
      boolean var2 = true;
      MioType1316 var4 = new MioType1316(var10004, var2);
      WatermarkModule var3 = this;
      this.m$$fQoBlk1VyTVhysaKppCw9OUdq8LzQZFXyDAbCQor50RgbjP4LQ5o4lEqg7NidJOW5jSWoxcoC8nrLWEsGYAWUutYASdqLbPew = var3.add(var4);
      MioType0231 var6 = new MioType0231(recoveredText$2(), recoveredText$3());
      WatermarkModule var5 = this;
      this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM = var5.add(var6);
      MioType1532 var1 = new MioType1532(this::m$$ZPHVWifJfd6tJbDKjtoDkmmNN2QYND8KnGypPRvhtDRGKm9evVYW0eYTa55t9HSKHWTEn8wDWrS8BDf8OX475b1xhpt1CbYee, ((java.util.function.Supplier<java.lang.Boolean>) (() -> {
         boolean var0 = true;
         return var0;
      })));
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(new MioType0983(this, var1));
      this.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.TOP_LEFT);
      boolean var8 = true;
      WatermarkModule var7 = this;
      var7.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8);
   }

   private Text m$$ZPHVWifJfd6tJbDKjtoDkmmNN2QYND8KnGypPRvhtDRGKm9evVYW0eYTa55t9HSKHWTEn8wDWrS8BDf8OX475b1xhpt1CbYee() {
      if (m$$XMhFIyEvLExqltgXlWUcHRt6KPlTeZNS8vrSlcfp21Ml4X5MOL8nTdtXVZcgixSKAqZjN9xHT6PToS2EI2BhUGs8OmbXo2XSP) {
         String var2 = recoveredText$4();
         return Text.literal(var2);
      }

      int var4 = 815283962;
      WatermarkModule var3 = this;
      String var5 = var3.m$$wFKPevNNgnBxoPSZxD7sfwvdn7UCrTEhGJIsrm0Mhkl67GvRikqAmGt6Nx54lm1ak3dUBIopsb3hzsrsreGp9UdlfxwH4Btvp(var4);
      MutableText var1 = Text.literal(var5);
      MioType0042 var6 = this.m$$fQoBlk1VyTVhysaKppCw9OUdq8LzQZFXyDAbCQor50RgbjP4LQ5o4lEqg7NidJOW5jSWoxcoC8nrLWEsGYAWUutYASdqLbPew;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         Formatting var9 = Formatting.WHITE;
         MutableText var8 = var1;
         var8.formatted(var9);
      }

      MioType0042 var10 = this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM;
      String var11 = (String)var10.getValue();
      String var12 = var11.trim();
      MutableText var10000 = Text.literal(var12);
      MutableText var14 = var1;
      MutableText var13 = var10000;
      return var13.append((Text)var14);
   }

   public String m$$JGgp2aHPH3QZ9CYQFzwui8AsJ4GQLBUE3Qy96jhfaNxrghnUQRHa7ZJ6FOhhIKmfpIIR9uqnOUJBTlvZj8PkNJlE1ClGKCpoD(int var1) {
      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioContract1416.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt()
         )
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
   }

   private String m$$wFKPevNNgnBxoPSZxD7sfwvdn7UCrTEhGJIsrm0Mhkl67GvRikqAmGt6Nx54lm1ak3dUBIopsb3hzsrsreGp9UdlfxwH4Btvp(int var1) {
      MioType0956 var10000 = MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg;
      int var3 = ((1473069389 + (protectionSeed - var1) >>> 6 | 1473069389 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var5 = Integer.reverseBytes(var3) ^ protectionSeed;
      MioType0956 var4 = var10000;
      int var2 = var4.m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(var5);
      return var2 != ((-1731573509 ^ var1 >>> 4) - -1951155440 ^ protectionSeed & var1)
            && var2 != ((490303507 + var1 >>> 15 | 490303507 + var1 << 17) ^ var1 >>> 4) - protectionSeed
         ? new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioContract1416.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt()
            )
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7())
         : new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioContract1416.m$$yTCyFijNItis1kNXmOnUHSMS7bu8ALOOdFljZSMtAeRcSJfDbFvXv53kYNNwVcFv8x0N9zNTnKX4JuzmZNtk9vEsBTLL19nBt()
            )
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6());
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void g() {
      q[0] = "/[N\u00037j!R\t\u000b0qlSDJ1AtpR\u0018\u000el\r\f0\t\u0015P8S\u0003!-S&\\:^\u001b= x5]\u000fQzn'\u000f5h8W(7\u001aN\fO/[\u001aN\fDW\n:2s\f\";fa\u000ez\u000f\u000f$R\u0004w\fW.48K\n\n\fJ\u000eD\"8*m\u000fYU4\u001aQ{M3\u001b\b";
      q[1] = "#^\u0014\b>3(Q\u0005GC+;V\f\u000e";
      q[2] = "\bEaJR#\u0006L&BU8KMk\u0003c\u001e5\u0016\"\u0017M=0T\u0001lN\u0005\u0010o\u001e\u0010\u000f*\u0004E$]z\r\fY|Ry\u0006Rf\u0006mp-=G\u000ba\u000f\u0001WX'\u0015T#\u0011XvVK=)R\u0005Nq<\bO\fqy\u0016T\u0011\u001a\u0015y\"'g#wt&/b7]J\u0005\\X7AW \u000e\u0010<d|";
      q[3] = int.class;
      r[3] = "java/lang/Integer";
      q[4] = "T7\bs\u0000m_8\u0019<goJ3\u0019w\\";
      q[5] = "-J /X\u001e&E1`4\u001d(G3/\u0018";
      q[6] = boolean.class;
      r[6] = "java/lang/Boolean";
      q[7] = "=H?f\u00060=H(:\n?'\u0003($\n* r~z^i";
      q[8] = "x\u0004\u0003 V\bx\u0004\u0014|Z\u0007bO\u0014bZ\u0012e>F<\u000f";
      q[9] = "R\u001f\n\r8kR\u001f\u001dQ4dHT\u001dO4qO%L\u0016c3";
      q[10] = "\u0013\\\u00176d\u000e\u001dUP>c\u0015PT\u001d\u007f5'\bk]:H\n+x\u0001\bB\u0015\u0015im,l\u000b2\u000eV6}V4\u007fo4GP\baH/4SM\bt(`$\u0015{h+4U\u001br\u00011|*\u001c\u007fh5e\u0013OML:L\u00150Vk\rz\r\tVi7oR9mC\u001a\u007f6\u001cZQ\u001aw\u0002*\u007fw\u0003]";
      q[11] = "\u001a:G\u00105z\u00143\u0000\u00182aY2MYlB9\u0005\u001d'ot25P\no,Em\u0001\u0016\u0010o\u001d/=3\nzD\u001a!:\u0014e\u00058\u001a3/|\u000e\u0012%\u001e5X-/\u0002\b\u0006{O7Y\u000eh}33[,=@\u0003\u000b/I\u001d~8<\r\r\u001a'-\f18\u0004E>\u0007P;\u0015^8g_\u001a-m\u001a0\u000e48";
      q[12] = ";\u001e\u001f\u0006!\r0\u0011\u000eI@\u0003;\u001a\n\u0013";
      q[13] = "q\u007fm:)_\u007fv*2.D2wgs\u0001`/+\u0001\u0011(RN\"\r\u0012pSrM:?.\u0003i#7\u001b\u0017SPv!\u0005$\\)r\ba:~rv'/td_u!%u\u0006Wu;3.[TW\r\u0005.E$/20\n\u0005\u007fQt\u0007u\u0000mIt\u001d\u0003@$[,\u0016\u0012CDn.\u0014%\u0004+v{\u0001\u0018";
      q[14] = "`)#jw7n dbp,#!)#l\u000ew <\u007fJ\u001dz+9i-:Cz=rF\u0001{=9h_h>t}MY)A:I7)\u000fz\rHko\u0011O\u00064ui=d\u0014uiU2d=5VJk`?:bT4@xjPu7g\u001ei`h<<'\\BN\n;~I7Gaz\u0003dQj";
      q[15] = void.class;
      r[15] = "java/lang/Void";
      q[16] = "2\u001b^wTa1\u0017M86z;\u001bDR\u001ba=";
      q[17] = "\u0001\u001c\u001f\u0006Vg\u0002\u0010\fI5|\u0005\t\u0001";
      q[18] = "4\u000e&\u0018A\u0014:\u0007a\u0010F\u000fw\u0006,Qm8..m\u0019cM\u0016\u0006MFD<6\u000fY\u0013fCo,l\u001eQ*+\\\u007f\u0001\u001d\u0015;\u0018`#a>\u0017\rn2j4\u001b\\}\u001fj4\u0001/o\u001fI(*\n\\2i,\u001c\u001caMe2\b\tc4bLk\f`#\u001e\"-;B\u0019O\u001dm>?8d\u001e\rRM8i";
      q[19] = long.class;
      r[19] = "java/lang/Long";
      q[20] = "Fyh\b!\u001a\u001f!l\u0002\u001f\u0006\u0016=i_s4A~7\t%cF=s\tu[\u001c-bX\u001f^C 9\u0006f\u0007\u001b$38";
      q[21] = "C0\u0006<^3B4\u0011};r\u0011.\u0003)|bxv\u0005-\nn\u001b0@)Z\fC0\u0006<^3B4\u0011};";
      q[22] = "0Y\"zMmoOq\"0>m^K\"K%jP!\"T'12tfB<cXty@g\u0001";
      q[23] = "<1O\u001btC=5XZ\u0011\u0016`,S\u000ex\u001aY\"S\u001e||;0^Rs\u001f}uZ\u0002\u0011";
      q[24] = "GFBNC2D\u001eAM;<@\u0006\u007f\u0012]/MzQJK>I\b\u0004\u001cC(-";
      q[25] = "5y\u0015\u0005/\u0018ja\u000bCR\u001efy\b\u001c>,7>TDj{2:\u000e\u0016/Frg\u000fFRF3dXE+\u001fk`R{";
      q[26] = "O{G\u000f9\u0000\u0017t\u0013]R\u0003R(V\u001d5\u001a2\\i\u001e\u0010>\u0004Yj2h['^S\u0005\f\u0017'hS-\r\t\u0014hp.,Z\u0012NM%\u00186\u0005d\u0017=*\r\u0011JC\b.\u0018<dI\u0015o\u001c8x\u0011W/\\\u0002\\\u00163*+\u0006\u007f\u0016#\u0016\u001d\u0014xI\u0001<,:mqV\u00177C;A\u0017?\b\u000fI~ln\u001d\u00175N\u000f(X\u0013e,\u00057\u001b\u0005jH\r+\u0004\u001d\u0004";
      q[27] = "3\u001f\u0005R1Ag\\\u0002\fOw\u001c\u001e8>.N7\u0005T5r\u001c&&6+p|\u0001\u0001\r\u0014*\u001de&\u000e\u001d>\u001d\u0001&S\u000f\u0006~)89R0|\u0011+\u0000\u00042A\u001aX\u0003S\u0001H\u0016\u0001&\u0015\u0003_\u0001\t43\u0017^\u00076X%\u000b@\u0018Y\u000b\u0015=Kd%\u000e2\u001fc6_84\u000fN\u0012!\u0019V\u000fU8*)o#\\dY\u0007\u0000=\u0014i\u001biUrH<\u001f\t\u0001sZ3f";
      q[28] = "m\f$K\u0006F:I 0\u0005\u0004/BB{\u0011fbQXq\u001cIx\n}v0MDUCp;mX\ftMPaGtY\\.LaaEu\u001caniuk\"FOYPN0V>\b}a&n|mu~\u001e\u0018s\u000bX\u0001\u0012n_U]`\\j~A{b&T`\u0002`}\u001bb_wZ\tQNIO\u001e\t_NnN#I\u0002O>3";
      q[29] = "\"\u001cr\n\u0000\u0014bAsZ}UaBqgD\u0016}NiZ\u0004K|\u001e\u0014";
      q[30] = "`\tV;h\rcQU8\u0010\u0003gIbia+dpIfl\f\n\u000f\u0013mt\u0015j[\u0012\u007f{l";
      q[31] = "\u0019aaX\fh\u0018 y\u0002bc\u000fw\u007fG\u0005TR\u000bG@9}Q?>k!HbgGP.lQfLcZDL\t\\w[D\u0019?Y]=Yy&zx]fSdmH;j}2Dw\f{\u001c!}Y\u0018>\u001e#R\\^c`5j\u0007>jz%Sw)6\u001aaY\u0006\rVe0^\u0005.^b\u0004C9X;N?zY\f:\\0\u0003\u0003_kG\"cW^yH[";
      q[32] = "8 Z\u0007\r0;xY\u0004u75c\"VI)idCU\u0011*j\u001c";
      q[33] = "@-ZWw\u007f\u001fpDFHwSl^r\u000bJ\u0012>gz't50Fd\u0013@\u000f\f\u001eG&m\u0001,G\u0003\u0015Y\u0005\u001cl\\\u0007P>;[YpW\u001f#E\u0002w]\u0001\u001a@_1[\u001a\u000f]\u0002\u000ebB|EYq{\u001c{Ma\u0002S\u00188ZVsr\r;[G2\u007f08\u0010a$v\u00110^|tX\u0003>Y<r/\u0012$X\\&.\u0000+!\u0005wt\u0012=\u001cE*uB@";
      q[34] = "\u0001Z\"Tfs\u0001E \u000f\u0004vS]\u000eV`dS!`G:`U\u0010o@4h>";
      q[35] = "v(Mf5\u0001/pIl\u000b\u001d&lL1g/r(\u001ck1xulQ(v\u001b*tOn\u000bEsq\u001chr\u001c+u\u0016V";
      q[36] = "\u001e\u001ctX;\u001fK^}GD\u0000HZiG?\u0017oUxP?z\u001f\u0019iY=\u001aK\u0018{VD@\u0018I`D$\u0014\u0019[o=";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Watermark";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "VersionColor";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Text";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Mio";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "moneymod+4";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "v\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return " v\u0001+";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return " v\u0001";
   }

   static {
      boolean var10000;
      label13: {
         m$$XMhFIyEvLExqltgXlWUcHRt6KPlTeZNS8vrSlcfp21Ml4X5MOL8nTdtXVZcgixSKAqZjN9xHT6PToS2EI2BhUGs8OmbXo2XSP = false;
         protectionSeed = 1561530683;
         String[] var24 = new String[]{
            "\u000fp(&\u008d`\u00ec\u00be\u00bb",
            "S3O\u00f5",
            "\u0005\u00f7\u000e\u0019\u001b\u0087ZT\u00e2V",
            "\u00a9\u0097\u00be",
            "\u00f7\u0088X\u00ac",
            "\u00cf3\u0017\u00dc\u00b7\u00e9\u00dc\u00fcW\u00d8\u0007\u0088",
            "\u00fb\u0081",
            "Y\u00d0\u000e"
         };
         g = var24;
         String[] var25 = new String[8];
         h = var25;
         long[] var26 = new long[]{
            -5150548607864823919L,
            -6035145243199252332L,
            7531081291335313288L,
            -6127124177066312154L,
            -5137057864979045811L,
            3847340693582358732L,
            8508263592895839973L,
            5297974950223317895L,
            -1806640934097988555L,
            -4160606718895461393L,
            5762500725680090408L,
            2118526174418616429L,
            7967848197001920804L,
            366465784492411173L,
            -2702779267713628081L,
            1590438438958185800L,
            -6061515104057042291L,
            2642194643859169770L,
            8000428511083183483L,
            -7511186468192291278L,
            6663087611639358117L
         };
         m = var26;
         Integer[] var27 = new Integer[21];
         n = var27;
         Object[] var28 = new Object[]{
            "/[N\u00037j!R\t\u000b0qlSDJ1AtpR\u0018\u000el\r\f0\t\u0015P8S\u0003!-S&\\:^\u001b= x5]\u000fQzn'\u000f5h8W(7\u001aN\fO/[\u001aN\fDW\n:2s\f\";fa\u000ez\u000f\u000f$R\u0004w\fW.48K\n\n\fJ\u000eD\"8*m\u000fYU4\u001aQ{M3\u001b\b",
            "#^\u0014\b>3(Q\u0005GC+;V\f\u000e",
            "\bEaJR#\u0006L&BU8KMk\u0003c\u001e5\u0016\"\u0017M=0T\u0001lN\u0005\u0010o\u001e\u0010\u000f*\u0004E$]z\r\fY|Ry\u0006Rf\u0006mp-=G\u000ba\u000f\u0001WX'\u0015T#\u0011XvVK=)R\u0005Nq<\bO\fqy\u0016T\u0011\u001a\u0015y\"'g#wt&/b7]J\u0005\\X7AW \u000e\u0010<d|",
            int.class,
            "T7\bs\u0000m_8\u0019<goJ3\u0019w\\",
            "-J /X\u001e&E1`4\u001d(G3/\u0018",
            boolean.class,
            "=H?f\u00060=H(:\n?'\u0003($\n* r~z^i",
            "x\u0004\u0003 V\bx\u0004\u0014|Z\u0007bO\u0014bZ\u0012e>F<\u000f",
            "R\u001f\n\r8kR\u001f\u001dQ4dHT\u001dO4qO%L\u0016c3",
            "\u0013\\\u00176d\u000e\u001dUP>c\u0015PT\u001d\u007f5'\bk]:H\n+x\u0001\bB\u0015\u0015im,l\u000b2\u000eV6}V4\u007fo4GP\baH/4SM\bt(`$\u0015{h+4U\u001br\u00011|*\u001c\u007fh5e\u0013OML:L\u00150Vk\rz\r\tVi7oR9mC\u001a\u007f6\u001cZQ\u001aw\u0002*\u007fw\u0003]",
            "\u001a:G\u00105z\u00143\u0000\u00182aY2MYlB9\u0005\u001d'ot25P\no,Em\u0001\u0016\u0010o\u001d/=3\nzD\u001a!:\u0014e\u00058\u001a3/|\u000e\u0012%\u001e5X-/\u0002\b\u0006{O7Y\u000eh}33[,=@\u0003\u000b/I\u001d~8<\r\r\u001a'-\f18\u0004E>\u0007P;\u0015^8g_\u001a-m\u001a0\u000e48",
            ";\u001e\u001f\u0006!\r0\u0011\u000eI@\u0003;\u001a\n\u0013",
            "q\u007fm:)_\u007fv*2.D2wgs\u0001`/+\u0001\u0011(RN\"\r\u0012pSrM:?.\u0003i#7\u001b\u0017SPv!\u0005$\\)r\ba:~rv'/td_u!%u\u0006Wu;3.[TW\r\u0005.E$/20\n\u0005\u007fQt\u0007u\u0000mIt\u001d\u0003@$[,\u0016\u0012CDn.\u0014%\u0004+v{\u0001\u0018",
            "`)#jw7n dbp,#!)#l\u000ew <\u007fJ\u001dz+9i-:Cz=rF\u0001{=9h_h>t}MY)A:I7)\u000fz\rHko\u0011O\u00064ui=d\u0014uiU2d=5VJk`?:bT4@xjPu7g\u001ei`h<<'\\BN\n;~I7Gaz\u0003dQj",
            void.class,
            "2\u001b^wTa1\u0017M86z;\u001bDR\u001ba=",
            "\u0001\u001c\u001f\u0006Vg\u0002\u0010\fI5|\u0005\t\u0001",
            "4\u000e&\u0018A\u0014:\u0007a\u0010F\u000fw\u0006,Qm8..m\u0019cM\u0016\u0006MFD<6\u000fY\u0013fCo,l\u001eQ*+\\\u007f\u0001\u001d\u0015;\u0018`#a>\u0017\rn2j4\u001b\\}\u001fj4\u0001/o\u001fI(*\n\\2i,\u001c\u001caMe2\b\tc4bLk\f`#\u001e\"-;B\u0019O\u001dm>?8d\u001e\rRM8i",
            long.class,
            "Fyh\b!\u001a\u001f!l\u0002\u001f\u0006\u0016=i_s4A~7\t%cF=s\tu[\u001c-bX\u001f^C 9\u0006f\u0007\u001b$38",
            "C0\u0006<^3B4\u0011};r\u0011.\u0003)|bxv\u0005-\nn\u001b0@)Z\fC0\u0006<^3B4\u0011};",
            "0Y\"zMmoOq\"0>m^K\"K%jP!\"T'12tfB<cXty@g\u0001",
            "<1O\u001btC=5XZ\u0011\u0016`,S\u000ex\u001aY\"S\u001e||;0^Rs\u001f}uZ\u0002\u0011",
            "GFBNC2D\u001eAM;<@\u0006\u007f\u0012]/MzQJK>I\b\u0004\u001cC(-",
            "5y\u0015\u0005/\u0018ja\u000bCR\u001efy\b\u001c>,7>TDj{2:\u000e\u0016/Frg\u000fFRF3dXE+\u001fk`R{",
            "O{G\u000f9\u0000\u0017t\u0013]R\u0003R(V\u001d5\u001a2\\i\u001e\u0010>\u0004Yj2h['^S\u0005\f\u0017'hS-\r\t\u0014hp.,Z\u0012NM%\u00186\u0005d\u0017=*\r\u0011JC\b.\u0018<dI\u0015o\u001c8x\u0011W/\\\u0002\\\u00163*+\u0006\u007f\u0016#\u0016\u001d\u0014xI\u0001<,:mqV\u00177C;A\u0017?\b\u000fI~ln\u001d\u00175N\u000f(X\u0013e,\u00057\u001b\u0005jH\r+\u0004\u001d\u0004",
            "3\u001f\u0005R1Ag\\\u0002\fOw\u001c\u001e8>.N7\u0005T5r\u001c&&6+p|\u0001\u0001\r\u0014*\u001de&\u000e\u001d>\u001d\u0001&S\u000f\u0006~)89R0|\u0011+\u0000\u00042A\u001aX\u0003S\u0001H\u0016\u0001&\u0015\u0003_\u0001\t43\u0017^\u00076X%\u000b@\u0018Y\u000b\u0015=Kd%\u000e2\u001fc6_84\u000fN\u0012!\u0019V\u000fU8*)o#\\dY\u0007\u0000=\u0014i\u001biUrH<\u001f\t\u0001sZ3f",
            "m\f$K\u0006F:I 0\u0005\u0004/BB{\u0011fbQXq\u001cIx\n}v0MDUCp;mX\ftMPaGtY\\.LaaEu\u001caniuk\"FOYPN0V>\b}a&n|mu~\u001e\u0018s\u000bX\u0001\u0012n_U]`\\j~A{b&T`\u0002`}\u001bb_wZ\tQNIO\u001e\t_NnN#I\u0002O>3",
            "\"\u001cr\n\u0000\u0014bAsZ}UaBqgD\u0016}NiZ\u0004K|\u001e\u0014",
            "`\tV;h\rcQU8\u0010\u0003gIbia+dpIfl\f\n\u000f\u0013mt\u0015j[\u0012\u007f{l",
            "\u0019aaX\fh\u0018 y\u0002bc\u000fw\u007fG\u0005TR\u000bG@9}Q?>k!HbgGP.lQfLcZDL\t\\w[D\u0019?Y]=Yy&zx]fSdmH;j}2Dw\f{\u001c!}Y\u0018>\u001e#R\\^c`5j\u0007>jz%Sw)6\u001aaY\u0006\rVe0^\u0005.^b\u0004C9X;N?zY\f:\\0\u0003\u0003_kG\"cW^yH[",
            "8 Z\u0007\r0;xY\u0004u75c\"VI)idCU\u0011*j\u001c",
            "@-ZWw\u007f\u001fpDFHwSl^r\u000bJ\u0012>gz't50Fd\u0013@\u000f\f\u001eG&m\u0001,G\u0003\u0015Y\u0005\u001cl\\\u0007P>;[YpW\u001f#E\u0002w]\u0001\u001a@_1[\u001a\u000f]\u0002\u000ebB|EYq{\u001c{Ma\u0002S\u00188ZVsr\r;[G2\u007f08\u0010a$v\u00110^|tX\u0003>Y<r/\u0012$X\\&.\u0000+!\u0005wt\u0012=\u001cE*uB@",
            "\u0001Z\"Tfs\u0001E \u000f\u0004vS]\u000eV`dS!`G:`U\u0010o@4h>",
            "v(Mf5\u0001/pIl\u000b\u001d&lL1g/r(\u001ck1xulQ(v\u001b*tOn\u000bEsq\u001chr\u001c+u\u0016V",
            "\u001e\u001ctX;\u001fK^}GD\u0000HZiG?\u0017oUxP?z\u001f\u0019iY=\u001aK\u0018{VD@\u0018I`D$\u0014\u0019[o="
         };
         q = var28;
         String[] var29 = new String[37];
         var29[3] = "java/lang/Integer";
         var29[6] = "java/lang/Boolean";
         var29[15] = "java/lang/Void";
         var29[19] = "java/lang/Long";
         r = var29;
         LocalDate var19 = LocalDate.now();
         LocalDate var22 = var19;
         if (var22.getMonth() == Month.APRIL) {
            LocalDate var23 = var19;
            if (var23.getDayOfMonth() == 1) {
               var10000 = true;
               break label13;
            }
         }

         var10000 = false;
      }

      m$$XMhFIyEvLExqltgXlWUcHRt6KPlTeZNS8vrSlcfp21Ml4X5MOL8nTdtXVZcgixSKAqZjN9xHT6PToS2EI2BhUGs8OmbXo2XSP = var10000;
   }
}
