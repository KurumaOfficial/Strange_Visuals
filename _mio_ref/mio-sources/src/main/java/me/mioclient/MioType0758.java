package me.mioclient;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public abstract class MioType0758 extends MioType1695 {
   private String[] m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT = new String[0];
   private static int protectionSeed = -1174526020;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] q;
   private static final String[] r;

   public MioType0758(String var1) {
      super(var1);
   }

   protected static RequiredArgumentBuilder argument(String var0, ArgumentType var1) {
      ArgumentType var3 = var1;
      String var2 = var0;
      return RequiredArgumentBuilder.argument(var2, var3);
   }

   protected static LiteralArgumentBuilder literal(String var0) {
      String var1 = var0;
      return LiteralArgumentBuilder.literal(var1);
   }

   protected static RequiredArgumentBuilder m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String... var0) {
      String var10000 = var0[0];
      MioType1156 var2 = new MioType1156(var0);
      String var1 = var10000;
      return argument(var1, var2);
   }

   private static CompletableFuture m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      SuggestionsBuilder var0, String... var1
   ) {
      for (String var5 : var1) {
         String var7 = var5;
         SuggestionsBuilder var6 = var0;
         var6.suggest(var7);
      }

      SuggestionsBuilder var8 = var0;
      return var8.buildFuture();
   }

   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Runnable var1) {
      byte var4 = 0;
      Runnable var3 = var1;
      MioType0530 var2 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   protected int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Screen var1) {
      int var4 = 939364265;
      Screen var3 = var1;
      MioType0530 var2 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4);
      return 1;
   }

   protected MutableText m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(String var1, int var2) {
      MutableText var10000 = Text.empty();
      int var4 = (1216076504 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      String var3 = var1;
      MutableText var6 = MioType0941.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4);
      MutableText var5 = var10000;
      return var5.append((Text)var6);
   }

   protected void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(String... var1) {
      this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT = var1;
   }

   public String[] getAliases(int var1) {
      return this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT;
   }

   public abstract void exec(LiteralArgumentBuilder var1);

   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType0758 var1, LiteralArgumentBuilder var2
   ) {
      MioType0758 var4 = var1;
      String var5 = var4.getName();
      LiteralArgumentBuilder var3 = literal(var5);
      LiteralArgumentBuilder var7 = var3;
      MioType0758 var6 = var1;
      var6.exec(var7);
      LiteralArgumentBuilder var9 = var3;
      LiteralArgumentBuilder var8 = var2;
      var8.then(var9);
   }

   static {
      long[] var0 = new long[]{
         8915440852805458488L,
         197199365283577317L,
         -5226775588004020164L,
         456582184405003667L,
         -1630106526597634897L,
         6466343414522809722L,
         9205405219281149506L,
         5129053034018273973L,
         -2492013915282450807L,
         599667507492010923L,
         4644810612063036160L,
         -5111881485826138035L,
         -8842052387109186233L
      };
      g = var0;
      Integer[] var1 = new Integer[13];
      h = var1;
      Object[] var2 = new Object[]{
         "z^%2\u00112sP&{R?kX/}\u00184|Cf~\t4uU-nR\u0011pE-n\u001d1XC/i\u00118wE\ni\u00151}T:",
         "1W\u000e;\u00031:X\u001ft~))_\u0016=",
         "R\u001c11_h\\\u0015v9Xs\u0011\u0014;x\u007fq}\u001e'\u0016N@J5Q\u0010\u0001Ws\u0016K\u0013YE^\u000bt\u0016@0]1'\u001dyBG0O:aJ\u00076):q?h\bG\u0016\u0006wy-J&_]\b\u0012})c5R;k\u0010cHLIt(q^rKt\u0017Qff\u0014r\bgTP5&\u0011TsQO}d{",
         "J\u001cr(R\u0014A\u0013cg.\rN\u0013e+\u0010\u001d",
         int.class,
         void.class,
         "`o]^x\u0014nf\u001aV\u007f\u000f#gW\u0017T8zO\u0016_ZMBg6\u0000}<bn\"U_C;M\u0017Xh*\u007f=\u0004G$\u0015oy\u001beX>Cl\u0015tS4O=\u0006YS4UN\u0014Yp(~k'tP,H}\u001a\u000b\\2\\h\u0018r[L?m\u001be'\"yZ9_v\u001d9_D~]\u001eY36~P",
         long.class,
         "\u0002aW\u001cLW\u0002a@@@X\u0018*@^@M\u001f[\u0011\u0007\u0017\u000f",
         "\u0014ZS#n\u0000\u0014ZD\u007fb\u000f\u000e\u0011Dab\u001a\t`\u0012?6Y",
         "r%X\"?y|,\u001f*8b1-Rk\u000e v7\u0007\u0018\u0001Nqs\u0015\u0003gLNr\u000e$\f%F\bD\u0019bOHp2?\u001eYst\u001c!!AX\u0012\u0000=0@s\b\u0003\u0007\u0000T&\u000eB&\u0000c]\u0016F\u0005\u0019\"s'\u0007\b9$E3E).Y-3E:.qft:>:^m\u000f\u001d\u0018\u0010~..:+\u001b",
         "\u0010huPH=\u0019fv\u0019\u000b0\u0001n\u007f\u001fA;\u0016u6\rP5\u0014bk\nL=\u001d)K\u000bB5\u0016tl\u0017J<\u0000Em\u0017I6\u0016u",
         "\u0014g\u000bY\u0011w\no\u0011\u0016\\m\u0010e\bJMg\u0010rS{Po\u000ej\u0018L^`\u0012c;MKw\fc",
         "eB-yp(lL.03%tD'6y.c_n5h.jI%%3\u0015c\\5>o\"bl20h*cC4\u0015h.jI%%",
         "~\u0011~1L=w\u001f}x\u000f0o\u0017t~E;x\f=~S5h\u0013vqU!3?axT?x\u0010gKX\"x",
         "rRU>8]rRBb4Rh\u0019B|4Goh\u0015#b",
         "^iHyl'P`\u000fqk<\u001daB0T pf+AG\u001f[Y\rAd>@CP@=\u0004Xa\u000fF}#|vWBT\f\u000bJ.bP$Xn/LV\"\u0004m#Xa\u000bt9#&6,]M\nmk;^J![5pPZ\n{|y\u0007T\u0007gIxjE\"C_\u0007dt1!T\u0004\u0001C3}=",
         "\u001f\r\u0015z)\u0011\u0011\u0004Rr.\n\\\u0005\u001f38K# \u000f[s\u0016\u001c\rB.1\u001b#\u000foe*)=\u0011_]\u000e5\u0005#xG\n7\u0015=B/\u00107< \u007fg*O+$\u000bEw/\u000b:Rc\u0005$\u0013Zbf\r-K\"o$x\u0012B\u0001Vct\b\u0000\u0005\t%\u0004\u0012=\nony\u00103<n&*\r\u0017\\\u007fP3",
         "V\u0010nJX\u0018_\u001em\u0003\u001b\u0015G\u0016d\u0005Q\u001eP\r-\u0006@\u001eY\u001bf\u0016\u001b6G\u0018v\tP\u0019A=v\rY\u0013P\r",
         "\u0001\u0013\u001fI\u001b\u0018\n\u001c\u000e\u0006z\u0016\u0001\u0017\n\\",
         "!^Y\n~d&\u0018\u0012ZFqcJD\u0006=v\u001e\u001c\u0010Vzz}W\u0011\t}\n!^Y\n~d&\u0018\u0012ZF",
         "\u0019\u00199lg`X\u000b:n\u0000;\fD8.Y\u001e\u001c,ssf3QY1~Y1|\u0012*LG/L*\u000eP\u007f\u001dk0\nRo\u0003QX\u0010RF\u001el\u0010**Q\u001a\u00182wJq\u0004A\u0014\u0005Aidq\u0011\rH1\u001c|Sxw8?E\u0014tmz;\u001aR\u0004wG4|\u0019yuI\u0002}Q*hmbl'3\u0013i%^\t'ml>@\u0013H)\u007f \u0010V8z9eKhsse;Z\u0013yx|% ",
         "MRj \u00005\f@i\"gnX\u000fG\u001f6`&\u001e}\u0003\u0001j\u0014@r?\u0006v:rB:+q(M'2\u001a18hB#+m\fJc .@\u001bfbd\u0006w\tq#\"^t\u001fq*\u0000\u0002N?rYg<wK^z\u0000\rf3xj\u00067R.F]4\u0004Y\u000ff|\u0006\u001bP\u001a]``XM>B^_]lJJ&8\r6L\\\u001be\u0018uD\u001dk6^0\u001f# ?\u0002n\u000eX*4\u001bpt",
         "\u001e\u0011c;5p\bBgf\u0004f\u0015\u00063zmftCe=8r\u0017\bdb?\u0002M\nf{~9\u0006\u0013o\u0000",
         ",=}w\u0007Wu(rsmoT*RO\fV\u007f1>DP\u0004n\u0012\\ZRdI5ge\b\u0005-\u0012dl\u001c\u0005I\u00129~$fa\fS#\u0012dY\u001fju\u0010YRli\"#P^5Ld!GI=^B5FO\u00022T)XPmad\u001fS,\u0011dC={~kRE-VZ\u0015s'-Mp\u001eC\u001eP\u0004.={z\u0003F~(\u0003$\u0012C lswT\u0006{R",
         "\u0013`\u0006H{\u0013\u0014&M\u0018C\u0017Qz\u0010E\r\u0000Pf\u000eDCMNc\u0005\u0014 \u001fAc\u0014)",
         "h1P\u0012Y\"#(YiGx-,\u0012\u0000G\u0019hzUUSz#{\nR# !y\u0013\u0013\u0018k8ph",
         "GDs\"'vM\u0002:\u007f]tA\u0001Et8v,D8 akO\u000f9\u007ff\u001b",
         "+spP\u007f\u000b`jy+yP\u007feH@c\n+n&M;L*\u0003#M?\t\u007fm.\u0015y\b\u0012",
         " IBt8b*VV*G0kIS**?m&\u0017tzeaE\\u%b\u0011O\u0015=%&*_\u0014~*Y IBt8b*VV*G",
         "G{PT9\tKgL@P\u0007\u0017eTV<5F\"\b\u000ekbD\u007f\u000eSi\u001e\u0001yK[P",
         "m$M/=h{wIr\fww\"\u001b\u00145j?4\n/~s6OKti\u007f}4A\u007fpa\u0007",
         "Wl\u0017Wf?A?\u0013\nW$GhW\t:+A\u0007\u0013WjqMdXV5v=n\u0011\u001e52\u0006~\u0010]:M\fhFW(v\u0006wR\tW",
         "\u007fGUXbK*\u0011\u000bC\u0003\u0012lP\u0015\u0018Z7|8^Ee\u001a1M\u001cHZ\u0018\u001c\u0006\u0007zD\u0006,>#f|4\u000b$'dl*1L=dE7\f\u0004\u0007\u001cR3x&Z|r-!\u0000(wjM\u0011\u0005 ~25\u001cGUA;\u0016%\u0000Y[y\u0012zF)AD\u001d\u001c\rTCJ+\u001dE\u0007^nK\f3\u001e%:L}@\u0015FqM\"Ge\u001f|\tpB\u0015L:L+|[C9\u0015y\u0000\u001eE|\u001d@",
         "\u0018R0Yt\n]TuQM\u0013KHj\\!!\u001f\f:\u0006wv\u001bVn^$\u001d\u0017JrJMH@\u000eh\u00021\rFK`;"
      };
      q = var2;
      String[] var3 = new String[35];
      var3[4] = "java/lang/Integer";
      var3[5] = "java/lang/Void";
      var3[7] = "java/lang/Long";
      r = var3;
   }
}
