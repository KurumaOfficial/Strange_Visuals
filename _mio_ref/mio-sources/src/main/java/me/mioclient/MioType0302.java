package me.mioclient;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.ScheduledFuture;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.util.crash.CrashException;

public final class MioType0302 extends ChannelDuplexHandler {
   public static final String m$$hrf1J9GhXiVm0gsIyMoFCfmPeT6ckL0FxPGDruMZZoALYFkuuUWrH4grWP4n4lg4tTX2vD0J6P7J9Un3oa67XOZBAg0tSUpDE = "mio_delayed_handler";
   private final PingSpoofModule m$$QnVGQiULH47kpkofQmGLoEXQI5LUVVauHfE1S6AxPz9wZ78iDyVKXk4b1suzhESlZl8KAkzx126Kovp83Pnd6YOdpfbFH94SN;
   private final BooleanSupplier m$$dS0BYPV4B42gb0Z2iGiR6XKDk4LakB6j1k2bFmC9J29MlgYAtC4NyozFQGU45Vm5nMMaIn7kXMuLKVZdWwEiddWuUcNAvSQGn;
   private ChannelHandlerContext m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7;
   private MioType0302.MioType0303 m$$X5DnGLnYE9edPTzbdbTWrB1ex7QjSoPQFNFwQsFpGa4vTXXhmdT8oZSjdx5Of671lSa18EC6PW9wmTF80OiVfW0Tn8CPqnUJU;
   private MioType0302.MioType0303 m$$FRl5kUzxyt6hhTC65mf4IsHP3egwyqJmbmOG2T7WIVm3tUYyia816wCub3mrY8Tfz5LMnOVSvHZVzB8ykVr2uKBP2iuxWwjL8;
   private static int protectionSeed = 662477943;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType0302(PingSpoofModule var1, BooleanSupplier var2) {
      this.m$$QnVGQiULH47kpkofQmGLoEXQI5LUVVauHfE1S6AxPz9wZ78iDyVKXk4b1suzhESlZl8KAkzx126Kovp83Pnd6YOdpfbFH94SN = var1;
      this.m$$dS0BYPV4B42gb0Z2iGiR6XKDk4LakB6j1k2bFmC9J29MlgYAtC4NyozFQGU45Vm5nMMaIn7kXMuLKVZdWwEiddWuUcNAvSQGn = var2;
   }

   @Override
   public void handlerAdded(ChannelHandlerContext var1) {
      this.m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7 = var1;
      this.m$$X5DnGLnYE9edPTzbdbTWrB1ex7QjSoPQFNFwQsFpGa4vTXXhmdT8oZSjdx5Of671lSa18EC6PW9wmTF80OiVfW0Tn8CPqnUJU = new MioType0302.MioType0303(
         this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM, var1::flush
      );
      this.m$$FRl5kUzxyt6hhTC65mf4IsHP3egwyqJmbmOG2T7WIVm3tUYyia816wCub3mrY8Tfz5LMnOVSvHZVzB8ykVr2uKBP2iuxWwjL8 = new MioType0302.MioType0303(
         this::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ, var1::fireChannelReadComplete
      );
   }

   @Override
   public void handlerRemoved(ChannelHandlerContext var1) {
      MioType0302.MioType0303 var2 = this.m$$X5DnGLnYE9edPTzbdbTWrB1ex7QjSoPQFNFwQsFpGa4vTXXhmdT8oZSjdx5Of671lSa18EC6PW9wmTF80OiVfW0Tn8CPqnUJU;
      var2.m$$S3r2eOishGfzyun8TDoybUnjEuD3nGbHjYeJQciCV37wQvPMN0aZ3XpFaLz1S6rc1BY7A3aTHbeSyMzzVQnC2Gnl0kh2MpKgG();
      MioType0302.MioType0303 var3 = this.m$$FRl5kUzxyt6hhTC65mf4IsHP3egwyqJmbmOG2T7WIVm3tUYyia816wCub3mrY8Tfz5LMnOVSvHZVzB8ykVr2uKBP2iuxWwjL8;
      var3.m$$S3r2eOishGfzyun8TDoybUnjEuD3nGbHjYeJQciCV37wQvPMN0aZ3XpFaLz1S6rc1BY7A3aTHbeSyMzzVQnC2Gnl0kh2MpKgG();
   }

