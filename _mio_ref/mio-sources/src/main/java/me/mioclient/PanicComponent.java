package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.collection.ArrayListDeque;
import net.minecraft.util.crash.CrashException;

public final class PanicComponent extends MioType0758 {
   public static boolean m$$OyX2E5PYYoSaRHDncmi6mVgv0l9ulBum2YkJ5DjJ8aGvVpoSJP3hnmktlQjahWJ52VlOuyeLaGrhk7qaNiyM12S8uOS8KteAx = false;
   private static final String m$$GG1jveGPKTO9fBR5cKTYlcP444LevIMLaz27VLWtpGglBsI6fayOnbHDSTNLaAgqHVshqA3JYmADcy1ogzxTuIuvat1h4EIxB = "\u3164";
   private static int protectionSeed = -712972005;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] i;
   private static final String[] j;

   public PanicComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      Command var3 = var1x -> {
         Runnable var3x = () -> {
            MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            BooleanConsumer var10003 = var1xxx -> {
               if (var1xxx) {
                  int var3xxx = -1353237749;
                  PanicComponent var2xxx = this;
                  var2xxx.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td(var3xxx);
               }

               Object var5 = null;
               MinecraftClient var4x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               var4x.setScreen((Screen)var5);
            };
            String var1xx = recoveredText$1();
            MutableText var10004 = Text.literal(var1xx);
            String var2xx = recoveredText$2();
            ConfirmScreen var4 = new ConfirmScreen(var10003, var10004, Text.literal(var2xx));
            MinecraftClient var3xx = var10000;
            var3xx.setScreen((Screen)var4);
         };
         PanicComponent var2x = this;
         var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
         return 1;
      };
      LiteralArgumentBuilder var2 = var1;
      var2.executes(var3);
   }

   private void m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td(int var1) {
      MioType0151 var10000 = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
      int var5 = ((-2125359064 + (protectionSeed - var1) >>> 6 | -2125359064 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var7 = Integer.reverseBytes(var5) ^ protectionSeed;
      MioType0151 var6 = var10000;
      var6.m$$811cbq2DSULo3HBpVFCpUjhH3GZPt4PpbTgxcq2elQzhLChUFSsSnngf8YvaCS4Df07chMfdcXj6J5ey5BOAFCfZJiZioE0FE(var7);
      short var33 = 11252;
      m$$OyX2E5PYYoSaRHDncmi6mVgv0l9ulBum2YkJ5DjJ8aGvVpoSJP3hnmktlQjahWJ52VlOuyeLaGrhk7qaNiyM12S8uOS8KteAx = true;
      int var8 = (-1548574988 ^ var1 << 3) + 13992169 ^ var1;
      int var9 = Integer.reverse(var8) - protectionSeed;
      String var2 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var9);
      int var11 = (-1201865042 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      String var10 = "\u3164";
      MioType1681.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var10, var11);
      ModuleManager var12 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      List var13 = (List)var12.getRegistry();
      Iterator var3 = var13.iterator();

      while (true) {
         Iterator var14 = var3;
         if (!var14.hasNext()) {
            InGameHud var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.inGameHud;
            ChatHud var22 = var21.getChatHud();
            ArrayListDeque var34 = var22.getMessageHistory();
            Predicate<String> lambdaLocal24 = var1x -> {
               String var3x = var2;
               String var2x = var1x;
               return var2x.startsWith(var3x);
            };
            ArrayListDeque var23 = var34;
            var23.removeIf(lambdaLocal24);
            InGameHud var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.inGameHud;
            MioContract1568 var26 = (MioContract1568)var25.getChatHud();
            List var35 = var26.getVisible();
            Predicate<Visible> lambdaLocal28 = var0 -> {
               MioContract0492 var1x = (MioContract0492)(Object)var0;
               MioContract0492 var2x = var1x;
               if (var2x.getSignature() != null) {
                  MioContract0492 var3x = var1x;
                  MessageSignatureData var4x = var3x.getSignature();
                  ByteBuffer var5x = var4x.toByteBuffer();
                  if (var5x.getInt() < 0) {
                     return true;
                  }
               }

               return false;
            };
            List var27 = var35;
            var27.removeIf(lambdaLocal28);
            InGameHud var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.inGameHud;
            ChatHud var30 = var29.getChatHud();
            ArrayListDeque var36 = var30.getMessageHistory();
            Predicate<String> lambdaLocal32 = var1x -> {
               String var3x = var2;
               String var2x = var1x;
               return var2x.startsWith(var3x);
            };
            ArrayListDeque var31 = var36;
            var31.removeIf(lambdaLocal32);
            return;
         }

         Iterator var15 = var3;
         Module var4 = (Module)var15.next();
         Function<Keybind, Keybind> var10001 = var0 -> {
            byte var2x = -1;
            Keybind var1x = var0;
            return var1x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2x);
         };
         int var18 = ((-1935537921 + var1 >>> 15 | -1935537921 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         Function<Keybind, Keybind> lambdaLocal17 = var10001;
         Module var16 = var4;
         var16.modifyKeybind(lambdaLocal17, var18);
         Module var19 = var4;
         if (var19.isToggled()) {
            Module var20 = var4;
            var20.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"\u001c\u00ed\u00c6K\u0012\u00fdsy\u008a", "\u00a9\u00b0%2d", "\u00a1L\u00a7EtN\u00e3U05C\f \u00e7\u0080\u00d6\u00adW"};
      c = var0;
      String[] var1 = new String[3];
      d = var1;
      long[] var2 = new long[]{
         3298494934781661947L,
         4075240945630574541L,
         7799810577876445547L,
         1596855075831601696L,
         -3103093865536915980L,
         985515830286564369L,
         6444809226085164936L,
         753054267814907838L,
         -859651792268323016L,
         5370361131407264018L,
         -4391717214036141960L,
         6533337340971893186L,
         -6533081148239682543L,
         739743259857223770L,
         -2372293116183390220L,
         -760008029604463014L,
         -1714957405290507201L,
         -1890104545391848579L
      };
      e = var2;
      Integer[] var3 = new Integer[18];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0013\u0018VG~J\u0018\u0017G\b\u0003R\u000b\u0010NA",
         boolean.class,
         "`f*`\u0017j`f=<\u001bez-=\"\u001bp}\\izL:",
         "~eN\u0005t\t}k\u0016&#\u0013qFM\u0002<\u0002f",
         "LP\ry6\u001eBYJq1\u0005\u000fX\u00070\u0018\u0000y{wy\u0010<YGZA>\t\u0019\u0002Ie)@c\u0001Pf,:\u0015mlN7\u000bEYhn\u0019\u0005ta{~4;\u0019SPC-9qFMn;2\u0016cHZ\u0012'CvYm\u000f\tlSi|\u0012?Ogp\\\u001d\u0001\u0019DKY.CVclb\u00174i@wC\u0017",
         int.class,
         "\b\r$\u000fi\"\b\r3Se-\u0012F3Me8\u00157b\u00142z",
         "\u007f\u000f\u0001tP*\u007f\u000f\u0016(\\%eD\u00166\\0b5@h\bs",
         "(]fFQD(]q\u001a]K2\u0016q\u0004]^5g!Y\f",
         " \n\u0015\u0001N\\ \n\u0002]BS:A\u0002CBF=0U\u001c\u0014",
         void.class,
         "{\u0015;\u0011T\u001bu\u001c|\u0019S\u00008\u001d1Xx7a5p\u0010vBY\u001dPOQ3y\u0014D\u001asL 7q\u0017D%dGb\b\b\u001at\u0003}*t1X\u0016s;\u007f;TG`\u0016\u007f;N4r\u0016\\'e\u0011A;|#S\u0007|Dp=G\u0012~=wC$\u0017}*\u000b-b _\u0010Z\u0012\"%\"1q\u0011BIP1|",
         long.class,
         "\u000br%\u001cX\"\u0005{b\u0014_9Hz/U`%%}F$s\u001a\u000eB`$P;\u0015X=%\t\u0001\rzb#I&)m:'`\t^QC\u0007d!\ruB)b'QvN=U\u000e!\"NC\u0002)\bVg\b_>\u000bQL>\u0001u\u0005Ag\u001eH|ROj\u0002}}?^O&k\u00021o\\D`\u0001TX^\u0018\t",
         "m\u00135z6Kf\u001c$5JRi\u001c\"ytB",
         "\frCAg\u0004\u0012zY\u000e\u0005\u0018\u0015g",
         "iA#YTywI9\u0016\u001cymC!Q\u0015b-p']\u001ee`A!]",
         "$(*\u001bW\u0011$(=G[\u001e>c=Y[\u000b9\u0012f\u0003\bK",
         "l\u001c.UOtr\u00144\u001a(uc\u000f9@\u000es",
         "\t\u0001%TI>\u0002\u000e4\u001b(0\t\u00050A",
         "[\fv\u0017;`U\u00051\u001f<{\u0018\u0004|^%l\u000e>a\u00144dD\\.\u000f*~\u000e9a\u0016!gA?\u001a\u00000bZ\\2;gZB a\u001b'Hc+<\u001d'9n\u001ej)\bCT\u0004/\f\u0014U\\\u0003\n\b\u0004Z]\u0004\r\u0011\u000b=z'=*3;d$<)\u001diE>+\n*df\u001f7\t0^t;\u0014\u00125",
         "kC\tu neJN}'u(K\u0003<3@prM)yxAUe`}gmutL\u001awjUWK\u0001gsM]^:MMN\u0016m:rc\u0013Qz(GqhL_\"Mo\u001fu[\u001eUirhk\u000eisd\u001fo\u0019vAo\u0016y\u001ff4SsT\u0011whWCjqK6D~a}9>aei\u0013",
         "!\b\u0003\u000f\u0018M?\u0000\u0019@uW'\u0005\u0010\rBQ$\u0007",
         "(~&^nv&waVimkv,\u0017uO?w9KS\\2|<]4{\u000b-8F_@3j<\\F)v#xy@h\tmL\u00030N2ZM_vP\u0007Q1Ap|,Cp]Ls,j0bS*(h?VMu\b/odlv/IlTq}tpYvWKs)L\u0003^ 2Taes",
         "&]\u001b\u0006Q\u001d(T\\\u000eV\u0006eU\u0011Oy\"x\tw-P\u0010\u0019\u0000{.\b\u0011%oL\u0003VA>\u0001A'o\u0011\u0007TW9\\\u001e~P~]B<%TQ\u0013\f&\bWW\u0019\rD\u0000WM\u000fV\u0019\u0003u{9V\u0007s\rD\frG(s\u0002;\rB:k\u0002!{\u0002syZ*j\u0001\u0013LX(]F|T\r=`",
         "r[PlD?r[G0H0h\u0010G.H%oa\u0017p\u0010",
         "{\f[v\u0018\u0012{\fL*\u0014\u001daGL4\u0014\bf6\u001ckM",
         "h\u0004\u0007\u001d!Ff\r@\u0015&]+\f\rT<yB\u0018BA\u001cSjT\u007f\u001a\u0005O4#\u007fF\u000eGv\u0013\u001e>x\u001cL7a &zp\u0003C\u0013\u0011kJ\u0017\u001a\u0015\u0010~p\nn#\u000b~U0l;\u0001\u007fc$y\u0017;\u001cm\u000b\u007f<\u0011\u0019B\"\u001e:1Lj\u0005e?\u0019\u001f_\u0007~\u0017;NU\rZ\u00132ak\u000fL1\u001f",
         "\r-+\nMT\u0006\":E*V\u0013):\u000e\u0011",
         "\u001c\u0005A:\u00152\u0012\f\u00062\u0012)_\rKsH:\u0006\u0004!\u0015\u0015\u0004\u0012S_=\u001b3F\rZ\u0011N%\",!b2\u0017\u000b.\u0005\u0018=n3Y--\u001094\u0014\"237)85:\u001a\u0016&\f\n \n\u0004\u0012\u0013V10\u0010\u0016&8c,e;$\u001a\u000e=>=\u00196'&\u00168\u0016\u0017'(\b%T\u001doK\n\u0007\f\u000e4%",
         "\t\rO\u001f\u001c\u001c\u0017\u0005UPT\u001c\r\u000fM\u0017]\u0007M*L\u0010Q\u001d\n\u0003W",
         "VRlc1HX[+k6S\u0015Zf*!unN2^=lm\u0007rJ6O\u000ffti\u0000a|v\u0013|iw\ts\u000e?a\u0017Pe5@\u0014\u0015yP/]\u000fL\bX\u0001T\u001a}LO\u0006W:HVSwT5aN\u0007.<.~Zm{ZlQjPzl\u0000mp\u0001qb4\u007f\\P\u000eW\fbMq\t7\"",
         "Z)g\u001ab?S'dS!2K/mUk9\\4$Vz9U\"oF!\u001cP2oFn<x4mAb5W2HAf<]#x",
         "\u000ePrBLA\u0007^q\u000b\u000fL\u001fVx\rEG\bM1/NC\u0000^q\b",
         "\u0016-Q\u001f \u007f\u001f#RVcr\u0007+[P)y\u00100\u0012S8y\u0019&YCcQ\u0007%I\\(~\u0001\u0000IX!t\u00100",
         "#\"?OUN-+xGRU`*5\u0006VU\f3]QRO\u007f.wx\u000eG>-A\u0014r\u0011*\u0011pXNp\u001arf\u0016Q{(!YszL\u001d\u0011}IEj\"\u007fBKxf|3A{jY\u001d\u0000b\u0010EX\u0007>FP\u007fJ6?d\u0016Ed\u001a+PfvO\u001f.zpMw\u0001) uud\u0003\u000eaH^",
         "P\u0002E3\u0001$ZTN7?8T\bS-R\u0003Wm^b]$\u0005\u0003^+T;9T\f*\\{\u0004\r\u000flAB",
         "\u001cbu \u001b\u0002\u000e>(4p\t\u001atjJ\u001c\u000e\u0016yyp\u0014^\u00079\u0016",
         "\\:r,K+\\lex7~\r)l\"[L\\n0z\u000f\u001b\u00008i:QuQ.6E\nvQk59H~\u001f+\f",
         "QVbQ|y@\u000f?\u0001Ar\u0012\u001eeVpYC\u000e6{&hzp9r\u0002Hb_\u001bV{X|\u000e$R,)C\u0002>T\u0000]ep\u001a^'Zec$A\u0007fAC5|+V\u0003W;\u007f<w_|\u0012o*lLh2H\u0006G\u000fl8q\u0018X\u000fW\u0016\u0000\u001cSQN4i\u000bO\\\f\u001d_>^f{ 1~*[L\"R+n\u0005TY",
         "\n[,k\u001ak\u0017Y+/|wCM|?5y\u001d\u0007\u0001:2-1\u001a<\nEs\u0003,\u0012j\u001fb+\u0002\b\bMQ\u0015:\u001d\t\u001b[7X\u0012\u000f?o,\u001c\u0012)F,\nZ5\u001a?|\u0002Y\u001d&\u001e\"\f%.6\"P\u001e$'\u00046y2+)\u0011E[$Q(2\u001a/R0/g1r5\u0019,\u001cB,V= VGv\u0006\u000b.8\u0001tV\u001eLiAw\u0011\u001a/<\u0005)\ta",
         "o\u007fCK:Mt=]\u0014^Vt\u0018^\u00151Sb(9CfNl}\u0004\u001ae\bqD",
         "f\u000f\n~GLcZ\bu$Z0O-.KS4O\u000b5I5dK\u0012v\\D4X\u0004~$",
         "\nk\u0014l%)K8\u0011+G(]+0v;G\u000b3\u0018z%)M1HoG",
         "h,O\u0012\u001b\u001d'o\u000f\u0016!~\u0013/n!@G84\u0002*\u001c\u0015)\u0017`4\u001eu\u000e0[\u000bD\u0014j\u0017X\u0002P\u0014\u000e\u0017\u0005\u0010hw&\toM^u\u001e\u001aV\u001b\\H\u0015iULoA\u00190p\nmV\u000e8b,yW\b\u0007\u000e:eI\u0017h]\nSBk\u0014X-qj9nn+aG\u001d\u0010OIa\\7\u001b\u007fp\u0011@/+N\tYC(h?KEE=5Q\rG\u0015(W",
         "\u0004G(\\c\u0018\nNo\u001f\u0007@\t@sAkr]\u0003/\u001d\u0007D\rAj[:\u001dY\rc&",
         "\u0006\r'J(_\u001e\u001c4TDA\t\u001d0H?VdX9[.Y\n\u001e;\u000b;;_\u00074X&U\u0019\u0005dMD",
         "7\u0016Er6\u001dm\u0019Y9Z\u0011x\u0004\u00150c\u001f>Q\u001fE\u0001)\u0010O\u001eI\u0010\f\nfnq\u0007\u00164h\u001eF\b,(\u0014}q0(;XNp`\u00190qWi\u001e?4ukR!/2NJgj%*AnRf8:\u0010\u001ab:1:DNY8J\u0016\u0015Hxg>\u0013akB4&\u0016Iwh=9lfh\ta\u0010=BGg'\u0012mW%6g\u0011*SFc#O2(",
         "\"\u001d\u000eO\u0017\t(K\u0005K)\u000e7\u001f\u0005FU\b1r\u0014IJ\u0005 \u001f\u0006\u0015\u0017\u0011K",
         "`\u0013&4Oni\f~1&;}Y\u001f\u001ew5\u0003H%\u0002@?1\u0016*>G#\u001f$\u001a;j$\r\u001b\u007f3[d\u001d>\u001a\"j8)\u001c;!o\u0015>0:eG\",'{#\u001f!:'r\u0001C\u001b\u001a$\u0001f}\"n\b\"\u0001L3\u0016.2\u0007v\u0007\u000b\u0010\u00055E\f*0$\u0007Z\u0005?\u000b8a\u0019\u0018\u001b\u0014\u0006^Od8\u001195Kf>\u0014Ca\u001b;/\u000e 4_e7u",
         "O\t\u001fO\u0006\u0003\u001e\u001f@0\u001b\u0011F\u001e\u0006K?\fS\u0004zP\r\bP\u0002\u0014\u0001\u001bW/]BI\u0003T\u0012\u0004A\u000f\u001em",
         "3N\u00050\u001b\u0016+_\u0016.w\b<^\u00122\f\u001f\u001bQ\u0003%\frjD\u0016\"\u0015\u001c,FF7wI5I\u0015*\u0019\u000f7\u0019\u0000H",
         "{:C(q^'u\fz\u001dE0hH6z\\P\u001cw5_xf\u0019t\u0019'\u001dE\u001eM.CQE(M\u0006BOv(n\u0005c\u001cp\u000eS\u000eWpg$\t\u0016eKs\n]#a^^$W> ZZ8\u000f|`\u001a`\u001c\b\u0018emd?\b\bY[v8W*sjX-o}Xq!{_<pNm\t`G&Du.P)`F%;2 cQs(L|,\u001e!D",
         ",[b\u001e\u001cT\u007f\u0005*Wb@*P?[\u000f{)52\u0014\u0000\\{[2]\tCG\f`\\\u0001\u0003zUc\u001a\u001c:",
         "\u001e?>+l}\u00134!l\f%_y\u001e3~\r=\u001f'\u001bO9/\u0018\u001d*o'\u001f,$\u000bS)?\u000e$\ng\u001b\u000f6)-4\u0007*k\u0014,M!\u0014o\u001c\u0012k0\u0003d,-N\u000f\u00167/\u0018i\u00005\u000b=0F?\u00022\u0019\u0013^\u000b\u001c''2H*Nm7;b\u000fO.\u00028V>\f3v\u0015520\u00154T7$\u001a?$:q&J*F4a%\f3(ewzs",
         "C\u001cg=w%HEa8\u00150@X\u0007mz>VX'q\u00151L\u001a0\u007f~0NA$\u0000",
         "m_K\f\u0016c=L]\u0004nw9[OR\u0002Eh\u001b\u001e\u0004R\u0012n\u001bJI\f|/HO\u000en",
         "\u007fFA|'f'P_aZfsAe|!htYV\u001d3fo]\u0005{90dY;",
         "l3v\n8+~o+\u001eS&n.S\r#:\u0007l-\u00190\u007f:5._-F",
         "A@F\u001bn|\u0018\u0014\n\u0012\u0013$MU[\u0005\u007f\u0016\u0019\u0019\u0003S\u0013*N\u0013\u0000\u001c}y\u0010[Ib",
         "\u001f{\u0010\u0016*{\u00049\u000eINd\u0018,\u000bI?B\u00121\u0000F(m\u007f#\u001a\u001d+`C,\rZ*\u0001D$\u0003M,o\u0002&SXN>B%\u0014\\-k\u0006{\f'",
         "\u000f1?uTJQ'?98Z\u001a0=zDZ\u0011]0iXT\u0010!3wAYj;0dS\u0006U>9l\b7",
         "$'\u0004<g;e~\u0019;\u000b5wc\u00009g\u0007#\"Xa\u000bn|e\u0004?soay\u0000^4m\u007fa\u001b=a)!y`",
         "}754K\u001ep<*s+F<q\u001d\u0004q[|\u001fq,lIM\u001b\u000f\u0019wA\\ *9gF.!54wfo\u00184\u0016{\u001f@\u001ar)\u0017M_$t.is!=\t\bbxW\u0000s\u001bS\u001a|,\u0017\u0015KlL 5sqx@\u001c\u0007\fURH\u0017}%\u001bj/\u001b+\u0012EmI\u0011.'tzM\u001b\u0007KKNu\"+%\u001aX*]v/BIr30-\u0012\\\u0010bp.UXs74pM#"
      };
      i = var4;
      String[] var5 = new String[64];
      var5[1] = "java/lang/Boolean";
      var5[5] = "java/lang/Integer";
      var5[10] = "java/lang/Void";
      var5[12] = "java/lang/Long";
      j = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "panic";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Unload the client.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Continue?";
   }
}
