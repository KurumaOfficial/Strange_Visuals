package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec2f;

public class MioType0571 extends Input implements MioContract1416 {
   private static NoSlowModule noslow;
   private static int protectionSeed = -1373290602;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public void tick() {
      KeyBinding var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.forwardKey;
      MioType0571 var3 = this;
      boolean var10001 = var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      KeyBinding var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.backKey;
      MioType0571 var5 = this;
      boolean var10002 = var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      int var10 = -1818017655;
      boolean var9 = var10002;
      boolean var8 = var10001;
      MioType0571 var7 = this;
      float var1 = var7.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var8, var9, var10);
      KeyBinding var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.leftKey;
      MioType0571 var11 = this;
      var10001 = var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
      KeyBinding var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.rightKey;
      MioType0571 var13 = this;
      var10002 = var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
      int var18 = -1818017655;
      boolean var17 = var10002;
      boolean var16 = var10001;
      MioType0571 var15 = this;
      float var2 = var15.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var16, var17, var18);
      this.movementVector = new Vec2f(var2, var1);
   }

   private float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(boolean var1, boolean var2, int var3) {
      if (var1 == var2) {
         return 0.0F;
      }

      float var10000;
      if (var1) {
         int var4 = (((1790597807 ^ var3 + 7) + 20 >>> 20 | (1790597807 ^ var3 + 7) + 20 << 12) ^ protectionSeed) - 7;
         var10000 = Float.intBitsToFloat(var4);
      } else {
         int var5 = ((-1156677661 + (protectionSeed ^ var3) ^ 28) >>> 10 | (-1156677661 + (protectionSeed ^ var3) ^ 28) << 22) - (var3 << 20) ^ 11412799;
         var10000 = Float.intBitsToFloat(var5);
      }

      return var10000;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(KeyBinding var1) {
      NoSlowModule var2 = (NoSlowModule)NativeBridge.module(NoSlowModule.class);
      if (var2.isToggled()) {
         NoSlowModule var10000 = (NoSlowModule)NativeBridge.module(NoSlowModule.class);
         int var4 = 320289442;
         NoSlowModule var3 = var10000;
         if (var3.m$$4BkkbPPYkeZr0XrbUy5DFHDduD754L7YtqZuBriSzSeauiMwow58lQbj0T72ltAPacQXjUaDndM0SOydbKF1mcoSxwg469cWS(var4)) {
            MioType0042 var5 = ((NoSlowModule)NativeBridge.module(NoSlowModule.class)).m$$WHeXZVoX8MkiISlICYvhhVwUliQWkFTSeC7VZ0fdnX9hvImXzQqCBkiwSLpon0Vd9fYR2zLS17laM4zDPjgJYKv5RaAGouhFC;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               KeyBinding var7 = var1;
               return MioType1213.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
            }
         }
      }

      KeyBinding var8 = var1;
      return var8.isPressed();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2546029645875383658L,
         -5264656965320942844L,
         -4481749774101562289L,
         -549190597958438779L,
         -6632682610164268454L,
         -1686232916024777710L,
         -570529181667767939L,
         -8460153216354206016L,
         5871045515922306082L,
         -5350708944073400566L,
         2417260846192318180L,
         -834061586732108358L,
         609204156560353399L,
         3999715529123490151L,
         7925992104296457880L,
         3083022517433283062L,
         842819039509888694L,
         3125974283261030501L,
         -5218308656028722807L,
         2171518173385469414L,
         5428708875466649341L,
         -740229314017842771L,
         7989967407920645025L
      };
      c = var0;
      Integer[] var1 = new Integer[23];
      d = var1;
      long[] var2 = new long[]{2817217041577197087L, 438190347924321646L, 187354732084608074L};
      e = var2;
      Long[] var3 = new Long[3];
      f = var3;
      Object[] var4 = new Object[]{
         "O<1$\nuD3 kfvJ1\"$J",
         boolean.class,
         "8vqX\u0012_6\u007f6P\u0015D{~{\u0011:`f\"\u001ds\u0013R\u0007+\u0011pKS;D&]\u0015\u0003 *+y,S\u0019\u007f=g\u001f\\`{\u0014\u0003\u0001~;\u007f;MOd\u0016|=GN\u0006\u001e|'Q\u0015[\u001d^\u0011g\u0015Em&.R1\u00056XheN\u0000$@h\u007f8@mR0t)C\rg2v\u001e\u0004b\u007fgc#",
         "\t\u001adP/|\t\u001as\f#s\u0013Qs\u0012#f\u0014 #Nv",
         "d\u001c;l\u0018Cj\u0015|d\u001fX'\u00141%\b|z thE|G0S{%kEIa3\u0010\u0018e\u0016tl\u0012~E(Wv\u0010OY3O4=y<;Mh!fL-\"9\u0007{JI\\t\u000bmE/`Q\b_>8SI\u001aaQ8wv\u0005ym\u0003eN\tyl\u0018yFHb^@~y v}\u0001MJ2",
         int.class,
         "\u0019nhYdi\u0017g/QcrZfb\u0010eD\u0018J\u0014E<00m\u0007vi?.X*p\u007f\\Dh\u007fR;u9q,PZ\u007f0`-Zjr\u0016^\n@Xs%[6N|h\rC\u001ce~09`)\u0007Fn\u00113\u0004RcE$B6qWu2l\u0010\f|T&>\u007fbDL727UTE\u0005F\u0007de",
         "&@SL\u0015\u0010(I\u0014D\u0012\u000beHY\u0005L(\u0005\u007f\t{O\u001e\u000eODVOFy\u0017\u0015J0\u0005!U)o*\u0010x`5f4\u000f9B\u000eo\u000f\u00162h1B\u00152\u0011U\u0016T&\u0011sMMRH\u0017\u000fIOp\u001d*?q;\u0015=\u0014\u0004F\u0019Q:M\u0011v%d$/\u0002}Dg54\u0004\u001dKF\r\u0007&J\u001ah\u0018",
         "^7}]\u007f)U8l\u0012\u001e'^3hH",
         "X&+\u001f6(S):P^(]&)",
         float.class,
         "\u000e\u0012n\u0015J7\u0000\u001b)\u001dM,M\u001ad\\i5\u0019\u001a\u0015:p=\u0000O\u0003OT0;\"v\u000bsl\u0005\u0001\u0016L\u0010='\u0006%\u0017I\r ?\u0011\u0019g\u001f44r(V* ?\u0018*I\u000e:\u001d9(\u001an\u0001\u0005y3`>1\u0007\u0011\u0014\u0012-\u0013/wIi\u0000*-\u0016-M9$\u0016+.L\u001a4=p\u001aEiW\u001br7k",
         ".5\u001f\u0004s7 <X\ft,m=\u0015M_\u001b4\u0015T\u0005Qn\f=tZv\u001f,4`\u000fT`u\u0017U\u0002c\t1gF\u001d/6!#Y?S\u001d\r6W.X\u0017\u0001gD\u0003X\u0017\u001b\u0014V\u0003{\u000b01e.[\u000f\u0006'XQW\u0011\u00122Z(Poq7Y?,\u00017\u0000{\u0005}>w\u0005\u0006$V=\u0017it$[",
         long.class,
         "-3=}J'(yf\u007f{;>er.\"\u001e.\r9s\u001d3cx{~\"1N3`L</~\u000bDP\u0004\u001dY\u0011@R\u0014\u0003cyZR=\u001e^1`**\u001a*\u0013=J\n\u0004s5OA\u0012dC0GHJ\u001cNr2wC?w5>m\u0001;(sNw<4N83u2\u0002Op`h\u0016b^\u0006y\u0013\u0005&o+gw\u0012/#I|k\u0006<w-kbJ^.th}\u0015'q1o({a|;ci\u0015:by?\u0013",
         "s;\u000erTv+8\u0011\u0015G(v\"\u0019|K\u0011x\"\tx-1i;\u0016pI&`wt",
         "\"\u0016v\u001d^\u0006%\u0013/\u0007g\r5\u0004s<\u0004\u000bsp\u0017'\u0004\u0005KRw&\u001d\u0002DYr:)(UD2:XU%lp'\u001b\u0011KU\u0005\f\u00063ks\"\u001f\u001a\t\\W(\tZX}q%\u0014_4&\u0012+\n.0pC\u0016&\u00055pd)\u001a\"PBo>\u001a\r+W\u0011*\u001d\u00003iW JYYrw\u0014v[UsF!\u000f\u0004\u0010t\u0013O\b\u001f\u0015{M+\u001f\u0016Y\u0019",
         "r;M GR)#\r\u007f#B*<;/_X\u0010'?*DJ0@MsIM\"9\u00126N\u0018L\u007f\u001f<BY\"$\u0001~\u001e#",
         "[\bH}E2ZBT=++\u0019$VkD.\u000f\u00141zS7\u0000\u001dUmZ{b",
         "~\u0000p4p/>\u001b4x\u0013%nTSJB+\u0010EiVu!\"\u001bfjr=\f)Vo_:\u001e\u00163gnz\u000e3Vv_&:\u0011wuZ\u000b-=v1r<?*7w*?)*>Uv\u0005\t)M2H<}\u0005nUy-\u0005#~SC\u0019\u0018\u001dIap\u00129=hSo\u001b,\u0006t5,\u0006\b\u0019J\n)|;Ar:/{'A\u000ftk= \u001dkcbqB",
         "y\u0010Sbf\u0013|Z\b`W\u000fjF0L\u0006\u0001\u0014W\nP1\u000b&\t\u0005l6\u0017\b;5i\u001b\u0010\u001a\u0004Pa*P\n!5p\u001b\f>\u0003\u0014s\u001e!)/\u001576\u0016;8Tqn\u0015-8]S2/\r;.4\f\u0016y\u0017\rS=\u0007\u00011\u001dU\u00073\u001c\u000f*g48=/\u000bU+1(\u0014\u00173h,\f\u000b)\fmV?S\u0011<kQ#Slr/\u0017$\u000f\be&[F",
         "-}4\rA3{1h\u0018'e}0\u000e\u0003Cw}LnRK`-)>\u0017K0\u0010",
         "\u001a94%2'H 1+_\bn\"\u0001\u001f>1E9m\u0014bcT\u001a\u000f\n`\u0003s=45:b\u0017\u001a7<.bs\u001aj.\u0016\u0001[\u0004\u0000s \u0003c\u00179%\">hd:r\u00117d=\u001f4\u0013 s5\r\u0012\u0007!u\na\u0004\u001b?je24-4\u0016\u00197\u0013\u000f\u001cDc\u0001\u0015\u001f1`\u001d w\u001f*J\u0016\u0010Nn6Z#3#>;\u0015+Prb0D4)-'7\u0011Z",
         "I8v8\u001e\u000fO?j8cZ\u001exof\u000fhJ84=cA\u000bymd\u0007V\u00025\u000f"
      };
      g = var4;
      String[] var5 = new String[24];
      var5[1] = "java/lang/Boolean";
      var5[5] = "java/lang/Integer";
      var5[10] = "java/lang/Float";
      var5[13] = "java/lang/Long";
      h = var5;
   }
}
