package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import net.minecraft.util.crash.CrashException;

public class MioType0251 implements ArgumentType {
   private static final Collection m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO;
   private final MioType1316 m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR;
   private static int protectionSeed = 812620;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0251(MioType1316 var1) {
      this.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR = var1;
   }

   public static MioType0251 bool(MioType1316 var0, int var1) {
      return new MioType0251(var0);
   }

   public static boolean getBool(CommandContext var0, String var1, int var2) {
      Class<Boolean> var5 = Boolean.class;
      String var4 = var1;
      CommandContext<?> var3 = var0;
      Boolean var6 = var3.getArgument(var4, var5);
      return var6;
   }

   public Boolean parse(StringReader var1, int var2) {
      try {

      StringReader var4 = var1;
      String var3 = var4.readString();
      if (!var3.equals("0")) {
         String var6 = recoveredText$0();
         String var5 = var3;
         if (!var5.equalsIgnoreCase(var6)) {
            if (!var3.equals("1")) {
               String var9 = recoveredText$1();
               String var8 = var3;
               if (!var8.equalsIgnoreCase(var9)) {
                  String var12 = recoveredText$2();
                  String var11 = var3;
                  if (var11.equalsIgnoreCase(var12)) {
                     MioType1316 var13 = this.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR;
                     Boolean var14 = (Boolean)var13.getValue();
                     boolean var15 = !var14;
                     return var15;
                  }

                  BuiltInExceptionProvider var16 = CommandSyntaxException.BUILT_IN_EXCEPTIONS;
                  DynamicCommandExceptionType var10000 = var16.readerInvalidBool();
                  String var19 = var3;
                  StringReader var18 = var1;
                  DynamicCommandExceptionType var17 = var10000;
                  throw var17.createWithContext(var18, var19);
               }
            }

            boolean var10 = true;
            return var10;
         }
      }

      boolean var7 = false;
      return var7;
   
      } catch (Throwable $sourceException15) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException15);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      String var10000 = recoveredText$1();
      SuggestionsBuilder var3 = var2;
      String var5 = var3.getRemainingLowerCase();
      String var4 = var10000;
      if (var4.startsWith(var5)) {
         String var7 = recoveredText$1();
         SuggestionsBuilder var6 = var2;
         var6.suggest(var7);
      }

      var10000 = recoveredText$0();
      SuggestionsBuilder var8 = var2;
      String var10 = var8.getRemainingLowerCase();
      String var9 = var10000;
      if (var9.startsWith(var10)) {
         String var12 = recoveredText$0();
         SuggestionsBuilder var11 = var2;
         var11.suggest(var12);
      }

      var10000 = recoveredText$2();
      SuggestionsBuilder var13 = var2;
      String var15 = var13.getRemainingLowerCase();
      String var14 = var10000;
      if (var14.startsWith(var15)) {
         String var17 = recoveredText$2();
         SuggestionsBuilder var16 = var2;
         var16.suggest(var17);
      }

