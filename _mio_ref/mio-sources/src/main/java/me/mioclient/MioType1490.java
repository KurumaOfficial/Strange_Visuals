package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType1490 implements ArgumentType {
   private static final DynamicCommandExceptionType m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e = new DynamicCommandExceptionType(
      var0 -> {
         Object var1 = var0;
         String var2 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1490.a);
         return Text.of(var2);
      }
   );
   private static int protectionSeed = 210550902;
   private static final String a = "Module not found \u0001";
   private static final long[] b;
   private static final Integer[] c;
   private static final Object[] d;
   private static final String[] e;

   public Module parse(StringReader var1, int var2) {
      try {

      StringReader var5 = var1;
      String var3 = var5.readString();
      ModuleManager var10000 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      Predicate<Module> lambdaLocal7 = var1x -> {
         int var7x = 110115921;
         Module var6x = var1x;

         for (String var5x : var6x.getAliases(var7x)) {
            String var9x = var3;
            String var8x = var5x;
            if (var8x.equalsIgnoreCase(var9x)) {
               return true;
            }
         }

         return false;
      };
      ModuleManager var6 = var10000;
      Optional var4 = var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal7);
      Optional var8 = var4;
      if (var8.isEmpty()) {
         String var10 = var3;
         DynamicCommandExceptionType var9 = m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e;
         throw var9.create(var10);
      } else {
         Optional var11 = var4;
         return (Module)var11.get();
      }
   
      } catch (Throwable $sourceException52) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException52);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      ModuleManager var3 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      List var4 = (List)var3.getRegistry();
      Stream var10000 = var4.stream();
      Function<Module, String> lambdaLocal6 = MioType1695::getName;
      Stream var5 = var10000;
      var10000 = var5.map(lambdaLocal6);
      SuggestionsBuilder var8 = var2;
      Stream var7 = var10000;
      return CommandSource.suggestMatching(var7, var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      d[0] = "\u00024o=]\u0000\f=(5Z\u001bA<etN.\u0019\u0005+a\u0004\u0016(\"\u0003(\u0000\t\u0004\u0002\u0012\u0004g\u0019\u0003\"1\u0003|\t\u001a:;\u0016G#$9p%G\u001c\nd72U)\u0018\u001f*\u0017_#\u0006h\u0013\u0013c;\u0000\u0005\u000e#s\u0007\u001a\u0013y'd\u0018(\u0018p1b\b]$\u0015\u001cl\u0019\u0001 %\"\f%_3\u0018)\u0000WW\u0016\u0003!n";
      d[1] = "\u0004x4\u0003\u001b\u0012\u001ap.LS\u0012\u0000z6\u000bZ\t@I0\u0007Q\u000e\rx6\u0007";
      d[2] = "4\\b>i=*Txq\b8*T{1&$";
      d[3] = boolean.class;
      e[3] = "java/lang/Boolean";
      d[4] = "\u0016%t,O*\u001d*ec.$\u0016!a9";
      d[5] = "|Qv1\u0000\u0018u_uxC\u0015mW|~\t\u001ezL5L\u0019\u0005vP|M\b\u0016{[i";
      d[6] = "\u0012\u001fjPK\u0006\u0019\u0010{\u001f6\u001e\n\u0017rV";
      d[7] = "q[UEr xUV\f1-`]_\n{&wF\u0016\u000eg,wDL\u0002p!a\u001a|\u0012q.\u007f][(p\"\u007fUV\u000fZ7qQH\u001fv |`A\u001bz";
      d[8] = "m`r\u0016&Adnq_eL|fxY/Gk}1]3Mk\u007fkQ$@}!\\W&Coa{k2@zng}3Mk\u007fkQ$@";
      d[9] = "}{\u0001ik\u0016srFal\r>s\u000b G:g[JhIO_sj7n>\u007fz~bLA&YKo{(b)Xp7\u0017rmGRK<^xIC@6R)Zn@6HZHnc*c\u007f{CC.UiF<O0A|DEHN\"yGR4 dNehe\u001f$K\u0018IN\u001cD'jIC";
      d[10] = long.class;
      e[10] = "java/lang/Long";
      d[11] = int.class;
      e[11] = "java/lang/Integer";
      d[12] = "\u000f\rOJ?.\u000f\rX\u00163!\u0015FX\b34\u00127\tQdv";
      d[13] = "\u0004W\fU~,\n^K]y7G_\u0006\u001cV\u0013Z\u0003`~\u007f!;\nl}' \u0007e[Pyp\u001c\u000bVt@ %^@js/\\Zi\u000em\r\u0007^F@#\u0017*]@J\"u\"]Z\\y(!\u007fljy6Q\u0007S_]v\ny\u0015h\"s\u0018a\u0015rT3QsMyE01FO{rw^^\u001anO";
      d[14] = "]\u0012z`3%(2qo\"jU*bh+#=";
      d[15] = ";E!dZj5Lfl]qxM+-Bv?LkFZ`\u001cVBM\u007fp:XkK\u007fc\u0007oU1\u0006]\u0014j~Sqg2v\u007f@\\=`tKJ\\s%hz_wC\u0010\u0019]eeH\u0012s=_pS<Z_b`n\u0013\u0015\u007fa\u007f1\fO{CU4\u0012syEu\\\u001ebA|z]4GekR";
      d[16] = "\u001d\u007fy\u0002H5\u0003wcM%/\u001brj\u0000\u0012)\u0018p";
      d[17] = "17sO\u000fR/?i\u0000mN(\"";
      d[18] = "Q|N\u0014\r'OtT[P&IxY\u0018\r\u0001Oo]\u0014N";
      d[19] = "wi\u001dr\u0001pia\u0007=Ipsk\u001fz@k3N\u001e}Lqtg\u0005";
      d[20] = "\t4\u0003?:]\t4\u0014c6R\u0013\u007f\u0014}6G\u0014\u000eE `\u0006";
      d[21] = "B(\r\u007fN2K&\u000e6\r?S.\u00070G4D5N\"V:F\"\u0013%J2Oi3$D:D4\u00148L3R\u0005\u00158O9D5";
      d[22] = "\n}\u001cv4^\u0014u\u00069yD\u000e\u007f\u001fehN\u000ehDTuF\u0010p\u000fc{I\fy,bn^\u0012y";
      d[23] = "fC\u00079f\u000b9\u0003\u0006Vi\u0018)!:\u0007gf8\u001b&0mTf\u0014\u001a7qzT$\u001f\u001avhkA\u0017+6xN$\u0006\u001ajLl\u0005\u0005\u001fG[@\u0004A7pIWE\u0007os_WL%3I\u007fT?B\rp\u000bx\u001c%<as^\f#\u0006Un`;\u00115^O@\u001a#*WZ{\u0006EiJ~d8z*|F4\u0003\u0005?oF\u0005D\u001e14\r:AAk04";
      d[24] = "\u001a(i\u0004#8Us/C\u00190G2s\u0018u\u0002\u0011v*A\"U\u0016--\u001ac(\u0016-|\u0006\u0019eL4hEt*\u0017r/\u007f";
      d[25] = "R6\u0002>\u0000xWiX:9&\u0010\u001f\u0000~E6khYeZ&\u0002<\u0014a@G";
      d[26] = "G\u000eMP|\nBQ\u0017TEZ\u0013\u0016*S{\r\u0004PE\u000e*T\u001cj";
      d[27] = "t5$.: t5u2@#!2g&\u00073Hm$s:g'0u*\"]t5$.: t5u2@";
      d[28] = "&\u0011:<\u001f=yQ;S\u001ao9u*<\u0014y9U6S\u001fd'\u0017$)\u000e:8RG";
      d[29] = "A\u000e\u0007dH\u0001\u0011\u000eDf\"\u0011\u001d\u0018qeC\u0017\u000b\tC\u0001\u001d\u000f\u001bU\u00049D\u0011\u001f\u001e8hI\u0002A[\b:PD\u0016d";
      d[30] = "U\u0006Ndtr\u0000\u0003\u00041\u001a5\u0003\u0012\u0012\u0005f5\u000f\u001d\u0011^&,P\u001e\u0004#&,\u0001\u0002~";
      d[31] = "9<zCj4\u007f&z\u0018W<\u007f!+\u0004:W>rz\u0002m8c##\u001aWjy*z\bh4l\"=x";
      d[32] = "I\u0005hdv\"M\u0000o(\u0014\u00133\u0019E\u0004u*\u0018\u0002)\u000f)x\t!K\u0011+\u0018.\u0006p.qyJ!s'ey.!.5]\u001a\u0006?Dhk\u0018>,}>i%5_~iZ,9\u0006[/X;.\u000eI\tL:(1%\u001fP$7^v/f/K\"s\bD\u0007\u0019XE\u000eT*=&dlT1\u0017-TU+!\f]/,f(\b[\u0014je*F],3{.\ra";
      d[33] = "Vz\u0007E)NVzVYS^\u0013dPD(r\u0005\u007f^Z>x\u0003bT oPT|C]oP\u0005`9\u001aoP\txPN\"T\u0013\u0019";
      d[34] = "B`P2MdBbI:t\"Uq]2\u0011YE0T7\r!\u0015fW=t";
      d[35] = "bj(\u0015 \u001ab`~\fD\u0010bac\u0013DSv+\"\u0010y\u0006saw~{\u0019`*$F\"\u0007da\u0018O.Wnqg\u001f.\u0014l\u001b";
      d[36] = "r^yB`%\"\bzH\u00198w\u001d\u001dBt9rZyB}e`eq\u0015}1g\u001d!C~;\u001e";
      d[37] = "#LG8%s#\u001dC\u007fGw#_@a+E\u007f\u0019\u001e:G~uGL\u007f?.#DF\u0006*w \u001cL6&(<\u001e h:\".\u0012Ag:(p#";
   }

   static {
      long[] var15 = new long[]{
         -7719733930052599589L,
         -5696375489001663176L,
         -8339529184105473891L,
         2622989086167790966L,
         -7694475703255860317L,
         -4588800216031758960L,
         -6860421014751434671L,
         4577796726292608767L,
         -1210928508446473032L
      };
      b = var15;
      Integer[] var16 = new Integer[9];
      c = var16;
      Object[] var17 = new Object[]{
         "\u00024o=]\u0000\f=(5Z\u001bA<etN.\u0019\u0005+a\u0004\u0016(\"\u0003(\u0000\t\u0004\u0002\u0012\u0004g\u0019\u0003\"1\u0003|\t\u001a:;\u0016G#$9p%G\u001c\nd72U)\u0018\u001f*\u0017_#\u0006h\u0013\u0013c;\u0000\u0005\u000e#s\u0007\u001a\u0013y'd\u0018(\u0018p1b\b]$\u0015\u001cl\u0019\u0001 %\"\f%_3\u0018)\u0000WW\u0016\u0003!n",
         "\u0004x4\u0003\u001b\u0012\u001ap.LS\u0012\u0000z6\u000bZ\t@I0\u0007Q\u000e\rx6\u0007",
         "4\\b>i=*Txq\b8*T{1&$",
         boolean.class,
         "\u0016%t,O*\u001d*ec.$\u0016!a9",
         "|Qv1\u0000\u0018u_uxC\u0015mW|~\t\u001ezL5L\u0019\u0005vP|M\b\u0016{[i",
         "\u0012\u001fjPK\u0006\u0019\u0010{\u001f6\u001e\n\u0017rV",
         "q[UEr xUV\f1-`]_\n{&wF\u0016\u000eg,wDL\u0002p!a\u001a|\u0012q.\u007f][(p\"\u007fUV\u000fZ7qQH\u001fv |`A\u001bz",
         "m`r\u0016&Adnq_eL|fxY/Gk}1]3Mk\u007fkQ$@}!\\W&Coa{k2@zng}3Mk\u007fkQ$@",
         "}{\u0001ik\u0016srFal\r>s\u000b G:g[JhIO_sj7n>\u007fz~bLA&YKo{(b)Xp7\u0017rmGRK<^xIC@6R)Zn@6HZHnc*c\u007f{CC.UiF<O0A|DEHN\"yGR4 dNehe\u001f$K\u0018IN\u001cD'jIC",
         long.class,
         int.class,
         "\u000f\rOJ?.\u000f\rX\u00163!\u0015FX\b34\u00127\tQdv",
         "\u0004W\fU~,\n^K]y7G_\u0006\u001cV\u0013Z\u0003`~\u007f!;\nl}' \u0007e[Pyp\u001c\u000bVt@ %^@js/\\Zi\u000em\r\u0007^F@#\u0017*]@J\"u\"]Z\\y(!\u007fljy6Q\u0007S_]v\ny\u0015h\"s\u0018a\u0015rT3QsMyE01FO{rw^^\u001anO",
         "]\u0012z`3%(2qo\"jU*bh+#=",
         ";E!dZj5Lfl]qxM+-Bv?LkFZ`\u001cVBM\u007fp:XkK\u007fc\u0007oU1\u0006]\u0014j~Sqg2v\u007f@\\=`tKJ\\s%hz_wC\u0010\u0019]eeH\u0012s=_pS<Z_b`n\u0013\u0015\u007fa\u007f1\fO{CU4\u0012syEu\\\u001ebA|z]4GekR",
         "\u001d\u007fy\u0002H5\u0003wcM%/\u001brj\u0000\u0012)\u0018p",
         "17sO\u000fR/?i\u0000mN(\"",
         "Q|N\u0014\r'OtT[P&IxY\u0018\r\u0001Oo]\u0014N",
         "wi\u001dr\u0001pia\u0007=Ipsk\u001fz@k3N\u001e}Lqtg\u0005",
         "\t4\u0003?:]\t4\u0014c6R\u0013\u007f\u0014}6G\u0014\u000eE `\u0006",
         "B(\r\u007fN2K&\u000e6\r?S.\u00070G4D5N\"V:F\"\u0013%J2Oi3$D:D4\u00148L3R\u0005\u00158O9D5",
         "\n}\u001cv4^\u0014u\u00069yD\u000e\u007f\u001fehN\u000ehDTuF\u0010p\u000fc{I\fy,bn^\u0012y",
         "fC\u00079f\u000b9\u0003\u0006Vi\u0018)!:\u0007gf8\u001b&0mTf\u0014\u001a7qzT$\u001f\u001avhkA\u0017+6xN$\u0006\u001ajLl\u0005\u0005\u001fG[@\u0004A7pIWE\u0007os_WL%3I\u007fT?B\rp\u000bx\u001c%<as^\f#\u0006Un`;\u00115^O@\u001a#*WZ{\u0006EiJ~d8z*|F4\u0003\u0005?oF\u0005D\u001e14\r:AAk04",
         "\u001a(i\u0004#8Us/C\u00190G2s\u0018u\u0002\u0011v*A\"U\u0016--\u001ac(\u0016-|\u0006\u0019eL4hEt*\u0017r/\u007f",
         "R6\u0002>\u0000xWiX:9&\u0010\u001f\u0000~E6khYeZ&\u0002<\u0014a@G",
         "G\u000eMP|\nBQ\u0017TEZ\u0013\u0016*S{\r\u0004PE\u000e*T\u001cj",
         "t5$.: t5u2@#!2g&\u00073Hm$s:g'0u*\"]t5$.: t5u2@",
         "&\u0011:<\u001f=yQ;S\u001ao9u*<\u0014y9U6S\u001fd'\u0017$)\u000e:8RG",
         "A\u000e\u0007dH\u0001\u0011\u000eDf\"\u0011\u001d\u0018qeC\u0017\u000b\tC\u0001\u001d\u000f\u001bU\u00049D\u0011\u001f\u001e8hI\u0002A[\b:PD\u0016d",
         "U\u0006Ndtr\u0000\u0003\u00041\u001a5\u0003\u0012\u0012\u0005f5\u000f\u001d\u0011^&,P\u001e\u0004#&,\u0001\u0002~",
         "9<zCj4\u007f&z\u0018W<\u007f!+\u0004:W>rz\u0002m8c##\u001aWjy*z\bh4l\"=x",
         "I\u0005hdv\"M\u0000o(\u0014\u00133\u0019E\u0004u*\u0018\u0002)\u000f)x\t!K\u0011+\u0018.\u0006p.qyJ!s'ey.!.5]\u001a\u0006?Dhk\u0018>,}>i%5_~iZ,9\u0006[/X;.\u000eI\tL:(1%\u001fP$7^v/f/K\"s\bD\u0007\u0019XE\u000eT*=&dlT1\u0017-TU+!\f]/,f(\b[\u0014je*F],3{.\ra",
         "Vz\u0007E)NVzVYS^\u0013dPD(r\u0005\u007f^Z>x\u0003bT oPT|C]oP\u0005`9\u001aoP\txPN\"T\u0013\u0019",
         "B`P2MdBbI:t\"Uq]2\u0011YE0T7\r!\u0015fW=t",
         "bj(\u0015 \u001ab`~\fD\u0010bac\u0013DSv+\"\u0010y\u0006saw~{\u0019`*$F\"\u0007da\u0018O.Wnqg\u001f.\u0014l\u001b",
         "r^yB`%\"\bzH\u00198w\u001d\u001dBt9rZyB}e`eq\u0015}1g\u001d!C~;\u001e",
         "#LG8%s#\u001dC\u007fGw#_@a+E\u007f\u0019\u001e:G~uGL\u007f?.#DF\u0006*w \u001cL6&(<\u001e h:\".\u0012Ag:(p#"
      };
      d = var17;
      String[] var18 = new String[38];
      var18[3] = "java/lang/Boolean";
      var18[10] = "java/lang/Long";
      var18[11] = "java/lang/Integer";
      e = var18;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 1877087939);
   }
}
