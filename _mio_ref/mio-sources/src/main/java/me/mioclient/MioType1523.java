package me.mioclient;

import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.CollisionView;

public abstract class MioType1523 implements MioContract0801, MioContract1416 {
   private static SpeedMineModule speedmine;
   protected final AutoMineModule m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq;
   private static int protectionSeed = -1380854587;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] k;
   private static final String[] l;

   public MioType1523(AutoMineModule var1) {
      this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq = var1;
   }

   protected boolean m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(BlockPos var1) {
      int var4 = 2030149021;
      MioType0162 var3 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$5xlgjPoqidTjXKu77FkZc12yVMbDUxIXVyBdGDzRUEeywTfoDQi2InqHEzWHBCEtHp5gtlONDVG6Wjp5nxGwzmReOA8gdudEp;
      if (var1.equals(var3.m$$3jp1lbQsDFC93cd6F5ZIkHe1fmNje9b1YYHvRwLCXnKprfxQUzCQeWNoz1AezIAWUeUJBHyQFtPu4Sda2vh3XvdGpubpj8gmx(var4))) {
         return false;
      }

      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var7 = -2098052334;
      BlockPos var6 = var1;
      SpeedMineModule var5 = var10000;
      if (!var5.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF(var6, var7)) {
         return false;
      }

      var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var10 = 1304536515;
      BlockPos var9 = var1;
      SpeedMineModule var8 = var10000;
      if (!var8.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn(var9, var10)) {
         return false;
      }

      MioType0042 var11 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$zeIXz31yiemkEsCRWBuwN66mwnkFUgnBdD7TsyBbCqqRz2ni6w9CpARkDpgiFhQTEA6xbzXh2ZX1k8ery9R8IRJSnP7aoVNj5;
      Boolean var12 = (Boolean)var11.getValue();
      if (var12) {
         BlockPos var13 = var1;
         List var2 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var13);
         List var14 = var2;
         if (var14.isEmpty()) {
            return false;
         }
      }

      MioType0042 var15 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$kIBmNCPxpMkI7QaKfFwMzcmbWROjrogFZURHMnXT0ggsqwAaYvTtAEGaKlpryqPGWN5tKpBbln1b8EMlHxi4esv4odqFTDj5g;
      Boolean var16 = (Boolean)var15.getValue();
      if (var16) {
         BlockPos var18 = var1;
         MioEnum0791 var17 = MioEnum0791.X8;
         List var19 = var17.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var18);
         if (!MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19)) {
            return false;
         }
      }

      int var22 = -151969583;
      BlockPos var21 = var1;
      AutoMineModule var20 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq;
      if (var20.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var21, var22)) {
         return false;
      }

      BlockPos var23 = var1;
      return MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var23);
   }

   protected boolean m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(BlockPos var1, int var2) {
      if (var1 == null) {
         return false;
      }

      SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var4 = (-738236648 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
      SpeedMineModule var3 = var10001;
      if (!var1.equals(var3.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var4))) {
         var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var6 = ((1013544808 + var2 >>> 5 | 1013544808 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
         SpeedMineModule var5 = var10001;
         if (!var1.equals(var5.m$$EYqaHxD2cVxaJKtYjW0A5SaIvUIMiFyVYl5WbxMRgDKWxKn4nroK0uDgrzoWRANqRjcN3GrK2tWsgFmEUyQk39moHG1C6gz5r(var6))) {
            return false;
         }
      }

      return true;
   }

   protected boolean m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(Entity var1, int var2) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Entity var3 = var1;
      Box var10002 = var3.getBoundingBox();
      long var4 = -4631501856787818086L;
      double var11 = 0.0;
      double var9 = -0.1;
      double var7 = 0.0;
      Box var6 = var10002;
      Box var15 = var6.stretch(var7, var9, var11);
      Entity var14 = var1;
      ClientWorld var13 = var10000;
      return ((CollisionView)var13).isBlockSpaceEmpty(var14, var15);
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      return false;
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2422774297698840577L,
         -5043481584770865957L,
         5092819554696520392L,
         5202619402285534586L,
         -3151788447085543275L,
         2062742084876820886L,
         9004175658366812192L,
         5771325709925357486L,
         1919931248662772879L,
         3689196175418062632L,
         -580151961945868485L,
         9173177981329274133L,
         7459619116054242246L,
         -7424660255905047211L,
         -8296570125969466629L,
         -5284152158728630979L,
         -9184415894073606916L,
         8754950422009213708L,
         8565501878535335567L,
         -4800320912418628014L,
         -7183956846841497993L,
         -5772608426150721205L,
         507026829966689824L,
         5843846595763536282L,
         6130777437565064422L,
         -5772675635640782714L,
         1176305702904514469L,
         -8267583050218641100L,
         -4376521350957142781L,
         -6844419835097666145L
      };
      c = var0;
      Integer[] var1 = new Integer[30];
      d = var1;
      long[] var2 = new long[]{4869530513876032799L, -8599708579374994617L, 8479158396720397065L, 283607595009556529L};
      g = var2;
      Long[] var3 = new Long[4];
      h = var3;
      Object[] var4 = new Object[]{
         "3\t7AZ\u000b=\u0000pI]\u0010p\u0001=\bv'))|@xR\u0011\u0001\\\u001f_#1\bHJ}\\h+}GJ5,[nX\u0006\n<\u001fqzz!\u0010\n\u007fkq+\u001c[lFq+\u0006(~FR7-\rMkr3\u001b\u001bp\u0014~-\u000f\u000ermySl\u000bqz\u0005=*<S@T\u0002j9.a\u007f\u0001\nU\\ar",
         long.class,
         int.class,
         "d/\u0018n\u0015\u0004d/\u000f2\u0019\u000b~d\u000f,\u0019\u001ey\u0015^s@",
         double.class,
         "lD>r_?lD).S0v\u000f)0S%q~{n\u000ba",
         "P(*J\u000f\u0004P(=\u0016\u0003\u000bJc=\b\u0003\u001eM\u0012hWZ",
         boolean.class,
         "PA\u000ees\b[N\u001f*\u0019\u000bOB\u0014a",
         "1*r7_*?#5?X1r\"x~cqi\u0000*\bw\u0017\u001a9\u00188Ls>\u0015\u0015\u001dA\u001c(\u000b\f;]\u0001o.1 d+k'h\u001bWp?=8\u0018\\\u0011\u000b\u001fj1F#1y09T)h}$kn\u001c\u0010~(\u0013r(n\b\u0017\u000f\u0001\u001d\u000e\tm>N-%\u0005\u001b\u0017\u000313.\u0018ky\u001c)\u00032\u001df",
         "F\u0012IFitF\u0012^\u001ae{\\Y^\u0004en[(\u000f[7%",
         "hjYxF|fc\u001epAg+bS1DxB<F`e|7`Eff\u007faF\u0019yAuH`:@gG=c<]\u0017Urn&^CP=\u007f?#d\u007f\u007fF=VmxHI\u0004,{bp|9sizc9\u001e\u007fxI3y\u001acX}}f6x^}_~\u0019]|]g;\u0006l\\DWg\u0016Fh",
         "\rm}JY\\\u0006bl\u0005>D\u0002~jI\u001bU",
         ":\u0005~?uW1\nop\u0019T?\bm?5",
         "A&K>$D_.QqFXX3",
         "dk;6|Wjb|>{L'c1\u007fGShm{>$^9z#lfBB@T\fvtYCt\",S`_|\u000fXrX<D\u0003R``ex6WUqi`7ZJPiW\u001cXUSw \u0016zwM\\X=%Jydpi%]OA&8vbC=d!z{D>\\9W@Ehv\u0014@",
         "?\nr\u0014Qa1\u00035\u001cVz|\u0002x]Wy*\u0018dI\nT9'/\u0017}~*\u0003*\u0001\f|&W?:vA(.\u00190LK1\u0003:\u0000Al\u0010\r\u0004NQ?1\u00003\u0013[`#_1<z?`\u0002\u001d\u0015|`c\u0004\u001aMso\u0002\u0001)\nJy\u001d'\u001e;SD3:l\r\nFcV.\u001cBY*\u001575K",
         "\u000b| H 9\u0005ug@'\"Ht*\u0001\u001c2\u0007ICv*2\u000f\\_Aq\u0000\u0005`8G<\u001c\u000bV<@,\u0007UlVA\u000e96IBC~35p>u|\u0017\tnTQ#f5H[f.d4v9L,\u0002\u0016*VN'\u0013\"H6B>,\u0002a<N\u0002:^QJv?\u000e\u0012rabyn\u000e(:h\u0003",
         "\u0000\u0002!v ;\u000e\u000bf~' C\n+?} \u000b\f@u1.&\u0013Z\\\u001a\u0011\u0006\u0000zk\u0003745dO;.&\u0005M+\u0004\u0005\u0014UAX|=\u0002%B)\f<:Rc^\u001f\u001c*\u000bEx\u001b1\u001f\u0000c*\u001a;<5Jw<?\u000e3xT\u0001a^Q~h\u0004\u001e/7=s\u001f\u001b\u001e\b>c\u0010\u0005\"!]r\u0001",
         "*\u001f<\t\u001e\f$\u0016{\u0001\u0019\u0017i\u00176@G4\t f>D\u0002\u0002\u0010+\u0013DZuHz\u000f;\u0019-\nF*!\ft?Z#?\u00135\u001da*\u0004\n>7^\u0007\u001e.\u001d\ny\u0011-\r\u007f\u0012\"\u0017C\u000b\u0003\u0016 5\u001663.TP6\b\b\u0019v\u00141Q\u001d)J!/3\u000e\"+\">(\bB$\u0003\u0006\u001b*\u0015u-\u0013",
         "XeS\u0015R\u000fSjBZ3\u0001XaF\u0000",
         "O\fG'\u001aZE\rSy!N\u0018\bH}M|LL\u0011 !\u0011\n\u001dPe\u001eL\u0017\nO\u001a\u001bT\u001c\fW%FI\u000b\u0013( ^B\r\u000b\u0017}CU\u0012t\u0012bN\u0016N\u0005\u0018cZHu",
         "\u0013\u0004\by'yJ\u001fV|\u0018u\u0001R?J'Zt  |_p\u0014\u001b\u001agV`OG\t_xU\u0014\u0002\u001awx(G8<vA/\\\u0005\u0017ZiTv\u001a#<Jp\u0016'#}dQn<\u0002wVy`87|`a\u0016.\u000eJW{u0%Hhz\u0010.\u0005YI)p\u0017\u0004jsOw%-@c/C;\u0001\u0006'y_\u0003\u0018lvo\u0015\u0013g?es\u0014\u0005\u001fzw J~[vvr\u0012C\u0019{dy-",
         "h'<QqW)$0\u0011\u0011\u0003t6\u000e-@\r\n'41w\u00078y;\rp\u001b\u0016K\u000b\b]\u001c\u0004tn\u0000l\\\u0014Q\u000b\u0011]\u0000 s*\u0012X-7_+Vp\u001a%Hj\u0010(\u00193Hc2t#\u0013K\u0010UJ\u001agg32{\u000b\u001fA#4A?\u0002\u007f\u0014\u0006r4#_54m=6d)R. \u0012{\u0017m!\u0017(y\"\u0015t\u001c6tRQa\b:%o\u0013l\u001a1\u001a",
         "Ipw0s;\bs{p\u0013oUavV]V\u0015!P7|U0-P=#H<\u0014DPQC\u001e(ytw{\u0016\u0004)ElRA=GStI\u001e\u0017%}*p\u0003sSfIu:&bqu0\u001d\u0012gr*h+\u001c!m*{35RGQ1\u00196VwSA$5TPLIIvA7xwC\u0000P\f,c\u000b0ff}uA \u00190cd\u001br$rnv\u0010M",
         "7\u0002:~?Qn\u0019d{\u0000]%T\u001abzhP1\u0017\\F\u007fiD\nkz@B\u001f1mIhX>o;MATD+ZFJl&\blDhX);n8{MG\u001flb|m\b\n]F\u0003c\u0016\u0012Bd_j\u0000\u0015b;u{!\u0017BqcBA\u001e`bQJ\u0018lf\\|9<+H0\u0000V<\u001b\u0001?Q{\u0005*knG1\u0015U8}[0\u0003-}o\bnxiqnZ6E+||Q\t",
         "a.\u001aP\u0000C=0YB?\u00147,APV\u0018\u000e\"A@R~l;K_\u0000C.6YT?",
         "\u001ev5\u000b&;Gmk\u000e\u00197\f \u0017%`;`|\u0016Nr\fPe\u00187e\u0003BSb=$\tIM$)X\u0017AB+*H6\u001dS0\u0004\\\bO@\u0019+i\u0011F0<\u000e~\u0011\u0018q\u0016\u001bc GS\u0000=_+zn12\"\u001dZO`\bF)OB?9D#yoaE|5`Cc?'=R1 t /C5!\fe=\u0010kZKp ]s0\u001afjM\f",
         "\u00063_zPC\u000efH\u000bi:NXbjP\u0011U4i6\u0002\u0000vVw4b'QmHn\u0003CvnAz\u0003'v3SB`\u000fhY\u000etb7{`Xv_<\bc\u000fEV0QFIGA'YToS@!f8yO^>\tkIyUBunn[}\u0010\u000fXhKP4qy\nKK\u001ezI3u]\u0005NqH7X\u000060Nh\u0002\u0005Nu\\;\\~",
         "'Fg,\u001a54Fx(%n50\u007f+Y~NAj=G0s\u0003g/L\u000f",
         "\u0017ju%\u001b\u0004\u0015zd-~\u0004R&BV\u001e#\u0011hMrD\u0001/:^'\u001d3\u001aMefB\u0007D6lZ2&$UK@\u0002-NG;!\u001dXNmH]\u0019\"\u00022Zv\u0001\u000e\u00012]y9\u001b:A:g4\u0000@ok!\u0000%&ta\u007f\u0004:27jD\u0012$OnUD>=$QCF9%8aC\u001dA\b\fwxw\u0010\u001eFg\u0007tE\u001c\u00015=gE\u0003\u0005\n",
         "{$\u0013G0\u000er\"[[_T=eGz\u0013I/wMO.hM%na9A_\u0019S\\&u*8y]\u001ehH jX;\u000eT*eVc|.\u0015\u0014\u00060mI\u0014\u0013t\u0003xW,dF>\fr\u0015\u0012q\u0014@/\rfR\u001ews9\u0016\u0007=|T2ST\u0001mX\u0007\u0015\u0006\u0018C)qT\u0000\u0016w].u?`Xc4VU1N)$)VdLnv\u0013EdSjI",
         "G2$/\u001dXV 7>w_\u0001a<\u0010O\\v,8\u0018\u001bCF#}-\u000e}cv,=\u0006wD&\u001f`\u001a\u0007Hwuc7xT\t\b;\u0006SM\u0016\"0\u0018\u0003f\u000e}\u0005&\n\\\u0010\u0004\u0012Oa\u001d(\u0007\u0018(vm\u001d~0\u0013f\u001d\t,\u000f\u0011g\u0015\u000e\u000elIbf\u0012?b\u0011EK&':\u000e\u0005V\t8]HS_0:7\u0019E\u0015 Ed\nY\u00146=!\u0018\nJMy-\u0019X\u0012p; \u000bS-",
         "O.8\u0005*u\u0016)5QI+\u0019-4\u000f%\u0019IanYIt\f>iS8~\r*7h",
         "1\u0018\u0001pC$h\u0003_u|(#NWUM\u0012b\u0000\u000bn:\r@!VO81aZTT\u0018\r3&)26sp\u000b\u0017~M\u0003L>U_$sc\u001071&\u00035\u001b<L:\fA\u0013$n7}q,\u0012I\u001c\u0001H\u0013\u0014o& \u007f:TV\u001drk8!N\u00133}>\u001ej9rv\u0007$p%\u0017a\",\u000fE0l[\u0015w\u0000\"?\u0005n0\u0015?r\u001d\u0004a\u0003ubb",
         "*qhvNcv}-|4:{p1pX\b+6l)\u0005_-s=zWdtt0.4encl,Eoow2\u0017\b/xnn*J\"jeQ",
         "H\u0015$T\u001c\u0018\u001bW|\u0003%\u0005\u0011J*xD\u001d\rp\"~B\u001c\u001cH(2[\u0007\rT=I\u0019\u0002\b,\u007fML\u0019\t\u0013\"P[\u0006v",
         "\u0016\u0001wX.N\u001e\u0000~ZDTV\u0011&\u0001<\b\u001eWD\u0018\b\u007f1\f&\b(\u000f4\u0000O\"'q\u0017\u0004s\u0006\u0002S\u0017\fwZ\u0015`:CG\u001c\u0000z*[^\u001b>_\nd@\u0011\u000fh\u0017b[\u00046\b3Po\"\rn'P@!\u000eq\u000bdS\u001f\u001cLFfq\n~O\u001a\u0006M\u001d(~\u0002@w\u001b&\u0001\u0015Xmc}L\u0019\u0004f\u001b8^JZ\u001d\\-C\u0007Bw\r;\t\u0017=",
         "8{V: v5f[)O}9zl-+o9\u0006^55i;7\u000e(%vT"
      };
      k = var4;
      String[] var5 = new String[39];
      var5[1] = "java/lang/Long";
      var5[2] = "java/lang/Integer";
      var5[4] = "java/lang/Double";
      var5[7] = "java/lang/Boolean";
      l = var5;
   }
}
