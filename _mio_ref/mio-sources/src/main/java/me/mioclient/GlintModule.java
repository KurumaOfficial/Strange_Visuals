package me.mioclient;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.awt.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import org.joml.Vector4f;

public class GlintModule extends Module {
   private static final Vector4f m$$ab17rG0lwIhTboTogWk9fSxpIVFxYEZgUYcP5rAdnTMgO2i8NzZMxkukOCnA9S0ibQhMRQMCk5itC3Kx9LA0pcGIQBacebaZy = new Vector4f();
   private static final Identifier m$$5pjBiLbcw0ujGubbk3ErJ7nqqZd4uCCtrIAFeYfTKk8Xvs75xVbkBRnHs28t9JYV8mJWCw9fZdWf0jxVZhZZKaX4Y9BHKeeCz;
   public MioType0042 m$$CcFhSOTP6XMpjEZFG3WLiJNXmfYBg7dy9pOkyG4cdz8XhTaHPnKygwFVOpLQzDRZKD98mCfMiRY48YmvtrN3zrk1vh30o1aXs;
   private MioType0042 m$$1epKtdCuTevhMf0euCRYmHLJ4uRvL4Z6Bb3ctYizUyZ2mcagloB17IV3bgchyv0bn0f0UmFk2XZvJxSsehCfAktEgwxwk4f2z;
   private static int protectionSeed = 1353042454;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] i;
   private static final String[] j;

   public GlintModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      GlintModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0514 var1) {
      if (!ChamsModule.m$$zUfZ4x6wnrFXvvtR0m2e6ltPyuW4q6zjCxakIZutVjJIyeDxXNWOGkH8ayPgFRxJxxRGgB7FBfmNpXtblSRPgQLWNLppQLb1I) {
         MioType0514 var3 = var1;
         if (var3.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
            MinecraftClient var4 = MinecraftClient.getInstance();
            TextureManager var10000 = var4.getTextureManager();
            Identifier var6 = m$$5pjBiLbcw0ujGubbk3ErJ7nqqZd4uCCtrIAFeYfTKk8Xvs75xVbkBRnHs28t9JYV8mJWCw9fZdWf0jxVZhZZKaX4Y9BHKeeCz;
            TextureManager var5 = var10000;
            AbstractTexture var2 = var5.getTexture(var6);
            AbstractTexture var7 = var2;
            GpuTextureView var9 = var7.getGlTextureView();
            MioType0514 var8 = var1;
            var8.setOverride(var9);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0579 var1) {
      if (!ChamsModule.m$$zUfZ4x6wnrFXvvtR0m2e6ltPyuW4q6zjCxakIZutVjJIyeDxXNWOGkH8ayPgFRxJxxRGgB7FBfmNpXtblSRPgQLWNLppQLb1I) {
         int var2 = 1086849024;
         MioType0042 var3 = this.m$$1epKtdCuTevhMf0euCRYmHLJ4uRvL4Z6Bb3ctYizUyZ2mcagloB17IV3bgchyv0bn0f0UmFk2XZvJxSsehCfAktEgwxwk4f2z;
         Integer var4 = (Integer)var3.getValue();
         int var10002 = var4;
         int var6 = 1253601795;
         int var5 = var10002;
         float var8 = 6.25F * m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(var5, var6);
         MioType0579 var7 = var1;
         var7.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(var8);
      }
   }

   public Vector4f m$$VKAqKlqf7YOGKfHCceqjvJSX47Yq7U4uJmoFchIE9J2nptqOZlhCPELlRdKsOcXYsbrx89tRHa6CXcPoP1jntHxSbyoNXhfGv(int var1) {
      MioType0042 var3 = this.m$$CcFhSOTP6XMpjEZFG3WLiJNXmfYBg7dy9pOkyG4cdz8XhTaHPnKygwFVOpLQzDRZKD98mCfMiRY48YmvtrN3zrk1vh30o1aXs;
      Color var2 = (Color)var3.getValue();
      Vector4f var10000 = m$$ab17rG0lwIhTboTogWk9fSxpIVFxYEZgUYcP5rAdnTMgO2i8NzZMxkukOCnA9S0ibQhMRQMCk5itC3Kx9LA0pcGIQBacebaZy;
      Color var4 = var2;
      float var10001 = var4.getRed();
      int var5 = ((1912721998 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1912721998 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 1353042471;
      var10001 /= Float.intBitsToFloat(var5);
      Color var6 = var2;
      float var10002 = var6.getGreen();
      int var7 = ((460994080 + var1 >>> 5 | 460994080 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      var10002 /= Float.intBitsToFloat(var7);
      Color var8 = var2;
      float var10003 = var8.getBlue();
      int var9 = ((1531382413 + var1 >>> 15 | 1531382413 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      var10003 /= Float.intBitsToFloat(var9);
      int var10 = ((-1688586720 + var1 >>> 5 | -1688586720 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      float var15 = Float.intBitsToFloat(var10);
      float var14 = var10003;
      float var13 = var10002;
      float var12 = var10001;
      Vector4f var11 = var10000;
      var11.set(var12, var13, var14, var15);
      return m$$ab17rG0lwIhTboTogWk9fSxpIVFxYEZgUYcP5rAdnTMgO2i8NzZMxkukOCnA9S0ibQhMRQMCk5itC3Kx9LA0pcGIQBacebaZy;
   }

   public static float m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(int var0, int var1) {
      return switch (var0) {
         case 2 -> {
            int var2 = (
                  (((-2025498617 ^ protectionSeed + var1) >>> 7 | (-2025498617 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((-2025498617 ^ protectionSeed + var1) >>> 7 | (-2025498617 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            yield Float.intBitsToFloat(var2);
         }
         case 3 -> {
            int var3 = (-636936956 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            yield Float.intBitsToFloat(var3);
         }
         case 4 -> {
            int var4 = ((-1676340690 + var1 >>> 5 | -1676340690 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            yield Float.intBitsToFloat(var4);
         }
         case 5 -> {
            int var5 = ((-605891708 + var1 >>> 15 | -605891708 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            yield Float.intBitsToFloat(var5);
         }
         default -> {
            int var6 = (1041999664 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            yield Float.intBitsToFloat(var6);
         }
      };
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      i[0] = "\u001fAp<D\u0002\u0014Nas,\u0002\u001aAr";
      i[1] = int.class;
      j[1] = "java/lang/Integer";
      i[2] = float.class;
      j[2] = "java/lang/Float";
      i[3] = "\\^xF,]AK dmPYM";
      i[4] = "a5\u001e\u0017Lac+WoCmz(\u000b\r@";
      i[5] = "`N\u0011i\u0002dnGVa\u0005\u007f#F\u001b [\\CqK^XjHA\u0006sX2?\u0019Wo'qg[kJ=d>nwC#{\u007fLLJ\u0018btfsg\u0002FW[Tq1e5C\u000fw_cIG\rU\n^y\u007fy0*`BH[t-9WxgA3[Ds\u0006B\"@B\u0013\tc\u001as`DXM\u000f";
      i[6] = "\bprE`\u001b\u0003\u007fc\n\u0001\u0015\btgP";
      i[7] = "\u007f#uw\u0006\u000e\u007f#b+\n\u0001ehb5\n\u0014b\u00193`]W";
      i[8] = "kqd\t7_`~uFJGsy|\u000f";
      i[9] = "\u0016[k_&K\u0018R,W!PUSa\u0016\ng\f{ ^\u0004\u00124S\u0000\u0001#c\u0014Z\u0014T\u0001\u001cMy!Y6u\t\t2FzJ\u0019M-d\u0006a5X#u\rk9\t0X\rk#z\"X.w\b_\u0011u\u000es>I,\n\u0002m*\\.s\u0005\u0013IY-dy}\u000fn\u000f^(BOkr\u007f\u0003A/\u0007\u0000\u007f\u000e";
      i[10] = long.class;
      j[10] = "java/lang/Long";
      i[11] = "5y(4A\u0002>v9{&\u0000+}90\u001d";
      i[12] = "S,\u0011XWg]%VPP|\u0010$\u001b\u0011u@Q\n\rb{A\u0007\u0000SAJCw\u007fxY\u007fKJ.pBt}\u0006+EQMDx\u0019Z}Y^f=GrmmV\u0002w]KAF!hFL{\u000f\u0010wlMCz~Fw\rGW\fZ~_iU\u0005JLzM_xy\u0003N~K\u001chMVZD(gDd";
      i[13] = void.class;
      j[13] = "java/lang/Void";
      i[14] = "QP\r#,\u001b_YJ++\u0000\u0012X\u0007j!M^ro/\u00062KzG&\f\u0017XoH\u001bw\u0012\u000boz!q.isJ\u000b5?Y\u0007\u0017\u0000\u001d\u0000DQ[\u00014\u001cfFf8.1j@e')2uQu\u001e\u001f$_LR \u0012\u0002\u000fmD\u0018\u00003\n\u0001F\b& Xwjw-GHxb:/>O][\u00187";
      i[15] = "=\u0001/rLU3\bhzKN~\t%;mC\u0006#g,Kw\t1whLO\b\u0001tODW1\u00005GaQ1Rd+lu)\fl/UN\u0011\u0001Ol\u0011T#2cjqh%\\KNT\\\u0014%HL\u0015s(\u0000{xc[(+8UbvhTJn|\b \u000bXSt\u000b*)jz]\t61BIg";
      i[16] = "\b?o2MR\u00066(:JIK7e{qZ\fh\u0011\tCk2?\fhm\u0005 o9.uTQm)*QI\u001dn\u000e\tn\u007f\u0012\"r,fv\u00034\b\u0018wo\f*\u0002max\f\u000e\u00191t|\u001f\t77}NT\u00029)UWV-\u0019\u001dQG \fr>G\f\u001f\u00117)mD\u0013.v\u0016\u0017^,\u000b\u00144\u0011";
      i[17] = "\u000f\u0003N\u001f$\u0010\u0006\rMVg\u001d\u0000\rYTz\u001bB\u0018FI=\n\u001e\tP\u001f\u000e\u000f\u00198FI=\n\u001e\tuX,\b";
      i[18] = "\u000e\u000b$&1v\u000e\u000b3z=y\u0014@3d=l\u00131a8j/";
      i[19] = "\u00005$0PK\u000053l\\D\u001a~3r\\Q\u001d\u000fa.\t\u0016";
      i[20] = "lU?ED:lU(\u0019H5v\u001e(\u0007H qoxZ\u0019";
      i[21] = "\u0000L\u0004avc^Q^&FyY@j3\"eR<\rj>j\u0003\u0000Mj?d?";
      i[22] = "\u001eVUm|\u007fV[Fm\u0011*\u0002\u0014q\u0007}\u000bqwT>+\u007fluR\u0011Z\u0016_ZH\u0014+\f|AT\u001bN\u000fa\u0007|>mvi\u0005L1^,\u0017\u0005f\u001e,\u0017\\B_mWw\u0014\\T-* kHu\u0007l~wy\u007f7h?\u0015\u0001r6r6Wzo\u001eI-a@d\u001b,\reW}(z\u000beDbU(0\u0014\u0004A)p$\u0013Y-d(\u007fNI@1!sO8";
      i[23] = "DzQU\tyQ-\\Zbb\u0002ovU:bV\u001f\u0002z#:i\u0006pPZUs\u000fum\u0006HH\u000fwN=aK\u0003`p\u0006WJ?Qn,N\u0015\u0005RZ-Va\u0005E`\u001cKw\u001apa\u0013ul\u0007gV2K\u0017|\f\t0\\H\nEaSYC>]o dBsZU::H.qP\u000fIN,~0\b6\u0011 ^\u0001]>P3<";
      i[24] = "A\u001fu?f\rTHx0\r\bFZ_$`\tQGt7\r\u0018\u0012M!j7\u0013JZ`Z<J\u001bFi7iC\u0017G\u0018";
      i[25] = "\tw\u0000m\u0003+X!\u0017\n\u0007s\u0018\r\u001bv\u001dI\u0003\t\u001em\u000fid~Jr\u0014)X>Js\u001a\u0015]8@6\ni\u0005,Gkf";
      i[26] = "v~V|w\r~dTw\u0015\u0005p\u007fM+y7!=\u0014}\u0015\\cb\u001d/-\t\u007f`SLy\u000epb\u0016<j\u0000-o-";
      i[27] = "y\u001585\ta,\t:{j<(\u00179b\u0006\u000e{Sg8WYx\u0012e5\u0011i([2yjd<Wi~Z4u\u0000%\u0005V'$[:=\u0003;&\u0015Y";
      i[28] = "\u0018XCi;M\rWKwES\u0019UBb)aM\u0014\u001f<EZ\u0005HN{>O\n@P\u0005";
      i[29] = "\u000e\u0003\u001a*5{B\u001b\u0019<\n!\u0013P\u0007rg\u0006f\u000e=|V&^\u0002PrEt\u007f1\u001855\u0014T6/\"U/\u007f8\u0001.T\u001eT\u0004\\\u0001t&\u000581*l~\u0003\u0017-3W\u0003\u0006\u00051,;5Y\u0012\u000b#W\u0014UF;\u0000p~a3\u0000v0}g\u001c\u000e}:\u001fn\fP\u0003e\u0001|F\u0018\u00177\bc\u0010 M3tG\u000e]qstF\u0000at:<M@]4:=C|X20xS\u0000\u0000&7%?";
      i[30] = "Q\u001fhVl4\t\u001bg\f\u000f\u0016+\u0003Ran/\u0000\u0018>j2}\u0011;\\t0\u001d6\u001cgKj|R;dB~|6;9PF\u001f\u001e%S\rp\u001d&6j[r -Ei\fA)!\u001cLJC>6\u0014^lW?0+2zK!/DaJ}*S8dm_\u0002\u0001BRkO/%<s\tO4\u000f7C00)\u000f\u0006{Ahx\u001dF\u0003\t?<\u001dG?I?=\u0013{";
      i[31] = "\u0015}\u0019\u0005!\u0006\u0017sF\u001f\u0011\u0013B>f\u001b|\u0011IB\u0010Qi\u000e\u0013~PQh\u0000/";
      i[32] = "{xn<K:hv31p/zjc:\u001c\u001d(/=`AJ|/hd@pww\u007f%p";
      i[33] = "F`Qg\f\u0007\u001ed^=o\u0011\u0003ag|01\u00058bK3.;m]L\u0001+)yTx3;$X[]\u001d.\u0011C`Y,/AK_0\u0003\u00145nC_\r\u0017Gc\u0001@0(@C\u0005K2\u0014\u001c<QG\u0001'#h\u0006YR\f2zDsVK6o~L\u000b8\u0002yes\u0003\u001d9_tL\u0015\r\u0003`H\u0001SH\u001btQg\u0012F\u0007u:0VG\u0018uWe_K\u0019\u0004";
      i[34] = "^pG-+\u0017\u0015tX8F\u0001\ts;l9@XcG4-G\u0005\u000f\u0002*|F\bsZ>{\u001bd6Doz\u0016\u0018nPh'z]p\u0001i*\u0006\u0005d\u00064F@\u001bsC8+\u000b\u001flVU";
      i[35] = "7XK\u0018R.\"WC\u0006,06UJ\u0013@\u0002b\u0014\u0011M,>&R\u001a\u0016A6<P\u0011t";
      i[36] = "_s\u0013\u0000l6]}L\u001a\\#\b0i\u0000!!eu\u0013\u001c.pY5\u0013\u001d L";
      i[37] = ":*TM\u001eA8$\u000bW.Tmi>DB;9%\u001c[\u0012\u0007y%\u001dU.";
      i[38] = "l+0\u000b\u001fk38+Nsz:&\f\\\u0017h:Zn\n\u0010e<</\u0004\fdW";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Glint";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Changes your enchantment glint's color.";
   }

   static {
      String[] var23 = new String[]{
         "?\u00ce\u00ad\u00d2\u009f\u009c\u000bz\u0005\u0004\u0083p\u008bW;@\u00acf\u009e\u00f5\u001d!\r\u0099\"\u00ae\f7\u000e\u00d6ESK\u0014\"\u00e1\u00a9\u00af\u0099",
         "\u00c1\u00c6\u00feW\u00ef",
         "\u001f\u00f5L\u00d7f\u001dyO\u0080",
         "\u0090\u00a6\u0090i\u0010\u00a5\u00bc\u00fbq\u0011\u008cV\u009a\u00eb\u00de\u00c4^\u0081"
      };
      e = var23;
      String[] var24 = new String[4];
      f = var24;
      long[] var25 = new long[]{
         -6705836538239454634L,
         3008360036026702633L,
         -8918154206198476282L,
         7722533466228567701L,
         -6866920743533588495L,
         5178432031607889892L,
         6821572018993736991L,
         7748011980287128683L,
         -1404757069399633634L,
         -5965623775535790664L,
         7574965915377143525L,
         5406762831683544898L,
         -7736026144259809120L,
         4165115476194256347L,
         2375886028819477076L,
         -3038799250003835727L,
         -1716316447001057779L,
         8160657285788498409L,
         -4389678932282525415L,
         -7702011009255892614L,
         -2845269092835735988L,
         -6049597357336420092L,
         -3955460890564519803L,
         -4403107632075635860L,
         8300186122064512893L,
         5062485614529051474L,
         5284934178257905517L,
         -7907349968726314985L,
         637810965730574424L,
         5759143812953659612L,
         7294231160898056299L,
         552035345122894639L,
         -2196941991089233406L,
         -4226708546624263791L,
         2259661861988605879L,
         5405983330026633439L,
         -5537306474670989245L,
         7858978261144478037L,
         2858910162342249567L,
         -961645257702843052L,
         -3334916998278531803L,
         -1407257124286382959L
      };
      g = var25;
      Integer[] var26 = new Integer[42];
      h = var26;
      Object[] var27 = new Object[]{
         "\u001fAp<D\u0002\u0014Nas,\u0002\u001aAr",
         int.class,
         float.class,
         "\\^xF,]AK dmPYM",
         "a5\u001e\u0017Lac+WoCmz(\u000b\r@",
         "`N\u0011i\u0002dnGVa\u0005\u007f#F\u001b [\\CqK^XjHA\u0006sX2?\u0019Wo'qg[kJ=d>nwC#{\u007fLLJ\u0018btfsg\u0002FW[Tq1e5C\u000fw_cIG\rU\n^y\u007fy0*`BH[t-9WxgA3[Ds\u0006B\"@B\u0013\tc\u001as`DXM\u000f",
         "\bprE`\u001b\u0003\u007fc\n\u0001\u0015\btgP",
         "\u007f#uw\u0006\u000e\u007f#b+\n\u0001ehb5\n\u0014b\u00193`]W",
         "kqd\t7_`~uFJGsy|\u000f",
         "\u0016[k_&K\u0018R,W!PUSa\u0016\ng\f{ ^\u0004\u00124S\u0000\u0001#c\u0014Z\u0014T\u0001\u001cMy!Y6u\t\t2FzJ\u0019M-d\u0006a5X#u\rk9\t0X\rk#z\"X.w\b_\u0011u\u000es>I,\n\u0002m*\\.s\u0005\u0013IY-dy}\u000fn\u000f^(BOkr\u007f\u0003A/\u0007\u0000\u007f\u000e",
         long.class,
         "5y(4A\u0002>v9{&\u0000+}90\u001d",
         "S,\u0011XWg]%VPP|\u0010$\u001b\u0011u@Q\n\rb{A\u0007\u0000SAJCw\u007fxY\u007fKJ.pBt}\u0006+EQMDx\u0019Z}Y^f=GrmmV\u0002w]KAF!hFL{\u000f\u0010wlMCz~Fw\rGW\fZ~_iU\u0005JLzM_xy\u0003N~K\u001chMVZD(gDd",
         void.class,
         "QP\r#,\u001b_YJ++\u0000\u0012X\u0007j!M^ro/\u00062KzG&\f\u0017XoH\u001bw\u0012\u000boz!q.isJ\u000b5?Y\u0007\u0017\u0000\u001d\u0000DQ[\u00014\u001cfFf8.1j@e')2uQu\u001e\u001f$_LR \u0012\u0002\u000fmD\u0018\u00003\n\u0001F\b& Xwjw-GHxb:/>O][\u00187",
         "=\u0001/rLU3\bhzKN~\t%;mC\u0006#g,Kw\t1whLO\b\u0001tODW1\u00005GaQ1Rd+lu)\fl/UN\u0011\u0001Ol\u0011T#2cjqh%\\KNT\\\u0014%HL\u0015s(\u0000{xc[(+8UbvhTJn|\b \u000bXSt\u000b*)jz]\t61BIg",
         "\b?o2MR\u00066(:JIK7e{qZ\fh\u0011\tCk2?\fhm\u0005 o9.uTQm)*QI\u001dn\u000e\tn\u007f\u0012\"r,fv\u00034\b\u0018wo\f*\u0002max\f\u000e\u00191t|\u001f\t77}NT\u00029)UWV-\u0019\u001dQG \fr>G\f\u001f\u00117)mD\u0013.v\u0016\u0017^,\u000b\u00144\u0011",
         "\u000f\u0003N\u001f$\u0010\u0006\rMVg\u001d\u0000\rYTz\u001bB\u0018FI=\n\u001e\tP\u001f\u000e\u000f\u00198FI=\n\u001e\tuX,\b",
         "\u000e\u000b$&1v\u000e\u000b3z=y\u0014@3d=l\u00131a8j/",
         "\u00005$0PK\u000053l\\D\u001a~3r\\Q\u001d\u000fa.\t\u0016",
         "lU?ED:lU(\u0019H5v\u001e(\u0007H qoxZ\u0019",
         "\u0000L\u0004avc^Q^&FyY@j3\"eR<\rj>j\u0003\u0000Mj?d?",
         "\u001eVUm|\u007fV[Fm\u0011*\u0002\u0014q\u0007}\u000bqwT>+\u007fluR\u0011Z\u0016_ZH\u0014+\f|AT\u001bN\u000fa\u0007|>mvi\u0005L1^,\u0017\u0005f\u001e,\u0017\\B_mWw\u0014\\T-* kHu\u0007l~wy\u007f7h?\u0015\u0001r6r6Wzo\u001eI-a@d\u001b,\reW}(z\u000beDbU(0\u0014\u0004A)p$\u0013Y-d(\u007fNI@1!sO8",
         "DzQU\tyQ-\\Zbb\u0002ovU:bV\u001f\u0002z#:i\u0006pPZUs\u000fum\u0006HH\u000fwN=aK\u0003`p\u0006WJ?Qn,N\u0015\u0005RZ-Va\u0005E`\u001cKw\u001apa\u0013ul\u0007gV2K\u0017|\f\t0\\H\nEaSYC>]o dBsZU::H.qP\u000fIN,~0\b6\u0011 ^\u0001]>P3<",
         "A\u001fu?f\rTHx0\r\bFZ_$`\tQGt7\r\u0018\u0012M!j7\u0013JZ`Z<J\u001bFi7iC\u0017G\u0018",
         "\tw\u0000m\u0003+X!\u0017\n\u0007s\u0018\r\u001bv\u001dI\u0003\t\u001em\u000fid~Jr\u0014)X>Js\u001a\u0015]8@6\ni\u0005,Gkf",
         "v~V|w\r~dTw\u0015\u0005p\u007fM+y7!=\u0014}\u0015\\cb\u001d/-\t\u007f`SLy\u000epb\u0016<j\u0000-o-",
         "y\u001585\ta,\t:{j<(\u00179b\u0006\u000e{Sg8WYx\u0012e5\u0011i([2yjd<Wi~Z4u\u0000%\u0005V'$[:=\u0003;&\u0015Y",
         "\u0018XCi;M\rWKwES\u0019UBb)aM\u0014\u001f<EZ\u0005HN{>O\n@P\u0005",
         "\u000e\u0003\u001a*5{B\u001b\u0019<\n!\u0013P\u0007rg\u0006f\u000e=|V&^\u0002PrEt\u007f1\u001855\u0014T6/\"U/\u007f8\u0001.T\u001eT\u0004\\\u0001t&\u000581*l~\u0003\u0017-3W\u0003\u0006\u00051,;5Y\u0012\u000b#W\u0014UF;\u0000p~a3\u0000v0}g\u001c\u000e}:\u001fn\fP\u0003e\u0001|F\u0018\u00177\bc\u0010 M3tG\u000e]qstF\u0000at:<M@]4:=C|X20xS\u0000\u0000&7%?",
         "Q\u001fhVl4\t\u001bg\f\u000f\u0016+\u0003Ran/\u0000\u0018>j2}\u0011;\\t0\u001d6\u001cgKj|R;dB~|6;9PF\u001f\u001e%S\rp\u001d&6j[r -Ei\fA)!\u001cLJC>6\u0014^lW?0+2zK!/DaJ}*S8dm_\u0002\u0001BRkO/%<s\tO4\u000f7C00)\u000f\u0006{Ahx\u001dF\u0003\t?<\u001dG?I?=\u0013{",
         "\u0015}\u0019\u0005!\u0006\u0017sF\u001f\u0011\u0013B>f\u001b|\u0011IB\u0010Qi\u000e\u0013~PQh\u0000/",
         "{xn<K:hv31p/zjc:\u001c\u001d(/=`AJ|/hd@pww\u007f%p",
         "F`Qg\f\u0007\u001ed^=o\u0011\u0003ag|01\u00058bK3.;m]L\u0001+)yTx3;$X[]\u001d.\u0011C`Y,/AK_0\u0003\u00145nC_\r\u0017Gc\u0001@0(@C\u0005K2\u0014\u001c<QG\u0001'#h\u0006YR\f2zDsVK6o~L\u000b8\u0002yes\u0003\u001d9_tL\u0015\r\u0003`H\u0001SH\u001btQg\u0012F\u0007u:0VG\u0018uWe_K\u0019\u0004",
         "^pG-+\u0017\u0015tX8F\u0001\ts;l9@XcG4-G\u0005\u000f\u0002*|F\bsZ>{\u001bd6Doz\u0016\u0018nPh'z]p\u0001i*\u0006\u0005d\u00064F@\u001bsC8+\u000b\u001flVU",
         "7XK\u0018R.\"WC\u0006,06UJ\u0013@\u0002b\u0014\u0011M,>&R\u001a\u0016A6<P\u0011t",
         "_s\u0013\u0000l6]}L\u001a\\#\b0i\u0000!!eu\u0013\u001c.pY5\u0013\u001d L",
         ":*TM\u001eA8$\u000bW.Tmi>DB;9%\u001c[\u0012\u0007y%\u001dU.",
         "l+0\u000b\u001fk38+Nsz:&\f\\\u0017h:Zn\n\u0010e<</\u0004\fdW"
      };
      i = var27;
      String[] var28 = new String[39];
      var28[1] = "java/lang/Integer";
      var28[2] = "java/lang/Float";
      var28[10] = "java/lang/Long";
      var28[13] = "java/lang/Void";
      j = var28;
      short var10000 = 18669;
      String var22 = "textures/shine.png";
      String var21 = "mio-mount";
      m$$5pjBiLbcw0ujGubbk3ErJ7nqqZd4uCCtrIAFeYfTKk8Xvs75xVbkBRnHs28t9JYV8mJWCw9fZdWf0jxVZhZZKaX4Y9BHKeeCz = Identifier.of(var21, var22);
   }
}
