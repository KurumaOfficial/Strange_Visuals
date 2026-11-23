package me.mioclient;

import java.awt.Color;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ColorHelper;

public enum MioEnum0548 implements MioContract1193 {
   NORMAL("Normal", null),
   PROTANOPIA("Protanopia", MioEnum0548.MioType0549.m$$g0LsaTTzOboPDSIvoFoPZp8GBaPWhZ0dd1b2YNVZIQczSimGuMlT6wXrTHeetDUXwUIDplaPdggjAWNxGW9ShtCpzUKf206nq),
   DEUTERANOPIA("Deuteranopia", MioEnum0548.MioType0549.m$$CBBSpqN6K6JbVBBQzBZz0sYqeZOGYG6uFI63T9F2b5ELUT8wGUbbBHsW1DL7htw4Qja1sGA19YjItLYWSDjAP3C73KjMFHLzb),
   TRITANOPIA("Tritanopia", MioEnum0548.MioType0549.m$$VA9Ckp0PUqpro5JWP5mZjyfISkssWxnYQAUUcgRqkX2PkhxwHajpmUoaCaPHk01JCzPY8ATtvQGqANM44QNKw2InH2cZrLviM);

   private final String m$$fWsphXAMXiVK9f67Jozx0R1XRPYtTfNKTEaJ89XUlCVgdHE6BTQsdVKMb03Agl6NEOHQvLsQBDtHSdpUzzcRpxK2TiaIq66WU;
   private final float[][] m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb;

   MioEnum0548(String var3, float[][] var4) {
      this.m$$fWsphXAMXiVK9f67Jozx0R1XRPYtTfNKTEaJ89XUlCVgdHE6BTQsdVKMb03Agl6NEOHQvLsQBDtHSdpUzzcRpxK2TiaIq66WU = var3;
      this.m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb = var4;
   }

   @Override
   public String getName() {
      return this.m$$fWsphXAMXiVK9f67Jozx0R1XRPYtTfNKTEaJ89XUlCVgdHE6BTQsdVKMb03Agl6NEOHQvLsQBDtHSdpUzzcRpxK2TiaIq66WU;
   }

