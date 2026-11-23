package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.Keyboard;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class CoordsComponent extends MioType0758 {
   private static int protectionSeed = 897671234;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] k;
   private static final String[] l;

   public CoordsComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      MioType1679 var3 = new MioType1679();
      String var2 = var10001;
      RequiredArgumentBuilder var10 = MioType0758.argument(var2, var3);
      Command var5 = var1x -> {
         String var10002 = recoveredText$1();
         Class<String> var4x = String.class;
         String var3x = var10002;
         CommandContext<?> var2x = var1x;
         String var10001x = var2x.getArgument(var3x, var4x);
         int var6x = 458401209;
         CoordsComponent var5x = this;
         String var9x = var5x.m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS(var6x);
         String var8x = var10001x;
         CoordsComponent var7x = this;
         var7x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8x, var9x);
         return 1;
      };
      RequiredArgumentBuilder var4 = var10;
      ArgumentBuilder var7 = var4.executes(var5);
      LiteralArgumentBuilder var6 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var6.then(var7);
      Command var9 = var1x -> {
         try {
            Keyboard var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard;
            int var4x = 458401209;
            CoordsComponent var3x = this;
            String var6x = var3x.m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS(var4x);
            Keyboard var5x = var10000x;
            var5x.setClipboard(var6x);
            String var7x = recoveredText$4();
            MutableText var11 = Text.literal(var7x);
            MessageSignatureData var9x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var8x = var11;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var8x, var9x);
         } catch (Exception var10x) {
         }

         return 1;
      };
      LiteralArgumentBuilder var8 = var10000;
      var8.executes(var9);
   }

   private String m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS(int var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == null) {
         return "";
      }

      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var10000 = (int)((Entity)var2).getX();
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var10001 = (int)((Entity)var3).getY();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var10002 = (int)((Entity)var4).getZ();
      int var5 = ((1788761180 + (protectionSeed - var1) >>> 6 | 1788761180 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var6 = Integer.reverseBytes(var5) ^ protectionSeed;
      MioEnum1200 var7 = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var6);
      String var10003 = var7.m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj();
      double var10004 = Math.random();
      long var8 = 4666723172467343360L;
      double var10 = var10004 * 10000.0;
      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((int)Math.floor(var10))
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10003)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(String var1, String var2) {
      String var3 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$3());
      String var5 = var3;
      ClientPlayNetworkHandler var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
      var4.sendChatCommand(var5);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0083\u00bfw\u0007\u0015\u00ac\u00e9\u0098\u00d6z\u00f7\u00da\u00d4\u00f9Qz<\"\u00f8\u0005T\u0007c '{\u000ft\u00c1g\u00a4\u00a7N\u0002\u0085\u00df\u00f5Q\u00f6LO\u00af\u00f8\u00ba\u00ef~\u00ef",
         "\u0003\u00b7\u00ae\u00de",
         "\u00df\u00bfc\u00f3L",
         "\u0080e\u00de\u0084",
         "s\u0086\u000e 'K",
         "\u0001\u00a8Sib,\u00bc\u009b\u00c5\u000f\u00b0\u00e0\u00e5\u0002\u008d<\u00b5\u00cf\u00fc\u009dh\u00ff\u00b6\u00ba\u001eS\u00b9OZ"
      };
      c = var0;
      String[] var1 = new String[6];
      d = var1;
      long[] var2 = new long[]{
         2652910512399935536L,
         -217826181214292751L,
         8676376646701999191L,
         -4252806409819354547L,
         9090425050723922333L,
         -6564405805421511463L,
         46754429073620917L,
         8884016517528807673L,
         4594829179720012646L,
         -5148987042689234596L,
         -2197115628825645912L,
         -8215168323794153947L
      };
      e = var2;
      Integer[] var3 = new Integer[12];
      f = var3;
      long[] var4 = new long[]{9045501244706634360L, 1483343669096394573L};
      i = var4;
      Long[] var5 = new Long[2];
      j = var5;
      Object[] var6 = new Object[]{
         "aV\t\b8JhX\nA{GpP\u0003G1LgKJD Ln]\u0001T{wgH\u0011O'@fx\u0016A HgW\u0010d Ln]\u0001T",
         "'~\u0015\u001c\"O.p\u0016UaB6x\u001fS+I!cVq M)p\u0016V",
         "gK\r\u001d\r\bnE\u000eTN\u0005vM\u0007R\u0004\u000eaVNQ\u0015\u000eh@\u0005AN&vC\u0015^\u0005\tpf\u0015Z\f\u0003aV",
         "\t)u\u001cD\u0005\u0000'vU\u0007\b\u0018/\u007fSM\u0003\u000f46P\\\u0003\u0006\"}@\u0007&\u00032}@H\u0006+4\u007fGD\u000f\u00042ZG@\u0006\u000e#j",
         "+x\u0001\"+F%qF*,]hp\u000bk\u0013A\u0005wb\u001a\u0000~.HD\u001a#_5R\u0019\u001bze-pF\u001d:B\tg\u001e\u0019\u0013m~[g9\u0017E-\u007ff\u0017\u0011Cq|j\u0003&j\u0001(j}qM(\\C6,Z+[h\u0000r\u0011%KC ;\u0018rEN<\u000e\u0019\u001fTk\u0018\u0018f\u0011exz\u0013etRz&z",
         "\u0011Uk\u001f2s\u001aZzPOk\t]s\u0019",
         "\u0002npKP\u0003\u000b`s\u0002\u0013\u000e\u0013hz\u0004Y\u0005\u0004s3\u0004O\u000b\u0014lx\u000bI\u001fO@o\u0002H\u0001\u0004oi1D\u001c\u0004",
         "Qs(\n9\u000eQs?V5\u0001K8?H5\u0014LIk\u0010b",
         double.class,
         "M-3g`\"F\"\"(\u0003/S$",
         "h\u001b\u0002\u000f\"\nf\u0012E\u0007%\u0011+\u0013\bF,\u0014c\u001cgT=Rr7c\u00038\u0012Q\u0004\u001c\u0006\t\u0006C9\u001d\u000b,\t@\u001dD:\r\u00116Ja!3\fO\u000e\\'=42;E\f$=j1H\u0006\f\u0016cOb(//1\u001bH0=(K,\u001e'\t P\u0010h\u0010'&c$dZ\u0011\u0004p\u0007\u0018\u000f Qm/~R,",
         "J\u0005/F\fdA\n>\tfgU\u00065B",
         long.class,
         "g@O\u00181\u001eiI\b\u00106\u0005$HEQ3\u001aM\u0016P\u0000\u0012\u001e8JS\u0006\u0011\u001dnl\u000f\u00196\u0017GJ, \u0010%2I*=`7}D0>422U)C\u0013\u001dpl+6\u001a\u001aGc\u0012L\f\u0000\u007fV/\u0013\u001e\u0018l\u0013\b\u001f\u000f+<S\f\u0003/\u001frL \u0018)\u001fPT\u000f=\u000b?h\u0011\u0010\f+&XM\u0000&\u001f",
         int.class,
         "K>IX0J@1X\u0017WHU:X\\l",
         "go\u001fW\bzgo\b\u000b\u0004u}$\b\u0015\u0004`zU]JQ",
         void.class,
         "\f[iMm~\u0002R.EjeOSc\u00044!\bW/Y0[\u0013j\frLc4J~qH!Rv\u000bupD\u0007}\u0017zh]\u0010\u000e\u0016\u0016KF6\n\u0010Gs[\u0014D\u0015\u00123}0x?bK%\u0006I\u0015eb&5F\u000ePW~\u0006F\u0001\u0013^A\u0007\u000f$\u0014cH,k$oRA5G-\u0013\\B n(j]",
         "A\u0002k\u0002\u000b0A\u0002|^\u0007?[I|@\u0007*\\8-\u0019Ph",
         "\u00154J\b\u0001+\u00154]T\r$\u000f\u007f]J\r1\b\u000e\u000b\u0014Yr",
         "AnwXN\u0014Og0PI\u000f\u0002f}\u0011\u007fME|(bp#B8:y\u0016!}9!^}HuCkc\u0013\"{;\u001dEo4@?3[P,kY/GA-@C,}q9\u0015Em\\q\u000en]i\u007fhO@l(rHIvxjS_4\u001exj@_\u001cU?\u0015DK3^D2ba\u0013\u001de\u0015Qj",
         "\u0000z\u0015[b\u000e\u0000z\u0002\u0007n\u0001\u001a1\u0002\u0019n\u0014\u001d@VA9^",
         "\"\u0002;-@(\"\u0002,qL'8I,oL2?8|3\u0014",
         "@,\u007fy|^N%8q{E\u0003$u0PrZ\f4x^\u0007b$\u0014'yvB-\u0000r[\t\u001b\u000e5\u007fl`_~&` _O:9B\\tc/7SW~o~$~W~u\r6~tb^(\u0005STfh>8,Xx|+:U_\u0006\u001f.9B#hY\u0019\u001bxrW\u0019\u001cfYYTyp\u0014YT",
         "P@\u0012:v\nYN\u0011s5\u0007AF\u0018u\u007f\fV]Qwt\u000bGJ\u0007`5&\\B\u0012uu\u0001p@\u0011`~\u001dG",
         "9B#\u001cPX2M2S=X2P&",
         ">;>w\u0012X54/8sV>?+b",
         "PO.]98S\r0\u0005\u0001'\u0010Y\u0013tH\u000fu'6fQ\u001d@(\n\u0004[\u0001X>eXQ=FJ\u001a}[(cH%jE\u0000R//\u0001x/s7\u0007[d;f7$xL%]\u0010\u0007V]\u001bB\u0019j\u0006G%\u0002\u0013\u0016\u0000a&G\u000f\u0018r0zs6,[S\u0004U\u001f\u0005xs\f\u0005K\u001aCh\u001d[9\u000e;09X\u0004([0,\u0004\tU\u0000{$G\ro_|yEu",
         "Oa\u0017[#-S>\u0005TM3N\u007f\u001b^!\u0001\u001f8G\u0006uV\u0018y\u001dB5lG~@@M;\u001e}K\b\"jX<\u001b9",
         "p\u0006\u00177t.p\f\u001fVv4p\u0006\u0001*v?\u001dTF4e x\u0007C;{D$\u000eLlj(~\u0013\u001b,\u001b",
         "\u0002d{YGB\bgv\u0010>F\u000fv]\u001bQT\u0007gr\u001d>\u0012\u0018lo\u0019\u0004M\u001f1ma_C\u0004u*\u0018T\u0015\u0005k\u0014\u0003\u000e\u0010\u001fs/\u001cN\u0014\r\n",
         "xU\u0010R\b?+J\u000bQu\u0002SK#<\u0014;xPO7Hiis-)J\tNT\u0016\u0016\u0010h*s\u0015\u001f\u0004hNsH\r<\u000bfm\"P\n\t^~\u001b\u0006\b4U\r\u0018Q;=YT=\u00179*N\\/1-+HcC'15W\f\u0010\u0017\u0007>+p\u00150%\u0016y\n#65;]t\u0002T5 w\u007f2mE/uX\u0012\u0004\u0018nk\u000fr\\\u000e4fN\u0012\\\u001bhk3",
         "0$\u0007-\u0011\u0001\u007f6\u0019!jU`3\u00188\u0006g7tCfZ001\u0004dU\r}7\u001c?j",
         "5\u0005\u001c\u0000O5v\fNK\u007f6b\tI\u001c\u001aL6\u0011Y@@q{\u0017A\u001b\u007f",
         "\u000f'\u0014\u0002:NP5\u0000\u0006\u0001Z\u001cd\u000f'8pA(]Tj}Qy/=KbR7&\u0015C\u0000A\u0013[VP]K\u000e\u0018\\q]{u\u001bPG\u0005]4]Rpvus$U9eI\u0006:\b{b\f!U\u001fmO\u000bw\u0000Uz~Q\r+\u001fb\u0003u\f\u001f\\bFo\u0003\u000f L}R*6\u000bBRU\f\u0006m:EV3\u001cWeB\u000b1d",
         "\u000f\u007fa2,rRclp\u0013iN#\u0001\bBg02;\u0014um\u0002l4(rq,^\u0004-_v>aa%n6.D\u00044_j\u001af%7ZG\rJ$srp\u001f]e5*s\t]l\u0017vI)^\u001fpHp]r<\u0017ya%T,\u0011CU8j\u001b#p^\u0019J:\u0011oW\fq&w,J(n\u0018H\u007fn\u000em33c1\u001cb]&vr\u000bn#7,fY\u000f77x6\u001fsgup`b",
         "\u001b1f\u0015G\u0013Hi4F}VA=l$DI\u0011j{H\u001eTF*\n\u001d\u001e\u001a\u001b!fG\u0003M[P",
         "VW|\u0003^yU\u0015b[ff\u0016A}\u0014\u0001\u007fv5B\u0017$[@0A;\\>c7x\f8rc\u0001x$9lP\u0001['\u0018?V'f,,SA\r<4\u001ehU#h\u0001\u001a}x\rb\u001c[y|\u0011:^\u001b9F5=:\u001eNB\u0016=*\"xP\u0011b\b\bI~\u0004Z_#R\u0007Rj\u001e\u000bmK Ue]y\\\u0016\u007f_\u0002~\u0001\u0014\u0007^\u001ceA\u0015=\u0001\u001b8Cmm\u001a\r9G\u0011=X\u0005o:",
         "-qpaV0!!y<./*`!6B\u001d{!~j\u0016J|f'*Vp#az(. 8w{,Rpz\u007f-Q",
         "DL\rvI\u001a\u000b^\u0013z2N\u0014[\u0012c^|C\u001cI=\r+DY\u000e?\r\u0016\t_\u0016d2",
         "tB\u007fAwY9Vy\u001b\u000fF,Vv5n^0l~3h_!Tt\u007f?])[y\u0016b\u001c7\f\u0019Bq^p\u000f$\u000fwF+0",
         "a\u0012\u0001PO4!R\u000bA+6|\u0006\u000f{Q/<q@MG\u0002*O+gJi\u0010n\u0014^\u0010#\f\u0012(`\u0010?>r)\u007fh\u00114T1Oa\u0001\u0002T\u0015]w\u0011\u001bV\u0019_am\u0010QIxf>js\nBV9 qJ]t.\u0011CI\u007fm0;F9P\u0011c6[/\u0007i\n\u0002a\u001cuf\u0017\u000bx1?\u001a(4[\r_\u001a=hVp\u0000D#?\u0011\u0001_V7;*",
         ",B\u001e\u0012Pp,\u0005IC=~m\u0016\u0004\u001aPqkyB\u0005[loC\u001d\u0002\u0006n\u0017E\u001dA\u0007oj\u0016\u0000AV\u0017z\u0012\u0012\u001eR}z\u0018\u001a\u007f",
         "^m \u001e\\\u001b\r5rMfO\u0014a'R\u001aO\u001f\fu\u0015\u0004\\\u0000i&\u0010\u000bBd5/\u001f\\S\bo2H\u001c\"",
         "{.^{k$8'\f0[3!#\u0000z[`;8\\?f-= \u0007\u0000f#9\u007fX=+%!$g",
         "?\u007fkX\u001f@*9hV._==dNBmi}9\u0014.\u0001*'\u007fQ\u0014^-z})DE;{yU\u0014\u00073-\u0004",
         "\u0019\u0001n\u007f\u0011mV\u0013psj9I\u0016qj\u0006\u000b\u001eQ*7S\\\u0019\u0014m6UaT\u0012umj",
         "|\\:\u001dV\\)\n>\u0019gD{\u00185\t\u001cS\\\u0017$\u001e\u001c>'\u001d<\u0002\u001a^'\b`\u000fg\u000fm\u0002)\u000e\u0007\u000fx^$s"
      };
      k = var6;
      String[] var7 = new String[49];
      var7[8] = "java/lang/Double";
      var7[12] = "java/lang/Long";
      var7[14] = "java/lang/Integer";
      var7[17] = "java/lang/Void";
      l = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "coords";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "X: \u0001, Y: \u0001, Z: \u0001 in The \u0001 [\u0001]";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "w \u0001 \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Your position has been copied to the clipboard.";
   }
}
