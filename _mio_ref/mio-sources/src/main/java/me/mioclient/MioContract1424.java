package me.mioclient;

import java.awt.Color;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;

public interface MioContract1424 extends MioContract1416 {
   ColorsModule m$$ZcRjImVibrxeAGcDq2EWQvHWKbNQj3MmgPoo4IWA1ymUyvLduD545n5gJJemhvTEkh6tUDYasiOUgzqEySKNCZVSJ2bMkoE91 = MioContract1424.SourceInitialization.m$$ZcRjImVibrxeAGcDq2EWQvHWKbNQj3MmgPoo4IWA1ymUyvLduD545n5gJJemhvTEkh6tUDYasiOUgzqEySKNCZVSJ2bMkoE91;
   Color m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf = MioContract1424.SourceInitialization.m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf;
   long[] c = MioContract1424.SourceInitialization.c;
   Integer[] d = MioContract1424.SourceInitialization.d;
   Object[] e = MioContract1424.SourceInitialization.e;
   String[] f = MioContract1424.SourceInitialization.f;

   default void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ChamsModule var1, Entity var2, MatrixStack var3
   ) {
      ChamsModule var7 = var1;
      MioContract1424 var6 = this;
      Color[] var4 = var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      MioType0042 var8 = var1.m$$ko0sN7rSzCyirPQmhaDRYf5SHrzGiL3ScFwmEtGZ7zoFtvXMm7sSqa8z5vZxBUwmCtrNfd7FpqZRzy7MtUOfHdNSCRuaHEUDd;
      Boolean var9 = (Boolean)var8.getValue();
      if (var9) {
         int var12 = 1637013577;
         Entity var11 = var2;
         ChamsModule var10 = var1;
         float var5 = var10.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var11, var12);
         Color var13;
         Color var14;
         var4 = new Color[]{
            MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var13 = var4[0], (int)(var5 * var13.getAlpha())
            ),
            MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               var14 = var4[1], (int)(var5 * var14.getAlpha())
            )
         };
      }

      MioType0318.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4[0], var4[1]);
      MioType0042 var15 = var1.m$$jRtA7igiR9z5YWz9NkC14jRfz1MSyhguggWDJB0Oi6cbuof0cYsRia4xVyg2EB1omLzuxjn6kpGK6pgVc1Zj8MU6TtSFVH0Ke;
      Boolean var16 = (Boolean)var15.getValue();
      if (var16 && var2 instanceof PlayerEntity var34) {
         PlayerEntity var18 = var34;
         MioType0973 var17 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         if (var17.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var18)) {
            MioType0042 var19 = ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$stiVM4EzLuF0xSglLC8zIMdbSCRpGAAhL4dlPlbD7nOZh4VnCNQApt4ORS6qUhKsvhmmmfYtYeHsGbwm7plF3aFZMoy4MVEyl;
            Color var23 = (Color)var19.getValue();
            Color[] var22 = var4;
            ChamsModule var21 = var1;
            MioContract1424 var20 = this;
            var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22, var23);
         }

         int var26 = -662346780;
         PlayerEntity var25 = var34;
         MioType0973 var24 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         if (var24.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var25, var26)) {
            MioType0042 var27 = ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$KGMHEenmNegMJf3yLbjCNPAMWOPs0Mgp8R9q9vPpCgTZjgl38JC6skupocT3nLxpAy4fSCfKFInByYn3kk99nMOqlxYysEMNa;
            Color var31 = (Color)var27.getValue();
            Color[] var30 = var4;
            ChamsModule var29 = var1;
            MioContract1424 var28 = this;
            var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30, var31);
         }
      }

      if (var2 instanceof PlayerEntity var35) {
         int var33 = 1246346286;
         ChamsModule var32 = var1;
         if (var32.m$$EwwRyk42zC2dIOWIVeJuYoiN2YWbY1KXbeiqpXdNJ7uEGb27M7limy5WHtOtY7syzzq6XVm6DwuIjTXHq1d5xtoFRH3DxnORb(var33)) {
            var35.limbAnimator.lastSpeed = 0.0F;
            var35.limbAnimator.speed = 0.0F;
            var35.limbAnimator.animationProgress = 0.0F;
         }
      }

      MioType0318.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var2);
   }

   default void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChamsModule var1, Color[] var2, Color var3) {
      Color var4 = var2[0];
      Color var10000 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4.getAlpha());
      Color var5 = var2[1];
      MioType0318.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var10000, MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var5.getAlpha())
      );
   }

   default Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChamsModule var1) {
      Color[] var10000 = new Color[2];
      MioType0042 var2 = var1.m$$NkCCJIK5x4croQDpllZygEnRCEh7xFOgie2BsswsKlyyhVfvvgW00v7gBdoB6UPBwbwoeXhFdyRJurZVx4bWXO8TtXiVqKVsw;
      var10000[0] = (Color)var2.getValue();
      MioType0042 var3 = var1.m$$Ga9zP4rvuA4ZxlMMJZ1rDhuYhNskJFtyUGekwI8klIuLgFQ1YNNA3SzDL5fWUWRtYKI66LUAZ45Yaci5qut3lE2HqpYgvm2XQ;
      var10000[1] = (Color)var3.getValue();
      return var10000;
   }

   default boolean m$$XJfe8zasPrE52WENVpPE5Py1YmwKcwiKOo77Qq4d8hwIo3Kq5FDA5nxl0RjVJpxGAzI6i00YE6ZPxXzZt2j3qPOKTKCWKyPDf() {
      return false;
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   private static void a() {
      e[0] = "\u001bz\"}\u001cD\u0015seu\u001b_Xr(4E|8ExJFJ3u5gF\u0012D-d{9Q\u001coX^#DEZDW=[\u0004x\u007f^\u0006B\u000fR@s\u001cf,oge/ENw<cAC2s>A\u0014~\u0002KJ$4@9|h`3\u0019,LTU-{?G5V<`9':w\u0004S\u001bpkY\u0011";
      e[1] = "8qS?>T3~Bp_Z8uF*";
      e[2] = "a9G\u0018&S|,\u001f:g^d*";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\u001f\u001b5'\u0016\u001b\u0011\u0012r/\u0011\u0000\\\u0013?n&B+GX\rIB\u0010**\bIG\u0014\u0013Q/\u0012\u0019:-k&5>9\u001ft\"F,\u001e\u0019z~59B\u000fQ\u0005\u001d\u0018\u0002\fp\u001c-?\u001f$k>\u0010%;*o\u0002\u001d\u0015\u00044J\u0018\u0005\u0017\u0003\t^\u0019\u0016$\u0011*S\u0018)D\u0018JX\u001fJG\u0007=(0\u00076GJ^0>";
      e[5] = "h\u0002\u000e\u00128[h\u0002\u0019N4TrI\u0019P4Au8K\n`\u0005";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = "\u007f\u0001r\u0006R\bq\b5\u000eU\u0013<\txOT>t\u0010/%W\u0016j\u0007;\u0018Z%bP%;|0b3\bXo_W\t\b\u000es\u0013|*\u0014/X$~\u0012o\u001bu^[\u0017;\u0002\\\u0004WV\f\u001frW@+2Zi.j2\n_n\u0016{\t:!T\u0003|\r\f\rN5%=o\u001av\u0003c\u0010n2I^'\u000f&X\u000e";
      e[8] = "._\u000b\u0005\u0007a VL\r\u0000zmW\u0001L\u001eE\u0002rA'\u001d`\u0012s\u001c+[v\u001a`MY\u001by\u0002Y\u001c_%[\boi\u0018?74v\u0016\u001e\u0014G\u0006\u000e|Z\u0005~\fkh=\u0017l\u001aV|\u0006-gpBP\\\fC\u0016UH\t\rE\"kl\u000f\\e\b\u000em\u001a'8sL\u001d\u001d\u0018;\u0001YBQ*6q`G\u0001\u0001";
      e[9] = "t\u0012AW\b5\u0001?\\BP\u0017@2DDE";
      e[10] = "5-('K0>\"9h'30 ;'\u000b";
      e[11] = "L4CkR\u00019\u0019^~\n#x\u0014Fx\u001f";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = "<S\u0004 o\u000f<S\u0013|c\u0000&\u0018\u0013bc\u0015!iA<;Q";
      e[14] = float.class;
      f[14] = "java/lang/Float";
      e[15] = "\u0016\u0016qG7L\u0014\u001cx\u0011HEB\u001bWN0JFg$\u0015vSB\u0007gW,T/";
      e[16] = "`C7b\u001dd>\u001d81\"srR\u000eAxn2<bie|\u00038\u001c\\~t\u0012\u00039|ns`\u0002&q~S!;'Sr*\u000e9al\u001ex\u0011\u0007gk`Fo\u001e\u001aMkM\u0019#`^Z/2\u000f\u0004PBY\u0002\u0003&6xM\u000e?\u0014I\\g\u00064n`\u0012_a88WLX\u00072=b}O\u00038\u0014\u000e\u0013{e\u001dnc^|!\u001c^4\u001d('\u0013>w_r ~o\u007f\u0012i\"\u001d<?\u0013d^";
      e[17] = "_O;@lDXYk\u0007\u0002ZH\b\u0015\u0000[\u0002\u0003\\\"J^`+_ [P_\tBd\u0005}y\u000bU\u0002\u0003f\u0006^D\u0019\u0004}\u00064a%\u0000ON)\u001f\"ps\u00068Af]dE!\u001b\u001b~AT=\u0019\u0015\u0000b]6\u001egZB{ D>{_`_V\u0004bBXTEe\u0006>nUCe\u0000Ey\bA\u0011:>\u0005\u001f](^m\u0005\u0005CZ\u0000=\u0001\u001dI:C\u007f[\u001a$fB=@\u001f\u0018`Xc\u0006d";
      e[18] = "HOf]I\u0003\u0004Lm\f\"]Y\\@qsS'MzmDY\u0015\u0013uQCE;!ETnB)\u001e \\_\u00029;EMn^\r\u0019dNks\u001a5e\nCD\b\"$L\u001bG\u001e\"-nG}>!^\tyDJ\r}nHU2+mhra/\u0015ZZAj\u000e5{h^c\u001b\u000eg\u000e\u001d~?\u0011Y1\u001c\u0005\u001c\u001c#CB[\u0013O\u001c\u000eS\u0000\u0014\u001c#WAC\u0016p";
      e[19] = "\u007f,wmL50&r3/3'$\u007faF?\u001e*\u007fqBY|;$sTez!z5/";
      e[20] = "8\u0004\u0005^38fZ\n\r\f/*\u0015!Ms\u0010wZP\b~\u0001<U-uS\u000bXT.O]-g\u007fVcS W\u0000/bf'g@\u0014b`\fD\u0006\u0011\u007fC <\u0006)\rh+cHQmL6AE=\rw;tK\u0015\f\\\u0014c\u0007 Mq\u000bde<rusj\u0004\u001cNk\u0004\\yW~|,Ac\u000626u8@\u0001Ru7bGl\u000etuyBP\bn+?9";
      e[21] = ";\u0011\n \u001a1<\u0007Zgt/,V\u0004\u0000:\u0016l\u0016\"a\u001b\u0015I\u001a\"kD\bE#6\u00066\u0003g\u001f\u000b\"\u0010;o3[\u0013\u000b\u00128\n5\u0005\u0013\tg W+M0zD!0.5C\u0011\u0010'\u0012pd%\u0015$M(R+S;M;J\u0002 \u00116q`\u0001$!4\u0001]\u0002&\u0006+\t0A3a\u001f7:7\"ZHp{\u0003\u0019>\u001bpa\u001dkf\fu\u007f\u0001W`\u0016+9z";
      e[22] = "FoF2\u001dC\nlMcv\u001dW|`\u001e'\u0013)mZ\u0002\u0010\u0019\u001b3U>\u0017\u00055\u0001e;:\u0002'>\u00003\u000bB7\u001be\":\u001e\u00039D!?3\u0014\u0015Ee\u0017\u0004\u0006\u0002\u0004#O\u0007\u0010\u0002\r\u0001\u0013=0\u0001~f-\u0004D-]\u0001\u001c\u0015<\u000bM\u0007&!!5z5\u0015*\u0000\u0015[\u0007\n#\u0015.GaI>11y^HE\u0012<\u0003,\u0016\u001b\u001do<a\u0007@\u001a<\u00038\u0015\u0003\u0018P\u0005/\u0019\u0015\u00046\u0007%\u0010C{`Bf\u001f\u0014J-\u0006dIx";
      e[23] = " M\u0011k\u001e})I\\\n\u001b/eo\nn\t/\u0019M\u0001u\u0016~%^\fut";
   }

   final class SourceInitialization {
      public static ColorsModule m$$ZcRjImVibrxeAGcDq2EWQvHWKbNQj3MmgPoo4IWA1ymUyvLduD545n5gJJemhvTEkh6tUDYasiOUgzqEySKNCZVSJ2bMkoE91;
      public static Color m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf;
      public static long[] c;
      public static Integer[] d;
      public static Object[] e;
      public static String[] f;

      public static void runInitialization() throws Throwable {
         long[] var8 = new long[]{3200999270296298749L, -5415381916833284125L, -2861272707980151633L};
         c = var8;
         Integer[] var9 = new Integer[3];
         d = var9;
         Object[] var10 = new Object[]{
            "\u001bz\"}\u001cD\u0015seu\u001b_Xr(4E|8ExJFJ3u5gF\u0012D-d{9Q\u001coX^#DEZDW=[\u0004x\u007f^\u0006B\u000fR@s\u001cf,oge/ENw<cAC2s>A\u0014~\u0002KJ$4@9|h`3\u0019,LTU-{?G5V<`9':w\u0004S\u001bpkY\u0011",
            "8qS?>T3~Bp_Z8uF*",
            "a9G\u0018&S|,\u001f:g^d*",
            int.class,
            "\u001f\u001b5'\u0016\u001b\u0011\u0012r/\u0011\u0000\\\u0013?n&B+GX\rIB\u0010**\bIG\u0014\u0013Q/\u0012\u0019:-k&5>9\u001ft\"F,\u001e\u0019z~59B\u000fQ\u0005\u001d\u0018\u0002\fp\u001c-?\u001f$k>\u0010%;*o\u0002\u001d\u0015\u00044J\u0018\u0005\u0017\u0003\t^\u0019\u0016$\u0011*S\u0018)D\u0018JX\u001fJG\u0007=(0\u00076GJ^0>",
            "h\u0002\u000e\u00128[h\u0002\u0019N4TrI\u0019P4Au8K\n`\u0005",
            boolean.class,
            "\u007f\u0001r\u0006R\bq\b5\u000eU\u0013<\txOT>t\u0010/%W\u0016j\u0007;\u0018Z%bP%;|0b3\bXo_W\t\b\u000es\u0013|*\u0014/X$~\u0012o\u001bu^[\u0017;\u0002\\\u0004WV\f\u001frW@+2Zi.j2\n_n\u0016{\t:!T\u0003|\r\f\rN5%=o\u001av\u0003c\u0010n2I^'\u000f&X\u000e",
            "._\u000b\u0005\u0007a VL\r\u0000zmW\u0001L\u001eE\u0002rA'\u001d`\u0012s\u001c+[v\u001a`MY\u001by\u0002Y\u001c_%[\boi\u0018?74v\u0016\u001e\u0014G\u0006\u000e|Z\u0005~\fkh=\u0017l\u001aV|\u0006-gpBP\\\fC\u0016UH\t\rE\"kl\u000f\\e\b\u000em\u001a'8sL\u001d\u001d\u0018;\u0001YBQ*6q`G\u0001\u0001",
            "t\u0012AW\b5\u0001?\\BP\u0017@2DDE",
            "5-('K0>\"9h'30 ;'\u000b",
            "L4CkR\u00019\u0019^~\n#x\u0014Fx\u001f",
            void.class,
            "<S\u0004 o\u000f<S\u0013|c\u0000&\u0018\u0013bc\u0015!iA<;Q",
            float.class,
            "\u0016\u0016qG7L\u0014\u001cx\u0011HEB\u001bWN0JFg$\u0015vSB\u0007gW,T/",
            "`C7b\u001dd>\u001d81\"srR\u000eAxn2<bie|\u00038\u001c\\~t\u0012\u00039|ns`\u0002&q~S!;'Sr*\u000e9al\u001ex\u0011\u0007gk`Fo\u001e\u001aMkM\u0019#`^Z/2\u000f\u0004PBY\u0002\u0003&6xM\u000e?\u0014I\\g\u00064n`\u0012_a88WLX\u00072=b}O\u00038\u0014\u000e\u0013{e\u001dnc^|!\u001c^4\u001d('\u0013>w_r ~o\u007f\u0012i\"\u001d<?\u0013d^",
            "_O;@lDXYk\u0007\u0002ZH\b\u0015\u0000[\u0002\u0003\\\"J^`+_ [P_\tBd\u0005}y\u000bU\u0002\u0003f\u0006^D\u0019\u0004}\u00064a%\u0000ON)\u001f\"ps\u00068Af]dE!\u001b\u001b~AT=\u0019\u0015\u0000b]6\u001egZB{ D>{_`_V\u0004bBXTEe\u0006>nUCe\u0000Ey\bA\u0011:>\u0005\u001f](^m\u0005\u0005CZ\u0000=\u0001\u001dI:C\u007f[\u001a$fB=@\u001f\u0018`Xc\u0006d",
            "HOf]I\u0003\u0004Lm\f\"]Y\\@qsS'MzmDY\u0015\u0013uQCE;!ETnB)\u001e \\_\u00029;EMn^\r\u0019dNks\u001a5e\nCD\b\"$L\u001bG\u001e\"-nG}>!^\tyDJ\r}nHU2+mhra/\u0015ZZAj\u000e5{h^c\u001b\u000eg\u000e\u001d~?\u0011Y1\u001c\u0005\u001c\u001c#CB[\u0013O\u001c\u000eS\u0000\u0014\u001c#WAC\u0016p",
            "\u007f,wmL50&r3/3'$\u007faF?\u001e*\u007fqBY|;$sTez!z5/",
            "8\u0004\u0005^38fZ\n\r\f/*\u0015!Ms\u0010wZP\b~\u0001<U-uS\u000bXT.O]-g\u007fVcS W\u0000/bf'g@\u0014b`\fD\u0006\u0011\u007fC <\u0006)\rh+cHQmL6AE=\rw;tK\u0015\f\\\u0014c\u0007 Mq\u000bde<rusj\u0004\u001cNk\u0004\\yW~|,Ac\u000626u8@\u0001Ru7bGl\u000etuyBP\bn+?9",
            ";\u0011\n \u001a1<\u0007Zgt/,V\u0004\u0000:\u0016l\u0016\"a\u001b\u0015I\u001a\"kD\bE#6\u00066\u0003g\u001f\u000b\"\u0010;o3[\u0013\u000b\u00128\n5\u0005\u0013\tg W+M0zD!0.5C\u0011\u0010'\u0012pd%\u0015$M(R+S;M;J\u0002 \u00116q`\u0001$!4\u0001]\u0002&\u0006+\t0A3a\u001f7:7\"ZHp{\u0003\u0019>\u001bpa\u001dkf\fu\u007f\u0001W`\u0016+9z",
            "FoF2\u001dC\nlMcv\u001dW|`\u001e'\u0013)mZ\u0002\u0010\u0019\u001b3U>\u0017\u00055\u0001e;:\u0002'>\u00003\u000bB7\u001be\":\u001e\u00039D!?3\u0014\u0015Ee\u0017\u0004\u0006\u0002\u0004#O\u0007\u0010\u0002\r\u0001\u0013=0\u0001~f-\u0004D-]\u0001\u001c\u0015<\u000bM\u0007&!!5z5\u0015*\u0000\u0015[\u0007\n#\u0015.GaI>11y^HE\u0012<\u0003,\u0016\u001b\u001do<a\u0007@\u001a<\u00038\u0015\u0003\u0018P\u0005/\u0019\u0015\u00046\u0007%\u0010C{`Bf\u001f\u0014J-\u0006dIx",
            " M\u0011k\u001e})I\\\n\u001b/eo\nn\t/\u0019M\u0001u\u0016~%^\fut"
         };
         e = var10;
         String[] var11 = new String[24];
         var11[3] = "java/lang/Integer";
         var11[6] = "java/lang/Boolean";
         var11[12] = "java/lang/Void";
         var11[14] = "java/lang/Float";
         f = var11;
         m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf = new Color(0, 0, 0, 0);
      }

      private SourceInitialization() {
      }
   }
}
