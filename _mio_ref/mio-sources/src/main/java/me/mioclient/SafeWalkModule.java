package me.mioclient;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class SafeWalkModule extends Module {
   private MioType0042 m$$DxXzP567TFKx613DBYoiePxm3lFoMYREL35wKMiRPXSNV88Rm7c7gYwVKjW7BP0k3nFQvlLFesm0MP2Ffq1bXqVDJrGXCkBpL;
   private MioType0042 m$$bKAqgPoZd7KzrXKGVxVokQj29HEUGvoDDBjMeUkeCJVcqkxpCSnj8lX10lVpZuK6XirCkOsYuGm2zWWyttXB6kFiBEyp6arOQ;
   private final MioType0557 m$$rKuCxtRH4J14ezPdXda2u1HR6fJ6JSOQ0Md9XLntegFNhut79x9AdlI7RSEyoE70xebJyyIyfEctUb7a5uULNOkciEmMYulpH;
   private static int protectionSeed = -1154704198;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public SafeWalkModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      SafeWalkModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$rKuCxtRH4J14ezPdXda2u1HR6fJ6JSOQ0Md9XLntegFNhut79x9AdlI7RSEyoE70xebJyyIyfEctUb7a5uULNOkciEmMYulpH = new MioType0557();
   }

   @Override
   public void onDisable() {
      MioType0042 var1 = this.m$$DxXzP567TFKx613DBYoiePxm3lFoMYREL35wKMiRPXSNV88Rm7c7gYwVKjW7BP0k3nFQvlLFesm0MP2Ffq1bXqVDJrGXCkBpL;
      Boolean var2 = (Boolean)var1.getValue();
      if (var2) {
         boolean var4 = false;
         KeyBinding var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.sneakKey;
         var3.setPressed(var4);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0042 var4 = this.m$$DxXzP567TFKx613DBYoiePxm3lFoMYREL35wKMiRPXSNV88Rm7c7gYwVKjW7BP0k3nFQvlLFesm0MP2Ffq1bXqVDJrGXCkBpL;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var6).getEntityPos();
         long var7 = -4631501856680443904L;
         double var14 = 0.0;
         double var12 = -0.1F;
         double var10 = 0.0;
         Vec3d var9 = var10000;
         Vec3d var16 = var9.add(var10, var12, var14);
         BlockPos var2 = BlockPos.ofFloored((Position)var16);
         BlockPos var18 = var2;
         ClientWorld var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var3 = ((World)var17).getBlockState(var18);
         int var21 = -1700994973;
         BlockState var20 = var3;
         SafeWalkModule var19 = this;
         if (var19.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var20, var21)) {
            int var23 = -1036018400;
            MioType0557 var22 = this.m$$rKuCxtRH4J14ezPdXda2u1HR6fJ6JSOQ0Md9XLntegFNhut79x9AdlI7RSEyoE70xebJyyIyfEctUb7a5uULNOkciEmMYulpH;
            var22.reset(var23);
            int var26 = 979265132;
            boolean var25 = true;
            MioType1739 var24 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var24.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var25, var26);
         } else {
            MioType0557 var36 = this.m$$rKuCxtRH4J14ezPdXda2u1HR6fJ6JSOQ0Md9XLntegFNhut79x9AdlI7RSEyoE70xebJyyIyfEctUb7a5uULNOkciEmMYulpH;
            MioType0042 var27 = this.m$$bKAqgPoZd7KzrXKGVxVokQj29HEUGvoDDBjMeUkeCJVcqkxpCSnj8lX10lVpZuK6XirCkOsYuGm2zWWyttXB6kFiBEyp6arOQ;
            Integer var28 = (Integer)var27.getValue();
            long var10001 = var28.intValue();
            int var32 = -1642444778;
            long var30 = var10001;
            MioType0557 var29 = var36;
            if (!var29.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var30, var32)) {
               int var35 = 979265132;
               boolean var34 = true;
               MioType1739 var33 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
               var33.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var34, var35);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0856 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var2).isSwimming()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var3).isInLava()) {
            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var4).isTouchingWater()) {
               MioType0042 var5 = this.m$$DxXzP567TFKx613DBYoiePxm3lFoMYREL35wKMiRPXSNV88Rm7c7gYwVKjW7BP0k3nFQvlLFesm0MP2Ffq1bXqVDJrGXCkBpL;
               Boolean var6 = (Boolean)var5.getValue();
               if (!var6) {
                  MioType0856 var7 = var1;
                  var7.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               }
            }
         }
      }
   }

   private boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(BlockState var1, int var2) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var3)) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var4).isTouchingWater()) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var5).isInLava()) {
               int var8 = (1990214780 + (~var2 & protectionSeed) ^ var2 >>> 3) - -323849496;
               BlockState var7 = var1;
               SafeWalkModule var6 = this;
               return var6.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var7, var8);
            }
         }
      }

      return false;
   }

   private boolean m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(BlockState var1, int var2) {
      Block var4 = Blocks.AIR;
      BlockState var3 = var1;
      if (!((AbstractBlockState)var3).isOf(var4)) {
         BlockPos var7 = BlockPos.ORIGIN;
         ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var5 = var1;
         VoxelShape var8 = ((AbstractBlockState)var5).getCollisionShape((BlockView)var6, var7);
         if (!var8.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "d\u00e0\u00d34\u0087.!\u00e3",
         "\u00ac\u00c4\u00b8!\u0085z\u00c3\u0004\u00af\"{\u000f\u00b5\u0005\u00f3f_\rl\u00f7H\u00af\u00abW=\u00ab%\u009c\u00d8\u00b5o\u00f4\u0089Mz\u008a\u00ea\u00f8\u00fb\u0003\u00d4%\u00d0\u00c7"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -6161643281393083932L,
         8282502247829222541L,
         -3797830013119138793L,
         2184067576869245264L,
         3747797084353025529L,
         503020928102662148L,
         -4508500412849670211L,
         4574400741932802669L,
         -911891560994872847L,
         -8949301441853116588L,
         598262419534033737L,
         -874365479887259878L,
         -2972238072036007321L,
         4251411141544760363L,
         4404838025307945113L,
         8675453262347671998L,
         3451909674576829500L,
         -4826996287394498420L,
         8393035133226959503L,
         -1972351791767585751L,
         7434988500578639887L,
         -3379543433063489070L,
         3963035596130331188L,
         9054322090287357964L,
         -8428867006437273625L,
         8125543741896562935L,
         2516228724088892472L
      };
      g = var2;
      Integer[] var3 = new Integer[27];
      h = var3;
      long[] var4 = new long[]{1993824074958552812L, -7597755193310552613L};
      i = var4;
      Long[] var5 = new Long[2];
      j = var5;
      Object[] var6 = new Object[]{
         "95\t9F|2:\u0018v!~'1\u0018=\u001a",
         int.class,
         "I=\u0003\u0017>\u001bI=\u0014K2\u0014Sv\u0014U2\u0001T\u0007@\re",
         "Gu$f`vGu3:ly]>3$llZOb|>",
         "\u0015(u2Rd\u001b!2:U\u007fV \u007f{PD-x\t3\u0003>\u001c\n2fuj\u0000u!2Ym6:k\u0005\nm(.\f1SZ6\u007f\u00118\f@\u0002|\u001e8rj.{35LX1xikQiO\t\u001f\u0010N{\u000e.\n\u001amJI\u0006=5YF/x\tnQe\u000b.j\u0019\rgO#-\u0005\u0002;\t%\u0011(k",
         "a!\"\"B5a!5~N:{j5`N/|\u001bd:\u0017l",
         boolean.class,
         "`\b[\r&}k\u0007JBJ~e\u0005H\rf",
         "W=\nLgoW=\u001d\u0010k`Mv\u001d\u000ekuJ\u0007HQ2",
         "\r\u0012wOXw\r\u0012`\u0013Tx\u0017Y`\rTm\u0010(1R\u0006&",
         double.class,
         "c\u0004q\u000f5mc\u0004fS9byOfM9w~>7\u0012o0",
         "\u001cf@>IA\u0012o\u00076NZ_nJwjv<D<\u0017tc\u0010J\n\u0004\u0014Y\u0007W\u001b\tz]ER\u000b\u0004\u0018\u007f%d$$k[\u0013s\u0019bxX\u0012p\u0019\n\u0012m\u00191(\u0015Vo\u0017{)\u0012SH0tXebl(J\u001a!\u0013\u0016\u0005I7:Ag:V;\u0017ba5Z/=uD;g\u0019\u0006\u0016m51\\#n",
         void.class,
         "u.=l\u0014D~!,#~Gj-'h",
         long.class,
         "\u0016%\u0011]\u0016\u001c\u0018,VU\u0011\u0007U-\u001b\u0014O$5\u001aKjL\u0012>*\u0006GLJIrW[3\t\u00110k~)\u001cH\u0005ww7\u0003\t'L~\f\u001a\u0002\rsS\u0016>!0TE%\u001dC(\u000fCK\u001b?,\ra\u001e&\u000f\u0014y\u0004>\u00184#[@9A!\u0013gu'#2\u0018\u0006v684x\tW\u000e\u000b\u0016/Xy\u001b",
         "S\"a\u0011\u00012X-p^`<S&t\u0004",
         "y\u007f=I0ewvzA7~:w7\u0000 Np\"}B?=L,&s7BPQ^b7CllG\u0014l_,Lp\u00150fA[#F\u001fid{Y`=sUVZe\u001a~ PfC+hv/`h\u0018P&`rL\u0016b@lTv\brurALob~y*f\u000f?vV@o)du\"EJ\u001d",
         "|\u001c3o\u0011\u001er\u0015tg\u0016\u0005?\u00149&=2f<xn3G^\u0014X1\u00146~\u001dLd6I'>yi\u0001 cNjvM\u001fs\nuT14_\u001f{E:>SNhh:>I=zh\u0019\"b\u0018IE9&T\u000et:58@\u001bvC2F#\u001euTN(e)Wn\u001f\u0017%,*O4\u0014E@XO9",
         "\u007f:205v\u007f:%l9yeq%r9lb\u0000t,l'",
         "@\u001e_CGJ@\u001eH\u001fKEZUH\u0001KP]$\u001aT\u0018\u0011",
         "@\u0007&\u0019,\u0000@\u00071E \u000fZL1[ \u001a]=`\u0001t",
         "\"\u000b\b\u001f\u001eB,\u0002O\u0017\u0019Ya\u0003\u0002VF`\u0019\u001c\u0015\u0017=w(6R?!G.Vr0'\u001b,\u0006d+\u0005U\fYgK2W\n\np\u0001\u001aA:;s7\u0011K}ZcB\u0019\\#_E\u0001\u001b\u001a>Zr>Bo=#\u0011\u001a\u0005z\u0006_B\u000b0Y\u0003+v\u0000\u000ej\u0018\"T \u001aIy\nK7\u0018E\u000bV^E\u001e",
         "c!Sq\u0002kc!D-\u000edyjD3\u000eq~\u001b\u0014o[",
         "IJt\u0002\u0007LGC3\n\u0000W\nB~K;z\u0014N?9\u0006Oaw\u0010\u001f%DJC\u001e'!Aic\u001e!>F}\u001d\u0013\u001a/i`~\u001c,\u001fA^Al\u0017*A\u001d\u001a\u0000W\u0007VwB,V\u001cDMG\u001fX8iu\u001b\u0011]]mAA,+8{bX*-\u0005\u0016\u001de *V`FFl\n^@N`h\u0003$",
         "0d\u0018}\u001a\u00030d\u000f!\u0016\f*/\u000f?\u0016\u0019-^]`GS",
         "p?G8V\fykU\u0002XSgPNfDX\u001b7\u0019?_Iwa\u0018{I5",
         "q$3z-56,h|W9%*c ;\u000bwm:wf\\r0d!l?u;x\"W",
         "\u007f%\u0012/Q\u0016} \u000b>oK.`\r#\u0003yy#]yU..|S\"\u0006U#,Vuo\u0012',\b$\u0011\\>cQD",
         "\u001ak\u0007(!%E9\u0018>\u0011)\r{\u0017mQ2P\u000bD/S\"An\b1M\u0005X>\u0000\u0016!1d\u001b\u0012(H\u000fo;5mNrc*\u0012-*\u0000qhG)/\u0017Z\n\u001b\u0016W.}\u001431P\u0014\u001a7\u001c\u001e+\r{\f\u0000l)\u0007\u0019\u0017\"?N-m\u000b\u001d.\\ra=&+s/Y)\u001b\u0012O'\u00105\u0018P-u^<Gh/pG-yi/qG+\u0015?.5QWE4!)A)\u000b-np!",
         "\u001dy\u0005^O\u0019Zq^X5\u0015IwU\u0004Y'\u00195\u0005Z5L@;P\u0003K\u0002Yt\tc",
         "\u0013\n&/ID^S<>$OI\f))MCp\u0002)9I%\u0012\u000f}!D[\\\u00162x$",
         "Jq\u000eQ[aHt\u0017@e<\u001b4\u0011]\t\u000eLvK\u0000]Y\u001b8\u001d\u0001Z+\u0018&\u001bZeg\u0014%A\n^!\u000b\"\u001c:\u000b<\u00185I\n\u001cb\u001fvq",
         "h~Ir2\u001e;'\u0002-N\u00068fY(\"4e!\u0003wN]7w\t\u007fu\u001b(pTOrZ*q\u0007wp_3`9",
         "g\u00167xug?\u00122iO9+^4b( K*\u000ba\r\u0004}/\bMua^(1z\u0011-^\u001e1R\u00103m\u001e\u0012Q1`k8/Z\u0005\f|\u0012uB77h<!w3\"E\u0012+jr&A\u000es(2f{*tL7\u0011\u007f\tt\\\u000b'm\u000e+~!\u0016C\u001b\u0013)\n\r:M#h\"2v?\u001c\u0013.`u\tqa$6h\u001bN/+lb\u00120a2#;r",
         "5,}\u00022Z2'a\u0001\t\\b6z\u0003en6r!]\t\u0006d5v\u001b2^5-jd6Rp&e_n\u0003h:\u001a[bFc5!\u00033^\u007fJ \u0002n_4)'\tr\\\u000f",
         "e\u001dn)h\u00030\u0018t/\u0010kM\u0003^\u001dqRf\u00182\u0016-\u0000w;P\b/`P\u001ck7u\u00014;h>a\u0001P;5,Ybx%_qo`@6f'm]KEep^TG\u001c@6\\CP\u0014R\u0010HBV+>\u0006T\\IDm6bW58h\u0011@\u007fgB^\u0017PRC<\u007fuPIi7OLy_0\u001a1+hP9\u0002\u000fu.\u0004o\u0007c#/@y{",
         ":\u0016%\u0005!{1T%\u0001[{7R}\u000b7I`\u0015!\\b\u001efJ-\t;`(SbP[/7\u0013a\u0015>}3Vcl",
         "{R$PA|<Z\u007fV;p/\\t\nWB\u007f\u001f%\\;)&\u0010q\rEg?_(m",
         ".E\u000ekq!3MU+I%m\u0004,ou:\u001fT \fv\u0012zc\u0010;1&\u001bsQ\r\u0016\u0003\u001feS\u000b\u000e\u001c\f\u00113\u0010,>,U%\r.\n=z&<9\u0001\u0011\u0012T\u0005r\u0006\u000bC\u0002;#\u001c~t\u000b\u001bs\u001a\u007fQ/d\u000f\u000e\u001bU\u0015\u000b\u0013\u001a<F%\u00144z'\u0018,%(}?Y-i9\u001e\u0013V.Ux-|T\u00100*)9Vi",
         "\n?Z\u001b%iM7\u0001\u001d_e^1\nA3W\u000erU\u001f_<W}\u000fF!rN2V&",
         "7G5E\u0010$ \u00192\u0006(q4^;_DC`\u001bb\u0000((=\u0012>XVf$]g8",
         "Fk1$3\u001c\u0013n+\"K@Qh\r<\u0014`W1\b\u000b\u0017\u007fid7\f%z{p>8\u0017jvQ1\u001d9\u007fCJ\n\u0019\b~\u0013B5p'Egg)\u001f)F\u0015jk\u0000\u0014y\u0012Jo\u000b\u0016EN5;\u0007%vqal\u0019v]`s.3r\u001adf\u0014\f/iPp\u000f3'LkV\u001e\f1\\Qi\"A \u0016Ki`y{M\u0016qPp&\u001bVt5\"\"^T\r",
         "b\u0018x\u001ee\f$\u0007\u007fCUR1\u0006uI9``K+\u0015e7lAeA-F;\u001d-HU\t>\u0017%\u001enO!\u0010x.",
         "i|'W\u001d\u001c7r6\u000bx^4h Hx\u001dg.+H\u0014Kfj=4IIdo4Q\u001bM!mM",
         "IG6\u001f[A\u0016\u0015)\tkM^W(\u0003,Y\u0014\u0017$79kO&\u001a\u0000P\u00150B9\u001c\u000eWK\u0001x\u00175gB\u001e%9Vm\fA\u0016=)b 7\b Sl#%\u0003[\u0005\u0012\fBx\u000e2F\u001fDs\r9N\u001bC\u0005\\$o\u0015\u00037+Rz+\u0003\u0015\u001e\u0000e?F\u0006\n\u001aJ\u0012\u001f4\u0016+S7<vgW\u0011\r\u0010v_U\u0014\u0014\u0001H^U\u0015\u0014\u0007$\bTQ\u0002{t\u0003[M\u0012\u0005:\u001a\u0014\u0014r",
         "|}s\u001f)\u001atdwDQ\u0002*fri0\u001a6\\zo6\u001b'dp#8\u0000ta#D)\u000f}y\u001d\u001c:\u0019!\u007f&Dk\u0001=\u0000",
         "\u0002h!\u0010zY\\f0L\u001f\u0004\u001e+\"3dZoZ*=V\u0013yx6\u0011/$Sx\u0017#e*MY7\u0017{\u0006\u0003J\t*e$U9zL^\u0004o`)4$:jZ6\u0017 0Vz+\u0001P\u0019\u000f7\u000fI`(N|13T.\u000e\\3\fQ\u0019\\m.\u0011Q#vD\u0007/}/\u0003{\u0013C|\u0013c]{sv\u0007\u000bfu\u0014g\b\u0002~KJ!\\T{'\u001c \u0018B\u0007w\u0017/\u0004Ry9\u000e`]2",
         "\u0018\u000e{~)H\u0015\u0014?7V^\u001f\b\u001e&2L\u001ft+\u007f7UBLp$jMr",
         "gVUdPvlLW{*- \u0007^ym9jGRMx\u000b1vlz\u0011uN\u0012OfO75Q\u000emt\u0007<NSC\u0017\rr\u0011`Gh\u0002^g~Z\u0012\f]uu!Drr\u0012\u000ets&a\u0014\u0005wx.e\u0013s&e\u000fkSAQ\u0013\u001aUScdA\u0005A\u0016pp[*lOBlj3Il\u0000\u001d\u0016,<N^cX5s\u0017>$\u0014ujWRr\u00151|+\u000fp\u00174uN]tR6\f"
      };
      m = var6;
      String[] var7 = new String[51];
      var7[1] = "java/lang/Integer";
      var7[6] = "java/lang/Boolean";
      var7[10] = "java/lang/Double";
      var7[13] = "java/lang/Void";
      var7[15] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "SafeWalk";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Helps not to fall from blocks if you're bad.";
   }
}
