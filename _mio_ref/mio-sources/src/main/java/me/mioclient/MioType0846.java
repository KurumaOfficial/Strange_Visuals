package me.mioclient;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class MioType0846 implements MioContract1180 {
   private static int protectionSeed = 1244;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   @Override
   public MioType0426 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      AntiPhaseModule var1, PlayerEntity var2
   ) {
      int var6 = -1795637347 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed;
      PlayerEntity var5 = var2;
      BlockPos var3 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((LivingEntity)var5, var6);
      int var7 = ((int)(c(19198, 6393656878174710054L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
         | (int)(c(17532, 5102658689198073765L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
      boolean var9 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var7);
      BlockPos var8 = var3;
      Direction var4 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8, var9);
      if (var4 != null) {
         BlockPos var10 = var3;
         if (MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var10)) {
            Direction var12 = var4;
            BlockPos var11 = var3;
            BlockPos var10002 = var11.offset(var12);
            Direction var13 = var4;
            Direction var10003 = var13.getOpposite();
            Direction var16 = var4;
            BlockPos var15 = var3;
            MioType0846 var14 = this;
            return new MioType0426(
               var10002, var10003, var14.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var15, var16)
            );
         }
      }

      return null;
   }

   protected Box m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(BlockPos var1, Direction var2) {
      return new Box(var1);
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 25561) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void a() {
      i[0] = "\u0005y\u000e\u0000\u007f\u0000\u000bpI\bx\u001bFq\u0004IS,\u001fYE\u0001]Y'qe^z(\u0007xq\u000bXW^[D\u0006o>\u001a+W\u0019#\u0001\noH;_*&zF*T *+U\u0007T 0XG\u0007w<\u001b}t*W8-kIU[&9~K,\\XZ{H; 6\u001cLj\u0001q\t\\I\u0017 Z\n<%e W";
      i[1] = long.class;
      j[1] = "java/lang/Long";
      i[2] = int.class;
      j[2] = "java/lang/Integer";
      i[3] = "8\u000b\u0005+\u000bB8\u000b\u0012w\u0007M\"@\u0012i\u0007X%1C6S\u001b";
      i[4] = "'CG0R\u001c'CPl^\u0013=\bPr^\u0006:y\u0001-\fM";
      i[5] = "HS\ty)}FZNq.f\u000b[\u00030+yb\u0005\u0016a\n}\u0017Y\u0015g\t~A\u007fIx.thYjA\bF\u001dZl\\xTRWv_,Q\u001dFo\"\u000b~_\u007fmW\u0002yhpT-\u0014cPEir\u0006{C\u0000N~\u0017H\u0013@Jb7|]_fy1|\u007fGI\\\u0013\\G\u0002Vm3Ew^FG\u0007";
      i[6] = boolean.class;
      j[6] = "java/lang/Boolean";
      i[7] = "xD%9^|vMb1Yg;L/pcw\u007fur\u0010~D#ta\u0018T*@IQ=prLbL&uw^[n6\u000f+#P=1pWXxe\u0012]p#NA;@U'\u0018~duIFCbe@rAu=?UAoJX\u001d\u0000+a\u0010X\u0007ba\"Db\"\u0005^#Br%qp_io\u0018S";
      i[8] = "Qrs@ldQrd\u001c`kK9d\u0002`~LH5]9";
      i[9] = "k\u000e<,\rDe\u0007{$\n_(\u00066e\u000b\\~\u001c*qVqm#a/![~\u0007d9PYrSq\u0002*d|*W\b\u0010ne\u0007t8\u001dID\tJv\r\u001ae\u0004}+\u0007Ew[\u007f\u0004&\u001a4\u0006S- E7\u0000Tu/JV\u0005g2\u0016\\I#P\u0003\u000fag>\"5Vc7R`$\u001e|~\u0011y\r\u0017";
      i[10] = "ed9{\u0011|km~s\u0016g&l32;_\\Gf\"@DjK\u007fcKp@QUF UyGn$\nE?qp]2\"nToA6\u007fq0zz,FYBPZ\u0014JRy#u\u000b#nxn@\u001cX^WceKTqtQ\\1d~e|F/`FKsr\u000bZD`c% \u007fmTo&I";
      i[11] = "&~$>\u0003C&~3b\u000fL<53|\u000fY;Da#^\u0013";
      i[12] = "=e*\u0019sX6j;V\u0012V=a?\f";
      i[13] = "zF\u000b6/3{\u0003\u001b&\u00125-\u0005\n=~\u0007yASg)PzF\u000b6/3{\u0003\u001b&\u0012";
      i[14] = "t]T)$k8BM-Zqf\u001cT\t\u001fjwUomeV\n}An0P&azn\u0015O\u0010Y\u00167bi*zBk>E\f\nC3#t\u0013Po8ax\t\bb\u00176y:zt\u001f9D\u001bT\u001d\u0005\u0017e:~A$\u0001M\u0005y|\u0011\u0017u\u0016h\u001d4\u0001rp@O30Pq[}&+J4pBTcv3\nA;bevR&h<.2\b\u001f>jn50";
      i[15] = ";\u001dbv\u0013\u0016~\u0000;xs\u0014)CkV\bJX2cX:\u0003N\u0010\u007ftC4d\u0010^F\t:z1~r\u0017\u00164\"@O\t4bQ3)2\u0014X\b`QH*]2\u007frL a\u0012bd<\t8_F,\f8y\u0014xV8>94zi=\tk\u0005gt=3A,NJ\u0011?4\u0013Z&\u0010\u0003T52\u0016L\u0017\u007fWx{\b\u001d>\n\u0002/\u0011\b?\bm.\u0002Mgo9\u007f\u0018\u001d}Qnk\u001eA\u0005";
      i[16] = "L|U`~:\u001bhS<\u0006a\u001ai^kjSN-\u0006==\u0004M*_`;gLoOp\u0006?\u001e~Rt8h\nx\u000e\f";
      i[17] = "s\u0012aQ5P>B \u000f\f[c\u0005'KmZ#n?]N@\ne\u001aMhN#c\u001a^Uy\u001d\u0019c`F|6{\u0014Z``7h9\u00002b\u0003b9Nw~2w\u0012~B\u000f\u0015M\u0000u@euw\u0015nnL\u0017J\u0005SA\u00037I\u001a\f^Y3k0\t@e1m\u0010aLt\tT\u001f`fQ-C707W$E&\u000e`C\"\u0019^\fj\u00047\u0011gZ<D0)";
      i[18] = "\u0010\u0016A\u0013E3CJ^Ex7\u0001\u0003bJ30hrqu\u0018\u000fNrRT\u0003\u0015\u0013s\u000bn\u001b7LuKI? \u0014qbfH\u001cmQfN\u001b8l\u007f`HG;`kWa7o`\u0015\u0000F\u001e\u001bI^]Q\u001d\u001cbh\u0003\u001a\u0013\fIHJ\u0013D\u0002DT\u007f\u0012)\u0013apim'\"r\u0012bnB\u0015pN\u000b*C;FCC\u0014\u0014/@\u001f;\u0010G3A\u0012X\u0011\u0002#Q/\u0006N\u00072\u0013\u0016\u0001\u0010\u0014(-";
      i[19] = "Y]\u0011/k\u0004\nE\u0011\u0011_~\u001erxpfU\u0005\u001es,4D&|m.Tc\u0001GRt5\u0007&D[`5c&\u0019IXVK8s\u0014nTs+JBlixXI\u0015_`t\u0001lS]wc\t~uIve6\u0012cUhzYAScc\u0006%DtAKT_rrQfp!S\u0010Q}Z*c)(gP\u0006FJk7PX#\u0010st\u0000\u0001L\u0011`1Xf";
      i[20] = "\u0010&\u001e\u0000ft\\9\u0007\u0004\u0018n\u0002g\u0016\f\u007fwb\u0013)\u000fZST\u0016*#\"6w\u0011\u0013\u0014Fzw'\u0013<GdD'0?f7B\u0001\r4R[U+W,``A\u0005\u0003\u0019dul+\t\u0004%qh7QFe1R\u0013V\"`FV0V2\\pD7\t\u0010vAj\"1G]Z\u0013t\u0001\u0006ue_\u0006>}#bE'\u0014CtvC{lA~1VsU\u0017(qQKVByg\u0013(W\u0007iw.";
   }

   static {
      long[] var18 = new long[]{
         3211559158768590441L, -271970469661573624L, -2868852019271323926L, 7036724635471806544L, 6593519951697667680L, 6059040037930792029L
      };
      a = var18;
      Integer[] var19 = new Integer[6];
      b = var19;
      long[] var20 = new long[]{-5102658689198076089L, 6393656878174569399L, 6893831703112715979L};
      e = var20;
      Long[] var21 = new Long[3];
      f = var21;
      Object[] var22 = new Object[]{
         "\u0005y\u000e\u0000\u007f\u0000\u000bpI\bx\u001bFq\u0004IS,\u001fYE\u0001]Y'qe^z(\u0007xq\u000bXW^[D\u0006o>\u001a+W\u0019#\u0001\noH;_*&zF*T *+U\u0007T 0XG\u0007w<\u001b}t*W8-kIU[&9~K,\\XZ{H; 6\u001cLj\u0001q\t\\I\u0017 Z\n<%e W",
         long.class,
         int.class,
         "8\u000b\u0005+\u000bB8\u000b\u0012w\u0007M\"@\u0012i\u0007X%1C6S\u001b",
         "'CG0R\u001c'CPl^\u0013=\bPr^\u0006:y\u0001-\fM",
         "HS\ty)}FZNq.f\u000b[\u00030+yb\u0005\u0016a\n}\u0017Y\u0015g\t~A\u007fIx.thYjA\bF\u001dZl\\xTRWv_,Q\u001dFo\"\u000b~_\u007fmW\u0002yhpT-\u0014cPEir\u0006{C\u0000N~\u0017H\u0013@Jb7|]_fy1|\u007fGI\\\u0013\\G\u0002Vm3Ew^FG\u0007",
         boolean.class,
         "xD%9^|vMb1Yg;L/pcw\u007fur\u0010~D#ta\u0018T*@IQ=prLbL&uw^[n6\u000f+#P=1pWXxe\u0012]p#NA;@U'\u0018~duIFCbe@rAu=?UAoJX\u001d\u0000+a\u0010X\u0007ba\"Db\"\u0005^#Br%qp_io\u0018S",
         "Qrs@ldQrd\u001c`kK9d\u0002`~LH5]9",
         "k\u000e<,\rDe\u0007{$\n_(\u00066e\u000b\\~\u001c*qVqm#a/![~\u0007d9PYrSq\u0002*d|*W\b\u0010ne\u0007t8\u001dID\tJv\r\u001ae\u0004}+\u0007Ew[\u007f\u0004&\u001a4\u0006S- E7\u0000Tu/JV\u0005g2\u0016\\I#P\u0003\u000fag>\"5Vc7R`$\u001e|~\u0011y\r\u0017",
         "ed9{\u0011|km~s\u0016g&l32;_\\Gf\"@DjK\u007fcKp@QUF UyGn$\nE?qp]2\"nToA6\u007fq0zz,FYBPZ\u0014JRy#u\u000b#nxn@\u001cX^WceKTqtQ\\1d~e|F/`FKsr\u000bZD`c% \u007fmTo&I",
         "&~$>\u0003C&~3b\u000fL<53|\u000fY;Da#^\u0013",
         "=e*\u0019sX6j;V\u0012V=a?\f",
         "zF\u000b6/3{\u0003\u001b&\u00125-\u0005\n=~\u0007yASg)PzF\u000b6/3{\u0003\u001b&\u0012",
         "t]T)$k8BM-Zqf\u001cT\t\u001fjwUomeV\n}An0P&azn\u0015O\u0010Y\u00167bi*zBk>E\f\nC3#t\u0013Po8ax\t\bb\u00176y:zt\u001f9D\u001bT\u001d\u0005\u0017e:~A$\u0001M\u0005y|\u0011\u0017u\u0016h\u001d4\u0001rp@O30Pq[}&+J4pBTcv3\nA;bevR&h<.2\b\u001f>jn50",
         ";\u001dbv\u0013\u0016~\u0000;xs\u0014)CkV\bJX2cX:\u0003N\u0010\u007ftC4d\u0010^F\t:z1~r\u0017\u00164\"@O\t4bQ3)2\u0014X\b`QH*]2\u007frL a\u0012bd<\t8_F,\f8y\u0014xV8>94zi=\tk\u0005gt=3A,NJ\u0011?4\u0013Z&\u0010\u0003T52\u0016L\u0017\u007fWx{\b\u001d>\n\u0002/\u0011\b?\bm.\u0002Mgo9\u007f\u0018\u001d}Qnk\u001eA\u0005",
         "L|U`~:\u001bhS<\u0006a\u001ai^kjSN-\u0006==\u0004M*_`;gLoOp\u0006?\u001e~Rt8h\nx\u000e\f",
         "s\u0012aQ5P>B \u000f\f[c\u0005'KmZ#n?]N@\ne\u001aMhN#c\u001a^Uy\u001d\u0019c`F|6{\u0014Z``7h9\u00002b\u0003b9Nw~2w\u0012~B\u000f\u0015M\u0000u@euw\u0015nnL\u0017J\u0005SA\u00037I\u001a\f^Y3k0\t@e1m\u0010aLt\tT\u001f`fQ-C707W$E&\u000e`C\"\u0019^\fj\u00047\u0011gZ<D0)",
         "\u0010\u0016A\u0013E3CJ^Ex7\u0001\u0003bJ30hrqu\u0018\u000fNrRT\u0003\u0015\u0013s\u000bn\u001b7LuKI? \u0014qbfH\u001cmQfN\u001b8l\u007f`HG;`kWa7o`\u0015\u0000F\u001e\u001bI^]Q\u001d\u001cbh\u0003\u001a\u0013\fIHJ\u0013D\u0002DT\u007f\u0012)\u0013apim'\"r\u0012bnB\u0015pN\u000b*C;FCC\u0014\u0014/@\u001f;\u0010G3A\u0012X\u0011\u0002#Q/\u0006N\u00072\u0013\u0016\u0001\u0010\u0014(-",
         "Y]\u0011/k\u0004\nE\u0011\u0011_~\u001erxpfU\u0005\u001es,4D&|m.Tc\u0001GRt5\u0007&D[`5c&\u0019IXVK8s\u0014nTs+JBlixXI\u0015_`t\u0001lS]wc\t~uIve6\u0012cUhzYAScc\u0006%DtAKT_rrQfp!S\u0010Q}Z*c)(gP\u0006FJk7PX#\u0010st\u0000\u0001L\u0011`1Xf",
         "\u0010&\u001e\u0000ft\\9\u0007\u0004\u0018n\u0002g\u0016\f\u007fwb\u0013)\u000fZST\u0016*#\"6w\u0011\u0013\u0014Fzw'\u0013<GdD'0?f7B\u0001\r4R[U+W,``A\u0005\u0003\u0019dul+\t\u0004%qh7QFe1R\u0013V\"`FV0V2\\pD7\t\u0010vAj\"1G]Z\u0013t\u0001\u0006ue_\u0006>}#bE'\u0014CtvC{lA~1VsU\u0017(qQKVByg\u0013(W\u0007iw."
      };
      i = var22;
      String[] var23 = new String[21];
      var23[1] = "java/lang/Long";
      var23[2] = "java/lang/Integer";
      var23[6] = "java/lang/Boolean";
      j = var23;
      long var16 = c(7415, 4788828118735781676L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
