package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public final class MioType0437 {
   private static SpeedMineModule m$$JaszBe2C7fknMeUXiC6Dw5OunHmLWCrwKXtVjFWpEqCg89l7DrTkZlzKEZCQiU0XGTaMd3MGr2ZtDZc1cODXEQ15PYuuPXE2M;
   private final AutoTrapModule m$$BoNAnhiltnQohApVCbADuzpaqiOmUjXxppjbTSLJjnxsT7mK2Yjm4vaepIN1VOOOy9ib4VTcPd16AXgE6x646lpaKsQpPeX3J;
   private final List m$$AB8JoYzMQrSwAvgxoESbRwAFaOFHJ38ALZCxOZPXu3XWNpclMydwZmXU01m8lETd6HGCjyDoLlsEHFM3oiXhv6VetYIVUqo4C;
   private static int protectionSeed = -1562328605;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType0437(AutoTrapModule var1) {
      this.m$$BoNAnhiltnQohApVCbADuzpaqiOmUjXxppjbTSLJjnxsT7mK2Yjm4vaepIN1VOOOy9ib4VTcPd16AXgE6x646lpaKsQpPeX3J = var1;
      MioType0042 var5 = var1.m$$O2lZ1NM5YiI3axwW0kzyQ0m8IYiWvKgDcWbKesyDczkcQHkRWpfByAUrYKWEKJJWzGQhWVExGoY8iw00Z0z4ulqipG4uLFODk;
      MioType0042 var4 = var1.m$$0sEKUsPYEGTHMI3RRg7gDHx92C6Bts5zYaslDqdKCv4Bts12LBDCnGLZP2pB75JBxUFG75laVYm8ZDhEMRVRNEchHSwYGKB8V;
      MioType0042 var3 = var1.m$$FThO7JxofFo49MoQjXxkx6hv9p8HajKN04dcRdPtf31DF4pLg9vMSusYFQO7pcbFVS6z3tIJxDwQTMIxb1N70iauh0MNaLHIh;
      MioType0042 var2 = var1.m$$dHANn6DnYekKNyDIwiMEGaNVFYuvalSdMcgg7izNdEYAqSMf7zXB8ZzEOlJ4GG61sUDWgL5PYabtALp1kFGpuUQ2Q7Vra6ejT;
      this.m$$AB8JoYzMQrSwAvgxoESbRwAFaOFHJ38ALZCxOZPXu3XWNpclMydwZmXU01m8lETd6HGCjyDoLlsEHFM3oiXhv6VetYIVUqo4C = List.of(var2, var3, var4, var5);
   }

   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(int var1) {
      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var4 = (int)(-763022466L ^ var1 >>> 8);
      SpeedMineModule var3 = var10000;
      BlockPos var2 = var3.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var4);
      if (var2 == null) {
         var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var6 = ((-1525853273 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1525853273 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1562328588;
         SpeedMineModule var5 = var10000;
         var2 = var5.m$$EYqaHxD2cVxaJKtYjW0A5SaIvUIMiFyVYl5WbxMRgDKWxKn4nroK0uDgrzoWRANqRjcN3GrK2tWsgFmEUyQk39moHG1C6gz5r(var6);
      }

      if (var2 == null) {
         return Collections.emptyList();
      }

      ClientPlayerEntity var7 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var21 = ((Entity)var7).getEyePos();
      BlockPos var8 = var2;
      Vec3d var10 = var8.toCenterPos();
      Vec3d var9 = var21;
      double var22 = var9.distanceTo(var10);
      MioType0042 var11 = this.m$$BoNAnhiltnQohApVCbADuzpaqiOmUjXxppjbTSLJjnxsT7mK2Yjm4vaepIN1VOOOy9ib4VTcPd16AXgE6x646lpaKsQpPeX3J.m$$12orZkvR7flsxlGaRpbcmYPMhcMuQKD41ANU69yxDAjAtlMRRUPUc6ZjzhS95ATcwgjOEROvEQRuDnJkLVISx4h6XP7rQqSmz;
      Float var12 = (Float)var11.getValue();
      if (var22 > var12.floatValue()) {
         return Collections.emptyList();
      }

      int var15 = (-1030500824 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      BlockPos var14 = var2;
      MioType0437 var13 = this;
      if (!var13.m$$QMWWEWV0qEXEEmxeMmu4sFODi6XD478JWJrXQLbs2qHo0nTkQqkI8U5HgPxbJvivg2NKy0mJ5TBoANaRSlJSqmqhu1TvRY0ap(var14, var15)) {
         return Collections.emptyList();
      }

      int var18 = (((651767026 ^ var1 + 18) + 17 >>> 17 | (651767026 ^ var1 + 18) + 17 << 15) ^ protectionSeed) - 18;
      BlockPos var17 = var2;
      AutoTrapModule var16 = this.m$$BoNAnhiltnQohApVCbADuzpaqiOmUjXxppjbTSLJjnxsT7mK2Yjm4vaepIN1VOOOy9ib4VTcPd16AXgE6x646lpaKsQpPeX3J;
      if (var16.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var17, var18)) {
         return Collections.emptyList();
      }

      BlockPos var19 = var2;
      return new ArrayList<>(List.of(var19));
   }

   public boolean m$$3pxW0o0o7ShhwClxtIRqiDEWI8aGWbwswJBw2J21ItuvLiRN7bz25ue42TqpFZc0vDWypZDOz2EMgX5X7bqr301xnZh2DGpf2(int var1) {
      if (!this.m$$BoNAnhiltnQohApVCbADuzpaqiOmUjXxppjbTSLJjnxsT7mK2Yjm4vaepIN1VOOOy9ib4VTcPd16AXgE6x646lpaKsQpPeX3J.m$$ov90zetDOjcTyQR1MQmu6mq6LfGHG4EndQVTFPYcetDajH8N9A9Er2oZ82S2aI3hR62y1IGrz0yLx5bsP0CyIYKUr2T06AG6D
         )
       {
         return false;
      }

      List var4 = this.m$$AB8JoYzMQrSwAvgxoESbRwAFaOFHJ38ALZCxOZPXu3XWNpclMydwZmXU01m8lETd6HGCjyDoLlsEHFM3oiXhv6VetYIVUqo4C;
      Iterator var2 = var4.iterator();

      Boolean var8;
      do {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            return true;
         }

         Iterator var6 = var2;
         MioType0042 var3 = (MioType0042)var6.next();
         MioType0042 var7 = var3;
         var8 = (Boolean)var7.getValue();
      } while (!var8);

      return false;
   }

   private boolean m$$QMWWEWV0qEXEEmxeMmu4sFODi6XD478JWJrXQLbs2qHo0nTkQqkI8U5HgPxbJvivg2NKy0mJ5TBoANaRSlJSqmqhu1TvRY0ap(BlockPos var1, int var2) {
      Box var10000 = new Box(var1);
      long var6 = 4607182418800017408L;
      double var9 = 1.0;
      Box var8 = var10000;
      Box var3 = var8.expand(var9);
      ClientWorld var11 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var12 = var11.getPlayers();
      Iterator var4 = var12.iterator();

      while (true) {
         Iterator var13 = var4;
         if (!var13.hasNext()) {
            return false;
         }

         Iterator var14 = var4;
         AbstractClientPlayerEntity var5 = (AbstractClientPlayerEntity)var14.next();
         if (var5 != MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            AbstractClientPlayerEntity var16 = var5;
            MioType0973 var15 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var15.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var16)) {
               AbstractClientPlayerEntity var17 = var5;
               if (!((LivingEntity)var17).isDead()) {
                  AbstractClientPlayerEntity var18 = var5;
                  if (((LivingEntity)var18).isAlive()) {
                     AbstractClientPlayerEntity var19 = var5;
                     var10000 = ((Entity)var19).getBoundingBox();
                     Box var21 = var3;
                     Box var20 = var10000;
                     if (var20.intersects(var21)) {
                        int var23 = ((-698869539 + var2 >>> 15 | -698869539 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
                        AbstractClientPlayerEntity var22 = var5;
                        BlockPos var24 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                           (LivingEntity)var22, var23
                        );
                        int var27 = ((Vec3i)var24).getY();
                        BlockPos var25 = var1;
                        if (var27 < ((Vec3i)var25).getY()) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2269168464506029422L,
         -3009508824376278697L,
         1178939089281685473L,
         4496396168490983789L,
         -348705266099837258L,
         -4068858118259185159L,
         -6841989605024742985L,
         5966218261898662616L,
         409280137135053784L,
         -23337887607359558L,
         -79892672929191386L,
         -3008583966469535720L,
         8191158088169732538L,
         -3908100557315184138L,
         7273359474349565086L,
         8960046388986930032L,
         7573389570376442042L,
         -8277315396463889077L,
         5859986397183229808L,
         4745461369579653117L,
         -3623848397805173889L,
         -3726619198003523214L,
         6574262850112754824L,
         -8028511395963075406L,
         2351422026874134635L,
         3926112976966005413L,
         8253949021044060892L,
         -1120031004438338969L
      };
      a = var0;
      Integer[] var1 = new Integer[28];
      b = var1;
      long[] var2 = new long[]{2244838577889700306L, 2732821830553948567L, 7244326138734684247L};
      c = var2;
      Long[] var3 = new Long[3];
      d = var3;
      Object[] var4 = new Object[]{
         "3Z\u0015%L3-R\u000fj./*O",
         "!p;[\u0004S*\u007f*\u0014e]!t.N",
         "?\u001eG7R\u0011!\u0016]x5\u00100\rP\"\u0013\u0016",
         "\u000e~\u00148\b=\u0005q\u0005wd>\u000bs\u00078H",
         boolean.class,
         "nU\u001ed,@`\\Yl+[-]\u0014-uxMjDSvNFZ\t~v\u00161\u0002Xb\tUi@dG\u0013@0uxN\r_qWCG6Fz}|j,bY@[|\u001fA;X\u0000zqGG\\\u0002X$zwdv=\u0004DLSTy\u0003\u001dYchL\u001d\u007fJh\tO\fdL\b\u0006n4Wn_W@!",
         "\u0019-\u0010N\u0010\u0019\u0017$WF\u0017\u0002Z%\u001a\u0007<5\u0003\r[O2@;%{\u0010\u00151\u001b,oE7NB\u000fZH\u0000'\u0006\u007fIWL\u0018\u0016;Vu03:.Xd;96\u007fKI;9,\fYI\u0018%\u0007)jd8!1?W\u001b4?%*Ub3AF/VuO/\u0000\u0018tO\u001e\u0010@\u001d\tn5\u0013 q{n8",
         long.class,
         int.class,
         "p\u0000\u000eaz\bp\u0000\u0019=v\u0007jK\u0019#v\u0012m:H{$",
         double.class,
         "\u00107M)\u0013s\u001e>\n!\u0014hS?G`Bz;4)t/S\u0019'Qr\u0016r\u001b\u0005\u0001\u0011 F(\u001a\u0013\u0015)~J1\n7M,3b\u0013\n\u001f^3\u000b\u0019t8+8\u001cPtHo-\u0016\u0016\u001d7+K\u00145\u0017\u001cV\ff\r\u0012Km\u0015\b\u0002|K-/a;<\u0002*,$\"'#IL\u0011\r\f\fuN\u00155v\u0011",
         ";lu'U\u001b;lb{Y\u0014!'beY\u0001&V3:\u000bJ",
         "\u0010\u0007\u0011u\u0018\b\u001e\u000eV}\u001f\u0013S\u000f\u001b<$SH-IJ05;\u0014{z\u000bQ\u001f8v_\u0006>\t&oy\u001a#N\u0003Rb#\tJ\n\u000bY\u0010R\u001e\u0010[Z\u001b3*2\ts\u0001\u0001\u0010TS{\u0013\u000bIPG))>1SKQ5\nO%tMF?/$\u000e|\t\u000f\u0004(xUD\u0013\u0012\u0003{)>>\b.Q_!",
         "8}\u00026~\u0004&u\u0018y\u0013\u001e>p\u00114$\u0018=r\u0007",
         "&2|+2d-=mdZd#2~",
         float.class,
         ">%y$tX0,>,sC}-sm[Yj\u0002\u0000\u001cNm6\n\u001e\u001cQC!u\u00070Q[\u0007\u0006\u0019*-\u000e\u00105\u0011.ezf\n9\u000fKt9\u0015g\u007f,n4( \u000emF!w\u0007xGf\u0006q\u0002\bH\u000fk:/**Y<$4\u001bDf25 +$T\u001at'q/~\u001b\u0016/:iTc& \u007f)",
         "\b_j2Yo\b_}nU`\u0012\u0014}pUu\u0015e)(\u0002",
         ":ni\\[\u0018:n~\u0000W\u0017 %~\u001eW\u0002'T*F\u0004",
         "Ikp\u0016\u00120Gb7\u001e\u0015+\ncz_\"i}7\u001d<MiFZo9MlBc\u0014\u001e\u00162l].\u00171\u0015oo1\u0013B\u0007Hi?O1\u0012\u0014\u007f\u00144\u00193T|5-)\u0014IT.\u000f\u0014\u000emZ*3\u0019>RD\u000f)\u0001<Uy\u001b(\u0012\u000fGZ\u0016)-oN:\u001d.NlQMm\u0001\u0003\u001d\u0011:\u001b\u0001:",
         "TJ\u001b\u0007j\u000bTJ\f[f\u0004N\u0001\fEf\u0011Ip^\u001f2U",
         " \u001b\u0019psH \u001b\u000e,\u007fG:P\u000e2\u007fR=![m&",
         "\u001dWYDQL\u001dWN\u0018]C\u0007\u001cN\u0006]V\u0000m\u001fY\u0004",
         "\u001e@\u0016\"\u001a3\u0010IQ*\u001d(]H\u001ck0\u0010'cI{K\u000b\u0011oP:@?;uz\u001f+\u001a\u0002cA}\u0001\nDU_\u00049m\u0015p@\u0018=0\n\u0014U#'\t\"f\u007f\u0003\u001f\u0005)]\f,\u0000l\u0015\\A\u0019\u0017\u0017%sL<@\u001b\nP~\u0005:+\u0005AS\u001f$/=o\\+\u0000\u0015?DL|+0\u0016p@\u007fB",
         "\u0011\u00026%h\u001e\u0011\u0002!yd\u0011\u000bI!gd\u0004\f8s85N",
         "D\bUV\u0010%O\u0007D\u0019z&[\u000bOR",
         "F\u001e\u000bU\u0005;L\u001c\u0013J{$G]\b_\u0017\u0016\u0010\u0010U\u0000GA\u0011\u001cR@J>@\u0011\u0006C{",
         "0{_erhsa\u0003k\f2dk\u001aZ5k5|\u001b416swf",
         "u`Svc\u000044\u0001j\u0000\u0005iqgfg\u001e=\u0016K;K\u001e<asL@2\u001c7}Vq\u001a.\u0003\u0003Yo\u0007y\u0001\u00040}9\t:~D{/'dK5R\u0004?ewD?\f\b\u0019\\t`\t\bgGQIXz\u001e\u0002dC-\u0006\u0017A`<Y:2C0@\f&6\u0006@f;ua`NC\u0019u!\u0003\u000b0\u001b+ Hw}\u0005|896xXua\u0002go\u0018+]\u00026:\u0018t\"S;n\u001bE",
         "\u001fRh\u001a\u0002\u0005LXeN{\u001a\u0002\u001b\u0018s\u0002\u0016nG\u0019\u0018\u0010!^^\u0017a\u0007.LhmkF$Gv+\u007f::Oy$|*\u001b\u0013h?R>%A{\u0016}\u000b<H\u000b3X\u001c<\u0016J\u0019M\u0001\rIh\u000fk=\u0006tU>d@0Tto^$\u0004Ay0o&\u000ewTn\u0013\u001e\u0018nxliE\u0010\\\n/\"F\u0007\u0016\u0007i\u0019\u0017\u0010VYU\u0012\u0000\u0011SF)_\u001eFK7",
         "c.\u000fK{J4,\u0000W\u0012\u0011#r\u000ei\\(c2(\b}+F>(\u0002\"6J\u0007<oP=h;\u0001Kv\u0005`\u0017Qzm,7.?lu7h\u0004]B+\u000eu`+YH\u000bL5\u001aNtNk\u0001\u001fM+\u0016]\u000fYR+\u0005E&*xPOo%.HR?R&,oM7?e9\by\t5\u0013(3|Lq`]Ji\u0004b8a\b/Nwo\u001eY\"\u001at^",
         "*k\u0002N\u007f\u001b(2\r_G$Rt=s&\u001dyoQxzOhL3fx/Ok\bY\"N+L\u000bP6NOLVB\u000e-gR<\u001f8/_A\u0005I:\u0012T2\u0006\u001e\t\u001bXk#X\u000b\fOc1~\u001f\rI\\]h\u0003\u0013V3\u000eX5\u0018*O\u000b\u007f\u00170x5=y\u0007\u001d\\K\u001c\u001b\u0007\u0006v@,\"z\u001dgu\\\u0012;\u0011.7l\u001f?N&0WN(\u000ex\f",
         "Gv$=QhHznbat\u0001&G\u001b>N`U@f\u0018\\}GS;\u0011|hocb\u001a_jF\u007f`1]\u00115.\u001c>SWZG\u001a\u000bj\u0017s^9YwqiG'\u0002P\u001dW#\u001e\u000eI]`\\ \u0000oB0X\u001d\u0010)HH#\u0002+vdLw\u0004:uoQg;\u0018qP3B ;@\u0015cf^QjCwo\"\u001ct\u0014o\u001ec\u0019)\u001d6%2\u000eiC\n%c[i\u001cutn\u000fj-",
         "\u0005\u0013Wq\u00146\u000f\u0011Onj)\u0004PT{\u0006\u001bT\u001c\u000e-j#\u000bIX,\u0004 \u0010QD\u001c",
         "V$%\bR\u007fWwz\u001coaWay\u001e\u0003S\u0001&$FV\u0004\u0004e'\u000b\u000b:Ar!\u0004o",
         "\u0005t8\u001b'\u001f\u0006o \u0007\u0017\u0014\u0007j=\u0010{&S.dK\u0017NPm/LlL\u0010m'wx\u0013\u000fzm\u0019{\b\u0017f]",
         "O-\u0000\r81\u00023W\u0015I(\u0012*\u000e\u0017%\u001aFnTNuMB.V@uv\u00139\u0016\u001eI",
         "?E/\\3Y1M;f J;X*\u001a&LV\u001b#_~HjX9\u0003p6",
         "\u0004j\\\u0007z\u001f\u000ehD\u0018\u0004\u0000\u0005)_\rh2Ue\u0007W\u0004^UoG[{\u000fX;Dj",
         "{\u001e\u0002H^\u001a-N\u0002L%\u0017-\u0003-OA\u0005-\u007fJ\u0019\u0019\u001f=\u0011ND_\u0014@",
         "Li8Rc\u0007\t~>]\u0007\\\u001fmfGknK)<\u001a\u0007\u0007\n/tD9B\u001d){ 8\u0003\tc=[:C\tk\u0006",
         "TF@\u001d[\u000b\u0015]\u001d\u0006>Q\tH@\rW]0F@\u001dS;U\u0012\u001e\u0018\u000fD\u0004\u001fJ\u001b>",
         "\fpVwR\"\u000f|\\z?\u007f\u0000dPa{s\u001e`,yX~_nCwPje",
         "JW\u0010K^LHV\u0018C7ZGPIFi]GJM:]TO\t[QZ\bY\t ",
         "\u0007d\u001dMH\u001fJzJU9\u0006Zc\u0013WU4\u000b!N\r\tc\tgMB]]LpKM9",
         "\u001ah7<x/\u0014`#\u0006m.s6d:m=\u001d29|f@\u001ah7<x/\u0014`#\u0006",
         "A9V>.\rD+\\(K\u0019B'Y7'+\u0016k\u0005mu|F<Uj9\u0013H4AP",
         "FMRebXEVJyRSDSWn>a\u0018\u001e\u000b\t=TLC\u0007g>OT_72o\fQ\u001eHcbXR/",
         "\u0014<^i)(W&\u0002gWtD'!;'h-gZl/%R6W8,\u0014",
         "QG\t\u0016\u001cS_O\u001d,\tR8\u0019Z\u0010\tAV\u001d\u0007V\u0002<\u0001\u001fYK\u0013R\u0005B\u001f@n\u0005\u0007\u001c\u0002Q\u0000\u0001ZZ\t,W\u0003\u0004G\u0018BS^BLeE\tP\u0002R\nK\u0001D8",
         "2E;1B\\aO6e;C/\f?S\nynBch}fLc>I\u007fZm\u0018<R_f?dA4q\u0018|I\u007fx\nh@|=Yc\u0018oR_7ah9YTJ}gMQLhp\u0016}nzO[jDQ|iaKsx<PZ\u0019gzIHTXq|vl~\u0019zELvb|m`D\t\u0006^;\u0010:2WI{N\u00069@H~Qzt^\u001ff ",
         "K,\u0002PK\u0006I}M\u0010r\u0003\u0007:U*\t]vK]$;\u0014`iA\bB#Ji`:\b-TH@\u000e\u0016\u0001\u001a[~3\b#L(\rU3\u0003vq^-I=sKA\u000eM7Ok\\\u0018=\u001e\u0016&xP\r/WmF*9)\u0017MD\u0015<\u001eE|Y\b<$oUp6\u0010(\u001ajdZ\u0011\u0014zL\fj\u0012\u0005\u0016)P\fI^Uo<W\n^\u001b*\u0007\u0006\u001d\u001eE\u0016\f\u0011\u001c\u001bZjA\u000fK\u0003+",
         "*\u0002:D!\u001cqRlM\u0010F,Umbq^0oedw_!Wo(-I:J2\u0018lEs\b\u0002\u0017*Y9\by\u0015jY13"
      };
      e = var4;
      String[] var5 = new String[54];
      var5[4] = "java/lang/Boolean";
      var5[7] = "java/lang/Long";
      var5[8] = "java/lang/Integer";
      var5[10] = "java/lang/Double";
      var5[16] = "java/lang/Float";
      f = var5;
   }
}