   public Color m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Color var1) {
      if (this.m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb == null) {
         return var1;
      }

      Color var2 = var1;
      int var10003 = var2.hashCode();
      float[][] var5 = this.m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb;
      int var4 = var10003;
      MioEnum0548 var3 = this;
      Color var10000 = new Color(var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5));
      Color var6 = var1;
      return MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10000, var6.getAlpha());
   }

   public int m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(int var1) {
      if (this.m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb == null) {
         return var1;
      }

      int var2 = var1;
      float var10000 = ColorHelper.getAlphaFloat(var2);
      float[][] var5 = this.m$$BNP7G9EkmyB4zkprhplgwxEvFdVojn7z0J1FgK63nwUDVtqcZDnHZ7vKynG5Y45RnhtmaU2hcQ8g75lGyDgKoIAJO4whLnrXb;
      int var4 = var1;
      MioEnum0548 var3 = this;
      int var7 = var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
      float var6 = var10000;
      return ColorHelper.withAlpha(var6, var7);
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, float[][] var2) {
      int var3 = var1 >>> 24 & 0xFF;
      int var4 = var1 >>> 16 & 0xFF;
      int var5 = var1 >>> 8 & 0xFF;
      int var6 = var1 & 0xFF;
      long var10000 = (int)(var4 * var2[0][0] + var5 * var2[0][1] + var6 * var2[0][2]);
      short var13 = 255;
      byte var12 = 0;
      long var10 = var10000;
      int var7 = Math.clamp(var10, var12, var13);
      var10000 = (int)(var4 * var2[1][0] + var5 * var2[1][1] + var6 * var2[1][2]);
      short var17 = 255;
      byte var16 = 0;
      long var14 = var10000;
      int var8 = Math.clamp(var14, var16, var17);
      var10000 = (int)(var4 * var2[2][0] + var5 * var2[2][1] + var6 * var2[2][2]);
      short var21 = 255;
      byte var20 = 0;
      long var18 = var10000;
      int var9 = Math.clamp(var18, var20, var21);
      return var3 << 24 | var7 << 16 | var8 << 8 | var9;
   }

   // $VF: synthetic method
   private static MioEnum0548[] m$$p9GWRGChVaVpm5P6yRGtdlNKDcGtrJpifQ555svBWmWdYTSq8Mp9BqWhGQCZpy0fCBIoXgWD5yPDm3kjJ500p5IZDkwbRrCV2() {
      return new MioEnum0548[]{NORMAL, PROTANOPIA, DEUTERANOPIA, TRITANOPIA};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static class MioType0549 {
      public static final float[][] m$$g0LsaTTzOboPDSIvoFoPZp8GBaPWhZ0dd1b2YNVZIQczSimGuMlT6wXrTHeetDUXwUIDplaPdggjAWNxGW9ShtCpzUKf206nq;
      public static final float[][] m$$CBBSpqN6K6JbVBBQzBZz0sYqeZOGYG6uFI63T9F2b5ELUT8wGUbbBHsW1DL7htw4Qja1sGA19YjItLYWSDjAP3C73KjMFHLzb;
      public static final float[][] m$$VA9Ckp0PUqpro5JWP5mZjyfISkssWxnYQAUUcgRqkX2PkhxwHajpmUoaCaPHk01JCzPY8ATtvQGqANM44QNKw2InH2cZrLviM;
      private static int protectionSeed = -94694;
      private static final Object[] a;
      private static final String[] b;

      private static void a() {
         a[0] = "K\u001d\u0003L~\u001b@\u0012\u0012\u0003\u0016\u001bN\u001d\u0001";
         a[1] = int.class;
         b[1] = "java/lang/Integer";
         a[2] = float.class;
         b[2] = "java/lang/Float";
         a[3] = ",U1\u0010w\u0017\"\\v\u0018p\fo];Y[;6uz\u0011UN\u000e]ZNr?.TN\u001bP@ww{\u0016g)3\u0007h\t+\u0016#Cw+W=\u000fVy:\\7\u0003\u0007j\u0017\\7\u0019tx\u0017\u007f+2QK:_/\u0004GvES1\u0010Rt<TOsWw+(!5`U\u0011y\u001eue(0R\u001d\u0015\tZ0_";
         a[4] = long.class;
         b[4] = "java/lang/Long";
         a[5] = "o<al\u000e:d3p#o4o8ty";
         a[6] = "\u001cSM\u001333L\u000f\\|n0\t\"O\u0000t\n\u0012&J\u001bf*uQ\u001f\u00170(I\u000f_\u00104VL\u0012\u0017\u000ekl\u001c\u0010\u001e\u0004\u000f";
         a[7] = "M yB#\n\t+*P\u001d\"31\u0011k|\u001b\u0018*}` I\t\t\u001f~\")..$AxHJ\t'HlH.\tzZT+\u0006\u0017\u0010\u0007b)>\u0004)Q`\u00145w*\u0006S\u001d9.\u000f@Q\n.&\u001dfE\u000b(\u0019qpY\u00157v\"@o\u001eK\n'gM6\u0019p\u0011a]\u001b=\u000e0\u0003]\u0000\u0017\u0005\u0000:&A\f6zKf\u001aJu@\u0003,\u001bH7|]l\u001cLI";
      }

      static {
         Object[] var36 = new Object[]{
            "K\u001d\u0003L~\u001b@\u0012\u0012\u0003\u0016\u001bN\u001d\u0001",
            int.class,
            float.class,
            ",U1\u0010w\u0017\"\\v\u0018p\fo];Y[;6uz\u0011UN\u000e]ZNr?.TN\u001bP@ww{\u0016g)3\u0007h\t+\u0016#Cw+W=\u000fVy:\\7\u0003\u0007j\u0017\\7\u0019tx\u0017\u007f+2QK:_/\u0004GvES1\u0010Rt<TOsWw+(!5`U\u0011y\u001eue(0R\u001d\u0015\tZ0_",
            long.class,
            "o<al\u000e:d3p#o4o8ty",
            "\u001cSM\u001333L\u000f\\|n0\t\"O\u0000t\n\u0012&J\u001bf*uQ\u001f\u00170(I\u000f_\u00104VL\u0012\u0017\u000ekl\u001c\u0010\u001e\u0004\u000f",
            "M yB#\n\t+*P\u001d\"31\u0011k|\u001b\u0018*}` I\t\t\u001f~\")..$AxHJ\t'HlH.\tzZT+\u0006\u0017\u0010\u0007b)>\u0004)Q`\u00145w*\u0006S\u001d9.\u000f@Q\n.&\u001dfE\u000b(\u0019qpY\u00157v\"@o\u001eK\n'gM6\u0019p\u0011a]\u001b=\u000e0\u0003]\u0000\u0017\u0005\u0000:&A\f6zKf\u001aJu@\u0003,\u001bH7|]l\u001cLI"
         };
         a = var36;
         String[] var37 = new String[8];
         var37[1] = "java/lang/Integer";
         var37[2] = "java/lang/Float";
         var37[4] = "java/lang/Long";
         b = var37;
         long[] var38 = new long[]{
            41065L, 54169L, 4453L, 66211L, 49968L, 20145L, 344249003789938140L, -6914L, 41065L, 41064L, 49969L, 49969L, 42369L, 49970L, 45513L, 20647L, 49968L
         };
         long[] var0 = var38;
         long[] var39 = new long[]{
            -9008004634108986180L,
            3569666818872553929L,
            3098754890559328549L,
            -8556111182507000945L,
            8296642460859223106L,
            -698352149401339957L,
            8162242345679223996L,
            2312706478705279298L,
            7695569063458622530L,
            -6529423000951848953L,
            -1284765769254567917L,
            4870769185781524955L,
            -3039369624610144241L,
            2928891318220751846L,
            -6762123740638609376L,
            -6408316250932545589L,
            -8213042107463420165L,
            -5629505819062406912L,
            7487948838822948259L,
            3963661915447623701L,
            7550549459924095336L,
            8681419109967870863L,
            -2104904987200025062L,
            7511552724198828507L,
            1176503781954028518L,
            -5609175980957503506L,
            -4825908984173035512L,
            9070570585348313448L,
            4160010485732778155L,
            7137663483293728797L,
            -7722854731583848442L,
            -1888848140450459289L,
            2930618040534515432L,
            -8004402679788822357L,
            -4683096588527075315L,
            3277581136738062629L,
            7908086530642542600L,
            6707520110695444737L,
            5518710500917359049L,
            -1462680481639170023L,
            -7115277304607602624L,
            1967167898573078545L,
            2444671776755351552L,
            725392385507918146L,
            4372042919373176838L,
            2817106870928408591L,
            -922555523679835685L,
            2467363973163384848L,
            7855694855759800795L,
            7008128303833230755L,
            -4251466866498732025L,
            3652513391940993037L,
            -4131277018395635353L,
            -7875582345163965167L,
            858659984276751096L,
            2131188224251461631L,
            5656520061492928821L,
            -6040465146378190832L,
            7762379360086683905L,
            7212123510238347291L,
            -279341322839342010L,
            8632169681186258943L,
            579403594397680376L,
            -6839308649454632933L,
            7783832735927238677L,
            514367478097248275L,
            -6665193771946213351L,
            -423361033810214881L,
            -5043718329197214650L,
            4290491198355603456L,
            -9133370344332066805L,
            -8685097406357225752L,
            4029617748232372256L,
            3742989880213372939L,
            5565757695924891628L,
            10338748322151697L,
            -7054731395449026496L,
            -4986932505010503649L,
            7120955583770918929L
         };
         long[] var8 = var39;
         protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
            344249003789938140L
         );
         float[][] var10000 = new float[(
                  (int)(var0[16] - (protectionSeed >>> (int)var8[57] & (int)var8[61]) - (protectionSeed & (int)var8[55])) & (int)var8[55]
               )
               << (int)var8[47]
            | (int)(var0[8] - (protectionSeed >>> (int)var8[47] & (int)var8[55]) + (protectionSeed & (int)var8[55])) & (int)var8[55]][];
         float[] var10003 = new float[((int)var8[28] ^ protectionSeed & (int)var8[55]) - (protectionSeed >> (int)var8[47] & (int)var8[55])];
         int var18 = ((int)var8[4] ^ protectionSeed) >>> (protectionSeed & (int)var8[67])
            | ((int)var8[8] ^ protectionSeed) << (int)var8[14] - (protectionSeed & (int)var8[77]);
         var10003[0] = Float.intBitsToFloat(var18);
         int var19 = (~(((int)var8[24] >>> (int)var8[47] ^ protectionSeed & (int)var8[55]) & (int)var8[55]) + 1 & (int)var8[55]) << (int)var8[47]
            | ((int)var8[13] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) & (int)var8[55];
         var10003[1] = Float.intBitsToFloat(var19);
         var10003[(int)var8[58] - (protectionSeed & (int)var8[55]) + (protectionSeed >>> (int)var8[47] & (int)var8[55]) ^ protectionSeed] = 0.0F;
         var10000[0] = var10003;
         var10003 = new float[((int)(var0[4] - (protectionSeed & (int)var8[55])) ^ protectionSeed >>> (int)var8[47] & (int)var8[55] & (int)var8[55])
               << (int)var8[47]
            | (int)(var0[10] - (protectionSeed >>> (int)var8[47] & (int)var8[55])) ^ protectionSeed & (int)var8[55] & (int)var8[55]];
         int var20 = (int)var8[16] ^ -953399916 ^ 1491437746 ^ 1670783690;
         var10003[0] = Float.intBitsToFloat(var20);
         int var21 = ((int)var8[49] >>> ((int)var8[30] & (int)var8[9]) | (int)var8[18] << (int)var8[72] - ((int)var8[44] & (int)var8[50])) ^ protectionSeed;
         var10003[1] = Float.intBitsToFloat(var21);
         var10003[(
               ~((((int)var8[69] & (int)var8[55]) << (int)var8[47] | (int)var8[42] >>> (int)var8[47] & (int)var8[55]) - (1312091802 & (int)var8[55]))
                  ^ protectionSeed >>> (int)var8[47] & (int)var8[55]
            )
            - (protectionSeed & (int)var8[55])] = 0.0F;
         var10000[1] = var10003;
         int var10002 = ((int)(var0[2] - (protectionSeed & (int)var8[55])) & (int)var8[55]) << (int)var8[47]
            | (int)((protectionSeed >>> (int)var8[47] & (int)var8[55]) - var0[14]) & (int)var8[55];
         var10003 = new float[(
               (((int)var8[6] >>> 5 | (int)var8[0] << (int)var8[63]) ^ protectionSeed << (int)var8[50]) - (protectionSeed & (int)var8[55]) >>> (int)var8[73]
                  | (((int)var8[0] >>> 5 | (int)var8[0] << (int)var8[59]) ^ protectionSeed << (int)var8[50]) - (protectionSeed & (int)var8[55])
                     << (int)var8[19]
            )
            ^ protectionSeed >>> (int)var8[47]];
         var10003[0] = 0.0F;
         int var22 = (int)var8[56] ^ -953399916 ^ 1491437746 ^ 1670783690;
         var10003[1] = Float.intBitsToFloat(var22);
         int var10005 = (~(((int)var8[38] >>> (int)var8[47] ^ protectionSeed & (int)var8[55]) & (int)var8[55]) + 1 & (int)var8[55]) << (int)var8[47]
            | ((int)var8[1] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) & (int)var8[55];
         int var23 = ((int)(var0[15] - (protectionSeed & (int)var8[55])) & (int)var8[55]) << (int)var8[47]
            | (int)((protectionSeed >>> (int)var8[47] & (int)var8[55]) - var0[12]) & (int)var8[55];
         var10003[var10005] = Float.intBitsToFloat(var23);
         var10000[var10002] = var10003;
         m$$g0LsaTTzOboPDSIvoFoPZp8GBaPWhZ0dd1b2YNVZIQczSimGuMlT6wXrTHeetDUXwUIDplaPdggjAWNxGW9ShtCpzUKf206nq = var10000;
         var10000 = new float[(
               (((int)var8[0] >>> 5 | (int)var8[0] << (int)var8[59]) ^ protectionSeed << (int)var8[50]) - (protectionSeed & (int)var8[55]) >>> (int)var8[70]
                  | (((int)var8[0] >>> 5 | (int)var8[0] << (int)var8[59]) ^ protectionSeed << (int)var8[50]) - (protectionSeed & (int)var8[55])
                     << (int)var8[64]
            )
            ^ protectionSeed >>> (int)var8[47]][];
         var10003 = new float[((int)var8[33] ^ protectionSeed & (int)var8[55]) - (protectionSeed >> (int)var8[47] & (int)var8[55])];
         int var24 = (int)var8[74] ^ -953399916 ^ 1491437746 ^ 1670783690;
         var10003[0] = Float.intBitsToFloat(var24);
         int var25 = (((int)var8[53] ^ -765643857) >>> 3 | ((int)var8[75] ^ -765643857) << (int)var8[29]) ^ -382821929;
         var10003[1] = Float.intBitsToFloat(var25);
         var10003[((int)(var0[4] - (protectionSeed >>> (int)var8[47] & (int)var8[55]) - (protectionSeed & (int)var8[55])) & (int)var8[55]) << (int)var8[47]
            | (int)(var0[9] - (protectionSeed >>> (int)var8[47] & (int)var8[55]) + (protectionSeed & (int)var8[55])) & (int)var8[55]] = 0.0F;
         var10000[0] = var10003;
         var10003 = new float[(int)var8[17] - (protectionSeed & (int)var8[55]) + (protectionSeed >>> (int)var8[47] & (int)var8[55]) ^ protectionSeed];
         int var26 = (~(((int)var8[62] >>> (int)var8[47] ^ protectionSeed & (int)var8[55]) & (int)var8[55]) + 1 & (int)var8[55]) << (int)var8[47]
            | ((int)var8[54] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) & (int)var8[55];
         var10003[0] = Float.intBitsToFloat(var26);
         int var27 = (
               (((int)var8[43] >>> (int)var8[50] | (int)var8[7] << (int)var8[66]) ^ -1906799832) - (protectionSeed & (int)var8[55]) >>> (int)var8[34]
                  | (((int)var8[7] >>> (int)var8[50] | (int)var8[7] << (int)var8[39]) ^ -1906799832) - (protectionSeed & (int)var8[55]) << (int)var8[10]
            )
            ^ protectionSeed >>> (int)var8[36];
         var10003[1] = Float.intBitsToFloat(var27);
         var10003[((int)var8[52] >>> (int)var8[47] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) << (int)var8[47]
            | ((int)var8[31] & (int)var8[55]) - (protectionSeed & (int)var8[55]) & (int)var8[55]] = 0.0F;
         var10000[1] = var10003;
         var10002 = (int)var8[25] ^ -953399916 ^ 1491437746 ^ 1670783690;
         var10003 = new float[((int)(var0[4] - (protectionSeed >>> (int)var8[47] & (int)var8[55]) - (protectionSeed & (int)var8[55])) & (int)var8[55])
               << (int)var8[47]
            | (int)(var0[0] - (protectionSeed >>> (int)var8[47] & (int)var8[55]) + (protectionSeed & (int)var8[55])) & (int)var8[55]];
         var10003[0] = 0.0F;
         int var28 = (
               (((int)var8[40] >>> (int)var8[41] | (int)var8[76] << (int)var8[12]) ^ protectionSeed) - (protectionSeed & (int)var8[55]) << (int)var8[50]
                  | (((int)var8[76] >>> (int)var8[78] | (int)var8[76] << (int)var8[45]) ^ protectionSeed) - (protectionSeed & (int)var8[55]) >>> (int)var8[39]
            )
            ^ protectionSeed << (int)var8[26];
         var10003[1] = Float.intBitsToFloat(var28);
         var10005 = (int)var8[37] - (protectionSeed & (int)var8[55]) + (protectionSeed >>> (int)var8[47] & (int)var8[55]) ^ protectionSeed;
         int var29 = (
               (((int)var8[71] >>> (int)var8[50] | (int)var8[32] << (int)var8[39]) ^ -1906799832) - (protectionSeed & (int)var8[55]) >>> (int)var8[51]
                  | (((int)var8[32] >>> (int)var8[50] | (int)var8[32] << (int)var8[39]) ^ -1906799832) - (protectionSeed & (int)var8[55]) << (int)var8[65]
            )
            ^ protectionSeed >>> (int)var8[26];
         var10003[var10005] = Float.intBitsToFloat(var29);
         var10000[var10002] = var10003;
         m$$CBBSpqN6K6JbVBBQzBZz0sYqeZOGYG6uFI63T9F2b5ELUT8wGUbbBHsW1DL7htw4Qja1sGA19YjItLYWSDjAP3C73KjMFHLzb = var10000;
         var10000 = new float[((int)var8[20] >>> (int)var8[47] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) << (int)var8[47]
            | ((int)var8[27] & (int)var8[55]) - (protectionSeed & (int)var8[55]) & (int)var8[55]][];
         var10003 = new float[((int)(var0[4] - (protectionSeed & (int)var8[55])) ^ protectionSeed >>> (int)var8[47] & (int)var8[55] & (int)var8[55])
               << (int)var8[47]
            | (int)(var0[11] - (protectionSeed >>> (int)var8[47] & (int)var8[55])) ^ protectionSeed & (int)var8[55] & (int)var8[55]];
         int var30 = ((int)(var0[3] - (protectionSeed >>> (int)var8[47] & (int)var8[55]) - (protectionSeed & (int)var8[55])) & (int)var8[55]) << (int)var8[47]
            | (int)(var0[1] - (protectionSeed >>> (int)var8[47] & (int)var8[55]) + (protectionSeed & (int)var8[55])) & (int)var8[55];
         var10003[0] = Float.intBitsToFloat(var30);
         int var31 = ((int)(var0[5] - (protectionSeed & (int)var8[55])) & (int)var8[55]) << (int)var8[47]
            | (int)((protectionSeed >>> (int)var8[47] & (int)var8[55]) - var0[7]) & (int)var8[55];
         var10003[1] = Float.intBitsToFloat(var31);
         var10003[(
               (((int)var8[23] >>> (int)var8[50] | (int)var8[46] << (int)var8[39]) ^ -1906799832) - (protectionSeed & (int)var8[55]) >>> (int)var8[51]
                  | (((int)var8[46] >>> (int)var8[50] | (int)var8[46] << (int)var8[39]) ^ -1906799832) - (protectionSeed & (int)var8[55]) << (int)var8[65]
            )
            ^ protectionSeed >>> (int)var8[26]] = 0.0F;
         var10000[0] = var10003;
         var10003 = new float[((int)(var0[4] - (protectionSeed & (int)var8[55])) ^ protectionSeed >>> (int)var8[47] & (int)var8[55] & (int)var8[55])
               << (int)var8[47]
            | (int)(var0[11] - (protectionSeed >>> (int)var8[47] & (int)var8[55])) ^ protectionSeed & (int)var8[55] & (int)var8[55]];
         var10003[0] = 0.0F;
         int var32 = (~(((int)var8[13] >>> (int)var8[47] ^ protectionSeed & (int)var8[55]) & (int)var8[55]) + 1 & (int)var8[55]) << (int)var8[47]
            | ((int)var8[13] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) & (int)var8[55];
         var10003[1] = Float.intBitsToFloat(var32);
         var10005 = ((int)(var0[4] - (protectionSeed & (int)var8[55])) ^ protectionSeed >>> (int)var8[47] & (int)var8[55] & (int)var8[55]) << (int)var8[47]
            | (int)(var0[13] - (protectionSeed >>> (int)var8[47] & (int)var8[55])) ^ protectionSeed & (int)var8[55] & (int)var8[55];
         int var33 = (
               (((int)var8[68] >>> (int)var8[78] | (int)var8[60] << (int)var8[45]) ^ protectionSeed) - (protectionSeed & (int)var8[55]) << (int)var8[50]
                  | (((int)var8[60] >>> (int)var8[78] | (int)var8[60] << (int)var8[45]) ^ protectionSeed) - (protectionSeed & (int)var8[55]) >>> (int)var8[39]
            )
            ^ protectionSeed << (int)var8[26];
         var10003[var10005] = Float.intBitsToFloat(var33);
         var10000[1] = var10003;
         var10002 = ((int)var8[2] ^ protectionSeed) >>> (protectionSeed & (int)var8[77])
            | ((int)var8[35] ^ protectionSeed) << (int)var8[72] - (protectionSeed & (int)var8[77]);
         var10003 = new float[(
               (((int)var8[48] >>> (int)var8[50] | (int)var8[11] << (int)var8[39]) ^ -1906799832) - (protectionSeed & (int)var8[55]) >>> (int)var8[51]
                  | (((int)var8[11] >>> (int)var8[50] | (int)var8[11] << (int)var8[39]) ^ -1906799832) - (protectionSeed & (int)var8[55]) << (int)var8[65]
            )
            ^ protectionSeed >>> (int)var8[26]];
         var10003[0] = 0.0F;
         int var34 = (
               (((int)var8[3] >>> 5 | (int)var8[21] << (int)var8[59]) ^ protectionSeed << (int)var8[50]) - (protectionSeed & (int)var8[55]) >>> (int)var8[70]
                  | (((int)var8[21] >>> 5 | (int)var8[21] << (int)var8[59]) ^ protectionSeed << (int)var8[50]) - (protectionSeed & (int)var8[55])
                     << (int)var8[64]
            )
            ^ protectionSeed >>> (int)var8[47];
         var10003[1] = Float.intBitsToFloat(var34);
         var10005 = (~(((int)var8[1] >>> (int)var8[47] ^ protectionSeed & (int)var8[55]) & (int)var8[55]) + 1 & (int)var8[55]) << (int)var8[47]
            | ((int)var8[1] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) & (int)var8[55];
         int var35 = ((int)var8[5] >>> (int)var8[47] & (int)var8[55] ^ protectionSeed >>> (int)var8[47] & (int)var8[55]) << (int)var8[47]
            | ((int)var8[15] & (int)var8[55]) - (protectionSeed & (int)var8[55]) & (int)var8[55];
         var10003[var10005] = Float.intBitsToFloat(var35);
         var10000[var10002] = var10003;
         m$$VA9Ckp0PUqpro5JWP5mZjyfISkssWxnYQAUUcgRqkX2PkhxwHajpmUoaCaPHk01JCzPY8ATtvQGqANM44QNKw2InH2cZrLviM = var10000;
      }
   }
}