   @Override
   public void channelInactive(ChannelHandlerContext var1) {
      try {

      MioType0302.MioType0303 var2 = this.m$$FRl5kUzxyt6hhTC65mf4IsHP3egwyqJmbmOG2T7WIVm3tUYyia816wCub3mrY8Tfz5LMnOVSvHZVzB8ykVr2uKBP2iuxWwjL8;
      var2.m$$S3r2eOishGfzyun8TDoybUnjEuD3nGbHjYeJQciCV37wQvPMN0aZ3XpFaLz1S6rc1BY7A3aTHbeSyMzzVQnC2Gnl0kh2MpKgG();
      MioType0302.MioType0303 var3 = this.m$$X5DnGLnYE9edPTzbdbTWrB1ex7QjSoPQFNFwQsFpGa4vTXXhmdT8oZSjdx5Of671lSa18EC6PW9wmTF80OiVfW0Tn8CPqnUJU;
      var3.m$$RpiCKCnwSofbLh1JqdDvtEQpHUfMZIXV255cOY9H9vqwmwss6QdRE5zcoKoWv6qvql7xfQUaFKsHapHWxUln8PTUt2JZtA49z();
      super.channelInactive(var1);
   
      } catch (Throwable $sourceException17) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException17);
      }
}

   @Override
   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) {
      if (!(var2 instanceof ByteBuf)) {
         ChannelPromise var8 = var3;
         Object var7 = var2;
         ChannelHandlerContext var6 = var1;
         var6.write(var7, var8);
      } else {
         int var10 = -1257551593;
         MioType0302 var9 = this;
         long var4 = var9.m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s(var10);
         if (var4 <= 0L) {
            MioType0302.MioType0303 var11 = this.m$$X5DnGLnYE9edPTzbdbTWrB1ex7QjSoPQFNFwQsFpGa4vTXXhmdT8oZSjdx5Of671lSa18EC6PW9wmTF80OiVfW0Tn8CPqnUJU;
            if (var11.isEmpty()) {
               ChannelPromise var14 = var3;
               Object var13 = var2;
               ChannelHandlerContext var12 = var1;
               var12.write(var13, var14);
               return;
            }
         }

         long var18 = var4;
         ChannelPromise var17 = var3;
         Object var16 = var2;
         MioType0302.MioType0303 var15 = this.m$$X5DnGLnYE9edPTzbdbTWrB1ex7QjSoPQFNFwQsFpGa4vTXXhmdT8oZSjdx5Of671lSa18EC6PW9wmTF80OiVfW0Tn8CPqnUJU;
         var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17, var18);
      }
   }

   @Override
   public void flush(ChannelHandlerContext var1) {
      MioType0302.MioType0303 var2 = this.m$$X5DnGLnYE9edPTzbdbTWrB1ex7QjSoPQFNFwQsFpGa4vTXXhmdT8oZSjdx5Of671lSa18EC6PW9wmTF80OiVfW0Tn8CPqnUJU;
      if (var2.isEmpty()) {
         ChannelHandlerContext var3 = var1;
         var3.flush();
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0302.MioType0304 var1) {
      ChannelHandlerContext var2 = this.m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7;
      Channel var3 = var2.channel();
      if (var3.isActive()) {
         ChannelPromise var6 = var1.b;
         Object var5 = var1.a;
         ChannelHandlerContext var4 = this.m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7;
         var4.write(var5, var6);
      } else {
         Object var7 = var1.a;
         ReferenceCountUtil.release(var7);
         if (var1.b != null) {
            ChannelPromise var10000 = var1.b;
            ClosedChannelException var9 = new ClosedChannelException();
            ChannelPromise var8 = var10000;
            var8.tryFailure(var9);
         }
      }
   }

   @Override
   public void channelRead(ChannelHandlerContext var1, Object var2) {
      if (!(var2 instanceof ByteBuf)) {
         Object var6 = var2;
         ChannelHandlerContext var5 = var1;
         var5.fireChannelRead(var6);
      } else {
         int var8 = -1257551593;
         MioType0302 var7 = this;
         long var3 = var7.m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s(var8);
         if (var3 <= 0L) {
            MioType0302.MioType0303 var9 = this.m$$FRl5kUzxyt6hhTC65mf4IsHP3egwyqJmbmOG2T7WIVm3tUYyia816wCub3mrY8Tfz5LMnOVSvHZVzB8ykVr2uKBP2iuxWwjL8;
            if (var9.isEmpty()) {
               Object var11 = var2;
               ChannelHandlerContext var10 = var1;
               var10.fireChannelRead(var11);
               return;
            }
         }

         long var15 = var3;
         Object var14 = null;
         Object var13 = var2;
         MioType0302.MioType0303 var12 = this.m$$FRl5kUzxyt6hhTC65mf4IsHP3egwyqJmbmOG2T7WIVm3tUYyia816wCub3mrY8Tfz5LMnOVSvHZVzB8ykVr2uKBP2iuxWwjL8;
         var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, (ChannelPromise)var14, var15);
      }
   }

   @Override
   public void channelReadComplete(ChannelHandlerContext var1) {
      MioType0302.MioType0303 var2 = this.m$$FRl5kUzxyt6hhTC65mf4IsHP3egwyqJmbmOG2T7WIVm3tUYyia816wCub3mrY8Tfz5LMnOVSvHZVzB8ykVr2uKBP2iuxWwjL8;
      if (var2.isEmpty()) {
         ChannelHandlerContext var3 = var1;
         var3.fireChannelReadComplete();
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0302.MioType0304 var1) {
      ChannelHandlerContext var2 = this.m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7;
      Channel var3 = var2.channel();
      if (var3.isActive()) {
         Object var5 = var1.a;
         ChannelHandlerContext var4 = this.m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7;
         var4.fireChannelRead(var5);
      } else {
         Object var6 = var1.a;
         ReferenceCountUtil.release(var6);
      }
   }

   private long m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s(int var1) {
      PingSpoofModule var2 = this.m$$QnVGQiULH47kpkofQmGLoEXQI5LUVVauHfE1S6AxPz9wZ78iDyVKXk4b1suzhESlZl8KAkzx126Kovp83Pnd6YOdpfbFH94SN;
      if (var2.isToggled()) {
         int var4 = ((-1175027724 + var1 >>> 15 | -1175027724 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         PingSpoofModule var3 = this.m$$QnVGQiULH47kpkofQmGLoEXQI5LUVVauHfE1S6AxPz9wZ78iDyVKXk4b1suzhESlZl8KAkzx126Kovp83Pnd6YOdpfbFH94SN;
         PingSpoofModule.MioEnum0400 var5 = var3.m$$LVOovQXOCHgSTdgAc9dS6XcVJ4NOI9HPRg9ONi5Map135AxWY7UPHlHLOByEArtM29VWlJvKu9eVdjElrlel6M39q1bgKUjCX(var4);
         if (var5.m$$b4EgApKwtKDWGVRaNxOCRQgSORKiHUng67i8xxF30aMu5fhoImPcxBJjfeqzkcuhaQw2HU2aQNMZczJlJgomy4j9UUtmAHZCD()) {
            BooleanSupplier var6 = this.m$$dS0BYPV4B42gb0Z2iGiR6XKDk4LakB6j1k2bFmC9J29MlgYAtC4NyozFQGU45Vm5nMMaIn7kXMuLKVZdWwEiddWuUcNAvSQGn;
            if (var6.getAsBoolean()) {
               int var8 = (1022608568 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
               PingSpoofModule var7 = this.m$$QnVGQiULH47kpkofQmGLoEXQI5LUVVauHfE1S6AxPz9wZ78iDyVKXk4b1suzhESlZl8KAkzx126Kovp83Pnd6YOdpfbFH94SN;
               return var7.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf(var8)
                  / (((-1027534846 + (protectionSeed ^ var1) ^ 17) >>> 10 | (-1027534846 + (protectionSeed ^ var1) ^ 17) << 22) - (var1 << 16) ^ 331238971);
            }
         }
      }

      return 0L;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         7683840839146423853L,
         4678677034263381701L,
         4683682799149631436L,
         6446193297018960781L,
         -5085817162946064197L,
         -6687287844773386065L,
         -7511534045056886836L,
         -4742977640633422969L,
         -423676458553345451L,
         -364335835290141011L,
         7817217931379220031L,
         -6340221439274580225L,
         2852830590614199754L,
         -4019187412720547643L,
         -825067805751558665L,
         5900935296809426248L,
         -5443437308405711438L,
         -4203144663657254177L,
         -3861041163479931675L,
         2847348726959345250L,
         6802330372102727946L,
         1266488874947069433L
      };
      a = var0;
      Integer[] var1 = new Integer[22];
      b = var1;
      long[] var2 = new long[]{4305366858401591263L, -8873738548264806810L, 1716804236287439423L};
      c = var2;
      Long[] var3 = new Long[3];
      d = var3;
      Object[] var4 = new Object[]{
         "S\u007f2HT\u001f]vu@S\u0004\u0010w8\u0001|\u0016gShUT2XslWz%S[hQY\u001d\u000bkUdu\t_WH_M\u001b[BhTL\u0018[YwNGHZKSJr3ttpGH\u0016y\",wG\u0011wO)r\\3kcuu\u000b$\bbI\u0010iByY-qk7kkqsX7YSODMTS>8qu)]@)Ki\u001eWrwDU\u0019K\\EtP4LNz\u0011X\u0005\f^_tI4Pj}UJ1}}QT\u000e\u0019JoF\u0015HAIyF\u001cj\u001dsYEo\r#J-iLj\u0012[UO\\l(oHqk^\u001bdiQJl\u0004m|jV\nGpXuh",
         void.class,
         "W\u0013\"C\u0004LJ\u0005\"N\tYP\u0012iAO{V\u001dbC\u0004Tn\u000ec@\bK[",
         "IK$0Z<BD5\u007f 8QE%0\u0016<F",
         boolean.class,
         "-\bw~[W0\u001ewsVB*\t<|\u0010`,\u00067~[O\f\u00067tRF6$6~JF<\u0013",
         "bc`U[\u0003ilq\u001a:\rbgu@",
         "!VF()c<@F%$v&W\r*bT X\u0006(){\u000eL\u001c3>r",
         "Qh@\u0014H\u0019L~@\u0019E\fVi\u000b\u0016\u0003.Pf\u0000\u0014H\u0001",
         " g#\u000b|I=q#\u0010mT%&_\u0000\u007fX;mc\u0006|~&}c\u0011LI d",
         long.class,
         "jUf4\u001e\u000ed\\!<\u0019\u0015)]l}6\u0007^y<)\u001e#aY8+04jq<-\u0013\f2A\u0001\u0018?\u0018f}\u001c#\u0007\nbh<(\u0006\tbs#2\rYca\u000768\"M^$;\u0002\u0007@\bx\u000b\r\u0000Ne}\u000e\u0016\"RI!\tA51H\u001dl#S@sy\r!&RA%\u000f\u0012&`y\u001b8\u0007",
         int.class,
         "E\f09)SK\u0005w1.H\u0006\u0004:p\u0005\u007f_,{8\u000b\ng\u0004[g,{G\rO2\u000e\u0004\u001e.z?9mZ^i uRJ\u001av\u0002\tyf\u000fx\u0013\u0002sj^k>\u0002sp-y>!o[\bJ\u0013\u0001km\u001ewl\ruy\u000bu\u0015\n\u000b\u001a\u000ev\u0002ve\\9T8'Z\u001c<)\u0019\fY|P[\u0019\u0001",
         "\u000e81a\u0002W\u00001vi\u0005LM0;(.U\u0017$k{\bN2df>\u001fy\u0004jSB;i\u0015\u0018Z:SJ*0}:\u000f\t*,YbRR&\u001bKv?Y\u0014\u0012Yb(o\u0002\u001cwu,l\u001b\ri|Xv\u0010\u001en\\\\B-\u000fn5(}4\u0019lM\u001eHU\u0012XV\ru''Mf1\u000b\u0004+Ro\f\u001c\u000ey;~\u0012W\u0017\u0019OA\u0011r3/JB=\nV\fM{\nn\u001a\f{{\"o\u0004?{X!NW9]e*z;.w?2H\u0000:Yk\u0007L\u0015\u0017wa\u001a\r\u0011\u0013k9XMQ)O><H&-l>,t\u0010?ka\u000e^!\u0011~YYu:h(i\u0018]\u0005$ZV",
         ",;V\"Z3\"2\u0011*](o3\\kr\fro:\t[>\u0013f6\n\u0003?/\t\u0001']o4g\f\u0003d?\r2\u001a\u001dW0t63yI\u0012/2\u001c7\u0007\b\u00021\u001a=\u0006j\n1\u0000+]7\t\u00136\u001d])yk\t(yi\"\u0015O\u001f\u0006l0\rO\u0005p,y\u001f\u0017\u000ea/\u0019*\u0015\fVhv2@\u0019k",
         "P \u0010&$LN(\nilLT\"\u0012.eW\u0014\u0003\t(f\\[/52zIV(\u00035",
         "RI||LX\\@;tKC\u0011Av5`ZKU&fFAn\u0015+#QvX\u001b\u001e_ufIi\u0017'\u001dEvA0'A\u0006v]\u0014\u007f\u001c]zj\u0006kqVHc\u0014\u007ff`^m:hbcG|$a\u0016yLo#A\u0012Mq~#(frhh!PPG\tc\u0015KCz{V\u0000{\u007f\u0004XZ\u001frB",
         "S0\u001eA +M8\u0004\u000eA<S4\u000bT}",
         "uq<Z~5*a,\u0005Oy6m\b\b.a1f+au`we=\u001d\u007f=r'FZvhu$y\b2t|\u001c",
         "\u001dh.Iu4E9:E\u00128X.+\u001f_2=z\u0002\\n\u001e8]\u000e}H42r\u0006hH\u0004\u001bY\u0006yQ<4_'L,b\u001521S\\fLk\u0004^/3\u0014e\u0000FJ6\u0004H\u0003A|0\rp\"Ho=\u001d[>\u0019R\u0000Nk\u0018eW\u000f\u001fp\u0003GP2\u0013g0\u001fpl)_=F[\u001d&I\r#)d\u0019;y\u001c{ \u00052A",
         "C\u0003\t\u001d]0\u0001V\\\u001b-5\u001eC\u000e?M2\u0019_\u000e\u0010w6\u0016U(\u0013H#\u001bT\u001f\u0019-gES\n\u0004F%\u0010\u0006\ft",
         ":4a4\u0005hxa42umbsp=u?<db-\u001e}i1d]",
         "5\u001cK\u000eO\rwI\u001e\b?\u0019sG]\n?Zg\u001a@\u001c_\r8JJg\u0006\u000bs\u001d\u0010WY\u001bcB![O\u00059]E\u0000G\r0&",
         "\u001fh_\u001c9\u001a\u001a,\nweD]\u000eM\u0016K+:2J,g\u0006\u001b\u0010UNB\u0011\u001d\u0018K\u000bM1\t\u0014h\u0019E:0\u0004kM=U\u001a\u0013dF@Y\u000f-J\u0012\u007f\u0013\njl\u001bZ%L&^\u0010C\u000f.*\u000b\u000e~\u0011\u0015kE\u0019Y5\u0018\u001av\f@\u0001\t\u0014j\u0007]\f\u0017dm+]\u0014K\u0016g\u000bIT@&5\u000bz\u000e\rnDNb\u0011q",
         "\\u\u001b\u0004h\u000eMl\r\u0001\u0007\bNM\u0017\u000eh\rX}pZ>\u0004\f)O\bz\u0018\u0005\u0011",
         "g\u0006=' Ps^|*MF`FH;\u0007Nj^l)+)6\u0003lyu\u0016dGppM",
         "8\u0000\u0004\u0002G[lC\u0003^)[}tS\u001eHDk=\u0003[D\u0003>\u0002Q\u001fX\n\u0006",
         "$09|ott~yjR\u007fc\"cX-J\u0005bAsnu\u000bHQR\u000fp~6[]\u000e}2u=em]+mzF)q\u00003FSmq%uL[oKwE|^\u0019$p~xf\u0010A\u0006k_Hoy\u0010T9L;`1p{v\u000bW\u007fq<y- 419K\bA,>`(\u0014!w|o\u0017bdsn;e2+0l\u0001',&/4swce-\u000e",
         "\u0016MA$M\u0003\u0013\t\u0014O\u0015\n5\u0014S3\u0005qCHFvLN\u0011\fZ\u007ft",
         "\u0012YB]&iN\u0000A^M_g\u001cte,fL\u0007\u0018np4]$zprTz\u0003AO(5\u001e$BF<5z$\u001fT\u0004VR:u\t2Tj)L_0iaZO\b\u0003`m\u0003jN\u0001wz\u000bxh\u0015v|4\u0014~\thc[GN?c\u001f'Bi\u001dKM]to\rfi#U\r\r}C(e4s}^]\u0015\n `M\u001a%\u000431C^WT|rAd",
         "_f\u0017<:3^i\u0010<G*Yz\u00047==rd\u001f\u0010:4P\u0003E8{1Oc\u0012g+;4?\u0017j&+ThH:,P",
         "\u001a_(N\f\u0015X\n}H|\u0010G\u001f/l\u001c\u0017@\u0003/C&\u0013O\tB\u001b\u0012BG\u001e\"LM\u0012Me~\u001d\u0016\u0017V\u000e<HC\u0011&",
         "-h\u000b@&4u:MWD*~o\u001f[?=\u00137\u001c\u000e%+s`C^/P(2\u001f\u000b|ozv\u0003\u0002D",
         "QmiN+t\u0001#)X\u0016\u007f\u0016\u007f\u0015{Q}D\n\u0001b]ZU\b\rIySQb=~(JQ\r\u0013\u0019P]{b\u0011}Lu\u000b\u0014\u0017D+_S+h\u001e+SJ\f\u0000\u001aKBz7\u0011aQPK\u001e\u0018_j_\u0000b\u000fzrXD\u0010,\u0014{DV1\u001cAl~W7o`-+Cj;JUGX\u0018\u0001%&d\u00063kWv+E1QL|uP48\u0014-a\\S",
         "$j\"J\u0011Qf?wLaQx9.E\f^\u0018nu\u001f\u0001Ty:6\u0018]:",
         "g\u00030,[obGeG\u00071%c\u001a\u0016\tO4Y\u0006!\u0003}jV:&\u001fSXf?\u000b\u0018Ag\u00037:XQBf&\u000b\u0004e`G%\u000e)rLFa&\u001e`[\u0007'~\u001dv[\u000e\u0005\"'VX}b\u001c\u001e\"t^\u0005-\u000fZRN\u0003\u0017;Gly1$0fLX\u0003;9swDex$WhzZ{\f!hD:,Sqb?c*\u0018&8\u000f<:\by\t\u0001*:[-7R7)\u001c\u001duE<;Xl0]#G",
         "6O\bi^#3\u000b]\u0002\u0002}t(Yx]<\u001f\u0012\u0019b(?*\u0002\u001fdW\r\u0014\u0014\u0013h:7:>\u001fN\\7\u0017\u0019\"`6<\u001a*\tc,\u000fcL\u001d[\u0019\t\u001d5Zk5j\b\u000b,k##a(\\x\fh\u0012\"]K\\8\u00043\bo< \u001d\u0001\u0010\\>7\u0013I-d\u0003i;\u0013XG\u001f\u00127<b~\u001d7$I\u0013;\u0005(X",
         "_L\u0012+hI\u0003\u0011FfQ\u0016C\\XE\f\u0011R,xD\n\n\f3mB24\u00056IC\t5=*b^h2\u0015>Iz>->\u0016C*5\u001e\u0015)Sc\u001a8,\rR+5N3>\u001bZoH\u000fJJK\u0012H\u0010\u001bzJ3\r*H}p\u0010\n,KJJ)\u0013.3`Ej)\u000f;_^\t\u0003\u0017MX\u001aa\rS\u0010\u0019h1B\u0010\u0012#$!\u000eV@\u001dw<\u001d\u0011p"
      };
      e = var4;
      String[] var5 = new String[39];
      var5[1] = "java/lang/Void";
      var5[4] = "java/lang/Boolean";
      var5[10] = "java/lang/Long";
      var5[12] = "java/lang/Integer";
      f = var5;
   }

   private final class MioType0303 {
      private final ArrayDeque m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g = new ArrayDeque();
      private final Consumer<MioType0302.MioType0304> m$$lamh8it3oAbtX6UpJABHPLNhvBl6dRnrFu4DR6BfCWlWt1BZpRBOb8sy3PJb18ARYFyYgo5SAHjHf2G9W3olY4qWc6nz5V9yc;
      private final Runnable m$$lQ5FZx1FzPsfxMmTGCYUE83QaNQqbCCj85HS3iaJQk8lVKIwYnDkia0HJUeGHzABpluZ8jmXgaIO354zFQXbEahm5RD2vYACc;
      private ScheduledFuture m$$fSiS6iPnRpBxbLhqIyLi3lVRpPCztXAWCXEMqGFGD3BUHgcimPT97TTAR7kpLyF25tB5Q1zGkcLFZL66V57rb2RuKRmy1h0TD;
      private long m$$lmuMuCslqgAn4Y9rItZ2PpvISsuP8qc9Ti78jGWUT1epwdjhl7TGFwqYGbqP570J9hnq8jsbj2QH78CUrPYJ4ohVhwlXqh5xF = System.nanoTime();

      MioType0303(Consumer<MioType0302.MioType0304> var2, Runnable var3) {
         this.m$$lamh8it3oAbtX6UpJABHPLNhvBl6dRnrFu4DR6BfCWlWt1BZpRBOb8sy3PJb18ARYFyYgo5SAHjHf2G9W3olY4qWc6nz5V9yc = var2;
         this.m$$lQ5FZx1FzPsfxMmTGCYUE83QaNQqbCCj85HS3iaJQk8lVKIwYnDkia0HJUeGHzABpluZ8jmXgaIO354zFQXbEahm5RD2vYACc = var3;
      }

      boolean isEmpty() {
         ArrayDeque var1 = this.m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g;
         return var1.isEmpty();
      }

      void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Object var1, ChannelPromise var2, long var3) {
         long var5 = System.nanoTime();
         long var10 = var3;
         TimeUnit var9 = TimeUnit.MILLISECONDS;
         long var7 = var5 + var9.toNanos(var10);
         if (var7 - this.m$$lmuMuCslqgAn4Y9rItZ2PpvISsuP8qc9Ti78jGWUT1epwdjhl7TGFwqYGbqP570J9hnq8jsbj2QH78CUrPYJ4ohVhwlXqh5xF < 0L) {
            var7 = this.m$$lmuMuCslqgAn4Y9rItZ2PpvISsuP8qc9Ti78jGWUT1epwdjhl7TGFwqYGbqP570J9hnq8jsbj2QH78CUrPYJ4ohVhwlXqh5xF;
         }

         this.m$$lmuMuCslqgAn4Y9rItZ2PpvISsuP8qc9Ti78jGWUT1epwdjhl7TGFwqYGbqP570J9hnq8jsbj2QH78CUrPYJ4ohVhwlXqh5xF = var7;
         ArrayDeque var10000 = this.m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g;
         MioType0302.MioType0304 var13 = new MioType0302.MioType0304(var1, var2, var7);
         ArrayDeque var12 = var10000;
         var12.add(var13);
         if (this.m$$fSiS6iPnRpBxbLhqIyLi3lVRpPCztXAWCXEMqGFGD3BUHgcimPT97TTAR7kpLyF25tB5Q1zGkcLFZL66V57rb2RuKRmy1h0TD == null) {
            long var15 = var7 - var5;
            MioType0302.MioType0303 var14 = this;
            var14.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var15);
         }
      }

      private void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(long var1) {
         ChannelHandlerContext var3 = MioType0302.this.m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7;
         EventExecutor var10001 = var3.executor();
         Runnable var10002 = this::m$$U0kw7mn9RNtYA7aJsQ1xwf7vVTyu5GWpNHqNXslIqz7R5UMfee7UFERvuASbZ5H9RzBIhHNuZyD933J2WtbKASsS8iJ9QDYeE;
         long var6 = 0L;
         long var4 = var1;
         long var10003 = Math.max(var4, var6);
         TimeUnit var12 = TimeUnit.NANOSECONDS;
         long var10 = var10003;
         Runnable var9 = var10002;
         EventExecutor var8 = var10001;
         this.m$$fSiS6iPnRpBxbLhqIyLi3lVRpPCztXAWCXEMqGFGD3BUHgcimPT97TTAR7kpLyF25tB5Q1zGkcLFZL66V57rb2RuKRmy1h0TD = var8.schedule(var9, var10, var12);
      }

      private void m$$U0kw7mn9RNtYA7aJsQ1xwf7vVTyu5GWpNHqNXslIqz7R5UMfee7UFERvuASbZ5H9RzBIhHNuZyD933J2WtbKASsS8iJ9QDYeE() {
         this.m$$fSiS6iPnRpBxbLhqIyLi3lVRpPCztXAWCXEMqGFGD3BUHgcimPT97TTAR7kpLyF25tB5Q1zGkcLFZL66V57rb2RuKRmy1h0TD = null;
         boolean var1 = false;

         while (true) {
            ArrayDeque var3 = this.m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g;
            MioType0302.MioType0304 var2;
            if ((var2 = (MioType0302.MioType0304)var3.peek()) == null) {
               break;
            }

            MioType0302.MioType0304 var4 = var2;
            if (var4.c() - System.nanoTime() > 0L) {
               break;
            }

            ArrayDeque var5 = this.m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g;
            var5.poll();
            MioType0302.MioType0304 var7 = var2;
            Consumer var6 = this.m$$lamh8it3oAbtX6UpJABHPLNhvBl6dRnrFu4DR6BfCWlWt1BZpRBOb8sy3PJb18ARYFyYgo5SAHjHf2G9W3olY4qWc6nz5V9yc;
            var6.accept(var7);
            var1 = true;
         }

         if (var1) {
            Runnable var8 = this.m$$lQ5FZx1FzPsfxMmTGCYUE83QaNQqbCCj85HS3iaJQk8lVKIwYnDkia0HJUeGHzABpluZ8jmXgaIO354zFQXbEahm5RD2vYACc;
            var8.run();
         }

         ArrayDeque var9 = this.m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g;
         MioType0302.MioType0304 var14;
         if ((var14 = (MioType0302.MioType0304)var9.peek()) != null) {
            MioType0302.MioType0304 var10 = var14;
            long var12 = var10.c() - System.nanoTime();
            MioType0302.MioType0303 var11 = this;
            var11.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var12);
         }
      }

      void m$$S3r2eOishGfzyun8TDoybUnjEuD3nGbHjYeJQciCV37wQvPMN0aZ3XpFaLz1S6rc1BY7A3aTHbeSyMzzVQnC2Gnl0kh2MpKgG() {
         MioType0302.MioType0303 var3 = this;
         var3.m$$3CLKPnI5Z5ydRHdkCw4qh9AR41q3AsduEn5uLK7tCTextE7DxzbSxZEbgUzESuv1GtTgzK8cIqqknaCa53R4QHhww689pDMEM();
         boolean var1 = false;

         while (true) {
            ArrayDeque var4 = this.m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g;
            MioType0302.MioType0304 var2;
            if ((var2 = (MioType0302.MioType0304)var4.poll()) == null) {
               if (var1) {
                  ChannelHandlerContext var7 = MioType0302.this.m$$L0zQMBHGeRIFaaGRCE6Ml4lc7U8p5lmowsfliyJtzNfrac8WW20CK9Jrk3B3vh3JyHjUDebGkQO6nqFMwglZuTiTMmSvcutQ7;
                  Channel var8 = var7.channel();
                  if (var8.isActive()) {
                     Runnable var9 = this.m$$lQ5FZx1FzPsfxMmTGCYUE83QaNQqbCCj85HS3iaJQk8lVKIwYnDkia0HJUeGHzABpluZ8jmXgaIO354zFQXbEahm5RD2vYACc;
                     var9.run();
                  }
               }

               return;
            }

            MioType0302.MioType0304 var6 = var2;
            Consumer var5 = this.m$$lamh8it3oAbtX6UpJABHPLNhvBl6dRnrFu4DR6BfCWlWt1BZpRBOb8sy3PJb18ARYFyYgo5SAHjHf2G9W3olY4qWc6nz5V9yc;
            var5.accept(var6);
            var1 = true;
         }
      }

      void m$$RpiCKCnwSofbLh1JqdDvtEQpHUfMZIXV255cOY9H9vqwmwss6QdRE5zcoKoWv6qvql7xfQUaFKsHapHWxUln8PTUt2JZtA49z() {
         MioType0302.MioType0303 var2 = this;
         var2.m$$3CLKPnI5Z5ydRHdkCw4qh9AR41q3AsduEn5uLK7tCTextE7DxzbSxZEbgUzESuv1GtTgzK8cIqqknaCa53R4QHhww689pDMEM();

         while (true) {
            ArrayDeque var3 = this.m$$m30G4pkB6u24DaFnEowiHJXSQdsslcmXUAzZ9V6t38M62Wo0n2tI9yVOpfAvZ18BrdHPeHLPHGRKseMvDpSaF4H0J7lUr182g;
            MioType0302.MioType0304 var1;
            if ((var1 = (MioType0302.MioType0304)var3.poll()) == null) {
               return;
            }

            MioType0302.MioType0304 var4 = var1;
            Object var5 = var4.a();
            ReferenceCountUtil.release(var5);
            MioType0302.MioType0304 var6 = var1;
            if (var6.b() != null) {
               MioType0302.MioType0304 var7 = var1;
               ChannelPromise var10000 = var7.b();
               ClosedChannelException var9 = new ClosedChannelException();
               ChannelPromise var8 = var10000;
               var8.tryFailure(var9);
            }
         }
      }

      private void m$$3CLKPnI5Z5ydRHdkCw4qh9AR41q3AsduEn5uLK7tCTextE7DxzbSxZEbgUzESuv1GtTgzK8cIqqknaCa53R4QHhww689pDMEM() {
         if (this.m$$fSiS6iPnRpBxbLhqIyLi3lVRpPCztXAWCXEMqGFGD3BUHgcimPT97TTAR7kpLyF25tB5Q1zGkcLFZL66V57rb2RuKRmy1h0TD != null) {
            boolean var2 = false;
            ScheduledFuture var1 = this.m$$fSiS6iPnRpBxbLhqIyLi3lVRpPCztXAWCXEMqGFGD3BUHgcimPT97TTAR7kpLyF25tB5Q1zGkcLFZL66V57rb2RuKRmy1h0TD;
            var1.cancel(var2);
            this.m$$fSiS6iPnRpBxbLhqIyLi3lVRpPCztXAWCXEMqGFGD3BUHgcimPT97TTAR7kpLyF25tB5Q1zGkcLFZL66V57rb2RuKRmy1h0TD = null;
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   private record MioType0304(Object a, ChannelPromise b, long c) {
   }
}
