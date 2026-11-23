package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity.AnimationStage;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class MioType0287 extends MioType0246 {
   private boolean m$$aC3HcD4tyfdpXoTQDWbWoJ6OvEUSFhkwF9P6IKSbs4AyBCZ90Is91zkLpoj3oBrINZmMnJqGrYi6eca9eJ666tgEQZTEuMkB1;
   private static int protectionSeed = 945157114;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType0287(ChestStealerModule var1) {
      super(var1);
   }

   public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL(int var1) {
      boolean var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ShulkerBoxScreen;
      if (this.m$$aC3HcD4tyfdpXoTQDWbWoJ6OvEUSFhkwF9P6IKSbs4AyBCZ90Is91zkLpoj3oBrINZmMnJqGrYi6eca9eJ666tgEQZTEuMkB1 && !var2) {
         int var6 = (-54518552 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         MioType0287 var5 = this;
         BlockPos var3 = var5.m$$YBzDpTZyhesxquh4GeWmjmIAtF0wB3Qfl99B8rK4juE3WxP10w2pGRjienMPHG5fBDYb6nQmY2WrY0H04yUCXWSJkdnIdc4YB(var6);
         if (var3 != null) {
            Direction var8 = Direction.UP;
            BlockPos var7 = var3;
            List var9 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7, var8);
            Direction var4 = (Direction)var9.getFirst();
            Direction var12 = var4;
            BlockPos var11 = var3;
            ClientPlayerInteractionManager var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            var10.attackBlock(var11, var12);
         }
      }

      this.m$$aC3HcD4tyfdpXoTQDWbWoJ6OvEUSFhkwF9P6IKSbs4AyBCZ90Is91zkLpoj3oBrINZmMnJqGrYi6eca9eJ666tgEQZTEuMkB1 = var2;
   }

   private BlockPos m$$YBzDpTZyhesxquh4GeWmjmIAtF0wB3Qfl99B8rK4juE3WxP10w2pGRjienMPHG5fBDYb6nQmY2WrY0H04yUCXWSJkdnIdc4YB(int var1) {
      short var10000 = 1602;
      BlockPos var2 = null;
      long var10001 = 160558214560447273L;
      long var10 = 4651998512748167168L;
      double var3 = 999.0;
      int var12 = (-601500836 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      List var13 = MioType1312.m$$w1HEnoVgfYTB1ixiZcKPnW9Gh2GiIH8aPHK8lVGcIwllzmVIOmr8q2c9RxlZfSxacN3h79QbPhGQaVzvIXxIbPKJlzCBvH2xg(var12);
      Iterator var5 = var13.iterator();

      while (true) {
         Iterator var14 = var5;
         if (!var14.hasNext()) {
            return var2;
         }

         Iterator var15 = var5;
         BlockEntity var6 = (BlockEntity)var15.next();
         if (var6 instanceof ShulkerBoxBlockEntity var7) {
            ShulkerBoxBlockEntity var16 = var7;
            if (var16.getAnimationStage() != AnimationStage.CLOSED) {
               ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var25 = ((Entity)var17).getEyePos();
               BlockEntity var18 = var6;
               BlockPos var19 = var18.getPos();
               Vec3d var21 = var19.toCenterPos();
               Vec3d var20 = var25;
               double var8 = var20.distanceTo(var21);
               if (var8 < var3) {
                  long var22 = 4617315517961601024L;
                  if (var8 <= 5.0) {
                     var3 = var8;
                     BlockEntity var24 = var6;
                     var2 = var24.getPos();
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
      long[] var0 = new long[]{-22170806825296190L, 8893875247901958467L, -8942010216753354635L};
      c = var0;
      Integer[] var1 = new Integer[3];
      d = var1;
      long[] var2 = new long[]{2439695388411181904L, 3365419077685385506L, 2271634727606019445L};
      e = var2;
      Long[] var3 = new Long[3];
      f = var3;
      Object[] var4 = new Object[]{
         "Lv@\u000f,\u0014LvWS \u001bV=WM \u000eQL\u0006\u0015r",
         double.class,
         "x~0{T\u001cfv*43\u001dwm'n\u0015\u001b",
         "u|&\u007f#x~s70Bvux3j",
         "\t>$,>I\t>3p2F\u0013u3n2S\u0014\u0004b1`\u0018",
         boolean.class,
         "K!`,d)K!wph&Qjwnh3V\u001b#6?",
         "_,\u0004%&\u0010Q%C-!\u000b\u001c$\u000el$\u0014uz\u001b=\u0005\u0010\u0000&\u0018;\u0006\u0013V\u0000D$!\u0019\u007f&g\u001d\u0007+\n%a\u0000w9E({\u0003#<\n9b~\u0004\u0013H\u0000`\u000b\r\u0014\u007f\u000fYq\u001b\u000eG:d.\t\u0016T\u007fC\"\u0018%\u0004?G>8\u0011J k%>\u0011h8D\u0000\u001c1P}[1<(`!K\u001b\b",
         int.class,
         "\u0017n`,|\u0007\tfzc\u001e\u001b\u000e{",
         "\u000ejvFh)\u000eja\u001ad&\u0014!a\u0004d3\u0013P0]=v",
         "y&\"eSur)3*9vf%8a",
         long.class,
         "\n=f\u001d6(\n=qA:'\u0010vq_:2\u0017\u0007 \u0005iv",
         "q$-<\u0015tq$:`\u0019{ko:~\u0019nl\u001ek$J*;\"5s\u000bn@so @",
         ":|\nAS\u00164uMIT\ryt\u0000\b\u007f: \\A@qO\u0018ta\u001fV>8}uJtAa^@GC(%.SX\u000f\u00175jLzs<\u0019\u007fBkx6\u0015.QFx6\u000f]CF[*$xpk{.\u0012nM\u0014w0\u0006{OmpNe~Lz\f #In@]\u001fcL\u0013av\u001c\u0003 aa{",
         "\u0018\u0015.\b\u0013I\u0018\u00159T\u001fF\u0002^9J\u001fS\u0005/l\u0015H",
         "\u0019k'/q7\u0019k0s}8\u0003 0m}-\u0004Qa2)n",
         "2h\u0001E$+<aFM#0q`\u000b\f\f\f&]w}\u000e\u0011hjI\u0018\f'\u0013OW|\u0017\"\u001elcX\u00063k]\u0016Zt3hU\u001aP(-fb\\\u0011!\u0011=kM\u001b\u0001\u0007\u0005gVEu2l>C\u001a\u0018%\u0015FGo\u000e\u0007\u0005Fyr/\u0005:8i{?p-;apt\n\u001d@^\u001a\u0001\"3bJ]\u0002",
         "\u0014Y8JU\"\u001aP\u007fBR9WQ2\u0003S:\u0001K.\u0017\u000e\u0017\u0012teIy=\u0001P`_\b?\r\u0004udr\u0002\u0003}SnH\b\u001aPp^E/;^N\u0010U|\u001aSyM_#\b\f{b~|KQWKx#HWP\u0013w,)RcTN:6tTeW\u0007\u0018i&S\u000e\u0005H\u0005dBF\u001a\u0001F}kO",
         "n'e\u0012.Nr6z}/Np=|\u0011\u001d\u001a4g!}(Yr2\u007f\u00104Hm]\"G5\u001a34u\u0006(\u0018\f",
         "7\u0006n}iK1@2<\u0018\u0011`L-\u0000\"G6L00b\u0011m]Q",
         "\u000e)~\u001d\u0002\u0016\b1~\fz\u0018]-J\u001f\u0000\fLQ>NA\u0007Qa~\u0018\u001a\u00160",
         "ID(\u0001\u0005GNE8\u0005jPNV3\t\u0006b\u0019\u001bjVj\u000e\u001c\u0011(\r\u0012D\u0012\u00121n\u0000K\u001dR.\u0002\b\tYVSU\u001a\tIA6\u0010W\bX*",
         "/Z\u000bv'\u0012:Q\u00113U&\u0002P8\u001a4\u001f)KT\u0011hM8h6\u000fj-\u001fO\r00L{h\u000e9$L\u001fhS+\u001c/7v9v*-\u000fe\u0000 (\u0010\u0004\u0016\u0003w\u001b\u0019\bO&1\u0019\u000e\u001fG4\u0017\r\u000f\u0019xX\u0001\u0011\u0011\u0006\u0017\u000b1'\u001azk\u000e\u0016\u00052(\u00118\u0010\u0015\u001f\fo\u0019r\u0015\u0004&d)Ke\n\"\u0015Q.m\u0014\u007fQiv(H\"D\u0011/.\u0010{(",
         "C\b\u001dynw\t\u0006\u001e`\rj\u0015KFeaXD\t\u001b?=\u000f\u001aMXmib\u0006\\G\u0002",
         "l:,Za<j|p\u001b\u0010`?{UJ`|V;c\u001bzk3~.\u001ak\u0000",
         "t?7iP\u0017/n+1:\u001d%s:7V/s4go\u0003x*u$?^\u00156d;P",
         "+:)fs(*`'b\u000e'lvIW|\u000e8\u0006Jln/;*a`n~\u000f7Gxl'\u0001\u0013dS6=\naAsjsq\u0010(gM~\"'U&Q2\u0018c b4:\u000f\u0000z|c$\u0005\u0002XR3,\n\u0016Iw0$\u0019?I'Q8\u0011bX%23\u001d\u0011HBU\u0000#6~\\b)|\u000bR\u001d3?|>tej9$g\u0018&1y;9`l?z\"Z",
         "!\u0003\u0013r\u0018\u0014o\nZ##\u001e1^\u0014+c6{\u00155}M*A8RsS\u001aO\u0019(JE$,=\u000b(l\u001a\\2[{{;^B\u000fLl\u0010\\\r\u000fvQ\u001eC3,wYKdH\u0000#y\u000by \u0005IS\u0012v4Pr\u001cJD\u00183rl\"t,\u0019lb+m3\u0001J`9y\u0000 X];'\u0002\u0004\u0012\u001e\u0006!\u0016\u0007jG\u0000yOk,[\u0001~\n\n*C\u0001or",
         "\u001b(+\n-'E#-SF~I96W*L\u001d|n\tx\u001b\u001fzmK%cUtnRF",
         "F\f=8?eJ],9]1\u0011T\"\u0017<)\rn*\u0011:(\u001cV ]m+\u0012\u000fu8e5OKMdg*O\r$3&7M2",
         "BT'_\u0019\\DL'Na\\\u0000A'U\u001dZ\u0006,g\u0006^@\r\u0010a@\u0002\u0001|",
         "\b<RwV\u0000Zp\u001b07\u001dT}\u000b)[/\u00008Pw\fx\bx\u0002sT\u0019R<\u0006\"7",
         "\u0003J\b~^x\u0003HEt }C\u001dC5Gd#i|6b@\u0015l\u007f\u001a\u001a%6kF-~i6]F\u0005\u007fw\u0005]e\u0006^$\u0003{X\rjH\u0014Q\u0002\u0015Xs\u0000\u007fV \\f-Q\\=\u001db)M\u0004\u007f]\"\u0013i\u0003\u001bXU\u0017J\u0003\u000bdc\u0005M\\)NR+Xd~eIR\u000eT?Mv\u001e|kD\u001b'TJZ<Q)WS9.^&\u0017LU&\u001cb\u00131\u0007<Z{\u0017P\u0001$Zjo"
      };
      i = var4;
      String[] var5 = new String[35];
      var5[1] = "java/lang/Double";
      var5[5] = "java/lang/Boolean";
      var5[8] = "java/lang/Integer";
      var5[12] = "java/lang/Long";
      j = var5;
   }
}
