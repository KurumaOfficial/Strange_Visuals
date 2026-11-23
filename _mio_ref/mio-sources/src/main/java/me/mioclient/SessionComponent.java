package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.UUID;
import me.mioclient.mixin.MioContract1893;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.CookieStorage;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class SessionComponent extends MioType0758 {
   private static int protectionSeed = -1411392968;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] k;
   private static final String[] l;

   public SessionComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      int var2 = -931208301;
      MioType0278 var4 = MioType0278.fancyString(var2);
      String var3 = var10001;
      RequiredArgumentBuilder var11 = MioType0758.argument(var3, var4);
      Command var6 = var1x -> {
         String var10001x = recoveredText$1();
         Class<String> var5x = String.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         String var2x = var3x.getArgument(var4x, var5x);
         int var8x = -1963966150;
         String var7x = var2x;
         SessionComponent var6x = this;
         var6x.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var7x, var8x);
         return 1;
      };
      RequiredArgumentBuilder var5 = var11;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var1;
      var7.then(var8);
      Command var10 = var1x -> {
         int var3x = -1816818159;
         SessionComponent var2x = this;
         String var10001x = var2x.m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9(var3x);
         int var6x = -1963966150;
         String var5x = var10001x;
         SessionComponent var4x = this;
         var4x.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var5x, var6x);
         return 1;
      };
      LiteralArgumentBuilder var9 = var1;
      var9.executes(var10);
   }

   private String m$$cvBG1BkF5wLILn7Q6Mj7aMQeItTkBGtSOwfU9REHMrETwMIeGUx0IoXbme0OqZKnMkF1WbVroWjMI0xsW4ojIA5NjyIkDGLR9(int var1) {
      UUID var2 = UUID.randomUUID();
      String var10000 = var2.toString();
      String var5 = "";
      String var4 = "-";
      String var3 = var10000;
      var10000 = var3.replace(var4, var5);
      int var8 = (16843275 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
      byte var7 = 0;
      String var6 = var10000;
      return var6.substring(var7, var8);
   }

   private void m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(String var1, int var2) {
      String var4 = var1;
      if (var4.length()
         <= (((-1830088924 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1830088924 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1411392951)) {
         MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         ClientPlayNetworkHandler var6 = var5.getNetworkHandler();
         if (var6.getServerInfo() != null) {
            MinecraftClient var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            ClientPlayNetworkHandler var8 = var7.getNetworkHandler();
            ClientConnection var10000 = var8.getConnection();
            String var9 = "";
            Text var11 = Text.of(var9);
            ClientConnection var10 = var10000;
            var10.disconnect(var11);
            MinecraftClient var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            ClientPlayNetworkHandler var13 = var12.getNetworkHandler();
            ServerInfo var3 = var13.getServerInfo();
            MultiplayerScreen var26 = new MultiplayerScreen(new TitleScreen());
            MinecraftClient var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            String var14 = var3.address;
            ServerAddress var10002 = ServerAddress.parse(var14);
            Object var20 = null;
            boolean var19 = true;
            ServerInfo var18 = var3;
            ServerAddress var17 = var10002;
            MinecraftClient var16 = var10001;
            MultiplayerScreen var15 = var26;
            ConnectScreen.connect((Screen)var15, var16, var17, var18, var19, (CookieStorage)var20);
         }

         MinecraftClient var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         ((MioContract1893)var21.getSession()).setUsername(var1);
         MinecraftClient var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         ((MioContract1893)var22.getSession()).setUuid(UUID.randomUUID());
         String var23 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
         MutableText var27 = Text.literal(var23);
         MessageSignatureData var25 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var24 = var27;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var24, var25);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u001b\u00e7\u00ad\u00d4",
         "\u0096!\u00bc\u009e\u00e3\u00a1V",
         "\u00c7\u00ef\u00b2G\"\u009an\u00f6\u001d=\u00d0\u00e2\u00d4tz/\n\u00f3,\u0001\u00c4k?\u00847\u00d1\u008f\u00d3\u007f15\u00a5\u00ac",
         "\u0098\u008f\u00dd\u00d9"
      };
      c = var0;
      String[] var1 = new String[4];
      d = var1;
      long[] var2 = new long[]{
         3356468060088927254L,
         -953116125755023729L,
         4419554573871760708L,
         8526109193591273669L,
         -4659767882181914944L,
         8902668942544661402L,
         -1592088542228542082L,
         8045039266837656856L,
         7327130605712149663L,
         -3846615642981206002L,
         2467624091402005174L,
         -1960584430506082986L,
         -872864592101154643L,
         -7100097610509699547L,
         -5607824668537600379L,
         1509972686580410604L,
         -6760415749804817574L,
         -4868151365133194530L,
         9033685688581274685L,
         7678924645814056638L,
         1920253388745696362L,
         -4829504792637076254L,
         -6643864227692318426L,
         -7058733884175010654L,
         -3778357162876939510L,
         -270847291459253428L,
         -4564686500255071358L,
         6898728639940720990L,
         4644398640602855813L,
         1999323805949707851L,
         7263573102813952464L,
         7489634384730817271L,
         -2572884344432742925L,
         -2545563801295210472L,
         6872470626460718850L
      };
      e = var2;
      Integer[] var3 = new Integer[35];
      f = var3;
      long[] var4 = new long[]{4868092636137051176L, 853649308219249241L, 5301254820893708271L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0004n\u0001hjp\ngF`mkGf\u000b!Ev08\u001eusp]ZB3WS*^vR2{1C\u001chKu[2^jei&H\u001fs[u\\@mnFo$=^4A(9GwUA)'|\u0019KVY\f|\\v3l\u001asbgsT>YV7FQ>?CNiE\u0018zkp;/\u001eHU\u007fM",
         "y?G\n:\u0016r0VEG\u000ea7_\f",
         int.class,
         void.class,
         "@t=\"|'Iz>k?*Qr7mu!Fi~o~&W~(x?\u000bLv=m\u007f,`t>xt0W",
         "\u0012#5^$N\u0019,$\u0011IN\u001910",
         "\u0006\u0011UMHR\r\u001eD\u0002)\\\u0006\u0015@X",
         "S\tD\u001c0-]\u0000\u0003\u001476\u0010\u0001NU`*o\u0015#\u001c7\u0015\b]\u0019\u0016\u001f4R*Y$6\fzX\u0006\t({Z\u0003=C5\fY\u001a[\u0014\u000f)G\n>\b-(d\n!>n\u0010{\u0007\u0003\u0003\u000e(\n\u001e\u000b8;&ZZ>\u000bh\u0018W\u0018\u001c>*%k:\u001c\u00137uy<R\u0014\t\u0017L5=\u001b\r2m\u0005,I2",
         "Gi>n_3Ng='\u001c>Vo4!V5At}\"G5Hb62\u001c\u000eAw&)@9@G!'G1Ah'\u0002G5Hb62",
         "Y4`q1\u001fP:c8r\u0012H2j>8\u0019_)#\u001c3\u001dW:c;",
         "&Ao\u0018aK/OlQ\"F7GeWhM \\,TyM)JgD\"e7Iw[iJ1lw_`@ \\",
         "\u000f\u001dDi*b\u0006\u0013G io\u001e\u001bN&#d\t\u0000\u0007%2d\u0000\u0016L5iA\u0005\u0006L5&a-\u0000N2*h\u0002\u0006k2.a\b\u0017[",
         "?\u0003F\u0006z<1\n\u0001\u000e}'|\u000bLOB;\u0011\f%>Q\u0004:3\u0003>r%!)^?+\u001f9\u000b\u00019k8\u001d\u001cY=B\u0017j  \u001dF?9\u0004!3@9e\u0007-'w\u0010\u0015S-Y 7<'\u0004\u0012} ? /$#k10\u0004\u0004jbf>\t\u0018_c\u000b/,<I\u001c\u0005\u001e?^B\u001f`)=\u0002+",
         "`#\u0012Fi\u0019i-\u0011\u000f*\u0014q%\u0018\t`\u001ff>Q\tv\u0011v!\u001a\u0006p\u0005-\r\r\u000fq\u001bf\"\u000b<}\u0006f",
         "\u0019Rl\u0001m\\\u0017[+\tjGZZfHAp\u0003r'\u0000O\u0005;Z\u0007_ht\u001bS\u0013\nJ\u000bBp&\u0007}b\u0006\u00005\u00181]\u0016D*:Mv:Q$+F|6\u00007\u0006F|,s%\u0006e`\u0007V\u0016+Ed1@+TIz%U)-N\u0004FP*:2j\u0000g\b\u0000cU@bu!HV \u000e\u0007!E",
         long.class,
         ";O\u0002nYH;O\u00152UG!\u0004\u0015,UR&uDu\u0002\u0010",
         "\u001f{\u001aCA\u0013\u001f{\r\u001fM\u001c\u00050\r\u0001M\t\u0002A]\\\u001c",
         "T1kY\u0002\u001dT1|\u0005\u000e\u0012Nz|\u001b\u000e\u0007I\u000b,E_",
         "?G_hC#?GH4O,%\fH*O9\"}\u0019s\u001d\u007f",
         "uSxn66uSo2:9o\u0018o,:,hi:sb",
         "b_3KA[b_$\u0017MTx\u0014$\tMA\u007feqV\u0018",
         "*hO\u0010JN*hXLFA0#XRFT7R\u000e\f\u0012\u0017",
         "\u0000C\u0014K8+\u000eJSC?0CK\u001e\u0002\tr\u0004QKq\u0006\u001c\u0003\u0015Yj`\u001e<\u0014BM\u000bw4n\bpe\u001d:\u0016~V\u0019\u000b\u0001\u0012PH&\u0013*tLT7\u0012\u0001nOn\u0007\u0006Th\u000eO\u00071/p\nl\u001ep\u0001AKa>v7U\t@)\u000b_U\tS)#\u0014\u0012vW=\f\u001fiQq\u0017,\\HvB\u001c",
         "p\u0001iM(Pp\u0001~\u0011$_jJ~\u000f$Jm;*Ws\u0000",
         " 7FW-K 7Q\u000b!D:|Q\u0015!Q=\r\u0004Mr",
         "\u001e|Jc\"\u0005\u0000tP,Y%=Y",
         "R}~\bMnR}iTAaH6iJAtOG>\u0017\u0012",
         "Fh^KD\u001eFhI\u0017H\u0011\\#I\tH\u0004[R\u001eV\u001e",
         boolean.class,
         "*.6an\u0002*.!=b\r0e!#b\u00187\u0014{~2Y",
         "JvXqX;AyI>5?Ae}u\u0007\"EyMu",
         "H3A\u0015\u001d\nC7W\rg\u001fOsK\u0011\u000b-\u00197\u0012H\\z\u001b7V\u0019[AZ\u007fH\u0011g\u0010\u001eeH\f\u0017\u001b\u001asPv",
         "\u00111\u000f(\u001aU\u0014eIOD\u0017\u0006\u001cw\t\u001e\u0002p+K\u0002nPu;`\"z\u0000H(U.~\u0006X\u001b\r\u0014C@E\u001bH?\u001fJZ\u0010\u0002*^jT)L\u001f{YO\u001fQ\u007f\u0011p\u0010\u001bN$\u007fkq?Y3cFw-W3XeW\u0007N\u0015ZU[\b_q`[\u001b\u0014\f H~G<[\u0005l~Zl2v\u0019FEi\t7QXMU\u000b\"ZRCdR5\u001bR*oQ~Z^\u001b-C H;",
         "*\u0005>/\u001a\u001f'\\6r&\u0019,C..J+x\u0002ry&\u0010|\u0001-7E\u0010;R-I",
         "\u001dNkTGP\u001e\u0012yM(N\u001c_{UD|H\u001b$\u000e\u0017+\u001b\u001fqQR[\u0010\u001bgI(\u0011\u0012\u0012`W\u0019S\u0000Lr2",
         "\u0004R\b2r(E\u001a\u0016:NiP\u0012\u00114%~=\u000e\u0007fp-X\u0007\u0019e0\u0013Y\u0018NcpvP\u0006M#N*\u0005\u0017\u001aaukM\t\u0012]",
         "_1F\u0003\\qL>\u001a]mp^?\u001c\u0002\u0001B\trA]m,\u000b>\u0013YVmC \u001be\u0001g\t%M\u0001\u0012hU{|",
         "1WQ\u0001r\f4\u001fV\u0005\u0011\u001b76\u0012\u001bp\u0001?mWYl\blV\u0016\u0011r\u0000P",
         "Z'`\u001cp\u001fW~hAL\u0019\\ap\u001d +\b .@L\u0012\u000bdr\u0015q\u001bUz/z",
         "Y\f@O8JR\bVWB_^LJK.m\u000f\u000b\u0016\u0013z:\n\bWC~\u0001K@IKBTC\nNP+\u000bKSD,",
         "P\"I\u001a=\u000f\u0011jW\u0012\u0001O\u0014pO\t{U\u000fu4LlO\u0000s\u0005\u0015{\u000e\u0000\u001a\r\u0018z]\u0000+T\u000f;]i#\f\bn\bRbD\u0016f4",
         "v\u000b5.+xq\\-dK)\"\\\"/\u0010;1[/1K~&A 7z'1\u0000 ^vv7J)aq!/\u0000I",
         "q\u0013bAPO)\u000b6\u0000;\u0012<\u001d7\u0003G\u00127pb\u001dE\u0016=M:\u0000\\\u0002LOb\u0007\u0006\u0007/\u0016`\u000f[\u007f",
         ";'H\u001c*\u0002|'\u0016\u0005\u0014\u0006mko\u0004{\u0014ez@\u0002\u0014P8jIB/\u0011ptA~/\b1|BA{P|+&Bs\u000e|+I\u001a+\u0010c\u0017",
         "&\u0011\u000f&+|gY\u0011.\u0017#rO\u001d5wG&D\t ~v\u007fSH \u0017",
         "\\%B\u0014E\rLw\u0013@}%qe()\u001c\u001cZ~D\"@NK]&<B.lz\u001d\u0003\u0018O\b]\u001e\n\fOl]C\u00184,DC)E\u0002.|P\u0010\u0013\u0000\u0013w#\u0013D3\u001a{z6\u00021\rlr$$%\fjMH29\u0012u\"\u001b\u0002\u000f\u0019\t^\u001e%-1[$(#=\u001c\u007fZ\tA=\u0007UQ9x\u0014\rV~\u0007\u0002\r\u001bX}yA\u0010\f\\tH\u0018\u0007M\\\u001d",
         "9^*1+}9Pd!Y{z\u0012\u0006\n\bu\u0004\u0003<\u0016?\u007f6]3*8c\u0018o\u0003/\u0015d\nPf'$$\u001au\u00036\u0015x.W\"5\u0010U9{#q8b+lb7`a=lk\u0015<[\u001do\u0018r\u0002biC;\u00153s\u0011e+\u0013\tG\f[\u001c!:L-{=\u0013%E8@!ufX\u001c_\u001fJ3\"<] :8&*EZ*fxiOf1`u0>`)he3\u000f\";6wV",
         "\r\u0006:\u0003P\u001b\\\u0006c\u0005a_R\u001b?z^\u001dKK!\u0019\u0007\u001fC\u0016YE_Z\u000f\u000e:\u001c]RRv",
         "&k*D]E/54\u00192\u001d%-3A^/tll\u001d\u000ex(2)[\r\u0006w,6J2",
         "&)$$bD#a# \u0001U.uw#dr\u001aRWD`\u0015xsx/e]\u007fw\u001b",
         "RVFp'\u001f[\bX-HGQ\u0010_u$u\u0000\\\u0005#v\"P\u0001Ot'YS]]mH",
         "\u000f8N(,\u000eQkG#C\u000e\u0000xI*/<V:\u0019r|k\u000fb\u001913\u000b\u0004t\u0011/C\u0000WtOq \r\u000e|\u0012M/\u0019Wb\u0018)<\u0016\u000b<)- \u0011\u0010;Wr>\u000e\u0001\u0004Jr?R\u001ci\u0018'$\u0015mg[03\u000b\u001ftW.\"kWg\u00186&Z\u0015uF$C",
         "P%<\nK%\u000e<yV;3\u001a+8\nV<\u001cD|WF5\\\u007f=\u001fX=`u'UE%\fx+\u000b]Z]'{PPj\u0005?/\u0011;",
         "y2\\T\u0000i(2\u0005R1<6/TPM<=B\u0001NO87\u007fYSV,F}\u0001T\f)%$\u0003\\QQ",
         "d[\u0000x\\4a\u000fF\u001f\u0002vsTCU(c\u0015\\s\"\u0018\u001e\u001e{[ >d\u001a]\u0002v\"\u00032~AC\u0004\u0010\u0010CfX\u00184\u0002\u000egR'\u001f%ra`\"\u001b2p`o_\u001b8oWz\nb\u0018Fo\\\u0001\u001f<q\u0004@\r\u0004%Xb}\"\u001bgOF@[==~t\"!8.~^S(\u001e\u0005\u000e=&\n!6V\f\u007f\u001d`6?\u0004'\u001a5c\u0004Eo\u0004=_"
      };
      k = var6;
      String[] var7 = new String[56];
      var7[2] = "java/lang/Integer";
      var7[3] = "java/lang/Void";
      var7[15] = "java/lang/Long";
      var7[29] = "java/lang/Boolean";
      l = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "session";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Session's name has been set to \u0001.";
   }
}
