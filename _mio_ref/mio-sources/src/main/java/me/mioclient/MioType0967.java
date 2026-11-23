package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0967 implements ArgumentType {
   private static int protectionSeed = -1992294467;
   private static final String a = "Filter not found \u0001";
   private static final long[] b;
   private static final Integer[] c;
   private static final Object[] d;
   private static final String[] e;

   public MioType0248 parse(StringReader var1, int var2) {
      try {

      int var5 = ((844533344 + (protectionSeed - var2) >>> 6 | 844533344 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      int var7 = Integer.reverseBytes(var5) ^ protectionSeed;
      StringReader var6 = var1;
      String var3 = MioType1294.readString(var6, var7);
      int var10 = ((-1865477087 + (protectionSeed ^ var2) ^ 24) >>> 10 | (-1865477087 + (protectionSeed ^ var2) ^ 24) << 22) - (var2 << 11) ^ 281087;
      String var9 = var3;
      MioType1451 var8 = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
      Optional var4 = var8.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var9, var10);
      Optional var11 = var4;
      if (var11.isEmpty()) {
         DynamicCommandExceptionType var10000 = new DynamicCommandExceptionType(
            var0 -> {
               Object var1x = var0;
               String var2x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(a);
               return Text.of(var2x);
            }
         );
         String var13 = var3;
         DynamicCommandExceptionType var12 = var10000;
         throw var12.create(var13);
      } else {
         Optional var14 = var4;
         return (MioType0248)var14.get();
      }
   
      } catch (Throwable $sourceException37) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException37);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      int var4 = -295149284;
      MioType1451 var3 = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
      Stream var10000 = var3.m$$zl3scvBdjxox9kgakU7GHZUSWJdGbGb8VHS8nFBLbmprBC7BRWHKq4RLn3Z1ANDY4j7Id7A4fjjkJYcGAQrisoc0XWkxwUQ59(var4);
      SuggestionsBuilder var6 = var2;
      Stream var5 = var10000;
      return CommandSource.suggestMatching(var5, var6);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         1951090107354674988L,
         -940361832206219878L,
         -1317280630924586072L,
         3714812158238501214L,
         -8303015728686725830L,
         5638379814801470843L,
         -5681343833520602781L,
         -3339643799812506096L,
         -8761924133931911071L,
         3568656141192434607L,
         5738517368233636523L,
         1960723163994551084L,
         7070178618167226937L,
         -3771731743209683722L,
         7338904578077630692L,
         1072258401957074598L,
         -8507425162405033140L,
         70155193120173339L,
         -6956379190069640386L,
         5920730318374000857L,
         1598667235005663993L,
         -6517493479180977642L,
         4337626160316044976L,
         7799138442085374354L,
         8016479098087579608L,
         -2188636017010986426L,
         -5652256934681413085L
      };
      b = var0;
      Integer[] var1 = new Integer[27];
      c = var1;
      Object[] var2 = new Object[]{
         "}\\\u0000%a\bsUG-f\u0013>T\nlM$g|K$CQ_Tk{d \u007f]\u007f.F_&~J#q6b\u000eY<=\trJF\u001eA\"^_H\u000fJ(R\u000e[\"J(H}I\"i4cXz\u000fI0UNGpE.A[E\tBP\"^F\u001e>>did$o\u0001$l\u0019\u0005D\u0002D\u0000k\u0005I",
         long.class,
         int.class,
         "?4<\u0019\u001dc1={\u0011\u001ax|<6P,t\u00020W2<Ee=t\u0018&\u007f\u00184v\u0005Mz\u001f\u001f\\ \fb\u00187_\u001f\u001fE?d\u007f?\u001a=ef^:0;\u0000hUM9]\u0000\u001fGA\fi\u0003`Y!\u0003k\u0016e@\u0000>[\u0016(z$\u0002Dc3@#EO\u0019\"Q\u001aB{3)z\u001f\u0017v=\u0010\\\u001e\u0006",
         "Z\u000e\u0013`x^S\u0000\u0010);SK\b\u0019/qX\\\u0013P\u001daCP\u000f\u0019\u001cpP]\u0004\f",
         "97d6^+7>#>Y0z?n\u007f\u000f\f\u001e69\u001c`\u0001 \u0018'<G4\u0006&\u0019l]#\u001d3\u0010\u0011s5#d\u001a\u0014O!=9:0q2>\u0003!\u0016N\u0014\u0002\n\u00001ts\u001bgs\t[!5\u0016\"\u0017U*\u001e<|+r=\r=\u00010cqd6'\u000e]+\f\u0014\u001d\u0015ys>b;,@0?\u001f81E",
         "^\u0015I4\u007fA@\u001dS{\u001eD@\u001dP;0X",
         boolean.class,
         "o2\n\t-\u000bd=\u001bFL\u0005o6\u001f\u001c",
         "\u0016T\u001f\u0000}\u0010\u0018]X\bz\u000bU\\\u0015Id\u001d<fd_^(7bP[sO/wC_RF\u0016Td\u001fD(\u0017\u0003c*m+3dX.#O\u001ecU\u001fa\rBeX^}\b\u001f\\i$u2N\u0006p\u0004r)\u000bc},P\u0010\u001a@b\u001bZ==F|\u0003[\u0010)Ah!S\u0011OP{<v'-gX\u001bv",
         "XZ\u001ed\u0018\fSU\u000f+e\u0014@R\u0006b",
         "3\u0011I^\u0017,:\u001fJ\u0017T!\"\u0017C\u0011\u001e*5\f\n\u0015\u0002 5\u000eP\u0019\u0015-#P`\t\u0014\"=\u0017G3\u0015.=\u001fJ\u0014?;3\u001bT\u0004\u0013,>*]\u0000\u001f",
         "+8\u0007P\u0012n\"6\u0004\u0019Qc:>\r\u001f\u001bh-%D\u001b\u0007b-'\u001e\u0017\u0010o;y)\u0011\u0012l)9\u000e-\u0006o<6\u0012;\u0007b-'\u001e\u0017\u0010o",
         "\u0016\u0001\u0012\u0012\u000fa\u0018\bU\u001a\bzU\t\u0018[\f{K)~>\n^\n<y31i4Sp\r\u0011xK3n\b_i\u0010T\r95?=\u0016]\u000539(\u001c\u007f)%L-0\u000f\u000e\u0001oJ6\u007f(\u001c{\u0013\rK(V_\u001cUj3\bi5R]\b\u0012kB3m\u000b\u001fd\u0014=Z\f\u0010O#Pd\f\u0000J\u0014Rh\u000e\b",
         "k)5s\u0005\u0014`&$<b\u0016u-$wY",
         "!@cCU\u0011!@t\u001fY\u001e;\u000bt\u0001Y\u000b<z%X\u000eI",
         "E(4rA|[ .=\u001c}],#~AZ[;'r\u0002",
         "|^\u0011AK\u000e|^\u0006\u001dG\u0001f\u0015\u0006\u0003G\u0014adW^\u0011U",
         "}dJ6W\u000etjI\u007f\u0014\u0003lb@y^\b{y\tkO\u0006ynTlS\u000ep%tm]\u0006{xSqU\u000fmIRqV\u0005{y",
         "IWxGvNW_b\b;TMU{T*^MB e7VSZkR9YOSHS,NQS",
         "pB\u001c\\h%#W\u000eZ\n2tO\u001fAf\u0000\"\u000bF\u00181W&\t\u000fO2k$VB]\n>hP\u0005Dxm}B\u0003&",
         "o\b8T\u0016No\u00158\bvV3\u0003=n\nV?\f>5MF0\u000b.Y\u0018L%WQ\f\u0004\u0011d\u0005,^LC#jn\u000f\u0006EfVlPKW^",
         "^W\u00046{(\u001cB\u001ck\u0016v\u0019c\u001f)jfb\u0013\u001a;d&\u0013GAh/\u0017",
         "2d?\u0010\u000e pq'McpcaAJ\u001aps&9O\u0003'g\u001d",
         "\u0007\\f\u000bw2\u0005\u0003+\u0019OpQ\u0002k\u000f\b`8[o\r25@^vZ&\u000e\u0007\\f\u000bw2\u0005\u0003+\u0019O",
         "$5\u00181\n~\u007f3\u00045wj6t\u0015hLtq&-`\u0015\u007f}(Vo\u0018fy\u0005XC7]G\u00038N\u001b@p\u0017\r<)OAh\u0001B=Kp=\u001fv=D%\u0012=S7Lcd=H\u00114Ha.J;^&:XM\u001b0Sd\tn\u0015lX\t\fC>V`9\u001ck\u001c7J\u0007\u0004|\bRCeV\fN}'b\bq\u001c5u%gf\u0013bk=\u001e1F1zX",
         "1_Bi<ajY^mAu#\u001er\u000e\u0011pQ\\\u0000>,]K`on\u001bzK~{\u000b3~}mr\u0013\u0004Wv|w\u0010y \u007foW\u000b\u0013h?k\ri>jQt^\n\u0007a0nd\u001a0Nq{\r\u0012\"}@^p\f:HoIx(+@kyt-\u0002lp\f\u0001\u0012\fZE\u007f\\0;}QC^T~*\u007f[\u0005h|u2I=m3-5]@?{\u007fr2\u0001-?wb\rC8'*\u000f",
         "Nu_=P\u001c\u00198\\w T\u001d0Ch \u0017\u001e$YzLB\u00141\u0005\u0005\u0019^IpWxK\u0016\u001b78>BA\u0011)_kC]HJ",
         "xze\u000f\u0007vvjc\u0013;v=g5\rV\u001dzs3\f\u0000e\u007fjd\u0018;-#w2O\u000b-*d'q",
         "\u000ftydMn\r=9]sX\u0017US<Js\f9X`\u0018b/[FbxE\b`y8\u0019!/cp,\u0019E/>b\u0014zm1T?\"xU\"mi E^Qn>\u0013LR\bKx\u0011[E\u0000Y^\u0005ZC?5H\u0019D\\Pfx/O ,c_\rgrVUY\u001dJV(t;\u001dQ|#D\u0002/^$\u0016zm<\u001cao=p`\u001bs\u0012o82\\\u001c",
         "c\u001d7Oc.3\u001e>J\u001f4?\u0011k_d#\u0018\u001ezHdNk\u001d;\u001fp39UiX\u001fw R<Jb%h\u0000{%",
         "\u000f`\u001bYj]\ra\u001e\nQR\t\"\u001a\u000e=`UdDUQ]\u00003\u000b\f(\nU`\u001ai:G\b\"D\u0012jN\u0014gz\u0005a\u0006]oA\u0003 [\u0015^"
      };
      d = var2;
      String[] var3 = new String[32];
      var3[1] = "java/lang/Long";
      var3[2] = "java/lang/Integer";
      var3[7] = "java/lang/Boolean";
      e = var3;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 1261905846);
   }
}
