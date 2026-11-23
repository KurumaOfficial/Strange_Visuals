package me.mioclient;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class MioType1112 extends MioType0137 {
   private static int protectionSeed = -665168;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   @Override
   protected boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, PlayerEntity var2, MioType0717 var3
   ) {
      int var5 = ((int)(d(6579, 4721921725342149694L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
         | (int)(d(22673, 5532262958838820126L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
      PlayerEntity var4 = var2;
      Box var10000 = MioType0725.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr((LivingEntity)var4, var5);
      int var7 = (~((57612 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (9142 ^ protectionSeed >>> 16 & 65535) & 65535;
      MioType0717 var6 = var3;
      Box var10001 = var6.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var7);
      BlockPos var9 = var1;
      Box var8 = var10001;
      Box var11 = var8.offset(var9);
      Box var10 = var10000;
      return var10.intersects(var11);
   }

   private static long d(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30093) & 32767;
      if (j[var3] == null) {
         j[var3] = i[var3] ^ var1;
      }

      return j[var3];
   }

   private static void b() {
      m[0] = "e[lAv[kR+Iq@&Sf\bO\u0004e{,u-Zzx6\u0018.q0F\u000eH.~F{0mTZFi+\u001dZDq\u000fpj*mFL.^vbqIzEu\u0004Ls\u0013\u0018Ggr\f\u0004Am\u0004MW\u0017f.`GJ-Y-l^Z(ej\u0006{D;tSSpw7eiY]\u0007\u0015zR";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = "frCUF\u0015frT\tJ\u001a|9T\u0017J\u000f{H\u0005H\u0013";
      m[3] = "\u0012fTY\u001fQ\u0012fC\u0005\u0013^\b-C\u001b\u0013K\u000f\\\u0012DA\u0000";
      m[4] = " 'W'Y5..\u0010/^.c/]n`\u001ez\u0000(\u001c\u007f(\u0002*H'E3\u000b:\u0013{V\u000b%\u000fH>E#%r\u001b\u0004c\"\u001cu\u00009H\u000e4\u000e*&|h\u0017*J\u001b|)9\u000b2\u0000]#\u000b#<\u0004h(=;J\u0012Q\u001e\n!)\fz\u001c5 L\u0012Z\r\u0014s,+[>.\u0015+\u0019r\u0014>u\u001f\u0007^";
      m[5] = "\u001bGCm\u0013J\u001bGT1\u001fE\u0001\fT/\u001fP\u0006}\u0006pN\u001a";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "K7\u0019\u001a:}E>^\u0012=f\b?\u0013S\u0016QQ\u0017R\u001b\u0018$i?rD?UI6f\u0011\u001d*\u0010\u0015S\u001c*CTe@\u0003f|D!_!\u001aWh4Q0\u0011]deB\u001d\u0011]~\u0016P\u001d2AU3c0\u0012Ec%^O\u001e[w0\\6\u0019%\u00145_!eKR\u0002}\u001b4t\u0012\u0007\u0000:\u001fwrkr:\u0012";
      m[8] = long.class;
      n[8] = "java/lang/Long";
      m[9] = "zq\\W<Yq~M\u0018]WzuIB";
      m[10] = "\u001c/Ej6)Cj\u0014\u00153;Tx\u0010%\u001d{\u001aUtjfn\u0019.Vq'}9vM\u007f6O\nQ\u0010)\b^\"&S[2G\u001b.er\r/\b&K):N3*\u0010R(e\b~\u0017M\u0006'>gC%km\u001bI\u0015)\u0019z2lazihGiEv\u001ah\u001fhVI0o\u0017Fid6h8\\,,mn\u001dvL(,f\b\u0017\u0015mht@iAqoix";
      m[11] = "f\u0003/\f!g2\u001f(\u0011\u0019|2\u0007q\buNnJ/o#\u007f5BoSiv \u0017\u0011Va'<Co\u0002} !{";
      m[12] = "\u007f{\\K_U+g[VgN+\u007f\u0002O\u000b|w2^(^Sx`ZV\nO\u007f}b\u0014\u0003E6j\u0004F\fO!\u0003";
      m[13] = "?_r,7]g_v!\f^)\u0001B TRHcR\u00113_kIH+NViT#.I}Cqb6NU@Nq\u0011i\u0006`nti3\u0004Ak^oV\nJ\u001cW\tV}X\u0010b=U\u0002Fpm?@\u0007_QP\u000f@Jeul\u00105Q_r+\u001bO@NK,/eKeNy\"krCOhP7DlVn(n\nfA\u0012i7B`LrmvJu-+(2X=S\u007f45E\u0005";
      m[14] = "-\u0010\n\u000eYYo\u0006\u0016\t4jT\u0006?:US\u007f\u001dS1\t\u0001n>1/\u000baI\u0019\n\u0010Q\u0000->\t\u0019E\u0000I>T\u000b}ca >VKaY3\u0007\u0000I\\R@\u0004WzU^\u0019!\u0011xBI\u001137lCO._!p]PA\f\u0011FV,=\t6d~~G?0tSZ9\u001eRtHp2.k\tC|\u0000\n\u0016I\u0007u\fnR\u000fAu\u001f\u000eVNI`~";
   }

   static {
      long[] var18 = new long[]{
         3666704327897857111L,
         -6669671443775294602L,
         -496567775213008553L,
         6126790139201249591L,
         4069283025563867863L,
         -5531946327373808176L,
         -5659599634623419254L
      };
      e = var18;
      Integer[] var19 = new Integer[7];
      f = var19;
      long[] var20 = new long[]{4721921725342031973L, 1953173408212003674L, -5532262958838819210L};
      i = var20;
      Long[] var21 = new Long[3];
      j = var21;
      Object[] var22 = new Object[]{
         "e[lAv[kR+Iq@&Sf\bO\u0004e{,u-Zzx6\u0018.q0F\u000eH.~F{0mTZFi+\u001dZDq\u000fpj*mFL.^vbqIzEu\u0004Ls\u0013\u0018Ggr\f\u0004Am\u0004MW\u0017f.`GJ-Y-l^Z(ej\u0006{D;tSSpw7eiY]\u0007\u0015zR",
         int.class,
         "frCUF\u0015frT\tJ\u001a|9T\u0017J\u000f{H\u0005H\u0013",
         "\u0012fTY\u001fQ\u0012fC\u0005\u0013^\b-C\u001b\u0013K\u000f\\\u0012DA\u0000",
         " 'W'Y5..\u0010/^.c/]n`\u001ez\u0000(\u001c\u007f(\u0002*H'E3\u000b:\u0013{V\u000b%\u000fH>E#%r\u001b\u0004c\"\u001cu\u00009H\u000e4\u000e*&|h\u0017*J\u001b|)9\u000b2\u0000]#\u000b#<\u0004h(=;J\u0012Q\u001e\n!)\fz\u001c5 L\u0012Z\r\u0014s,+[>.\u0015+\u0019r\u0014>u\u001f\u0007^",
         "\u001bGCm\u0013J\u001bGT1\u001fE\u0001\fT/\u001fP\u0006}\u0006pN\u001a",
         boolean.class,
         "K7\u0019\u001a:}E>^\u0012=f\b?\u0013S\u0016QQ\u0017R\u001b\u0018$i?rD?UI6f\u0011\u001d*\u0010\u0015S\u001c*CTe@\u0003f|D!_!\u001aWh4Q0\u0011]deB\u001d\u0011]~\u0016P\u001d2AU3c0\u0012Ec%^O\u001e[w0\\6\u0019%\u00145_!eKR\u0002}\u001b4t\u0012\u0007\u0000:\u001fwrkr:\u0012",
         long.class,
         "zq\\W<Yq~M\u0018]WzuIB",
         "\u001c/Ej6)Cj\u0014\u00153;Tx\u0010%\u001d{\u001aUtjfn\u0019.Vq'}9vM\u007f6O\nQ\u0010)\b^\"&S[2G\u001b.er\r/\b&K):N3*\u0010R(e\b~\u0017M\u0006'>gC%km\u001bI\u0015)\u0019z2lazihGiEv\u001ah\u001fhVI0o\u0017Fid6h8\\,,mn\u001dvL(,f\b\u0017\u0015mht@iAqoix",
         "f\u0003/\f!g2\u001f(\u0011\u0019|2\u0007q\buNnJ/o#\u007f5BoSiv \u0017\u0011Va'<Co\u0002} !{",
         "\u007f{\\K_U+g[VgN+\u007f\u0002O\u000b|w2^(^Sx`ZV\nO\u007f}b\u0014\u0003E6j\u0004F\fO!\u0003",
         "?_r,7]g_v!\f^)\u0001B TRHcR\u00113_kIH+NViT#.I}Cqb6NU@Nq\u0011i\u0006`nti3\u0004Ak^oV\nJ\u001cW\tV}X\u0010b=U\u0002Fpm?@\u0007_QP\u000f@Jeul\u00105Q_r+\u001bO@NK,/eKeNy\"krCOhP7DlVn(n\nfA\u0012i7B`LrmvJu-+(2X=S\u007f45E\u0005",
         "-\u0010\n\u000eYYo\u0006\u0016\t4jT\u0006?:US\u007f\u001dS1\t\u0001n>1/\u000baI\u0019\n\u0010Q\u0000->\t\u0019E\u0000I>T\u000b}ca >VKaY3\u0007\u0000I\\R@\u0004WzU^\u0019!\u0011xBI\u001137lCO._!p]PA\f\u0011FV,=\t6d~~G?0tSZ9\u001eRtHp2.k\tC|\u0000\n\u0016I\u0007u\fnR\u000fAu\u001f\u000eVNI`~"
      };
      m = var22;
      String[] var23 = new String[15];
      var23[1] = "java/lang/Integer";
      var23[6] = "java/lang/Boolean";
      var23[8] = "java/lang/Long";
      n = var23;
      long var16 = d(11219, 2150842861467262559L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
