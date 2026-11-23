package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.http.HttpRequest;
import java.util.function.BiConsumer;
import java.util.function.Function;

public record MioType0668(String a, String b) implements MioContract1666 {
   public static final MioType0288 m$$RnVmxyanHJFDbwNZyANAT7DW7fPOsW6C9LGBmojgSyVXv8gTvTktufyz7rJjL1dDTgqdu1lSxnS4Up3v0RVQzcI5nobfcId2o;
   private static final int m$$8c98cRQcAl2Ar8ueIjevyDADFl8DqGjGMwEHuXGDzE44hAWm8pQaaBeuSq7zISL7VpCnBLOtamCffAm4MUfJg9zfIsxcmdUc7 = 4096;
   private static int protectionSeed = 21252450;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] h;
   private static final String[] i;

   public MioType0668(String a, String b) {
      String var4 = a;
      MioType0906.MioEnum0907 var3 = MioType0906.MioEnum0907.TELEGRAM;
      if (!var3.m$$jxxABJVJA14dut4GDeJ4YAfNuymueSKC6yfabvAyGSwdPkh44R8CG1KXgG1bntwNCZtsKFpeb1mnm1AoP6G2X2cfFHHp95daQ(var4)) {
         throw new IllegalArgumentException(recoveredText$0());
      }

      this.a = a;
      this.b = b;
   }

   @Override
   public void m$$e7Qs5d79XSoKfloe5TKVERiFm5QXhmKk8VRQOfyIDq6cA7bvR6etzY3GA1KluVBK5XkTwa9aXthYvdRQGby9mjJE5PJG7mFlc(String var1) {
      String var7 = var1;
      String var10000;
      if (var7.length() > 4096) {
         short var10 = 4096;
         byte var9 = 0;
         String var8 = var1;
         var10000 = var8.substring(var9, var10);
      } else {
         var10000 = var1;
      }

      String var11 = var10000;
      String var2 = var11.trim();
      var10000 = this.a;
      String var3 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
      JsonObject var4 = new JsonObject();
      String var10001 = recoveredText$2();
      String var14 = this.b;
      String var13 = var10001;
      JsonObject var12 = var4;
      var12.addProperty(var13, var14);
      var10001 = recoveredText$3();
      String var17 = var2;
      String var16 = var10001;
      JsonObject var15 = var4;
      var15.addProperty(var16, var17);
      JsonObject var5 = new JsonObject();
      var10001 = recoveredText$4();
      String var20 = recoveredText$5();
      String var19 = var10001;
      JsonObject var18 = var5;
      var18.addProperty(var19, var20);
      var10001 = recoveredText$6();
      String var23 = recoveredText$7();
      String var22 = var10001;
      JsonObject var21 = var5;
      var21.addProperty(var22, var23);
      var10001 = recoveredText$8();
      byte var24 = 0;
      Integer var27 = Integer.valueOf(var24);
      String var26 = var10001;
      JsonObject var25 = var5;
      var25.addProperty(var26, var27);
      var10001 = recoveredText$9();
      String var28 = var2;
      int var29 = var28.length();
      Integer var32 = var29;
      String var31 = var10001;
      JsonObject var30 = var5;
      var30.addProperty(var31, var32);
      JsonArray var6 = new JsonArray();
      JsonObject var34 = var5;
      JsonArray var33 = var6;
      var33.add(var34);
      var10001 = recoveredText$10();
      JsonArray var37 = var6;
      String var36 = var10001;
      JsonObject var35 = var4;
      var35.add(var36, var37);
      JsonObject var40 = var4;
      String var39 = var3;
      MioType0668 var38 = this;
      HttpRequest var42 = var38.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var39, var40);
      MioType0668 var41 = this;
      var41.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var42);
   }

   @Override
   public MioType0906.MioEnum0907 m$$yCiMt1QoknjPnUgcoKxW3V1A9supFiVeNxIZmTa6e5ZhXIxispQBaB54DXKqODtdROIMeSLfW8QbK0i9gNvDLPUO0zycjuplM() {
      return MioType0906.MioEnum0907.TELEGRAM;
   }

   public String m$$ZNDTlPxu5HlFtKCgLyUxvHR4wnFS5lXI3xgh606YBPiX00fzTy4gouOLQAZNAB6bgo9kZHhFONAzwiAdshS0qcJwBCqpaRkMC(int var1) {
      return this.a;
   }

   public String m$$urAAUlCojbi6TZfQnZLkOvOMcoB3bmysato9mj3C0VAE2ftgLQ5fWYKgphrhY5ZCtUYFP2kdlQVblB9ImGyrT7IqHm4a9zzO5(int var1) {
      return this.b;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static void recordAuxiliaryMethod_b() {
      h[0] = "\u0004:\u0006\b90\n3A\u0000>+G2\fA\u00067(-Q\u0007*\u0007\r\u0018J\u000e2\u001c9(\u001d\n&\u0006&9N\u001d\u001ef/5P\u00043:\u001d\u000bJ\u001f\tiY3bTii\u000b*}\u00149/X\u0013g\u00129\u0018\"8Q\u0016&,\u001b\u0017k\rck>\t\\5\u001b;$6Q06\u0017(mD\u0007\t\u0014\u0011\u001d^\u000012\\\fp\u000e4{\u0004{\f1\u0018\u0006\n\u0005\u001d\u000b\u00041\u00007C\u000486\u001c\u0019q4=\u001b\u001b\u000bNQ5*[\u001bk4$\u001b\u0007/I\u0015'\u001e*8e\u0014c6\u001d*rU%n\u001e<r\\\u00072$\u001cq/`\f\u001dh]\f\u0007=\f\u0010{\u001c\u0001\u00078\rE+343,e\n\u0001+:9^\u0016gh'\u001dA(";
      h[1] = "\n*\u0019D\u0004t\u0001%\b\u000byl\u0012\"\u0001B";
      h[2] = boolean.class;
      i[2] = "java/lang/Boolean";
      h[3] = "\u001d\u0005TX{U\u0011\rU\u00132]\r\u0005WXVI\u0011\u0004v\u0014v_\u001d\u001e";
      h[4] = "u]\ffy\u000b~R\u001d)\u0019\u0012r^\u001fu";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "~+\u001dizgu$\f&\u001de`/\fm&";
      h[7] = int.class;
      i[7] = "java/lang/Integer";
      h[8] = "u`\u0019YCX{i^QDC6h\u0013\u0010]uwt\u0005VDPYib`\u007fYupa\u0001xP]gO\u0000@Y]KgzDX!6UsG[ysFQ\u001e@U=o\fO|qJOv\u001f_`Pu\u0004K`!A\u0002[\u001es/Oa\fKy\\O{NoG@C}D\\e}M^\rLU+R_c\u001e";
      h[9] = "b\u0000&]fAm\u0015~T<[xO\u0018H<_Z\u0004!I-\\|";
      h[10] = " Bdk%\u007f,Je lw0Bgk\bc,CL)'}&C}";
      h[11] = "RI\u0004Q6Z^A\u0005\u001a\u007fRBI\u0007Q\u001bF^H(\r#TH";
      h[12] = "ruY8@v||\u001e0Gm1}Sqg^X}\u00194\u001aZTQ.\u001e\u0019(I\u007f<3\\C\\e?'J`k`!\u001cP_i'F\u0001ZUVF5\u0000\u001dpSa\u0013`jpEI\r4Qt/'\u0002\u0002YjSv\u0001\u0006E@ZJ?\u0010QHTTF-qRyY\u001b7Mp(] =\u0010CJ}16~";
      h[13] = "1\fMJ\u0002T?\u0005\nB\u0005Or\u0004G\u0003*q/\u0018.J\u0018s\t\r*w\fo\u0006-3\u0011RT>X\u0007S\tRl=\u0004u;vo\u0006 }=r\u000f!\u0006A#r\u0017\u0001.u=r4\u001f[l_\n\u00198VW\b_\u001a?\u0002}9^l\u0004&m!\\i\u001f\u0002a?kk\u0013&b\u001bad\u0019,n[x\t\u001d I\u0005";
      h[14] = "kD\u0003m\u0000\u000buL\u0019\"H\u000boF\u0001eA\u0010/g\u001cOA\u0010rP\u0018i\\";
      h[15] = "g\u001f@\u0011\u0016dy\u0017Z^^dc\u001dB\u0019W\u007f#8C\u001e[ed\u0011X";
      h[16] = ";2#2nQ5;d:iJx:){B}!\u0012h3L\b\u0019:Hlky93\\9I\u0006`\u0010i4~o$`z+2P4$e\tN{\u00181k\u0018Eq\u0014`x5Eq\u000e\u0013j5fm%6Y\u0018Fi\u0013 dgJw\u00075f\u001eM\td0e\t1g\"\u0007G3`Xb\u0002:\u0012K[\u0002nH\u0012F";
      h[17] = long.class;
      i[17] = "java/lang/Long";
      h[18] = "\u0004-ByRb\u000f\"S63l\u0004)Wl";
      h[19] = "R3\u001aB>K\rb\u0000\" \u0000O;\u0016R\ff!\u0007$k|\u0010\u000f$\u001a\u001e\n`\u000e\u001bZs\fB%$\u0017G8A8\u001a-\u001c4B\n3\u0018k4c8&\nz&L_e<\u0012\u000ecZ\u001a6M\n\u0015\t?\u001a]\u0003g1%\u001da\u000bT\u000e3_G#IZ\u0010\u0001z{cY\t\\I+b#\u0019\u001e\u0013x@\n\u0000fP4E\u00008\u001f@>Rc`\u001cO9\u001c\u001c7\u0001\u0013{,";
      h[20] = "L#1T\u0001$O0(Bh'\u001a5\u0013R\u000f6\u001b#7Yh<\u00070(I\u0011,\r'K\u0013W0\u001c+sJR5\u0006YpVU1\u0011 -J\u0006)v";
      h[21] = "$Dd#\u001fp(\u0019as/rq\u0011&'hb\u0018Hj.]eu\u0017=uH\f$Dd#\u001fp(\u0019as/";
      h[22] = "\u0002\u0000\u000fDY\u0006F\u0010]P5WP\u0012$@nDG\u000f\u000bT5JL\u0007\u000eZLZF\u0010m";
      h[23] = "AulA\rLQ\u007f{\"\u0017HY\u007fyX\rS\\\u00048\u0013\bGZigDSR394F\u001e\\^fc\u001d\u000b5AulA\rLQ\u007f{\"";
      h[24] = "a\u0005m<l>8\u0003py\t4s\u0013m8P\u0011c{&eo<.\u000edhP>\u0003E\u007fZN 3}[Fv\u0012\u0014g_Df\f.\u000fEDO\u0011\u0013G\u007f<X\u0015ge\"\\x\u000b>CPW`k\u000eFX^8\u0013\u0003\u0004-a10:C!{s4e\u0005QaN;\u0003N,c@\r\u0002\u0006\u007f~dm\u0013pf\u00057-4A$dj>.P\u001d>wl Xdck?8?";
      h[25] = "mZ^s~ggIPd\u001eyp\u0015k]Ow\u000e\u0004QAx}<Z^}\u007fa\u0012hnxRf\u0000W\u000bpc&\u0010rnaRz$PObWW3|N&\u007f`!k\u000f`'c7k\u0006B{Y\u0017hu%E`cDVBtq\u001bbFDNE\u0006\\qv}N'|PDbG2GL\"!Z\u0016Xr\u001dw'\"BFosm1A7tq%`ZJbzs19\u0006~wr<B\fmye\\";
      h[26] = "\u0001Zb\u0015gZ\u0011PuvbN\u0015Dw\u0016\u0006\u001eBOy\u001fkA\u0015\u0014lv";
      h[27] = "$`cXZv'f~\u001c9\u001f\ntJrX&!o&y\u0004t0LDg\u0006\u0014\u0017k\u007fX\\usL|QHu\u0017L!Cp\u0016?RK\u001eF\u0014\u0007ArHD)\f2q\u001fw \u0000kTYu7\u0017cF\u007fa6\u0011\\*i}(\u000e3yYK#rO|~i\u000b 5Jxy&\u0004Kk\u001ay=.@[#R'trb@V2#m\u001b\u001e\b)<evA_r)\f";
      h[28] = "&@(\u001c`j%S1\n\tipVR\u0012xi\u007f[+\u0002r~\u001c\u0005<\u0002vl\"A,Pb\u0000'Do\u001fnyzX<\u0007\t";
      h[29] = "g6<\b1Uk,d\\^S{k}B\u0017\u007f\n#K_<\\6y\\j0o1\u0015D[\u0019H\u0010\u0002k_\u0014\r=\"qC7J0veZe}o\u0019IudX+(DacX\b\u0016CW&V-'Q\u0005\f}+\u001aQv\u0006\f4+da\u0000\\3\r1y;y&=\\\u0007\u001fO\u0017\"<QoD%\u0000=8c\u000735iU<Ph \u0000J/_4&yZ%HW";
      h[30] = "\u0004WBA\\\u0010\u0014]U\"A\u0013\u0017C+PL\u0000\u0015GR@F\u0017v";
      h[31] = "b-!j9\u001d;+</\\\u0017p;\b3\u0017\u0010\u0019J\u001b\f</?J8-'5bKa\u0017?\u0017=M!0\u001b\u0000eI\b\u001fl<\u001ci\f7?\u0018\u001dG\n1c\u001b\u0011S=\u0018\u0013O\u0011-j?:;8f7(9<\u0013Pic7,8p j`\"5l\u0015k\r3\u0010H\u0003\u0014\u0003\u0002\u0003*\b\u0017f5\u0001vaS.\u00035t0*>\t\"\u0017n=>\r0)*-l\u0019\\)-8\"K=t>\"3r";
      h[32] = "X6\u0002wZ.\u0003p\u0011?1(\u000b&xx_#\u0018&F<Oq\fJC9\f>\u00003\u001e%_&g";
      h[33] = "\u0007'7d\u001a\u0001\u00044.rs\u0004P!Mj\u0002\u0002^<4z\b\u0015=b#z\f\u0007\u0003&3(\u0018k";
      h[34] = "\"5>gr\u0016./f3\u001d\u0010>hP\u0011Q)v\u001cr* 5v\n~\u0014V\u001aV5_'c5Hx}1S./ R\u0016&\u0005}$<o#$X\u001cc\u0007%M|6^&!\u001au9E\u0013D<@\u0002K\u001d#\u001f}#34O5r\nE\u0011T\u0007m%K;f\u0015I|{<_\nX\u000f{/t/q\u0001IW Dv6k:\u007f\u0013-#\u0002%l\u001cq%{5f\u000b\u0012";
      h[35] = "E\u001a,],-F\t5KE.\u0013\f\u000e[\"?\u0012\u001a*PE5\u000e\t5@<%\u0004\u001eVS4.\u001c\u0001/C>9\u007f[(\u001c: \u0006\u00064O\"G";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Invalid telegram bot token";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "https://api.telegram.org/bot\u0001/sendMessage";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "chat_id";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "text";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "type";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "pre";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "language";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "ini";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "offset";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "length";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "entities";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "token";
   }

   static {
      String[] var23 = new String[]{
         "\u00c3p\u0016\u001f\u00d0p\u00ca",
         "\u00c6`\u00b6\u001d\u00c40H",
         "\u00b7,gb\u0084",
         "c\u000ez\u0003\u009bD\u00f6\u00ecB\u00dc\u00de7]]A\u00faE\u00fd\u00e3\u00e5\u00de2\u0090\u00d7\u00f5\u0092",
         "\u00b4\u00c5\u0019\u0016\u00f4!",
         "\u0084\u00ba\u001ad",
         "#\"\u00f5\u00a3\u00d6",
         "9$\u00a59",
         "\u00b7\u0097\u00db",
         "\u00b2r\u00d9d\u00edf\u0001\u00e4",
         "S~\u008e\u0016\u001e\u00ab",
         "\u00e7\u0019\u00e7",
         "\u009dD\u000eBOev\u009b",
         "p\u00ea\u001f\u00d7j\u00be\u007f\u0085D\n\u00ac\u0011\u00a5\u00ac\"9\u00c2\u009c\u00b2\u00c25\u00f7?\u001b\u00f4\u008a;\u000b\u00e4\u00b4\u00ce9\u00aa\u008a\u00bb\u00dc\u00e0!`^$"
      };
      c = var23;
      String[] var24 = new String[14];
      d = var24;
      long[] var25 = new long[]{
         5176905353176607728L,
         8591301573678529597L,
         -4030346591139110714L,
         7903382410919685881L,
         -8893209185655258275L,
         -1321582336734355428L,
         -3154925557058414015L,
         -4714794773082363315L,
         5683249925169998631L,
         -4989519849752951774L,
         2390420557784837513L,
         4600437980570956037L,
         -640557482932214149L,
         -7794008293756244506L,
         -8129452570317410693L,
         2931501155912102475L,
         6425487966969144569L,
         -4000309322524171322L,
         -2329228514794915043L,
         -7529716980785594836L,
         5463235026138617603L,
         6449407531057366250L,
         -3819835416351692292L,
         -8593183862647984554L
      };
      e = var25;
      Integer[] var26 = new Integer[24];
      f = var26;
      Object[] var27 = new Object[]{
         "\u0004:\u0006\b90\n3A\u0000>+G2\fA\u00067(-Q\u0007*\u0007\r\u0018J\u000e2\u001c9(\u001d\n&\u0006&9N\u001d\u001ef/5P\u00043:\u001d\u000bJ\u001f\tiY3bTii\u000b*}\u00149/X\u0013g\u00129\u0018\"8Q\u0016&,\u001b\u0017k\rck>\t\\5\u001b;$6Q06\u0017(mD\u0007\t\u0014\u0011\u001d^\u000012\\\fp\u000e4{\u0004{\f1\u0018\u0006\n\u0005\u001d\u000b\u00041\u00007C\u000486\u001c\u0019q4=\u001b\u001b\u000bNQ5*[\u001bk4$\u001b\u0007/I\u0015'\u001e*8e\u0014c6\u001d*rU%n\u001e<r\\\u00072$\u001cq/`\f\u001dh]\f\u0007=\f\u0010{\u001c\u0001\u00078\rE+343,e\n\u0001+:9^\u0016gh'\u001dA(",
         "\n*\u0019D\u0004t\u0001%\b\u000byl\u0012\"\u0001B",
         boolean.class,
         "\u001d\u0005TX{U\u0011\rU\u00132]\r\u0005WXVI\u0011\u0004v\u0014v_\u001d\u001e",
         "u]\ffy\u000b~R\u001d)\u0019\u0012r^\u001fu",
         void.class,
         "~+\u001dizgu$\f&\u001de`/\fm&",
         int.class,
         "u`\u0019YCX{i^QDC6h\u0013\u0010]uwt\u0005VDPYib`\u007fYupa\u0001xP]gO\u0000@Y]KgzDX!6UsG[ysFQ\u001e@U=o\fO|qJOv\u001f_`Pu\u0004K`!A\u0002[\u001es/Oa\fKy\\O{NoG@C}D\\e}M^\rLU+R_c\u001e",
         "b\u0000&]fAm\u0015~T<[xO\u0018H<_Z\u0004!I-\\|",
         " Bdk%\u007f,Je lw0Bgk\bc,CL)'}&C}",
         "RI\u0004Q6Z^A\u0005\u001a\u007fRBI\u0007Q\u001bF^H(\r#TH",
         "ruY8@v||\u001e0Gm1}Sqg^X}\u00194\u001aZTQ.\u001e\u0019(I\u007f<3\\C\\e?'J`k`!\u001cP_i'F\u0001ZUVF5\u0000\u001dpSa\u0013`jpEI\r4Qt/'\u0002\u0002YjSv\u0001\u0006E@ZJ?\u0010QHTTF-qRyY\u001b7Mp(] =\u0010CJ}16~",
         "1\fMJ\u0002T?\u0005\nB\u0005Or\u0004G\u0003*q/\u0018.J\u0018s\t\r*w\fo\u0006-3\u0011RT>X\u0007S\tRl=\u0004u;vo\u0006 }=r\u000f!\u0006A#r\u0017\u0001.u=r4\u001f[l_\n\u00198VW\b_\u001a?\u0002}9^l\u0004&m!\\i\u001f\u0002a?kk\u0013&b\u001bad\u0019,n[x\t\u001d I\u0005",
         "kD\u0003m\u0000\u000buL\u0019\"H\u000boF\u0001eA\u0010/g\u001cOA\u0010rP\u0018i\\",
         "g\u001f@\u0011\u0016dy\u0017Z^^dc\u001dB\u0019W\u007f#8C\u001e[ed\u0011X",
         ";2#2nQ5;d:iJx:){B}!\u0012h3L\b\u0019:Hlky93\\9I\u0006`\u0010i4~o$`z+2P4$e\tN{\u00181k\u0018Eq\u0014`x5Eq\u000e\u0013j5fm%6Y\u0018Fi\u0013 dgJw\u00075f\u001eM\td0e\t1g\"\u0007G3`Xb\u0002:\u0012K[\u0002nH\u0012F",
         long.class,
         "\u0004-ByRb\u000f\"S63l\u0004)Wl",
         "R3\u001aB>K\rb\u0000\" \u0000O;\u0016R\ff!\u0007$k|\u0010\u000f$\u001a\u001e\n`\u000e\u001bZs\fB%$\u0017G8A8\u001a-\u001c4B\n3\u0018k4c8&\nz&L_e<\u0012\u000ecZ\u001a6M\n\u0015\t?\u001a]\u0003g1%\u001da\u000bT\u000e3_G#IZ\u0010\u0001z{cY\t\\I+b#\u0019\u001e\u0013x@\n\u0000fP4E\u00008\u001f@>Rc`\u001cO9\u001c\u001c7\u0001\u0013{,",
         "L#1T\u0001$O0(Bh'\u001a5\u0013R\u000f6\u001b#7Yh<\u00070(I\u0011,\r'K\u0013W0\u001c+sJR5\u0006YpVU1\u0011 -J\u0006)v",
         "$Dd#\u001fp(\u0019as/rq\u0011&'hb\u0018Hj.]eu\u0017=uH\f$Dd#\u001fp(\u0019as/",
         "\u0002\u0000\u000fDY\u0006F\u0010]P5WP\u0012$@nDG\u000f\u000bT5JL\u0007\u000eZLZF\u0010m",
         "AulA\rLQ\u007f{\"\u0017HY\u007fyX\rS\\\u00048\u0013\bGZigDSR394F\u001e\\^fc\u001d\u000b5AulA\rLQ\u007f{\"",
         "a\u0005m<l>8\u0003py\t4s\u0013m8P\u0011c{&eo<.\u000edhP>\u0003E\u007fZN 3}[Fv\u0012\u0014g_Df\f.\u000fEDO\u0011\u0013G\u007f<X\u0015ge\"\\x\u000b>CPW`k\u000eFX^8\u0013\u0003\u0004-a10:C!{s4e\u0005QaN;\u0003N,c@\r\u0002\u0006\u007f~dm\u0013pf\u00057-4A$dj>.P\u001d>wl Xdck?8?",
         "mZ^s~ggIPd\u001eyp\u0015k]Ow\u000e\u0004QAx}<Z^}\u007fa\u0012hnxRf\u0000W\u000bpc&\u0010rnaRz$PObWW3|N&\u007f`!k\u000f`'c7k\u0006B{Y\u0017hu%E`cDVBtq\u001bbFDNE\u0006\\qv}N'|PDbG2GL\"!Z\u0016Xr\u001dw'\"BFosm1A7tq%`ZJbzs19\u0006~wr<B\fmye\\",
         "\u0001Zb\u0015gZ\u0011PuvbN\u0015Dw\u0016\u0006\u001eBOy\u001fkA\u0015\u0014lv",
         "$`cXZv'f~\u001c9\u001f\ntJrX&!o&y\u0004t0LDg\u0006\u0014\u0017k\u007fX\\usL|QHu\u0017L!Cp\u0016?RK\u001eF\u0014\u0007ArHD)\f2q\u001fw \u0000kTYu7\u0017cF\u007fa6\u0011\\*i}(\u000e3yYK#rO|~i\u000b 5Jxy&\u0004Kk\u001ay=.@[#R'trb@V2#m\u001b\u001e\b)<evA_r)\f",
         "&@(\u001c`j%S1\n\tipVR\u0012xi\u007f[+\u0002r~\u001c\u0005<\u0002vl\"A,Pb\u0000'Do\u001fnyzX<\u0007\t",
         "g6<\b1Uk,d\\^S{k}B\u0017\u007f\n#K_<\\6y\\j0o1\u0015D[\u0019H\u0010\u0002k_\u0014\r=\"qC7J0veZe}o\u0019IudX+(DacX\b\u0016CW&V-'Q\u0005\f}+\u001aQv\u0006\f4+da\u0000\\3\r1y;y&=\\\u0007\u001fO\u0017\"<QoD%\u0000=8c\u000735iU<Ph \u0000J/_4&yZ%HW",
         "\u0004WBA\\\u0010\u0014]U\"A\u0013\u0017C+PL\u0000\u0015GR@F\u0017v",
         "b-!j9\u001d;+</\\\u0017p;\b3\u0017\u0010\u0019J\u001b\f</?J8-'5bKa\u0017?\u0017=M!0\u001b\u0000eI\b\u001fl<\u001ci\f7?\u0018\u001dG\n1c\u001b\u0011S=\u0018\u0013O\u0011-j?:;8f7(9<\u0013Pic7,8p j`\"5l\u0015k\r3\u0010H\u0003\u0014\u0003\u0002\u0003*\b\u0017f5\u0001vaS.\u00035t0*>\t\"\u0017n=>\r0)*-l\u0019\\)-8\"K=t>\"3r",
         "X6\u0002wZ.\u0003p\u0011?1(\u000b&xx_#\u0018&F<Oq\fJC9\f>\u00003\u001e%_&g",
         "\u0007'7d\u001a\u0001\u00044.rs\u0004P!Mj\u0002\u0002^<4z\b\u0015=b#z\f\u0007\u0003&3(\u0018k",
         "\"5>gr\u0016./f3\u001d\u0010>hP\u0011Q)v\u001cr* 5v\n~\u0014V\u001aV5_'c5Hx}1S./ R\u0016&\u0005}$<o#$X\u001cc\u0007%M|6^&!\u001au9E\u0013D<@\u0002K\u001d#\u001f}#34O5r\nE\u0011T\u0007m%K;f\u0015I|{<_\nX\u000f{/t/q\u0001IW Dv6k:\u007f\u0013-#\u0002%l\u001cq%{5f\u000b\u0012",
         "E\u001a,],-F\t5KE.\u0013\f\u000e[\"?\u0012\u001a*PE5\u000e\t5@<%\u0004\u001eVS4.\u001c\u0001/C>9\u007f[(\u001c: \u0006\u00064O\"G"
      };
      h = var27;
      String[] var28 = new String[36];
      var28[2] = "java/lang/Boolean";
      var28[5] = "java/lang/Void";
      var28[7] = "java/lang/Integer";
      var28[17] = "java/lang/Long";
      i = var28;
      BiConsumer<MioType0668, JsonObject> var10000 = (var0, var1) -> {
         String var10001 = recoveredText$11();
         int var3 = 614384484;
         MioType0668 var2 = var0;
         String var6 = var2.m$$ZNDTlPxu5HlFtKCgLyUxvHR4wnFS5lXI3xgh606YBPiX00fzTy4gouOLQAZNAB6bgo9kZHhFONAzwiAdshS0qcJwBCqpaRkMC(var3);
         String var5 = var10001;
         JsonObject var4 = var1;
         var4.addProperty(var5, var6);
         var10001 = recoveredText$2();
         int var8 = 1441706774;
         MioType0668 var7 = var0;
         String var11 = var7.m$$urAAUlCojbi6TZfQnZLkOvOMcoB3bmysato9mj3C0VAE2ftgLQ5fWYKgphrhY5ZCtUYFP2kdlQVblB9ImGyrT7IqHm4a9zzO5(var8);
         String var10 = var10001;
         JsonObject var9 = var1;
         var9.addProperty(var10, var11);
      };
      Function<JsonObject, MioType0668> lambdaLocal22 = var0 -> {
         String var2 = recoveredText$11();
         JsonObject var1 = var0;
         JsonElement var3 = var1.get(var2);
         String var10002 = var3.getAsString();
         String var5 = recoveredText$2();
         JsonObject var4 = var0;
         JsonElement var6 = var4.get(var5);
         return new MioType0668(var10002, var6.getAsString());
      };
      BiConsumer<MioType0668, JsonObject> lambdaLocal21 = var10000;
      m$$RnVmxyanHJFDbwNZyANAT7DW7fPOsW6C9LGBmojgSyVXv8gTvTktufyz7rJjL1dDTgqdu1lSxnS4Up3v0RVQzcI5nobfcId2o = MioType0288.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         lambdaLocal21, lambdaLocal22
      );
   }
}
