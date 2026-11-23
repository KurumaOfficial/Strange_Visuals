package me.mioclient;

import java.util.Iterator;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class MioType0933 implements MioContract1416 {
   private final MioType0557 m$$suFNnHVWI3z4kZhlbQoKz9Osy0OSQTctkh089wiawLAWIwmZpnYgC99P9XdL8Q31Y4h7op9vSmakDVt9b7WqEGH4CF2geL33J = new MioType0557();
   private final MioType0933.MioContract0934 m$$sNAyAYQfZcilaxAwMOWLQMu8TljPEEahxTsJnJFVHU3xZDmwuy6V7bJuU6RfYx2ByOrs3iDqluGyNZErxc7Q583CVYhMexJQV;
   private static int protectionSeed = -1193830579;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0933(MioType0933.MioContract0934 var1) {
      this.m$$sNAyAYQfZcilaxAwMOWLQMu8TljPEEahxTsJnJFVHU3xZDmwuy6V7bJuU6RfYx2ByOrs3iDqluGyNZErxc7Q583CVYhMexJQV = var1;
   }

   public void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      int var3 = (
            (((-895543037 ^ protectionSeed + var1) >>> 7 | (-895543037 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-895543037 ^ protectionSeed + var1) >>> 7 | (-895543037 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      MioType0933 var2 = this;
      if (var2.m$$ureq2LbPpLIPaazC8DdxRs2DCdc3XpQHkqhJOV984tsdOyUSkT4n7ye67zKC3RMfL4f1m1AxSxaoEfK3jGk484vVFNOwfVzT3(var3)) {
         int var5 = ((-969533196 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF);
         MioType0557 var4 = this.m$$suFNnHVWI3z4kZhlbQoKz9Osy0OSQTctkh089wiawLAWIwmZpnYgC99P9XdL8Q31Y4h7op9vSmakDVt9b7WqEGH4CF2geL33J;
         var4.reset(var5);
      }
   }

   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB(int var1) {
      MioType0933.MioContract0934 var2 = this.m$$sNAyAYQfZcilaxAwMOWLQMu8TljPEEahxTsJnJFVHU3xZDmwuy6V7bJuU6RfYx2ByOrs3iDqluGyNZErxc7Q583CVYhMexJQV;
      return var2.m$$wG7sq3djCjK5xbNQUPvPIoyfYGEaJs69YqK2HN1FfPyd3F1RSbALBtQTwkZ8GSSGOITXWB48XOV206EKIW5nFzqKlXFpxYxm7();
   }

   public boolean m$$KHoC2WEI9IlttKI6GlACtgOwJu8bzdsLFPeHgVXtxGSehKHhuIxhWsrs1YHYsKD7yB3OiEeKaakLuyDEa1F6pvuUWxhRzaXqZ(int var1) {
      int var3 = ((1220820373 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1220820373 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1193830562;
      MioType0933 var2 = this;
      if (var2.m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB(var3)) {
         int var7 = ((403103177 + var1 >>> 5 | 403103177 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         long var5 = 750L;
         MioType0557 var4 = this.m$$suFNnHVWI3z4kZhlbQoKz9Osy0OSQTctkh089wiawLAWIwmZpnYgC99P9XdL8Q31Y4h7op9vSmakDVt9b7WqEGH4CF2geL33J;
         if (!var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7)) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$ureq2LbPpLIPaazC8DdxRs2DCdc3XpQHkqhJOV984tsdOyUSkT4n7ye67zKC3RMfL4f1m1AxSxaoEfK3jGk484vVFNOwfVzT3(int var1) {
      ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      synchronized (var6.getEntities()) {
         ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Iterable var8 = var7.getEntities();
         Iterator var3 = var8.iterator();

         while (true) {
            Iterator var9 = var3;
            if (!var9.hasNext()) {
               return false;
            }

            Iterator var10 = var3;
            Entity var4 = (Entity)var10.next();
            int var13 = ((-1525469884 + var1 >>> 15 | -1525469884 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            Entity var12 = var4;
            MioType0933 var11 = this;
            if (var11.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var12, var13)) {
               Entity var14 = var4;
               Vec3d var10001 = var14.getEntityPos();
               int var17 = ((-1143032518 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1143032518 - (protectionSeed ^ var1) ^ var1 + 31) << 19)
                  ^ -1193830562;
               Vec3d var16 = var10001;
               MioType0933 var15 = this;
               if (var15.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var16, var17)) {
                  return true;
               }
            }
         }
      }
   }

   public boolean m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Vec3d var1, int var2) {
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var9 = ((Entity)var7).getEntityPos();
      Vec3d var8 = var1;
      double var10000 = var8.squaredDistanceTo(var9);
      long var10 = 4639270566145032192L;
      if (var10000 > 144.0) {
         return false;
      }

      for (int var3 = ((1235102393 + (protectionSeed ^ var2) ^ 16) >>> 10 | (1235102393 + (protectionSeed ^ var2) ^ 16) << 22) - (var2 << 15) ^ 1550568358;
         var3 >= 0;
         var3--
      ) {
         int var14 = var3;
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         MioType0332 var12 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
         Box var4 = var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerEntity)var13, var14);
         Box var17 = var4;
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var15 = var1;
         double var5 = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var15, (LivingEntity)var16, var17
         );
         int var18 = (
               (((-158795347 ^ protectionSeed + var2) >>> 7 | (-158795347 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((-158795347 ^ protectionSeed + var2) >>> 7 | (-158795347 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         if (var5 >= MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var18)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(Entity var1, int var2) {
      if (var1 instanceof EndCrystalEntity) {
         Entity var4 = var1;
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10000 = ((Entity)var3).squaredDistanceTo(var4);
         long var5 = 4639270566145032192L;
         if (var10000 <= 144.0) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         6924407858636035845L,
         -2447056534899551333L,
         1824333411026448076L,
         4309753305374409606L,
         -413044657841217141L,
         -150219459578304279L,
         5485602532200935188L,
         -1438807355973408395L,
         5646666912767100113L,
         -4913429659432421310L,
         -3001518936920004318L,
         1226667126384367689L,
         7894219624518075802L,
         -2643727573542775165L,
         -1402616847447823465L,
         5639383807868442063L,
         -6281827938839570620L,
         -4764136858142624845L,
         6189026132993468345L,
         1778595157194186478L,
         -6396673009800703723L,
         -8717181456634883249L,
         -994578213384127821L,
         5446265384519274665L,
         -2801752301614480505L,
         -5683895705179364142L,
         5158152630107230977L,
         -3180898616571090204L,
         -4165306730396258045L,
         -6995051805914511850L,
         -8956315293163150936L,
         -8034111838871155669L,
         -2775232599959346825L,
         7650988162472891976L,
         -2425779009751421702L,
         1394141804277906939L,
         -2293121701062771610L,
         4474812974082555860L,
         -8089272696425590246L,
         3943481614974848026L,
         1523935855097900655L,
         -2450295224645888359L,
         8572005308974973763L
      };
      c = var0;
      Integer[] var1 = new Integer[43];
      d = var1;
      long[] var2 = new long[]{5296126460671631172L, 462707865544316368L, 4765585741224233277L, 7765834832240621347L};
      e = var2;
      Long[] var3 = new Long[4];
      f = var3;
      Object[] var4 = new Object[]{
         "6gg-H:6gpqD5,,poD +]$7\u0013",
         "6\"Z7il6\"Mkec,iMuev+\u0018\u001f+=2",
         double.class,
         ",4\u000f2=K';\u001e}WH37\u00156",
         long.class,
         "Ps,3-X^zk;*C\u0013{&z\u0013F\u000bT1\u0014 d\u000fNM\u0014\u0015\u007fY~0,)vQcuft~d|Im(f{F{\n%Eo_l'0SnWw(0}uL@/*tI/k\u0012sPMwT\u0015\u000bsUzA&\u0001y\nEp\u001apc\u000eZ{\u0016%q\fL2\r+CVLJ)}",
         int.class,
         boolean.class,
         "#`ZG\u001fO-i\u001dO\u0018T`hP\u000e<x\u0003B&n\"m/L\u0010}BW8Q\u0001p,SzT\u0011}Nq\u001ab>]=U,u\u0003\u001b.V-v\u0003sDc&72l\u0000a(}3k\u0005F\u000frB\u001c4b\u0017L\u0000XE\u0018:O-C\u0017i\u0005P!n4o\n\\5D#J\u0004a\u0003\u007f@c\n7FZ8",
         void.class,
         "W'p\u001b\u001auW'gG\u0016zMlgY\u0016oJ\u001d6\u0001D",
         "]bKuF\u0013CjQ:!\u0012Rq\\`\u0007\u0014",
         "!O\u0016O\u0000\u0010*@\u0007\u0000a\u001e!K\u0003Z",
         "u\u0003QRF'u\u0003F\u000eJ(oHF\u0010J=h9\u0013O\u0013",
         "lqG>yMg~Vq\u001eUcbP=;D",
         "\u0014O\u001c+$h\u001aF[##sWG\u0016b\u001avOh\u0001\f)TKr}\f\u001cO\u001dB\u00004 F\u0015_E~}N @yu!V?zK\u0012,u+c\\?9c*kG09M1pp7#D\r\u0013[\nz`\tKd\r\u0002C\u0011Fq>\bINy@\u0002ySJfK\u000e,AHp\u0002\u0015\"s\u0012pz1t#\u0014\u000e\u0016\u0012\u0005^\u001ap\u0007(\u0019i\u0010BY'%n\flk\u0017 C\u000b~Tr(rKnq\u00179C\u0017ZS6:F:M\u007f7~n\r_hv86\u000eIh\u007f\u001aj4ik\f}T\r\u001dG/\u001ae\u001cea?\u001c_(x_\b.l#Y\u007f)\u001cs*LD5z07h[\u000b",
         "-?bcz(#6%k}3n7h*V\u00047\u001f)bXq\u000f7\t=\u007f\u0000/>\u001dh]\u007fv\u001d(ej\u00162m;z&)\")$XZ\u0002\u000e<*IQ\b\u0002m9dQ\b\u0018\u001e+dr\u00143;\u0018IR\u0010\u0005-%6^\u000e\u00118'OYpr=$X%\u001e4\n\u0006bt!t\u000f{C_\"\u0014c\tCR",
         "\u007f\u0005W\u0016Q#q\f\u0010\u001eV8<\r]_{|T\rA\u0010|\t \u00154\u001eP\u0019v\u000e47_\u0007f:\f\u0016b\n\"\u0019\u0013OwuaR\u001eHO\u000b*).Lh\u001fcQ\u0013\u0002VxU\u000f.J[\u0014v$\u0011\u001e\u0001\n \b4\u0012\u007f\u0005|\u0018\u0000\u0018\rtd/J?q\u0004Y\u0017\u0015/N\t^1\u0010\u0017\f\u001aA+*9V",
         "&[B7\u001eJ&[Uk\u0012E<\u0010Uu\u0012P;a\u0007/F\u0014",
         "@76\u0010]w@7!LQxZ|!RQm]\rp\r\b",
         "L\u001dM\f5KB\u0014\n\u00042P\u000f\u0015GE\t}\u0011\u0019\u000674Hd )\u0011\u0017CO\u0014')\u0013Fl4'/\fAxJ*\u0014\u001dne)%\"-F[\u0016U\u0019\u0018F\u0018M9Y5Qr\u0015\u0015X.CH\u0010&V\nnpL(SojD\u0016\u0015%\n|g\u000f\u0013#7\u0011\u00182\u0019$dgC\u0011U\u0004lGK7Q\r\u0016",
         float.class,
         "\u001fqa.E$\u0011x&&B?\\ykgY,D|8\u0014O\u0018J\u007f*q`\u00134X\u0015\u0007z$\u0017a\u0004wK\u0007\u0001%\u001b'Z\u0003'm\u0006\u0012U\u0001&y9\u0019[:\u001eS'\f_!\u001cq\u0001-K!\bn\u000b.B\u00034X\u000b\u0019j?CR92D=*]$.@\u001f\u001b\u007f\u0002\u0006z\t\u001bL\u001dsGr8$\b(e",
         "aw\\z\u000e\"awK&\u0002-{<K8\u00028|M\u0019gSr",
         "5+#\u001e\u000f\\ 7't\u0010A-%-\u0018\"\u0013j|zEu\u0013:;-M\u0013]<%+t",
         "i%.4\\\u0007#) d>\u0018~t\u000f+`2<c)\u001fo ,'.'n\u0010/\u0000&?W\u0011n\b\u00039WC?d\u000e\u001dO\u001d7`7&w\u0010\u0014#s<E#8%\u0013\u0000CM\u0010\u000164r4\u0013\u0003w\u001bN\u0011 7\u00013N:c\u001a\u0000\u001e\u000eE\u0011!\u001e`F\u001a\u0003\u001c\u0016cL815?aP \u0019\u0006\u0005Z\u0002\u001e*7?gU\u001dleOg\u0006\u0007<*&4\u0004CoX",
         "^x%H\u0003e\u0014t+\u0018azI)\u0014V9v(K\u0004g^{\u000ba\u001e]#r\t|uX$Y#Y4@#q f'g\u0004\"\u0000F\"\u001f^ !C\b\u0019;.*4\u0001\u007f;Y884K8&&X;I-#?y\u0006y-n\u0005]:fXu?Z}m\"d.czY\bo\u0005f/T\u0006V#g>&^t\u001bb}@\u0010r\u0005dD\u001a\u0002g\nuyM\u0001!X\u0005y\u001e\u001bq\u0017l*\u001c_\"e",
         "Vr ~P\\\tw+ga\u0000\u0004|=\u0007Q\u0006\rp|g\u0004ZR<A",
         "blH\u001b\">xe\u0010\u001c\u001ea%xr8Oo[iH$xei7G\u0018\u007fyG\u0005w\u001dR~U:\u0012\u0015c>E\u001fw\u0004Rbq=V\u0007WOf\u0011WC\u007fxt\u0006\u0016\u0005'{b\u0006\u001f'{AB\u0005l@Ex6)O'tiN\u000f_!N]S1h\u0013}Vr\u0011I!b_g*UG!BC5kxuv8+\u001e\b\"~`+.D}|f$\u0013\u0013~:4TB\u0018b\u007fb*\u001e\u0015/\u007f\t",
         "\u0012-lx \u000b[79c\\TN05e0f\u001a|l;f1Jvdn!\u000e\u001a10c\\",
         ">W%l\u001f\u00180@'.|M{\u00058\u001aCS.\u0012+77J\u0014\u00147?:q\nq9\r=O&G\u0016\u001a1A\u0015Ryd-Q\u0014\u0013\u0007\u0013Ef9q69Gfns\u001c?5l\u001dU\u001e\t\u0003K\u0005\u0019\b\u000e'g\u0010h\u001b\u0005#bk\u0019\u0017\u0012\"\u0012o\u0017\n\u0016=wjO\t'\u0005k3y\t-\fy'LxUA\u0010-G5<\u0012\u0012i\u0014G",
         "0Q5\u0004\blz];Tjs'\u0000)\u0010\u0007o1h>2\u0012RJt=\u0003\u0018];`8\u001a0m1`\u001f\u0006\u0001-[T\r*\tokn\u00134[&7P/\u0006-gVw76Vp4]9TUdHgo0/xO\u0010:S\u000f/B\\\u000f\u001a\u0003qFB\u0017Q\bYh\u0010dV\u0014HEj\u0013\u0015\u0004HypojVusC$W\u0001v5\u0011TWRle^=\u0004P(6,",
         "6G\u00131*G2ME;\u0017{\u0018^/QvB3ECZ*\u0010\"f!D(p\u0005A\u001a{r\u0011af\u0019rf\u0011\u0005fD`^r-x.=hp\u0015k\u0017kjM\u001e\u0018\u0014<YD\u0012A1z[S\u0005I#\\OR\u0003vOJSL\u001c\u0019\u001czeG`e\u0019]Go2\u001f/[WB\u0016a\u000e9WY<j>\u0000,\u0011&O\u0002nmTg\u001e~<tQ3VCkw\u0017a&",
         "\u0019|D[Dw\u0011|\u0013K hX0\u0004O\u001em\u000bC\u0012{\u0010n\u0019&=pnI&P'GMp7 \u0016d[4(p\u0007`}|5E\bb|h\nN\u0006YDB\u0014[\u0002BF`2z\u0016BR\u007f8y\u001f`nI8N7\\\u0019C\ne\u0019^pL\u0017y\u001d|An1Q'jA].$\u001a\u0011b5;\u007f8 \u001cn\fs\t\u001dKmJ!yMZvD`\u0016B\u001bb\t\u001c",
         "N\tb\u0019]i\u0010\r>\u0014<k\fN\u0005>mer_?\"Zo@\u00010\u001e]sn3\u0000\u001bpt|\fe\u0013A4l)\u0000\u0002phX\u000b!\u0001uEO' E]r]0a\u0003\u0005qK0h!YKk3\u001bFgr\u001f\u001f8!Vcg9('lWz\u0007\u001f\u0015_\\['>'@UN\u001c\"A\u0003Hj\u0003\u001c~\u0003e^\u0005`\u0018Mc@\u0003Y\u0011ReL\u0002#\u0002\fdGb5\u001e@uK\u001ci\u0013\ru \u000f#\u0005\frO\u0000b\u0011A\u000e",
         "N\u001bw@~\u007f[\u0007s*abV\u0015yFS2\u001aH.*=fK\u001ebA`iMJ\u001e\u0013~6\u0017\u001bbNysRu",
         "\u0016f?pQ9F!k},g\u00031tuPa\u0005\\1bM\u007fNfngFf\u007f",
         "\u0011a\u000b\u0004 \u000eNd\u0000\u001d\u0011TGd,\u0010aH.\"R\u0007\u007fFGqPC,4",
         "|\u0013\u001fPSf3Z\u0013\u00105q,\u0010\f\u001757\"\u0013\u000e\u001b\b`!U\\k\u000bg8U\u0007[^w$\u001aa",
         "tMVsZ<>AX#8#c\u001cNfY\"#wVpz8\n|s`\\6#zssa\u0001\u001d\u0000\nMr\u00046b}wT\u00187qP-\u0006\u001a\u0003{PcC\u00062n{Svw\u0015TiXt\u001dun|CZ4\u0017Sl~u{7Ps!j!3rY$t\u001d1tyLx\f\tMvMR)-Z^\u001d\u0001/.[Kv\\ (\u000f7![> @\nvXxr0\n%B(=YY'\u0006{O",
         "\u0013KkjIqK\u0019;*wzNDjQ\u0016bR~bW\u0010cCFh\u001bL&SKyu\rc\u0012\u001a\u0005\"\r'\u0014Ly\u007f\nbQ\"",
         "\u001b\u0018\u0015v\bRU\u001e\u000bp1QI\u000f\u000bv]c\u001dKQ,1\u000bO\r\f(WEI\u0013\n\u0011\bN\u001dN\u0005mUIX\u000bk",
         "u\u0019\u0000C\u0001a:P\f\u0003gidM\u00178\u001c7\u0015<\u001f6.~\u0003\u001e\u0003\u001aWI)\u001e\"(\u001dG7?\u0002\u001c\u0003ky,<!\u001dI/_OG&i\u0015\u0006\u001c?\\W\u0010<\u0003\u001cX],\u001c\u001e\n(tuQ:B\u0018E4\u001a\u00048,Ct:\u0006\u0007)t&\u000b\u001b\u001a)N\f\"2$\u0005By\u001d&H\u0004~\u0019;Nx\\42\b\u0002\u0016\u001dqsY~D\u0004t'\u0011C\u0013\u00072uaC@\u001db:\b\u0010BY1H",
         "#\u0002J[ND~\rL\u000f2Jw\u0017KW^x%P\u0012\u0000\u0003/%\u0000UW\u000bIk\u0006KQ2"
      };
      g = var4;
      String[] var5 = new String[44];
      var5[2] = "java/lang/Double";
      var5[4] = "java/lang/Long";
      var5[6] = "java/lang/Integer";
      var5[7] = "java/lang/Boolean";
      var5[9] = "java/lang/Void";
      var5[21] = "java/lang/Float";
      h = var5;
   }

   public interface MioContract0934 {
      boolean m$$wG7sq3djCjK5xbNQUPvPIoyfYGEaJs69YqK2HN1FfPyd3F1RSbALBtQTwkZ8GSSGOITXWB48XOV206EKIW5nFzqKlXFpxYxm7();
   }
}
