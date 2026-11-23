package me.mioclient;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class MioType0249 implements MioContract1416 {
   private static final List m$$LOlGAaNSQcDCuRBY5CiCd1t8LONJnbzQ4AQmMHRRDg8C5OVzXg3eu5L2AVq1EixrL56r0w1gcDZu1pfqnX5tYYkW9KvRnkXzm;
   private final PusherModule m$$K7rLBKrJtUGLks4VnB7LWZkBMKysQf4MwIaNHFdtsNKeLyD9sqwR8O7p4nqVJwAklobWT9wf1UwhgIiEdmRbkae5mv3IRs4fi;
   private static int protectionSeed = 506270444;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   MioType0249(PusherModule var1) {
      this.m$$K7rLBKrJtUGLks4VnB7LWZkBMKysQf4MwIaNHFdtsNKeLyD9sqwR8O7p4nqVJwAklobWT9wf1UwhgIiEdmRbkae5mv3IRs4fi = var1;
   }

   public PlayerEntity m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(int var1) {
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var3 = var2.getPlayers();
      Stream var10000 = var3.stream();
      Predicate<AbstractClientPlayerEntity> lambdaLocal5 = var1x -> {
         AbstractClientPlayerEntity var2x = var1x;
         if (((LivingEntity)var2x).isAlive()
            && var1x != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            AbstractClientPlayerEntity var3x = var1x;
            Box var4x = ((Entity)var3x).getBoundingBox();
            double var10000x = var4x.getLengthY();
            long var5x = 4607182418800017408L;
            if (var10000x > 1.0) {
               AbstractClientPlayerEntity var7x = var1x;
               if (MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var7x)) {
                  AbstractClientPlayerEntity var9x = var1x;
                  ClientPlayerEntity var8x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var14x = ((Entity)var8x).distanceTo((Entity)var9x);
                  int var11x = 458051943;
                  PusherModule var10x = this.m$$K7rLBKrJtUGLks4VnB7LWZkBMKysQf4MwIaNHFdtsNKeLyD9sqwR8O7p4nqVJwAklobWT9wf1UwhgIiEdmRbkae5mv3IRs4fi;
                  if (var14x <= var10x.m$$qWNXyvKdlQkfUm6Z0jA7Skg0TN8o7Y4VEXXTW4K8awVDUSMRefXxcKc6FN6gtfYnu9vFN3B76u6zulQrABREO9OLNLfJ2MooC(var11x)) {
                     AbstractClientPlayerEntity var13x = var1x;
                     MioType0973 var12x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                     if (!var12x.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var13x)) {
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      };
      Stream var4 = var10000;
      var10000 = var4.filter(lambdaLocal5);
      Predicate<AbstractClientPlayerEntity> lambdaLocal7 = var1x -> {
         MioType0042 var2x = this.m$$K7rLBKrJtUGLks4VnB7LWZkBMKysQf4MwIaNHFdtsNKeLyD9sqwR8O7p4nqVJwAklobWT9wf1UwhgIiEdmRbkae5mv3IRs4fi.m$$6CYtaxMnSYJCK9zd56MueHAjOjoczbclCTFij0KnlmFicjW8gi3hgG8Uv4MH0GQo2CtgBE5S37LVIYoDFaq9jXRdBGrUKVuNK;
         Boolean var3x = (Boolean)var2x.getValue();
         if (var3x) {
            int var5x = 369094740;
            AbstractClientPlayerEntity var4x = var1x;
            if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((LivingEntity)var4x, var5x)) {
               return false;
            }
         }

         return true;
      };
      Stream var6 = var10000;
      var10000 = var6.filter(lambdaLocal7);
      Predicate<AbstractClientPlayerEntity> lambdaLocal9 = this::m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb;
      Stream var8 = var10000;
      var10000 = var8.filter(lambdaLocal9);
      Function<AbstractClientPlayerEntity, Float> lambdaLocal10 = var0 -> {
         ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10000x = ((Entity)var1x).getYaw();
         int var3x = -1836670382;
         AbstractClientPlayerEntity var2x = var0;
         float var5x = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o((Entity)var2x, var3x)[0];
         float var4x = var10000x;
         float var6x = MathHelper.angleBetween(var4x, var5x);
         return var6x;
      };
      Comparator var12 = Comparator.comparing(lambdaLocal10);
      Stream var11 = var10000;
      Optional var18 = var11.min(var12);
      Object var14 = null;
      Optional var13 = var18;
      return (PlayerEntity)var13.orElse(var14);
   }

   private boolean m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(PlayerEntity var1) {
      PlayerEntity var4 = var1;
      BlockPos var2 = ((Entity)var4).getBlockPos();
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockPos var5 = var2;
      BlockPos var7 = var5.up();
      ClientWorld var6 = var10000;
      BlockState var3 = ((World)var6).getBlockState(var7);
      List var40 = m$$LOlGAaNSQcDCuRBY5CiCd1t8LONJnbzQ4AQmMHRRDg8C5OVzXg3eu5L2AVq1EixrL56r0w1gcDZu1pfqnX5tYYkW9KvRnkXzm;
      BlockState var8 = var3;
      Block var10 = ((AbstractBlockState)var8).getBlock();
      List var9 = var40;
      if (!var9.contains(var10)) {
         ClientWorld var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockPos var11 = var2;
         BlockPos var14 = var11.up();
         ClientWorld var13 = var10001;
         BlockState var12 = var3;
         float var41 = ((AbstractBlockState)var12).getHardness((BlockView)var13, var14);
         int var15 = -1082130432;
         if (var41 != -1.0F) {
            MioType0406 var42 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
            byte var17 = 2;
            BlockPos var16 = var2;
            BlockPos var45 = var16.up(var17);
            int var20 = -2043793822;
            BlockPos var19 = var45;
            MioType0406 var18 = var42;
            if (!var18.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var19, var20)) {
               MioType0042 var21 = this.m$$K7rLBKrJtUGLks4VnB7LWZkBMKysQf4MwIaNHFdtsNKeLyD9sqwR8O7p4nqVJwAklobWT9wf1UwhgIiEdmRbkae5mv3IRs4fi.m$$OSPoFTycorO5M63c394J7KaBGIk2dtvISLgj4G92DBGb2LYlxwEZte99ubZoFqrBCaUrRjXbP2qLGaOPZHCojzXpoT1CJPS2T;
               Boolean var22 = (Boolean)var21.getValue();
               if (var22) {
                  int var25 = 28274283;
                  BlockPos var24 = var2;
                  MioType1494 var23 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
                  if (!var23.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var24, var25)) {
                     return false;
                  }
               }

               MioType0042 var26 = this.m$$K7rLBKrJtUGLks4VnB7LWZkBMKysQf4MwIaNHFdtsNKeLyD9sqwR8O7p4nqVJwAklobWT9wf1UwhgIiEdmRbkae5mv3IRs4fi.m$$eqyAk6XOjzKu9c4tthC7gusDEq0AbifY5PNl13gGox0pNt7wvyrjSLShYHTkAr8WqZjXEdfgr20XFtCFQcuew52M5NihWNtv2;
               Boolean var27 = (Boolean)var26.getValue();
               if (var27) {
                  int var30 = 28274283;
                  BlockPos var29 = var2;
                  MioType1494 var28 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
                  if (!var28.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var29, var30)) {
                     var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                     PlayerEntity var31 = var1;
                     BlockPos var33 = ((Entity)var31).getBlockPos();
                     ClientWorld var32 = var10000;
                     BlockState var34 = ((World)var32).getBlockState(var33);
                     Block var35 = ((AbstractBlockState)var34).getBlock();
                     float var44 = var35.getBlastResistance();
                     int var36 = 1142292480;
                     if (var44 < 600.0F) {
                        return false;
                     }
                  }
               }

               int var38 = -1432481553;
               PlayerEntity var37 = var1;
               Set var39 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                  (LivingEntity)var37, var38
               );
               return var39.size() <= 6;
            }
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "U\u001a?9j\u000eU\u001a(ef\u0001OQ({f\u0014H y$4_";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = "`\u0017`H\u0004jn\u001e'@\u0003q#\u001fj\u0001.IY4?\u0011URo8&P^fE\"\fu5C|47\u0017\u001fS:\u0002)n'4k'6r#itC#I9P\\1\ti\u0001\\W\nzF\u001e5k\u000b7s\tN[$:V^Bt\u0007\bo$r{\u0016%u:vC8*A\u001eLA\u0013:\u00165ih'6\u0015\\";
      g[3] = "]~?\u0013\u00062]~(O\n=G5(Q\n(@Dz\u000e[b";
      g[4] = "g\u001e476\u000by\u0016.xK\u001by";
      g[5] = "5\f&Z\u000b\u00015\f1\u0006\u0007\u000e/G1\u0018\u0007\u001b(6`FRP";
      g[6] = float.class;
      h[6] = "java/lang/Float";
      g[7] = "M'1F\u0006\"M'&\u001a\n-Wl&\u0004\n8P\u001dt^^|";
      g[8] = "\\@\u00075M_RI@=JD\u001fH\r|aD|jO\u001cggru{+lsRqslj@f@\u0010\u0013grU\u0016M p_gVC\u0011bEt}X-^]cH[\u000emaW\u0016C.\u0014\bptx\u0016hsuw~\u001f]\u0006g\u0014A\u0001id_V\u001a?W[|SyoN\t}\u0016\u00103FauIH>P";
      g[9] = boolean.class;
      h[9] = "java/lang/Boolean";
      g[10] = "DFp*?(OIaeS+AKc*\u007f";
      g[11] = ")\u0002\\D3q7\nF\u000bQm0\u0017";
      g[12] = "K K`\u0002o@/Z/caK$^u";
      g[13] = "q~\u0011MZ`zq\u0000\u00022`t~\u0013";
      g[14] = "EC}\u0005\u0007gECjY\u000bh_\bjG\u000b}Xy?\u0018R";
      g[15] = "'0e:\u0007Q'0rf\u000b^={rx\u000bK:\n#\"R\b";
      g[16] = "*o=6L\u0010$fz>K\u000big7\u007fWKw\u007f+\u000eb<\u0005>d+D0=:z\u001fQI%y&*a\n%>]b|\u0012%OxcQ\u0012>Y$:b1*r\u007fm\u0016\u0007\nLz1s/\u0001Z~\to\r=9*.K\t!lR#T\u0015.n#8o\u00061OA\u000bC\u000e\u0017HC\u001fn,3?amS";
      g[17] = "s})'91s}>{5>i6>e5+nGl0fj";
      g[18] = "|U\u001fb\u001a\u001er\\Xj\u001d\u0005?]\u0015+C&_jEU@\u0010TZ\bx@H#\u0002Yd?\u000b{@eA%\u001e\"uyH;\u0001cWBA\u0000\u0018h}}l\u001a<K@Zz)\u001f)X\u0001|G\u0019U\\\u0003^\u0012$edw;2\u001a^SU\u007f5CKciJ+!Xh\bI::^\b\u0007h\u0002\t|_VF\u0017";
      g[19] = "C'GX~nM.\u0000Pyu\u0000/M\u0011N7w{*r!7L\u0016Xw!2H/#Pzlf\u0011\u0019Y]Ke#\u0006].YB%\b\u0001]L\u001e3#zum^0\u0002cEJC\u0018\u0019AxPg\u0016\u001d}u`X\b8gmb_5,f~QM\u0016!gA1Dv*`\"2[\u0001ZOoC\u001bv,OV";
      g[20] = "Q%1o8\u0005_,vg?\u001e\u0012-;&\u00043\f!zT9\u0006y\u0018Ur\u001a\rR,[J\u001e\bq\f[L\u0001\u000ferVw\u0010 x\u0011YA \bF.)z\u0015\b\u0005uE:8\u001fo-i;#\rU(Z5\u0007 mtT0b$Y.iF\u00072z7o@:_\u0005\neGi)^))ga\tV\u000f-n\u001b";
      g[21] = "hJIM\u0001khJ^\u0011\rdr\u0001^\u000f\rqup\nWZ";
      g[22] = "C'\u007fI9JC'h\u00155EYlh\u000b5P^\u001d:Um\u0014";
      g[23] = "\u0001h\u0017X\u0011X\u0001h\u0000\u0004\u001dW\u001b#\u0000\u001a\u001dB\u001cRTBN";
      g[24] = "\u0003+\u0005)!\u007f\u0003+\u0012u-p\u0019`\u0012k-e\u001e\u0011C4t";
      g[25] = "3kU\u0018\u00056=b\u0012\u0010\u0002-pc_Q.3,E\f\fT=\u0004{L3\u0015<\tc:D\u001bi\u001bMJ\f\n\u001b0g/:\"\u0012\fg7\u0000\\i\u0019::\"%\u000e&^H-\r\u00015~L\u0007$5\u000by0 \u001e:$C-;!\u00183^) 52\u0011g+8_>+T.F\u0018o\u0012v>\u0002\t\u00006~\rG\u0014";
      g[26] = "\u0016!\u0002kg\u0002\u001d.\u0013$\r\u0001\t\"\u0018o";
      g[27] = long.class;
      h[27] = "java/lang/Long";
      g[28] = double.class;
      h[28] = "java/lang/Double";
      g[29] = "5ExF\"\u0019+Mb\tC\u001c+MaIm\u0000";
      g[30] = "w\"dy\u0011?i*~6|%p3sj^>r1";
      g[31] = ",\u0013uCn\u00002\u001bo\f&\u0000(\u0011wK/\u001bh4vL#\u0001/\u001dm";
      g[32] = ",\u001f\u000b\u0018SX2\u0017\u0011W\u000eY4\u001b\u001c\u0014S~2\f\u0018\u0018\u0010";
      g[33] = "\u0010|g\u001ev`\u000et}Q>`\u0014~e\u00167{TMc\u001a<|\u0019|e\u001a";
      g[34] = "I\u0017`\u0002kKG\u001e'\nlP\n\u001fjKO\u0011^4\u000682vs=9\tFhJGw\u0006MckF\f6zqgE \u000bM\u0017\\G>\bfC\u001d\u001f\n'O`L\u0011\f\u001eR\u0016l\u001c=\u001exBA'z\u00075nf\u0005\u0019\tj~\u0017\u0013\u0001]Vg\u0011\u0011/,GIi\u0007\n,L\u001dN\u001c\u0006\u0003tmu:\u0018\u0004G";
      g[35] = "d\u001f";
      g[36] = "\u0001@\u000byV`\u0001@\u001c%Zo\u001b\u000b\u001c;Zz\u001czLb\b;";
      g[37] = "']]Q\u0014k)T\u001aY\u0013pdUW\u00188G=}\u0016P62\u0005U6\u000f\u0011C%\\\"Z3<|\u007f\u0017W\u0004U8\u000f\u0004HHj(K\u001bj4A\u0004^\u0015{?K\b\u000f\u0006V?K\u0012|\u0014V\u001cW9Y'{<S\u000fO\u001a\u00040M\u001bZ\u0018}73x_\u001bjK]>h9P\u001ab~mDq1a\u001e\u00016q<";
      g[38] = "&\u0017gB\u0002[\"\u0001g&\u0019V1\u001bgJ+\u0002uC0\u0018|D!JjX\u0019F<\u000b\u0000M\u0010\\)\u0005`I\u0006\\M";
      g[39] = "\u001eq\u0006\u0016ZNQg]RjQNd\u0001\r\u0006c\u0019$\\SW4Ht\u0006\u000e\u0014TLb\u0006j";
      g[40] = "(#\u0005\u0017\u0006Ox(SC9Xp?A\u0013XUlY\r\u000b\u0003\rm+\u0007@KL\u0017gA\bHL)b\u0003\u001dC3";
      g[41] = "?#L'\u0006p5c^ef)how|\u001a3Rtsy\u0001!r\u0013BqW\"pv@l\u0016H2pX`\u0017,cz_\u007ff";
      g[42] = "0%t\u00021:2)q\u000eJ1)\bh\u000b'Vc46N0$i\u007f~\u000fJf\"\u007f2\n8li7sp";
      g[43] = "\"(Q\u0017\u0014\u0014)\"V\u0005uO~.W\u0001\u0019}#i\r^uA\u007f5S\u0018\u0015Ei57\u000f\u0010XhlW\u0004\u0005TtR";
      g[44] = "+;Ds\u0018u\u007f(\u000f'$~km\u0012\u0017jG+-4vKD\u000e!4|\u0014Y\u0002\u0018 \u0011fR $\u001d5@j(\bM\u0004[C\u007f1#\u0012CX \u001bA<\u001da=\u007f7'~d\u0004*\u00060B!#\u001e\u00033\u001dy\u0015\u0010E,\u001dj\r96\u0006f ':26dP\u001a90\u0011{Xwz%vOf}\f4M\u0019r =M7Vd{y}sXi6>Cv\u001a|=A";
      g[45] = "!7\u000fl|\u007fq<\u001e|\u0012x`y\u001cpua\u0000\r#sPE6\b _( \u0015\u000f\u0019hLl\u00159\u0019@Mr&9:Cl! \u001f\u0007HXM75]Pjv#\u001b\tenc\u000e5\u0003x/g\n)[:o'0\r\\^jP4.\\NVf&)\u0003l|W\b<;;WLqj\u000bz\u007fs=\u00184\u0001( pm\u0014dko0+f?no=*X:,z6U";
      g[46] = "\\G<+=\u001dARn8Z+`M\u0006\u000b;\u0012KVj\u0000g@Zu\b\u001ee }R3!?A\u0019u0(+A}um:\u0013\"Uk\u0007g% mx>1'\u001df\u000b=f\u0014\u0014jR\u0018 \u0016\u0003}Z\n\u0006\u0002\u0002{ef\u0010\u001e\u001cd\n5 (\u0017\u0018v0\u0007\n?J\f\u0006\u0001\u001a\u0012nr'c\u001a\tDy\u0017Z8\u0013O\\<1g\u001dI\tW%6HNK2'+\t$";
      g[47] = "\u000eI#X53\u001eWt\u0005\r;\u000eK-[a\tX\tq\u00011^_T(A|:\u000e^/^\r";
      g[48] = "tcHY\u0018`d}\u001f\u0004 htaFZLZ$\"\u001d\f c|-@^D=%tY=\u001cn|`WYMd{\u007f&";
      g[49] = "\u0019?,rsG\u0010o)3\tI\u001b* ,e{Kfzz\tL\u001fm':0T\u00111-K";
      g[50] = "\u001e&aV=\u0010\u0016li\u0011@JTx=\u0016\u000fb7\u000bm\u0002\tR6d\u001c/>\u001f4l\u0001\b/\u00152\u0014#S\u0002pA2-:{aH%\u0017\u0013:j%\u0016#Z}h)\u0005\u000e\u0011pT<\u001d.: l\u0004i:\u0005\u001b\u001e\u0004=\u001c\u0014\u001cD9\u001632\u0019p?\u0014\u001b\t\u0004A>\u00173\u0013<j\u0011\u0015\u00140&\u0010Im6k.JH22\u000fp\u0013\u0011+Q\u0014,\u001e\u0012*4\u00161_x3=\u000f?W\u0005=3\u0016)/";
      g[51] = "\u0015\b\"\u0003W\u0007\u0001\u0011v\u0005n\u0019\u0011\n\u0019\rQ\u0010\u0010\u000fhU\u0010\u0018\flz\t\u0016\u000e\u000b\u0000x\u0005\u0013\u0002p";
      g[52] = "\u007fiJY\u000f\u000fu)X\u001boI'=F\u000e(YNeX\u0006\u0012F*4R\u0001\r7\u007fiJY\u000f\u000fu)X\u001bo";
      g[53] = "\u0003km|@\u0017\u001be1v1K\u000e~6|]yZ=g'\t.\u00008'fKR\u0018coa1";
      g[54] = ">/s\u00113.7\u007fvPI <:\u007fO%\u0012lv'\u0015I{-4nWw~o!e(";
      g[55] = "^_\u0019\f2?T\u0005FSS3XF(U7!X:FMibOHL\u0006!#5";
      g[56] = ";\u0014J\u000bT\u000b}Q\f^8\u000f.@(\u0001s\bG1;>X7a1\u0018\u001fC-<0A%[\u000fc6\u0001\u0002\u007f\u0018;2(-\b$B\u0012,\u0005[\u0000C<*\u0003\u0007\u0003O(\u001d*wWOVJ\r^#f\u001d\u0017\u001a]$M+IQS4f\u000b\u0000X\u0004:k\u00175Yi+N3#&g\u001a]Q(%\u0002-_\rAa\u0002W>T\u0003\u0004A\u0018~\u0012q\u001eT[h\u0012\u0014\u001cI\u001a\u0002V\u000f\u001aS\u0006>\u001eN\u001aAj";
      g[57] = "U=}U\u0017X\u0013x;\u0000{\\@i$BC|&\f\"g\u0002i!\u0001\u0019P<\u0006(?9ACf6:wP\u0018\u0001U\u000b\u001d\u00065C\u00057\u001b\u0000 I'\u001b\ru%eW<)VBc'\u001a4B\u001bX\u0013\u001a~f\u0014\u00002\u0001 P=\u0007\u0005::RJf597]\u001ch\u0002>8v+\u0005<>(s\u001c\u00070< ?A\u0004P}4Z\u0002K\u0010;F@\u0017\b\u0006;#B\nIl{:M\nFR~xX\u00019";
      g[58] = "w; iyt)37~Hz!=;\u007f$H}|a H#/$&i,r%#9\u0018";
      g[59] = "\u001c-VK>\nM*\u0001KZ\u0002\rb@y9Ya\r\bu\u0002\rX.hw 6y\u0014]I\u0001+S\"V\u0016`,g'\u0004u=7^.Re!<y\u000fwQ%5A\u0013}i ?d'Qn=\u0018^\u0007Xg+\u001d\u001a\ncd\u0003(Puwf\u001b;J#]S!Wcp\u007frf!L\u001e]{k\f{!a)1\u000bF*FI5\u001dFNGEk\r_+EX*g\u001f2JX%Y\u001ap_SZ";
      g[60] = "t\u001b I!=2\u0019i\u001fB<,\u00154O+0\u0015\u001b4_/Vu\u000e\"S=hpL7XB";
      g[61] = "1S5\u0010O\ni\u0012=\f,\u00102\t!\u0019V\u001a3\u0003Y\u0015\u0017\n>\u000f'OLBol=O@\u001b6\u001de\u000eH\u0007U";
      g[62] = "~X{@|\u0019z\b|H@\u001d8IKs{A^+bA\u001aHR(:@&'e\u0005d\u0010=Ih!]@\u0004\u001c~?nO}\u0018W[pm&\u001cx\u0015>w\u000b\u001f~\u001f?\u0015\u0003\u001fd\tdH\u0000=R?dVpEm\n@\u0016+;+=?\u00139#+'ISp1s,XP\u0010\u0004q.o\u0017\u007f\u001c$;R++\u0014s\u0001|K/\u0002se}Gq\u0012j\u0000\u007fZ0x*\u0019pZ?F/[eQ@";
      g[63] = "iR(,w\u0003bG$0I\u0006mK:0%4:\t`ouc;M!&x\beE61I";
      g[64] = "2=exP\"b63,o%q=0|\n^h#f\u007fV%|:2yo";
      g[65] = "\u001bI/\u001a@\u0002\u0010C(\b!YGO)\fMk\u0013\u0003uV\u001f<\u0015Iq\u0006\u001e@EB'R!";
      g[66] = "46\u007f/yt0 \u007fKby#:\u007f'P-gb(w\u0007\u007f3=|5g{%=\u0018";
      g[67] = ";[o\u0018c\nkP9L\\\u0011j!g\u0004fH~SmO.\t\u0004\u0011&Ob\fv\u001bm\u0007#v4PmK&\u0004>\u001b%\n\\Fu\u001bi\u000f.L>S(uc\f<Lh\t3\u0007j\u0018W";
      g[68] = "A>\u001eCU+\t\u007f\u001eQ9l\u001a2\b(F{J*\u001bMDf\u000b@";
      g[69] = "\n\u001b\u0006~2HT\t\u00006I\u0013FL\u001b\u0018\u000f&\u001b\u001e!+-/\t\u000e?\"w$R\u0002+x\u0012\u0015\u0005X>\u0001y\u0011U1^\u0019\u0004&:<={\nF\u0003\u001f<\u000b\u0014-/:\u000f)\u0019\u0006\u0001#\ty\u00070T\u000f\u001e)\u0018\u0010\u0017Q\u001c\t\u000fM _\\:w\u0004\u0017\u0004;=\u0000<0-%v\u000e2,$\f\u0005s3\r\u0007)G6\u001a[\n\u001c\"4\u0007\u001a`^$,\u000b\u001b\u0004\u000f.+\u0014j";
      g[70] = "/P^O\u007f\u0011,F\u000b\bE\u0018:@UV)*n\u0001\u000e\f{}k_PL4\u0019:UWSEA4YH@!\u0010>^W1y\u001e2ADU(\u00145^5";
      g[71] = "3\\Kl'(8IGp\u0019-7EYpu\u001f`\u0007\u0003.%H0E\u0002g|0c\\\u0002)\u0019#6^]iy' ^9+z-'H]zp*89";
      g[72] = "M\u001f}Kc\u0018LT*@R\u0004KC|:3\u001cWyt<5\u001dFA~p0\nGLx\u001bo\u0004A\u0019\u0013\u0013h\u0011Q_o\u000b3YV%";
      g[73] = "\u00030U\u0006e\u001e\u0017)\u0001\u0000\\\u000b\u00070\u0012\u0001&e\u00005\t\u0016b\u0006\u0014%\f\u0017\\\u0000\u0002o\u0004U'\u0014\u001b;\u0002l";
   }

   static {
      long[] var22 = new long[]{
         -6884546109027871793L,
         4432675025818199831L,
         -1844914809990558868L,
         773535246332942478L,
         3774277713908770343L,
         7080706303682795894L,
         9077803989165005777L,
         1345819016705942629L,
         -9021948631134871464L,
         4219588992089759442L,
         8385733168551737619L,
         -7361546983698010570L,
         -5961929279024957581L,
         -804111995752143909L,
         -5155693938964075524L,
         6702412354506958259L,
         -3714909117545235497L,
         6505832106829166926L,
         -2963231713618440971L,
         3752688087302285522L,
         -6933810865960303439L,
         -8363092849127336303L,
         -1043239083261018090L,
         8472306387755421447L,
         -4741705192822458031L,
         725266009038633270L,
         -4637895662203436791L,
         6353766633288687406L,
         7826742794148247926L,
         92340795675843259L,
         -4988971550205050950L,
         8821394264552647503L,
         -4997287131705771102L,
         -8785044642794293884L,
         -9104968047124372947L,
         -5437597570346027844L,
         -1598196085729195174L,
         3615231024614909287L,
         5204446157280415580L
      };
      c = var22;
      Integer[] var23 = new Integer[39];
      d = var23;
      long[] var24 = new long[]{
         3997850216935054368L, 2476236920544722530L, 6520242691558712208L, 21356888058018929L, 8844040326310660174L, 6416648986799552865L
      };
      e = var24;
      Long[] var25 = new Long[6];
      f = var25;
      Object[] var26 = new Object[]{
         "U\u001a?9j\u000eU\u001a(ef\u0001OQ({f\u0014H y$4_",
         int.class,
         "`\u0017`H\u0004jn\u001e'@\u0003q#\u001fj\u0001.IY4?\u0011URo8&P^fE\"\fu5C|47\u0017\u001fS:\u0002)n'4k'6r#itC#I9P\\1\ti\u0001\\W\nzF\u001e5k\u000b7s\tN[$:V^Bt\u0007\bo$r{\u0016%u:vC8*A\u001eLA\u0013:\u00165ih'6\u0015\\",
         "]~?\u0013\u00062]~(O\n=G5(Q\n(@Dz\u000e[b",
         "g\u001e476\u000by\u0016.xK\u001by",
         "5\f&Z\u000b\u00015\f1\u0006\u0007\u000e/G1\u0018\u0007\u001b(6`FRP",
         float.class,
         "M'1F\u0006\"M'&\u001a\n-Wl&\u0004\n8P\u001dt^^|",
         "\\@\u00075M_RI@=JD\u001fH\r|aD|jO\u001cggru{+lsRqslj@f@\u0010\u0013grU\u0016M p_gVC\u0011bEt}X-^]cH[\u000emaW\u0016C.\u0014\bptx\u0016hsuw~\u001f]\u0006g\u0014A\u0001id_V\u001a?W[|SyoN\t}\u0016\u00103FauIH>P",
         boolean.class,
         "DFp*?(OIaeS+AKc*\u007f",
         ")\u0002\\D3q7\nF\u000bQm0\u0017",
         "K K`\u0002o@/Z/caK$^u",
         "q~\u0011MZ`zq\u0000\u00022`t~\u0013",
         "EC}\u0005\u0007gECjY\u000bh_\bjG\u000b}Xy?\u0018R",
         "'0e:\u0007Q'0rf\u000b^={rx\u000bK:\n#\"R\b",
         "*o=6L\u0010$fz>K\u000big7\u007fWKw\u007f+\u000eb<\u0005>d+D0=:z\u001fQI%y&*a\n%>]b|\u0012%OxcQ\u0012>Y$:b1*r\u007fm\u0016\u0007\nLz1s/\u0001Z~\to\r=9*.K\t!lR#T\u0015.n#8o\u00061OA\u000bC\u000e\u0017HC\u001fn,3?amS",
         "s})'91s}>{5>i6>e5+nGl0fj",
         "|U\u001fb\u001a\u001er\\Xj\u001d\u0005?]\u0015+C&_jEU@\u0010TZ\bx@H#\u0002Yd?\u000b{@eA%\u001e\"uyH;\u0001cWBA\u0000\u0018h}}l\u001a<K@Zz)\u001f)X\u0001|G\u0019U\\\u0003^\u0012$edw;2\u001a^SU\u007f5CKciJ+!Xh\bI::^\b\u0007h\u0002\t|_VF\u0017",
         "C'GX~nM.\u0000Pyu\u0000/M\u0011N7w{*r!7L\u0016Xw!2H/#Pzlf\u0011\u0019Y]Ke#\u0006].YB%\b\u0001]L\u001e3#zum^0\u0002cEJC\u0018\u0019AxPg\u0016\u001d}u`X\b8gmb_5,f~QM\u0016!gA1Dv*`\"2[\u0001ZOoC\u001bv,OV",
         "Q%1o8\u0005_,vg?\u001e\u0012-;&\u00043\f!zT9\u0006y\u0018Ur\u001a\rR,[J\u001e\bq\f[L\u0001\u000ferVw\u0010 x\u0011YA \bF.)z\u0015\b\u0005uE:8\u001fo-i;#\rU(Z5\u0007 mtT0b$Y.iF\u00072z7o@:_\u0005\neGi)^))ga\tV\u000f-n\u001b",
         "hJIM\u0001khJ^\u0011\rdr\u0001^\u000f\rqup\nWZ",
         "C'\u007fI9JC'h\u00155EYlh\u000b5P^\u001d:Um\u0014",
         "\u0001h\u0017X\u0011X\u0001h\u0000\u0004\u001dW\u001b#\u0000\u001a\u001dB\u001cRTBN",
         "\u0003+\u0005)!\u007f\u0003+\u0012u-p\u0019`\u0012k-e\u001e\u0011C4t",
         "3kU\u0018\u00056=b\u0012\u0010\u0002-pc_Q.3,E\f\fT=\u0004{L3\u0015<\tc:D\u001bi\u001bMJ\f\n\u001b0g/:\"\u0012\fg7\u0000\\i\u0019::\"%\u000e&^H-\r\u00015~L\u0007$5\u000by0 \u001e:$C-;!\u00183^) 52\u0011g+8_>+T.F\u0018o\u0012v>\u0002\t\u00006~\rG\u0014",
         "\u0016!\u0002kg\u0002\u001d.\u0013$\r\u0001\t\"\u0018o",
         long.class,
         double.class,
         "5ExF\"\u0019+Mb\tC\u001c+MaIm\u0000",
         "w\"dy\u0011?i*~6|%p3sj^>r1",
         ",\u0013uCn\u00002\u001bo\f&\u0000(\u0011wK/\u001bh4vL#\u0001/\u001dm",
         ",\u001f\u000b\u0018SX2\u0017\u0011W\u000eY4\u001b\u001c\u0014S~2\f\u0018\u0018\u0010",
         "\u0010|g\u001ev`\u000et}Q>`\u0014~e\u00167{TMc\u001a<|\u0019|e\u001a",
         "I\u0017`\u0002kKG\u001e'\nlP\n\u001fjKO\u0011^4\u000682vs=9\tFhJGw\u0006MckF\f6zqgE \u000bM\u0017\\G>\bfC\u001d\u001f\n'O`L\u0011\f\u001eR\u0016l\u001c=\u001exBA'z\u00075nf\u0005\u0019\tj~\u0017\u0013\u0001]Vg\u0011\u0011/,GIi\u0007\n,L\u001dN\u001c\u0006\u0003tmu:\u0018\u0004G",
         "d\u001f",
         "\u0001@\u000byV`\u0001@\u001c%Zo\u001b\u000b\u001c;Zz\u001czLb\b;",
         "']]Q\u0014k)T\u001aY\u0013pdUW\u00188G=}\u0016P62\u0005U6\u000f\u0011C%\\\"Z3<|\u007f\u0017W\u0004U8\u000f\u0004HHj(K\u001bj4A\u0004^\u0015{?K\b\u000f\u0006V?K\u0012|\u0014V\u001cW9Y'{<S\u000fO\u001a\u00040M\u001bZ\u0018}73x_\u001bjK]>h9P\u001ab~mDq1a\u001e\u00016q<",
         "&\u0017gB\u0002[\"\u0001g&\u0019V1\u001bgJ+\u0002uC0\u0018|D!JjX\u0019F<\u000b\u0000M\u0010\\)\u0005`I\u0006\\M",
         "\u001eq\u0006\u0016ZNQg]RjQNd\u0001\r\u0006c\u0019$\\SW4Ht\u0006\u000e\u0014TLb\u0006j",
         "(#\u0005\u0017\u0006Ox(SC9Xp?A\u0013XUlY\r\u000b\u0003\rm+\u0007@KL\u0017gA\bHL)b\u0003\u001dC3",
         "?#L'\u0006p5c^ef)how|\u001a3Rtsy\u0001!r\u0013BqW\"pv@l\u0016H2pX`\u0017,cz_\u007ff",
         "0%t\u00021:2)q\u000eJ1)\bh\u000b'Vc46N0$i\u007f~\u000fJf\"\u007f2\n8li7sp",
         "\"(Q\u0017\u0014\u0014)\"V\u0005uO~.W\u0001\u0019}#i\r^uA\u007f5S\u0018\u0015Ei57\u000f\u0010XhlW\u0004\u0005TtR",
         "+;Ds\u0018u\u007f(\u000f'$~km\u0012\u0017jG+-4vKD\u000e!4|\u0014Y\u0002\u0018 \u0011fR $\u001d5@j(\bM\u0004[C\u007f1#\u0012CX \u001bA<\u001da=\u007f7'~d\u0004*\u00060B!#\u001e\u00033\u001dy\u0015\u0010E,\u001dj\r96\u0006f ':26dP\u001a90\u0011{Xwz%vOf}\f4M\u0019r =M7Vd{y}sXi6>Cv\u001a|=A",
         "!7\u000fl|\u007fq<\u001e|\u0012x`y\u001cpua\u0000\r#sPE6\b _( \u0015\u000f\u0019hLl\u00159\u0019@Mr&9:Cl! \u001f\u0007HXM75]Pjv#\u001b\tenc\u000e5\u0003x/g\n)[:o'0\r\\^jP4.\\NVf&)\u0003l|W\b<;;WLqj\u000bz\u007fs=\u00184\u0001( pm\u0014dko0+f?no=*X:,z6U",
         "\\G<+=\u001dARn8Z+`M\u0006\u000b;\u0012KVj\u0000g@Zu\b\u001ee }R3!?A\u0019u0(+A}um:\u0013\"Uk\u0007g% mx>1'\u001df\u000b=f\u0014\u0014jR\u0018 \u0016\u0003}Z\n\u0006\u0002\u0002{ef\u0010\u001e\u001cd\n5 (\u0017\u0018v0\u0007\n?J\f\u0006\u0001\u001a\u0012nr'c\u001a\tDy\u0017Z8\u0013O\\<1g\u001dI\tW%6HNK2'+\t$",
         "\u000eI#X53\u001eWt\u0005\r;\u000eK-[a\tX\tq\u00011^_T(A|:\u000e^/^\r",
         "tcHY\u0018`d}\u001f\u0004 htaFZLZ$\"\u001d\f c|-@^D=%tY=\u001cn|`WYMd{\u007f&",
         "\u0019?,rsG\u0010o)3\tI\u001b* ,e{Kfzz\tL\u001fm':0T\u00111-K",
         "\u001e&aV=\u0010\u0016li\u0011@JTx=\u0016\u000fb7\u000bm\u0002\tR6d\u001c/>\u001f4l\u0001\b/\u00152\u0014#S\u0002pA2-:{aH%\u0017\u0013:j%\u0016#Z}h)\u0005\u000e\u0011pT<\u001d.: l\u0004i:\u0005\u001b\u001e\u0004=\u001c\u0014\u001cD9\u001632\u0019p?\u0014\u001b\t\u0004A>\u00173\u0013<j\u0011\u0015\u00140&\u0010Im6k.JH22\u000fp\u0013\u0011+Q\u0014,\u001e\u0012*4\u00161_x3=\u000f?W\u0005=3\u0016)/",
         "\u0015\b\"\u0003W\u0007\u0001\u0011v\u0005n\u0019\u0011\n\u0019\rQ\u0010\u0010\u000fhU\u0010\u0018\flz\t\u0016\u000e\u000b\u0000x\u0005\u0013\u0002p",
         "\u007fiJY\u000f\u000fu)X\u001boI'=F\u000e(YNeX\u0006\u0012F*4R\u0001\r7\u007fiJY\u000f\u000fu)X\u001bo",
         "\u0003km|@\u0017\u001be1v1K\u000e~6|]yZ=g'\t.\u00008'fKR\u0018coa1",
         ">/s\u00113.7\u007fvPI <:\u007fO%\u0012lv'\u0015I{-4nWw~o!e(",
         "^_\u0019\f2?T\u0005FSS3XF(U7!X:FMibOHL\u0006!#5",
         ";\u0014J\u000bT\u000b}Q\f^8\u000f.@(\u0001s\bG1;>X7a1\u0018\u001fC-<0A%[\u000fc6\u0001\u0002\u007f\u0018;2(-\b$B\u0012,\u0005[\u0000C<*\u0003\u0007\u0003O(\u001d*wWOVJ\r^#f\u001d\u0017\u001a]$M+IQS4f\u000b\u0000X\u0004:k\u00175Yi+N3#&g\u001a]Q(%\u0002-_\rAa\u0002W>T\u0003\u0004A\u0018~\u0012q\u001eT[h\u0012\u0014\u001cI\u001a\u0002V\u000f\u001aS\u0006>\u001eN\u001aAj",
         "U=}U\u0017X\u0013x;\u0000{\\@i$BC|&\f\"g\u0002i!\u0001\u0019P<\u0006(?9ACf6:wP\u0018\u0001U\u000b\u001d\u00065C\u00057\u001b\u0000 I'\u001b\ru%eW<)VBc'\u001a4B\u001bX\u0013\u001a~f\u0014\u00002\u0001 P=\u0007\u0005::RJf597]\u001ch\u0002>8v+\u0005<>(s\u001c\u00070< ?A\u0004P}4Z\u0002K\u0010;F@\u0017\b\u0006;#B\nIl{:M\nFR~xX\u00019",
         "w; iyt)37~Hz!=;\u007f$H}|a H#/$&i,r%#9\u0018",
         "\u001c-VK>\nM*\u0001KZ\u0002\rb@y9Ya\r\bu\u0002\rX.hw 6y\u0014]I\u0001+S\"V\u0016`,g'\u0004u=7^.Re!<y\u000fwQ%5A\u0013}i ?d'Qn=\u0018^\u0007Xg+\u001d\u001a\ncd\u0003(Puwf\u001b;J#]S!Wcp\u007frf!L\u001e]{k\f{!a)1\u000bF*FI5\u001dFNGEk\r_+EX*g\u001f2JX%Y\u001ap_SZ",
         "t\u001b I!=2\u0019i\u001fB<,\u00154O+0\u0015\u001b4_/Vu\u000e\"S=hpL7XB",
         "1S5\u0010O\ni\u0012=\f,\u00102\t!\u0019V\u001a3\u0003Y\u0015\u0017\n>\u000f'OLBol=O@\u001b6\u001de\u000eH\u0007U",
         "~X{@|\u0019z\b|H@\u001d8IKs{A^+bA\u001aHR(:@&'e\u0005d\u0010=Ih!]@\u0004\u001c~?nO}\u0018W[pm&\u001cx\u0015>w\u000b\u001f~\u001f?\u0015\u0003\u001fd\tdH\u0000=R?dVpEm\n@\u0016+;+=?\u00139#+'ISp1s,XP\u0010\u0004q.o\u0017\u007f\u001c$;R++\u0014s\u0001|K/\u0002se}Gq\u0012j\u0000\u007fZ0x*\u0019pZ?F/[eQ@",
         "iR(,w\u0003bG$0I\u0006mK:0%4:\t`ouc;M!&x\beE61I",
         "2=exP\"b63,o%q=0|\n^h#f\u007fV%|:2yo",
         "\u001bI/\u001a@\u0002\u0010C(\b!YGO)\fMk\u0013\u0003uV\u001f<\u0015Iq\u0006\u001e@EB'R!",
         "46\u007f/yt0 \u007fKby#:\u007f'P-gb(w\u0007\u007f3=|5g{%=\u0018",
         ";[o\u0018c\nkP9L\\\u0011j!g\u0004fH~SmO.\t\u0004\u0011&Ob\fv\u001bm\u0007#v4PmK&\u0004>\u001b%\n\\Fu\u001bi\u000f.L>S(uc\f<Lh\t3\u0007j\u0018W",
         "A>\u001eCU+\t\u007f\u001eQ9l\u001a2\b(F{J*\u001bMDf\u000b@",
         "\n\u001b\u0006~2HT\t\u00006I\u0013FL\u001b\u0018\u000f&\u001b\u001e!+-/\t\u000e?\"w$R\u0002+x\u0012\u0015\u0005X>\u0001y\u0011U1^\u0019\u0004&:<={\nF\u0003\u001f<\u000b\u0014-/:\u000f)\u0019\u0006\u0001#\ty\u00070T\u000f\u001e)\u0018\u0010\u0017Q\u001c\t\u000fM _\\:w\u0004\u0017\u0004;=\u0000<0-%v\u000e2,$\f\u0005s3\r\u0007)G6\u001a[\n\u001c\"4\u0007\u001a`^$,\u000b\u001b\u0004\u000f.+\u0014j",
         "/P^O\u007f\u0011,F\u000b\bE\u0018:@UV)*n\u0001\u000e\f{}k_PL4\u0019:UWSEA4YH@!\u0010>^W1y\u001e2ADU(\u00145^5",
         "3\\Kl'(8IGp\u0019-7EYpu\u001f`\u0007\u0003.%H0E\u0002g|0c\\\u0002)\u0019#6^]iy' ^9+z-'H]zp*89",
         "M\u001f}Kc\u0018LT*@R\u0004KC|:3\u001cWyt<5\u001dFA~p0\nGLx\u001bo\u0004A\u0019\u0013\u0013h\u0011Q_o\u000b3YV%",
         "\u00030U\u0006e\u001e\u0017)\u0001\u0000\\\u000b\u00070\u0012\u0001&e\u00005\t\u0016b\u0006\u0014%\f\u0017\\\u0000\u0002o\u0004U'\u0014\u001b;\u0002l"
      };
      g = var26;
      String[] var27 = new String[74];
      var27[1] = "java/lang/Integer";
      var27[6] = "java/lang/Float";
      var27[9] = "java/lang/Boolean";
      var27[27] = "java/lang/Long";
      var27[28] = "java/lang/Double";
      h = var27;
      Block var21 = Blocks.RESPAWN_ANCHOR;
      Block var20 = Blocks.REINFORCED_DEEPSLATE;
      Block var19 = Blocks.CRYING_OBSIDIAN;
      Block var18 = Blocks.OBSIDIAN;
      m$$LOlGAaNSQcDCuRBY5CiCd1t8LONJnbzQ4AQmMHRRDg8C5OVzXg3eu5L2AVq1EixrL56r0w1gcDZu1pfqnX5tYYkW9KvRnkXzm = List.of(var18, var19, var20, var21);
   }
}
