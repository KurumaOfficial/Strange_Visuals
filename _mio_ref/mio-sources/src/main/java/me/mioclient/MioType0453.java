package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0453 implements ArgumentType {
   private static int protectionSeed = -1676925296;
   private static final String a = "Kit %s doesn't exist";
   private static final long[] b;
   private static final Integer[] c;
   private static final Object[] d;
   private static final String[] e;

   public MioType1128 parse(StringReader var1, int var2) {
      try {

      int var7 = ((-1310434357 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      StringReader var6 = var1;
      String var3 = MioType1294.readString(var6, var7);
      MioType0327 var8 = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
      List var9 = (List)var8.getRegistry();
      Iterator var4 = var9.iterator();

      MioType1128 var5;
      String var13;
      String var14;
      do {
         Iterator var10 = var4;
         if (!var10.hasNext()) {
            DynamicCommandExceptionType var17 = new DynamicCommandExceptionType(var0 -> {
               String var10000x = a;
               Object[] var2x = new Object[]{var0};
               String var1x = var10000x;
               String var3x = String.format(var1x, var2x);
               return Text.literal(var3x);
            });
            String var16 = var3;
            DynamicCommandExceptionType var15 = var17;
            throw var15.create(var16);
         }

         Iterator var11 = var4;
         var5 = (MioType1128)var11.next();
         MioType1128 var12 = var5;
         String var10000 = var12.getName();
         var14 = var3;
         var13 = var10000;
      } while (!var13.equalsIgnoreCase(var14));

      return var5;
   
      } catch (Throwable $sourceException22) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException22);
      }
}

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      MioType0327 var3 = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
      List var4 = (List)var3.getRegistry();
      Stream var10000 = var4.stream();
      Function<MioType1128, String> lambdaLocal6 = MioType1128::getName;
      Stream var5 = var10000;
      var10000 = var5.map(lambdaLocal6);
      SuggestionsBuilder var8 = var2;
      Stream var7 = var10000;
      return CommandSource.suggestMatching(var7, var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         4817078722345444457L,
         6131012923961561518L,
         -2342262775987563577L,
         -6436035958996715761L,
         -1771460808699591057L,
         -6472755231201574030L,
         -4577493527267632697L,
         8775071629200944004L,
         -5624417202220139750L,
         -1890249454494130856L,
         -2641566371686927291L,
         -4546179652955484695L,
         -7916356857733965943L
      };
      b = var0;
      Integer[] var1 = new Integer[13];
      c = var1;
      Object[] var2 = new Object[]{
         "0Y^Y\u001f\n>P\u0019Q\u0018\u0011sQT\u00101W\f\t\u001fD\u0006\u001d\tk7G\u0004\f\u0007T\u0015Z@R*r\u0017M&T1\rB\\=S*\r(y\u0001W\u0018E5\u0007\u0006'$\r$YB\n3N=\u0003?)\u0016_!\u00011W5V*\u0006C\r\u0015p<\\\u001a,\bkCN 5\u0015SH]AQieI[AW\u0012r\u0014Y5",
         "\u0006\u0007*PGF\u000f\t)\u0019\u0004K\u0017\u0001 \u001fN@\u0000\u001ai-^[\f\u0006 ,OH\u0001\r5",
         int.class,
         ":0z3\\m49=;[vy8pzPD=#3,^Q=%\u0000h\u0006` $\u0003&\u0003E\u001d\"c\u0016\u0000t- #7pk\u00011.\u0007gI\u0000$=\u001f\\r/\u0005,$xD3\u0004\u001c\u0006Yen\u0004;\u0019mq\u001b\u0013\u0011&yi%4\u0018'|X<\u001a3\u0016gs\u00022l\ngO`\u00016jpld\u001e7\u0017\u0000",
         "\r]p|C3\u0003T7tD(NUz5P\u001d\u0016l4 \u001a%'K\u001ci\u001e:\u000bk\rEy*\fK.Bb:\u0015S$WY\u0010+PodY/\u0005\r(sK\u001a\u0017v5VA\u0010\t\u0001\fR}\b\u000fl\u0011bm4\u0015zffz+'qop|;RM\n]r*\u000eI:c\u0012\u0016PZ\u0007h\u001edX\u007f\u001c`p",
         "iGb\u0003\u00167wOxL{-oJq\u0001L+lH",
         "\u0005~K\u0013@\u001d\u001bvQ\\\"\u0001\u001ck",
         "\u0004uXv=g\u001a}B9`f\u001cqOz=A\u001afKv~",
         "hPE\u0002rAvX_M:AlRG\n3Z,wF\r?@k^]",
         "K~\u0010QveK~\u0007\rzjQ5\u0007\u0013z\u007fVDVN,>",
         "ID\u0000<:n@J\u0003uycXB\ns3hOYCa\"fMN\u001ef>nD\u0005>g0fOX\u0019{8oYi\u0018{;eOY",
         "\u00065[$\u001bJ\u0018=AkVP\u00027X7GZ\u0002 \u0003\u0006ZR\u001c8H1T]\u00001k0AJ\u001e1",
         "BM@V[*LD\u0007^\\1\u0001EJ\u001fw\u0006Xm\u000bWys`E+\b^\u0002@L?]|}\u0019o\nPK\u0014]\u001f\u0019O\u0007+M[\u0006m{\u0000aN\b|p\nm\u001f\u001bQp\nwl\tQS\u0016\\I:|s\u0012j_\u0007\u0003\u007f\f~J\u0005zxr\u001dO\u0006m\u0004\u001c[x$WU#\u001b}Yv~ {\u0011+vs",
         long.class,
         "K\u000bzH~rU\u0003`\u0007\u0019sD\u0018m]?u",
         "s>W\u0012Htx1F])zs:B\u0007",
         "I]pqWX@Ss8\u0014UX[z>^^O@3:BTOBi6UYY\u001cY&TVG[~\u001cUZGSs;\u007fOIWm+SXDfd/_",
         "Ak)QqtHe*\u00182yPm#\u001exrGvj\u001adxGt0\u0016suQ*\u0007\u0010qvCj ,euVe<:dxGt0\u0016su",
         ":o9\u0012\u0012P1`(]oH\"g!\u0014",
         boolean.class,
         "d9\u0018<\u00042j0_4\u0003)'1\u0012u\u0007(9\u0011t\u0010\u0001\rx\u0004s\u001d::Fkz#\u001a+9\u000bd&T:bl\u0007\u0017>lO.W+8jZ$u\u0007.\u001f_\b\u0005 \n<8\u000eu\u0006\u0017(a5A\u0006]\fnm`\u001d\u0003:GjW&\u001980\u000bg%\u00147f\u0005P\"\u001b\u001cQhn\"\u000b\u0019fjb \u0003",
         "gb&T\u001b\n\u0012B-[\nEsL&P\u000e\u001f\u0007",
         "\u001aq\u0000+}\u001c\u001aq\u0017wq\u0013\u0000:\u0017iq\u0006\u0007KF0&D",
         "x\u0006\u0014:Kox\u0006\u0003fG`bM\u0003xGue<U&\u00136",
         "s\u0012\u0001\u0019zQ\u007fRG\u0018D\u000e/\u0018\u0001{-\fy\b\u0018\u0007+\u000fr\u0010}",
         "v@f'\"Hw[ad\u001e\u001bzB}qbuv@f'\"Hw[ad\u001e\u001b U((`\u001f`X}\u0018u\rc\u0007$%t\u0016dD\u0018",
         "&\u0017\u0015\u00043\u001a'\u000eH\u0017B\u0011%\nO\u001d.#tM\u0013Ezt#\u000eQE~I\"\u0015V\u0006B\u001bw\u0004O\u0010z\u000e5\u001c@z",
         "\u001d:\u0010w\u0010}Hj\u00193u`K\u007f!d\u001an]\u007f\u0001xu4X>K2\u000ef_>\u0011\t",
         "v\u001d\u0012Uo\u001fw\u0006V\u0016\u001dLf\u0010\u0007Tp'u\u0019UHx[s\u001a^P\u001dL'\u0018ROaZ\"L\u0004(",
         "U)&\u0006n<\u001e` Q\u001eS!(Kk\u007fj\n3'`#8\u001b\u0010E~!X<7~A{9X\u0010}Ho9<\u0010 ZWZ\u0014\u000eJ\u0007aX,\u001dsQce'np\u0006Pl+7U@R{<?GfFz:\u0000+pZd%ox@loY\u0013}gNG\u000biKa^j/\u0017j\u0003^q\u0005\u001cZ:/;\u0015! Wyg\f:\u001a\u0003po_3d\u0004umZP",
         "h1\u0010y\n1i*\u0017:6az4\u0007\"MMl/\t<[Gj2\u0003F]t}vR{\\oz5n*U38+\u00179PqcI",
         "Oyd\u000f\"iF>*s9mQz7sx:I1!\t$zLfZJ/j\u0011b$M*h\u0014\u0001`\nzo\u0012ge\u000fyk+",
         "sCyg\t\u0012+\u0014|je\u00023Sk~\u0000yrE`l^\u00182D<pe",
         "}s\raB\u000bq3K`|R%r7n\fNLe\u0012<GP5v\u0017~\u001c2",
         "N\u0003mg2XI\rp\u007f\u000eINUyMrIBZz\u00167\rA\fnlkMD[\u0015/`]\u0019_k(e_\u001c<~np\f\u001f\u0001\u007fuwO#",
         "\u001e\fXR80\u001b\t[V\u00019I\t%Pd;$\u001e\u001bG>j\u0019\u001f\u0000@}V",
         "UBX;*\u0001\r\u0015]6F\u000b\u0015E]\":\r\u0013(\u00161:\bW\u0011\u001aq|\ti",
         "O\u0014uPPU\u000f\u0015)LkQ\u001b\u0000\u0013\u0016\u001bO\u0010\u0005|LTI\bx.G\rOI\u0019nFQSr",
         "RmPvcT\nx\u0013y\u0012C\u0001hN!~q].\u0010z\u0012\u001b\u0000rU}s[\u0001.IF-\u001f\\lOxm\\\u0016v.ycY\u0007p@&q\\\u0005\u0014"
      };
      d = var2;
      String[] var3 = new String[39];
      var3[2] = "java/lang/Integer";
      var3[13] = "java/lang/Long";
      var3[19] = "java/lang/Boolean";
      e = var3;
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, -1864041083);
   }
}
