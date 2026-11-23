package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.CollisionView;
import net.minecraft.world.RegistryWorldView;
import org.joml.Vector3d;

public final class MioType0700 implements MioContract1416 {
   private static final float m$$C9FaPwmELDqDtdrYJINLpOUBisg8Nj1oYdm186fM7eV91d5uoZpSwKItzzJUxAr5P8WyYidpx6M518I1ZBzjv7GOn4TyWBbAT = -0.0784F;
   private static final float m$$4GENc8aj8WPjyy2Z7v2hawRMzRu5yfNpEhtEipjwkxDa6iBLqzxBSrVU4ZUI2Qd6btywekWllalgaiKtpQnIKj4LP1bGmllCC = MioType0993.m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE;
   private static final float m$$wvMgsAA9rKNcE8dSqxuEHLUAfY9U9UDjxz0qDbZlX7pWHyTMKzVPFFH4XD0tb3a76AVGlbteV2MNiuYfK4XVFkME2N1D7jLia = m$$4GENc8aj8WPjyy2Z7v2hawRMzRu5yfNpEhtEipjwkxDa6iBLqzxBSrVU4ZUI2Qd6btywekWllalgaiKtpQnIKj4LP1bGmllCC
      * 0.3F;
   private static final float m$$h5vJlvXHPrPTBPOSGiGqG3HGaXvcUL1NmPyngauczzxfMwe1wHIoeSbwOEWiFs1m5w8Q4Osw7JjBdq875NQ5p8YtXMvCIOfFa;
   private static final float m$$Kaw4NquxX8Q7i7Mxf5Esepvq7EUvVlX4UVYnrxYL7HDQVpqyHbkCs6HJPGQj8JikZO7Dz2XaAdI0SdmyyqYKFprNfvj2vnAkI = 1.8F;
   private static final double m$$ZI88o7F1e5FvSppes6AJRol4nSzs5s8FPB1LBJLgRKv5V4d4xMBge0aycxil5kr9OL5dN3cS4sGbYGvjEa3kMJpoAtPH276LW = 0.54;
   private static final double m$$W6yAqq7NUF8FZxCu6GZoWG1N6bXkli5SFNdKPs3sWLMG54qBaj3dQ9npgiNmpqh1RPknXlFhxgrseTogidNXaQShc4zMQSsxV = 0.98;
   private static final int m$$TWnFo1GwXD7dpKBTx2bKCiW7Nxw9pWljVaaI34mAoTRKOWzrQ9g8LGNTlCDElcAiH23ptE47MZmfweWuPF4g6LpQfkorZ15v9 = 10;
   private static final int m$$58so3kbFYLqzdYIjBgwIUyEDau6GLpQOqmCEjyCYISByKkRPcKJPCPJalIk4PxcKmK6ahpwBZOp4I6y32FTLiB3j8eEfJfUvX = 20;
   private static final double m$$76t3hTU6pBcpmvxOTDKoYuEioZtINmXqOdNh0rJU6tcr71qqiWTpOKJuhh8tN35CvNbYVkTV1t4pavthVslRjwHvWH2LTp2jm = 0.15;
   private final PlayerEntity m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
   private final MioType0047 m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr = new MioType0047(10);
   private final List m$$BIiRp6fCRXmyJIuveZiQBy93THAJ6fNgKmhacqpCQRfgiKTYRknTrYLQjNrXIv8TUr8g0XElOMfNg6nyboYGCLvpy3PAdyDS4 = new ArrayList();
   private final Vector3d m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk = new Vector3d(0.0);
   private final Vector3d m$$Cf2ptpjarn5HJwiBfkqLxmjIH8MsWWR6HVLNPlm9MCOfrBHrNM9cudrYyELnTiuOrGaN5wmENCsO5xT5aPnEzZm5dHHVYWSck = new Vector3d(0.0);
   private static int protectionSeed = -1867777824;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0700(PlayerEntity var1) {
      this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO = var1;
   }

