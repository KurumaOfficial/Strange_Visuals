package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0118 implements ArgumentType {
   private static int protectionSeed = -1388455644;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public static MioType0962 getPreset(CommandContext var0, String var1, String var2, int var3) {
      try {

      Class<MioEnum0077> var9 = MioEnum0077.class;
      String var8 = var1;
      CommandContext<?> var7 = var0;
      MioEnum0077 var4 = var7.getArgument(var8, var9);
      Class<String> var12 = String.class;
      String var11 = var2;
      CommandContext<?> var10 = var0;
      String var5 = var10.getArgument(var11, var12);
      MioEnum0077 var14 = var4;
      MioType0151 var13 = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
      MioType0597 var10000 = var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
      Predicate<MioType0962> lambdaLocal16 = var1x -> {
         MioType0962 var2x = var1x;
         String var10000x = var2x.a();
         String var4x = var5;
         String var3x = var10000x;
         return var3x.equalsIgnoreCase(var4x);
      };
      MioType0597 var15 = var10000;
      Optional var6 = var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal16);
      Optional var17 = var6;
      if (var17.isEmpty()) {
         DynamicCommandExceptionType var21 = new DynamicCommandExceptionType(
            var0x -> {
               Object var1x = var0x;
               String var2x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var1x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
               return Text.of(var2x);
            }
         );
         String var19 = var5;
         DynamicCommandExceptionType var18 = var21;
         throw var18.create(var19);
      } else {
         Optional var20 = var6;
         return (MioType0962)var20.get();
      }
   
      } catch (Throwable $sourceException11) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException11);
      }
}

   public String parse(StringReader var1, int var2) {
      int var4 = (-894890011 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1258855280;
      StringReader var3 = var1;
      return MioType1294.readString(var3, var4);
   }

   @Override
   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      Supplier<Suggestions> lambdaLocal3 = () -> {
         MioType0151 var10000 = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
         String var10002 = recoveredText$0();
         Class<MioEnum0077> var7 = MioEnum0077.class;
         String var6 = var10002;
         CommandContext<?> var5 = var1;
         MioEnum0077 var9 = var5.getArgument(var6, var7);
         MioType0151 var8 = var10000;
         MioType0597 var2x = var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9);

         try {
            int var11 = -2128448820;
            MioType0597 var10 = var2x;
            var10.m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi(var11);
         } catch (Throwable var20) {
         }

         MioType0597 var12 = var2x;
         List var13 = (List)var12.getRegistry();
         Stream var21 = var13.stream();
         Function<MioType0962, String> lambdaLocal15 = MioType0962::a;
         Stream var14 = var21;
         Stream var3x = var14.map(lambdaLocal15);

         try {
            SuggestionsBuilder var17 = var2;
            Stream var16 = var3x;
            CompletableFuture var18 = CommandSource.suggestMatching(var16, var17);
            return (Suggestions)var18.get();
         } catch (Exception var19) {
            return null;
         }
      };
      return CompletableFuture.supplyAsync(lambdaLocal3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"\u008aKn&a\u00ad\u00c5!\u00f3\u00f3\u00dc\u00e2\u00d0\u0083\u00f6\u00cf]\u0010", "d\u0084\u00f7\u00b8c\u00b1\u0095\u00cd"};
      a = var0;
      String[] var1 = new String[2];
      b = var1;
      long[] var2 = new long[]{
         -1506294274330531738L,
         -1010860454674676777L,
         6580794399233293789L,
         -5240934141208321908L,
         -75931411473242047L,
         371934975463824774L,
         -4488938522207517121L,
         7032777919585389680L,
         140189482817361164L,
         -4530784313844836072L,
         -2909453978848233642L,
         4956607122974671025L,
         9041621077464154504L,
         -2528320964459985951L,
         -8435826046284252684L,
         5949548545597969228L,
         -3943236477782941783L,
         6229962970787535637L,
         7768675355937175527L,
         2332363151253586419L,
         -5956909714890347588L
      };
      c = var2;
      Integer[] var3 = new Integer[21];
      d = var3;
      Object[] var4 = new Object[]{
         "lB\u001ePt\u0014bKYXs\u000f/J\u0014\u0019)\u001cvC~\u007ft\"b\u0014\u0000Wz\u00156J\u0005{/\u0003Rk~\bS1{iZr\\HC\u001erGq\u001fDS}XR\u0011Y\u007fjP{0VKUJk\"bT\t[Q6fag\tMCKcEd\\\u0018M^iMG0HQHMI.U\u0013B\u0005*,wKQ^D",
         "v<y\u000b:Cx5>\u0003=X54sBao\u007fj\u001dQ\u001bJik4>*uU\u0017bP7MY?\u0019)\t\u0019n5\u0010\u000f;\u001dJ\u0015\u0003\u000f\u0005\u001f\u007f,\u000e\u0005\u001fH}\t\u0014\u0012\u001azZ\f\u0003\u0017#IS>/_\u0003\u0015K5%\u0000\u0001bN7%()Br\u000bnP4F\\;1\u00128~W4n\n\u001enT?d c",
         "$J7w^E*Cp\u007fY^gB=>|Y:}XK_`0bUS__-~Ck}k\r`qqM\\}\u007fKX}H+KX~\u0004A\u0011u*\u007f{~:uR-\u0002G\u0005VCs\u0007\u001f\rVJ}NR\u001bwhSXy,IM-VI:VO/eMp}!q\\a\u000f\u001fW~]y;BLIm",
         int.class,
         void.class,
         "eOf\t\u000bwkF!\u0001\fl&Gl@\u0018Y~~\"URaOY\n\u001cV~cy\u001b01ndY87*~}A2\"\u0011TCBy\u0011\u0011km\u001f>\u0006\u0003^\u007fd##\tTa\u0013\u001a'5Lg~\u0007\u0017%p}hp\u00132oOcy\u00054\u007f:_\u001c(:nf[,\u0016ZR8H\u0011\u001dV 0m\n\u00158",
         "w=\u001a\u001f\u00156i5\u0000Px,q0\t\u001dO*r2",
         "]`N\u001e\u000baTnMWHlLfDQ\u0002g[}\rS\t`Jj[DHMQbNQ\bj}`MD\u0003vJ",
         "\u0014~\u001eGz=\u001fq\u000f\b\u0007%\fv\u0006A",
         "g?\u0012U\\1l0\u0003\u001a11l-\u0017",
         "r\f\u000e\u007fHLy\u0003\u001f0)Br\b\u001bj",
         "3{p\u0015\u001dl-sjZ\u007fp*n",
         "\u0011@z@\u00134\u000fH`\u000fN5\tDmL\u0013\u0012\u000fSi@P",
         "?\u0007NXx^!\u000fT\u00175D;\u0005MK$N;\u0012\u0016z9F%\n]M7I9\u0003~L\"^'\u0003",
         "&5XJ\u0011\u000e8=B\u0005Y\u000e\"7ZBP\u0015b\u0012[E\\\u000f%;@",
         "\u007f\u0018\n\u0018\u0013\u001b\u007f\u0018\u001dD\u001f\u0014eS\u001dZ\u001f\u0001b\"L\u0007I@",
         "D\u0007&KCPM\t%\u0002\u0000]U\u0001,\u0004JVB\u001ae\u0016[X@\r8\u0011GPIF\u0018\u0010IXB\u001b?\fAQT*>\fB[B\u001a",
         "\u0011--DQ\u0002\u0011-:\u0018]\r\u000bf:\u0006]\u0018\f\u0017k_\nZ",
         "\u000e\u001a\u000bq3-\u0000\u0013Ly46M\u0012\u0001807S2g]6\u0012\u0012'`P\r%,Hin-4S(wkc%\bO\u0014Z\ts%\rDf\u000fu0\u0007fJ\u0019\u00005+\u0016m=#R-fK 7\u000b\u0016RKj\u0013\u0004NsP4%-IDk.'Z(th#(\f&Co,\u0003;K}o<\u0006\fIqm4",
         "r6'fh.{8$/+#c0-)a(t+d\u001bq3x7-\u001a` u<8",
         "\u0012\u001b\u000f7A'\f\u0013\u0015x\t'\u0016\u0019\r?\u0000<V)\f&\u001f>\u0011\u001f\u000b",
         ")Z\u0014@x;'SSH\u007f jR\u001e\tT\u00173z_AZb\u000bR\u007f\u001e}\u0013+[kK_lrx^Fh\u00056\bMY$:&LR{X\u0011\nY\\jS\u001b\u0006\bOGS\u001b\u001c{]Gp\u00077^njP\u0003\u0001HS\u0015\\\u001d\u0015]Ql[cvXR{'\r0opAv2pj\r`]1\u0010\u0006\u007f`P",
         long.class,
         "-\u0007+,\u0013-#\u000el$\u00146n\u000f!eI&7\u000f|\u001b6\u0010'\u0012O8(t\u00141J*C{\tU7\u0007<\u001b$04\u0007\u0014\u0014\n\u0005_08t:5K4<5\u00056u\u0005\u001f*\u0005$n+C1q\u0015q#M265p\u0006J$\u0014(I8\"\u000f7'|s\r\u00162\u001ak\u001b\u0018+p:\\)-;\tW@\u0006O",
         boolean.class,
         "cdK\u0018\u00045mm\f\u0010\u0003. lAQ57GU(L5\u0017eP7&+ KmV,\u0000oZX,\u0004\u000b\u000f^Q\u0013#\u001d\u00116E\u001c\u0010\u0000?bj&\u0018]+mP7&\u000b\u001fx7\u0015!\u0006\fOxW;+<ovWM\t\u0011]D'1&\u0002~b\u0001G\f5IYWA7=kv\u0010\u0007XhIg\u000e'4",
         "9Il\u001dCc'AvR\u000bc=Kn\u0015\u0002x}xh\u0019\t\u007f0In\u0019",
         "\f?\"\u00035k\u001278LTn\u00127;\fzr",
         "\\{b\\LzUua\u0015\u000fwM}h\u0013E|Zf!\u0017YvZd{\u001bN{L:K\u000bOtR}l1NxRua\u0016dm\\q\u007f\u0006HzQ@v\u0002D",
         "\u0002R\u0015WS$\u000b\\\u0016\u001e\u0010)\u0013T\u001f\u0018Z\"\u0004OV\u001cF(\u0004M\f\u0010Q%\u0012\u0013;\u0016S&\u0000S\u001c*G%\u0015\\\u0000<F(\u0004M\f\u0010Q%",
         "}x\u0002/_\t|.]~nR{k[y\u0002`-/\u0002 U7+t\u0004g\u0014O+l@fn\\y.\n/P]/q[\u001e",
         "T6x\u001d\u0012T\u001e;\u007f\boTC|D2>Z=m~.\tP\u000f3q\u0012\u000eL!\u0001A\u0017#K3>$\u001f\u0012\u000b#\u001bA\u000e#W\u00179`\r&z\u0000\u0015aI\u000eM\u0012\u0002 \u000fVN\u0004\u0002)-\nt$\u0001ZJ4MP-y-\u0005\\(\u000bi+?h55^\u0019\fc\u0014\u0015\u007f+\u0013j\u0001.cMPw%1]r\u000eX\u001dmi\r\u0016Z\u0000+\u0018\u0013\u001d\u0001U?g\u0010P\r\bP",
         "l\b\u0017\u0019R9j\r\u0018&S(\"48w]V3\u000e$@Wdm\u0001\u0018GKJ_1\u001djLX`T\u0015[\fHE1\u0004jP|g\u0010\u0007o}kK\u0011CGJy\\P\u0005\u001fIo\\Y'CsO_*@}J;s\t'L[CU\u0019!vo^k.\u0013Ed\u007fK\u000f!Zmjp\u0013G\u0019pNo-xVUiw\u0002FJM`\u000eQ\u001c\u0016\n;0\f\u001cV\t\u0004",
         "e(<iwpfe04\u0018n\u007f\u0017i+d~\u00045kc\"qa>g1a\u000f",
         "vnak/\u007f+n!h\u0010$c&:\u0012Q\u00053a*1.9 o\u000f0j?&q`9^\u001d\u0001R\u001enY;~c\u0014=^{\u0006z\u000f\u0005J\u001e\rI\u00155^q\u0005I::w/\u000fE:5!? E\u0000mO\u001buV2/p\u0010\u000b{m(B\u0019\u0011K\t4|\u0000&;;iq>\u0017I\u001b\u0010Z-\u0010S0W*}3em-\u007f911Ql.&7j,1k9+\n",
         "\r\nH\u0001t'\r\u0012\f\u0000\u000e!Y\r\n\u0015I10W\u0005\u0006\u007fg\t\u0015\b\u0000b_\r\nH\u0001t'\r\u0012\f\u0000\u000e",
         "<\bT\"Wl?EX\u007f8|0\u0006d&Jm,B]dGk1z",
         "T*!o\f\u0001\u001e'&zq\u000b\u00020\u001bm\u001e\u0005\u00140;qqX\u0004#?<\u001f\u0019\u00127}\u0000",
         ",j\n;\u0004\u0014qa\u00067y\u0005|y*1\u0016\u0017th\u00057yWr:\u001a1\u0001Wj~\u001bKG\u000b~x\u001b9\u0015\bikcu\u000b\u0014`=Z7\u0006\u0012}\u0005",
         "biAaI\n~?@\",Q{>X&A:?!O+\u0014\u0003},I6,Yx0V*\\F`>\nZ",
         "\u0004Z\u0005\u001em\u0006T\u001bD\u0019\u0011$.\u001b()p\u001d\u0005\u0000D\",O\u0014#&<./3\u0004\u001d\u0003tNW#\u001e\n`N3#C\u0018X-\u001b=)En/#.\u0010\u0013l\u0012(]\u0013D_\u001b$\u00046\u0002]\f3\f$$I\r53H2U\u0013*\\\u001b\u0002c\u0018V \u001e%A0\u0004Z(#Q\u001d $\tAQ\u0006\n/9x\u007f\u0017\u001a\u001c@\u001fv\u0018T\u0001yB-\n\u0005_\u0003\u0017i\bQc",
         "\u0003\u0013bB\u0003\u0014\u0003\u000b&Cy\u0001G\r4_\u0002-Q\u0016:A\u0014'W\u000b0;D\u000f\u0001\t'CD\u0017E\b]T\u001e\\\u0004\u000e8_\u0012\u000eGp",
         "H#`7E\u0014\u0017#/d{\u0006\u0004af?\n4\u0002hx0{\u0010G&ddF\u001c\u001dsn[JG\u0007u 2\u0015GH&\u001e",
         "\u0017\u001et&\b\u0006X\u001bmmf\u0001T\u001akv\u0003z\u0018\u001bf#\u0016\u0005G\u0006wrf",
         "zaJ\u0000Ms }L[.7|s\u0019bR7p|\u001a9B1lh\u0011\u0007T<xyu\u0003\u00121~&\u000fVV3*\u001aHZ\u00114kbHBU5\u0011",
         "{68I\bnw&*Ufev%\u0002@\u0003g\u001bd'\u0016\u001fpcd?R\u001e\n",
         "7\u001d%[\u0012\bh\u001dj\b,\u000ek[[\t^\u001fw\u001fbKS\u0019j'",
         "f{$\u001b\u0010O9f5J`U?xD\u0016\u0019V,c9\u001b\u0007L6\u0000t\\\u0000\f&\u007f+A\u0011]V",
         "R|X.^'J&\u0007%;\u007fVgV%WM\n!\b~;*@{\n2Du]j[BQsRb\r~\u0002%P$6s\u0001dW%_,\u0001+\u0004\u001b",
         "\u0017\u0016%^C'E\u0013$\u0012sc\u0011\u0006:\u0002sw\u0004\u00013\u000bMa\t\u0015\"oI'\u0004\u0013}\u0015\u001cc\u0006GAR\u0010$\u0001\u00069R\b`\u0000|"
      };
      e = var4;
      String[] var5 = new String[50];
      var5[3] = "java/lang/Integer";
      var5[4] = "java/lang/Void";
      var5[22] = "java/lang/Long";
      var5[24] = "java/lang/Boolean";
      f = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "category";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Preset not found \u0001";
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 95639989);
   }
}
