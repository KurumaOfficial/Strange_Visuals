package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Window;
import net.minecraft.util.crash.CrashException;

public class MioType1667 extends MioType0546 implements MioContract1058 {
   private static SkyboxModule m$$AnREeH0cw0PLPRaFoS34KU3tHedv3vQAG1kT4GhVEufKrI0sHA8Ev3CwCs5g37taJgRcBvPY2CP44JwHV5r92FTQGpkHzLW94;
   private static final Pattern m$$cvYEvloQ3tyOtR9m9q5I0iZy26ySndSpoRRunKjvJvDtosaLrtM1H34UeamldnESa0AgAQ6AFzPwKwISWf6gZRQgG3z1Gg3OY = Pattern.compile(
      "(?m)^[ \\t]*uniform\\s[^;{]*\\bu_(Color|Resolution|Mouse|Scale|Time)\\s*;.*\\R?"
   );
   private static final String m$$Lrw2nsOvPWstyqU4tvrNMgJQ48gT8tcVAzIbHI9cjnF1FMiyKZfDgI9FwMFSiEVkf5g8IDSORtmgWEHyX5nAjt9uM0HxFttIa = "layout(std140) uniform Config {\n    vec4 u_Color;      // SkyColor -> Color\n    vec2 u_Resolution; // Screen resolution\n    vec2 u_Mouse;      // Yaw and pitch angles relative to Screen\n    float u_Scale;     // Shader scale\n    float u_Time;      // Current time in seconds\n};\n";
   private static int protectionSeed = -1648734964;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] g;
   private static final Object[] l;
   private static final String[] m;

   public MioType1667() {
      super(recoveredText$0(), recoveredText$1());
      MioType1667 var2 = this;
      MioType1667 var1 = this;
      var1.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2);
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      MinecraftClient var7 = var1;
      Window var8 = var7.getWindow();
      int var2 = var8.getWidth();
      MinecraftClient var9 = var1;
      Window var10 = var9.getWindow();
      int var3 = var10.getHeight();
      float var4 = (float)var2 / var3;
      GameRenderer var11 = var1.gameRenderer;
      Camera var12 = var11.getCamera();
      float var10000 = -var12.getPitch();
      int var13 = 1119092736;
      float var5 = var10000 / 90.0F;
      GameRenderer var14 = var1.gameRenderer;
      Camera var15 = var14.getCamera();
      var10000 = var15.getYaw();
      int var16 = 1127481344;
      float var6 = var10000 / 180.0F * var4;
      MioType0476 var21 = this.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
      Consumer<Std140Builder> var10001 = var4x -> {
         SkyboxModule var10001x = (SkyboxModule)NativeBridge.module(SkyboxModule.class);
         int var6x = -1082074483;
         SkyboxModule var5x = var10001x;
         Color var28 = var5x.m$$J0pai7y1mxUbkE60spGtgvz6n54vuzwPeLaZovCXc5GP6G7rjBFk3CnJ52Dwj8kYerGkSAHHlyxwh2qTu7YZPyOXukkdQMwco(var6x);
         int var9x = -1932405438;
         Color var8x = var28;
         Std140Builder var7x = var4x;
         MioType0476.putColor(var7x, var8x, var9x);
         float var29 = var2;
         float var12x = var3;
         float var11x = var29;
         Std140Builder var10x = var4x;
         Std140Builder var10000x = var10x.putVec2(var11x, var12x);
         SkyboxModule var10002 = (SkyboxModule)NativeBridge.module(SkyboxModule.class);
         int var14x = 560058832;
         SkyboxModule var13x = var10002;
         float var30 = var6 * var13x.m$$M3CEVueKGrHvjIrhMxEa2E0YFGvb8TjqAv0xpGq3U86RBuynX9OOkz3nphiDJaWHkqRSwDtGRMRBlkiY9x6VfXCnq2nIHs0qB(var14x);
         SkyboxModule var10003 = (SkyboxModule)NativeBridge.module(SkyboxModule.class);
         int var16x = 560058832;
         SkyboxModule var15x = var10003;
         float var19x = var5 * var15x.m$$M3CEVueKGrHvjIrhMxEa2E0YFGvb8TjqAv0xpGq3U86RBuynX9OOkz3nphiDJaWHkqRSwDtGRMRBlkiY9x6VfXCnq2nIHs0qB(var16x);
         float var18x = var30;
         Std140Builder var17x = var10000x;
         var10000x = var17x.putVec2(var18x, var19x);
         int var20x = 1065353216;
         float var22 = 1.0F;
         Std140Builder var21x = var10000x;
         var10000x = var21x.putFloat(var22);
         float var31 = (float)(
            System.currentTimeMillis() - m$$GKZW4ZcNg5POwZdTqN1FmEmbfugrszxfZSLNuynYNNhhj47QRsz3DUeu0poHxMsKyL3U3rVf9M8RaYLpjzG3ns7vCcvJB7ER8
         );
         int var23 = 1148846080;
         float var25 = var31 / 1000.0F;
         Std140Builder var24 = var10000x;
         var24.putFloat(var25);
      };
      int var19 = 1193765516;
      Consumer<Std140Builder> lambdaLocal18 = var10001;
      MioType0476 var17 = var21;
      var17.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal18, var19);
   }

   @Override
   public MioType0600 m$$aGVWehyiEvh7KMq11a1Z6Wk4pM8ApHvED1ujSIzExHLbKWeP5o5rVCJrWVoXPkQGMgt8eZ9GS2yoqe4hQNUaKz7I5OnOt3WFC() {
      try {

      Path var10000 = MioType0151.m$$zlBWPI7IJb21LJUuBNw2NRSdTHDho2LCUhAxflAQQF6G3WkoERPGlmcUvRnbouvVPRkuxEvN6dt2xf9rlQIhJbXSaxIPorJgy;
      String var5 = recoveredText$2();
      Path var4 = var10000;
      Path var1 = var4.resolve(var5);
      Path var6 = var1;
      String var8 = Files.readString(var6);
      Path var7 = var1;
      String var2 = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7, var8);
      String var3 = MioType0590.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(
         this.m$$XzFV1udFd61DBVFmRkXDSTmTP74GoU9fFXTCS5gXjLLcCWwTuZi5F6EKUwgrx0FU1Sb1UNX1U73kwLuBFXIuOWWik6tzqh3w7
      );
      int var12 = -599533593;
      String var11 = var2;
      String var10 = var3;
      MioType1667 var9 = this;
      return var9.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var10, var11, var12);
   
      } catch (Throwable $sourceException58) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException58);
      }
}

   private static String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Path var0, String var1) {
      try {

      String var4 = recoveredText$3();
      String var3 = var1;
      if (var3.contains(var4)) {
         return var1;
      }

      String var6 = var1;
      Pattern var5 = m$$cvYEvloQ3tyOtR9m9q5I0iZy26ySndSpoRRunKjvJvDtosaLrtM1H34UeamldnESa0AgAQ6AFzPwKwISWf6gZRQgG3z1Gg3OY;
      Matcher var10000 = var5.matcher(var6);
      String var7 = m$$Lrw2nsOvPWstyqU4tvrNMgJQ48gT8tcVAzIbHI9cjnF1FMiyKZfDgI9FwMFSiEVkf5g8IDSORtmgWEHyX5nAjt9uM0HxFttIa;
      String var9 = Matcher.quoteReplacement(var7);
      Matcher var8 = var10000;
      String var2 = var8.replaceFirst(var9);
      String var11 = var2;
      Pattern var10 = m$$cvYEvloQ3tyOtR9m9q5I0iZy26ySndSpoRRunKjvJvDtosaLrtM1H34UeamldnESa0AgAQ6AFzPwKwISWf6gZRQgG3z1Gg3OY;
      var10000 = var10.matcher(var11);
      String var13 = "";
      Matcher var12 = var10000;
      var2 = var12.replaceAll(var13);
      if (var2.equals(var1)) {
         return var1;
      }

      String var15 = recoveredText$4();
      Path var14 = var0;
      Path var26 = var14.resolveSibling(var15);
      OpenOption[] var18 = new OpenOption[0];
      String var17 = var1;
      Path var16 = var26;
      Files.writeString(var16, var17, var18);
      short var27 = -25153;
      OpenOption[] var21 = new OpenOption[0];
      String var20 = var2;
      Path var19 = var0;
      Files.writeString(var19, var20, var21);
      String var28 = recoveredText$5();
      int var23 = 387478378;
      String var22 = var28;
      MioType0997.m$$owxw802ZkHsnEpxlvx4rt8cCNOzAEItEclfyybBbX7i1coojcnq0mEB12mAlDn1kF4KaPnusrwOHBBkJaU0t2H19rezWxzkLs(var22, var23);
      return var2;
   
      } catch (Throwable $sourceException59) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException59);
      }
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void d() {
      l[0] = "f1LPA'e?\u0014W\u0006%i~jP\u001b!";
      l[1] = "o\u0000RkN\u0010d\u000fC$3\bw\bJm";
      l[2] = "?Lc\u0013\u0017\u001e!Dy\\K\u000e2Hm\\i\n!Yp\u0000W";
      l[3] = "H\u0013 sg\u0016C\u001c1<\n\u0012C\u0000\u0005w8\u000fG\u001c5w";
      l[4] = "ISc\u007f\u001cQW[y0@ADWm0\u007fEWQ}{@";
      l[5] = boolean.class;
      m[5] = "java/lang/Boolean";
      l[6] = "\u0004~\u007f#`/\nw8+g4GvujS\u0010!M\u0006'o\n\u000f\u007fg:C\"-P;:f\u0004\u0002v<\u0000Gr8B\u001f\n1\u000b\u0007\\(>Y\u0012\u001fs%\n[\u0007\"vh+\u007f\u00160La+P\u0014\b.d:0\b:P\u0019\u0019]\u0005\u0007#&\n^2:#\u0013\nox&Cey<\"Xc9>}q*y\b+l";
      l[7] = int.class;
      m[7] = "java/lang/Integer";
      l[8] = void.class;
      m[8] = "java/lang/Void";
      l[9] = "\u000e?\f7IY\r1T0\u000e[\u0001p<?\u000bR\u0017";
      l[10] = "\u000e<Q`\u0015\u0004{\u001eRnM\u0003<\u001c^/,\u00150\u001etq\u0017\f:\u001e\u0000";
      l[11] = "Ji\u001eV6\u0004Af\u000f\u0019K\u0011S|\rZ";
      l[12] = long.class;
      m[12] = "java/lang/Long";
      l[13] = "4qtNH =\u007fw\u0007\u000b-;\u007fc\u0005\u0016+y|l\u0006C*%m73Q+f*)\"P&;z|\u0012";
      l[14] = float.class;
      m[14] = "java/lang/Float";
      l[15] = "v\u0016i\u000e\u0013y}\u0019xA{ys\u0016k";
      l[16] = "}Kn\u0015'\bsB)\u001d \u0013>Cd\\\t,\u007f~\u0019(&S@`\nL%\u0013\u007fXt\u0013\u0017>Afw,x(yA1\u001e\u0019PR\u007f$\u0015;5^Ev+\t+E\u001as>8\f`}-\u001c\u000b>fD\u0007H4\u000btM\f4y>X[\u0004\u001d\u001c/qZ5\b<Tx{yM\u001f&$f\rL&,AY(7\b";
      l[17] = "yH\t\u001c\u0015Vd]Q>T[|[";
      l[18] = "OZ{44\\AS<<3G\fRq}\u0004\u0001aVl\u00007Ijs<\u0016\t\u0005Zu\u001c\u0011\u001fJ\u0010g9,\tV\u0015r4h5v\u0015z7\r\u0004\u0006to\u00073\u0018RPW\u00133)Kfpba\u0014W[J6,1fKs\u0003!\u000ekvg-\u0012\u000f^ge\u001d\u0003-fj\u00071\u0015\u001b\nGl1!\u0015RCq1\u000fm";
      l[19] = "B,\u0000/o~L%G'he\u0001$\nfqWd\u0019K4H_H'l:iA|\u0013V\u00061bI>X&h&z\n\\\u0016Cyh\u0003g1t|\u001f\u0004F)j'\u0018\u000eX\u0010oz^\bC\u0005r'a1\u001bvj|\u001e(EqbDm\u0000A2us\u001c!T1tb],i2?DK%H:qY\u001b\u000bZ4v";
      l[20] = "?Y8jqA1P\u007fbvZ|Q2#Ri5L$fP~\u001a\u000fG]!m\u000bmP}o[;\u0004WtR\u001a\u0015mZEMkamo>.D:ZwI`\\5TxRI|\u001a]!]R\u0018\u0014s~oQe?ZfNQ|kIgiW{\u0018~Bknt8\u0004FlVd>y'Dti\u0019\u007ffh\\";
      l[21] = "gX\u000bz\\kiQLr[p$P\u00013y5Bv\u0014acAl~P&{UNSMmDRI\nQA\u0000~8|\u0011MaJH\b]av]suPa\u0000MkiDo\u007fve\bMF`K\u007f\fwM\\@Z\bC cI_mIowuOz\\ROPHohXA^pKo/@}AkQ}\u0000";
      l[22] = ",1sZr\u0016\"84Ru\ro9y\u0013^:6\u00118[PO\u000e9\u0018\u0004w>.0\fQUAw\u00139\\b(3c*C.\u0017#'5aR<\u000f2;pY6\u0003c(]Y6\u0019\u0010:]z*25\tpZ.\u0004#4\u000fV0\u001066vQNs35a- 5\u0004\u0017[|\u001fu\u0001jzW\u001c\u0015m\u0018zZ";
      l[23] = "\u0004*nU*H\n#)]-SG\"d\u001c!B\u0000$3s\u0012A?{\u000el\u0013O-\u001fqv\u0012W\u0019\u000bu\u000b0u*~9A\fI\u0001~\u001az{j;\u001c6K\tW\u000e\u0001'u:\u0013\u0018~3t\fI]?$A\u0001Q&\u00003MtE.\u0006+[.L\u0004y+b;l8</Q\u0011}Y \"a{\u0017\u0018\u0004%\u00001";
      l[24] = "M(\f\u0017+\u001bS \u0016Xc\u001bI*\u000e\u001fj\u0000\t\n\u0015\u0018v\u001bJ,\b";
      l[25] = "l{wy\u0019\u0000l{`%\u0015\u000fv0`;\u0015\u001aqA7fL]";
      l[26] = "u\u001dc`0+u\u001dt<<$oVt\"<1h'$\u007fm";
      l[27] = "Gm2\u001a)\u0014Gm%F%\u001b]&%X%\u000eZWw\u0004pL";
      l[28] = "z>\u001cBcLz>\u000b\u001eoC`u\u000b\u0000oVg\u0004_Y9";
      l[29] = "NV#\u0011$\u001fEY2^E\u0011NR6\u0004";
      l[30] = "t.@NUJq2H-KYo%FS\\ou(FLW[\u00142@\u0013JNf?\u001e\u001d1Tx AIOQd(\"";
      l[31] = "KSI4b\r\u0000MOr\u001e\u000f\u001bT\u001b.s\u0010r\u0012Mu$Z\u0016T\f*rjIA\u0000$z\u0001\u000bK\u001c.\u001e";
      l[32] = "@u4F]YH7>McT\r26N\u0005C,))N&^\u0014,-Xc\u000f\u0001*rJ\u001a\u000fIs'#";
      l[33] = "\\Q\u000b0zq_UN,\u0007qQNV;kC\u0005\u0003\rg?\u0014U\bGe;x_\bP$\u0007";
      l[34] = "U\u000bP,cM\\\u0016Bt\u0001RZ\u0018qv}H`\u0003usfZ@d\u0006{:\u0003[\u0006\u000bfbS<\r\u0001f8\u000fP\u0007\u0001qy3";
      l[35] = "\nV\n#T%H\\\u0016)07LX\u0006$j#I[\u0013\"]+\\Y\u0006I@,\u000fD\u0000;Mr\u0001?\n+\u000e5KM\u0007u\u0000N";
      l[36] = "!r\r\u001f\u001b\u0019{qP\u0014#\u0002-4\bIO0yuU\u0017#\u0006z-Y\u0016]\\ypR.";
      l[37] = "\u001f\u001ePoU\u0015]\u0014Le1\u0004I\u000fDlZ\u0013j\u0016Z~M~T\u0015\u001e~K\fYK\u0010\u0005A\u001c\u001a\fZwLB\u0014w";
      l[38] = "K=tM%\u001bB>lGUqa8Dl4HJ#(gh\u001a[\u0000Jyjz|'qF0\u001b\u0018\u0000rO$\u001b|\u0000/]\u001cxT\u001eE\u0000*zl\r|V(Gg~\u007f\u0001\u001bNk'ZG\u0019Y|/Ha\rXz\u0010$w\u0011Fe\u007fwG'M\u0019\u0003r`\u0005eKyDf\u0015Ho\u0007e\u0004\u0015SE\fU=eRG~|De\u001a\u001e+\u0015\u00009\u0018\u0015'w\r$@E@";
      l[39] = "E\nSXuI\u0003\u000b[S\u0011GUCF\u001ca]IW\u001b1rb\u0002\tl\u001baF\u0007\u001f\u001d\u0019m\u0012\u0012$g$ck4.].zF\u0017\u001eP\t[H)P@ZzE\u001e\rJ\u0005h\u001a\u001c\"kZ+G0\u000bm\u0005(A7Sb\nID\u0004\u0014[\u001cVb3%B!x\u007fA\u0013\u001b#(\u0013\u0003\u0002S<aP\u001a+Zca@G\u0014[\u0011l\u001eIo\u001c\u000f*\u0012\u001e\r\u0011\u0012rByRB\rv\u0012H\f\u0010\u0007z\"";
      l[40] = "\u0003a`\u007fv4\u0001nr0K7\u000fom&'\u0005^/=yKo\u000e(=&)b\u0013pmA";
      l[41] = "\u0016j\u0002ofy\u0015nGs\u001by\u001bu_dwKO8\u00049*\u001c\u001f3N:'p\u00153Y{\u001b";
      l[42] = "\u000e(6\u0018;G\u0010o4IYAM?\u001a1\bO3. -?E\u0001p/\u00118Y/B\u001f\u0014\u0015^=}z\u001c$\u001e-X\u001f\r\u0015B\u0019z>\u000e\u0010o\u000eV?J8X\u001cA~\f`[\nAw.<a*B\u0004I\u0002X^n'.3I&H7(\t};v\u0000\u001a:v\u001aV!(%\u007f\u000fm=Nfb+r\u0003q4\u0019\u0019q9\u000ed\u001c].FL:J\u0006#w\u0012h@\n\u0013";
      l[43] = "\u0001r\u0006\"nm[q[)Vv\r4\u0003t:DZr]#m\u0013\u0001:\u000e-ku\u00035\u001cbV";
      l[44] = "&v4\u0017\u0000\u0012t9h\u001dj\u000ba*\u0011]!#\u0013{9%%\u0014\rx6'\u0010\u000e\bv\u0019\u000fP#uW\u001a)\u0014\u0004}Z6\u001f#\u0010uv,)\u0013U\u00106j< \u0013<`\u0004W-).to\u0000\u0012\u000e,J\u0016\u000f5..\u007f\u000e=\u0015\"1I\u000e#0$)e57[\u001esX:6!\b4<2'*\u0015u\u007f\u001efW\u0002v63\u0004Z\u001f.fT\u000fP\u001ft:8\u0005P\b5\u0006";
      l[45] = "\n$f[</\u000f8n8\"<\u0011/`F5Q\u001a*:C\"#\u0017t488=\b+`F=!\u0000H";
      l[46] = "2WT!\u0007JvSGsc\rvMQ\"8\u000evMK c\u0012`NN+\u001d\u0017|F-u^I6\u001cI3\u001f\u0016`,\u0012q\u0018\u0000lV\u0016s\tO\fLA-\u0000\u0016rI]%c";
      l[47] = "\bVVs\r\u0001\u001a\u000bIjk\bNAsk \u000f'0`T\u000b0\u00010Cu\u0010*\\1\u001aO\b\b\u00037Zh,\u001f[3sG[#\"\u0013wo\b\u0007#=qiT\u0004/)F@$P/W\u0011g\r$\u0006\u001cLp\u000e#-*\u0012;\u00003\u0006\n[2W=\u000b\u0016n3:,.2xL4\u001d=PsOQ*?\f\u001a\u000b\u0004\u0016\u000f\nAq\u0000\u0012\u0007R*6\u0007VR\nH;\u001a\u000e\u0002m\u0017h\u0005\nR\\I:\u000f\u0006b";
      l[48] = "-\",u;\u001co(0\u007f_\r{38v4\u001a_/8\u001f/\u0015(0&m\"K&K,}a\fl9!#ow";
      l[49] = "\n<aI\u001b\f\u0007bo2\n\u0019\u001c\"6S\u0007\u0005zdb\t[N\u001e\"#V\r~A?:\\\u0018A\u0019<4Wa";
      l[50] = "V\u001cy\u0016LR\u0015Lx\u0003\"S\u001a\u000bA\u0011I\u0011g\u001e%\r\u001b\u0017\u000b\u0014%\u001aZ+\u000eMnE\u001eG\u0004My\u0004\"\u001a\f\u0011u\u0012[Y\\\u0010`|";
      l[51] = "\u0001!tq)\u0011E%g#MSR3aD1S^<b\u001f-E]9ia(YUZ}}sRE(p#})";
      l[52] = "~\u0017\u000b!d+)\u0010\u0007a[1>U\u0001a<(^!>b\u0019\fh$=NaiK#\u0004y\u0005%K\u0015\u0004Q\u0004;x\u0015'R%h~3\u001aY\u0011\u0004i\u0019@A#?}7\u0014t'*P\u0019\u001eif.T\u0005F+&nn!AO#\u0019j\u0002A_\u001f/x\u0005\u001e}5\u001eV\u0010&*\u001e\u0005/F\u0016k6:c4)\u0010;8p\u001a\u001fn>$xy\u000bre/h\u000b\u0006,kTb\u001bEk!&oEK\u0010";
      l[53] = "\tB<w\u007f8B\\:1\u00034W\\}lg20Ig3x%BD9=\u0003fK\u0000\u007fqd-U\u00069\r";
      l[54] = "{\u001bZ4Siy\u0014H{njw\u0015Wm\u0002X&T\u000f5n2vR\u0007m\f?k\nW\n";
      l[55] = "ISt\u0003,i\u0015E&\u0007PlF@z\\<^\u0012\r&\u0002`\tK_'W-lH[bKP";
      l[56] = "\u0000i\u001f\u0014\u000fN\u00124\u0000\riZ\u0017.(\u000b\rE\u0010RR\u0007\u000fH\u0004+\u0011W\u000e]j8\u0013\\\u0018H\u0003k\bQ\u0013\"W>X\\\u000e@Z#\u0000\fi\u0013\u00014\t\u0002\u0010PQ5\u001cl";
      l[57] = "VWxpjZ\u0006R</\u0015@\u0017F|yoT\u0007$`xK\u0015[Zr~[x]\u0004]X%]{4nQ._Q\r?^Y\u001ai!OVd^f1~khXX'0swuD\u0011DmS\u0015B\u0003q+(BP1bP(d\u000b\u0001ao%\u001bb\u0004R#{GY3b~/ok\u0017Y.goQ\u001b=\u0012eG\u0005\u0011z`h\u0019\u000bjpp+^A\u0018}.%%\u0006\u0006;\"rG\u000b\u001bcr\u0015HKW9q(C\u0000\u0017f\u0012";
      l[58] = "I-?YY\u001f\n}>L7\u001e\u0005:\u0017WP\u000f\u0004F0\tF_D*:\tQ\u001exw2U]\b\u00014bTHf";
      l[59] = "9A\u0012v_.k\u000eN|57~\u001d0?M;3\u000e\u0003>P\"\u000f[\u0011J\u000bj)I={Z, \u000f\u0014:\t,/C\r_X\u0016;c\u0015y~\u00029\f=_\u000b\u001dmK\u0010M{1iz\u0014E\bh\u001eN\u00107V\u0003?K=dn\u001b\u0012q\u0016vE-2\u000b\u000b[Hm\u0003c*vr\u0002/R\u0011kl\u0017-Z\u0015\u0007\b>i\u0001\u0015e\u0005#1QrmEb#[\u001b>^o(1";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "sky/base.vert";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "sky/sky.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "sky.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "uniform Config";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "sky.frag.old";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Migrated sky.frag, old version saved as sky.frag.old";
   }

   static {
      String[] var26 = new String[]{
         "\u008b3\u0015N\u0092P\u0099QP\u00ce\u008d?",
         "\u00ebz\u00e5m\u009f[\u0000\u00e2Y%\u00e0x;\u0094q\u00ebd\u00cfI\u00d2\u00f1\u00b5\"5\u000f\u00e3\u0005\u00b6m\u00b2]x\u009fd\u00f7\u0088\u00acPN\u00f7\u00e69\u00a7\u00bf/\u00b0\b\u0085\u00b8\u00ack\u0091i6)\u00cd.S\\%\u00cb\u00e1@{\u00e5\u00fc\u001e\u008e\u00d9y\u0081dwa}\u00a4\u00b3\u00ffr\u00fb\u001c>X<$\u0086\u00ffY.@cy\u009b\u00ba\u00c1\u00c2\u0012\u00e1\u00c1O3\u0003\u00ff'\u00b4\u008e\u00cfv\u0010\u001fC\u00ac\u00ce\u00e4.\tw\u00b4\u00c4\u001e\u001b\u00a8g\u0011\u00bec\f\u0097\u00ae\u00f3\u00ae\u00e8\u000e\u008c0/ \fx\u0085\u000b\u00b4e\u009d\u00a7Ygn\u00e9\u00a0\u00c5^\u0091H\u00aaD_\u00afy\u00da+\u0011O\u00ed\u0007/\t\u008a`\u0001\u00a4\u00b5\u00b0:7\u00df[\u00b0\u00b1\u00c7q\u00b3D//&f\u00af\u00c8\u00f1[v\u00aeN#\u00a4\u00eb\u00ef\u00f5*\u00e6&\u00f4\u001ew\u00bf\u00ea\u00f3Yu D\u009d\u00c4\u00eb\u0099U\u00a9Cz/3\u0086N; \f\u0000\u0085B\u00f8\u008d\u009fG\u009eg\u00a8c\u00c8\u00df8\u0000\u00ee|\u00d9\u008b?u\u00ec\u00a5w=\u00bf\u00fe^\u0086\u0099m\u00b0#[\u00f3J\u009e\u00e9\u0099Y\u00e3j\u0002\u00eb!\u009b\u00f4\u0091\u00feB\u0007",
         "\u00dcx)\u00ca\u000e\u0081.,F\u00ce\u008d={j",
         "ZI\u00c8\u001f\u00f3\u00abV\u00eb#\u00e6+\u00b8M'0/]\u0084\u0000VH,\u00c8\u001bX\u00a9\u00b1`D&*\u0014\u0000\u00e9(\u00e1\u00ec\u00b5\u00ca\u00db74\u0082\u00ae`L\u00c7\u00d2\u009b\u00be\u00f41",
         "-C\u00c1A\f\u0083\u00dcX\u00a8\u00b4\u009b\\\u00ce",
         "\u009d\u00a7\u00d7\u00dd\u00df\u001a\u009fk\u00c3\u00f4\u00b3\u00c5",
         "Mt\u00cd\u00a6\u0089M\u00fa\u00f2",
         "\u00ce\u00c2\u0099\u00a9\u00adb\u0000 P\u008e\u00daRZ\u00f8\u008e4\tiA\u009e\u00a4\u0090\u009f\u00fc\u00f2\u00a1\u00f49<Vt=\u00cc\u00e0t\u008fp\u009f\u0098\u0098\u00b5bA\u00d9\u009a\u00aey+\u00c1\u00f9\u00a9\u00ce\u008b\u00b8\u00eb\u0087%\u0093\u008c\u00ef\fg2\u00cd\u00af,\u008axwN\u0098~.'"
      };
      b = var26;
      String[] var27 = new String[8];
      c = var27;
      long[] var28 = new long[]{
         -6950041734908918165L,
         1504942945731874985L,
         8553190260980691965L,
         -8408893508274525085L,
         -4984098811561028058L,
         -8644280129317250018L,
         1766181153051765328L,
         4943802415599715235L,
         3848415455074917144L,
         -7090527627107224301L,
         -333263379657629918L,
         -5823477270256321471L,
         -2220193840754939416L,
         -105489261644361767L,
         -1843252930117605868L,
         -364744672533813692L,
         6473218200715246004L,
         -820737205737062429L,
         3426575609805431572L,
         -6466479592267095014L,
         -3356183026286394577L,
         6258141815482230373L,
         -7485825066720481417L,
         -6991452753822950342L,
         -4458433606384187564L,
         8961040940760399595L,
         2322391058265877265L,
         -2386256851477024629L,
         -2204323503166415121L,
         -9055382595545376176L,
         2485441400616851787L,
         302255906188546897L,
         -4172689570154183463L,
         -3408805129803638207L,
         4206511685741758008L,
         -5655868813038733401L,
         3879472858680272724L
      };
      d = var28;
      Integer[] var29 = new Integer[37];
      e = var29;
      long[] var30 = new long[]{8701483959809311999L, 5391143064959199432L, 1453383896444455216L, 7208788744309170209L, 891010233025423198L};
      f = var30;
      Long[] var31 = new Long[5];
      g = var31;
      Object[] var32 = new Object[]{
         "f1LPA'e?\u0014W\u0006%i~jP\u001b!",
         "o\u0000RkN\u0010d\u000fC$3\bw\bJm",
         "?Lc\u0013\u0017\u001e!Dy\\K\u000e2Hm\\i\n!Yp\u0000W",
         "H\u0013 sg\u0016C\u001c1<\n\u0012C\u0000\u0005w8\u000fG\u001c5w",
         "ISc\u007f\u001cQW[y0@ADWm0\u007fEWQ}{@",
         boolean.class,
         "\u0004~\u007f#`/\nw8+g4GvujS\u0010!M\u0006'o\n\u000f\u007fg:C\"-P;:f\u0004\u0002v<\u0000Gr8B\u001f\n1\u000b\u0007\\(>Y\u0012\u001fs%\n[\u0007\"vh+\u007f\u00160La+P\u0014\b.d:0\b:P\u0019\u0019]\u0005\u0007#&\n^2:#\u0013\nox&Cey<\"Xc9>}q*y\b+l",
         int.class,
         void.class,
         "\u000e?\f7IY\r1T0\u000e[\u0001p<?\u000bR\u0017",
         "\u000e<Q`\u0015\u0004{\u001eRnM\u0003<\u001c^/,\u00150\u001etq\u0017\f:\u001e\u0000",
         "Ji\u001eV6\u0004Af\u000f\u0019K\u0011S|\rZ",
         long.class,
         "4qtNH =\u007fw\u0007\u000b-;\u007fc\u0005\u0016+y|l\u0006C*%m73Q+f*)\"P&;z|\u0012",
         float.class,
         "v\u0016i\u000e\u0013y}\u0019xA{ys\u0016k",
         "}Kn\u0015'\bsB)\u001d \u0013>Cd\\\t,\u007f~\u0019(&S@`\nL%\u0013\u007fXt\u0013\u0017>Afw,x(yA1\u001e\u0019PR\u007f$\u0015;5^Ev+\t+E\u001as>8\f`}-\u001c\u000b>fD\u0007H4\u000btM\f4y>X[\u0004\u001d\u001c/qZ5\b<Tx{yM\u001f&$f\rL&,AY(7\b",
         "yH\t\u001c\u0015Vd]Q>T[|[",
         "OZ{44\\AS<<3G\fRq}\u0004\u0001aVl\u00007Ijs<\u0016\t\u0005Zu\u001c\u0011\u001fJ\u0010g9,\tV\u0015r4h5v\u0015z7\r\u0004\u0006to\u00073\u0018RPW\u00133)Kfpba\u0014W[J6,1fKs\u0003!\u000ekvg-\u0012\u000f^ge\u001d\u0003-fj\u00071\u0015\u001b\nGl1!\u0015RCq1\u000fm",
         "B,\u0000/o~L%G'he\u0001$\nfqWd\u0019K4H_H'l:iA|\u0013V\u00061bI>X&h&z\n\\\u0016Cyh\u0003g1t|\u001f\u0004F)j'\u0018\u000eX\u0010oz^\bC\u0005r'a1\u001bvj|\u001e(EqbDm\u0000A2us\u001c!T1tb],i2?DK%H:qY\u001b\u000bZ4v",
         "?Y8jqA1P\u007fbvZ|Q2#Ri5L$fP~\u001a\u000fG]!m\u000bmP}o[;\u0004WtR\u001a\u0015mZEMkamo>.D:ZwI`\\5TxRI|\u001a]!]R\u0018\u0014s~oQe?ZfNQ|kIgiW{\u0018~Bknt8\u0004FlVd>y'Dti\u0019\u007ffh\\",
         "gX\u000bz\\kiQLr[p$P\u00013y5Bv\u0014acAl~P&{UNSMmDRI\nQA\u0000~8|\u0011MaJH\b]av]suPa\u0000MkiDo\u007fve\bMF`K\u007f\fwM\\@Z\bC cI_mIowuOz\\ROPHohXA^pKo/@}AkQ}\u0000",
         ",1sZr\u0016\"84Ru\ro9y\u0013^:6\u00118[PO\u000e9\u0018\u0004w>.0\fQUAw\u00139\\b(3c*C.\u0017#'5aR<\u000f2;pY6\u0003c(]Y6\u0019\u0010:]z*25\tpZ.\u0004#4\u000fV0\u001066vQNs35a- 5\u0004\u0017[|\u001fu\u0001jzW\u001c\u0015m\u0018zZ",
         "\u0004*nU*H\n#)]-SG\"d\u001c!B\u0000$3s\u0012A?{\u000el\u0013O-\u001fqv\u0012W\u0019\u000bu\u000b0u*~9A\fI\u0001~\u001az{j;\u001c6K\tW\u000e\u0001'u:\u0013\u0018~3t\fI]?$A\u0001Q&\u00003MtE.\u0006+[.L\u0004y+b;l8</Q\u0011}Y \"a{\u0017\u0018\u0004%\u00001",
         "M(\f\u0017+\u001bS \u0016Xc\u001bI*\u000e\u001fj\u0000\t\n\u0015\u0018v\u001bJ,\b",
         "l{wy\u0019\u0000l{`%\u0015\u000fv0`;\u0015\u001aqA7fL]",
         "u\u001dc`0+u\u001dt<<$oVt\"<1h'$\u007fm",
         "Gm2\u001a)\u0014Gm%F%\u001b]&%X%\u000eZWw\u0004pL",
         "z>\u001cBcLz>\u000b\u001eoC`u\u000b\u0000oVg\u0004_Y9",
         "NV#\u0011$\u001fEY2^E\u0011NR6\u0004",
         "t.@NUJq2H-KYo%FS\\ou(FLW[\u00142@\u0013JNf?\u001e\u001d1Tx AIOQd(\"",
         "KSI4b\r\u0000MOr\u001e\u000f\u001bT\u001b.s\u0010r\u0012Mu$Z\u0016T\f*rjIA\u0000$z\u0001\u000bK\u001c.\u001e",
         "@u4F]YH7>McT\r26N\u0005C,))N&^\u0014,-Xc\u000f\u0001*rJ\u001a\u000fIs'#",
         "\\Q\u000b0zq_UN,\u0007qQNV;kC\u0005\u0003\rg?\u0014U\bGe;x_\bP$\u0007",
         "U\u000bP,cM\\\u0016Bt\u0001RZ\u0018qv}H`\u0003usfZ@d\u0006{:\u0003[\u0006\u000bfbS<\r\u0001f8\u000fP\u0007\u0001qy3",
         "\nV\n#T%H\\\u0016)07LX\u0006$j#I[\u0013\"]+\\Y\u0006I@,\u000fD\u0000;Mr\u0001?\n+\u000e5KM\u0007u\u0000N",
         "!r\r\u001f\u001b\u0019{qP\u0014#\u0002-4\bIO0yuU\u0017#\u0006z-Y\u0016]\\ypR.",
         "\u001f\u001ePoU\u0015]\u0014Le1\u0004I\u000fDlZ\u0013j\u0016Z~M~T\u0015\u001e~K\fYK\u0010\u0005A\u001c\u001a\fZwLB\u0014w",
         "K=tM%\u001bB>lGUqa8Dl4HJ#(gh\u001a[\u0000Jyjz|'qF0\u001b\u0018\u0000rO$\u001b|\u0000/]\u001cxT\u001eE\u0000*zl\r|V(Gg~\u007f\u0001\u001bNk'ZG\u0019Y|/Ha\rXz\u0010$w\u0011Fe\u007fwG'M\u0019\u0003r`\u0005eKyDf\u0015Ho\u0007e\u0004\u0015SE\fU=eRG~|De\u001a\u001e+\u0015\u00009\u0018\u0015'w\r$@E@",
         "E\nSXuI\u0003\u000b[S\u0011GUCF\u001ca]IW\u001b1rb\u0002\tl\u001baF\u0007\u001f\u001d\u0019m\u0012\u0012$g$ck4.].zF\u0017\u001eP\t[H)P@ZzE\u001e\rJ\u0005h\u001a\u001c\"kZ+G0\u000bm\u0005(A7Sb\nID\u0004\u0014[\u001cVb3%B!x\u007fA\u0013\u001b#(\u0013\u0003\u0002S<aP\u001a+Zca@G\u0014[\u0011l\u001eIo\u001c\u000f*\u0012\u001e\r\u0011\u0012rByRB\rv\u0012H\f\u0010\u0007z\"",
         "\u0003a`\u007fv4\u0001nr0K7\u000fom&'\u0005^/=yKo\u000e(=&)b\u0013pmA",
         "\u0016j\u0002ofy\u0015nGs\u001by\u001bu_dwKO8\u00049*\u001c\u001f3N:'p\u00153Y{\u001b",
         "\u000e(6\u0018;G\u0010o4IYAM?\u001a1\bO3. -?E\u0001p/\u00118Y/B\u001f\u0014\u0015^=}z\u001c$\u001e-X\u001f\r\u0015B\u0019z>\u000e\u0010o\u000eV?J8X\u001cA~\f`[\nAw.<a*B\u0004I\u0002X^n'.3I&H7(\t};v\u0000\u001a:v\u001aV!(%\u007f\u000fm=Nfb+r\u0003q4\u0019\u0019q9\u000ed\u001c].FL:J\u0006#w\u0012h@\n\u0013",
         "\u0001r\u0006\"nm[q[)Vv\r4\u0003t:DZr]#m\u0013\u0001:\u000e-ku\u00035\u001cbV",
         "&v4\u0017\u0000\u0012t9h\u001dj\u000ba*\u0011]!#\u0013{9%%\u0014\rx6'\u0010\u000e\bv\u0019\u000fP#uW\u001a)\u0014\u0004}Z6\u001f#\u0010uv,)\u0013U\u00106j< \u0013<`\u0004W-).to\u0000\u0012\u000e,J\u0016\u000f5..\u007f\u000e=\u0015\"1I\u000e#0$)e57[\u001esX:6!\b4<2'*\u0015u\u007f\u001efW\u0002v63\u0004Z\u001f.fT\u000fP\u001ft:8\u0005P\b5\u0006",
         "\n$f[</\u000f8n8\"<\u0011/`F5Q\u001a*:C\"#\u0017t488=\b+`F=!\u0000H",
         "2WT!\u0007JvSGsc\rvMQ\"8\u000evMK c\u0012`NN+\u001d\u0017|F-u^I6\u001cI3\u001f\u0016`,\u0012q\u0018\u0000lV\u0016s\tO\fLA-\u0000\u0016rI]%c",
         "\bVVs\r\u0001\u001a\u000bIjk\bNAsk \u000f'0`T\u000b0\u00010Cu\u0010*\\1\u001aO\b\b\u00037Zh,\u001f[3sG[#\"\u0013wo\b\u0007#=qiT\u0004/)F@$P/W\u0011g\r$\u0006\u001cLp\u000e#-*\u0012;\u00003\u0006\n[2W=\u000b\u0016n3:,.2xL4\u001d=PsOQ*?\f\u001a\u000b\u0004\u0016\u000f\nAq\u0000\u0012\u0007R*6\u0007VR\nH;\u001a\u000e\u0002m\u0017h\u0005\nR\\I:\u000f\u0006b",
         "-\",u;\u001co(0\u007f_\r{38v4\u001a_/8\u001f/\u0015(0&m\"K&K,}a\fl9!#ow",
         "\n<aI\u001b\f\u0007bo2\n\u0019\u001c\"6S\u0007\u0005zdb\t[N\u001e\"#V\r~A?:\\\u0018A\u0019<4Wa",
         "V\u001cy\u0016LR\u0015Lx\u0003\"S\u001a\u000bA\u0011I\u0011g\u001e%\r\u001b\u0017\u000b\u0014%\u001aZ+\u000eMnE\u001eG\u0004My\u0004\"\u001a\f\u0011u\u0012[Y\\\u0010`|",
         "\u0001!tq)\u0011E%g#MSR3aD1S^<b\u001f-E]9ia(YUZ}}sRE(p#})",
         "~\u0017\u000b!d+)\u0010\u0007a[1>U\u0001a<(^!>b\u0019\fh$=NaiK#\u0004y\u0005%K\u0015\u0004Q\u0004;x\u0015'R%h~3\u001aY\u0011\u0004i\u0019@A#?}7\u0014t'*P\u0019\u001eif.T\u0005F+&nn!AO#\u0019j\u0002A_\u001f/x\u0005\u001e}5\u001eV\u0010&*\u001e\u0005/F\u0016k6:c4)\u0010;8p\u001a\u001fn>$xy\u000bre/h\u000b\u0006,kTb\u001bEk!&oEK\u0010",
         "\tB<w\u007f8B\\:1\u00034W\\}lg20Ig3x%BD9=\u0003fK\u0000\u007fqd-U\u00069\r",
         "{\u001bZ4Siy\u0014H{njw\u0015Wm\u0002X&T\u000f5n2vR\u0007m\f?k\nW\n",
         "ISt\u0003,i\u0015E&\u0007PlF@z\\<^\u0012\r&\u0002`\tK_'W-lH[bKP",
         "\u0000i\u001f\u0014\u000fN\u00124\u0000\riZ\u0017.(\u000b\rE\u0010RR\u0007\u000fH\u0004+\u0011W\u000e]j8\u0013\\\u0018H\u0003k\bQ\u0013\"W>X\\\u000e@Z#\u0000\fi\u0013\u00014\t\u0002\u0010PQ5\u001cl",
         "VWxpjZ\u0006R</\u0015@\u0017F|yoT\u0007$`xK\u0015[Zr~[x]\u0004]X%]{4nQ._Q\r?^Y\u001ai!OVd^f1~khXX'0swuD\u0011DmS\u0015B\u0003q+(BP1bP(d\u000b\u0001ao%\u001bb\u0004R#{GY3b~/ok\u0017Y.goQ\u001b=\u0012eG\u0005\u0011z`h\u0019\u000bjpp+^A\u0018}.%%\u0006\u0006;\"rG\u000b\u001bcr\u0015HKW9q(C\u0000\u0017f\u0012",
         "I-?YY\u001f\n}>L7\u001e\u0005:\u0017WP\u000f\u0004F0\tF_D*:\tQ\u001exw2U]\b\u00014bTHf",
         "9A\u0012v_.k\u000eN|57~\u001d0?M;3\u000e\u0003>P\"\u000f[\u0011J\u000bj)I={Z, \u000f\u0014:\t,/C\r_X\u0016;c\u0015y~\u00029\f=_\u000b\u001dmK\u0010M{1iz\u0014E\bh\u001eN\u00107V\u0003?K=dn\u001b\u0012q\u0016vE-2\u000b\u000b[Hm\u0003c*vr\u0002/R\u0011kl\u0017-Z\u0015\u0007\b>i\u0001\u0015e\u0005#1QrmEb#[\u001b>^o(1"
      };
      l = var32;
      String[] var33 = new String[60];
      var33[5] = "java/lang/Boolean";
      var33[7] = "java/lang/Integer";
      var33[8] = "java/lang/Void";
      var33[12] = "java/lang/Long";
      var33[14] = "java/lang/Float";
      m = var33;
   }
}
