package me.mioclient;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;

public final class MioType0916 extends MioType1662 {
   private final List m$$h6npGhLKLZnt3GLs15uYb7qgecpcBpV8FgEXYGkRR1dItaoxvNEBRvapTXBiszm1pzV6rX35G3ZyB9fz3pB9VvprpmHcpkQpP = new MioType0554(10000);
   private static int protectionSeed = 1822986721;
   private static final long[] f;
   private static final Integer[] g;
   private static final long[] h;
   private static final Long[] i;
   private static final Object[] p;
   private static final String[] q;

   public MioType0916(NewChunksModule var1) {
      super(var1);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(WorldChunk var1, ChunkPos var2) {
      synchronized (this.m$$h6npGhLKLZnt3GLs15uYb7qgecpcBpV8FgEXYGkRR1dItaoxvNEBRvapTXBiszm1pzV6rX35G3ZyB9fz3pB9VvprpmHcpkQpP) {
         int var8 = 338018173;
         ChunkPos var7 = var2;
         WorldChunk var6 = var1;
         MioType0916 var5 = this;
         var5.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var7, var8);
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208 var1) {
      synchronized (this.m$$h6npGhLKLZnt3GLs15uYb7qgecpcBpV8FgEXYGkRR1dItaoxvNEBRvapTXBiszm1pzV6rX35G3ZyB9fz3pB9VvprpmHcpkQpP) {
         List var6 = this.m$$h6npGhLKLZnt3GLs15uYb7qgecpcBpV8FgEXYGkRR1dItaoxvNEBRvapTXBiszm1pzV6rX35G3ZyB9fz3pB9VvprpmHcpkQpP;
         Iterator var3 = var6.iterator();

         while (true) {
            Iterator var7 = var3;
            if (!var7.hasNext()) {
               return;
            }

            Iterator var8 = var3;
            BlockPos var4 = (BlockPos)var8.next();
            Box var10000 = new Box(var4);
            int var10 = -303994655;
            Box var9 = var10000;
            if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var9, var10)) {
               ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var22 = ((Entity)var11).getEyePos();
               BlockPos var12 = var4;
               Vec3d var10001 = var12.toCenterPos();
               int var15 = -701744804;
               Vec3d var14 = var10001;
               Vec3d var13 = var22;
               float var23 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                  var13, var14, var15
               );
               int var16 = 1132462080;
               if (!(var23 > 256.0F)) {
                  MioType1208 var17 = var1;
                  MatrixStack var24 = var17.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  MioType0042 var18 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$kQQE4l2yLs0mW0DF0RjyPdiWiuYNCxc7AhH1XcEeteEb6rVSqIVutKdU31Od7wr2FVfAhq9Gw1OW4YqcCf8eMfCPUTUrQDxjL;
                  Color var10002 = (Color)var18.getValue();
                  MioType0042 var19 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$k3RBz1SiHyUmBRYJf6vLy7mvndSi5e6IV3wBjQ4oUIMSKzeovIr9Z3W6dQKyvGdnkoRFV1oQg1eLD5P9yypLTddFRijQbrXr9;
                  Float var20 = (Float)var19.getValue();
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var4, var10002, var20);
               }
            }
         }
      }
   }

   @Override
   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI() {
      super.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
      synchronized (this.m$$h6npGhLKLZnt3GLs15uYb7qgecpcBpV8FgEXYGkRR1dItaoxvNEBRvapTXBiszm1pzV6rX35G3ZyB9fz3pB9VvprpmHcpkQpP) {
         List var3 = this.m$$h6npGhLKLZnt3GLs15uYb7qgecpcBpV8FgEXYGkRR1dItaoxvNEBRvapTXBiszm1pzV6rX35G3ZyB9fz3pB9VvprpmHcpkQpP;
         var3.clear();
      }
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$3gfJQnLXZkHDiU0T8qjjgBuwwAtSy0dgfGsmLsjFZQqP9r8xfPuRV0EKG8mzduTCL9RyiN1lT7jB2gugx8gjeOtaNIMG2MpQf;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(WorldChunk var1, ChunkPos var2, int var3) {
      int var4 = 0;

      while (true) {
         int var9 = ((97180541 + (protectionSeed - var3) >>> 6 | 97180541 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3;
         if (var4 >= (Integer.reverseBytes(var9) ^ protectionSeed)) {
            return;
         }

         int var5 = 0;

         while (true) {
            float var10000 = var5;
            int var10 = 1234132848;
            int var10001 = (Integer.reverseBytes(var10) ^ var3 - 37) + 43 << 16;
            int var11 = 1234132848;
            int var12 = (var10001 | (Integer.reverseBytes(var11) ^ var3 - 37) + 43 >>> 16) ^ 1822986762;
            int var13 = Integer.reverse(var12) - 37;
            if (!(var10000 < MioType1312.m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(var13))) {
               var4++;
               break;
            }

            for (int var6 = 0; var6 < (1201598459 + (~var3 & protectionSeed) ^ var3 >>> 3) - -1297987708; var6++) {
               int var17 = var6;
               int var16 = var5;
               int var15 = var4;
               WorldChunk var14 = var1;
               FluidState var7 = var14.getFluidState(var15, var16, var17);
               FluidState var18 = var7;
               if (!var18.isEmpty()) {
                  FluidState var19 = var7;
                  if (!var19.isStill()) {
                     FluidState var20 = var7;
                     var10000 = var20.getHeight();
                     int var21 = (-1199836927 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3);
                     if (var10000 == Float.intBitsToFloat(var21)) {
                        BlockPos var23 = new BlockPos(var4, var5 - 1, var6);
                        WorldChunk var22 = var1;
                        BlockState var8 = var22.getBlockState(var23);
                        BlockState var24 = var8;
                        FluidState var25 = ((AbstractBlockState)var24).getFluidState();
                        if (var25.isEmpty()) {
                           BlockState var26 = var8;
                           if (!((AbstractBlockState)var26).isAir()) {
                              continue;
                           }
                        }

                        List var32 = this.m$$h6npGhLKLZnt3GLs15uYb7qgecpcBpV8FgEXYGkRR1dItaoxvNEBRvapTXBiszm1pzV6rX35G3ZyB9fz3pB9VvprpmHcpkQpP;
                        ChunkPos var27 = var2;
                        int var10003 = var27.getStartX() + var4;
                        ChunkPos var28 = var2;
                        BlockPos var30 = new BlockPos(var10003, var5, var28.getStartZ() + var6);
                        List var29 = var32;
                        var29.add(var30);
                     }
                  }
               }
            }

            var5++;
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -148849487437113562L,
         5838883097763631662L,
         2451393735782762955L,
         3028607488707447199L,
         -878753978825913321L,
         -5857048075267328990L,
         -2731755862349761643L,
         2003252447948446830L,
         6210977962108707409L,
         4574807871951515462L,
         -6185953223380549622L,
         5305484619976811057L,
         -2567153253129465046L,
         5495400779847454858L,
         5618682264194980139L,
         -4191398225958494021L,
         -2618797004488113555L,
         -7379195578012089219L,
         5521920827070411184L,
         6555089563202350058L,
         7125137000369199645L,
         -1475948859722660680L,
         6614190508561966354L,
         -8645983649233069230L,
         -5424941657841744754L,
         -8411498861442535951L,
         93832998551684327L,
         -3735975637471637853L,
         -7381715914248437717L,
         -2132048773016732323L,
         -896386145731597080L,
         3167038976890196677L,
         -2938085473876369726L,
         2527792761950809859L,
         -5540139812337896810L,
         1263426583919672015L,
         -2956077268149445412L,
         6753470449034093229L,
         6153665002611912803L,
         -3103216226534300197L,
         -4565641776085539589L
      };
      f = var0;
      Integer[] var1 = new Integer[41];
      g = var1;
      long[] var2 = new long[]{7461193594855237890L, 5862034160231258970L, 7558486344127767075L};
      h = var2;
      Long[] var3 = new Long[3];
      i = var3;
      Object[] var4 = new Object[]{
         "xG+RGLxG<\u000eKCb\f<\u0010KVe}lJ\u001b\u0015",
         boolean.class,
         "\u0006-NQ6a\u0006-Y\r:n\u001cfY\u0013:{\u001b\u0017\u000bFi;",
         int.class,
         "\u001e('1Y[\u001e(0mUT\u0004c0sUA\u0003\u0012a)\f\u0002",
         float.class,
         "nlS\u001a2?pdIUP#wy",
         "@AZ4p KNK{\u0011.@EO!",
         "QhwmxZZgf\"\u0010ZThu",
         " p>0W\u0012 p)l[\u001d:;)r[\b=Jx&\u000bC",
         "c\u0012J-Jmc\u0012]qFbyY]oFw~(\f0\u0014<",
         "F}[\u0005\u0003\u0010MrJJd\u0012XyJ\u0001_",
         "\u0011]\\V\u001d#\u001fT\u001b^\u001a8RUV\u001f\u001f';\u000bCN>#NW@H= \u0018q\u001cW\u001a*1W?n<\u0018DT9sL\n\u000bY#p\u0018\u000fDH:\r? \u0006q8x6'1~\u0001\u0002 =\tK<]2%\u001a\u000e\u001bQ#\u0016JN\u001fM\u0003\"\u0004Q3V\u0005\"&I\u001cs'\u0002\u001e\f\u0003B\u0007\u001b.P\u0013h3",
         "\u0010x!t\\5\u001eqf|[.Sp+=p\u0019\nXju~l2pJ*Y\u001d\u0012y^\u007f{bKZkrL\u000b\u000f*xm\u00004\u001fngO|\u001f3{i^w\u0015?*zsw\u0015%YhsT\t\u000e|[^t\r8jf!x\u0013,\u007fdX\u007fmOzgO\u0003\u0003\tMEuR<IH8Ty?)$JTt",
         long.class,
         "i0]f\f\\b?L)`_l=NfL",
         "\fk\u000f\u0016E\u001e\u0002bH\u001eB\u0005Oc\u0005_\u001c&/TU!\u001f\u0010$d\u0018\f\u001fHS<I\u0010`\u000b\u000b~u5z\u001eRKi<d\u0001\u0013iR5_\u0018\u0018Cm\u0018E<;~J\u000ev\u001fYf\u0011\b\u0018\u0019%b\u0013*M$\u0015ZgOm\u001a.mE\u000bjC;]y>t!(V\u0018=e:.6\u0017\u001c]\t\faF2H",
         "zuPH}kt|\u0017@zp9}Z\u0001CLQ\"0@ZJsT?nBtpw\u0006k%bS\\\u000eb_Un#HG[u|H0RCe%E\u001cKZ3V$\u000b\u0016NAbj\u001b\u001cMk'E*j[oB]$| tcr\rpQt\\C\u0012DR1 ]5\u0014MM_cN\u001dfK&b\b\\U",
         void.class,
         "x\u0002\u001fI`/f\n\u0005\u0006\u0007.w\u0011\b\\!(",
         "v\u0012\u000e|s#x\u001bItt85\u001a\u00045S\u0015\"=kc{zi0\u0013eI-HNBIw\u001fx5FK}\u0019#&vfV\u0004XATZH\u000fl la|}J&o$T\u0001OAo[N4~'Y(\\\u0002nEq},\u0019.5\u0013[k\rc\u0004cWp*M\u0011RXt-_=MI/\u0000K$T\\b",
         "<0opA`<0x,Mo&{x2Mz!\n)j\u001f",
         "/|a;qZ!u&3vAltkrpw\u001b,\u0017\u001a~M:x\u00195P[;z%g^`+Z($sc\u0011)\u001ano\u0003\u0018\u007f\u0015\u001d|\u00008o*:qa&w>!zy6@,,{\u0001\fq\bb.s\u0005Vv\u001eiL\u0017}\u0001\u001da]8}\b&tcrNw9|F\u0013J\u0006\u0003Z\u0004\u0012\\y5q",
         "9\\\u000bq+\t9\\\u001c-'\u0006#\u0017\u001c3'\u0013$fKj~W",
         "%1\u0011g;2%1\u0006;7=?z\u0006%7(8\u000bR}`",
         "\u0004\u001ddrEX\n\u0014#zBCG\u0015n;a\u0002\u0013>\u0002H\u001ce>7=yh{\u0007Msvcp&L\bFTb*O${c\u0004\u0011M:xHPP\u0015\u000eWas\u0001\u001b\bn|\u0005!\u00169nVQ\f-~w\u001b}+\u000f\u001dyDmZ\u0019\u0005-xt\\\u001b+\\iZ$\r\u000e\\b\u000e\u0003\u0016\u0002sZ~80\u001cti",
         "F!x$\u0005XF!ox\tW\\jof\tB[\u001b>9P",
         "g@u5s7i\u0012t=\u001a.fSbW'xaOg=k:qI\u001e",
         "^=p2\u001aq\bkv!h~\bp+<\u0004L_2qbU\u001b\\=9>\u0019y\u001fv 9h",
         "\u0002='*<\u001f\u0002\"\"4\u0006\bR6Xl6\u000bR#2 t\u001bTZa`t\u0004O8\"+m\u0003>",
         "\t8VEh\f\r'O\u0004\u0005QR?\u007fYyKh${\\bYHC\u000f\u0006iIZ8LE|\t4\u007f\t\u0003oRU,_Zg0",
         "~!n\u007fg\u0005?7uc\u0002>\u000b?NKc\u0007 $\"@?U1\u0007@^=5\u0016 {agTr\u0007xhsT\u0016\u0007%zK7>\u0019O'}5\u0006\nvq\u007f\b\ryu&L\u0001\u0001 P`N\u0016\u0016(BFZ\u0017\u0010\u0017.PF\t\u000fx}`p\u0002s\u0004xGR*!~NAB\u0007\u0005\u0000o#B\u001c/\u000b_\u001a3\u0013r /dk\n39\u001f <\u00006)dc\u007f\u0015vG",
         "\u00111B\u000b\u0005\u007f\u0011.G\u0015?jI;T\n?m\u00167[J\u0007?\u0011oSp",
         "~51cgXki<\u0001iTg90m[\u0000&fh8\f\u0000*+2pnCa25\u0001",
         "S\n):Q\u0016^L/>6\u0014Q\n44Z&\u0007Mil\u000fqRL6)W\u000e\\\u0011476",
         "=1pE\u0007z00d]j:`sr\\\u0011-\r7!J\u0013.vtb_S@73s_\u0004;tpf\u001fj",
         "\\`\u0000e.SRxBzV\u000e\u0010//l\u000e\u0002qM?]i\u000fRg%g\u0014\u0006PzNb\u0013-z_\u000fz\u0014\u0005y`\u001c]3VY@\u0019%iTxE3#\fZs2:E\f-a>\u000fq\u000fR\u007f^\u0000s\u001aWf\u007f=C\u001a\u001a\\[\u0001\\o\u0001f\\FW\u0015\u0010weAc?\u001b\\`\u0014n1\"za\u0005\u001c7\u0002\\j\u001f~4\f\u0002s\u007f&h\u0007Em\u0004e+\u0012\u0005\u0003F-$\u000eMa\u0005f=\t<",
         "\rI\u0014y}M\rV\u0011gGRMC\u0011k;TK.\u0007a,QXQ\t3-Y1",
         "\u0018\u0015r\u001c'0H\u0018`NM+\u0004DIK\u001f*N5!>\u0011rb9@\f\u00063p9R( \u0015P\bIB/$x\tk\u000e)!r\u0003[\u001cu-V\u0019/,\u0004%NQ^M'\u0000h&t\u001e\b\bY'\u007f\u0003\u0010%J!k)\u000f0z!{\u0013&\u0016J2p\u0016$?H\u0011Q,\u0014\u0011Z\u0016V\b|\u000fx3WswpD\u0011~\b43QQ\u0010OquB\nq\u001c',Jh",
         "*+hzWA-.g+6U-l_yRG-\u0010< \\V9zpbLP@",
         "Z+2}\u0002\u0004W*&eoD\u0007i0d\u0014S f!s\u0014>P)1g\u0001E\u0013j$'o\u0004T{$p\u0014G\u0017nd\u001e",
         "\u0013\u0012\u001c[\f\u0017\u0006N\u00119\u0002\u001b\n\u001e\u001dU0OKAD\bgOG\f\u001fH\u0005\f\f\u0015\u00189",
         "O}v=\"y\u000bim*F'\u001b~m&*\u0015F97qFxHnt/=;\u000b{4A",
         "U{0\u000e3R\u0000b*I\fH[l7YeDbb7Ia\"\u0005:!Q}@Fq8V\f",
         "\"b $MH7>-FCD;n!*q\u0013\u007f1v{&\u0015{5,$GF-l$F",
         "\u000b\u001af0.!\u000f\u0005\u007fqCsR\u0006l1\u001dtR\u001chM\u007f!\r\u000bg,,wT\u0003\u0005",
         "p(=ew\u0000r/*wO\u00050z.F4[A\u000b&H\u0006\u0012W):d\u007f%})\u001bV5+c\b;b+\u0007-\u001b\u0005_5%{hv9\u000e\u0005A1%At;D\u000b:bp1x+'t\u0000\u0018!f\u0003<0)`-=F\u0004/ \r?y\u0001\u0018r<\"d\u0001\"X\u0015\u000bZ-.-*\u001f6,\u0012M\fw\u0006!Z~,&y/\u0007|2Ghu\u0002f78f(\u0000xV}8#\u0019r->{6Y\u001cj{=%\u0002}9-d-`",
         "3y_I\u0003\u0017'y[I}\u0019q;Eo;>3vku%M$'\u0019X&\u00106^|y>\u0018\u001b,aD\u001e.\u0016in\b6\f\u0003INr\u0004\u0006/Fbs\u001e6\u0014~\u001e\u000f30$xz~8<\u001aKK{\u001e\u001c3,ZY?\u000e\u0002*[\fM\u0000\u0002S@y0:&M~p\u0017\u0007/r\u001an\u001c\"ei\u001f4\u0012F`q\u001c]\u001e\fgj ",
         "\u001fw^Xg\u007fF9QS\u0005{Lu\u000fFiI\u00112U\u0019\u0005!@g\u0015\u001ber\u00197\u0015!>/\u001a`\u001dKhy\u001cso",
         "x/C- \u000b+v\u0013-\u001a\u000e*2M0v<{p\u0010j*k)tO-{\u0014')M3\u001a",
         "k\u0004#el\u000ba\u001ds4\u001d\u0007-U{\u001dfY\\$s\u0013T\u0010J\u0006o?-'`\u0006N\rg)~'n9y\u000504P\u0004g'fG#b\\\u0007\\\u001ep\u001a&9Y$o9\"3e\u0004r/R\u001a<IVgb+}\u0002h\u001dV-=\"j\"S\u001ao\u0013w?S E:^\u0001\u007f,0\u0005Jm~\u0010P#\"]#\u001c0\u0000p<zR?\u000b\u0012db\u0019}\u001d) v\u0002jy(cq\u001bo\u0002k d[\u0001\u0015)<{X9G.dsb",
         "\\ 5mM5Rr4e$*Y8\u0018bT60zo}A;R9$dFJ",
         "EF|\u001e-\u001c\u0001Rg\tIB\u0011Eg\u0005%pL\u0002=\\I\u001dBU~\f2^\u0001@>b",
         "%w'kms|9(`\u000fwvuvucE\"3,)3\u0012!7zkaibto+\u000f(%eo|tkfp/\u00125,wpxivob0\u0016wctybwb?y\u001b",
         "((D\u001d\\}~~B\u000e.r~e\u001f\u0013B@)'EN\u0011\u0017vu\u0019\u0016Evc)\u0014t"
      };
      p = var4;
      String[] var5 = new String[55];
      var5[1] = "java/lang/Boolean";
      var5[3] = "java/lang/Integer";
      var5[5] = "java/lang/Float";
      var5[14] = "java/lang/Long";
      var5[18] = "java/lang/Void";
      q = var5;
   }
}
