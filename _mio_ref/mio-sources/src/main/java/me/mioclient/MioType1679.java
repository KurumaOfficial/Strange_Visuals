package me.mioclient;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.command.CommandSource;

public class MioType1679 implements MioContract1364, MioContract1416 {
   private static final List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba = List.of(
      "cat", "fit", "asphyxia1337"
   );
   private static int protectionSeed = -837047311;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public String parse(StringReader var1, int var2) {
      int var4 = ((164647378 + var2 >>> 15 | 164647378 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
      StringReader var3 = var1;
      return MioType1294.readString(var3, var4);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      ClientPlayNetworkHandler var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
      Collection var4 = var3.getPlayerList();
      Stream var10000 = var4.stream();
      Function<PlayerListEntry, String> lambdaLocal6 = var0 -> {
         PlayerListEntry var1x = var0;
         GameProfile var2x = var1x.getProfile();
         return var2x.name();
      };
      Stream var5 = var10000;
      var10000 = var5.map(lambdaLocal6);
      SuggestionsBuilder var8 = var2;
      Stream var7 = var10000;
      return CommandSource.suggestMatching(var7, var8);
   }

   @Override
   public Collection getExamples() {
      return m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba;
   }

   @Override
   public Class getReifiedType() {
      return String.class;
   }

   private static void a() {
      e[0] = "rZ\u0007W\u000bBrZ\u0010\u000b\u0007Mh\u0011\u0010\u0015\u0007Xo`EJR";
      e[1] = "!\u0004\u0016\u001c=\u001a?\f\fSP\u0000'\t\u0005\u001eg\u0006$\u000b";
      e[2] = "M;2\nA S3(E\u001c!U?%\u0006A\u0006S(!\n\u0002";
      e[3] = "5L7=Uf+D-r\u001df1N55\u0014}qk42\u0018g6B/";
      e[4] = "Pg3'8nPg${4aJ,$e4tM]u8b5";
      e[5] = "<^J\u000fB45PIF\u00019-X@@K2:C\tRZ<8TTUF41\u001ftTH<:BSH@5,sRHC?:C";
      e[6] = "6\n.\u001ePW(\u00024Q\u001dM2\b-\r\fG2\u001fv<\u0011O,\u0007=\u000b\u001f@0\u000e\u001e\n\nW.\u000e";
      e[7] = "9F*nu[7Omfr@zN 'vAdnFBpd%{AOKS\u001b\u0014HqkBdtVt%S?\u00135EO\u0005\u0012QeyI\u0003\u0007[GU_v\u0002w7r{UeqGTfA<JsT,e3\u0012ROrS\u001a\u0015ethQmtUwe^;zbpju\f\u0017\\pzp;\u0015Prr";
      e[8] = "H\u001cT\bE\u0019A\u0012WA\u0006\u0014Y\u001a^GL\u001fN\u0001\u0017u\\\u0004B\u001d^tM\u0017O\u0016K";
      e[9] = int.class;
      f[9] = "java/lang/Integer";
      e[10] = "\u0003 W\u000b\u001f\u0013\b/FDb\u000b\u001b(O\r";
      e[11] = "ru\u0015\u0016TM{{\u0016_\u0017Cdn\u0010TP@?]\u0019U\\rcu\u001eQUG";
      e[12] = "10!\u0004\u0011\u0014106X\u001d\u001b+{6F\u001d\u000e,\nc\u001eL";
      e[13] = "\u007f\f\u000f[\u00001q\u0005HS\u0007*<\u0004\u0005\u0012\u001e?K\u000box\u001e3+[r\\\u001c1AZnr\u0019\u0010[\u000eD\u0004Y\u001dY\u0018F^\u001f,j\u0011fX>*c/\u0013G]\u0013^3\u0014Q1\u0007c\fo\u000f\b*\"<bB\u000b\u0016 \u001fTP\u0018gf\"IF\u001e0A\\io\u0006\r}\u001c\u0019\u0005\u001d9\u007fXLD\u00183g9\u0014Z#";
      e[14] = "\u0016Z`@mR\u0018S'HjIURj\tA~\fz+AO\u000b4R\u000b\u001ehz\u0014[\u001fKJ\u0005Mx*F}l\t\b9Y1S\u0019L&{Mx5Y(jFr9\b;GFr#{)Gen\b^\u001ajEj>H'\u0015It*]%lN\nIX&{2d\u000fo\u0004Ac[Ojy`HX/\u0006\u000b`E";
      e[15] = long.class;
      f[15] = "java/lang/Long";
      e[16] = "\u000b\tL\u00140D\u0015\u0001V[RX\u0012\u001c";
      e[17] = "`]\ri8fkR\u001c&Yh`Y\u0018|";
      e[18] = "\u000e\u001c\u001a5^T\u000f\u0013\u001b9`JX\u000bK[_FIT_f\u001e]^^&";
      e[19] = "\u007fle.6('8r-S5's`#Ssw9g'!./e Nm+*t\u007f15w,x\u001bq95tp&0\"\"~\t";
      e[20] = "T\u000f?\b;\u0002\u0004G852T\u0019\u001d%Y\u0000\u0003UMz5/\u0003\u0005L8\u0005hI\u001c}";
      e[21] = "\u0003GY!KkBK\u0016|.sSO\u000b\u0018Rs_@\bC\u00100\u000eZ\u000e1MhR\u001dg}HmCB\u0018%\u0014kO&X)V3G\u001b\u00192A9>";
      e[22] = "qw+I\u0018\u001a6=2x\u0019Vs \"\u001db\u0013y\"pE\u001aT56px";
      e[23] = "\u001eK\u0011\nb]_\u0001\u0017R\rDCMNUav\u0014\u0000\u0010\f\r\u001e\\\r@\fu\u001fS\fL2";
      e[24] = "e\u001awvN\r4\u0006dhv?\u0010\u001aL[\u0017\u0006;\u0001 PKT*\"BNI4\r\u0005yq\u0013Ui\"zx\u0007U\r\"'j?6%<M7\t4\u001d/ta\u000b\t\u0016\\w68\u0000\u001a\u0005Rp:\u0017\r\r@V.\u0016\u000b2,@2\b\u0014]\u007fp\u0004\u0003h!zW&+:[LQ6\u0006\u001e%m36\u001d4.]\n\u001f\u001d$S#3N\u0001k\u0006\u001d4\u0010\t)\u0006blL\u000f%b";
      e[25] = "w\u0007<2M-0K(2p0'\u000fS3\t7/\u000e:0\u001f8+wjy\u001fns\u000f-5\u000bnN";
      e[26] = "xFIV8\u000b=FW\u000fR\u000f.P[P>=r\u0016\u0005\u000bRS3C\u0000\n*\u0014\u007fW\u00007i\u000e\u007fW\nW8Q=U;\u000b;R9\u001cFY\"Tx,";
      e[27] = "_jk=n\u0019D~2n\u0016\f[\u0007:viZVh5>*\n5m!x'\bZbi;wk_v/6u\u0004P>lf\u0016\u0001X<j\u007fd\u001aLe9\u0007";
   }

   static {
      long[] var24 = new long[]{
         6256496005424342340L,
         5193062916146911701L,
         1834476887836592686L,
         -6471021658630008954L,
         2393836306514355153L,
         -3596454780395309861L,
         1164708765661057865L,
         3059029838111322061L,
         -5831037521757867999L,
         4540543384029509307L,
         -1067169712521208264L
      };
      c = var24;
      Integer[] var25 = new Integer[11];
      d = var25;
      Object[] var26 = new Object[]{
         "rZ\u0007W\u000bBrZ\u0010\u000b\u0007Mh\u0011\u0010\u0015\u0007Xo`EJR",
         "!\u0004\u0016\u001c=\u001a?\f\fSP\u0000'\t\u0005\u001eg\u0006$\u000b",
         "M;2\nA S3(E\u001c!U?%\u0006A\u0006S(!\n\u0002",
         "5L7=Uf+D-r\u001df1N55\u0014}qk42\u0018g6B/",
         "Pg3'8nPg${4aJ,$e4tM]u8b5",
         "<^J\u000fB45PIF\u00019-X@@K2:C\tRZ<8TTUF41\u001ftTH<:BSH@5,sRHC?:C",
         "6\n.\u001ePW(\u00024Q\u001dM2\b-\r\fG2\u001fv<\u0011O,\u0007=\u000b\u001f@0\u000e\u001e\n\nW.\u000e",
         "9F*nu[7Omfr@zN 'vAdnFBpd%{AOKS\u001b\u0014HqkBdtVt%S?\u00135EO\u0005\u0012QeyI\u0003\u0007[GU_v\u0002w7r{UeqGTfA<JsT,e3\u0012ROrS\u001a\u0015ethQmtUwe^;zbpju\f\u0017\\pzp;\u0015Prr",
         "H\u001cT\bE\u0019A\u0012WA\u0006\u0014Y\u001a^GL\u001fN\u0001\u0017u\\\u0004B\u001d^tM\u0017O\u0016K",
         int.class,
         "\u0003 W\u000b\u001f\u0013\b/FDb\u000b\u001b(O\r",
         "ru\u0015\u0016TM{{\u0016_\u0017Cdn\u0010TP@?]\u0019U\\rcu\u001eQUG",
         "10!\u0004\u0011\u0014106X\u001d\u001b+{6F\u001d\u000e,\nc\u001eL",
         "\u007f\f\u000f[\u00001q\u0005HS\u0007*<\u0004\u0005\u0012\u001e?K\u000box\u001e3+[r\\\u001c1AZnr\u0019\u0010[\u000eD\u0004Y\u001dY\u0018F^\u001f,j\u0011fX>*c/\u0013G]\u0013^3\u0014Q1\u0007c\fo\u000f\b*\"<bB\u000b\u0016 \u001fTP\u0018gf\"IF\u001e0A\\io\u0006\r}\u001c\u0019\u0005\u001d9\u007fXLD\u00183g9\u0014Z#",
         "\u0016Z`@mR\u0018S'HjIURj\tA~\fz+AO\u000b4R\u000b\u001ehz\u0014[\u001fKJ\u0005Mx*F}l\t\b9Y1S\u0019L&{Mx5Y(jFr9\b;GFr#{)Gen\b^\u001ajEj>H'\u0015It*]%lN\nIX&{2d\u000fo\u0004Ac[Ojy`HX/\u0006\u000b`E",
         long.class,
         "\u000b\tL\u00140D\u0015\u0001V[RX\u0012\u001c",
         "`]\ri8fkR\u001c&Yh`Y\u0018|",
         "\u000e\u001c\u001a5^T\u000f\u0013\u001b9`JX\u000bK[_FIT_f\u001e]^^&",
         "\u007fle.6('8r-S5's`#Ssw9g'!./e Nm+*t\u007f15w,x\u001bq95tp&0\"\"~\t",
         "T\u000f?\b;\u0002\u0004G852T\u0019\u001d%Y\u0000\u0003UMz5/\u0003\u0005L8\u0005hI\u001c}",
         "\u0003GY!KkBK\u0016|.sSO\u000b\u0018Rs_@\bC\u00100\u000eZ\u000e1MhR\u001dg}HmCB\u0018%\u0014kO&X)V3G\u001b\u00192A9>",
         "qw+I\u0018\u001a6=2x\u0019Vs \"\u001db\u0013y\"pE\u001aT56px",
         "\u001eK\u0011\nb]_\u0001\u0017R\rDCMNUav\u0014\u0000\u0010\f\r\u001e\\\r@\fu\u001fS\fL2",
         "e\u001awvN\r4\u0006dhv?\u0010\u001aL[\u0017\u0006;\u0001 PKT*\"BNI4\r\u0005yq\u0013Ui\"zx\u0007U\r\"'j?6%<M7\t4\u001d/ta\u000b\t\u0016\\w68\u0000\u001a\u0005Rp:\u0017\r\r@V.\u0016\u000b2,@2\b\u0014]\u007fp\u0004\u0003h!zW&+:[LQ6\u0006\u001e%m36\u001d4.]\n\u001f\u001d$S#3N\u0001k\u0006\u001d4\u0010\t)\u0006blL\u000f%b",
         "w\u0007<2M-0K(2p0'\u000fS3\t7/\u000e:0\u001f8+wjy\u001fns\u000f-5\u000bnN",
         "xFIV8\u000b=FW\u000fR\u000f.P[P>=r\u0016\u0005\u000bRS3C\u0000\n*\u0014\u007fW\u00007i\u000e\u007fW\nW8Q=U;\u000b;R9\u001cFY\"Tx,",
         "_jk=n\u0019D~2n\u0016\f[\u0007:viZVh5>*\n5m!x'\bZbi;wk_v/6u\u0004P>lf\u0016\u0001X<j\u007fd\u001aLe9\u0007"
      };
      e = var26;
      String[] var27 = new String[28];
      var27[9] = "java/lang/Integer";
      var27[15] = "java/lang/Long";
      f = var27;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 1676637369);
   }
}
