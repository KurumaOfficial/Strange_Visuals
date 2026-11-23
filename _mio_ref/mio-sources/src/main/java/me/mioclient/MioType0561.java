package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.crash.CrashException;

public class MioType0561 extends MioType1579 {
   private final MioType0557 m$$Aj1dsyKWRGWr0YrJt49jIaPfIwPcAnYotj7f0lcKr7Z7PVHAIeTcIIAH50ZR0hs86WKhI3i9IBQWNtPrvWBOyIWlPMLqpAVub = new MioType0557();
   private static int protectionSeed = -334823;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] k;
   private static final String[] l;

   public MioType0561(String var1, Keybind var2) {
      super(var1, MioEnum1688.DOUBLE_TAP, var2);
   }

   @Override
   public void run() {
      MioType0557 var10000 = this.m$$Aj1dsyKWRGWr0YrJt49jIaPfIwPcAnYotj7f0lcKr7Z7PVHAIeTcIIAH50ZR0hs86WKhI3i9IBQWNtPrvWBOyIWlPMLqpAVub;
      long var10001 = c(18307, 1581716367971218064L);
      int var6 = ((int)(c(17259, 5224764870691747450L) - (protectionSeed & 65535)) & 65535) << 16
         | (int)((protectionSeed >>> 16 & 65535) - c(22591, 1236921572982910253L)) & 65535;
      long var4 = var10001;
      MioType0557 var3 = var10000;
      if (var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var6)) {
         int var8 = (~((37108 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (5578 ^ protectionSeed >>> 16 & 65535) & 65535;
         MioType0557 var7 = this.m$$Aj1dsyKWRGWr0YrJt49jIaPfIwPcAnYotj7f0lcKr7Z7PVHAIeTcIIAH50ZR0hs86WKhI3i9IBQWNtPrvWBOyIWlPMLqpAVub;
         var7.reset(var8);
      } else {
         List var9 = this.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ;
         Iterator var1 = var9.iterator();

         while (true) {
            Iterator var10 = var1;
            if (!var10.hasNext()) {
               MioType0557 var15 = this.m$$Aj1dsyKWRGWr0YrJt49jIaPfIwPcAnYotj7f0lcKr7Z7PVHAIeTcIIAH50ZR0hs86WKhI3i9IBQWNtPrvWBOyIWlPMLqpAVub;
               var15.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
               return;
            }

            Iterator var11 = var1;
            String var2 = (String)var11.next();
            int var14 = ((1415065422 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (1415065422 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8;
            String var13 = var2;
            MioType0561 var12 = this;
            var12.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var13, var14);
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 13587) & 32767;
      if (h[var3] == null) {
         h[var3] = g[var3] ^ var1;
      }

      return h[var3];
   }

   private static void e() {
      k[0] = "X\u0007&~Y\bF\u000f<1>\tW\u00141k\u0018\u000f";
      k[1] = "\u001dO&\u0010\u0006)\u0016@7_g'\u001dK3\u0005";
      k[2] = "\b4EL{S\u0006=\u0002D|HK<O\u0005Xd(\u00169eFq\u0004\u0018\u000fv&K\u0013\u0005\u001e{HOQ\u0000\u000ev*m16!VYI\u0007!\u001c\u0010JJ\u0006\"\u001cx \u007f\rc-gd}\u0003),`aZ$&]\u0017P~<\u0018\u001fS!\u0004\u0011\u001b2Hsu.\u0004>ePs!\b*OGV/5\u001ct$\u007f!cYQ\\";
      k[3] = void.class;
      l[3] = "java/lang/Void";
      k[4] = "R\\Nqy \\U\ty~;\u0011TD8d!\n\n-J|}sjV]U%\u000bc\u0018It<\bW!d\\*|\n(\u007fj&O\b1E#\u0004hV8yZ\u001d\u0007sQD]\u0004wz\rRx*\nM\bz%,Vc\u0010R&}gu&WDvGa\u0011IT\u0002SM\u0016U|9Th&Z_7w`/Ua";
      k[5] = "'k`_0C,dq\u0010M[?cxY";
      k[6] = int.class;
      l[6] = "java/lang/Integer";
      k[7] = boolean.class;
      l[7] = "java/lang/Boolean";
      k[8] = "wDuh\"PiLo'@LnQ";
      k[9] = long.class;
      l[9] = "java/lang/Long";
      k[10] = "5'6g}L;.qozWv/<.Q`/\u0007}f_\u0015\u0017/]9xd7&IlZ\u001bn\u0005|amr*uo~!M:1p\\]f\u0016$~MVl\u001aum`Vl\u0000\u0006\u007f`up+#LMUt\u001d5q2Yj\t sK^\u0014j%p\\\"z,\u0012RfsEl\u0017/GXF\f{]GU";
      k[11] = "0|r=\t\u0017<grF\u0011\u0017\"Qg6\r~ehp%\u0018Basc!q";
      k[12] = "G\u0004:n\u0002zK\u001f:\u0015\u001c~^\u0013B,\u0011rK\u001d|\u007f\u001d+Ro";
      k[13] = "\u001dTN2*{_Z\u001f>QbI^\u001d%Q$F\u001aK<>vVL\u0013YktZ\u001d\u000e(!sXYp";
      k[14] = "/kWQQvme\u0006]*p:6\u000f\u0005GWOh5\u000bvwwdX\u0005e%VW\u0010B\u0015E}P'Uu~V^\tYtO}bTvTw,^9]L/*q%DwR/c9[\u001bdpt\u0003TwE| 3wP/HU\b\u0001\u0010,Nz\u0006\n\u001aNGjXtEPU \u0010`\u0017YJv(:\u0010yh\"\u0017KZ~jfi";
      k[15] = "Qk$kQ\u000fR*\"h8\tG8'GCW6I/Iq\u001e k3e\b)\nk\u0012WB'\u0014J2c\\\u000bZY\f^B)\f*\u007f8y\t6s,@\u000373I3c\u0007=\u000fi.uw\u0014V$\n=G%\u0017o4Gs#WO6xv\u0014\u0005~+ev./W\u0002[Z\"Zh\u00167[\u001e:N~\u0007\u0003\u001c\u0010n6>\u0006\u0001\u0015kN;ZSPq!iJ\u0005\b\u0014tkFT\u0015e>lD\u0010k";
      k[16] = "]_\u0004;39\u0005[U4\\2\u001cLF  4\u001a!U\"$(\u0018HY9$S";
      k[17] = "n\f\u001f}X\u000b,\u0002Nq#\r{QHVXS\n @Xj\u001a\u001c\u0002\\t\u0013-6\u0002}FY#(#]rG\u000ff0cOY-0C\u0010)b\r\n\u001aCQ\u00183\u000f \\r\u001c93\u0000Adl\u0010jMe,\\!+\u0006[Vh'k&Yim\u00109\u0017Dtm*\u0013>mJA&f\u0001y&@\u001a\u0006'\u0011\u0016\u001d\u0017k\u001f_tM\t7\u001e!*AWl\u0018NxQ\u00014}\u001diY\u000b>A\u0019rJ\u000fW";
      k[18] = "\b0|\u001a\t\u0012M5&\u0016s~s$\u0017.\u0012GX?{%N\u0015I\u001c\u0019;Lun;\"\u0004\u0016\u0014\n\u001c!\r\u0002\u0014n\u001c|\u001f:wF\u0002\u0016B\fu~\u0011/\u0014\u000eHub,C=Ay;\t\u0005?Vn3\u001b#+Wh\fw57Iwc$\u0005\u0001B\u000b\u001f!\"#jYe\u0017$3G}\u001b6F3\\W\u0010\u0006\u007fMS\u000b>8\u001d\u001dMW?FC\u0011\u0013\f9)\u0011\u0001ET\\";
   }

   static {
      long[] var18 = new long[]{
         -4597859664191684645L,
         1745615954574119923L,
         -2547228347405126882L,
         -4956409916719175535L,
         -5803876423480351375L,
         1223428893995532779L,
         2133669359581299115L,
         -6778854259254626778L,
         -797558577640558879L,
         8984562403256503978L,
         7764559166595477851L,
         -2653801099888518755L,
         -7136822504180503143L,
         1655577395313272579L,
         -5515656358325304495L,
         4499946511372672590L
      };
      e = var18;
      Integer[] var19 = new Integer[16];
      f = var19;
      long[] var20 = new long[]{1581716367971218364L, 1236921572982894073L, 5224764870691667253L, 7102050275661651130L};
      g = var20;
      Long[] var21 = new Long[4];
      h = var21;
      Object[] var22 = new Object[]{
         "X\u0007&~Y\bF\u000f<1>\tW\u00141k\u0018\u000f",
         "\u001dO&\u0010\u0006)\u0016@7_g'\u001dK3\u0005",
         "\b4EL{S\u0006=\u0002D|HK<O\u0005Xd(\u00169eFq\u0004\u0018\u000fv&K\u0013\u0005\u001e{HOQ\u0000\u000ev*m16!VYI\u0007!\u001c\u0010JJ\u0006\"\u001cx \u007f\rc-gd}\u0003),`aZ$&]\u0017P~<\u0018\u001fS!\u0004\u0011\u001b2Hsu.\u0004>ePs!\b*OGV/5\u001ct$\u007f!cYQ\\",
         void.class,
         "R\\Nqy \\U\ty~;\u0011TD8d!\n\n-J|}sjV]U%\u000bc\u0018It<\bW!d\\*|\n(\u007fj&O\b1E#\u0004hV8yZ\u001d\u0007sQD]\u0004wz\rRx*\nM\bz%,Vc\u0010R&}gu&WDvGa\u0011IT\u0002SM\u0016U|9Th&Z_7w`/Ua",
         "'k`_0C,dq\u0010M[?cxY",
         int.class,
         boolean.class,
         "wDuh\"PiLo'@LnQ",
         long.class,
         "5'6g}L;.qozWv/<.Q`/\u0007}f_\u0015\u0017/]9xd7&IlZ\u001bn\u0005|amr*uo~!M:1p\\]f\u0016$~MVl\u001aum`Vl\u0000\u0006\u007f`up+#LMUt\u001d5q2Yj\t sK^\u0014j%p\\\"z,\u0012RfsEl\u0017/GXF\f{]GU",
         "0|r=\t\u0017<grF\u0011\u0017\"Qg6\r~ehp%\u0018Basc!q",
         "G\u0004:n\u0002zK\u001f:\u0015\u001c~^\u0013B,\u0011rK\u001d|\u007f\u001d+Ro",
         "\u001dTN2*{_Z\u001f>QbI^\u001d%Q$F\u001aK<>vVL\u0013YktZ\u001d\u000e(!sXYp",
         "/kWQQvme\u0006]*p:6\u000f\u0005GWOh5\u000bvwwdX\u0005e%VW\u0010B\u0015E}P'Uu~V^\tYtO}bTvTw,^9]L/*q%DwR/c9[\u001bdpt\u0003TwE| 3wP/HU\b\u0001\u0010,Nz\u0006\n\u001aNGjXtEPU \u0010`\u0017YJv(:\u0010yh\"\u0017KZ~jfi",
         "Qk$kQ\u000fR*\"h8\tG8'GCW6I/Iq\u001e k3e\b)\nk\u0012WB'\u0014J2c\\\u000bZY\f^B)\f*\u007f8y\t6s,@\u000373I3c\u0007=\u000fi.uw\u0014V$\n=G%\u0017o4Gs#WO6xv\u0014\u0005~+ev./W\u0002[Z\"Zh\u00167[\u001e:N~\u0007\u0003\u001c\u0010n6>\u0006\u0001\u0015kN;ZSPq!iJ\u0005\b\u0014tkFT\u0015e>lD\u0010k",
         "]_\u0004;39\u0005[U4\\2\u001cLF  4\u001a!U\"$(\u0018HY9$S",
         "n\f\u001f}X\u000b,\u0002Nq#\r{QHVXS\n @Xj\u001a\u001c\u0002\\t\u0013-6\u0002}FY#(#]rG\u000ff0cOY-0C\u0010)b\r\n\u001aCQ\u00183\u000f \\r\u001c93\u0000Adl\u0010jMe,\\!+\u0006[Vh'k&Yim\u00109\u0017Dtm*\u0013>mJA&f\u0001y&@\u001a\u0006'\u0011\u0016\u001d\u0017k\u001f_tM\t7\u001e!*AWl\u0018NxQ\u00014}\u001diY\u000b>A\u0019rJ\u000fW",
         "\b0|\u001a\t\u0012M5&\u0016s~s$\u0017.\u0012GX?{%N\u0015I\u001c\u0019;Lun;\"\u0004\u0016\u0014\n\u001c!\r\u0002\u0014n\u001c|\u001f:wF\u0002\u0016B\fu~\u0011/\u0014\u000eHub,C=Ay;\t\u0005?Vn3\u001b#+Wh\fw57Iwc$\u0005\u0001B\u000b\u001f!\"#jYe\u0017$3G}\u001b6F3\\W\u0010\u0006\u007fMS\u000b>8\u001d\u001dMW?FC\u0011\u0013\f9)\u0011\u0001ET\\"
      };
      k = var22;
      String[] var23 = new String[19];
      var23[3] = "java/lang/Void";
      var23[6] = "java/lang/Integer";
      var23[7] = "java/lang/Boolean";
      var23[9] = "java/lang/Long";
      l = var23;
      long var16 = c(1112, 6102392927528399176L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
