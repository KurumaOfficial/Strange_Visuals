package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.item.Items;
import net.minecraft.util.crash.CrashException;

public final class MioType1525 extends MioType1036 implements MioContract1416, MioContract1450 {
   private static int protectionSeed = 497862590;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] g;
   private static final String[] h;

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0491 var1) {
      Predicate<MioType1625> lambdaLocal3 = var1x -> {
         MioType0491 var3x = var1;
         MioType1625 var2x = var1x;
         return var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
      };
      MioType1525 var2 = this;
      Optional var4 = var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal3);
      return var4.isPresent();
   }

   public void m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW(String var1, int var2) {
      Predicate<MioType1625> lambdaLocal4 = var1x -> {
         MioType1625 var2x = var1x;
         String var10000x = var2x.a();
         String var4x = var1;
         String var3x = var10000x;
         return var3x.equalsIgnoreCase(var4x);
      };
      MioType1525 var3 = this;
      Optional var10000 = var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal4);
      Consumer<MioType1625> lambdaLocal6 = this::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ;
      Optional var5 = var10000;
      var5.ifPresent(lambdaLocal6);
   }

   public MioType1625 m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj(String var1, int var2) {
      int var3 = ((-2048280375 + (protectionSeed - var2) >>> 6 | -2048280375 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      return new MioType1625(var1, Items.EMERALD, Items.DIAMOND_SWORD, Integer.reverseBytes(var3) ^ protectionSeed, new ArrayList());
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1625 var1) {
      MioType1625 var2 = var1;
      if (var2.b() != Items.EMERALD) {
         MioType1625 var3 = var1;
         if (var3.c() != Items.EMERALD) {
            return false;
         }
      }

      return super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();
      MioType1525 var5 = this;
      List var6 = (List)var5.getRegistry();
      Iterator var3 = var6.iterator();

      while (true) {
         Iterator var7 = var3;
         if (!var7.hasNext()) {
            String var10001 = recoveredText$0();
            JsonArray var15 = var2;
            String var14 = var10001;
            JsonObject var13 = var1;
            var13.add(var14, var15);
            return var1;
         }

         Iterator var8 = var3;
         MioType1625 var4 = (MioType1625)var8.next();
         MioType1625 var10 = var4;
         Gson var9 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
         JsonElement var12 = var9.toJsonTree(var10);
         JsonArray var11 = var2;
         var11.add(var12);
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var5 = var1;
      JsonObject var10000 = var5.getAsJsonObject();
      String var7 = recoveredText$0();
      JsonObject var6 = var10000;
      JsonArray var8 = var6.getAsJsonArray(var7);
      Iterator var2 = var8.iterator();

      while (true) {
         Iterator var9 = var2;
         if (!var9.hasNext()) {
            return;
         }

         Iterator var10 = var2;
         JsonElement var3 = (JsonElement)var10.next();

         try {
            Class<MioType1625> var13 = MioType1625.class;
            JsonElement var12 = var3;
            Gson var11 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
            MioType1625 var15 = var11.fromJson(var12, var13);
            MioType1525 var14 = this;
            var14.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15);
         } catch (Throwable var17) {
            var17.printStackTrace();
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$1();
   }

   // $VF: synthetic method
   @Override
   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1193 var1) {
      MioType1625 var3 = (MioType1625)var1;
      MioType1525 var2 = this;
      return var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   // $VF: synthetic method
   @Override
   public boolean register(Object var1) {
      MioType1625 var3 = (MioType1625)var1;
      MioType1525 var2 = this;
      return var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"qV\u00b5\u0092\u009e\u00c94N\u001e\u0081\u00b0", "MP2Rn\u00d1", "\u00dcW\u0000\u00b2(\u00cd"};
      c = var0;
      String[] var1 = new String[3];
      d = var1;
      long[] var2 = new long[]{-5018495524615243638L, 1754852871250990517L, -8072592346842910897L, 6819745171829773258L, 8396652129461937507L};
      e = var2;
      Integer[] var3 = new Integer[5];
      f = var3;
      Object[] var4 = new Object[]{
         "X\u001d? K1V\u0014x(L*\u001b\u00155iW4Q\u0014e\u0018K;F\u000bu'o\u0013\u0002?{;L2\u007f1a\u001eI\u0019[\u0012B\u001dz/e\u000e)\u001ew\u000bX0W\u0017toZ\bx$t\u0010\u0001\u0013(\u000eEnG\u0014];h\u000b\\-H&P)M@hua.@9 :LjP1D\bg;\u0007Os\u0007O\u001cZ!S.E",
         "S{XJ\u000e:]r\u001fB\t!\u0010sR\u0003 9Ku\u0004\u001f\u0016 TH&F\u001e\u0006|V5O$ lz,B\u0015\u001bqw@\u001f\u001d\u001c}L\u000e^P\u0010S\u007f!\u0016\u0001\"|j\u0006\u0016>\fKd\u000eO*\u0006}{\u000eJ\u000f\u0018tTGo\f6]}<JQ!_]3Q0,uH5M\u0000/l)\u0007V\u0012?\u000bw%P\u0005",
         boolean.class,
         "Zx\f`-\u001eTqKh*\u0005\u0019p\u0006)>0AIH<t\bpn`up\u0017\\NqY\u0017\u0007[nR^\f\u0017BvXK7=|u\u0013x7\u0002R(To%7@SIJ/=^$pN\u0013%XIm~\u0003\u0019B_\u001az\u0014\u0006pT\u0013l\u0012\u0016\u0005hvA\u001c\u0007YlF\u007f|;\u0007\u007f{tpI\u000fZ`|\u001e",
         "OI\u0018D#\u0016QA\u0002\u000bk\u0016KK\u001aLb\r\u000bx\u001c@i\nFI\u001a@",
         "Hj\u0014)\u0003qVb\u000efbtVb\r&Lh",
         "=q7D\u0001m=q \u0018\rb': \u0006\rw Kr]U6",
         "1E\u0013>YN?LT6^UrM\u0019wCg=mo\n\\j7zz @Sive`aL\u0010j\f:|y7fo4]h\u0019OS\u001eboivL>\u0001`$Le1hK$uk`\u0004R2I\f6spexxaD{\u0004Xo\n~U;vU\u0002_Y$KmetT4hQ\u0004jN\u0010a~'D",
         "ipqz\u0000\fwxk5g\rfcfoA\u000b",
         "i\u000e\u0001ScSb\u0001\u0010\u001c\u0002]i\n\u0014F",
         "e\u000e[}|!i\u0006Z65)u\u000eX}Q=i\u000fy1q+e\u0015",
         "=E@\u0012vz6JQ]\u000bb%MX\u0014",
         "<\u0007#R\u0019$0\u000f\"\u0019P,,\u0007 R480\u0006\u000f\u000e\f*&",
         "\u0003#:\u0006+)\u000f+;Mb!\u0013#9\u0006\u000b5\u000f\"",
         "V^D\u0002\bvZVEIA~F^G\u0002%jZ_l@\ntP_]",
         "D=Gr\u007fSO2V=\u0012SO/B",
         "u4\u000fr\u001c6~;\u001e=f2m:\u000erP6z",
         void.class,
         ":dpb?\u00144m7j8\u000fylz+\u00138 D;c\u001dM\u0018l\u001b<:<8e\u000fi\u0018CaF:d/*%6){c\u00155r6Y\u001f>\u0019g8H\u00144\u00156+e\u00144\u000fE9e7($`\nH\u0017,\u0012v77\u001b2\u0006c5N\u001cLef6Y`\"#Q\u0014c1\u001dcTiB\u001a\u001e\u00038\u001bB\u0017",
         long.class,
         int.class,
         "Y:}\u0001woG2gN?o]8\u007f\t6t\u001d\u0018d\u000e*o^>y",
         "Y!C\nZCR.RE=AG%R\u000e\u0006",
         "\fo[3 h\u0012gA|Mr\nbH1zt\t`",
         ",IpG\u0004:2Aj\bf&5\\",
         "_}W\u000eGe\u00149\u0017\u001d)zIm4$xt7|\u000e8O~\u0005\"\u0001\u0004Hb+\u00101\u0001ee9/T\tT%)\n1\u0018ey\u001d(\u0010\u001b`T\n\u0004\u0011_Hc\u0018\u0013P\u0019\u0010`\u000e\u0013Y;LZ.\u0010*\\rcZ<\t;Cr\"\u001a\u0019=yF?$.\u000fJM\u001e\u0004\u000f=UD\u000b?\u0013[\u0016Y/ -d\u0012r\u001ex\bU\u0017t\u0014$hX\u0011.\u001c=T\u000e\u0014r\u001bA",
         "v\u007fR]vz z\u000eZ\n'1\u001f\u0019Iq+,;c\u001do-2)\u0004\u001dg|/G",
         "cqZ\u00018$5t\u0006\u0006Dy1\u0011\u0011\u0015?u95k\u0016zf!8\u0005\u0017#s#I\u0000E f=(\u0016\u001ezg_",
         "Y\u007fZ;\u00197\t9A'\"k\tuDZ\u001co\u00034\u00059[q\u0000h8",
         "8\u0005Aou_yW\u0014=\u0018H)@P}\u007fQI4o~Zu\u007f1lR\"\u0010\\6UeF\\\\\u0000UMGBo\u0000vNf\u0011i&KER}~\f\u0011]`Fj\"EhdSG\fOu%WC\u0010\u00177e\u0017y4\u0010S``}\u0017\u0010C\\Vo\u0010OavgA\u0005w6]|8SGwuCt!x\f|\u0015~\u0003\u0016a%\u0012\u007fl\u0013isUk\u000b\u0013a\"H\u0005",
         "\u0019X5Q:<R\u001cuBT)N\u0018PV;'X\u0018pJT)\u0013\u001fkB=zR\u0018j;",
         ".X\u001b\u0011\"\u007fnY\u0000SB||K2\u0014\u0000hvQ2\u00158z`7K\u0005{i,\u000f\u001b\u0006?|\u0011\u0007\u0015\n9w,\r\u0011\n\u007f\u0013",
         "\u0010\u0015XvC\u007fI\u0012Y\u0019\u001a>XtEz\u0004nLCJp/[\tfqWFr\u0006m\u0018P?V>LSK#i\u001bu{g\u0004T\raC&FpEjBb&n\u0011pgvDV\nNZ%\u000f)\u0016\u0014C|#\"H}\u001es5{\u0015r\u001aK\u001ay\u000f\u0017}v&o?c\u001cZ/N6lFX\u001d\\,M#%@\"JDH'\u0016.M-",
         "P\u0014\u0011Upq\t\u0013\u0010:)0\u0018S\u0017H\u000epHE\u001b\u0005<\\ZJ\u0012U\u0001xE\u0012,P\ndlBPD\tCWl\u0001E\n|~c\bw\u001eLk\u0016:\u000b1SzG\u0010]\u0010\"}N\bH\u0013MUb\u0000\u0001\u0001vsn\u0004J\u0016-o\u0016\u0013wt\\ra\u0012e<N~g\u0003w\u0013MZj[X fPwj\u0006s,\nE\u0001\u0004% \r,",
         "9$BT\bd5e\u000eHqJ\u0016$ag\u0010s=?\rlL!,\u001corNA\u000b;TM\u0014 o\u001cWD\u0000 \u000b\u001c\nV8C#\u0002`\u000b\u000eA\u001b\u0011Y]\f|\u0010bZ\n?u\u001c;\u007fL=b\u000b3mj)c\r\f\u0001|5}\u0012cRL\u0003vn\u001fWk!^<eam1s\u0018\u001b@\u000f1h2\u0010p6\u001da\"0^S\u0017% 60Z\u0000!l$\tU\u0015u;\\",
         ")zdhf.yy }[{`m4v Wvv:h6]pk0\u0012k| j`*;\u007fd\u007f]+>}a~:+6,|\u0010",
         " m^p(v`lE2Hssn>>\"#e?\u0006n!gp\u0002\u000fq5e#gP6,h\u001fi\u0003j6x~\u007fX07\u001a",
         "`eg^{]0#|B@\u00074dCR0\u001b]&`T8\t:&h\u0005%g",
         "iCVtkP3\u0016Ju\u0014G\"\u0015PWoN>r\u0004jiVd\u0017[-p[X\u001bZr~C%NL{f)f\u0010R$)J!\u000eQx\u0014",
         "sl|9i\u0018yh|\u007f\rL/n\u0019srX<>|,5A1\u0002r\u007fi[!cd$3ZC",
         "[J\u007fHot\u0001\u001fcI\u0010q\r9gNvQ\u0010\u0016q).o\rJ!Jiq\u000e\u0016\u001c\u0018op\u0015GyG(i\u0018{",
         ">jS$JAgmRK\u0019A&\u0014A.\u001b,j8\u00111K\u0014:;U$v",
         "A.%2\rY\u0018)$]T\u0018\tJ\u001e\fZf\u0018p\u0002;PTF\u007f><LztO;\u0011KhK*3 \u000bxnO\"\u0011WLLn!\u0014z[`oe<MIw.#dN_w'\u00018t\u007ftTf\u0006M\u000bXw\u00017\\s~g\u0007\rhn@P5>cO`q\u0007!jZ[mabw~DS^d\u000e\u000fJ'bgK\t\u0018\u0016g8ZLKqg0\u000bQ%",
         "7x`;9dgn :\u0002|'v;'Yx4|>\u0007xm6z]0?`#u<&d:\"\u0017",
         "/\u001345NB(K63\u007fH3@38\u0003N5-t+\u001dHt\u0017$m\u0006TO",
         "\u0010$02xf\u001a 0t\u001c:\\'/ `<ZJh3~:\u001bp8ue& ",
         "/tp%R\u0006p3i(n\fswD!,\u0018ymJ0\f\u000euw\re\u0001\u0003`ka%\u0000\u0018\"\u000b",
         ")w\u001b\u001f2t(n\u001c\\[d*sN^ s\r|_I \u001e+|\u001a\u001a#'$iNM[r64\u001d\\b}#`J$"
      };
      g = var4;
      String[] var5 = new String[48];
      var5[2] = "java/lang/Boolean";
      var5[17] = "java/lang/Void";
      var5[19] = "java/lang/Long";
      var5[20] = "java/lang/Integer";
      h = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "trades";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "trades.json";
   }
}