      SuggestionsBuilder var18 = var2;
      return var18.buildFuture();
   }

   @Override
   public Collection getExamples() {
      return m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 27279) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void a() {
      g[0] = "pw\u0004n\u001fC{x\u0015!s@uz\u0017n_";
      g[1] = boolean.class;
      h[1] = "java/lang/Boolean";
      g[2] = "4\u0017 \u0016d =\u0019#_'-%\u0011*Ym&2\nck}=>\u0016*jl.3\u001d?";
      g[3] = "5^b]*\u0018>Qs\u0012W\u0000-Vz[";
      g[4] = "m\u001a \r\u0001dd\u0014#DBi|\u001c*B\bbk\u0007cF\u0014hk\u00059J\u0003e}[\u000fV\u0005gz<#f\u0014hk\u00059J\u0003e^\u0007\"U\u0005ok\u0007";
      g[5] = "\u000f`k-aO\u0006nhd\"B\u001efabhI\t}(ftC\t\u007frjcN\u001f!BzbA\u0001fe@cM\u0001nhgIX\u000fjvweO\u0002[\u007fsi";
      g[6] = "\u0000v\u001e\u000b\u0004T\tx\u001dBGY\u0011p\u0014D\rR\u0006k]l\u0004V\u0016m\u0012G\u0005^0m\u0001L\u0007\\1|\u0012A\fI";
      g[7] = "|Z+\ns\u0005wU:E\u0012\u000b|^>\u001f";
      g[8] = "Ulr5MY\\bq|\u000eTDjxzD_Sq1~XUSskrOXE-\\tM[Wm{HYXBbg^XUSskrOX";
      g[9] = "xl\u0012{y`veUs~{;d\u00182 X[SHL#nPc\u0005a#6';T}\\u\u007fyhXF`&LtQX\u007fgnOXcflDpuyBOyWcJa-a\fe$gQe\u000eGqZa]z\"QdZjXfV=OZdSH_\\Q\u0005PYDZ1\nqawxf[_t";
      g[10] = "\u000ebgj\u0004V\u0007ld#G[\u001fdm%\rP\b\u007f$'\u0006W\u0019hr0Gz\u0002`g%\u0007].bd0\fA\u0019";
      g[11] = "i\u0001\u001b^gPb\u000e\n\u0011\nPb\u0013\u001e";
      g[12] = "-\"\u0011F<\\#+VN;Gn*\u001b\u000fmi\u000e0RD\rrsuGmab\u0010\tEi\u0018|-\u0014WY>\u0007\nsq\u001e\u001f\\5\u0004fi\u0017Kt=\u0007g\u0016E\u0017\u0001kx\u0010[\"\u0000\\CdE\u0003qWseDu\u0003I\u001eby35vN\f`'\u0016u]m\u007f%\u0015f\u001e9ru\b\u000eZ\u001f@w*lQ3";
      g[13] = int.class;
      h[13] = "java/lang/Integer";
      g[14] = "a.7Ku%h 4\u00026(p(=\u0004|#g3t\u0016m-e$)\u0011q%lo\t\u0010\u007f-g2.\fw$q\u0003/\ft.g3";
      g[15] = "7\\z\u0006wj)T`I:p3^y\u0015+z3I\"$6r-Qi\u00138}1XJ\u0012-j/X";
      g[16] = "SaKf\u0016\u001c]h\fn\u0011\u0007\u0010iA/:0IA\u0000g4Eqi 8\u00134Q`4m1K\bC\u0001`\u0006\"L3\u0012\u007fJ\u001d\\w\r]66pb\u0003L=<|3\u0010a=<f@\u0002a\u001e Me1L>${s\f32:of\u000eJ5D\fc\r]I*JT/g\u0018\u0015\nQRF3\u0016j= F>";
      g[17] = long.class;
      h[17] = "java/lang/Long";
      g[18] = "x=PeJif5J*%n`=_w";
      g[19] = "&\u001eZ\u001d\u001eJS>Q\u0012\u000f\u000520Z\u0019\u000b_F";
      g[20] = "W!j*_}I)pe=aN4";
      g[21] = "HI\u001fA&Y\u0017H\np#\u000fIV\u001973f\u0014\u001a\u001f\u0001`^_PD\u001c]\u0003O@E\u000bb\\NUt";
      g[22] = "k9\"\u0013Cz ,o\u001731',p@H6Zy|\u0016P2!!z\u0012\tJk9\"\u0013Cz ,o\u00173";
      g[23] = "\f3LW]-S2YfLu\u000e5J\u000f@L\u00005Z\u000b&+X:V[\u001e`\u0012aKf";
      g[24] = "O.TlA3\u0004;\u0019h1l\u0013(3?Tj\u001f2\b4^G\u0019+\u0004(zj\u00059ihR8\u001d,\u00120T<DT";
      g[25] = "?(\u0016\\9Hr1KFS^f3\tHS\u001flx\u000f@mH}$\t%bO4,\fB7Eq8r@1M>2M\u001f0X\u000f";
      g[26] = "*BEk\u007f;}S\u0019m\u001a\u007f~H\u0018Mf\u007frG\u001b\u0016 f(B\fmx`,\u001bt";
      g[27] = "\\\u0012EpdBX\u0012\u001erY\\\u000eR7a6N\u0006C\u0018gY\t\u0000\u0015\u001dc\"Q\u0006\u0011D\u001bfT\tB\u0018z<WXT~&7K_W\u0018}`\u0002Y.";
      g[28] = ",\nL|G%t\fH%?3o\u0014\u001e{D\u001fy\u000f\u0010eR\u0015\u007f\u0012\u001a\u001f\u0005=-\n\u000fd];)Sw&\u000e5gTOmDnzi";
      g[29] = "\\Af'D)G\u00174p#BrU\u0006\u0011B{YNj\u001a\u001e)Hm\b\u0004\u001cIoJ3;F(\u000bm02R(omm jKGs\u0007}\\I\u007f`>+^tt\u0013=|m}xJ\u0018:ojoB\n\u001c{ki}f\nguv\u00125:Q~\nn0\u001dsVX\u0014\u0006\u001bc{|j'yc`Va\u0017@HyGL)-\u001b|SAWqJ+SS0$@nG-";
      g[30] = "A#h3R\u0012\u0001!jj0\u000e\u0016:;bJ5\u001d->kQ\u0018140k0O\u001d9.3]J\u001ao&\u000f";
      g[31] = "\u0007]2hG;LH\u007fl7aKFk:yvJZu;7bH\u001a~lH{SFbV";
      g[32] = "v\f\u001dR@*r\u0001SF\"sf(\fC^\u001aq\u0007\u0001A\\ -\u0017VZ\"wtR\u001dC\u0012y$\u001cU8";
      g[33] = "PQhfc*UV>n_,\u0011Zkc2\u0018\nKbT8!\u0017Zrc_{[Iiz!8\bVd\u001fb)\u0013\u000b{y9~Z\r\u0002\"/|SI{q8?\t7";
      g[34] = "\u0002UT9\u0017-\u0002\rC:q~QKt+\u0015lQ7\u0017,\t-EQL{@+<";
      g[35] = "\u0000\u0017N\u0003rQX\u0011JZ\nQF\u001d\u000f\u001cqu[\b\u0015`0I\u0001\u0017\r\u001bhO\u0005NuY;AKIM\u0012q\u001aVt";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "false";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "true";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "toggle";
   }

   static {
      String[] var26 = new String[]{
         "\u00fd7\"\u0003\u00a3\u008e", "Ny\u000f\u0011e", "6\u00be\u0000\u00e9\u0084", "N\u009eF\u008a", "[\u00fa\u00f6\u00ba9\u00b9", "\u00ce*V\u001c"
      };
      a = var26;
      String[] var27 = new String[6];
      b = var27;
      long[] var28 = new long[]{
         -6227228156235776757L, -943543779285035345L, 4608709066098245522L, 4753312112855910212L, -8610701327767497636L, -165856466990608748L
      };
      c = var28;
      Integer[] var29 = new Integer[6];
      d = var29;
      long[] var30 = new long[]{3335157858394911026L, 7419878650141330433L, 5984079343019347514L, 5706748484557424726L, 2110670938891600559L};
      e = var30;
      Long[] var31 = new Long[5];
      f = var31;
      Object[] var32 = new Object[]{
         "pw\u0004n\u001fC{x\u0015!s@uz\u0017n_",
         boolean.class,
         "4\u0017 \u0016d =\u0019#_'-%\u0011*Ym&2\nck}=>\u0016*jl.3\u001d?",
         "5^b]*\u0018>Qs\u0012W\u0000-Vz[",
         "m\u001a \r\u0001dd\u0014#DBi|\u001c*B\bbk\u0007cF\u0014hk\u00059J\u0003e}[\u000fV\u0005gz<#f\u0014hk\u00059J\u0003e^\u0007\"U\u0005ok\u0007",
         "\u000f`k-aO\u0006nhd\"B\u001efabhI\t}(ftC\t\u007frjcN\u001f!BzbA\u0001fe@cM\u0001nhgIX\u000fjvweO\u0002[\u007fsi",
         "\u0000v\u001e\u000b\u0004T\tx\u001dBGY\u0011p\u0014D\rR\u0006k]l\u0004V\u0016m\u0012G\u0005^0m\u0001L\u0007\\1|\u0012A\fI",
         "|Z+\ns\u0005wU:E\u0012\u000b|^>\u001f",
         "Ulr5MY\\bq|\u000eTDjxzD_Sq1~XUSskrOXE-\\tM[Wm{HYXBbg^XUSskrOX",
         "xl\u0012{y`veUs~{;d\u00182 X[SHL#nPc\u0005a#6';T}\\u\u007fyhXF`&LtQX\u007fgnOXcflDpuyBOyWcJa-a\fe$gQe\u000eGqZa]z\"QdZjXfV=OZdSH_\\Q\u0005PYDZ1\nqawxf[_t",
         "\u000ebgj\u0004V\u0007ld#G[\u001fdm%\rP\b\u007f$'\u0006W\u0019hr0Gz\u0002`g%\u0007].bd0\fA\u0019",
         "i\u0001\u001b^gPb\u000e\n\u0011\nPb\u0013\u001e",
         "-\"\u0011F<\\#+VN;Gn*\u001b\u000fmi\u000e0RD\rrsuGmab\u0010\tEi\u0018|-\u0014WY>\u0007\nsq\u001e\u001f\\5\u0004fi\u0017Kt=\u0007g\u0016E\u0017\u0001kx\u0010[\"\u0000\\CdE\u0003qWseDu\u0003I\u001eby35vN\f`'\u0016u]m\u007f%\u0015f\u001e9ru\b\u000eZ\u001f@w*lQ3",
         int.class,
         "a.7Ku%h 4\u00026(p(=\u0004|#g3t\u0016m-e$)\u0011q%lo\t\u0010\u007f-g2.\fw$q\u0003/\ft.g3",
         "7\\z\u0006wj)T`I:p3^y\u0015+z3I\"$6r-Qi\u00138}1XJ\u0012-j/X",
         "SaKf\u0016\u001c]h\fn\u0011\u0007\u0010iA/:0IA\u0000g4Eqi 8\u00134Q`4m1K\bC\u0001`\u0006\"L3\u0012\u007fJ\u001d\\w\r]66pb\u0003L=<|3\u0010a=<f@\u0002a\u001e Me1L>${s\f32:of\u000eJ5D\fc\r]I*JT/g\u0018\u0015\nQRF3\u0016j= F>",
         long.class,
         "x=PeJif5J*%n`=_w",
         "&\u001eZ\u001d\u001eJS>Q\u0012\u000f\u000520Z\u0019\u000b_F",
         "W!j*_}I)pe=aN4",
         "HI\u001fA&Y\u0017H\np#\u000fIV\u001973f\u0014\u001a\u001f\u0001`^_PD\u001c]\u0003O@E\u000bb\\NUt",
         "k9\"\u0013Cz ,o\u001731',p@H6Zy|\u0016P2!!z\u0012\tJk9\"\u0013Cz ,o\u00173",
         "\f3LW]-S2YfLu\u000e5J\u000f@L\u00005Z\u000b&+X:V[\u001e`\u0012aKf",
         "O.TlA3\u0004;\u0019h1l\u0013(3?Tj\u001f2\b4^G\u0019+\u0004(zj\u00059ihR8\u001d,\u00120T<DT",
         "?(\u0016\\9Hr1KFS^f3\tHS\u001flx\u000f@mH}$\t%bO4,\fB7Eq8r@1M>2M\u001f0X\u000f",
         "*BEk\u007f;}S\u0019m\u001a\u007f~H\u0018Mf\u007frG\u001b\u0016 f(B\fmx`,\u001bt",
         "\\\u0012EpdBX\u0012\u001erY\\\u000eR7a6N\u0006C\u0018gY\t\u0000\u0015\u001dc\"Q\u0006\u0011D\u001bfT\tB\u0018z<WXT~&7K_W\u0018}`\u0002Y.",
         ",\nL|G%t\fH%?3o\u0014\u001e{D\u001fy\u000f\u0010eR\u0015\u007f\u0012\u001a\u001f\u0005=-\n\u000fd];)Sw&\u000e5gTOmDnzi",
         "\\Af'D)G\u00174p#BrU\u0006\u0011B{YNj\u001a\u001e)Hm\b\u0004\u001cIoJ3;F(\u000bm02R(omm jKGs\u0007}\\I\u007f`>+^tt\u0013=|m}xJ\u0018:ojoB\n\u001c{ki}f\nguv\u00125:Q~\nn0\u001dsVX\u0014\u0006\u001bc{|j'yc`Va\u0017@HyGL)-\u001b|SAWqJ+SS0$@nG-",
         "A#h3R\u0012\u0001!jj0\u000e\u0016:;bJ5\u001d->kQ\u0018140k0O\u001d9.3]J\u001ao&\u000f",
         "\u0007]2hG;LH\u007fl7aKFk:yvJZu;7bH\u001a~lH{SFbV",
         "v\f\u001dR@*r\u0001SF\"sf(\fC^\u001aq\u0007\u0001A\\ -\u0017VZ\"wtR\u001dC\u0012y$\u001cU8",
         "PQhfc*UV>n_,\u0011Zkc2\u0018\nKbT8!\u0017Zrc_{[Iiz!8\bVd\u001fb)\u0013\u000b{y9~Z\r\u0002\"/|SI{q8?\t7",
         "\u0002UT9\u0017-\u0002\rC:q~QKt+\u0015lQ7\u0017,\t-EQL{@+<",
         "\u0000\u0017N\u0003rQX\u0011JZ\nQF\u001d\u000f\u001cqu[\b\u0015`0I\u0001\u0017\r\u001bhO\u0005NuY;AKIM\u0012q\u001aVt"
      };
      g = var32;
      String[] var33 = new String[36];
      var33[1] = "java/lang/Boolean";
      var33[13] = "java/lang/Integer";
      var33[17] = "java/lang/Long";
      h = var33;
      long var23 = b(1930, 4273456503178128641L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var23);
      String[] var10000 = new String[((int)(b(19569, 7419878650141288191L) - (protectionSeed & 65535)) & 65535) << 16
         | (int)((protectionSeed >>> 16 & 65535) - b(32479, 5984079343019299922L)) & 65535];
      var10000[0] = "true";
      var10000[1] = "false";
      var10000[-630457457 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed] = "toggle";
      String[] var25 = var10000;
      m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO = Arrays.asList(var25);
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, (((((int) (b(19184, 5706748484557348988L) - ((long) (protectionSeed & 65535)))) & 65535) << 16) | (((int) (((long) ((protectionSeed >>> 16) & 65535)) - b(25723, 3335157858394902260L))) & 65535)));
   }
}
