package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.nio.file.Path;
import java.util.Iterator;
import net.minecraft.util.crash.CrashException;

public final class MioType1104 implements MioContract1416 {
   private static int protectionSeed = 1113807948;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType1104() {
   }

   public static void run(int var0) {
      Path var10000 = MioType0151.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3;
      String var8 = recoveredText$0();
      Path var7 = var10000;
      Path var1 = var7.resolve(var8);
      var10000 = MioType0151.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3;
      String var10 = recoveredText$1();
      Path var9 = var10000;
      Path var2 = var9.resolve(var10);
      Path var11 = var1;
      File var12 = var11.toFile();
      if (var12.exists()) {
         Path var13 = var2;
         File var14 = var13.toFile();
         if (!var14.exists()) {
            Path var15 = var1;
            String var3 = MioType0694.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15);
            String var16 = var3;
            JsonElement var17 = JsonParser.parseString(var16);
            JsonObject var4 = var17.getAsJsonObject();
            String var19 = recoveredText$2();
            JsonObject var18 = var4;
            JsonArray var20 = var18.getAsJsonArray(var19);
            Iterator var5 = var20.iterator();

            while (true) {
               Iterator var21 = var5;
               if (!var21.hasNext()) {
                  Gson var36 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
                  MioType0973 var27 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  JsonElement var29 = var27.toJson();
                  Gson var28 = var36;
                  String var31 = var28.toJson(var29);
                  Path var30 = var2;
                  MioType0694.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31);
                  Path var32 = var1;
                  File var33 = var32.toFile();
                  var33.delete();
                  return;
               }

               Iterator var22 = var5;
               JsonElement var6 = (JsonElement)var22.next();
               MioType0973 var35 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               JsonElement var23 = var6;
               String var10001 = var23.getAsString();
               int var26 = (-1318104641 - (protectionSeed & ~var0) ^ ~var0) - (protectionSeed & var0);
               String var25 = var10001;
               MioType0973 var24 = var35;
               var24.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var25, var26);
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0082\u00a0\u0093MX\u0004\u00db", "\u009a\u00ce-2\u00cbnG\u0002\u009f\u00d8\u00bbh", "S\u0095\u00a9\u00eb\u001f\u00d03\u00dc\u0011\u0003j\u0013"
      };
      c = var0;
      String[] var1 = new String[3];
      d = var1;
      long[] var2 = new long[]{-2468521391937950840L, 6517066524312104421L};
      e = var2;
      Integer[] var3 = new Integer[2];
      f = var3;
      Object[] var4 = new Object[]{
         "06\u001fg\u0010w>?Xo\u0017ls>\u0015.<[*\u0016Tf2.\u0012>t9\u0015_27`l7 k\u0014Ua\u0000I/dF~Lv? Y\\0]\u00135WM;W\u001fdD`;W\u0005\u0017V`\u0018K.2eM8O\u0018$X24Q\f1ZK3/o4Y\\OA)\u0003{f\u001e~i\u0006\u0006G5}\tjtG8",
         long.class,
         int.class,
         "`?E[M_epuS\u000fS",
         boolean.class,
         "\b\u0006\u0013ux\u0010\u0004\u000e\u0012>1\u0018\u0018\u0006\u0010uU\f\u0004\u0007;7z\u0012\u000e\u0007\n",
         "M\ba<}uF\u0007ps\u0000mU\u0000y:",
         "\u0006.\u001d\u0000Ls\u0018&\u0007O+r\t=\n\u0015\rt",
         "\u0004\u0007wlY\u0005\u000f\bf#8\u000b\u0004\u0003by",
         "\u001c\u0013\t\u00178=\u0012\u001aN\u001f?&_\u001b\u0003^\u001e\u0013;\u0013l\u0013<\u0005\u001f\u0002P\u001e4\u001a:5j\u0011\u001b\u0000\u00198K> a\u0013\u001e]J\u0001j!&M\u000e\u001a6\u0016#O >9\u001c\u0001v)!c\t%jO\u0002#FDC5\u0015\u0017\u0014\u0004n-#!\"\u0015D\u0018$:\u00029Q\u001b>`+#rJ\u001d\u0015\u0004\f\u001eJ!1H>f <",
         ">\rA\u0010V_=\u0003\u0019\u0017\u0011]1Bg\u0010\fY",
         void.class,
         "\u001bvIT\u001cN\u0015\u007f\u000e\\\u001bUX~C\u001d,\u0017/*$~C\u0017\u0014GV{C\u0012\u0010~-\\\u0018L>@\u0017U?k=r\bQLy\u001at\u0006\r?lFb-v\u0017M\u0006a\fo'j\u001bI\u0017M\u001ap?G\u0013q\u0017@\u0000Y6k\u000fB\u0007d\"j\u001cq\u0015G/k#\u0011\u001c'$l@\u0012\u0003PTC\rcC'\"C4",
         "\t4rtYf\u0005<s?\u0010n\u00194qttz\u00055P8Tl\t/",
         "kr\u000eM}Pgz\u000f\u00064X{r\rMPLgs\"\u0011h^q",
         "l\u0015J!$8`\u001dKjm0|\u0015I!\u0004$`\u0014",
         "X|/\u001dIfTt.V\u0000nH|,\u001ddzT}\u0012R\\z^a",
         ">\u001c\u001bj\u0003\u000f{\u0019V9i\u0006i\u001dJy\u0004j?\u0012F}\u0014Qx\u0017\u001a{i",
         "Gm\u0015\u0002ES\u001ce\u0005\u0013\"U\u0011p5\u0004yF\u0006m\u001a\u0010\"\u0006\u001ee@\rLB\u0002<D\u007f",
         "e\\3x-\u001f _0%U\u00165F)BkJ<\u000b;/<\u0017`SU",
         "\u0001\u0015\tbO\u001eQV\u0012g!\u001f\u0013D-Gp\u0011mU\u0017[G\u001b_\u000b\u0018g@\u0007q9(bm\u0000c\u0006Mj\\@s#({m\u001cG\u0001\txh1P-\b<@\u0006B:Iz\u0018\u0005T:@XD?t93?z\u0006\u0000\u0015\u0010XK\u0017x3\u0000^q#e\r7lB(D-\u0016^]!Q\u0016\n8\u001e<u\t4\u0007\u001e@TT@aMD\u0002\u0012q;C\u0013\u0003\u001a\u001f\u007f_J\u0007hA8\u001f\u0016\u0005\u001aJb\u0019\u0006?",
         "qC\u0004n/=+F@lDz&oE2\"\u0006zLW(#o!DG9D",
         "UvD@@\u0004\u00197\u0006\u0014x\u001b\t:0R:\u000f\u0003 0S\u0002\u001d\u0015FEK\u0011H\u0016(\u0001WHLdw\bTD\u0012\tzHP\u001ct",
         "O.\u0013\u0001Av\u001fm\b\u0004/w]\u007f\u0011\u0015Hn=\u000b.\u0016mJ\u000b\u000e-:\u0015/(\t\u0014\rqc(?\u0014%p}\u001b?7&Q.\u001d\u0019\n-eB\n3P5Wy\u001e\u001d\u0004\u0000Sl33\u000e\u001d\u0012h7/V_R(\r\u000bQ;W_\t(Q+ki\u001b/\u000e\tAX5:6^jCLl\u0006\u001fB|\u0000\u001e9d\u0010(\u001aoZ\u0002C,L)kXM{M!\u0005\u001cQ\"IS",
         "o-abF<j/j\u0018r\u001e~\u0006AyK5ejJ%\u0019$F\bT'y\u0003a3k}\u0018gF0bi\u0018\u0003FmpQ{+X\u0007-gy\u0013K>{eD\u00188=,VM\u0014a\u0018jTZ\u0003i\nL@[\u0005VfZ\\E\u001a95jjNfE0MHf4?\u0006KXK\u0010A')XP:J\u0017\u0010`\u001b16gpsF0\u0006n`iN3y3p{@Z",
         "j\"\u001a!\u0002P9&Lg3J2V\u0010y^6o}MrYS*x\u0000!3",
         "\u0006W\u001f\u001c;\u0000CT\u001cAC\u000fRF?K3\u0013;\u0006\u0012G;\u0012\u0000A\u0017\u001b=o",
         "9f\"6\u0004K|coenCsbe%\u0015.8h\u007f!\u0013\u0015\u007fm#'n",
         "{\u0010o_Kk)\u001acY!'u(w\u0002G[)\u000be\u0018F2r\u0003u\t!gp\u00030\u0017O#lZ4e",
         "*6O+9\u0010<7B4B\u0018)+P#\u0019\u001c:0M!B\\\"8\u0017<,\u0018>a\u0013Ny\u0001),L'\"\t9=+",
         ":*\u0015.Y\u0018i.Chh\u0004hk\u0019v\u0016\u0013\u0005,\u001c{T\fkh\u0000\"P~:*\u0015.Y\u0018i.Chh",
         "+U\r2\u001c-&\u0015\tjz!fI\ng\u0006'`$Md\u001czbK\bg\u001f'\u001a",
         "\\}o(Y8\u0006x+*2f@?3_{y\u0014/\u0014URi\u0006_8B\f8>^\u0012/v~\u0015KdBpjQsnhR^VQhz|C2*2oO\\\ft.vn9\"i)+\rb&}(M\u007f2=YktvN2\\\u0011\"\fO\bc\u0016Xt|-Y1JIR]c*jBy7#\u0018\u0013\u000ea\u0005/'}J}\\+U*Br\u0002z*wR`\f\u0013e,\foVanv\n\u007fl",
         "WS\u0007i#G\f[\u0017xDA\u0001N'o\u0006U\u000bT)~&C\u0007Nn%t\u0013\u0005\n\u001ei5QQ2"
      };
      g = var4;
      String[] var5 = new String[34];
      var5[1] = "java/lang/Long";
      var5[2] = "java/lang/Integer";
      var5[4] = "java/lang/Boolean";
      var5[11] = "java/lang/Void";
      h = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "friends.json";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "socials.json";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "friends";
   }
}
