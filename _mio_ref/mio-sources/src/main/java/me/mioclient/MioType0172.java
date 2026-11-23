package me.mioclient;

import me.mioclient.mixin.MioContract1807;
import net.minecraft.client.input.Input;
import net.minecraft.util.math.Vec2f;

public final class MioType0172 {
   private static int protectionSeed = 672693532;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   private MioType0172() {
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Input var0, boolean var1) {
      Input var2 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2).mio$setSneak(var1);
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Input var0, boolean var1) {
      Input var2 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2).mio$setJump(var1);
   }

   public static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Input var0, boolean var1, int var2) {
      Input var3 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3).mio$setSprint(var1);
   }

   public static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Input var0, boolean var1, int var2) {
      Input var3 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3).mio$setForward(var1);
   }

   public static void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Input var0, boolean var1, int var2) {
      Input var3 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3).mio$setBack(var1);
   }

   public static void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Input var0, boolean var1) {
      Input var2 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2).mio$setLeft(var1);
   }

   public static void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Input var0, boolean var1, int var2) {
      Input var3 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3).mio$setRight(var1);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Input var0, float var1) {
      Vec2f var2 = var0.movementVector;
      var0.movementVector = new Vec2f(var2.x, var1);
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Input var0, float var1) {
      Vec2f var2 = var0.movementVector;
      var0.movementVector = new Vec2f(var1, var2.y);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Input var0) {
      boolean var2 = false;
      Input var1 = var0;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2);
      int var5 = 318813460;
      boolean var4 = false;
      Input var3 = var0;
      m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4, var5);
      boolean var7 = false;
      Input var6 = var0;
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6, var7);
      int var10 = -1845927209;
      boolean var9 = false;
      Input var8 = var0;
      m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var8, var9, var10);
      int var13 = -789461612;
      boolean var12 = false;
      Input var11 = var0;
      m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var11, var12, var13);
      boolean var15 = false;
      Input var14 = var0;
      m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var14, var15);
      int var18 = 1627676904;
      boolean var17 = false;
      Input var16 = var0;
      m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var16, var17, var18);
   }

   public static Input m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(int var0) {
      Input var1 = new Input();
      int var2 = (
            (((1676209881 ^ protectionSeed + var0) >>> 7 | (1676209881 ^ protectionSeed + var0) << 25) ^ var0) >>> 3
               | (((1676209881 ^ protectionSeed + var0) >>> 7 | (1676209881 ^ protectionSeed + var0) << 25) ^ var0) << 29
         )
         ^ protectionSeed;
      var1.movementVector = new Vec2f(0.0F, Float.intBitsToFloat(var2));
      return var1;
   }

   private static MioContract1807 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Input var0) {
      return (MioContract1807)(java.lang.Object)(var0.playerInput);
   }

   static {
      long[] var0 = new long[]{
         4358790991062304337L,
         -85158280021195441L,
         -3363036344312888277L,
         956605014234142452L,
         -242838240543463699L,
         -3115495463768661422L,
         -1301599306327992026L,
         396315038302491783L,
         2235109932627790263L,
         -330772528369684380L,
         -7088033070561625248L,
         7738083348774221916L,
         6285343653396724002L,
         1856344440933949125L,
         8595738730066853114L,
         -1640682361676397247L,
         -6471086917479692919L,
         -773275086996173747L
      };
      a = var0;
      Integer[] var1 = new Integer[18];
      b = var1;
      long[] var2 = new long[]{7932009238834470221L, -6133041489122233587L, -8149397023291964206L, 6870735734688239902L, 9122826526644532669L};
      c = var2;
      Long[] var3 = new Long[5];
      d = var3;
      Object[] var4 = new Object[]{
         "\u0012M<\"&\u0001\u001cD{*!\u001aQE6kz$\u000bPb>\u001c\u00038~w\u001d\u0003\u0004\u000bpS-\u0002#3\u007fP=\u007fZF\u001bD\u0006\t\u0000\u001de|\u0017\u000bZ7C~:z\t\u001eB+!{\u0007<nG-y'\tIc\u000e\u000b71JJ86\u0017<f_w*\u001c\u000fF^\u001d~/\u0018\u001eJ-\u007fX9Q'<\u0007\t\u0011F'z#",
         "\u0019&4`Sf\u0019&#<_i\u0003m#\"_|\u0004\u001cwz\n",
         "/)NXgD! \tP`_l!\tMgEl!D\u0011:e\b\u00144\fi`\u0017$\u0016{zH/\n#{md\u0018%\u001aV=|,65v}Ot\u0015Q\u0001Kc\u0005t\u0019@~Z\u0014|VLVd/-(\u0004:m&\b\bVKz*}\u0010p[i\u0011\u0003$\u0004]\u001b\u0015?$V<Eu\u0004\u0004B=^\u00014!QCFp\u0007\u0012a<",
         boolean.class,
         int.class,
         void.class,
         "4~\u0017`\"P?q\u0006/JP1~\u0015",
         float.class,
         "~om@wQpf*HpJ=gg\t[}dO&AU\b\\g\u0006\u001ery|n\u0012KP\u0006%M'Fgoa=4Y+Pqy+{W{]l%j\\qQ=6G\\qKN$G\u007fm`k\u0017j_iV}*\u0015SwBh(lT\t!m+{(ggZ\tAyX'_t`R[G3\u0006`_",
         long.class,
         "\u0012G\u001d<hf\u0019H\fs\th\u0012C\b)",
         "P3$Kj\u0015]h)9f\t\u0011*2^\u007fie\u00151{[_`\u0016\u001d\u0003>|g/*gr|Q/\u0002flOQ\f\u0001G?Iw1\nsS^]k\u0012AhJs?'E}g]5:\u0004ycAmxD9Yej\u001cAN]Fj\f}xOA5.WIaT\ry|R\u0018\u0002=8TmTp\u0002CIoIM;yBgC=i>BcCS7.B?%",
         "|/\b\u000exqqt\u0005|tm=.\u0012DT\u000bX(7\u0005A\fU\u0013\u0000;.\u0005k3\u0011DN\u001bn}\u0000\u001f)x_\u0017V2k(c\u0011P'a\nO\u0007%\"Mzh#\u0006EK\nN>\u0012\u001cp>Nt6\u0013(\u001fU*\u0000:/(n0\u0002MN\u0018m=\r\u001b@/j2&,-\u0011j\"#\u001b/\u001dh*o\f}-a'U\u0007u'\u0011v\u0005E\u007fxc2S\u0013\u007fA+3\u0004Cjx~>S\u0004\u0011zw%\u0005\u0003({)5\u0013|",
         "\u001a26\u001d\\e\u0017i;oPy[\u0014\u001a\u000fw:\u0015\u001b>UU\u0004G\bk\fg103*SSoK:\u0016#r\u000f(\u001d\f\u0013ye:mm\f\fe\u0010\u001e\u0011\bv)O\f:\u0010Z*O\u000b5(O\u0011<l+%Tk\u0012=m\u0011q\r\t73\u0015n\u0019J<\b\u0003pd\u0013\u0003\b/i\u000f,\u0015\n(q\u0013\u001c\u0015Q\u001fY9\u0007:k\u0014Q3wk;V[l\u0005/m\u0000[UL78\u0005JlMi(\u00135",
         "\r6*)B=\u0000m'[N!L/<<WA8\u0010?\u0019sw=\u0013\u0013a\u0016T:*$\u0005ZT\f*\f\u0004Dg\f\t\u000f%\u0017a*4\u0004\u0011{v\u0000n\u001c#@b.:)'UO\u000004fQK\u001chv&\u0011q8o\u0012#fu\u001bo\u0002\u001fPg\u001c0 5aI\t\bw\u001ez0_866E|-\u0007M+Ga\u0010>w Ok`o'bE4\u0012+q4E\r[3$1T4Zm4'+",
         "n}H\u0002lWc&Ep`K/Bo!n5>xs\u0016d\u0007`wO\u0011x)RGJ<\u007f;m\"B\r?+HGS<c\u001fjfP9N\bFg\u0014\u0011y\u001aQ&RIz\fQ/p\u0015@,R\\\u0017+yX~\u007fp\u001ah Xov \\=fXD\u0013W\u001cFyv\f^\t}e\u0010OC-b[/\u0000i\u000bsu\u0015\u000ba\u0001\u0003$EIk^q`\u0013\u001fkg8xF\u001az^9&V\f\u0005",
         "w-be6\u001c)x5q\u000e\u0014->A~r\u000e\u0017%E{i\u001c7B1`eJ0{dm2\rK\u007ffciM;8m.mu",
         "2(j|,P?sg\u000e Ls;0W\u0005\\\u001bpmh(\u0011n2`W*<%)RI4\f\u001d\rNq\u0006+\u0007\tLa\u0018\u0011o\u0013LH\u0005,')4_\u0001X\u0005tT\u007f\u001f\u0001#\u0006_g\u007f1&\u000eV?\u0007<d{i6$\u0005#wst Ze\u0007iI/<.zkG\u0019=f)vcy,\u00100\r~)\f/ 7u!\u0006_qg7+Y-51a+`e4f1>Y091vE[9\"gq|Zg2q\u000e",
         "\u001c5gN=v\u0011nj<1j]?@Go\u001b,7Nu&\r\u000e+b\f\u0011'\u000e\nPF\u001f9/*dX3w<\u0014YF\u0011!Og?}1\u001b\u00164G\u0007\u000f\u001e,+d\u0003\u0005\"\f6rs,{A\u0012:C\u001d:\n,@w\u001bz*.\u007fr,(\u001b3br\u0016\u00022\u001a\\^\u001aw\r\u000e0_&\u0017+f\u0000L8*\u0001=:G0 qlj\u0005:\u007f\u0003(<S:FK)k\u0003/\u007f\u001e$<DT}\u0017?jCm|I/|<",
         "wEz:gr)]\u007f5\\L\u000eYN\u0015=u%B\"\u001ea'4a@\u0000cG\u0013F{?9&wax6-&\u0013a%$\u0015E;\u007fOy#G\u0003lv/!z\b\u001fux\u0012s\u0004FP>\u0010d\u0013NB\u0018\u0004e\u0015q.\u000e\u0018{\n\u001e}>.pvbx\u0019\fX$\u0018N\u001f\u001cu\u0000fo}\u001cn*m_DbcvA'!1c'O\u001f~#uuZ&+.\"2!",
         "V&:3Wj[}7A[v\u0017\u001c=\n\\\u001ff\u000f\u0002!c9f,#:ydgu\u0019\"[;a5>\u0006Lce\u001c\u0011qp\u001aE\u00189\"T\u001bk\u001e?~W\u0017\u007f)\u0016\u000e\u0003\u0017\u0001~1'w>J#&$p\u0015|}m*`>\\4d}n3@\u0001e\u0010\u007f\u0016d\u0017\u001a\u001eN\u0005\u0006\u001c\u0019{y\u0007Zu]1R6K.g:Z<;\u007f7xPcI;a.PZ\u0001:6~EcT7a9>a],7>\u0007`\u0003<!A"
      };
      e = var4;
      String[] var5 = new String[21];
      var5[3] = "java/lang/Boolean";
      var5[4] = "java/lang/Integer";
      var5[5] = "java/lang/Void";
      var5[7] = "java/lang/Float";
      var5[9] = "java/lang/Long";
      f = var5;
   }
}