   public void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      synchronized (this.m$$BIiRp6fCRXmyJIuveZiQBy93THAJ6fNgKmhacqpCQRfgiKTYRknTrYLQjNrXIv8TUr8g0XElOMfNg6nyboYGCLvpy3PAdyDS4) {
         Vector3d var10000 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
         PlayerEntity var29 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
         double var10001 = ((Entity)var29).getX();
         PlayerEntity var30 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
         double var10002 = ((Entity)var30).getY();
         PlayerEntity var31 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
         double var37 = ((Entity)var31).getZ();
         double var35 = var10002;
         double var33 = var10001;
         Vector3d var32 = var10000;
         var32.set(var33, var35, var37);
         if (!this.m$$Cf2ptpjarn5HJwiBfkqLxmjIH8MsWWR6HVLNPlm9MCOfrBHrNM9cudrYyELnTiuOrGaN5wmENCsO5xT5aPnEzZm5dHHVYWSck
            .equals(this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk)) {
            Vector3d var40 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
            Vector3d var39 = this.m$$Cf2ptpjarn5HJwiBfkqLxmjIH8MsWWR6HVLNPlm9MCOfrBHrNM9cudrYyELnTiuOrGaN5wmENCsO5xT5aPnEzZm5dHHVYWSck;
            var39.set(var40);
            List var41 = this.m$$BIiRp6fCRXmyJIuveZiQBy93THAJ6fNgKmhacqpCQRfgiKTYRknTrYLQjNrXIv8TUr8g0XElOMfNg6nyboYGCLvpy3PAdyDS4;
            var41.clear();
            double var47 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO.lastZ;
            double var45 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO.lastY;
            double var43 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO.lastX;
            Vector3d var42 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
            var42.sub(var43, var45, var47);
            int var50 = ((-653488223 + var1 >>> 15 | -653488223 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            MioType0047 var49 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
            double var187;
            if (var49.isEmpty(var50)) {
               var187 = 0.0;
            } else {
               double var188 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x;
               MioType0047 var199 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
               int var51 = -118672180;
               int var208 = (Integer.reverseBytes(var51) ^ var1 - 37) + 43 << 16;
               int var52 = -118672180;
               int var53 = (var208 | (Integer.reverseBytes(var52) ^ var1 - 37) + 43 >>> 16) ^ -1867777783;
               int var55 = Integer.reverse(var53) - 37;
               MioType0047 var54 = var199;
               MioType0757 var56 = var54.m$$AtKtZEzyDG4RY3ifCY936bNtvyqEmSm4i7wfqxH23wo7DXmxHzJgyVfMkH4i5LxD1ZH9lNdILG0iJcMpPX2oXB8Xu4Jk4R7iA(var55);
               var187 = var188 - var56.a();
            }

            double var3 = var187;
            int var58 = (-1850059802 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
            MioType0047 var57 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
            double var189;
            if (var57.isEmpty(var58)) {
               var189 = 0.0;
            } else {
               double var190 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z;
               int var60 = (-2119531452 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
               MioType0047 var59 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
               MioType0757 var61 = var59.m$$AtKtZEzyDG4RY3ifCY936bNtvyqEmSm4i7wfqxH23wo7DXmxHzJgyVfMkH4i5LxD1ZH9lNdILG0iJcMpPX2oXB8Xu4Jk4R7iA(var60);
               var189 = var190 - var61.c();
            }

            double var5 = var189;
            double var7 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
            MioType0047 var191 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
            double var10003 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x;
            double var10004 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
            double var10005 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z;
            PlayerEntity var62 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
            boolean var10008 = MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               (LivingEntity)var62
            );
            PlayerEntity var63 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
            boolean var10009 = ((Entity)var63).isSneaking();
            PlayerEntity var64 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
            MioType0757 var66 = new MioType0757(var10003, var10004, var10005, var3, var5, var10008, var10009, ((LivingEntity)var64).isGliding());
            MioType0047 var65 = var191;
            var65.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var66);
            var10000 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
            MioType0047 var200 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
            ToDoubleFunction<MioType0757> lambdaLocal68 = MioType0757::a;
            MioType0047 var67 = var200;
            var10001 = var67.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal68);
            MioType0047 var210 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
            ToDoubleFunction<MioType0757> lambdaLocal70 = MioType0757::c;
            MioType0047 var69 = var210;
            double var76 = var69.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal70);
            double var74 = var7;
            double var72 = var10001;
            Vector3d var71 = var10000;
            var71.set(var72, var74, var76);
            PlayerEntity var78 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
            double var193;
            if (((LivingEntity)var78).isGliding()) {
               long var79 = 4610785298287165440L;
               var193 = 1.8F;
            } else {
               var193 = m$$h5vJlvXHPrPTBPOSGiGqG3HGaXvcUL1NmPyngauczzxfMwe1wHIoeSbwOEWiFs1m5w8Q4Osw7JjBdq875NQ5p8YtXMvCIOfFa;
            }

            double var9 = var193;
            PlayerEntity var81 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
            double var11 = ((Entity)var81).isSneaking()
               ? m$$wvMgsAA9rKNcE8dSqxuEHLUAfY9U9UDjxz0qDbZlX7pWHyTMKzVPFFH4XD0tb3a76AVGlbteV2MNiuYfK4XVFkME2N1D7jLia
               : m$$4GENc8aj8WPjyy2Z7v2hawRMzRu5yfNpEhtEipjwkxDa6iBLqzxBSrVU4ZUI2Qd6btywekWllalgaiKtpQnIKj4LP1bGmllCC;
            double var84 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z;
            double var82 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x;
            double var13 = Math.hypot(var82, var84);
            long var86 = 4547007122018943789L;
            if (var13 > 1.0E-4) {
               double var92 = var9;
               double var90 = var11;
               double var88 = var13;
               double var15 = MathHelper.clamp(var88, var90, var92);
               var10001 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x / var13 * var15;
               double var99 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z / var13 * var15;
               double var97 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
               double var95 = var10001;
               Vector3d var94 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
               var94.set(var95, var97, var99);
            } else {
               double var106 = 0.0;
               double var104 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
               double var102 = 0.0;
               Vector3d var101 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
               var101.set(var102, var104, var106);
            }

            PlayerEntity var108 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
            if (MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var108)
               && this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y > 0.0) {
               long var109 = -4633058300752035840L;
               this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y = -0.0784F;
            }

            int var112 = (int)(636647302L ^ var1 >>> 8);
            PlayerEntity var111 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
            Box var186 = MioType0725.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               (LivingEntity)var111, var112
            );
            long var113 = 4547007122018943789L;
            if (var13 < 1.0E-4) {
               double var115 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
               double var194 = Math.abs(var115);
               long var117 = 4576918229304087675L;
               if (var194 < 0.01) {
                  List var198 = this.m$$BIiRp6fCRXmyJIuveZiQBy93THAJ6fNgKmhacqpCQRfgiKTYRknTrYLQjNrXIv8TUr8g0XElOMfNg6nyboYGCLvpy3PAdyDS4;
                  int var207 = (-472384038 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
                  Box var120 = var186;
                  int var119 = var207;
                  List var122 = Collections.nCopies(var119, var120);
                  List var121 = var198;
                  var121.addAll(var122);
                  return;
               }
            }

            MioType0047 var195 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
            ToDoubleFunction<MioType0757> lambdaLocal124 = MioType0757::d;
            MioType0047 var123 = var195;
            double var16 = var123.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal124);
            MioType0047 var196 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
            ToDoubleFunction<MioType0757> lambdaLocal126 = MioType0757::e;
            MioType0047 var125 = var196;
            double var18 = var125.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal126);

            for (int var20 = 0; var20 < (1306467046 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1118823296; var20++) {
               PlayerEntity var203 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
               long var127 = -4646453807550688133L;
               double var134 = 0.0;
               double var132 = -0.01;
               double var130 = 0.0;
               Box var129 = var186;
               Box var138 = var129.offset(var130, var132, var134);
               PlayerEntity var137 = var203;
               MioType0700 var136 = this;
               boolean var21 = var136.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var137, var138);
               double var197;
               if (var21) {
                  long var139 = 4603039107142836552L;
                  var197 = 0.54;
               } else {
                  long var141 = 4607002274814922588L;
                  var197 = 0.98;
               }

               double var22 = var197;
               long var143 = 4607182418800017408L;
               var10002 = var20;
               long var145 = 4594572339843380019L;
               double var149 = 1.0 - var10002 * 0.15;
               double var147 = 0.0;
               double var24 = Math.max(var147, var149);
               var10001 = (this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x + var16 * var24) * var22;
               double var156 = (this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z + var18 * var24)
                  * var22;
               double var154 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
               double var152 = var10001;
               Vector3d var151 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
               var151.set(var152, var154, var156);
               double var160 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z;
               double var158 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x;
               double var26 = Math.hypot(var158, var160);
               if (var26 > var9) {
                  var10001 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x / var26 * var9;
                  double var167 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z / var26 * var9;
                  double var165 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
                  double var163 = var10001;
                  Vector3d var162 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk;
                  var162.set(var163, var165, var167);
               }

               if (var21) {
                  long var169 = -4633058300752035840L;
                  var10001 = -0.0784F;
               } else {
                  int var174 = -109122028 - (1867777823 | var1) ^ var1 >>> 1;
                  double var172 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
                  MioType0700 var171 = this;
                  var10001 = var171.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var172, var174);
               }

               this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y = var10001;
               double var181 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.z;
               double var179 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.y;
               double var177 = this.m$$bON0XDtk15F4B5ml43KbzCpsBiNjywNfqzBff280YgNXcz9Mc7LrRBxhLyh3aASjRaD4RH1ebqLqEW2rizssOOUp2OC6gS6Hk.x;
               Box var176 = var186;
               MioType0700 var175 = this;
               var186 = var175.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var176, var177, var179, var181
               );
               Box var184 = var186;
               List var183 = this.m$$BIiRp6fCRXmyJIuveZiQBy93THAJ6fNgKmhacqpCQRfgiKTYRknTrYLQjNrXIv8TUr8g0XElOMfNg6nyboYGCLvpy3PAdyDS4;
               var183.add(var184);
            }
         }
      }
   }

   public void reset(int var1) {
      int var3 = -1375825104;
      MioType0047 var2 = this.m$$XeRf8EMFH74gwVGOHLUZ4Kz2tf5reuVs8VYCiVei3sftdqkQbYn4PsBN2UHQIYtRRJxKuROixNMTGdqNVFrkEfVEIkkrFEjOr;
      var2.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(var3);
   }

   private double m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(double var1, int var3) {
      PlayerEntity var4 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
      double var10000;
      if (((LivingEntity)var4).isGliding()) {
         var10000 = var1;
      } else {
         long var5 = 4590429028186199163L;
         var10000 = var1 - 0.08;
         long var7 = 4607002274814922588L;
         var10000 *= 0.98;
      }

      return var10000;
   }

   private Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Box var1, double var2, double var4, double var6
   ) {
      ClientWorld var10002 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      PlayerEntity var10003 = this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO;
      double var14 = var6;
      double var12 = var4;
      double var10 = var2;
      Box var9 = var1;
      Box var18 = var9.stretch(var10, var12, var14);
      PlayerEntity var17 = var10003;
      ClientWorld var16 = var10002;
      ArrayList var8 = new ArrayList(((RegistryWorldView)var16).getEntityCollisions((Entity)var17, var18));
      double var24 = var6;
      double var22 = var4;
      double var20 = var2;
      Box var19 = var1;
      List var27 = Entity.findCollisionsForMovement(
         this.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world,
         var8,
         var19.stretch(var20, var22, var24)
      );
      ArrayList var26 = var8;
      var26.addAll(var27);
      double var34 = var6;
      double var32 = var4;
      double var30 = var2;
      ArrayList var29 = var8;
      Box var28 = var1;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29, var30, var32, var34);
   }

   private static Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Box var0, List var1, double var2, double var4, double var6
   ) {
      List var10 = var1;
      if (var10.isEmpty()) {
         double var16 = var6;
         double var14 = var4;
         double var12 = var2;
         Box var11 = var0;
         return var11.offset(var12, var14, var16);
      }

      Box var8 = var0;
      if (var4 != 0.0) {
         double var21 = var4;
         List var20 = var1;
         Box var19 = var0;
         Axis var18 = Axis.Y;
         var4 = VoxelShapes.calculateMaxOffset(var18, var19, var20, var21);
         if (var4 != 0.0) {
            double var28 = 0.0;
            double var26 = var4;
            double var24 = 0.0;
            Box var23 = var0;
            var0 = var23.offset(var24, var26, var28);
         }
      }

      double var30 = var2;
      double var10000 = Math.abs(var30);
      double var32 = var6;
      boolean var9 = var10000 < Math.abs(var32);
      if (var9 && var6 != 0.0) {
         double var37 = var6;
         List var36 = var1;
         Box var35 = var0;
         Axis var34 = Axis.Z;
         var6 = VoxelShapes.calculateMaxOffset(var34, var35, var36, var37);
         if (var6 != 0.0) {
            double var44 = var6;
            double var42 = 0.0;
            double var40 = 0.0;
            Box var39 = var0;
            var0 = var39.offset(var40, var42, var44);
         }
      }

      if (var2 != 0.0) {
         double var49 = var2;
         List var48 = var1;
         Box var47 = var0;
         Axis var46 = Axis.X;
         var2 = VoxelShapes.calculateMaxOffset(var46, var47, var48, var49);
         if (!var9 && var2 != 0.0) {
            double var56 = 0.0;
            double var54 = 0.0;
            double var52 = var2;
            Box var51 = var0;
            var0 = var51.offset(var52, var54, var56);
         }
      }

      if (!var9 && var6 != 0.0) {
         double var61 = var6;
         List var60 = var1;
         Box var59 = var0;
         Axis var58 = Axis.Z;
         var6 = VoxelShapes.calculateMaxOffset(var58, var59, var60, var61);
      }

      double var68 = var6;
      double var66 = var4;
      double var64 = var2;
      Box var63 = var8;
      return var63.offset(var64, var66, var68);
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerEntity var1, Box var2) {
      Box var5 = var2;
      PlayerEntity var4 = var1;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var6 = ((CollisionView)var3).getBlockCollisions((Entity)var4, var5);
      Iterator var7 = var6.iterator();
      return var7.hasNext();
   }

   public synchronized List m$$JIiBvp9yW3zcIwmsnGmylVmfRlnnZelLV0f1fiL2t1WuXnezXEfgaUV8qijjO8DKOYDdpI17vZmNm4oh8IzOzD7C6FjWntPcC(int var1) {
      return this.m$$BIiRp6fCRXmyJIuveZiQBy93THAJ6fNgKmhacqpCQRfgiKTYRknTrYLQjNrXIv8TUr8g0XElOMfNg6nyboYGCLvpy3PAdyDS4;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "0@l9&k0@{e*d*\u000b{{*q-z)!~5";
      g[1] = boolean.class;
      h[1] = "java/lang/Boolean";
      g[2] = "HuH%* CzYj@#WvR!";
      g[3] = long.class;
      h[3] = "java/lang/Long";
      g[4] = double.class;
      h[4] = "java/lang/Double";
      g[5] = "\u0018+\u0004]\to\u0013$\u0015\u0012ao\u001d+\u0006";
      g[6] = int.class;
      h[6] = "java/lang/Integer";
      g[7] = float.class;
      h[7] = "java/lang/Float";
      g[8] = ";bZ6mB5k\u001d>jYxjP\u007fAn!B\u00117O\u001b\u0019j1hhj9c%=J\u0015`@\u00100}|$0\u0003/1C4t\u001c\rMh\u0018a\u0012\u001cFb\u00140\u00011Fb\u000eC\u00131e~%f \u001cEz\u0013p\u001dcId\u0007e\u001f\u001aN\u001ad`\u001c\r2t\"W>7cKbRC\u0016HH\u0002>1\u0016E";
      g[9] = "2V|Q\u0000\r2Vk\r\f\u0002(\u001dk\u0013\f\u0017/l>LU";
      g[10] = "6#z\u001fe%6#mCi*,hm]i?+\u0019?\u00031{";
      g[11] = "$CP8Q\u0013$CGd]\u001c>\bGz]\t9y\u0016%\u0004";
      g[12] = "\u0015wP.D\u0016\u001exAa#\u000e\u001adG-\u0006\u001f";
      g[13] = "pi\u000e\u0015r\u0016na\u0014Z\u0015\u0017\u007fz\u0019\u00003\u0011";
      g[14] = "D>e5@<Z6\u007fz\" ]+";
      g[15] = "\\\u0016VP\u001f0R\u001f\u0011X\u0018+\u001f\u001e\\\u00199\rw\u001d\u0014XB\u0006b<\u0011t\u001e\u0010A)\b{\u001c\u000bI;J\u000f3\u000bC\u00122Z\u001cn{\u0002!\u007f\u00033\u0001\u001c=u5\u001aZ\u0003.o.5S\u0018-\f\u0004+}F<r\u0018\u0017\t?\u000fgA'H\u0011\u0011{9\f}!\u0017t5k\b79y\u0012+cJ\u0016W\u00033`!\u0014Y\u0014";
      g[16] = ":W\u001eb\u0000d$_\u0004-m~<Z\r`Zx?X";
      g[17] = "(g\u001d\u0016G}(g\nJKr2,\nTKg5][\r\u0013";
      g[18] = ":[*G9\u0013:[=\u001b5\u001c \u0010=\u00055\t'alZaJp]2\b'\t\u000b\fm\\e";
      g[19] = "PK6/|\u0016[D'`\u001f\u001bNB";
      g[20] = "O1GPIqM/\u000e(F}T,RMG";
      g[21] = "l79N.;n)p6!7w*,S 7";
      g[22] = " T%)h).]b!o2c\\/`1!zh|\u0007[\"yt<sKryz~\u0014bw\fw}\u0010G\u0017&bB\u000fj7.Ba\u00050 %\\A+u\u0013\u0006X=\u001eu\b;KY\u0006c%x\u0001Qtm-\u001a\u0006O\u0001f\u0015\u001cPEuF!xeg\u0006Y%\u0004P~\u001cM\u0012!d2&f!\"xR-P";
      g[23] = "->\u000b8<A#7L0;Zn6\u0001q\u0004H7\u001f\\\u0013d\u001b\u0003*g<\u0018d\u00024|\u0000,B*\u000eG,'D3(h99\u0017./M9\u0006Aq=I\u0004>Xq=}4a@w\u0018\u001cg\u0019T)7\u001d\u00176H\u0007\u000em0,\u007f\u001a(\u001c?\u0013\u001c)\u0015n=\u0004e\"\u0001\u0012\u00018B\u00189`1'@\u0015\"\u00136<";
      g[24] = "TaE=\rzTaRa\u0001uN*R\u007f\u0001`I[\u0002&S!";
      g[25] = "%B\u00002\u0013f.M\u0011}rh%F\u0015'";
      g[26] = "j\u000e\u001a\f4Xd\u0007]\u00043C)\u0006\u0010E\bn7\nQ75[B3~\u0011\u0016Pi\u0007p)\u0012UJ'p/\rR^Y}\u0014\u001c}C:r\",U}\u0005\u0002\u0019\u0019U>^nY4BT\u0006BX/Pn\u0003qV\u000b}V_\u007fSnyb\u0005B%\u000boA\u001cD#6\u0002>!N$ete\u0002\u0002\u0004mTm$\u0006\r\u0017";
      g[27] = "[\u0019}\ntU[\u0019jVxZARjHxOF#8\u0017)\u0005";
      g[28] = void.class;
      h[28] = "java/lang/Void";
      g[29] = "\u001b\u001d\u0010\u001e` \u0005\u0015\nQ( \u001f\u001f\u0012\u0016!;_(\t;! \u0013\u0010\u00039;;\u0012\b\u000f\u0010 ";
      g[30] = "\u0007?//(o\f0>`Om\u0019;>+t";
      g[31] = "1\u0014^>@$?\u001d\u00196G?r\u001cTwy\u000fk3!\u0005f9\u0013\u0019A>\\\"\u001a\t\u001abO\u001a4<A'\\24A\u0012\u001dz3\rF\t Q\u001f%=#?ey\u0006\u0019C\u0002e8(8;\u0019D2\u001a\u00105\u001dq9,\bC\u000bH\u000f\u001b\u0012 \u0015c\r$\u0013E\u000bC\u001c\u0005@%2B/?&\"\u0000k\u0005/F\u0016\u001eG";
      g[32] = ";e\u001dZyZ%m\u0007\u0015\u0014@=h\u000eX#F>j\u0018";
      g[33] = "yc\u0001TR\u0007+wZ\b+\u0000yuc_P\u0011j0\u0006HV\u0018n\t\u000eXI\u001dmu\\L\u0012A\u0014";
      g[34] = "\u001b\u0014\u001b\u0000K\u0002[\rO\u001a5ZH\u0018\u0017\fYh\u001f\\GR\u000f?\u001b\u0015\u0006S\u000f\u0007\u001c\u0018\u0006\r5\u0000C\u000bOPLV]\r\u0019k\u0005RW\u001aL\u0012\fAAXw";
      g[35] = "U\u0010\fUoST\u0000\u001a\u0013\u001e\u000f\u0017@7S]\u0016i!\f^R%\u00076/\u0014\u007f\u0004p=O\u0014 \u0000}\u0010\u0000^g'^7\u001b\u0013\u007fUD\u0002\u0007_^P\u0000\u0013\u0019\u0010R:^\u001c>]\\\u0005J2\u0010j}*\u0007\rCkn&\u0002>>\u001ez,W-:`&\u000by\u0007;WF:\u0001\u000b.e.:FP<L\"0\u0004\r7/\"ZA\u000fOU}[J\f~@~ZJ\u0005\u0015Sl\u0005\u0001l";
      g[36] = "=C\u0005S\u0016q;C\u001eV/,0V\u0015SC\u001ed\u0017N\t\u0017If\u0011\u0010QKy?S\u001fW/rfO\u0010P\u001f+$@\u00164\u0014r8O\u0011\u0004M07Iu\u000f\u0014,8NEVV#>*";
      g[37] = "\u001cW2o\u0007\u0019\u0013G lf\u0001AI\\q\u001d\u0010\u0010H j\u001e\tS%e{\b\u000fM_fi\u0016\u0015-";
      g[38] = "\u0010\u0014N\u001f\u0011z[\u0003F\u0017puM\u001ao\f\fow\u0001k\t\u0017}Wf\u0019]\nw\u001a\u001cF\\\u0001t+Z[\\\n~H\u0004W\u001c\u0000\u0014";
      g[39] = ")r,)i\b/)|*\u0006\f/kM/=\u0000 t}v\u007f\u000f&\u0010v/c\u0000! /ml\u0006E";
      g[40] = "\n\tJ,]j\u000b\u0019\\j,2\u001f8].P\"dI\b,Ob\u001e\u0016\t'LS]\u001fV1L)^\rH+,";
      g[41] = "1\u000f&;?\u00043J:1\\\r|\u0019,0;\u0014\u001cm\u00133\u001e0*h\u0010\u001ffU\to)(\u0002\u0019\tY)\u0000\u0003\u0007:Y\n\u0003\"T<\u007f7\b\u00168+Um\u0010$\u0003?{9% \u0016\u0012U38a\u0012\u0016Ikz!R,ml\u001e$%(Nl\u000e\u0018\u0013:I3,2\"\u0014\\\u000b{\u00199m\n;:1\u0006!x\u0004A>X.R/,5\u00021\u0005Vx6\u00067U,{$\u0018-5";
      g[42] = "\u000b\u007fE^pBI`V@Ilr|va(UYg\u001ajt\u0007HDxtvgocCK,\u0006\u000bD@B8\u0006oD\u001dP\u0000eGZw\r6g\u007fIN[4Zt:M\f\u0007SxchJ\u0005Dokzl\u0011EiT\u0016z\r[v;EJ;P\nG@m\u0019xX=vk\tU|CW\t\tNVHg0s^W~Y]5NNx'\fyDU5]SxOV\u0004";
      g[43] = "\t'\u0017\"Z\u0010\u00067\u0005!;\n\\8\u0010&;\u0003_%\u0005?J\u0000\u0006k\u0016\\";
      g[44] = "\u001e4EdO\u001d\u001f$S\">A\\dMoYX<\u0010rl||\n\u0015q@\u0004\u0019)\u0012Hw`U)$H_aK\u001a$k\\@\u0018\u001c\u0002VWtt\u000b(\fOFO\u001f\u0006XzBZ2(Rg\u0003^64\n%C\u001e\f\u0010\rAFi\b3\rQz_\u001a4RsPn4!j${uMwZeSJ\u0001\u0005e\u001e]B\bp\\gZV\u0014u7%\u0005A\u0015,\u0007|GN\u0013H";
      g[45] = "&],e\u0010\u0000$@hk+\u000fc\u0012HAz\u0001\u001d\u0003r]M\u000b/]}aJ\u0017\u0001oMdg\u0010\u0013P(lVP\u0003uM}g\f7Wl~b! {m:J\u00162l,|\u0012\u0015$l%^N/\u0004oV9p\u0016pCu^A\u0007\beeX{3\u0015[RjH84{sXW1!@o>\u0014,\u0005_Q\u0001\u0014\f \u0006/xB\u0012&P\u0014:\u0010\u000f*Z$cR\u0000,>/:N\u000f+\u000evxA\tO\u0005/dN\u000e\u007f\\mkHjpX{9\u0010\u0013&F}o+";
      g[46] = "hN|2[aa]jp`y$Nt%\u001c\u007f\"#?%\r{(_o7\u000b`X";
      g[47] = "L-@x_@C=R{>X\u00113gbZ1\u0017>U`^O\r \u00167>\b\u00171IfD\u000b\u0005/S\u0006";
      g[48] = "+\u0007\u001cv\u000b\"v\u0016\u0015sh7\"\u0017\u0017h\u0013 OUJh\u000b|5\nKc\bMsY\u0000qY7,X\u000brh";
      g[49] = "q,gGJFp<q\u0001;\u001a3|s\u0002V=F\"I\fg\u001d~.$\u0002tO_\u001dlE\u0004/t\u001a[Rd\u0014_\u0014u^e%t((qE\u001d%\u0014EZ]E#;YCf8&)E\\\n\u000ey>\u007fSf/ujOpAEA\u001ft\u0006\u0001FG0z\r\u000b$N $sT:\\jlg\u00063C<T=\u0007Oe3$GXNn0\u0015_\\\u000fc3d\\\u0005ApP";
      g[50] = "\b;HA\u0003|Z/\u0013\u001dz{\b-*\u001cAe\u00005\u001aE\u0003j\u0006Q\u0011\u001c\u001fe\u0001aH^\u0010cej\u0011B\u001fdU3SM\u0019\u0000\b;HA\u0003|Z/\u0013\u001dz";
      g[51] = "k( \u001cA 9<{@8'{(BA\u00039c&r\u0018A6eByA]9br \u0003R?\u0006yy\u001f]86 ;\u0010[\\k( \u001cA 9<{@8";
      g[52] = "4\r%)K/2Vu*$\")\u0017#h$yc\n!p\u0014 !\u0005'\u0014\u001fy=\n $F;2\fD/\u001f'=\u000btv](;o";
      g[53] = "I(>5a\u000b\u0014970\u0002\u001e@85+y\tg7$<yd\u0011v\"23\u001eNw)1\u0002X\u001d<;`x\u0007\u001c78Q";
      g[54] = "CSJtr_\u0015ML\"IC\u0011IE+%qE\r\u001cvI\u001dGP@(yD\u0005_FLr\u001d\u0019PA|+_\u0016V%wrC\u0019Q\u0015.0L\u001f5\u001a*&\u001eGLL4 H|";
      g[55] = ":=\u0016\u0002z%tt\u0007:e/z,\nVWx=wW\u0003\u0000y=)\b^0 \u007f&\u000e:";
      g[56] = "\u0013q^djf\u0012aH\"\u001b:Q!p^J4/0JB}>\u001dnE~z\"3\\u{W%!c\u0010sfe1FubW9\u0005dTaR\u0014\u0012HU%z#\u0000_\u0014c\" \u0016_\u001dA~\u001a6\\n&@#BpMAq2:V]GK\u0006'hjux\r\u0006HKGg\u0004\u0013sW!$\u00197li\u001ex9\u00055Gg\u007f-\u00190,% :\u0018i\u001c|b5\u001e\r";
      g[57] = "\u0010f\b$9\t\u0003tWoP\u0007S*}\u000b!\"\u001aVD\u0017\u0000\u0019\u0002DF94\u00028Fg\u001a\f\"\u001fM\u0002>6[#FR\u001e\u001b!\u0001\\u\u0015 X-~H%,\u000f!ox01(\u001f}H?h&-9sm\u0017^BA[\u001e\u0012:5M~m\u0010\u0018\u001ey|)\n\u000b?v^06?/IA\u0004\"&\"^HUkY\u001ac\\e2\u001b\u0015e8";
      g[58] = ",\f]VK\u000ebELnT\u0004l\u001dA\u0002fW)G\u0016n\b\u0003~\u001aF\u0014\u000b\u0011`\u0000&";
      g[59] = "]`\u0018zeX\u0013)\tBzR\u001dq\u0004.H\u0005Z*Z}\u001f\u0004Zt\u0006&/]\u0018{\u0000B";
      g[60] = "\u001a\"\nd\u0001S\t0U/h]Yn}d0\u0007/\u0003}g\u001aY\u0010\u001aTd\u0016dO%\u0003J6j0|QO\u0014\\\u0005\rV,*b\u001e\u001bVS\u0001R18_[PF1xjT\u0015g(?jo!E\r.\u007fq\"\t<\u007f\u0003R)~\u000e\u000fk/5a/\b\u0007q&\u00054,c+6ZJ}j(\u0016\u00047\u0006B\u0015S\u0003\u0010'^%\nA\u001f!:";
      g[61] = "H\u001a\u0011IXc\u0019\u0011F^f:N\t\u0017D\n\b\u001aMG\u001ef4B\u001b\u0005B\u001d;J\u001e\u001b#Y9LMLZ\u000f'J\u001bw\u0013\u000b-]N\u000e\u001a\u0018;\u001fuL\u0018\u0003:GE\u0015Z\f<#NLF\u0003;\u0013\u0017\u000eI\u0005_";
      g[62] = "\u00152E`14U+\u0011zOlF>Il#^\u0011z\u00167t\t\u00153X3u1\u0012>XmO6M-\u001106`S+G\u000b~{E<HzqkW?)";
      g[63] = "i\u00183\"O\u0017w\u001bb%!H!QY/yD@3I\u001e\u001eIc\u0019S$c@a\u00048!dkK!y9cCH\u001ej\u001eD\u0010h>of\u001e\u0012I;E`{\u001cBLL\u0006{kP@y2x\u0014N v0m\u0011W\u0001K\u0000m\\m%w\u001f\u0018GW\"0\u0014bVF\u001b7 H]m\u001eb-FdK\u001fs_C\u001ds\u001ap2HGlM\tc\u0011WnLs<\u0010\\m}69N\u00156\u0004`'HC\r";
      g[64] = "\u001dU(N{}\u001fHl@@rX\u001arWxR>\u007ftr9G9rOE\u0007(0LoTxH.I!E#/MxK\u0013\u000em\u001dDM\u0015\u001bg?h[`\u001eKOO\u007fCyM?ibW v\u000bi(s/.*rvE\u0006)\u001dIlGqH-JaH'F\u001aMnc\u0010+$M~f')(Ov*{,\u0011St\u001a\"n\u001eU\u0010\u0016pm\u0017\u0007jIqf\u00146+\u0011%r\u0010\u0006rS*tt";
      g[65] = "g\r\n'8qe\u0010N)\u0003~\"Bn\u0003Rp\\ST\u001fezn\r[#bf@?k&OaR\u0000\u000e.~!B%k?O}v\u0007J<JPa+Kxbgs<\n>:de<\u0003\u001cf^E?p{Xg1\u0013S\u001civI5C\u001aSBT\u000bt(`Iu+U\u001a\u007f@`\u0010I|<]D\u000fwC<}aV\t:jcg\u00002rqup\u000fC}agsn\txf~j^P:ix\u000eU\t&f\u007f>\fK)`\u001b5UW&g+l\u0017X \u0003$h\u0001\nxzrv\u0007\\C";
      g[66] = "or*7W\u0000!;;\u000fH\n/c6czZl:l\u000f\u0014\r=d1u\u0017\u001f#~Q";
      g[67] = "\u0006?\u001c\u0015W\u0011\t/\u000e\u00166\u0001L\u0000\u0017\u0013J\u00117t\u0018\u0005Q\u0000Mw\n\u001bK`";
      g[68] = "?]0\u000ef\u001aq\u0014!6y\u0010\u007fL,ZKG8\u0017r\u0006\u001cF8I.R,\u001fzF(6";
      g[69] = "L\fPA\u001b\u001fM\u001cF\u0007jC\u000e\\~{;MpMDg\fGB\u0013K[\u000b[l!{^&\\~\u001e\u001eV\u0017\u001cn;{G&@Z\u0019ZD#mM5[\u0000\u000bZ_\"\u001aFSYI\"\u0013d\u000fci!`\u00031Z\u001d\rCd\u0000Ke+Sb:\u007fx\u0015dP\ttY5Eb\u0016}L\u000eY\u0004U`h\u0011g;\u0005F\u0012\u0001KP\u0016TMJ\"Y\rV^\u0013SZT\u0018Mp";
      g[70] = "\u0005\u007fHK}dSaN\u001dFxWeG\u0014*J\u000b)\u0016s}&_|CC$dPz'H}x_}\u0017\u0011?wY\u0019\u001cH#x^)E\n,~:&A\u001c~&Cp_\u001a(\u001d";
      g[71] = "\u0001\u0014O\u0001S`Z\u0014\u0010\u000bl~/LR\u0011\u0001cd\u0017\u001a\n\u000f)\u001eH\u001b\u0001\f\u0018\u0004PRM\u0001d\u001fSK\u000el)\u0016ET\u0011\u001d&\u0006WWp";
      g[72] = "\u0013hJ\u0019(MCzL\u0002XQKza\u0017(M\"8M\u0014?QX;_\n%1";
      g[73] = "\u007f+9h+\t}6}f\u0010\u0006:d]LA\bDugPv\u0002v+hlq\u001eX\u0019Xi\\\u0019J&=amYZ\u0003Xp\\\u0005n!ysY(y\rx7q\u001fk\u001a9q)\u001c}\u001a0Su&]\u0019C4K\u001f)5`Sz\u000eQ\u0013pU@:L-Ggs1m\rfUl8x6z3/%\\)D\f,\u0012mp{kb[|H>j\u007f[-1hty\r\u0016qkbw\u0003lry|mc";
      g[74] = "wj<~D8+,jk/6)siXN.5Ia^H/$qk\u0012\u00152/ox\u007fS\"6i\u0006)\u00147+q6pV8-\u0015";
      g[75] = "\u000e7\u001b\\]3\blK_2;\u000b%zZ\t;\u00071J\u0003K4\u0001UAZW;\u0006e\u0018\u0018X=bnA\u0004W:R7\u0003\u000bQ^";
   }

   static {
      long[] var29 = new long[]{
         -4235763221043411612L,
         1506467213630374429L,
         -26199915119904804L,
         -3058163587826020150L,
         -6138021006499340311L,
         -5138389832079090992L,
         7857972597731042905L,
         -7997271910246862649L,
         4916684194384800363L,
         -2659314649034240864L,
         -5506654086604426563L,
         -2204260652314717840L,
         -6060059105815855711L,
         8090663571501483973L,
         6917894728581889640L,
         -5868219408536842537L,
         2847904474625259342L,
         3381832124510839514L,
         -8768270152021542899L,
         5860123815757584583L,
         -1722651281120130975L,
         2357426883780460026L,
         -4621974693670783127L,
         717603695557468179L,
         -1208453568692586835L,
         8345578687059494100L,
         -8060946465457083697L,
         -8692573676032078330L,
         -3793310373267764762L,
         4062010305449768762L,
         -2846632844541176815L,
         -8122260153963335861L,
         8291166885199686582L,
         9065382391110531637L,
         4649175420770623152L,
         -3450573360333579388L,
         2285717346041135308L,
         8147011111891206535L,
         1428735371295806574L,
         -1882555812204277925L,
         6875727703677371030L,
         -160992488525190487L,
         2037330027252970153L,
         -5845154048697554968L,
         -2947010225419658702L,
         -1985452133744717350L,
         -1015213293467834161L,
         -8134724459434447171L,
         2902098937448003457L,
         5707181607533316089L,
         -9108205216931535422L,
         -8846977528568937356L,
         8279956285896157693L,
         -848173696250459931L,
         -7213928632553266653L,
         -8586820929605152241L,
         8382417976511349872L
      };
      c = var29;
      Integer[] var30 = new Integer[57];
      d = var30;
      long[] var31 = new long[]{
         2064745908229031277L,
         -5574721898348478752L,
         402896586103095671L,
         2960742272238275117L,
         -8829864060426240659L,
         4507243634070122813L,
         4387999237633005762L,
         8728366680232130805L,
         -2269943507910804134L,
         3879559710251878825L,
         2608210017854459297L,
         7791422207236803991L,
         8770658904238990890L,
         1638619921914129602L,
         1917889466020052839L,
         151195978805272734L,
         839180987340040998L,
         724913421052233734L,
         -5968263604489748203L
      };
      e = var31;
      Long[] var32 = new Long[19];
      f = var32;
      Object[] var33 = new Object[]{
         "0@l9&k0@{e*d*\u000b{{*q-z)!~5",
         boolean.class,
         "HuH%* CzYj@#WvR!",
         long.class,
         double.class,
         "\u0018+\u0004]\to\u0013$\u0015\u0012ao\u001d+\u0006",
         int.class,
         float.class,
         ";bZ6mB5k\u001d>jYxjP\u007fAn!B\u00117O\u001b\u0019j1hhj9c%=J\u0015`@\u00100}|$0\u0003/1C4t\u001c\rMh\u0018a\u0012\u001cFb\u00140\u00011Fb\u000eC\u00131e~%f \u001cEz\u0013p\u001dcId\u0007e\u001f\u001aN\u001ad`\u001c\r2t\"W>7cKbRC\u0016HH\u0002>1\u0016E",
         "2V|Q\u0000\r2Vk\r\f\u0002(\u001dk\u0013\f\u0017/l>LU",
         "6#z\u001fe%6#mCi*,hm]i?+\u0019?\u00031{",
         "$CP8Q\u0013$CGd]\u001c>\bGz]\t9y\u0016%\u0004",
         "\u0015wP.D\u0016\u001exAa#\u000e\u001adG-\u0006\u001f",
         "pi\u000e\u0015r\u0016na\u0014Z\u0015\u0017\u007fz\u0019\u00003\u0011",
         "D>e5@<Z6\u007fz\" ]+",
         "\\\u0016VP\u001f0R\u001f\u0011X\u0018+\u001f\u001e\\\u00199\rw\u001d\u0014XB\u0006b<\u0011t\u001e\u0010A)\b{\u001c\u000bI;J\u000f3\u000bC\u00122Z\u001cn{\u0002!\u007f\u00033\u0001\u001c=u5\u001aZ\u0003.o.5S\u0018-\f\u0004+}F<r\u0018\u0017\t?\u000fgA'H\u0011\u0011{9\f}!\u0017t5k\b79y\u0012+cJ\u0016W\u00033`!\u0014Y\u0014",
         ":W\u001eb\u0000d$_\u0004-m~<Z\r`Zx?X",
         "(g\u001d\u0016G}(g\nJKr2,\nTKg5][\r\u0013",
         ":[*G9\u0013:[=\u001b5\u001c \u0010=\u00055\t'alZaJp]2\b'\t\u000b\fm\\e",
         "PK6/|\u0016[D'`\u001f\u001bNB",
         "O1GPIqM/\u000e(F}T,RMG",
         "l79N.;n)p6!7w*,S 7",
         " T%)h).]b!o2c\\/`1!zh|\u0007[\"yt<sKryz~\u0014bw\fw}\u0010G\u0017&bB\u000fj7.Ba\u00050 %\\A+u\u0013\u0006X=\u001eu\b;KY\u0006c%x\u0001Qtm-\u001a\u0006O\u0001f\u0015\u001cPEuF!xeg\u0006Y%\u0004P~\u001cM\u0012!d2&f!\"xR-P",
         "->\u000b8<A#7L0;Zn6\u0001q\u0004H7\u001f\\\u0013d\u001b\u0003*g<\u0018d\u00024|\u0000,B*\u000eG,'D3(h99\u0017./M9\u0006Aq=I\u0004>Xq=}4a@w\u0018\u001cg\u0019T)7\u001d\u00176H\u0007\u000em0,\u007f\u001a(\u001c?\u0013\u001c)\u0015n=\u0004e\"\u0001\u0012\u00018B\u00189`1'@\u0015\"\u00136<",
         "TaE=\rzTaRa\u0001uN*R\u007f\u0001`I[\u0002&S!",
         "%B\u00002\u0013f.M\u0011}rh%F\u0015'",
         "j\u000e\u001a\f4Xd\u0007]\u00043C)\u0006\u0010E\bn7\nQ75[B3~\u0011\u0016Pi\u0007p)\u0012UJ'p/\rR^Y}\u0014\u001c}C:r\",U}\u0005\u0002\u0019\u0019U>^nY4BT\u0006BX/Pn\u0003qV\u000b}V_\u007fSnyb\u0005B%\u000boA\u001cD#6\u0002>!N$ete\u0002\u0002\u0004mTm$\u0006\r\u0017",
         "[\u0019}\ntU[\u0019jVxZARjHxOF#8\u0017)\u0005",
         void.class,
         "\u001b\u001d\u0010\u001e` \u0005\u0015\nQ( \u001f\u001f\u0012\u0016!;_(\t;! \u0013\u0010\u00039;;\u0012\b\u000f\u0010 ",
         "\u0007?//(o\f0>`Om\u0019;>+t",
         "1\u0014^>@$?\u001d\u00196G?r\u001cTwy\u000fk3!\u0005f9\u0013\u0019A>\\\"\u001a\t\u001abO\u001a4<A'\\24A\u0012\u001dz3\rF\t Q\u001f%=#?ey\u0006\u0019C\u0002e8(8;\u0019D2\u001a\u00105\u001dq9,\bC\u000bH\u000f\u001b\u0012 \u0015c\r$\u0013E\u000bC\u001c\u0005@%2B/?&\"\u0000k\u0005/F\u0016\u001eG",
         ";e\u001dZyZ%m\u0007\u0015\u0014@=h\u000eX#F>j\u0018",
         "yc\u0001TR\u0007+wZ\b+\u0000yuc_P\u0011j0\u0006HV\u0018n\t\u000eXI\u001dmu\\L\u0012A\u0014",
         "\u001b\u0014\u001b\u0000K\u0002[\rO\u001a5ZH\u0018\u0017\fYh\u001f\\GR\u000f?\u001b\u0015\u0006S\u000f\u0007\u001c\u0018\u0006\r5\u0000C\u000bOPLV]\r\u0019k\u0005RW\u001aL\u0012\fAAXw",
         "U\u0010\fUoST\u0000\u001a\u0013\u001e\u000f\u0017@7S]\u0016i!\f^R%\u00076/\u0014\u007f\u0004p=O\u0014 \u0000}\u0010\u0000^g'^7\u001b\u0013\u007fUD\u0002\u0007_^P\u0000\u0013\u0019\u0010R:^\u001c>]\\\u0005J2\u0010j}*\u0007\rCkn&\u0002>>\u001ez,W-:`&\u000by\u0007;WF:\u0001\u000b.e.:FP<L\"0\u0004\r7/\"ZA\u000fOU}[J\f~@~ZJ\u0005\u0015Sl\u0005\u0001l",
         "=C\u0005S\u0016q;C\u001eV/,0V\u0015SC\u001ed\u0017N\t\u0017If\u0011\u0010QKy?S\u001fW/rfO\u0010P\u001f+$@\u00164\u0014r8O\u0011\u0004M07Iu\u000f\u0014,8NEVV#>*",
         "\u001cW2o\u0007\u0019\u0013G lf\u0001AI\\q\u001d\u0010\u0010H j\u001e\tS%e{\b\u000fM_fi\u0016\u0015-",
         "\u0010\u0014N\u001f\u0011z[\u0003F\u0017puM\u001ao\f\fow\u0001k\t\u0017}Wf\u0019]\nw\u001a\u001cF\\\u0001t+Z[\\\n~H\u0004W\u001c\u0000\u0014",
         ")r,)i\b/)|*\u0006\f/kM/=\u0000 t}v\u007f\u000f&\u0010v/c\u0000! /ml\u0006E",
         "\n\tJ,]j\u000b\u0019\\j,2\u001f8].P\"dI\b,Ob\u001e\u0016\t'LS]\u001fV1L)^\rH+,",
         "1\u000f&;?\u00043J:1\\\r|\u0019,0;\u0014\u001cm\u00133\u001e0*h\u0010\u001ffU\to)(\u0002\u0019\tY)\u0000\u0003\u0007:Y\n\u0003\"T<\u007f7\b\u00168+Um\u0010$\u0003?{9% \u0016\u0012U38a\u0012\u0016Ikz!R,ml\u001e$%(Nl\u000e\u0018\u0013:I3,2\"\u0014\\\u000b{\u00199m\n;:1\u0006!x\u0004A>X.R/,5\u00021\u0005Vx6\u00067U,{$\u0018-5",
         "\u000b\u007fE^pBI`V@Ilr|va(UYg\u001ajt\u0007HDxtvgocCK,\u0006\u000bD@B8\u0006oD\u001dP\u0000eGZw\r6g\u007fIN[4Zt:M\f\u0007SxchJ\u0005Dokzl\u0011EiT\u0016z\r[v;EJ;P\nG@m\u0019xX=vk\tU|CW\t\tNVHg0s^W~Y]5NNx'\fyDU5]SxOV\u0004",
         "\t'\u0017\"Z\u0010\u00067\u0005!;\n\\8\u0010&;\u0003_%\u0005?J\u0000\u0006k\u0016\\",
         "\u001e4EdO\u001d\u001f$S\">A\\dMoYX<\u0010rl||\n\u0015q@\u0004\u0019)\u0012Hw`U)$H_aK\u001a$k\\@\u0018\u001c\u0002VWtt\u000b(\fOFO\u001f\u0006XzBZ2(Rg\u0003^64\n%C\u001e\f\u0010\rAFi\b3\rQz_\u001a4RsPn4!j${uMwZeSJ\u0001\u0005e\u001e]B\bp\\gZV\u0014u7%\u0005A\u0015,\u0007|GN\u0013H",
         "&],e\u0010\u0000$@hk+\u000fc\u0012HAz\u0001\u001d\u0003r]M\u000b/]}aJ\u0017\u0001oMdg\u0010\u0013P(lVP\u0003uM}g\f7Wl~b! {m:J\u00162l,|\u0012\u0015$l%^N/\u0004oV9p\u0016pCu^A\u0007\beeX{3\u0015[RjH84{sXW1!@o>\u0014,\u0005_Q\u0001\u0014\f \u0006/xB\u0012&P\u0014:\u0010\u000f*Z$cR\u0000,>/:N\u000f+\u000evxA\tO\u0005/dN\u000e\u007f\\mkHjpX{9\u0010\u0013&F}o+",
         "hN|2[aa]jp`y$Nt%\u001c\u007f\"#?%\r{(_o7\u000b`X",
         "L-@x_@C=R{>X\u00113gbZ1\u0017>U`^O\r \u00167>\b\u00171IfD\u000b\u0005/S\u0006",
         "+\u0007\u001cv\u000b\"v\u0016\u0015sh7\"\u0017\u0017h\u0013 OUJh\u000b|5\nKc\bMsY\u0000qY7,X\u000brh",
         "q,gGJFp<q\u0001;\u001a3|s\u0002V=F\"I\fg\u001d~.$\u0002tO_\u001dlE\u0004/t\u001a[Rd\u0014_\u0014u^e%t((qE\u001d%\u0014EZ]E#;YCf8&)E\\\n\u000ey>\u007fSf/ujOpAEA\u001ft\u0006\u0001FG0z\r\u000b$N $sT:\\jlg\u00063C<T=\u0007Oe3$GXNn0\u0015_\\\u000fc3d\\\u0005ApP",
         "\b;HA\u0003|Z/\u0013\u001dz{\b-*\u001cAe\u00005\u001aE\u0003j\u0006Q\u0011\u001c\u001fe\u0001aH^\u0010cej\u0011B\u001fdU3SM\u0019\u0000\b;HA\u0003|Z/\u0013\u001dz",
         "k( \u001cA 9<{@8'{(BA\u00039c&r\u0018A6eByA]9br \u0003R?\u0006yy\u001f]86 ;\u0010[\\k( \u001cA 9<{@8",
         "4\r%)K/2Vu*$\")\u0017#h$yc\n!p\u0014 !\u0005'\u0014\u001fy=\n $F;2\fD/\u001f'=\u000btv](;o",
         "I(>5a\u000b\u0014970\u0002\u001e@85+y\tg7$<yd\u0011v\"23\u001eNw)1\u0002X\u001d<;`x\u0007\u001c78Q",
         "CSJtr_\u0015ML\"IC\u0011IE+%qE\r\u001cvI\u001dGP@(yD\u0005_FLr\u001d\u0019PA|+_\u0016V%wrC\u0019Q\u0015.0L\u001f5\u001a*&\u001eGLL4 H|",
         ":=\u0016\u0002z%tt\u0007:e/z,\nVWx=wW\u0003\u0000y=)\b^0 \u007f&\u000e:",
         "\u0013q^djf\u0012aH\"\u001b:Q!p^J4/0JB}>\u001dnE~z\"3\\u{W%!c\u0010sfe1FubW9\u0005dTaR\u0014\u0012HU%z#\u0000_\u0014c\" \u0016_\u001dA~\u001a6\\n&@#BpMAq2:V]GK\u0006'hjux\r\u0006HKGg\u0004\u0013sW!$\u00197li\u001ex9\u00055Gg\u007f-\u00190,% :\u0018i\u001c|b5\u001e\r",
         "\u0010f\b$9\t\u0003tWoP\u0007S*}\u000b!\"\u001aVD\u0017\u0000\u0019\u0002DF94\u00028Fg\u001a\f\"\u001fM\u0002>6[#FR\u001e\u001b!\u0001\\u\u0015 X-~H%,\u000f!ox01(\u001f}H?h&-9sm\u0017^BA[\u001e\u0012:5M~m\u0010\u0018\u001ey|)\n\u000b?v^06?/IA\u0004\"&\"^HUkY\u001ac\\e2\u001b\u0015e8",
         ",\f]VK\u000ebELnT\u0004l\u001dA\u0002fW)G\u0016n\b\u0003~\u001aF\u0014\u000b\u0011`\u0000&",
         "]`\u0018zeX\u0013)\tBzR\u001dq\u0004.H\u0005Z*Z}\u001f\u0004Zt\u0006&/]\u0018{\u0000B",
         "\u001a\"\nd\u0001S\t0U/h]Yn}d0\u0007/\u0003}g\u001aY\u0010\u001aTd\u0016dO%\u0003J6j0|QO\u0014\\\u0005\rV,*b\u001e\u001bVS\u0001R18_[PF1xjT\u0015g(?jo!E\r.\u007fq\"\t<\u007f\u0003R)~\u000e\u000fk/5a/\b\u0007q&\u00054,c+6ZJ}j(\u0016\u00047\u0006B\u0015S\u0003\u0010'^%\nA\u001f!:",
         "H\u001a\u0011IXc\u0019\u0011F^f:N\t\u0017D\n\b\u001aMG\u001ef4B\u001b\u0005B\u001d;J\u001e\u001b#Y9LMLZ\u000f'J\u001bw\u0013\u000b-]N\u000e\u001a\u0018;\u001fuL\u0018\u0003:GE\u0015Z\f<#NLF\u0003;\u0013\u0017\u000eI\u0005_",
         "\u00152E`14U+\u0011zOlF>Il#^\u0011z\u00167t\t\u00153X3u1\u0012>XmO6M-\u001106`S+G\u000b~{E<HzqkW?)",
         "i\u00183\"O\u0017w\u001bb%!H!QY/yD@3I\u001e\u001eIc\u0019S$c@a\u00048!dkK!y9cCH\u001ej\u001eD\u0010h>of\u001e\u0012I;E`{\u001cBLL\u0006{kP@y2x\u0014N v0m\u0011W\u0001K\u0000m\\m%w\u001f\u0018GW\"0\u0014bVF\u001b7 H]m\u001eb-FdK\u001fs_C\u001ds\u001ap2HGlM\tc\u0011WnLs<\u0010\\m}69N\u00156\u0004`'HC\r",
         "\u001dU(N{}\u001fHl@@rX\u001arWxR>\u007ftr9G9rOE\u0007(0LoTxH.I!E#/MxK\u0013\u000em\u001dDM\u0015\u001bg?h[`\u001eKOO\u007fCyM?ibW v\u000bi(s/.*rvE\u0006)\u001dIlGqH-JaH'F\u001aMnc\u0010+$M~f')(Ov*{,\u0011St\u001a\"n\u001eU\u0010\u0016pm\u0017\u0007jIqf\u00146+\u0011%r\u0010\u0006rS*tt",
         "g\r\n'8qe\u0010N)\u0003~\"Bn\u0003Rp\\ST\u001fezn\r[#bf@?k&OaR\u0000\u000e.~!B%k?O}v\u0007J<JPa+Kxbgs<\n>:de<\u0003\u001cf^E?p{Xg1\u0013S\u001civI5C\u001aSBT\u000bt(`Iu+U\u001a\u007f@`\u0010I|<]D\u000fwC<}aV\t:jcg\u00002rqup\u000fC}agsn\txf~j^P:ix\u000eU\t&f\u007f>\fK)`\u001b5UW&g+l\u0017X \u0003$h\u0001\nxzrv\u0007\\C",
         "or*7W\u0000!;;\u000fH\n/c6czZl:l\u000f\u0014\r=d1u\u0017\u001f#~Q",
         "\u0006?\u001c\u0015W\u0011\t/\u000e\u00166\u0001L\u0000\u0017\u0013J\u00117t\u0018\u0005Q\u0000Mw\n\u001bK`",
         "?]0\u000ef\u001aq\u0014!6y\u0010\u007fL,ZKG8\u0017r\u0006\u001cF8I.R,\u001fzF(6",
         "L\fPA\u001b\u001fM\u001cF\u0007jC\u000e\\~{;MpMDg\fGB\u0013K[\u000b[l!{^&\\~\u001e\u001eV\u0017\u001cn;{G&@Z\u0019ZD#mM5[\u0000\u000bZ_\"\u001aFSYI\"\u0013d\u000fci!`\u00031Z\u001d\rCd\u0000Ke+Sb:\u007fx\u0015dP\ttY5Eb\u0016}L\u000eY\u0004U`h\u0011g;\u0005F\u0012\u0001KP\u0016TMJ\"Y\rV^\u0013SZT\u0018Mp",
         "\u0005\u007fHK}dSaN\u001dFxWeG\u0014*J\u000b)\u0016s}&_|CC$dPz'H}x_}\u0017\u0011?wY\u0019\u001cH#x^)E\n,~:&A\u001c~&Cp_\u001a(\u001d",
         "\u0001\u0014O\u0001S`Z\u0014\u0010\u000bl~/LR\u0011\u0001cd\u0017\u001a\n\u000f)\u001eH\u001b\u0001\f\u0018\u0004PRM\u0001d\u001fSK\u000el)\u0016ET\u0011\u001d&\u0006WWp",
         "\u0013hJ\u0019(MCzL\u0002XQKza\u0017(M\"8M\u0014?QX;_\n%1",
         "\u007f+9h+\t}6}f\u0010\u0006:d]LA\bDugPv\u0002v+hlq\u001eX\u0019Xi\\\u0019J&=amYZ\u0003Xp\\\u0005n!ysY(y\rx7q\u001fk\u001a9q)\u001c}\u001a0Su&]\u0019C4K\u001f)5`Sz\u000eQ\u0013pU@:L-Ggs1m\rfUl8x6z3/%\\)D\f,\u0012mp{kb[|H>j\u007f[-1hty\r\u0016qkbw\u0003lry|mc",
         "wj<~D8+,jk/6)siXN.5Ia^H/$qk\u0012\u00152/ox\u007fS\"6i\u0006)\u00147+q6pV8-\u0015",
         "\u000e7\u001b\\]3\blK_2;\u000b%zZ\t;\u00071J\u0003K4\u0001UAZW;\u0006e\u0018\u0018X=bnA\u0004W:R7\u0003\u000bQ^"
      };
      g = var33;
      String[] var34 = new String[76];
      var34[1] = "java/lang/Boolean";
      var34[3] = "java/lang/Long";
      var34[4] = "java/lang/Double";
      var34[6] = "java/lang/Integer";
      var34[7] = "java/lang/Float";
      var34[28] = "java/lang/Void";
      h = var34;
      int var26 = 1050253722;
      int var27 = 1068708659;
      float var10000 = m$$4GENc8aj8WPjyy2Z7v2hawRMzRu5yfNpEhtEipjwkxDa6iBLqzxBSrVU4ZUI2Qd6btywekWllalgaiKtpQnIKj4LP1bGmllCC * 1.4F;
      int var28 = 1045220557;
      m$$h5vJlvXHPrPTBPOSGiGqG3HGaXvcUL1NmPyngauczzxfMwe1wHIoeSbwOEWiFs1m5w8Q4Osw7JjBdq875NQ5p8YtXMvCIOfFa = var10000 + 0.2F;
   }
}
