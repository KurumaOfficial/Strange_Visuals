package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class FolderComponent extends MioType0758 {
   private static int protectionSeed = 1128056521;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] k;
   private static final String[] l;

   public FolderComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$1()};
      FolderComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      short var10000 = 24265;
      Path var10 = MioType0151.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3;
      LiteralArgumentBuilder var9 = var1;
      LiteralArgumentBuilder var8 = var1;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9, var10);
      long var10001 = 4812696884867188836L;
      String var11 = recoveredText$2();
      LiteralArgumentBuilder var10003 = MioType0758.literal(var11);
      Path var14 = MioType0151.m$$rzNqCbO04Q1wSexmQoq6dhokH7DAGdnQGVrVRDb8xeii9yytFJxVk0C696U8U06C9Tn7332aqTNVgEIEXqj4kXEwaer8CAfNA;
      LiteralArgumentBuilder var13 = var10003;
      LiteralArgumentBuilder var12 = var1;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13, var14);
      String var15 = recoveredText$3();
      var10003 = MioType0758.literal(var15);
      Path var18 = MioType0151.m$$SGwZn0rrrplXyCrt5SdK64G8c1EikGNZ6tkXb1q0UYo5X7TQeDkMDCfovHz5nKCrlj6BOFjISVL1K3GCq0TrigWenaM59RgLQ;
      LiteralArgumentBuilder var17 = var10003;
      LiteralArgumentBuilder var16 = var1;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17, var18);
      String var19 = recoveredText$4();
      var10003 = MioType0758.literal(var19);
      Path var22 = MioType0151.m$$52Aj4DyUmqdROOyvupNpb6kpq2nwwwKdHYnFrgbDjzbc2CqmVVNXVcnIPlJ8Nid21BnILFeD7TVH9jKpCawdnk3omsbSW5E1X;
      LiteralArgumentBuilder var21 = var10003;
      LiteralArgumentBuilder var20 = var1;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21, var22);
      String var23 = recoveredText$5();
      var10003 = MioType0758.literal(var23);
      Path var26 = MioType0151.m$$2sPgCsnTEtAjic5Bp0rIcAQ1mSDqe6bWPdDIv0M7J3HhVptQRhbUwKwP4XUTZLrr9ygVUMQyRv106IrWVk0qlgkKmH090rmxa;
      LiteralArgumentBuilder var25 = var10003;
      LiteralArgumentBuilder var24 = var1;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25, var26);
      String var27 = recoveredText$6();
      var10003 = MioType0758.literal(var27);
      Path var30 = MioType0151.m$$zlBWPI7IJb21LJUuBNw2NRSdTHDho2LCUhAxflAQQF6G3WkoERPGlmcUvRnbouvVPRkuxEvN6dt2xf9rlQIhJbXSaxIPorJgy;
      LiteralArgumentBuilder var29 = var10003;
      LiteralArgumentBuilder var28 = var1;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29, var30);
      String[] var31 = new String[]{recoveredText$7(), recoveredText$8()};
      RequiredArgumentBuilder var2 = MioType0758.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31);

      for (MioEnum0077 var6 : MioEnum0077.values()) {
         MioEnum0077 var32 = var6;
         String var43 = var32.getName();
         Locale var34 = Locale.ROOT;
         String var33 = var43;
         String var7 = var33.toLowerCase(var34);
         String var35 = var7;
         LiteralArgumentBuilder var44 = MioType0758.literal(var35);
         MioEnum0077 var36 = var6;
         Path var39 = var36.m$$HdjXM5DtoEmDSNvbKuVFt1ZWaOwCtcznQKymFIa7xDN7MOSDreEy6czWa6jCrMVKdssldEfMs2ZF7GY8Hvu7fZkWFskiikKA6();
         LiteralArgumentBuilder var38 = var44;
         RequiredArgumentBuilder var37 = var2;
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37, var38, var39);
      }

      Path var42 = MioType0151.m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f;
      RequiredArgumentBuilder var41 = var2;
      LiteralArgumentBuilder var40 = var1;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var40, var41, var42);
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ArgumentBuilder var0, ArgumentBuilder var1, Path var2
   ) {
      Command var4 = var1x -> {
         int var3x = 1973357782;
         Path var2x = var2;
         return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2x, var3x);
      };
      ArgumentBuilder var3 = var1;
      var3.executes(var4);
      if (var0 != var1) {
         ArgumentBuilder var6 = var1;
         ArgumentBuilder var5 = var0;
         var5.then(var6);
      }
   }

   private static int m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Path var0, int var1) {
      try {
         Desktop var23 = Desktop.getDesktop();
         Path var3 = var0;
         File var5 = var3.toFile();
         Desktop var4 = var23;
         var4.open(var5);
      } catch (IOException var19) {
         short var10000 = 31126;
         var19.printStackTrace();
         String var7 = recoveredText$9();
         MutableText var20 = Text.literal(var7);
         Path var8 = var0;
         String var10001 = var8.getFileName().toString();
         int var9 = (465449426 ^ var1 << 3) + 4406470 ^ var1;
         int var11 = Integer.reverse(var9) - protectionSeed;
         String var10 = var10001;
         MutableText var13 = MioType0941.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10, var11);
         MutableText var12 = var20;
         MutableText var21 = var12.append((Text)var13);
         String var15 = ".";
         MutableText var14 = var21;
         MutableText var22 = var14.append(var15);
         MioType0941.MioEnum0942 var18 = MioType0941.MioEnum0942.MID;
         MessageSignatureData var17 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var16 = var22;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16, var17, var18);
      }

      return 1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00a7l\u0088\u008c9\u000b\u009d",
         "\u00ff\u001e\u009e'\u0019)\u0014",
         "<\u001e\u0005~\u00a2G\u00ea\u00a7",
         "h\u00af\u0016\u00ban>w",
         "9\u00d3\u00e1\u009c\u00b8\t",
         "\u0005\u00a4G\u0084G\\.mA7",
         "}\u00c7H\u00d9(\u00be\u00ecK\u00d6\u00b37\"\u0001T\u00c9Or/\u00a8a\u008f\u00c5",
         "\u0086\u00e6\u00ba\u00f4\u00c5\u001e\u00dc",
         "\u00c8\u009be`\u008c\u00a9#",
         "7\u00d1\u008e\u00d6n\n"
      };
      c = var0;
      String[] var1 = new String[10];
      d = var1;
      long[] var2 = new long[]{
         6624428626587321677L,
         -7200933759899216381L,
         -3809603058635400437L,
         -2607605776338485999L,
         -5283996585695593287L,
         7154982524109709368L,
         -1107529326005350737L,
         5118212939629280740L,
         -1484023662138336643L,
         4089002365628082293L,
         -1976085039568562698L,
         -1784529315601305016L,
         -7504591086556793980L
      };
      e = var2;
      Integer[] var3 = new Integer[13];
      f = var3;
      long[] var4 = new long[]{3338621845979382496L, 6374165527184857431L, 3162226922949238401L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "\b <rW\u001a\u0006){zP\u0001K(6;{6\u0012\u0000wsuC*(W,R2\n!CypMS\u0002vtG$\u0017rek\u000b\u001b\u00076zIw0+#tX|:'rgu|:=\u0001uu_&\u0016$FX\u007f\" 2{'s<4'y^tBW\"zI\b,\u0011\u0015XsY\u0013Q\u0010%Rr\u00101|WR\u007f",
         long.class,
         int.class,
         "1-\u000bJ\u0006F8#\b\u0003EK +\u0001\u0005\u000f@70H\u0006\u001e@>&\u0003\u0016Eh %\u0013\t\u000eG&\u0000\u0013\r\u0007M70",
         "\u000b6{\u0013t\f\u00028xZ7\u0001\u001a0q\\}\n\r+8~v\u000e\u00058xY",
         "G]F(_yIT\u0001 Xb\u0004ULau^\u0013k\u00050Lo[\b/\u0015\u0003b|\u0000\u00105Q{iO##p}\u0012\u000f\"\u0003e\u007fRJ0\r^U\u001bBX\u0017sq[U\u0004\u0000Srr\f\u001c=\u0006Aib]+NL^j?\u001df'\u0018i^!Ayi\t\"(|fys\u0010\u001dd@Lq%?_Aaa\u0010)b",
         "\rk+IKb\u000eesN\f`\u0002$\rI\u0011d",
         "1|\"k C?uec'Xrt(\"{o8*F1\u0001J.+o^0u\u0012W90-M\u001e\u007fBI\u0013\u0019)uKo!\u001d\rUXo\u001f\u001f8lUe\u0005H:IOr\u0000z\u001dLXw9I\u0014~t?\u0019\u0015\fu~`\u001bb\tw~H3B5K50.F\u001b{jr\"~\u0010t5j\u0004n\u0013\u007f?@y",
         "s\u0014K\u00051sx\u001bZJLkk\u001cS\u0003",
         "Wd\u00179QNYmP1VU\u0014l\u001dpiIykt\u0001zvRTR\u0001YWIN\u000f\u0000\u0000mQlP\u0006@Ju{\b\u0002ie\u0002Gq\"mMQcp\fkK\r`|\u0018\\b}4|f\u000bET@U-VRWG~\u001b\b\u0019YWU;A\u0010\u000eYX't\u0011cH}\u0003bnmynaim\bNl=\u0000",
         "\\I5*V7UG6c\u0015:MO?e_1ZTvfN1SB=v\u0015\u0014VR=vZ4~T?qV=QR\u001aqR4[C*",
         "\u0010)O\u0010dV\"\nA\u0019#^%\u0011\f\u0018n\u001fy&FF\u0000\f\u0003\u0003PG)c2<l;\u007f\r/\u0004`\u0013\u0004t\u0011PW\u0019\rR#Ts9\u001eR\u001dVF\u0000\u0013X\u0007\u0001D%\tO\u00023c \u001eJ;\u0000j\u00122\u0002\u001b\\r\u00198]\u0019+w\u001b8u1\u000bK's\r,\u000fe\u0017,O 7n\u0018sW\u0006'm\u0013y}{^",
         "\u0004\u001a69$\u000bq:=65D\f\".1<\rd",
         "NlSm\\EGbP$\u001fH_jY\"UCHq\u0010!DCAg[1\u001fxHrK*COIBL$DGHmJ\u0001DCAg[1",
         void.class,
         "9\u000f=\u0005\fI'\u0007'JnS0\u000f'\u0001",
         ").\u0010I\u001b\u0004).\u0007\u0015\u0017\u000b3e\u0007\u000b\u0017\u001e4\u0014VR@\\",
         "@\r\u001411P@\r\u0003m=_ZF\u0003s=J]7U-i\t",
         "\u00013C.\b8\u001c&\u001b\u000bC*\u0000&Z?",
         "(\u0007\u0017\u000eX\u001a-H'\u0006\u001a\u0016",
         "N\u001b/?\u0010\u000e@\u0012h7\u0017\u0015\r\u0013%v!WJ\tp\u0005.9MMb\u001eH;rLy9#Rz63\u0004M8tNE\"1.OJk<\u000e6d,w \u001f7O6t\u001a/#\u001a05;/\u0014a(1\u00186UO\u0019p\u0015\u0016Sy\r24\u0001.\u0011\r2'\u0001\u0006ZJM#\u0015)Q1j\u0005?\t\u0012\u0010M64",
         "\f7\u000byj\u001d\f7\u001c%f\u0012\u0016|\u001c;f\u0007\u0011\rHc1M",
         "R>=W\u007fX\\7z_xC\u001167\u001eN\u0001V,bmAoQhpv'mnikQL\u0004f\u0013!l\"nhkWJ^xSoyTa`x\teHpaS\u0013fr@u\u0006\u0015'S@B}\r#pY\u0003S<b}y\u0005e( \\nx\r( OnPFo_Kz\u007fM\u0014xmP_\u000e5_^[\u0013R\u007f7n^n\\\u0001&TBYV3x[~^J\u001dJk{sM\u000fu\u000esB\r\u001fPkbsQ+rJav|<^K%^K.I\nc\u0006H8I\u0003AZr\u0018Jp&dKlfSAUZ\u0014@CGon\t~tu\\e(^UGCl=eI!\u0000q\u0019zw",
         "E7nQ\u0011\u0005N8\u007f\u001ev\u0007[3\u007fUM",
         "F\f\toYdCC6A2uO\b\u000fz\u001ebB",
         "\u001eFk]\f\u001ekf`R\u001dQ\u0016~sU\u0014\u0018~",
         "q1tI\u0014\u0014z>e\u0006u\u001aq5a\\",
         "XQ[\b\t\u0003\u001a\u0004\u0002\u0018w\u0016\bB}\u0011\u0012\u0014e\u0003_\u001aG\u0012\u001b\u0007\nI\u0014y",
         "SH8B)D\u0011\u001daRW[B\u000b\u0018^5n+\u001a\u0014N0s\u000bk\u0003t)T-Z\u0006|+\u0007<x1u(u\u0012L*T\u000e}\u001fB\u0016s>\u0001\u001ek\u001e\r\u0012y5k\"_\u001aOPL*m>\u0000\fl\"w\t}\u0002\\#V;s\u0000b#\b\u0005pQh\t\u0002\u0017@\u0013\u00186`4a \\;S6]-nf2kQ\bH>V:\u0003TEX",
         "G%2S@Y\u00115fJ'\u0018\u001d1i#\u001d\u001d@,h\u001eK\r\u00145\u000f\u0019^Y\r;2ON\r\u0014\\",
         "7)\u007fj\u001f\u001b,&`i!\u001b00f3M)aw:k\u0019~`(ddJ\u0000d}77!\u00152*\u007f)AB>.:T",
         "q4\u001dXKO'/F\nt\u0014f~\u0012%\u000fJ\u0017\u000f\u001a+=\u0003\u0001-\u0006\u0007D4+-'5\u000e:5\f\u0007\u0001\u0010\u0016{\u001f9<\u000e4-lJZ5\u0014\u00175\u0019\"O*\u0012\u000f\u0006\u0001K ./\u001b\u0017;\twb?_\u000b86)\u0001%?>v\t\u0003\u001a:\t$8\u001e\u0007:3\u000e\u001179\u0016?{.#U\u0017\u0003\u001b\bKeH\u001e,=\u001d\u0001\u0019Lp0{\\\u001a\u0018w7\u0019\u0017\u000f\u0001zRB\u000b\u001dL/0\t\u001e\u0004AJ",
         "|7B9\u0001\u0013-e\u001e4g\u0018-$j7\u0003\u001a\u00061A;gK/>K0\u0003\u001a}bFV",
         "+T9\u001aqU}Dm\u0003\u0016\u0005a@o\u0017j\u0005j->\u0016)\n!M?\u001bn\u0003\u0011\u0017}Wf\u000f,Am\u0003\u007fh",
         "\u000e\t\\!y*^F\f6B9\b\u0004+\"95\u0019\u001f\u001fO)'^\u0016\\3yh\u000e\u0001g",
         "em;G\u0016L2th\u0003oG:w5\u0002\u0006G[6<\u001a_H%2iI\f#d:9@\u001eR#m:\u0002o",
         "Z\u001bm\u001eo8\u001cQ?l_G\u001cp\u0002\rfl\u0007\u001c\tQ4}$~\u0017STZ\u0003E(\t5>$F!\u001d5Z$\u001b3%Vr:qn\u0013TJ)H8\u0011iAZKo\"`M\u0003n) wZ\u000b|\u000f4v\\4\u0010\u0019(hC[C)\u001ec?'F\u000e<Km]p\b,fI#Qj,}c(aS\u00161x\u0007B3\u0015dzd\u0018=\u00050f\u0006S(\u001c=\u0003",
         "`\u0002G\u000e.91P\u001b\u0003H!;#@\u0005%]0\u0001E\u001b0e3\nY\u0013H",
         "l\fDg\u001a\n:[@y\"\u0002-\u001cbWs\fS\rXKD\u0006aSWwC\u001aOagrn\u001d]^\u0002z_]M{gkn\u0001yYFhk,nuG,C\u001b|b\u0006j\u001b\u0018jb\u000fHG\"Ja|/y\u001b>M_HH\nFkONr>[Ux|A5zuYN^<oNE(\u001d!KQ{\u0017H\u0002x\u000e\u0000rS\rg\r>zE\u0018h]]-\u0018[:0PzA\u00170\t\u0000vR\u0007\u0001Y\u0003kM\u0004>SD|Eg",
         "E4F{e:\u0007a\u001fk\u001b>\u0011?[f`@G$W:*-\u0004kL4\u001b",
         "<Cey\t\tl\f5n2\u0012/_8\u0017^\u00193H&/]\u0012/@^~\u000f\t8QatH\u001e02",
         "I4A5RO\u001e-\u0012q+E[~X{L\\;\ngxix\r\u000fdT\u0011\u001d.\b]cuQ.>]KtO\u001d>~HU\u001c\u001b\u0018CCap\f2\u0019[SK\u0018\u001cMnW^52Gs\u0016Z1.\u001f1V\u001a\u000b\n\u0018USm\u000f)\u0018Eo[\u001d.GgEj3;\u007f0nqJmOqFN\u0006\u001fp\nKC\r7OvGG\u00108\"c\u0016\\\u00181\u001diQK\u0010R",
         "(R:\u001e\u0012\u0018|\f;SkR*\u0012<X\u0010EGU?KVM%\u001e*R[(~\u00028\u001f\u000eJ5\u0017!\u0012k",
         "iR/`05>K|$I?{\u0018\u0010\u001f\u00181\u0005\t*\u0003/;7W%?('\u0019e\u0015:\u0005 \u000bZp24`\u001b\u007f\u0015#\u0005</]4 \u0000\u00118q5d(&*ft\"p%<f}\u0000,\u001f\u001ce\u000eg\u0012&hI-\u0000#7\u0010o=\u0006\u0019\u0003\rQ\n4*\b,q+\u00065\u00019J7`v\u001c\u001dU\t_)9-Q!#%=0^Ln)bf\r%\")1-4",
         "5\rz=j\bc\u0016!oUS\"G@@\u0004]\\Vz\\3Wn\bu`4K@:Ee\u0019LR\u0005 m(\fB E|\u0019Pv\u0002d\u007f\u001c}a.e;4Js9$}lIe9-_0sE:^8\u000eJ1\u0016}_?[I0mY\u0005oT\u000eZk6du.{Y)m`\u0015g?jpD\nY\u0000oO3\u001b{=9_g\u0002\u001c:,\u000b~\f!l<_gk o3Yh\u000fq=oT\u000e\u0002!|:U1\bfk26",
         "Af-p\u000e%\u0016j)5s Gu+n\u001f\u0012\u00106u8HE\u0017m)9\u0018;\u00138zjs.Eo2t\u0013yIkw\t",
         "?o^p[g i\u001c\u007f##%d\b<x'6n\r\u001cY24hn)\u001e'0fQ#Y08\u0005",
         "\u000bn\u000fm1\u0012\u000f;\\>Z\u0010QN\n\"7\u0016}c\u00160Z\u0005Uj]#k\u000fFe\u0012]g\bT:\u0006#c]\u0007im",
         "*2}gY\"|eyya*k\"w*8\u000f{J<w\u0007\"6?~z8 \u001bteH&>+LAT\u001e\f\fVEV\u000e\u00126>_V'\u000f\u000bve.0\u000b\u007fT8N\u0010\u0015&rJE\bu\u0016wBLP\r\u001b57sY.\"r;i\u001b*}4Ks&%\u001b\u007f6q(\u0013\u001a7el\fs\u000bA|\u0017\\+%>liX~vm\u0007.\u000f&zkee\u001a?w\u000elx\u00076:n;t\u0003sG",
         "\u0012\u007f8\u0010UyEs<U(|\u0014l>\u000eDN@(nT\u0012\u0019\u0013u'W\u0016|\bz8T(r\u0016v'\u0014H%\u001arbi"
      };
      k = var6;
      String[] var7 = new String[50];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[14] = "java/lang/Void";
      l = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "folder";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "openfolder";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "spammer";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "killsay";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "textures";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "sounds";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "shaders";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "configs";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "presets";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Failed to open folder ";
   }
}
