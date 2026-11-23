package me.mioclient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Keyboard;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;

public class CoordLoggerModule extends Module {
   private static final DateTimeFormatter m$$oPEyeHO6b3ufFx4RxUzWcZpwbXCRuhL3M3Qk5rbCitgz7DagW35lmEkul37MakgzpaP3ruIHN72n1nvr3PggnMWASJQYzxaBU = DateTimeFormatter.ofPattern(
      "HH:mm dd-MM-yyyy"
   );
   private MioType0042 m$$2ivGgzfudKIcqmZq0lUceDPVdwJAlXTMp7payip2tSqidTjRmyx3JnyMEycU2bZtelHXEBY5sa5WbqGSXHleIQhucCmpYa10y;
   private MioType0042 m$$cJpD10dFH34rKB76qlQN9LsgmkdXwS3BQJA3iyBfAnwU5OQalMjVDtRKvDeg5YEigB96fjgk4Gqi1vzj9XIbqo9MmamWS7z3d;
   private MioType0042 m$$P2TjFvrN0R09l0svGEhlgMIOHkW3SM03M7fs2CVrOZd4G3f81KqTkgenvQ7PER8idLsPmHiKkkKdaeM6aAAd8K9C7uiumJRNv;
   private volatile String text;
   private static int protectionSeed = 661598472;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public CoordLoggerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      CoordLoggerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      String var10001 = recoveredText$2();
      Object[] var10002 = new Object[4];
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var3 = ((Entity)var2).getBlockX();
      var10002[0] = var3;
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var5 = ((Entity)var4).getBlockY();
      var10002[1] = var5;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var7 = ((Entity)var6).getBlockZ();
      var10002[2] = var7;
      int var8 = 839718121;
      MioEnum1200 var9 = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var8);
      var10002[3] = var9.m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj();
      Object[] var11 = var10002;
      String var10 = var10001;
      this.text = var10.formatted(var11);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DeathMessageS2CPacket) {
         MioType0042 var3 = this.m$$cJpD10dFH34rKB76qlQN9LsgmkdXwS3BQJA3iyBfAnwU5OQalMjVDtRKvDeg5YEigB96fjgk4Gqi1vzj9XIbqo9MmamWS7z3d;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            String var10001 = recoveredText$3();
            int var7 = 1326925749;
            String var6 = var10001;
            CoordLoggerModule var5 = this;
            var5.m$$89Bcka98T779GgCbE5reTrPhIoKswb465VbaYLnwJcrP41ieF2Z2ei7agQsPCznTESgwqEouLkxCrr8pGatlToS27CgX2iHh4(var6, var7);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null) {
         MioType0042 var2 = this.m$$2ivGgzfudKIcqmZq0lUceDPVdwJAlXTMp7payip2tSqidTjRmyx3JnyMEycU2bZtelHXEBY5sa5WbqGSXHleIQhucCmpYa10y;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            String var10001 = recoveredText$4();
            int var6 = 1326925749;
            String var5 = var10001;
            CoordLoggerModule var4 = this;
            var4.m$$89Bcka98T779GgCbE5reTrPhIoKswb465VbaYLnwJcrP41ieF2Z2ei7agQsPCznTESgwqEouLkxCrr8pGatlToS27CgX2iHh4(var5, var6);
            return;
         }
      }
   }

   private void m$$89Bcka98T779GgCbE5reTrPhIoKswb465VbaYLnwJcrP41ieF2Z2ei7agQsPCznTESgwqEouLkxCrr8pGatlToS27CgX2iHh4(String var1, int var2) {
      if (this.text != null) {
         String var3 = recoveredText$5();
         StringBuilder var4 = new StringBuilder();
         String var8 = this.text;
         StringBuilder var7 = var4;
         StringBuilder var10000 = var7.append(var8);
         String var10 = var3;
         StringBuilder var9 = var10000;
         var10000 = var9.append(var10);
         String var12 = var1;
         StringBuilder var11 = var10000;
         var11.append(var12);
         Keyboard var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard;
         StringBuilder var13 = var4;
         String var15 = var13.toString();
         Keyboard var14 = var29;
         var14.setClipboard(var15);
         MioType0042 var16 = this.m$$P2TjFvrN0R09l0svGEhlgMIOHkW3SM03M7fs2CVrOZd4G3f81KqTkgenvQ7PER8idLsPmHiKkkKdaeM6aAAd8K9C7uiumJRNv;
         Boolean var17 = (Boolean)var16.getValue();
         if (var17) {
            LocalDateTime var5 = LocalDateTime.now();
            DateTimeFormatter var19 = m$$oPEyeHO6b3ufFx4RxUzWcZpwbXCRuhL3M3Qk5rbCitgz7DagW35lmEkul37MakgzpaP3ruIHN72n1nvr3PggnMWASJQYzxaBU;
            LocalDateTime var18 = var5;
            String var6 = var18.format(var19);
            String var21 = var3;
            StringBuilder var20 = var4;
            var10000 = var20.append(var21);
            String var23 = var6;
            StringBuilder var22 = var10000;
            var22.append(var23);
            StringBuilder var24 = var4;
            String var10001 = var24.toString();
            int var27 = (-16235818 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1648573408;
            String var26 = var10001;
            CoordLoggerModule var25 = this;
            var25.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var26, var27);
         }
      }
   }

   private void m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(String var1, int var2) {
      Path var10000 = MioType0151.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3;
      String var8 = recoveredText$6();
      Path var7 = var10000;
      Path var3 = var7.resolve(var8);

      try {
         LinkOption[] var10 = new LinkOption[0];
         Path var9 = var3;
         Stream var29;
         if (Files.exists(var9, var10)) {
            Path var11 = var3;
            var29 = Files.lines(var11);
         } else {
            var29 = Stream.empty();
         }

         Stream var4 = var29;

         try {
            String var12 = var1;
            Stream var14 = Stream.of(var12);
            Stream var13 = var4;
            Stream var30 = Stream.concat(var13, var14);
            Predicate<String> lambdaLocal16 = this::m$$bkZeSBRaYEVdBbWQVNKYtt31i40Xfem4RCF4ZYQnv9irRbrTTrjOYBwWTwutw4k8JcD0DBFb4FmN5XmVS3JcBP4YtXBP5NkOr;
            Stream var15 = var30;
            Stream var31 = var15.filter(lambdaLocal16);
            Collector var18 = Collectors.toList();
            Stream var17 = var31;
            List var5 = ((java.util.List) (java.lang.Object) (var17.collect(var18)));
            OpenOption[] var21 = new OpenOption[0];
            List var20 = var5;
            Path var19 = var3;
            Files.write(var19, var20, var21);
         } catch (Throwable var27) {
            if (var4 != null) {
               try {
                  Stream var23 = var4;
                  var23.close();
               } catch (Throwable var26) {
                  var27.addSuppressed(var26);
               }
            }

            throw var27;
         }

         if (var4 != null) {
            Stream var22 = var4;
            var22.close();
         }
      } catch (IOException var28) {
      }
   }

   private boolean m$$bkZeSBRaYEVdBbWQVNKYtt31i40Xfem4RCF4ZYQnv9irRbrTTrjOYBwWTwutw4k8JcD0DBFb4FmN5XmVS3JcBP4YtXBP5NkOr(String var1) {
      if (var1 != null) {
         String var5 = var1;
         if (!var5.isBlank()) {
            String var7 = recoveredText$7();
            String var6 = var1;
            String[] var2 = var6.split(var7);
            if (var2.length != 3) {
               return false;
            }

            try {
               LocalDateTime var3 = LocalDateTime.now();
               String var8 = var2[2];
               String var10000 = var8.trim();
               DateTimeFormatter var10 = m$$oPEyeHO6b3ufFx4RxUzWcZpwbXCRuhL3M3Qk5rbCitgz7DagW35lmEkul37MakgzpaP3ruIHN72n1nvr3PggnMWASJQYzxaBU;
               String var9 = var10000;
               LocalDateTime var4 = LocalDateTime.parse(var9, var10);
               LocalDateTime var13 = var3;
               LocalDateTime var12 = var4;
               ChronoUnit var11 = ChronoUnit.DAYS;
               return var11.between(var12, var13) < 7L;
            } catch (DateTimeParseException var14) {
               return false;
            }
         }
      }

      return false;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static void f() {
      m[0] = "\u0015\u00150|k\t\u001b\u001cwtl\u0012V\u001d:5G%\u000f5{}IP7\u001d[\"n!\u0017\u0014OwL^N7zz{7\nGie7\b\u001a\u0003vGK#6\u0016xV@):Gk{@) 4y{c5\u000b\u0011JVC1=\u0007w)O/)\u0012uPHQJ\u0017vG4?\f T}e\u0000L%)\\N\u0003,I[\\C";
      m[1] = "Q\u001b9dIRZ\u0014(+(\\Q\u001f,q";
      m[2] = void.class;
      n[2] = "java/lang/Void";
      m[3] = "lI\u0006o\u0000]oG^hG_c\u00066gBVu";
      m[4] = "I\u000e7eogJ\u0000ob(eFA\u0011e5a";
      m[5] = "\\\u0013>L,pB\u001b$\u0003qqD\u0017)@,VB\u0000-Lo";
      m[6] = "Gn@]qnLaQ\u0012\u0016vH}W^3g";
      m[7] = "J@\u000b0\u0011\u001b?b\b>I\u001cx`\u0004\u007f(\ntb.!\u0013\u0013~bZ";
      m[8] = "-Xz|>D3P`3cE5\\mp>r(U`xsE(K";
      m[9] = "1\nM,s\u001f:\u0005\\c\t\u001b)\u0004L,?\u001f>";
      m[10] = "\u000b:)%Ur\u001523j\u001dr\u000f8+-\u0014iO\u000b-!\u001fn\u0002:+!";
      m[11] = "\tmAgXL|OBi\u0000K;MN(bD<JdvZD=O\u0010";
      m[12] = boolean.class;
      n[12] = "java/lang/Boolean";
      m[13] = "vdae\u001cq}kp*ainlyc";
      m[14] = "H2y5\u000f\\V:czR]P6n9\u000fjM?c1B]M!|";
      m[15] = "<Dj#Jw7K{l&t9Iy#\n";
      m[16] = "Jg\u000bI\u001fkDnLA\u0018p\to\u0001\u0000>G@Rp~4Bn2\u001c\u0011'sdWBf,q\u00102\u001cw3lV;bA\u001d`k7TnE~AO@\\\u0014roOkF\u0006]\u001f[V@\u0011h\u001fHUJ:IJXLM4~\u0013n\\R1q\u001e6@\u001776`2vWEJeNCU\u0015GsM\u0015g\u0004";
      m[17] = int.class;
      n[17] = "java/lang/Integer";
      m[18] = "_k\u000e\u0014LpQbI\u001cKk\u001cc\u0004]VpeoW\u001cF'\u0003fV.s(\\^t\rP^p>D\u0000RS\n|S\u000fIz[F\u0011\tL,~Lw\u001blq\u00037FJ\u0014U[}p8rsawz\nUM\\lm\u001eH~k?\u0013A}(\u0004@fH}.k\u007fu5_mZCU\rPK\u0006l\u0012\u001f\u001d";
      m[19] = "!(5g@U!(\";LZ;c\"%LO<\u0012s|\u0014\n";
      m[20] = "\u007fNtI\u0010EqG3A\u0017^<F~\u0000I}\\q.~JKWAcSJ\u0013 \u00192O5Px[\u000ej/E!n\u0012c1Z`L)j\nCkf\u0016G\u0010gH[1Q#D*CjWMBVGhu\u0018\u007ff\u007f\u001c\u00108A]H>T?\u0018Hx\u0002a!z[scb0a]\u0013lC\bR\u007fD=m\u001d";
      m[21] = "|\"\u0015\u001c}`w-\u0004S\u001abb&\u0004\u0018!";
      m[22] = "04r2zK04envD*\u007fepvQ-\u000e1(!";
      m[23] = "_\u0005;5JRQ\f|=MI\u001c\r1|DLT\u0002^nU\nE)Z9PJf\u001a%<a^t'$1DQw\u0003}\u0000eI\u0001TX\u001b[Tx\u0010e\u001dUl\u0005%|6Le]/q<dNTQ[\u0012Gw\u0006\u0005q\nUp|2'\u001daxg\u000eQ*O~T:]`y\\G\u0019!5H\tZ1GhD";
      m[24] = "O\u0007q!M@:'z.\\\u000f[)q%XU/";
      m[25] = "M}\u0007$\u00043Ct@,\u0003(\u000eu\rm\u00067g+\u0018<'3\u0012w\u001b:$0DQG%\u0003:mwd\u001c%\b\u0018tb\u0001U\u001aWyx\u0002\u0001\u001f\u0018ha\u007f&0ZQc\n/7m^Zp9-Ukg/+5F.@#:\u0006\u0016nD?\u001a2Xqh$\u001c2ziG\u0001>\u0012B,X0\u001e\u000brpH\u001a*";
      m[26] = long.class;
      n[26] = "java/lang/Long";
      m[27] = "MFfI\u0016\u0003NJu\u0006^\u0018UJq\\\u00163FSu|Q\u001aBa\u007fZU\u0016SSuZ";
      m[28] = "\t\u0012d%\u0005@|2o*\u0014\u000f\u0001*|-\u001dFi";
      m[29] = "\u001cVBHOW\u001fZQ\u0007-L\u0015VXm\u0000W\u0013c]D\u0004";
      m[30] = "\u0010V\u0004Z`f\u001bY\u0015\u0015\rb\u001bE!^?\u007f\u001fY\u0011^";
      m[31] = "&.[$\u0003\u001e%\"HkY\u000f!?B7L\u0006b\fE7B\u0004#\u001aC,Y";
      m[32] = "$\u001f^$\u00149'\u0013MkN(#\u000eG7[!`*M(J\"<\u001fD";
      m[33] = "\u000bS|B$\u001a\u0000\\m\rY\u0002\u0013[dDH\u0003\b^nFx";
      m[34] = "@Q7\u0006'5@Q Z+:Z\u001a D+/]kp\u0018s";
      m[35] = "1d\u0012l\u0015O5:Vhd]5qOg\u001830f\u00162\u0016W23\u0011gd\u0002c6\u0013w\rC4jZ\u000e";
      m[36] = "u3kAq6\"u/L\u000byrji^Li\u001beyIhl'r,An\u0007u3kAq6\"u/L\u000b";
      m[37] = "\u0016\u0013MX-\u0005\u001a\u000fP\u000fUZ\u0015\u0014]S9hCQ\u0001\u000bd?\u0013\u0005GW>\u0003\u0004POQU";
      m[38] = "9'xNPEc/hIlF\u007fq&\u0006&H04'\u00070\u001cllYX'I\u001e`lZ0Y\u000b=WP/X,7*\tQ}94Gs\n\\\u00116loP\u001a20X\r>\u0019><)^\u0003z(\u0005]E\n\u007f\u001e\u0006yH\u0015n4 RT\u001ch)'&O#J/9JP7\u0019l\u0016ygVB\u0013=*7]\u0012ndo^\u001cE2-\u0016\\\u0001Y06*KTQ6]/X\rN10)N\u0017\u0019S";
      m[39] = "L*\u0002\r\u0011yHtF\t`}F?A\u0002`a\u001e*\u000bR\u0003}\u0016|@o\u0002h\u0013yH\u000b\u0000=\u0014,:\f\u000f=M4F\bQyIE";
      m[40] = "w%BBG\u000f /\u001d)rr>\u0018wHKY%t|\u0014\u0019H\u0006\u0016b\u0016yo!-]L\u0018\u000b\u0006.TX\u0018o\u0006sF`{G\u0018\u0019\u001bVy\u007f\u000b MTDtx#\u001agMx!\u0006\\eZo)\u0014zq[i\u0016xlmEvy+\\[N\n\u0005.{yfX\u007f\u0018}iK|\u00019\u001fiPV\n\t&HC\t%*GGL[~IMDZU-uZ\u0011RSF";
      m[41] = "\\4G\rJ\u0017P(ZZ2H_3W\u0006^z\tv\u000b^\u0002-Y\"M\u0002Y\u0011NwE\u00042";
      m[42] = "1(]*a]?)O3\u0000_reO\u00109u/)\u001dckx?xo\nJg<6f\"B\u0005/\u0012\u001baQX%\u000fXkpX\u0015t[gF\u000035\u001deqs\u001brdb8`'\u0007z?zgb \u0015(lJev@b{{?\fk(c\u0006\u001b\r_kcC\u0001\u0002O\u0017Mx<+v<CW;\rFZ1\u000bcp]3p\\?9$";
      m[43] = "\u0018Xsf\\\u000eC\u0013htm\u001bX\bfkm_MS+9\u0016\u001dO\n\"\u0006QU@\u0015$:\u000b\u0000B\u0016\u001a:\u001f\u0014A\tkk\u0014\u001aSi!iWU\u001d\u0012ck\u000e\\\"";
      m[44] = "\u00069\"\u001b&E\u0003}zYL\u001aSG|\r#L\u0006#<\u000f>F=|;\u00066\u0017\u0005y\u007f^t}";
      m[45] = "V(N$^\"Sl\u0016f4q\n2M3_fmkL:N$\u00025\u0013<S\u001aT:Fo\u000f~\u00148[e4";
      m[46] = "1\u0013\u0010^E'j\r\u0007\u0018u|vN/\u0019+\"3\u0002\u000e\\L$5\u0005\u0006\u0003:X \u0001#\u0011'}\u0006 \u0000-+z\u0002\b\u0000?Da(\u0013\u00031/ b\u001c \u001eE#3&\b#,rb_X\u000e2]\u0003!\u000b%\t@38(\u001fDA\u0011Z\u0003&\u000f^9\u0001\u001e\u000b\u0013T\u0002\b)[\rW(\u00078\u0005\u0014 (3.a\u0019e:\u0002^\u0003\u0014ec]b";
      m[47] = "\u0003K*|\u0013#\u0001\u001e-)a \u000f~\u007f<\u001d*\u001b@\u0016qPzX_\u007f0\u0007&\u0011&t-]{\u0013BvxZ.a";
      m[48] = "\u0019\u0018I\f'X\u001dF\r\bVB\u001d\bq\r9\u001c\u0018\u0006\r\tgX\u001cw";
      m[49] = "]75\"B?D*5,r&@05)\u001eO\tyev\u000b&H.9?r*G%5\u007f\u00023Z%;O";
      m[50] = "\u0000j8&\bw\u0005.`db\"^l#-btEs%6Zq\u0001+g\\";
      m[51] = "qB\u0001d<%+X^cWt#P4`/e5Q\u0014f:qO\u0002\u0011s.vwX\u000b,)\u001dvS\u000ep5ppE\u0014'W";
      m[52] = "0Q'\u001e\u0001|jY7\u0019=\u007fv\u00074\b\u0003z%t\"<\ry7\u0011\r7s^\bg\u0017\u0000Pg\u0019\u0017&#F#\u0006G7'`k\u001br8%a\u007f$y6\u001eYU:l2\u0005[w\u001cM&\u0005Oh\u0016N/'s^\u0016y\u0007\u001b\u0004T$R)\u0019m[9N-;\\y\u001ff\u0017-\\J\u0000\u0013*V\u007f\"\u0015H\bg\f+g\u00120\u000eM|;[I\fP`9@u\u001b\u0005h?+p\b\\w8Fv\u001eF Z";
      m[53] = "ySl4H\u0002\"\u0018w&y\u00053\u0003~(\u0002hx\r?eF\u0013:\u000fflyW1\u001085\u0003\u0012-\u001d:TI\b9\u0010b?\u0007\u0010\"\u0000\u0005";
      m[54] = " U'\u0000q0bW~\tN1vAzU0&\u001b\u000b,\fw2rJ{P>K U'\u0000q0bW~\tN";
      m[55] = "&\u0019JUkg)HA\r\u000fj&\u0005\u007f\u0003kx&y\u0018\u0006`4p\u001dX\u0004}>K";
      m[56] = "eMRH\u0007miQO\u001f\u007f2fJBC\u0013\u00000\u000f\u001e\u001b@W`[XG\u0014kw\u000ePA\u007f";
      m[57] = "M[dK.\u001e\f\f8\u0002W\f\u0004\u000e8\u000eWFMW`\u000b>\u0007\u001a\u000b)r5\u0018E\thH-KF\u0001Y";
      m[58] = "\u000f\u00178\u001c48\u001e\u0007:\u0016]1\u0001\u001e&\u00184=8\u0010&\b0[V\u00198\u0007:0\u0018\u0001#\u0017]";
      m[59] = "nh]\u0017Ek5#F\u0005te5?Y\ft:;c\u0005H\u000fx9:\fwO\u007f3#^OJ;ka4";
      m[60] = "\u000fHZx-{\u0016UZv\u001dw\rlKo|m\u00057\u0006$ 2\u0013^Gs|{j";
      m[61] = "\u000f4i6knNc5\u007f\u0012fEO0ftd>54u``U{,np\u0007";
      m[62] = "ied\u001f9%l!<]Sv6|x\bS$=zn\u0007>\"+`9e";
      m[63] = "'0.M\u001dUp:q&\u001c\u0017s\u00017y<\u0011*\u0004\u0000z#/\u007f;\u0007H&=k23z60J=\u0016T#\u0005Q\u0006\u0012e\"UY9{J\u0019!|%\u0014D\u001aSqg\u000by%TQc\u0000{\u0019\b.7\fH*7z`\u0012\u001b\u0001&h\"8\u001fF\"}\u0018\u0007B5\u0016k\u00038J\u0010-M\u0012\u0007\\\u0000\u0017r.J\u001f\u0016\u0003'g._\u0014\u001e-\\sI\u001b\u0001t1u_\u0001V\u0016";
      m[64] = "B\u0002g\u0015zM\u0003U;\\\u0003X\tR?,2\u0015N\n#EsB\u0012CZ";
      m[65] = "\u0007\t\txiRF^U1\u0010UQBQ(lG[T4.h\u0001D_\u0005z-T\n8\u0005p-\u0002OQD'qK6";
      m[66] = "q`\bUyEt$P\u0017\u0013\u0013+z\u0013Bi}uzV_w\u001d'.\u0004\u001e\u0013F4y\u0015E+Cp!W/";
      m[67] = "ywS_`\u0002!v\u0011JQ\u001e5<Ui+\u0007uK\u001a_=*cuqu0AYTNLj\u000bE(rrj\u0017wHsm\u00129}nk]\u001b)KnOO\r9RlCM\u001bEYk\u0013j\u001c\u0016#IPP,\u0011iK\u0010O\u000e\u0006Xy\u0013m\u0017\u0018r|cBkK\u007fau\u0015\u0013\"K[Fg\u001c?BBk-:\u0016csA\u0011-Cku*B0\u0002iqML1\u0010p\u0010";
      m[68] = "p\\<^0uu\u0018d\u001cZ&,D0M&Mp\\<^0uu\u0018d\u001cZv5E!Nbsq\u001dc$a3,X1\u001cdwt\u001a[";
      m[69] = "[aGi6\u0014Ss^s]\u0004R~Q|0\b?g\u0011tgU\u0002y@nfnZ=K+fSDlQ*]\u000f\\=Mr<\u0000So\u0016\u0011";
      m[70] = "JBnN\u001eDR\\a\u000fcJAEnP\u000fx\u0015\u00053\nc\u001e\u001d\u00047N\n_JX~7Z@MTlZ\\VW\u0003\u000e";
      m[71] = "@\u0018\"{oI\u0012\t9q\u0000IN6>f|5\u0014\u0017;g>ZJH=z\u0000";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "CoordLogger";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Saves your coordinates whenever you log/die.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "X: %d, Y: %d, Z: %d in The %s";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Death";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Disconnect";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return " | ";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "coordlogger.txt";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "\\|";
   }

   static {
      String[] var26 = new String[]{
         "~ ",
         "\u00d7\u00fd\u00b5\u0097}\u001b\u00cb(Z\u00f5\u00b0\u00e1]\\[m>+\u00e2\u00b2t\u00dfg\u0091\u00a0\u00ce\u001fu6\u0002\f\u00a9\u00c4~\u00bbm\u00c0\u00e6\u009eq<\u008d\n\u00db",
         "\u00e3\u00a0\u001c\u00e4e\u00cc+\u001f\u0080\r\u00e9Fu[ ",
         "W\"\u00ee",
         "\t\u0000\u008c\u00bd\u00b4",
         "RX\u00f5,\u00cc\u00e4uZn\u00f6",
         "\u00ceV\u00aa\u0092\u0015\u00ffj\u000fS\u00b326\u00eb\u000e\u008e\u00df\u00e0\u00a3\\\u00d5\n\u00f0%\u00e9\u00e8\u0086X<\\",
         "\u00cb\u0018=\u00f3A\u000e\u00afc\u0010\u0082\u00fb",
         "\u00f2.%\u00e9\u00b4\u00dd2\u00fb\u0083\u00da\u00b5\u0092+\u00a3J["
      };
      e = var26;
      String[] var27 = new String[9];
      f = var27;
      long[] var28 = new long[]{
         -5306879769770797349L,
         -1841567955016352002L,
         8591647800785395166L,
         5228671690141426001L,
         5524235743359257247L,
         7907633115338611544L,
         7085938758072804119L,
         1898072808798645115L,
         -6470242176537060024L,
         -6265663671121194540L,
         5373454120000245057L,
         334381305977206935L,
         7744330040805572536L,
         -2804636457041926910L,
         8592287264666663694L,
         -5266730562251867024L,
         7650651301585770574L,
         -2109971147445204187L,
         7006110685773221513L,
         6264363464936689104L,
         -4430706508811670577L,
         -5645279003273140120L,
         6280771333341143168L,
         -235070826391672716L,
         8569033682057316980L
      };
      g = var28;
      Integer[] var29 = new Integer[25];
      h = var29;
      long[] var30 = new long[]{
         9154216468969602657L, 3897121430241535805L, 2186449830340262156L, 4772828976481427588L, 7300954800153605425L, 2558513989568085905L
      };
      i = var30;
      Long[] var31 = new Long[6];
      j = var31;
      Object[] var32 = new Object[]{
         "\u0015\u00150|k\t\u001b\u001cwtl\u0012V\u001d:5G%\u000f5{}IP7\u001d[\"n!\u0017\u0014OwL^N7zz{7\nGie7\b\u001a\u0003vGK#6\u0016xV@):Gk{@) 4y{c5\u000b\u0011JVC1=\u0007w)O/)\u0012uPHQJ\u0017vG4?\f T}e\u0000L%)\\N\u0003,I[\\C",
         "Q\u001b9dIRZ\u0014(+(\\Q\u001f,q",
         void.class,
         "lI\u0006o\u0000]oG^hG_c\u00066gBVu",
         "I\u000e7eogJ\u0000ob(eFA\u0011e5a",
         "\\\u0013>L,pB\u001b$\u0003qqD\u0017)@,VB\u0000-Lo",
         "Gn@]qnLaQ\u0012\u0016vH}W^3g",
         "J@\u000b0\u0011\u001b?b\b>I\u001cx`\u0004\u007f(\ntb.!\u0013\u0013~bZ",
         "-Xz|>D3P`3cE5\\mp>r(U`xsE(K",
         "1\nM,s\u001f:\u0005\\c\t\u001b)\u0004L,?\u001f>",
         "\u000b:)%Ur\u001523j\u001dr\u000f8+-\u0014iO\u000b-!\u001fn\u0002:+!",
         "\tmAgXL|OBi\u0000K;MN(bD<JdvZD=O\u0010",
         boolean.class,
         "vdae\u001cq}kp*ainlyc",
         "H2y5\u000f\\V:czR]P6n9\u000fjM?c1B]M!|",
         "<Dj#Jw7K{l&t9Iy#\n",
         "Jg\u000bI\u001fkDnLA\u0018p\to\u0001\u0000>G@Rp~4Bn2\u001c\u0011'sdWBf,q\u00102\u001cw3lV;bA\u001d`k7TnE~AO@\\\u0014roOkF\u0006]\u001f[V@\u0011h\u001fHUJ:IJXLM4~\u0013n\\R1q\u001e6@\u001776`2vWEJeNCU\u0015GsM\u0015g\u0004",
         int.class,
         "_k\u000e\u0014LpQbI\u001cKk\u001cc\u0004]VpeoW\u001cF'\u0003fV.s(\\^t\rP^p>D\u0000RS\n|S\u000fIz[F\u0011\tL,~Lw\u001blq\u00037FJ\u0014U[}p8rsawz\nUM\\lm\u001eH~k?\u0013A}(\u0004@fH}.k\u007fu5_mZCU\rPK\u0006l\u0012\u001f\u001d",
         "!(5g@U!(\";LZ;c\"%LO<\u0012s|\u0014\n",
         "\u007fNtI\u0010EqG3A\u0017^<F~\u0000I}\\q.~JKWAcSJ\u0013 \u00192O5Px[\u000ej/E!n\u0012c1Z`L)j\nCkf\u0016G\u0010gH[1Q#D*CjWMBVGhu\u0018\u007ff\u007f\u001c\u00108A]H>T?\u0018Hx\u0002a!z[scb0a]\u0013lC\bR\u007fD=m\u001d",
         "|\"\u0015\u001c}`w-\u0004S\u001abb&\u0004\u0018!",
         "04r2zK04envD*\u007fepvQ-\u000e1(!",
         "_\u0005;5JRQ\f|=MI\u001c\r1|DLT\u0002^nU\nE)Z9PJf\u001a%<a^t'$1DQw\u0003}\u0000eI\u0001TX\u001b[Tx\u0010e\u001dUl\u0005%|6Le]/q<dNTQ[\u0012Gw\u0006\u0005q\nUp|2'\u001daxg\u000eQ*O~T:]`y\\G\u0019!5H\tZ1GhD",
         "O\u0007q!M@:'z.\\\u000f[)q%XU/",
         "M}\u0007$\u00043Ct@,\u0003(\u000eu\rm\u00067g+\u0018<'3\u0012w\u001b:$0DQG%\u0003:mwd\u001c%\b\u0018tb\u0001U\u001aWyx\u0002\u0001\u001f\u0018ha\u007f&0ZQc\n/7m^Zp9-Ukg/+5F.@#:\u0006\u0016nD?\u001a2Xqh$\u001c2ziG\u0001>\u0012B,X0\u001e\u000brpH\u001a*",
         long.class,
         "MFfI\u0016\u0003NJu\u0006^\u0018UJq\\\u00163FSu|Q\u001aBa\u007fZU\u0016SSuZ",
         "\t\u0012d%\u0005@|2o*\u0014\u000f\u0001*|-\u001dFi",
         "\u001cVBHOW\u001fZQ\u0007-L\u0015VXm\u0000W\u0013c]D\u0004",
         "\u0010V\u0004Z`f\u001bY\u0015\u0015\rb\u001bE!^?\u007f\u001fY\u0011^",
         "&.[$\u0003\u001e%\"HkY\u000f!?B7L\u0006b\fE7B\u0004#\u001aC,Y",
         "$\u001f^$\u00149'\u0013MkN(#\u000eG7[!`*M(J\"<\u001fD",
         "\u000bS|B$\u001a\u0000\\m\rY\u0002\u0013[dDH\u0003\b^nFx",
         "@Q7\u0006'5@Q Z+:Z\u001a D+/]kp\u0018s",
         "1d\u0012l\u0015O5:Vhd]5qOg\u001830f\u00162\u0016W23\u0011gd\u0002c6\u0013w\rC4jZ\u000e",
         "u3kAq6\"u/L\u000byrji^Li\u001beyIhl'r,An\u0007u3kAq6\"u/L\u000b",
         "\u0016\u0013MX-\u0005\u001a\u000fP\u000fUZ\u0015\u0014]S9hCQ\u0001\u000bd?\u0013\u0005GW>\u0003\u0004POQU",
         "9'xNPEc/hIlF\u007fq&\u0006&H04'\u00070\u001cllYX'I\u001e`lZ0Y\u000b=WP/X,7*\tQ}94Gs\n\\\u00116loP\u001a20X\r>\u0019><)^\u0003z(\u0005]E\n\u007f\u001e\u0006yH\u0015n4 RT\u001ch)'&O#J/9JP7\u0019l\u0016ygVB\u0013=*7]\u0012ndo^\u001cE2-\u0016\\\u0001Y06*KTQ6]/X\rN10)N\u0017\u0019S",
         "L*\u0002\r\u0011yHtF\t`}F?A\u0002`a\u001e*\u000bR\u0003}\u0016|@o\u0002h\u0013yH\u000b\u0000=\u0014,:\f\u000f=M4F\bQyIE",
         "w%BBG\u000f /\u001d)rr>\u0018wHKY%t|\u0014\u0019H\u0006\u0016b\u0016yo!-]L\u0018\u000b\u0006.TX\u0018o\u0006sF`{G\u0018\u0019\u001bVy\u007f\u000b MTDtx#\u001agMx!\u0006\\eZo)\u0014zq[i\u0016xlmEvy+\\[N\n\u0005.{yfX\u007f\u0018}iK|\u00019\u001fiPV\n\t&HC\t%*GGL[~IMDZU-uZ\u0011RSF",
         "\\4G\rJ\u0017P(ZZ2H_3W\u0006^z\tv\u000b^\u0002-Y\"M\u0002Y\u0011NwE\u00042",
         "1(]*a]?)O3\u0000_reO\u00109u/)\u001dckx?xo\nJg<6f\"B\u0005/\u0012\u001baQX%\u000fXkpX\u0015t[gF\u000035\u001deqs\u001brdb8`'\u0007z?zgb \u0015(lJev@b{{?\fk(c\u0006\u001b\r_kcC\u0001\u0002O\u0017Mx<+v<CW;\rFZ1\u000bcp]3p\\?9$",
         "\u0018Xsf\\\u000eC\u0013htm\u001bX\bfkm_MS+9\u0016\u001dO\n\"\u0006QU@\u0015$:\u000b\u0000B\u0016\u001a:\u001f\u0014A\tkk\u0014\u001aSi!iWU\u001d\u0012ck\u000e\\\"",
         "\u00069\"\u001b&E\u0003}zYL\u001aSG|\r#L\u0006#<\u000f>F=|;\u00066\u0017\u0005y\u007f^t}",
         "V(N$^\"Sl\u0016f4q\n2M3_fmkL:N$\u00025\u0013<S\u001aT:Fo\u000f~\u00148[e4",
         "1\u0013\u0010^E'j\r\u0007\u0018u|vN/\u0019+\"3\u0002\u000e\\L$5\u0005\u0006\u0003:X \u0001#\u0011'}\u0006 \u0000-+z\u0002\b\u0000?Da(\u0013\u00031/ b\u001c \u001eE#3&\b#,rb_X\u000e2]\u0003!\u000b%\t@38(\u001fDA\u0011Z\u0003&\u000f^9\u0001\u001e\u000b\u0013T\u0002\b)[\rW(\u00078\u0005\u0014 (3.a\u0019e:\u0002^\u0003\u0014ec]b",
         "\u0003K*|\u0013#\u0001\u001e-)a \u000f~\u007f<\u001d*\u001b@\u0016qPzX_\u007f0\u0007&\u0011&t-]{\u0013BvxZ.a",
         "\u0019\u0018I\f'X\u001dF\r\bVB\u001d\bq\r9\u001c\u0018\u0006\r\tgX\u001cw",
         "]75\"B?D*5,r&@05)\u001eO\tyev\u000b&H.9?r*G%5\u007f\u00023Z%;O",
         "\u0000j8&\bw\u0005.`db\"^l#-btEs%6Zq\u0001+g\\",
         "qB\u0001d<%+X^cWt#P4`/e5Q\u0014f:qO\u0002\u0011s.vwX\u000b,)\u001dvS\u000ep5ppE\u0014'W",
         "0Q'\u001e\u0001|jY7\u0019=\u007fv\u00074\b\u0003z%t\"<\ry7\u0011\r7s^\bg\u0017\u0000Pg\u0019\u0017&#F#\u0006G7'`k\u001br8%a\u007f$y6\u001eYU:l2\u0005[w\u001cM&\u0005Oh\u0016N/'s^\u0016y\u0007\u001b\u0004T$R)\u0019m[9N-;\\y\u001ff\u0017-\\J\u0000\u0013*V\u007f\"\u0015H\bg\f+g\u00120\u000eM|;[I\fP`9@u\u001b\u0005h?+p\b\\w8Fv\u001eF Z",
         "ySl4H\u0002\"\u0018w&y\u00053\u0003~(\u0002hx\r?eF\u0013:\u000fflyW1\u001085\u0003\u0012-\u001d:TI\b9\u0010b?\u0007\u0010\"\u0000\u0005",
         " U'\u0000q0bW~\tN1vAzU0&\u001b\u000b,\fw2rJ{P>K U'\u0000q0bW~\tN",
         "&\u0019JUkg)HA\r\u000fj&\u0005\u007f\u0003kx&y\u0018\u0006`4p\u001dX\u0004}>K",
         "eMRH\u0007miQO\u001f\u007f2fJBC\u0013\u00000\u000f\u001e\u001b@W`[XG\u0014kw\u000ePA\u007f",
         "M[dK.\u001e\f\f8\u0002W\f\u0004\u000e8\u000eWFMW`\u000b>\u0007\u001a\u000b)r5\u0018E\thH-KF\u0001Y",
         "\u000f\u00178\u001c48\u001e\u0007:\u0016]1\u0001\u001e&\u00184=8\u0010&\b0[V\u00198\u0007:0\u0018\u0001#\u0017]",
         "nh]\u0017Ek5#F\u0005te5?Y\ft:;c\u0005H\u000fx9:\fwO\u007f3#^OJ;ka4",
         "\u000fHZx-{\u0016UZv\u001dw\rlKo|m\u00057\u0006$ 2\u0013^Gs|{j",
         "\u000f4i6knNc5\u007f\u0012fEO0ftd>54u``U{,np\u0007",
         "ied\u001f9%l!<]Sv6|x\bS$=zn\u0007>\"+`9e",
         "'0.M\u001dUp:q&\u001c\u0017s\u00017y<\u0011*\u0004\u0000z#/\u007f;\u0007H&=k23z60J=\u0016T#\u0005Q\u0006\u0012e\"UY9{J\u0019!|%\u0014D\u001aSqg\u000by%TQc\u0000{\u0019\b.7\fH*7z`\u0012\u001b\u0001&h\"8\u001fF\"}\u0018\u0007B5\u0016k\u00038J\u0010-M\u0012\u0007\\\u0000\u0017r.J\u001f\u0016\u0003'g._\u0014\u001e-\\sI\u001b\u0001t1u_\u0001V\u0016",
         "B\u0002g\u0015zM\u0003U;\\\u0003X\tR?,2\u0015N\n#EsB\u0012CZ",
         "\u0007\t\txiRF^U1\u0010UQBQ(lG[T4.h\u0001D_\u0005z-T\n8\u0005p-\u0002OQD'qK6",
         "q`\bUyEt$P\u0017\u0013\u0013+z\u0013Bi}uzV_w\u001d'.\u0004\u001e\u0013F4y\u0015E+Cp!W/",
         "ywS_`\u0002!v\u0011JQ\u001e5<Ui+\u0007uK\u001a_=*cuqu0AYTNLj\u000bE(rrj\u0017wHsm\u00129}nk]\u001b)KnOO\r9RlCM\u001bEYk\u0013j\u001c\u0016#IPP,\u0011iK\u0010O\u000e\u0006Xy\u0013m\u0017\u0018r|cBkK\u007fau\u0015\u0013\"K[Fg\u001c?BBk-:\u0016csA\u0011-Cku*B0\u0002iqML1\u0010p\u0010",
         "p\\<^0uu\u0018d\u001cZ&,D0M&Mp\\<^0uu\u0018d\u001cZv5E!Nbsq\u001dc$a3,X1\u001cdwt\u001a[",
         "[aGi6\u0014Ss^s]\u0004R~Q|0\b?g\u0011tgU\u0002y@nfnZ=K+fSDlQ*]\u000f\\=Mr<\u0000So\u0016\u0011",
         "JBnN\u001eDR\\a\u000fcJAEnP\u000fx\u0015\u00053\nc\u001e\u001d\u00047N\n_JX~7Z@MTlZ\\VW\u0003\u000e",
         "@\u0018\"{oI\u0012\t9q\u0000IN6>f|5\u0014\u0017;g>ZJH=z\u0000"
      };
      m = var32;
      String[] var33 = new String[72];
      var33[2] = "java/lang/Void";
      var33[12] = "java/lang/Boolean";
      var33[17] = "java/lang/Integer";
      var33[26] = "java/lang/Long";
      n = var33;
   }
}
