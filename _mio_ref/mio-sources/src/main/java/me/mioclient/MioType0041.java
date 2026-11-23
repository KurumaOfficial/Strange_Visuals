package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;

public class MioType0041 extends MioType0846 {
   private static final List m$$OwpYSQ7RQJ9sMqp943sLsacb3reo1HEpRp0ssL348pChib2ZSPN88ZfDefZYcZGP8FTnvUSbILv5jJiGFcrZJakNwPsSh3f7F;
   private static int protectionSeed = 224465;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] k;
   private static final String[] l;

   @Override
   public MioType0426 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      AntiPhaseModule var1, PlayerEntity var2
   ) {
      int var6 = -1214366769 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1;
      PlayerEntity var5 = var2;
      MioType0041 var4 = this;
      MioType0426 var3 = var4.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var5, var6);
      return var3 != null ? var3 : super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2);
   }

   @Override
   protected Box m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(BlockPos var1, Direction var2) {
      List var5 = m$$OwpYSQ7RQJ9sMqp943sLsacb3reo1HEpRp0ssL348pChib2ZSPN88ZfDefZYcZGP8FTnvUSbILv5jJiGFcrZJakNwPsSh3f7F;
      Iterator var3 = var5.iterator();

      MioType0717 var4;
      Direction var10;
      Direction var10000;
      do {
         Iterator var6 = var3;
         if (!var6.hasNext()) {
            return new Box(var1);
         }

         Iterator var7 = var3;
         var4 = (MioType0717)var7.next();
         int var9 = (~(-1465940886 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
         MioType0717 var8 = var4;
         var10000 = var8.m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(var9);
         var10 = var2;
      } while (var10000 != var10.getOpposite());

      int var12 = ((int)(d(32416, 6141749580238218237L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
         | (int)(d(25951, 847965397990111240L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      MioType0717 var11 = var4;
      Box var15 = var11.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var12);
      BlockPos var14 = var1;
      Box var13 = var15;
      return var13.offset(var14);
   }

   private MioType0426 m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(PlayerEntity var1, int var2) {
      int var6 = (1594273564 + (~var2 & protectionSeed) ^ var2 >>> 3) - (protectionSeed << 2);
      PlayerEntity var5 = var1;
      BlockPos var3 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((LivingEntity)var5, var6);
      BlockPos var7 = var3;
      BlockPos var8 = var7.up();
      if (MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var8)) {
         MioType0406 var10000 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
         int var9 = (43740744 ^ var2 << 3) + (protectionSeed >>> 8) ^ var2;
         int var12 = Integer.reverse(var9) - protectionSeed;
         BlockPos var11 = var3;
         MioType0406 var10 = var10000;
         if (var10.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var11, var12)) {
            BlockPos var13 = var3;
            List var4 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var13);
            int var14 = ((735201945 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (735201945 - (protectionSeed ^ var2) ^ var2 + 31) << 19)
               ^ protectionSeed + 17;
            if (MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var14)) {
               Direction var16 = Direction.UP;
               List var15 = var4;
               if (!var15.contains(var16)) {
                  return null;
               }
            }

            Direction var10003 = Direction.UP;
            BlockPos var17 = var3;
            BlockPos var10005 = var17.up();
            Direction var20 = Direction.DOWN;
            BlockPos var19 = var10005;
            MioType0041 var18 = this;
            return new MioType0426(
               var3, var10003, var18.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var19, var20)
            );
         }
      }

      return null;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long d(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 7517) & 32767;
      if (h[var3] == null) {
         h[var3] = g[var3] ^ var1;
      }

      return h[var3];
   }

   private static void b() {
      k[0] = "OSb(\n`OSut\u0006oU\u0018uj\u0006zRi$4S1";
      k[1] = double.class;
      l[1] = "java/lang/Double";
      k[2] = "1\u0011L<9w1\u0011[`5x+Z[~5m,+\n$a";
      k[3] = "a\u001bKBy\u0004o\u0012\fJ~\u001f\"\u0013A\u000b@[a;\u000bv\"\u0005~8\u0011\u001b!.4\u0006)K!!B;\u0017n[\u0005B)\f\u001eU\u001buOWi%2B\f\t]y=u\t]Fz[H34\u001bH8vL#Bb[I\u00170e!?C\n\nZ\"3Z\u001a\u000ffeY\u007f\u0004\u001cw\\\ft7\u0010ff\u0006YG2y]";
      k[4] = "\u0001B<\u000b\u0006j\u0001B+W\ne\u001b\t+I\np\u001cxz\u0016^3";
      k[5] = "\r\u0017e\nI\u0016\u0003\u001e\"\u0002N\rN\u001foCe:\u00177.\u000bkO/\u001f\u000eTL>\u000f\u0016\u001a\u0001nAV5/\fY(\u0012E<\u0013\u0015\u0017\u0002\u0001#1i<.\u0014- b6\"E>\rb686,\rA*\u0013\u0013\u001f a.%\u0005\"_m01\u0010 &jNR\u0015#1\u0016 \u0014\"\u0001\u000bG\u001fT'|*l\u001c4K\u000e*a";
      k[6] = long.class;
      l[6] = "java/lang/Long";
      k[7] = int.class;
      l[7] = "java/lang/Integer";
      k[8] = "tBrp\u0015\u000bjJh?w\u0017mW";
      k[9] = "`$%&\u000eDk+4ioJ` 03";
      k[10] = ",J&sM^'E7<']3I<w";
      k[11] = "\u001a8$\u0019\u0005g\u00141c\u0011\u0002|Y0.P)|:\u0012l0/_4\rX\u0007$K\u0014\tP@\"x 83?/J\u0013nn\f8g!.`=*}2\u0005{\u0001\u0016e%0x\"%Y\u0011n`\u0002\\06\f[: K3\u000f]3\u0015>!lb-!\\\u0019.9\u0013\u001fc:+ZC\u00061;n3\u001f\u000eY31k\u0012\u0018";
      k[12] = "kxi<y\u000bkx~`u\u0004q3~~u\u0011vB/!'Z";
      k[13] = boolean.class;
      l[13] = "java/lang/Boolean";
      k[14] = "Fn|Z|eHg;R{~\u0005fv\u0013~al8cB_e\u0019d`D\\fOB<[{lfd\u001fb]^\u0013g\u0019\u007f-L\\j\u0003|yI\u0013{\u001a\u0001^fQB\u0018tWafM!\u000eA{^x\u001cQScM=;]BP\u001d}?AbdSb\u0013Zddqz<\u007fFDI?#Nf]yc3dR";
      k[15] = "98U\u0011$\u007f71\u0012\u0019#dz0_X\"g,*CL\u007fJ?\u0015\b\u0012\b`,1\r\u0004yb e\u0018?\u0003_.\u001c>59U71\u001d\u00054r\u0016?#K$!72\u0014\u0016.~%m\u00169\u000f!f0:\u0010\t~e6=H\u0006q\u00043\u000e\u000f?g\u001b\u00159>&Z5\bK\b\u007fXed\t\u00197G,'\u00100>";
      k[16] = "\t\u0002b*B}\u0002\rse%\u007f\u0017\u0006s.\u001e";
      k[17] = "Qj3\u001cLW_ct\u0014KL\u0012b9UfthIlE\u001do^Eu\u0004\u0016[t__!}~MIdCWn\u000b\u007fz:o\tZZe&kTE>p\u001dqmmLZ=Iafw)\u0012V\bZvd'AsjYi\u0002\u0016\u007fEz[;lOJkv!rKrEy\u0015VqpniB}TYZeA\u0014";
      k[18] = "\u000fVc\u0006\u0013\\\u000fVtZ\u001fS\u0015\u001dtD\u001fF\u0012l&\u001bN\f";
      k[19] = "/\u000biiZ%!\u0002.a]>l\u0003c \u0003\u001f\u0006*\u0016LYy-\\\u001f=X?\u001aX\u000eKC'\u0018\u001c\tlR\u0000\u0018Z5or,\u00179\bm}\u0002:Yw@\u000b!;\u0000\u0012Na\u0005\u000f\u001arV]\t\b_wsgy#\u0001~nK'.\u001d\u000b`d0s)uF\u0005/8&\"]\u0004\f{\b.a~xt\u001c\u001dny";
      k[20] = "Xnp)=WXngu1XB%gk1MET64h";
      k[21] = "y\u0018PFN\u001ay\u0018G\u001aB\u0015cSG\u0004B\u0000d\"\u0015^\u0016D";
      k[22] = "fz7zu#hsprr8%r=3Z\u0003@-KmK Dpq{q\t@TtcT\ng.in,\u000eNM`&s\"@sQq]\u0001D|o\\~+=tP_n)GfP~w8FXmTV.im(zN?`n) K-DwQ$_-LuRRu\u000byO\u007fFK\u0015CW.B-";
      k[23] = "v5\u0013.QUh=\ta6Ty&\u0004;\u0010R";
      k[24] = "\u007f)~jb,\"&nm\u001c/)8o`p\u001d}|6:'J\u007f)~jb,\"&nm\u001c";
      k[25] = "Q\f\rzD&\u001b\u0004Y\u007f(3GOZ\u007f\u0018\u001d\u0007\u0001w\u001bWf\u0012\u0002\f9L'\u0001\"T\"B63\u0011s\u007f\u0014\b\"9\u0004<f2;\u0000\f\nO\rS\u0013\u0004$\u0014:2(\b\u007fo(\u0019\u0013\\xp\u0006[%E,\u0018k\u0011\u0000kz\u0014\u0019\u0006)N\u000eGi\u0014\\K*K\u001a\u0014\u0004J9t0\u0013\fd\u0006Y6\u0014#~C\u0015i\u0002\\O9Vg\u0016^5.H=\u0016\u001cH?\u0010$\nc";
      k[26] = "\u000f\u0015o\u007f_+\u0000\u001eya<#OCyxs\u000b,0)lu;-_XABv/WEfS|)/g=~\u0019Z\tiT\u0007\bS\u001eS}F\u0003>-g4\u0001\u00012>J\u007f\f='&jT\\\u0005\u001fR~kgw\u001f\u0006Xz`-\"-w\\e\u0019$/_gx(%,w}@\u0003\n.P^ZyRVr\u0005Q9\u0018\u0002qcU7\u0012\u0013\u00158\u0003/\\\u0015o{\r;^o{aM&\u0007_p4[-c";
      k[27] = "Sk1\u001b\u0015/B3(\u0007j7Sw:\u0001\u0006\u0005\u000f:dfZ>\u0003h$\n\u000f,YyZ\u000b\n9Ct'\u001aR _\u000b";
      k[28] = "C^\u0016\u0019\u00038\u001dY\u0016\u0002laAJ\u000feR6\u001dAI\u0018\u0014m\u0012^s";
      k[29] = "4n\u000ba\u001e~g=\u0015-~w(r\r\u000f\u001d,D\u001dE\u0003&x}>%\u0001\u0004C\\\u0004\u0010?%^v2\u001b`DYB7I\u0003\u0019B{>\u001f\u0013\u0005I\\\u001f:'\u0001@d\u00030\u001f\u0004JA7\u001c\u0018\u0019m{\u0017\u0015\u0011\u000fh?\u001a.\u0012']ue:\u0010?No3\u0010%\u0005\"F`2\u0004BTi\u000e\u0010\rOy^1,_N~9=\u000b3\u001blc,ubA{;$\u000f!Oo9^D>N-\u007f$\u000b<\u001fv\u0004";
      k[30] = "0\u001aG=\u0000Z/\u0013J\u0007X\t.\u0011BkjUoM\u001c\u0007B\u00002\u001aYj\u0003\u0018?qZc]\u000f.\u001c\u001b{Pd-\u0015ElA\tl\rH\u0007B\u00002\u001aYj\u0003\u0018?qZc]\u000f.\u001c\u001b{Pd-\u0015ElA\tl\rH\u0007\u0004\u00152J[6\\\u001c+\u0001%";
      k[31] = "8\u0018\u001c3\u0010O?\u0013\u0015v-\u0018b\u0007\u000e\"L\u0015~aLz\u001c\b?\u001c\n!\u0013\u0017\u0005P\u0013{\u0012\b\u007f\u001f\u0011*Is";
      k[32] = "I\u0018AJ2 N\u0004\u0011\u001d\\/\fX\u0007_=.L3\u001fI\u001e4e8:Y8:L>:J\u0005\rrDCt\u0016\bY&4N0\u0014X5\u0019\u0014b\u0016l?\u0019Z'\n]*2j\u0012{z\u0010 a\u0010\u0011\u001a*5z>8x\u0017%G\u0011wX\u0014:\u0018\u000e-\\6\u0010\u001d\u0010\u0011^00u\u001c\u0000f\t?t6%B\u001e\u0017$l&\u001d\u0017\u0000H94G\u0006~\u0015=z\u001f\u000f\u0004Z?+Dt";
      k[33] = "\u000exj:\u0003uDp>?o`\u0018;\u000eC>nf*4_\tdTt;c\u000exzF\u000bf#\u007fhynn\u0012?x\\\u000b\u007f#cL~*|&N[R+8\u000eyIEj~Vz_Ec\\\n@\u007fF\u0010;4y\u000bj3\\\u0005hsL#Z?\\nr\u0014h\fWOR5Z\u0013^Zi)<PC~v\u0017\u0003ThEz,e\tgU}R:\u001ee\u000ficb\u0017|D\u0017hlW<Xg\"d\u000394";
      k[34] = "TJqIH3\rRj\u0013q\u0002+ME'\u0010;\u0000V),Li\u0011uK2N\t6Rp\r\u0014hRus\u0004\u0000h6u.\u00168\u000b\u001ekDK\u000e\t&x}\u001d\f4-\u000b~J?=!R[\f=*6ZI*)+0e%<55/\nv\f\u0003>Svs+!\u0016\u0001\fE-1;%rdO1 \u000fyTvM?S\trO\u0014lT\n\u0014KN9POn\b@-R5";
      k[35] = "8]\u0015.\u0006\u007f?V\u001ck;$k$Eg\n8?Y\u0003<\u0005'\u0005\u001aJg@yx\\\u0011h_C;\u0015J-\u0001>}NE2;}4\u0015\u0000lF;o\u001a\u001fV\u0005r4_A+C);@{h\nr~\u001e\u0006.Q}a$F/U;8\u0018A$\\~\u0005";
      k[36] = "\u0007V\ro@G_O\u0001w$OB\u001cBSaTSUy7\u001bh.}W4Nn\u0002al4kq4Y\u0000m\u001cW\u000ezT1@{(\nUi]J7Pyb\u001fF-\btMHG\u001ezbEGz?T\u000b_i[\u001e~W~\u007fs!yjKiK2h\u000bn\u007fLT@YiNnU[k|Ut\u0010pT\u000e\u0019\u0015\u0007\u000fJtZ\u001b\u0013\r0?E\u001aQKJpGK\n0";
      k[37] = ")n\u0006h?vwi\u0006sP)/q%y 5F;\u0002$o2<t\u0000u4I";
      k[38] = "\u00116{1>(I/w)Z T|(\u0015\u0016=Fn\" +\u001c$<\u0001\u000e<56\u0000<3#\u0001C!\u00162\u001b\u001c!9\u00057>z=3\n9f\bG\f{i5\u0019 \r|\u001b\u0006\f>5\u000b);x\u001b\f}\u001e\u00114F\u0014\t=\u001b\u0003\u001a yh8\b=+<;\u0004\u00191\u001ezi\u001d7@h;o\u0013\u000347\u001aPj)E38<?;\u001f\"Fm#+\u0000mzj(\"EP";
      k[39] = "5Yo\u0004\bQ`K5\u0015vXhI2\u0000\u001aj<\rjWJ=5Yo\u0004\bQ`K5\u0015v";
      k[40] = "IG\u0013\u007fn\u0015R\u001c\u0018#\u000fWN\u0002\u001e5t@#AL&0WY\u0002B22-\u001eC\u001apuW]M\u000er\u000f";
      k[41] = "TMWu}y[G\u001d1Cl\u0013\rEK82b|ME\n{t^QisL^^p[9B@\u007fPo'n\u000elnR9LX\u001f\u001d4\u0002lbFNLxRg|Qo|X[\\Ly\fq\u0002\u0011h1<@CZVK\bF\u0003zTt\rqQKIi\rK{b`W!G\u000e]t; {n{\u001c\u000b/0[XC:&m\u0007^,6|`\u0000[Vurt\u0002!\u001cg~jAMIu${?";
      k[42] = "rc{z\u001f\u0001v<|<o_*=~\b\u000eG6\u0007v\u000e\bF'?|BSTqgw{\n\u0007vd\u0011=\u000b[&'||\u0013VM";
      k[43] = "EF]\u0010\u0017\nBMTU*W\u0004RI\u0001VQ\u0002?\\\fOJ\u0017\u0000\u0002\u000bOQx";
      k[44] = "T&J6\u0004\t\u001e.\u001e3h\u001cBeIV\u000bC(0\u0019d72\u0011)OR\u0015HT\b>7\u0002=5*\u0014~\u0002+^\u000b4>\u0015\u0013\")Oc\u000e=20<K:\u0016>\u000fJ11F*s\u001f33B?.\u0019K\n0>2 5-?!\n\u0002s+\u0015\f*;k-\u0012.q8t2\u00023,KA!F\" 8\u000fUF\u0007v\bu\u0016H\u0013tr4\u0005\b\u00037\u0014i\n\u0018\u0004I";
      k[45] = "hPh-BGg[~3!O(\u0006K7jHAwX\bAwgw{)Zm:v\"\u0013BOepb4fX=tK\u001b\u0011dDTO3B@EzI5\u001eCIn~\u001cn\u0017I\u0010);Gc`[t,DdKm*gJt`Mcn\u001dzmQVopkHu@\u0010~Z[\u0017K\u0013\u001bmYK\"W\u0011F9Il;DTcX\u0012lL[iTt1CKn*\u007f7JW{WnoSK\u0004";
   }

   static {
      long[] var174 = new long[]{
         7150537802873125893L,
         4575464476599787117L,
         1022538309188506813L,
         2852379918107716616L,
         6532986028638406345L,
         4722342300160945062L,
         -5921412925861729317L,
         -708380483945348620L,
         6932714314356620551L,
         -6166529820617585223L,
         -312134340048995866L,
         -1132174511939767167L,
         6517546520942588320L,
         3892708498659805869L,
         -6969514872065042149L,
         -5684437300626892585L,
         850434898461289531L,
         3227071579606239243L,
         -2582387400504270005L,
         6062269828631515596L
      };
      c = var174;
      Integer[] var175 = new Integer[20];
      d = var175;
      long[] var176 = new long[]{
         6141749580238175053L,
         2545150142297810759L,
         5064822318286357278L,
         3962333191872871646L,
         6546176597888693788L,
         7654896179246083644L,
         8577009034330706559L,
         9053651431230262797L,
         2686719723360068510L,
         2490312864771729662L,
         847965397990048734L,
         330499926744555803L,
         1382571065672207583L
      };
      g = var176;
      Long[] var177 = new Long[13];
      h = var177;
      Object[] var178 = new Object[]{
         "OSb(\n`OSut\u0006oU\u0018uj\u0006zRi$4S1",
         double.class,
         "1\u0011L<9w1\u0011[`5x+Z[~5m,+\n$a",
         "a\u001bKBy\u0004o\u0012\fJ~\u001f\"\u0013A\u000b@[a;\u000bv\"\u0005~8\u0011\u001b!.4\u0006)K!!B;\u0017n[\u0005B)\f\u001eU\u001buOWi%2B\f\t]y=u\t]Fz[H34\u001bH8vL#Bb[I\u00170e!?C\n\nZ\"3Z\u001a\u000ffeY\u007f\u0004\u001cw\\\ft7\u0010ff\u0006YG2y]",
         "\u0001B<\u000b\u0006j\u0001B+W\ne\u001b\t+I\np\u001cxz\u0016^3",
         "\r\u0017e\nI\u0016\u0003\u001e\"\u0002N\rN\u001foCe:\u00177.\u000bkO/\u001f\u000eTL>\u000f\u0016\u001a\u0001nAV5/\fY(\u0012E<\u0013\u0015\u0017\u0002\u0001#1i<.\u0014- b6\"E>\rb686,\rA*\u0013\u0013\u001f a.%\u0005\"_m01\u0010 &jNR\u0015#1\u0016 \u0014\"\u0001\u000bG\u001fT'|*l\u001c4K\u000e*a",
         long.class,
         int.class,
         "tBrp\u0015\u000bjJh?w\u0017mW",
         "`$%&\u000eDk+4ioJ` 03",
         ",J&sM^'E7<']3I<w",
         "\u001a8$\u0019\u0005g\u00141c\u0011\u0002|Y0.P)|:\u0012l0/_4\rX\u0007$K\u0014\tP@\"x 83?/J\u0013nn\f8g!.`=*}2\u0005{\u0001\u0016e%0x\"%Y\u0011n`\u0002\\06\f[: K3\u000f]3\u0015>!lb-!\\\u0019.9\u0013\u001fc:+ZC\u00061;n3\u001f\u000eY31k\u0012\u0018",
         "kxi<y\u000bkx~`u\u0004q3~~u\u0011vB/!'Z",
         boolean.class,
         "Fn|Z|eHg;R{~\u0005fv\u0013~al8cB_e\u0019d`D\\fOB<[{lfd\u001fb]^\u0013g\u0019\u007f-L\\j\u0003|yI\u0013{\u001a\u0001^fQB\u0018tWafM!\u000eA{^x\u001cQScM=;]BP\u001d}?AbdSb\u0013Zddqz<\u007fFDI?#Nf]yc3dR",
         "98U\u0011$\u007f71\u0012\u0019#dz0_X\"g,*CL\u007fJ?\u0015\b\u0012\b`,1\r\u0004yb e\u0018?\u0003_.\u001c>59U71\u001d\u00054r\u0016?#K$!72\u0014\u0016.~%m\u00169\u000f!f0:\u0010\t~e6=H\u0006q\u00043\u000e\u000f?g\u001b\u00159>&Z5\bK\b\u007fXed\t\u00197G,'\u00100>",
         "\t\u0002b*B}\u0002\rse%\u007f\u0017\u0006s.\u001e",
         "Qj3\u001cLW_ct\u0014KL\u0012b9UfthIlE\u001do^Eu\u0004\u0016[t__!}~MIdCWn\u000b\u007fz:o\tZZe&kTE>p\u001dqmmLZ=Iafw)\u0012V\bZvd'AsjYi\u0002\u0016\u007fEz[;lOJkv!rKrEy\u0015VqpniB}TYZeA\u0014",
         "\u000fVc\u0006\u0013\\\u000fVtZ\u001fS\u0015\u001dtD\u001fF\u0012l&\u001bN\f",
         "/\u000biiZ%!\u0002.a]>l\u0003c \u0003\u001f\u0006*\u0016LYy-\\\u001f=X?\u001aX\u000eKC'\u0018\u001c\tlR\u0000\u0018Z5or,\u00179\bm}\u0002:Yw@\u000b!;\u0000\u0012Na\u0005\u000f\u001arV]\t\b_wsgy#\u0001~nK'.\u001d\u000b`d0s)uF\u0005/8&\"]\u0004\f{\b.a~xt\u001c\u001dny",
         "Xnp)=WXngu1XB%gk1MET64h",
         "y\u0018PFN\u001ay\u0018G\u001aB\u0015cSG\u0004B\u0000d\"\u0015^\u0016D",
         "fz7zu#hsprr8%r=3Z\u0003@-KmK Dpq{q\t@TtcT\ng.in,\u000eNM`&s\"@sQq]\u0001D|o\\~+=tP_n)GfP~w8FXmTV.im(zN?`n) K-DwQ$_-LuRRu\u000byO\u007fFK\u0015CW.B-",
         "v5\u0013.QUh=\ta6Ty&\u0004;\u0010R",
         "\u007f)~jb,\"&nm\u001c/)8o`p\u001d}|6:'J\u007f)~jb,\"&nm\u001c",
         "Q\f\rzD&\u001b\u0004Y\u007f(3GOZ\u007f\u0018\u001d\u0007\u0001w\u001bWf\u0012\u0002\f9L'\u0001\"T\"B63\u0011s\u007f\u0014\b\"9\u0004<f2;\u0000\f\nO\rS\u0013\u0004$\u0014:2(\b\u007fo(\u0019\u0013\\xp\u0006[%E,\u0018k\u0011\u0000kz\u0014\u0019\u0006)N\u000eGi\u0014\\K*K\u001a\u0014\u0004J9t0\u0013\fd\u0006Y6\u0014#~C\u0015i\u0002\\O9Vg\u0016^5.H=\u0016\u001cH?\u0010$\nc",
         "\u000f\u0015o\u007f_+\u0000\u001eya<#OCyxs\u000b,0)lu;-_XABv/WEfS|)/g=~\u0019Z\tiT\u0007\bS\u001eS}F\u0003>-g4\u0001\u00012>J\u007f\f='&jT\\\u0005\u001fR~kgw\u001f\u0006Xz`-\"-w\\e\u0019$/_gx(%,w}@\u0003\n.P^ZyRVr\u0005Q9\u0018\u0002qcU7\u0012\u0013\u00158\u0003/\\\u0015o{\r;^o{aM&\u0007_p4[-c",
         "Sk1\u001b\u0015/B3(\u0007j7Sw:\u0001\u0006\u0005\u000f:dfZ>\u0003h$\n\u000f,YyZ\u000b\n9Ct'\u001aR _\u000b",
         "C^\u0016\u0019\u00038\u001dY\u0016\u0002laAJ\u000feR6\u001dAI\u0018\u0014m\u0012^s",
         "4n\u000ba\u001e~g=\u0015-~w(r\r\u000f\u001d,D\u001dE\u0003&x}>%\u0001\u0004C\\\u0004\u0010?%^v2\u001b`DYB7I\u0003\u0019B{>\u001f\u0013\u0005I\\\u001f:'\u0001@d\u00030\u001f\u0004JA7\u001c\u0018\u0019m{\u0017\u0015\u0011\u000fh?\u001a.\u0012']ue:\u0010?No3\u0010%\u0005\"F`2\u0004BTi\u000e\u0010\rOy^1,_N~9=\u000b3\u001blc,ubA{;$\u000f!Oo9^D>N-\u007f$\u000b<\u001fv\u0004",
         "0\u001aG=\u0000Z/\u0013J\u0007X\t.\u0011BkjUoM\u001c\u0007B\u00002\u001aYj\u0003\u0018?qZc]\u000f.\u001c\u001b{Pd-\u0015ElA\tl\rH\u0007B\u00002\u001aYj\u0003\u0018?qZc]\u000f.\u001c\u001b{Pd-\u0015ElA\tl\rH\u0007\u0004\u00152J[6\\\u001c+\u0001%",
         "8\u0018\u001c3\u0010O?\u0013\u0015v-\u0018b\u0007\u000e\"L\u0015~aLz\u001c\b?\u001c\n!\u0013\u0017\u0005P\u0013{\u0012\b\u007f\u001f\u0011*Is",
         "I\u0018AJ2 N\u0004\u0011\u001d\\/\fX\u0007_=.L3\u001fI\u001e4e8:Y8:L>:J\u0005\rrDCt\u0016\bY&4N0\u0014X5\u0019\u0014b\u0016l?\u0019Z'\n]*2j\u0012{z\u0010 a\u0010\u0011\u001a*5z>8x\u0017%G\u0011wX\u0014:\u0018\u000e-\\6\u0010\u001d\u0010\u0011^00u\u001c\u0000f\t?t6%B\u001e\u0017$l&\u001d\u0017\u0000H94G\u0006~\u0015=z\u001f\u000f\u0004Z?+Dt",
         "\u000exj:\u0003uDp>?o`\u0018;\u000eC>nf*4_\tdTt;c\u000exzF\u000bf#\u007fhynn\u0012?x\\\u000b\u007f#cL~*|&N[R+8\u000eyIEj~Vz_Ec\\\n@\u007fF\u0010;4y\u000bj3\\\u0005hsL#Z?\\nr\u0014h\fWOR5Z\u0013^Zi)<PC~v\u0017\u0003ThEz,e\tgU}R:\u001ee\u000ficb\u0017|D\u0017hlW<Xg\"d\u000394",
         "TJqIH3\rRj\u0013q\u0002+ME'\u0010;\u0000V),Li\u0011uK2N\t6Rp\r\u0014hRus\u0004\u0000h6u.\u00168\u000b\u001ekDK\u000e\t&x}\u001d\f4-\u000b~J?=!R[\f=*6ZI*)+0e%<55/\nv\f\u0003>Svs+!\u0016\u0001\fE-1;%rdO1 \u000fyTvM?S\trO\u0014lT\n\u0014KN9POn\b@-R5",
         "8]\u0015.\u0006\u007f?V\u001ck;$k$Eg\n8?Y\u0003<\u0005'\u0005\u001aJg@yx\\\u0011h_C;\u0015J-\u0001>}NE2;}4\u0015\u0000lF;o\u001a\u001fV\u0005r4_A+C);@{h\nr~\u001e\u0006.Q}a$F/U;8\u0018A$\\~\u0005",
         "\u0007V\ro@G_O\u0001w$OB\u001cBSaTSUy7\u001bh.}W4Nn\u0002al4kq4Y\u0000m\u001cW\u000ezT1@{(\nUi]J7Pyb\u001fF-\btMHG\u001ezbEGz?T\u000b_i[\u001e~W~\u007fs!yjKiK2h\u000bn\u007fLT@YiNnU[k|Ut\u0010pT\u000e\u0019\u0015\u0007\u000fJtZ\u001b\u0013\r0?E\u001aQKJpGK\n0",
         ")n\u0006h?vwi\u0006sP)/q%y 5F;\u0002$o2<t\u0000u4I",
         "\u00116{1>(I/w)Z T|(\u0015\u0016=Fn\" +\u001c$<\u0001\u000e<56\u0000<3#\u0001C!\u00162\u001b\u001c!9\u00057>z=3\n9f\bG\f{i5\u0019 \r|\u001b\u0006\f>5\u000b);x\u001b\f}\u001e\u00114F\u0014\t=\u001b\u0003\u001a yh8\b=+<;\u0004\u00191\u001ezi\u001d7@h;o\u0013\u000347\u001aPj)E38<?;\u001f\"Fm#+\u0000mzj(\"EP",
         "5Yo\u0004\bQ`K5\u0015vXhI2\u0000\u001aj<\rjWJ=5Yo\u0004\bQ`K5\u0015v",
         "IG\u0013\u007fn\u0015R\u001c\u0018#\u000fWN\u0002\u001e5t@#AL&0WY\u0002B22-\u001eC\u001apuW]M\u000er\u000f",
         "TMWu}y[G\u001d1Cl\u0013\rEK82b|ME\n{t^QisL^^p[9B@\u007fPo'n\u000elnR9LX\u001f\u001d4\u0002lbFNLxRg|Qo|X[\\Ly\fq\u0002\u0011h1<@CZVK\bF\u0003zTt\rqQKIi\rK{b`W!G\u000e]t; {n{\u001c\u000b/0[XC:&m\u0007^,6|`\u0000[Vurt\u0002!\u001cg~jAMIu${?",
         "rc{z\u001f\u0001v<|<o_*=~\b\u000eG6\u0007v\u000e\bF'?|BSTqgw{\n\u0007vd\u0011=\u000b[&'||\u0013VM",
         "EF]\u0010\u0017\nBMTU*W\u0004RI\u0001VQ\u0002?\\\fOJ\u0017\u0000\u0002\u000bOQx",
         "T&J6\u0004\t\u001e.\u001e3h\u001cBeIV\u000bC(0\u0019d72\u0011)OR\u0015HT\b>7\u0002=5*\u0014~\u0002+^\u000b4>\u0015\u0013\")Oc\u000e=20<K:\u0016>\u000fJ11F*s\u001f33B?.\u0019K\n0>2 5-?!\n\u0002s+\u0015\f*;k-\u0012.q8t2\u00023,KA!F\" 8\u000fUF\u0007v\bu\u0016H\u0013tr4\u0005\b\u00037\u0014i\n\u0018\u0004I",
         "hPh-BGg[~3!O(\u0006K7jHAwX\bAwgw{)Zm:v\"\u0013BOepb4fX=tK\u001b\u0011dDTO3B@EzI5\u001eCIn~\u001cn\u0017I\u0010);Gc`[t,DdKm*gJt`Mcn\u001dzmQVopkHu@\u0010~Z[\u0017K\u0013\u001bmYK\"W\u0011F9Il;DTcX\u0012lL[iTt1CKn*\u007f7JW{WnoSK\u0004"
      };
      k = var178;
      String[] var179 = new String[46];
      var179[1] = "java/lang/Double";
      var179[6] = "java/lang/Long";
      var179[7] = "java/lang/Integer";
      var179[13] = "java/lang/Boolean";
      l = var179;
      long var16 = d(11421, 1310710851145511368L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
      Direction var10000 = Direction.EAST;
      long var18 = d(3876, 3965323015903318655L);
      double var10002 = Double.longBitsToDouble(var18);
      long var20 = d(24960, 8574019210300259550L);
      double var10003 = Double.longBitsToDouble(var20);
      long var22 = d(27461, 7289270536404825628L);
      double var10004 = Double.longBitsToDouble(var22);
      long var24 = d(4494, 5981872185124326623L);
      double var10005 = Double.longBitsToDouble(var24);
      long var26 = d(13156, 3033077061657112124L);
      double var38 = Double.longBitsToDouble(var26);
      double var36 = var10005;
      double var34 = var10004;
      double var32 = var10003;
      double var30 = var10002;
      double var28 = 0.0;
      VoxelShape var41 = Block.createCuboidShape(var28, var30, var32, var34, var36, var38);
      Direction var40 = var10000;
      MioType0717 var180 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var40, var41);
      Direction var10001 = Direction.WEST;
      long var42 = d(30122, 7107065432779909374L);
      var10002 = Double.longBitsToDouble(var42);
      long var44 = d(24960, 8574019210300259550L);
      var10003 = Double.longBitsToDouble(var44);
      long var46 = d(24960, 8574019210300259550L);
      var10004 = Double.longBitsToDouble(var46);
      long var48 = d(21335, 4437461813175504397L);
      var10005 = Double.longBitsToDouble(var48);
      long var50 = d(13156, 3033077061657112124L);
      double var10006 = Double.longBitsToDouble(var50);
      long var52 = d(13156, 3033077061657112124L);
      double var64 = Double.longBitsToDouble(var52);
      double var62 = var10006;
      double var60 = var10005;
      double var58 = var10004;
      double var56 = var10003;
      double var54 = var10002;
      VoxelShape var67 = Block.createCuboidShape(var54, var56, var58, var60, var62, var64);
      Direction var66 = var10001;
      MioType0717 var181 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var66, var67);
      Direction var183 = Direction.NORTH;
      long var68 = d(24960, 8574019210300259550L);
      var10003 = Double.longBitsToDouble(var68);
      long var70 = d(24960, 8574019210300259550L);
      var10004 = Double.longBitsToDouble(var70);
      long var72 = d(13156, 3033077061657112124L);
      var10006 = Double.longBitsToDouble(var72);
      long var74 = d(13156, 3033077061657112124L);
      double var10007 = Double.longBitsToDouble(var74);
      long var76 = d(14875, 2063264982169167687L);
      double var88 = Double.longBitsToDouble(var76);
      double var86 = var10007;
      double var84 = var10006;
      double var82 = 0.0;
      double var80 = var10004;
      double var78 = var10003;
      VoxelShape var91 = Block.createCuboidShape(var78, var80, var82, var84, var86, var88);
      Direction var90 = var183;
      MioType0717 var184 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var90, var91);
      Direction var187 = Direction.SOUTH;
      long var92 = d(24960, 8574019210300259550L);
      var10004 = Double.longBitsToDouble(var92);
      long var94 = d(24960, 8574019210300259550L);
      var10005 = Double.longBitsToDouble(var94);
      long var96 = d(31821, 4951756094380106011L);
      var10006 = Double.longBitsToDouble(var96);
      long var98 = d(13156, 3033077061657112124L);
      var10007 = Double.longBitsToDouble(var98);
      long var100 = d(13156, 3033077061657112124L);
      double var10008 = Double.longBitsToDouble(var100);
      long var102 = d(24129, 466647098741080862L);
      double var114 = Double.longBitsToDouble(var102);
      double var112 = var10008;
      double var110 = var10007;
      double var108 = var10006;
      double var106 = var10005;
      double var104 = var10004;
      VoxelShape var117 = Block.createCuboidShape(var104, var106, var108, var110, var112, var114);
      Direction var116 = var187;
      MioType0717 var188 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var116, var117);
      Direction var192 = Direction.DOWN;
      long var118 = d(24960, 8574019210300259550L);
      var10005 = Double.longBitsToDouble(var118);
      long var120 = d(24960, 8574019210300259550L);
      var10007 = Double.longBitsToDouble(var120);
      long var122 = d(13156, 3033077061657112124L);
      var10008 = Double.longBitsToDouble(var122);
      long var124 = d(14875, 2063264982169167687L);
      double var10009 = Double.longBitsToDouble(var124);
      long var126 = d(13156, 3033077061657112124L);
      double var138 = Double.longBitsToDouble(var126);
      double var136 = var10009;
      double var134 = var10008;
      double var132 = var10007;
      double var130 = 0.0;
      double var128 = var10005;
      VoxelShape var141 = Block.createCuboidShape(var128, var130, var132, var134, var136, var138);
      Direction var140 = var192;
      MioType0717 var193 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var140, var141);
      Direction var197 = Direction.UP;
      long var142 = d(24960, 8574019210300259550L);
      var10006 = Double.longBitsToDouble(var142);
      long var144 = d(31821, 4951756094380106011L);
      var10007 = Double.longBitsToDouble(var144);
      long var146 = d(24960, 8574019210300259550L);
      var10008 = Double.longBitsToDouble(var146);
      long var148 = d(13156, 3033077061657112124L);
      var10009 = Double.longBitsToDouble(var148);
      long var150 = d(24129, 466647098741080862L);
      double var10010 = Double.longBitsToDouble(var150);
      long var152 = d(13156, 3033077061657112124L);
      double var164 = Double.longBitsToDouble(var152);
      double var162 = var10010;
      double var160 = var10009;
      double var158 = var10008;
      double var156 = var10007;
      double var154 = var10006;
      VoxelShape var167 = Block.createCuboidShape(var154, var156, var158, var160, var162, var164);
      Direction var166 = var197;
      MioType0717 var173 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var166, var167);
      MioType0717 var172 = var193;
      MioType0717 var171 = var188;
      MioType0717 var170 = var184;
      MioType0717 var169 = var181;
      MioType0717 var168 = var180;
      m$$OwpYSQ7RQJ9sMqp943sLsacb3reo1HEpRp0ssL348pChib2ZSPN88ZfDefZYcZGP8FTnvUSbILv5jJiGFcrZJakNwPsSh3f7F = List.of(
         var168, var169, var170, var171, var172, var173
      );
   }
}
