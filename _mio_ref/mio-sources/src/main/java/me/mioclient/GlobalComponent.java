package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class GlobalComponent extends MioType0758 {
   private static int protectionSeed = 41857792;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] i;
   private static final String[] j;

   public GlobalComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$1()};
      GlobalComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$2();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$3();
      BoolArgumentType var4 = BoolArgumentType.bool();
      String var3 = var10002;
      RequiredArgumentBuilder var25 = MioType0758.argument(var3, var4);
      Command var6 = var1x -> {
         String var10001x = recoveredText$3();
         Class<Boolean> var5x = Boolean.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         Boolean var6x = var3x.getArgument(var4x, var5x);
         boolean var2x = var6x;
         BiConsumer<Module, MioType0042> var17x = (var1xx, var2xx) -> {
            if (!(var1xx instanceof ColorsModule) && !(var1xx instanceof UIModule)) {
               if (var2xx instanceof MioType1595 var3xx) {
                  boolean var5xx = var2x;
                  MioType1595 var4xx = var3xx;
                  var4xx.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5xx);
               }
            }
         };
         int var9x = 1714437739;
         BiConsumer<Module, MioType0042> lambdaLocal8 = var17x;
         GlobalComponent var7x = this;
         var7x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal8, var9x);
         if (var2x) {
            String var10x = recoveredText$7();
            MutableText var10000 = Text.literal(var10x);
            MessageSignatureData var12x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var11x = var10000;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11x, var12x);
         } else {
            String var13x = recoveredText$8();
            MutableText var16x = Text.literal(var13x);
            MessageSignatureData var15x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var14x = var16x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var14x, var15x);
         }

         return 1;
      };
      RequiredArgumentBuilder var5 = var25;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var10001;
      ArgumentBuilder var10 = var7.then(var8);
      LiteralArgumentBuilder var9 = var1;
      var9.then(var10);
      String var11 = recoveredText$4();
      var10001 = MioType0758.literal(var11);
      var10002 = recoveredText$3();
      int var12 = 1036831949;
      int var13 = 1084227584;
      float var15 = 5.0F;
      float var14 = 0.1F;
      FloatArgumentType var17 = FloatArgumentType.floatArg(var14, var15);
      String var16 = var10002;
      RequiredArgumentBuilder var27 = MioType0758.argument(var16, var17);
      Command var19 = var1x -> {
         String var10001x = recoveredText$3();
         Class<Float> var5x = Float.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         Float var6x = var3x.getArgument(var4x, var5x);
         float var2x = var6x;
         short var10000 = -4332;
         BiConsumer<Module, MioType0042> var10002x = (var1xx, var2xx) -> {
            MioType0042 var3xx = var2xx;
            if (var3xx.getValue() instanceof Float) {
               MioType0042 var4xx = var2xx;
               String var10000x = var4xx.getName();
               String var6xx = recoveredText$6();
               String var5xx = var10000x;
               if (var5xx.equalsIgnoreCase(var6xx)) {
                  MioType0535 var10xx = (MioType0535)var2xx;
                  float var7xx = var2x;
                  Float var9xx = var7xx;
                  MioType0535 var8x = var10xx;
                  var8x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9xx);
               }
            }
         };
         int var9x = 1714437739;
         BiConsumer<Module, MioType0042> lambdaLocal8 = var10002x;
         GlobalComponent var7x = this;
         var7x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal8, var9x);
         String var10x = recoveredText$5();
         MutableText var21x = Text.literal(var10x);
         float var11x = var2x;
         String var24x = String.valueOf(var11x);
         int var14x = 748611929;
         String var13x = var24x;
         GlobalComponent var12x = this;
         MutableText var16x = var12x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var13x, var14x);
         MutableText var15x = var21x;
         MutableText var22x = var15x.append((Text)var16x);
         String var18x = ".";
         MutableText var17x = var22x;
         MutableText var23x = var17x.append(var18x);
         MessageSignatureData var20x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var19x = var23x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var19x, var20x);
         return 1;
      };
      RequiredArgumentBuilder var18 = var27;
      ArgumentBuilder var21 = var18.executes(var19);
      LiteralArgumentBuilder var20 = var10001;
      ArgumentBuilder var23 = var20.then(var21);
      LiteralArgumentBuilder var22 = var1;
      var22.then(var23);
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(BiConsumer var1, int var2) {
      ModuleManager var7 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      List var8 = (List)var7.getRegistry();
      Iterator var3 = var8.iterator();

      while (true) {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            return;
         }

         Iterator var10 = var3;
         Module var4 = (Module)var10.next();
         int var12 = (-2132179678 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         Module var11 = var4;
         List var13 = var11.getRegistry(var12);
         Iterator var5 = var13.iterator();

         while (true) {
            Iterator var14 = var5;
            if (!var14.hasNext()) {
               break;
            }

            Iterator var15 = var5;
            MioType0042 var6 = (MioType0042)var15.next();
            MioType0042 var18 = var6;
            Module var17 = var4;
            BiConsumer var16 = var1;
            var16.accept(var17, var18);
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "#\u000b\u00cf@\r\u00a8x%\u008f~\u00f2\u0084\u00862\u008d\u000e\u0090\u0000\u009eKw\u009ejm\u00dfD\u008e\u00cd\u00c7\u00d4\u0087\u00db\u00bb\u00dc\u009eK\u0092\u0000\u00bb\u008e<\u000b",
         "\u008e\u00c6^\u00f9\u001f\u009f\u001e\u00c3C",
         "\u00e0n\u00f8N\u00fc\u008b",
         "\u00b2\u00a9\u0011\u00d8\u00b1\u00b9yj\\x\bfJ\u0014\u00eb\u00df5\u00dag\u00d7\u00a7^\u0003O\u00de{2\u001a\u0003U\r\u00d5\u00e0\u00f1\u00bb\u00d7\u00b0\u00b7\u008d\u00d3\u00ce[\u0092\u00ee\u00b5",
         "S\u001d\u00be\u009bS",
         "\u00a7\t_\u0000\u001f\u00a0:$\u00c7",
         "\u00eb\u00d0\u000e/\u0003\u0086A",
         "\u0087_$\u00d3\u0000",
         "\u00f6p\u0099\u00e3\u00a0\u00de[\u0086\u0018\u00e5\u0080\u00d5[b\u00c9\u0011q\u0003\u00ef\u00ec\u00b69!\u00a3\u009a\u00e6\u00ba\u00a9\u0012#/\u001b\u00a4(3\u00ec\u00a0\u00d7\u00bc;\u00b6,Sb",
         "\u00b5\u00e4\u00d5q)"
      };
      c = var0;
      String[] var1 = new String[10];
      d = var1;
      long[] var2 = new long[]{
         1141305360219253265L,
         8872884277744619954L,
         -537348795203450737L,
         2403389452958783238L,
         5057069142455802203L,
         6476841350133036217L,
         -2745283039959472214L,
         -4037929674127131247L,
         -4114328951604619140L,
         2409853549989554496L,
         -1560667430174546601L,
         8350905160941308748L,
         -6590065298781825463L,
         1368037480307709879L,
         5179294211701318561L,
         6531442029286606328L,
         -2061344804676389341L,
         -2627080301835023727L,
         -901224597006073953L,
         -6755391349911379577L,
         -1724506052868020350L,
         5331685202067801534L,
         4266873586951181987L,
         2311815155751036893L,
         -1731184721016720581L,
         8466180464705689259L,
         6581135367155892741L,
         969390329969843433L,
         1185726820097744131L,
         -2264653997494693037L
      };
      e = var2;
      Integer[] var3 = new Integer[30];
      f = var3;
      Object[] var4 = new Object[]{
         "\u000eWzy|g\u000eWm%ph\u0014\u001cm;p}\u0013m<b'?",
         "\ru<!k7\u0006z-n\u0016/\u0015}$'",
         "+=?Qa~+=(\rmq1v(\u0013md6\u0007~M9'",
         "x(zJUcs'k\u0005=c}(x",
         float.class,
         "z\u0014NI\u0002\u000bt\u001d\tA\u0005\u00109\u001cD\u0000:\fT\u001b-q)3\u007f$\u000bq\n\u0012d>VpS(|\u001c\tv\u0013\u000fX\u000bQr: /7(R>\b|\u0013)|8\u000e \u0010%h\u000f'PD%\u0016X\u0000y0\f]\u0005\u0017z7'k[\\t'\fK\u0012U#)\u0001W'TN8$s1+@\t7\u0011:(%>5MS",
         int.class,
         "~\u0017\u007f[&\u0004w\u0019|\u0012e\to\u0011u\u0014/\u0002x\n<\u0016$\u0005i\u001dj\u0001e(r\u0015\u007f\u0014%\u000f^\u0017|\u0001.\u0013i",
         "\u0002J\tn%(\tE\u0018!H(\tX\f",
         "\b4\u0018\u00067\u0006\u0003;\tIV\b\b0\r\u0013",
         "=+(6f\u000b3\"o>a\u0010~#\"\u007fWR99w\fX<>}e\u0017>>\u0001|~0UW\t\u00064\r;=\u0007~B+G+<zl5x3\u0017\u001cp)i2<\u0006s\u0013Y&i\u000022Y\u0011\u0012\u00186\u0011@P<)w\u001c`V\n=5=w+b=5.w\u0003)zJ*c,\"\u0001m\fI\fa J?B",
         "/$n6\\\f/$yjP\u00035oytP\u00162\u001e-,\u0007\\",
         void.class,
         "i\u0012Sfzrg\u001b\u0014n}i*\u001aY/`TG\u0011\u0004XY(K\u0012\u001af$Ug\u001a\u0016J][R3){}+a--{EOq\u001e\u001ecEHP\u0003:ZciF\u0007;gPW~E<G%xu-\u0013rBm@O\u0004a$Sv?E@@o|O\u0016B'yK\u0012\u000b?I|h\u001c\u001fA$H3\u0005<it",
         "\u0014P=r<\u001a\nX'=t\u001a\u0010R?z}\u0001Ps\"P}\u0001\rD&v`",
         "7\u0007}#:\u0003<\bllV\u00002\nn#z",
         boolean.class,
         "bv{'\u0011;l\u007f</\u0016 !~qn9\u0004<\"\u0017\f\u00106]+\u001b\u000fH7aD,\"\u0016gz*!\u0006/7C\u007f7\u0018\u001c8:{\u001e|\u0002\u001aa\u007f12L\u0000L|78MbD|-.\u0016?G^\u001b\u0018\u0016!7&$-2alXb\u001aMd~@b\u0000;$7R:\u000b*'Wg8\t\u001d`8\u007fm\u001c ",
         ")5g\n:\u001c7=}EX\u00000 ",
         "9Yu\u000f\u0002z'Qo@e{6Jb\u001aC}",
         "P-\n{r\u0011^$Msu\n\u0013%\u00002a?K\u001cN'+\u0007z;fn/\u0018V\u001bwBH\bQ;TES\u0018H#^Ph2v \u0015ch\rX}Rtz8J\u0006OQp2TqvUL*R\u001cke\\\u0016H\n\u001caK\tz\u0001\u0015wM\u0019\u000f=pZC\bS9@d#4\r*}o/F\u0005\u000ffgA",
         "L\nU}G\u0017R\u0002O2*\rJ\u0007F\u007f\u001d\u000bI\u0005",
         "MutS\u0015:D{w\u001aV7\\s~\u001c\u001c<Kh7\u001f\r<B~|\u000fV\u0007Kkl\u0014\n0J[k\u001a\r8Ktm?\r<B~|\u000f",
         "\u000e{\u0000\u0005\u0006r\u0007u\u0003LE\u007f\u001f}\nJ\u000ft\bfCh\u0004p\u0000u\u0003O",
         "\u0000Yy>KP\tWzw\b]\u0011_sqBV\u0006D:rSV\u000fRqb\b~\u0011Qa}CQ\u0017tayJ[\u0006D",
         "{8\u0003:-br6\u0000snoj>\tu$d}%@v5dt3\u000bfnAq#\u000bf!aY%\ta-hv#,a)a|2\u001c",
         "P!\u0000Q\u001a\u0003Y/\u0003\u0018Y\u000eA'\n\u001e\u0013\u0005V<C\u001e\u0005\u000bF#\b\u0011\u0003\u001f\u001d\b\u0001\u0010\u0016\u0018r<\n\n\u001a\t]:9\u0006\u0007\t",
         "'&^%71.(]lt<6 Tj>7!;\u001dj(91$Ve.-j\u000b\\d6\u001f6.Ff?00\u001dJ{?",
         "\r-\u001cb|-\u0004#\u001f+? \u001c+\u0016-u+\u000b0_-c%\u001b/\u0014\"e1@\u0003\u0003+d/\u000b,\u0005\u0018h2\u000b",
         "\u0000;]\u0012,d\u000e2\u001a\u001a+\u007fC3W[\u0000H\u001a\u001b\u0016\u0013\u000e=\"36L)L\u0002:\"\u0019\u000b3[\u0019\u0017\u0014<Z\u001fi\u0004\u000bpe\u000f-\u001b)\fN#8\u00158\u0007D/i\u0006\u0015\u0007D5\u001a\u0014\u0015$X\u001e?'8\u0004\\()\u001aG\bB<<\u0018>\u000f<_9\u001b)sR\u0019\u000e9\u0013\"mY\u000bD2\tn9g62\u0004",
         long.class,
         "tG'(q\u0017zN` v\f7O-aQ\u0002aAx.h;u@1\u001fv\u0014o\u0016c\u000fH\u000bMzB<(LoaO\"U\u0013x`o(y\u0014vmd-!IksP,.@CCo\u0010k\u0015^Tn3r\u001b}K|&sN,v\\\u001c!5ACn4v\tsj_wR>C\u0013Y\u0001u=zqh\u001c\u007f",
         "\u0004Po\u0018zN\u000f_~W\u001aW\u0003S|\u000b",
         "o\u0000\u0005?0:a\tB77!,\b\u000fv!`S-\u001f\u001ej=l\u0000Rk(0S\u0002\u007f 3\u0002M\u001cO\u0018\u0017\u001eu.h\u0002\u0013\u001ce0Rj\t\u001cL-o\"3d[)\u001b\u0000n\u0004{7B&\u001c\u000fcWr#\u0014\u0006;/\u007faa92\fF&m#p\b\u0019`\u001d9M\u0007\u007f+`;C1~c3&gQo\u0015*",
         "fvV\b-~h\u007f\u0011\u0000*e%~\\AtFEI\f?wpNyA\u0012w(9!\u0010\u000e\bkac,+\u0012~8V0\"\fayt\u000b+7xr^4\u0006-\\Qc\u0013\u0010\u001e\u007f3{H\u0016pyO\u007fJ4%D\u007fG>Q\u0005zDp\u001c\u0015\u0002#Q@  \u001cABKA#\rZD+N\u00025if|\u001f, ",
         ":\\U\u000b\u0013sO|^\u0004\u0002<2dM\u0003\u000buZ",
         "\u0015+ur\bO\u001b\"2z\u000fTV#\u007f;\u0014d7\u0014\u0017H9W\u000b\tm(SK\u001ay(J(KL\u001f3-\u0010Z0\u000f\n)\u0003H:%,v\u0013u1/=N6r+\u0019+,.l\u0013\u000f\ns(\u00192\u0017\u001e|.G3\u0019\u000bw&o46lw7C,\u000f/{'\u0019 |\u0001N\u0010V3\r9|'\u0019\r{\u0001F7",
         ")\u007fZg0\n};\u001f|JY/=}u%W9=]iJ\n(9Vc4X%~\u0017\u0018!RzxHv(\u000f#''",
         "C/\u0012y\nJB<\u0010kg\u0014B5\u000b\u0004Y\u000f\u001f?\u0016hZ\rD%w",
         "\u000fS^*\u0006\u001d\u0013\u0005F`hFG\u0018k\u00119H9\tQ\r\u000eB\u000bW^1\t^%en4$Y7Z\u000b<\u0015\u0019'\u007fn-$E\u0013]O.!h\u0004qNj\t_\u0016f\u000f,Q\\\u0000f\u0006\u000e\rf eui3_TIV\u000e\u0002N,oF\b8z1Qq:\u000bq\u0010qP\b\u0014x\u0005JLnWe!UrQ\r\u0012\u0016VKo\u0013X\u0005\u000f7a\u0014\u001b\u0010XH-\f^T4",
         "~g\u001f\u001c\u001b*)f\u001d\u001bp)$vO\u0000\f@q`\u0012\u0002\u0011,rbI\u0018p~2-X\u0019\u001c}0vBx@<wfN\u0007\f$2\"\"",
         "M3p\u0000pwU!!;nzP8vW\\+\u0017d.\u0003\u000bg\u0017*a\u00013g\u0013f\u0011\u0002m,R*iYsl\u0013X",
         "o+\u0007!fc:c\n\"\u001a83/\"\"f\"\t4&'}0)ST)b(.-\u0006$%iUh\u0002(+0--\u0010?`Y",
         "B\u001ayS\nbB\u001e5#N3V\\fd^Z\tK`\u0012Y\"LYwY0*\tS{\u0019\b*\r\u001f\u000b",
         "\tR!f\u0000\tH\u0011\u007ffcW\u001e\u0005mj:r\u000em&7\u0005_C\u0018d::]nS\u007f\b$C^k[\u0014\u001cqyq_\u0016\foC\u0019E\u0016%r~Q\u007fn2v\ns\"\u000e\u0012hSUP\u0005\n\bcPX\fRpn\u0012-3[SWU!)\u0019W\b\u0013Q3$XnX,1*no\u0010\u007f,\u000e\u000e~ffW\u0013\t@Y'o\u0013\r\f)!=\u001bCIWs0\\\u00022\u0010{l\u001d@JKe,\\2",
         "\u0005Wb&\t@D\u0014<&j\u001f_P3m\u0003\u001f>\\ee\u001aA\u0006\\a)j\u001bX\u0014>.Q\u0004\u0007S3\u0017",
         "UlWT\u0015qM)T\u0011-Xr/\u007fyLaY4\u0013r\u00103H\u0017ql\u0012So0JSH2\u000b\u0017IZ\\2o\u0017\u0014HdQG\t~\u0015RS\u007f\u001aGCPntiD\u0014cgx0aRapo8stuqi\u0007\u001fbiovhLR_d\n\u0014Iu}LXn\u007fsma|\u0010^\u0011mzV\u001bn(I5NmRJRuM-.\u0014GrG,PFJ5\u0006W",
         "~\n[\u0005\u0018y~\u000e\u0017uO8sXM\u000ec.hVS\u0018i(u\\)\u0005\u00193~\u000b\u0011\u0005\u001d\u007f\u000e[Q\u0019D}bV\u0012\u0005FA",
         "\b)\r{\u001b\fV#Njb\n\u001blhI3\u0004e}RU\u0004\u000eW#]i\u0003\u0012y\u0011ml.\u0015k.\bd\u001fU{\u000bmu.\tO)Lv+$X\u0005M2\u0003\u0013J\u0012\ft[\u0010\\\u0012\u0005V\u0007*|\u0011v19\u0013\b=UV\b\u0002p\u001bEP26m%rb\u0001=L\u0005SP\u001e4Y>O6])}!q\t\u0003\u0004V{Oi\u001b\u0016\u0007@\u000bqX\u0010Y Jd\\^7pH1\u0019\u0003H<Pt]o",
         "wN\u0011+CU6\rO+ \u000b`\u0019WkG\u0012\u0000mhhb66hkD\u001aS\u0015oRs~\u001f\u0015YR[\u007f\u0001&YqX^R \u007fLSj>7U\u0016KX\u0005#{B~\\\u0010\u000eUHc\u001d\u0014\nI\u0010!]T0m\u0017EX#4N\u0017Ud\u0015&IHwN$\b\\p e?q\n@aM\u0000=x\u007f\u001aG\n#Y\u0010+KW)\b-*\\V7YRfD\u0013s5",
         "E0I\u0000\u0013aZo\u000e\r*&E;\u0017`E'\u001a:O\u0010S+\u001cjq\u000fWeIh\u0001\u0019[c\u0019V",
         "E\u0001bb\u000e\u001d\u001e\u001f\"#|\u0000\u0011\u001b9{\u00102FXg-Ge\f\\+lF]\fXg\u001cE\u0003G\u0019+d\u001e\u001d\u0007XY",
         "~I\u00071T\u0016+\u0001\n2(R-U\u0015>oBD\n\u00028\u0019E<O\u0010/R,~I\u00071T\u0016+\u0001\n2(",
         "\u001fEM)<\u0007\u0016\u0018\u0014vS\b\bL\u000fy/\u000e\u000e!\u0019z6\u0014\u0019\u0019\u0018i4\u0006t",
         "&^jk.s=[d?J ,\u001aXm.2,f8yz5 \n;{!/A",
         "#\u000b\u0019\u0010w\u0011e\nGF\u0015MwLc5uj4\u0002l\u0011/H\nP\u007fDvz?'D\u0005)Na\\M9Yo\u0001?j#idk-\u001aBv\u0011k\u0007i>rk'X{\u0015jG$X|\u001aRR\u001f+\u001b\u0004_Ie\u0005JBkl\u0003\u001e@\u001cos\u0017]K'ymj\u0004t'Ut\u0001;b%Rl\u001d\u000bb~\u007fP7\u0006\u001a\u0012r\u0013+\u0004&Ni\u0010 \fY\u0002qUd`",
         "o\u0004it\u0012\u000ez\rc'r\u0001a\u0004vp\u001b\rX\nv`\u001fkl\u001b~{N\u0007aXbyr",
         "KOMb\u00177\u001b\u0014Tgw`KXli\u0018n]XLuwa\u001eN\nh\u0010cFAK\u0004",
         "9\u0002\u0002Rk}lJ\u000fQ\u0017)g\u001d\u0004LI.g\u0007\u00000,-hK\u0004Hi?\u007f\u0000m",
         "L!-JU\r_8+\\k\u000fR7yN\u0017\u000fYZ}Y\t\u0013\u001cdxL\b\u0002\"5o\f\u0007\\R#c\nWb",
         "\u00136\u0014\fi<\u0017{\u0000\u001a\u0006.B8;\u000fi<J)\u0014\t\u00061\u00146\u0002O>1\u0010zrK;.S(\u0019\u0005e-ADL\b6;N(O\nm!/",
         "\u001fFD\u001a,&W@\u0014^C?\u0002W\tX\u001a\u001a\u0012?B\u0005%7_J\u0000\b\u001a5r\u0001\u001b:\u0004+B9?&<\u0019e#;$,\u0007_K!$\u0005\u001ab\u0003\u001b\\\u0012\u001e\u0016!F<2\u0000O\u000747*`\u007f\u0002<>r\u0018r@I\u0001{;K\u0007E\u001b9?\u0014A5\u0001\u00040r\nH\u0003\n\u0006sB\u001b\u001e.fb4\u0002er \u0013\u001f\u0012\u000f%!\u0011\u0018yY)\"_\u0000\u0007\u000b$e\u001e{I\u0019{!B\u0004\u0005\u0001>e.",
         "_<lj\u0005?^/nxhgZ-Oz\u0018{3<q{\u000e;_12g\f\u0007",
         "\u001b!,\u001fRw\u0017e0\t3c\u0010d\u001a\fVa}hg\u0017C6Ehc[3",
         " Q\u001a9.!$W\u001f\"P#%\rO&\u00197.j\u001d0;|(\u0012X\",7AQL1a$9\u0014^&*M Q\u001a9.!$W\u001f\"P",
         "t\u00185?b|u\u000f5?\u001bsq\u0015mEys*\bp xd*\b\t",
         "tN3\u000frU5\rm\u000f\u0011\u00075Zr[|\b35\u007f\u0005c\u001eu\r\u007f\u0001/n-Zb\u0000p\u001e3\u000e}F\u0011\u00004\nv\u0000~\u0013-\f`>",
         "iW\"U\u0013E2Ib\u0014aX=MyL\rji\t)\u0016[=1Zx\u0010\u001a])H)+X[kOkS\u0003E+\u000e\u0019"
      };
      i = var4;
      String[] var5 = new String[68];
      var5[4] = "java/lang/Float";
      var5[6] = "java/lang/Integer";
      var5[12] = "java/lang/Void";
      var5[16] = "java/lang/Boolean";
      var5[30] = "java/lang/Long";
      j = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "global";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "syncall";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "color";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "value";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "linewidth";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "LineWidth for all modules has been set to ";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "LineWidth";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Color sync for all modules has been enabled.";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Color sync for all modules has been disabled.";
   }
}
