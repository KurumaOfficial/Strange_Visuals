package me.mioclient;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class AutoMaceModule extends Module {
   private static final int m$$VqDQWEJqr8FSTFDanfvDypOlS13lGu05d5ay8YtkfOx6zcvl1qr59dolq3YmkbtSKK6j731VW1lJc5IfsyIqbdtbUEq1EWmyU = 400;
   private static AntiCheatModule m$$r8SyEjdzsGoojqZtfSrGDmKO1gbrqk7kmVzzZLKxw3KhR6tJ6mEneOgPUWD6OPz77p4uXK34eWTnZCeXZGPXIAb7CRpMeoP2C;
   private static AuraModule m$$mBf6vCiwFSLLsUXa64tkg2WpTTC8KYYejDXATwmpHMdivhuxOj0pIFpADLYrtF9PtuvqRaPBbaEl6VMwgn4LYzP9Wbq6n27XB;
   private static FireworksModule m$$D9NZnaMt2xXO9bRxmrgZ31AMU8c96fVMEXXzBkOJuo7je7wm3muVHO9NDtm1XNvrorJ4FWGv9rgTkTym9edEivOS5Wl6R2OYM;
   private static ElytraFlyModule m$$1HUY3rMPjfvlbnF4Ps4NN82meOvUOVthWXyJTDuZUsZr7SvXxtOlzKs5yYdc6T4hb3bUkRCsRSQ1BBlaT7jv0zZp4qgsVzzFh;
   private static AutoArmorModule m$$h8XOi0o7qLNMdm4BUFe27DiAZeOCEQ2VDdVKLk6UCki0FcqyybNYK2g0oLf6QmAVyO5QwSTHc0OQlmPcszBINFXEjlrvn9sKV;
   private static NoSlowModule m$$f654wWILoyvnfWe9G4C7N502dRQPyJ6CHIPh1iccObxunxh0LUiqkUoZPISp4bXg9OpF99pWEgaBjrNogTFZTjfR2Twn3SWXS;
   private MioType0042 m$$hZXwO4xSQ6uPlmsLXK0YmP4ZETxcBApUnSMkx7a6K7OEjsmB1XzSa0DZYo4MAmxZAEo3a38UF8oPEcyXEicTU6QSzniQdVJcq;
   private MioType0042 m$$4fk4zuSSb9j6imHLTMUceIN3eo2mmL7P0GbPtmBAyZG5E78QK0qtb3tXyV45yUBUR3NUdFve4OiEfQQHO0q2lx3NYgNc10Tsi;
   private MioType0042 m$$FQRvYQK955JbSvoxLp9OAgVO8zfyjql7BwrpexITuUCr2XCKPrh3OzduRTIYoHMgEJGmAka64YL744xpnMvm0OL9cvD7Nnpk3;
   private MioType0042 m$$JkDwGAnCUlgkoAaIi6NNdTvUcRLwcUtn31lYDRhfpEfEs3FF4NvR9ELnkHQoViGhP5PuVsIzQNG5Wykn39dOvHKRCUKCAN37R;
   private MioType0042 m$$ZTAz7XsJH6uq9jRBn1EuaFtnspgGdQIHHYe0T36jTAsXEVGs0Osc8RbqCQhkBTV5Dt4MpAGLdc8caJg3wxwkBzzM1mihqJssE;
   public MioType0042 m$$eHm9ZAtRpvORoPOHQpOlP27AcrHUvSIUbSw8Skf9T9237eMpTaKoR2pJW38mDPF8wfCvCOThJdnGO2WAonDT9hmTvYCnMhECu;
   MioType0042 m$$O3eqmi9Wyv3ZuvckdGDTztA2HgqsqUwg0BfqBNeTW7GbdVdALBl8pefYBY98Vzs3WcXZYCN3f5KLEZJWB5ZLnU5z0b9vSlajM;
   MioType0042 m$$sv5K7GyBnmBwZdDaEPXCJ847nmoWG4LRP5fjCtb7Rcwx1YqgdbImkg6lNuqB0O6ZjN0jBa8fHZSjN7xREC0itXChWwLjFHyBq;
   private MioType0042 m$$YK60JUQj9jefClH2iJZlsU76v4dXjKfTMrjFNJZeT3RQsRc6YCrpGKxxl5vqUl6vvrXDJvCa1FyALUxcI5YLg1RGpsPyZgvtZ;
   private MioType0042 m$$gizThCkNcnbylQsu4Lq9Oumb8yHiPqRVX2pjUWEUakkXPImlcQ1aLY5LE8gu6kr7vRwqxJANdsFbJ4Ov2LxOGIxEId2cxe18q;
   public MioType0042 m$$W06KGhpWvIoV0mF2VYbuNl5XM7hhPsOhue7zKXEFqtCR4PVzxtYyI54LpyTZ79j9Jp5x7vfnqrU4o3IXQtc66YCDKvwcPUBLF;
   private MioType0042 m$$NKF9E9uBaTOTJ9da3oObPb1eCrG3RTI0aBlk8DZvauXhRsWf5O2yyUJRZN5sIkpzhtm2cmOiGy7naZycee7fpJc7uT8T23zul;
   private MioType0042 m$$2MXV0fRoRjE9zLWopnKahmET6l9s3PKKJJwytkH2LZmHRO3LNE7ltd92GOQZZklENuG5ZUivv3MxjjBkhlTq07jQDZxjOlvse;
   private MioType0042 m$$Yaq7uSbiAgiUSH4gzaRSdKO89H8jWepza92cGx2E2ibCh7LJTtgilscZDJVguLZLNGleNhSvsOd9AsVHaRpLKBR9HPXNqLOdm;
   private final MioType0052 m$$T011L6ftmGwk6PXBdZLgLNSitOezB6UoYn1nwckMPDtG8l1PxubR0ifplaWQzlZLoHMU4Z2cNKYZyfHM1EEEVUpVGeeiNrv9h;
   final MioType0707 m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
   private final MioType0557 m$$KweJheituLm8EhOk2eSvKeSCZbFDXRUAOtmxq4nKNexNvad9vFByQym3R8w9Xdu3LhrUvDNon32ZKj3BtuvY9aZM5W5oai4zr;
   private final MioType0557 m$$0ZGavhIAtrTVyk2sMobHtDndxRMpUni0gBVSpb7sgqbPzxNWltte9zZOgQ87JdRiqdQEsGSUdO73jfwAklsXplXVkR9d4MPn6;
   private final MioType0557 m$$19wEHE5jnJmphOUCVYaqw9ER4htbwuX4efbzxYbSh4Rwcv9Bctxy43ju4DBgVqI9XpE8G1PDS0VacNfMRsayBZBXUTA4MNAIO;
   private float m$$9gqFWS04XarGtiQhBVX7X7Yacgh7GG8h9Md8RNAmEB1OjfljLxf0A34m5rf9UDJkcJHIw6LVUlebfnMzAMJTgk5c4WSWIJtwI;
   private int m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ;
   private int m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6;
   private boolean m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT;
   private boolean m$$YK4zDWnePETaga2qtadLB9LqaXhGJgXeGIZgJN80bDtlYL21ZLonlENijlmE64YGjyKQZrcwOW6TyZimdaUuBE1xITR63k2bs;
   private int m$$D2d817pBsomEvQYlnMx1ehbW07HJZY81jMIvpmhoUoT3OTciLQLWBunAJHA8rWdnEARsRz4HkKDLsrxRsGHErfoboQzwfIwFB;
   private Entity m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
   private static int protectionSeed = -1277497914;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoMaceModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.RED))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.COMBAT
      );
      AutoMaceModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$T011L6ftmGwk6PXBdZLgLNSitOezB6UoYn1nwckMPDtG8l1PxubR0ifplaWQzlZLoHMU4Z2cNKYZyfHM1EEEVUpVGeeiNrv9h = new MioType0052(this);
      this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw = new MioType0707();
      this.m$$KweJheituLm8EhOk2eSvKeSCZbFDXRUAOtmxq4nKNexNvad9vFByQym3R8w9Xdu3LhrUvDNon32ZKj3BtuvY9aZM5W5oai4zr = new MioType0557();
      this.m$$0ZGavhIAtrTVyk2sMobHtDndxRMpUni0gBVSpb7sgqbPzxNWltte9zZOgQ87JdRiqdQEsGSUdO73jfwAklsXplXVkR9d4MPn6 = new MioType0557();
      this.m$$19wEHE5jnJmphOUCVYaqw9ER4htbwuX4efbzxYbSh4Rwcv9Bctxy43ju4DBgVqI9XpE8G1PDS0VacNfMRsayBZBXUTA4MNAIO = new MioType0557();
      MioType0042 var10000 = this.m$$4fk4zuSSb9j6imHLTMUceIN3eo2mmL7P0GbPtmBAyZG5E78QK0qtb3tXyV45yUBUR3NUdFve4OiEfQQHO0q2lx3NYgNc10Tsi;
      String var10001 = recoveredText$2();
      MioEnum0731 var4 = MioEnum0731.MAX;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      MioType0052 var6 = this.m$$T011L6ftmGwk6PXBdZLgLNSitOezB6UoYn1nwckMPDtG8l1PxubR0ifplaWQzlZLoHMU4Z2cNKYZyfHM1EEEVUpVGeeiNrv9h;
      MioType0280 var5 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var5.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var6);
   }

   @Override
   public String getInfo() {
      if (this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null
         && this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c instanceof PlayerEntity) {
         String var10000 = recoveredText$3();
         Object[] var10001 = new Object[2];
         Entity var1 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
         Text var2 = var1.getName();
         var10001[0] = var2.getString();
         boolean var4 = false;
         Entity var3 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
         double var5 = MioType1312.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4);
         var10001[1] = var5;
         Object[] var8 = var10001;
         String var7 = var10000;
         return var7.formatted(var8);
      } else {
         return null;
      }
   }

   @Override
   public void onEnable() {
      AutoMaceModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var3 = -1709067747;
         AutoMaceModule var2 = this;
         var2.m$$73LD5do3QLVgoKGJqSp9RvUUL5mFSJiFjOb4FBnsLz6xqMy8y7QrGxUIFATsf0MXiKrnvKQ49L65rgXc5A4GpfqZvkgm6iB6k(var3);
         int var5 = 943661039;
         MioType0052 var4 = this.m$$T011L6ftmGwk6PXBdZLgLNSitOezB6UoYn1nwckMPDtG8l1PxubR0ifplaWQzlZLoHMU4Z2cNKYZyfHM1EEEVUpVGeeiNrv9h;
         var4.reset(var5);
         int var7 = -811738718;
         MioType0707 var6 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
         var6.reset(var7);
         MioType0557 var8 = this.m$$0ZGavhIAtrTVyk2sMobHtDndxRMpUni0gBVSpb7sgqbPzxNWltte9zZOgQ87JdRiqdQEsGSUdO73jfwAklsXplXVkR9d4MPn6;
         var8.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
         this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ = this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 = -1;
         this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = false;
      }
   }

   @Override
   public void onDisable() {
      AutoMaceModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         boolean var10000;
         label27: {
            if (this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ != -1) {
               ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var10001 = ((PlayerEntity)var3).getInventory();
               int var5 = this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ;
               PlayerInventory var4 = var10001;
               ItemStack var7 = var4.getStack(var5);
               AutoMaceModule var6 = this;
               if (!var6.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var7)) {
                  var10000 = true;
                  break label27;
               }
            }

            var10000 = false;
         }

         boolean var1 = var10000;
         AutoArmorModule var8 = (AutoArmorModule)NativeBridge.module(AutoArmorModule.class);
         if (!var8.isToggled() && !var1) {
            if (this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ != -1) {
               this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 = this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ;
               this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ = -1;
            }

            int var10 = -178748028;
            AutoMaceModule var9 = this;
            var9.m$$D2IWkr2ueHxsXZSGWIxU2VsLn4goj5USmOqyfUsBi2DcgrxV3GPpi0EkcG3T0nIOUXVyZxEjNzzGBFktCat9U1SeyO9uw877g(var10);
         } else {
            this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ = this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 = -1;
         }
      }
   }

   @MioContract0703
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY - ((Entity)var2).getY();
      this.m$$9gqFWS04XarGtiQhBVX7X7Yacgh7GG8h9Md8RNAmEB1OjfljLxf0A34m5rf9UDJkcJHIw6LVUlebfnMzAMJTgk5c4WSWIJtwI = (float)Math.abs(var3);
      int var5 = -2002170807;
      if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var5)) {
         int var7 = -1036018400;
         MioType0557 var6 = this.m$$19wEHE5jnJmphOUCVYaqw9ER4htbwuX4efbzxYbSh4Rwcv9Bctxy43ju4DBgVqI9XpE8G1PDS0VacNfMRsayBZBXUTA4MNAIO;
         var6.reset(var7);
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType1257 var1) {
      int var3 = -1473429293;
      AutoMaceModule var2 = this;
      var2.m$$3k0PrJq3O8KtstSayckwrNeLIwhr1GTEcsZn80jRbew95sjOUs42tZv0F75FqHisRnunmwRKxz4GBX1CAH72qVktkUiPvmxHu(var3);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      boolean var10000;
      label128: {
         int var14 = 1048805183;
         AutoMaceModule var13 = this;
         var13.m$$pLzInQkcFdij81xYWQrkU3Hi6LzIjiyM1gqTOsLXfW2TtZ6V91961IC8QuSK2Hxn3behxf5bhK3p3b3xXSQ3MbEj91uoTQmjd(var14);
         int var16 = 410272586;
         AutoMaceModule var15 = this;
         var15.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx(var16);
         ElytraFlyModule var17 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
         if (var17.isToggled()) {
            MioType0042 var18 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
            ElytraFlyModule.MioEnum0822 var19 = (ElytraFlyModule.MioEnum0822)var18.getValue();
            if (!var19.m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb()) {
               var10000 = true;
               break label128;
            }
         }

         var10000 = false;
      }

      boolean var2 = var10000;
      if (var2
         || this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null
            && this.m$$YK4zDWnePETaga2qtadLB9LqaXhGJgXeGIZgJN80bDtlYL21ZLonlENijlmE64YGjyKQZrcwOW6TyZimdaUuBE1xITR63k2bs) {
         int var22 = 2103672663;
         if (!MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var22)
            && !this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT
            && this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 == -1
            && !var2) {
            int var25 = 670469504;
            byte var24 = 3;
            MioType0948 var23 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
            if (!var23.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var24, var25)) {
               AutoArmorModule var92 = (AutoArmorModule)NativeBridge.module(AutoArmorModule.class);
               int var27 = -599193243;
               AutoArmorModule var26 = var92;
               var26.m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N(var27);
               int var29 = -1667625858;
               AutoMaceModule var28 = this;
               var28.m$$GtumiE1eJlWfGzOIBymwNfCycEeUj4m9yy3Wn4KRzgn0dxtUC7xZCBzMaV4XNB6gqlzikJfTSbBubSBTYcFXfQr17zC7b88Ye(var29);
            }
         } else {
            MioType0042 var30 = this.m$$O3eqmi9Wyv3ZuvckdGDTztA2HgqsqUwg0BfqBNeTW7GbdVdALBl8pefYBY98Vzs3WcXZYCN3f5KLEZJWB5ZLnU5z0b9vSlajM;
            Boolean var31 = (Boolean)var30.getValue();
            if (var31) {
               int var34 = -500001818;
               Entity var33 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
               MioType0052 var32 = this.m$$T011L6ftmGwk6PXBdZLgLNSitOezB6UoYn1nwckMPDtG8l1PxubR0ifplaWQzlZLoHMU4Z2cNKYZyfHM1EEEVUpVGeeiNrv9h;
               var32.m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(var33, var34);
            }

            MioType0042 var35 = this.m$$ZTAz7XsJH6uq9jRBn1EuaFtnspgGdQIHHYe0T36jTAsXEVGs0Osc8RbqCQhkBTV5Dt4MpAGLdc8caJg3wxwkBzzM1mihqJssE;
            Boolean var36 = (Boolean)var35.getValue();
            if (var36) {
               int var38 = -1433782449;
               AutoMaceModule var37 = this;
               var37.m$$NeYCh7oJfjjmTXHOhbYdIpZTkPdExD1gpO9hpmbPb0wS8lrnjvhhTdr4xWE2jGlm8JsoulCD14UNx1MWLQJNNvNBK2FMGXcx0(var38);
            }

            int var40 = -916631662;
            AutoMaceModule var39 = this;
            var39.m$$uHljFKOjEUmhFDTus5zJdNFv9hzWmk7LSyDL4Ufp92Gy43PVtnUdO2cmtPuXVvLDifodoFKe7tqHCSZ8eLk9SCgsy2h3j8O87(var40);
            if (this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null) {
               AutoArmorModule var85 = (AutoArmorModule)NativeBridge.module(AutoArmorModule.class);
               int var42 = -599193243;
               AutoArmorModule var41 = var85;
               var41.m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N(var42);
               Entity var43 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
               double var3 = var43.getBoundingBox().maxY;
               ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var5 = ((Entity)var44).getY() - var3;
               if (!this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT) {
                  int var78 = -178748028;
                  AutoMaceModule var77 = this;
                  var77.m$$D2IWkr2ueHxsXZSGWIxU2VsLn4goj5USmOqyfUsBi2DcgrxV3GPpi0EkcG3T0nIOUXVyZxEjNzzGBFktCat9U1SeyO9uw877g(var78);
                  int var79 = -2002170807;
                  if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var79)) {
                     int var81 = 974643944;
                     ClientPlayerEntity var80 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                        (PlayerEntity)var80, var81
                     )) {
                        ClientPlayerEntity var82 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                           (LivingEntity)var82
                        )) {
                           int var84 = -1448028415;
                           AutoMaceModule var83 = this;
                           var83.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var84);
                        }
                     }
                  }
               } else {
                  label108: {
                     ClientPlayerEntity var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (!((Entity)var45).isOnGround()) {
                        ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        double var86 = ((Entity)var46).getY();
                        Entity var47 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
                        double var10001 = var47.getY();
                        Entity var48 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
                        if (!(var86 < var10001 - var48.getHeight())) {
                           break label108;
                        }
                     }

                     this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = false;
                  }

                  MioType0042 var49 = ((AuraModule)NativeBridge.module(AuraModule.class)).m$$BjWkOyIP7tm8ZbEBJ5OBqtXUcJdhmyqD81eTzGt0aRZzsQInqg57s5tELsyxo5r7CRF0rKYuSiyig2VWk3KM2ZrioZNNBZZnr;
                  AuraModule var87 = (AuraModule)var49.getValue();
                  MioType0042 var50 = ((AuraModule)NativeBridge.module(AuraModule.class)).m$$SeeYCTXGtPAnF9piYHbrYcdzv7m1hQPkD8CIAhnu6fXpiSlyQzMyS6GyMHXwyu5CLNSHZoSAgFuHHpvF8YJFLNxlLMPAcYn8R;
                  boolean var7;
                  if (Objects.equals(var87, var50.getValue())) {
                     int var52 = -220039779;
                     Entity var51 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
                     var7 = MioType0744.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var51, var52);
                  } else {
                     var7 = true;
                  }

                  var87 = (AuraModule)NativeBridge.module(AuraModule.class);
                  MioType0042 var93 = var7
                     ? ((AuraModule)NativeBridge.module(AuraModule.class)).m$$BjWkOyIP7tm8ZbEBJ5OBqtXUcJdhmyqD81eTzGt0aRZzsQInqg57s5tELsyxo5r7CRF0rKYuSiyig2VWk3KM2ZrioZNNBZZnr
                     : ((AuraModule)NativeBridge.module(AuraModule.class)).m$$SeeYCTXGtPAnF9piYHbrYcdzv7m1hQPkD8CIAhnu6fXpiSlyQzMyS6GyMHXwyu5CLNSHZoSAgFuHHpvF8YJFLNxlLMPAcYn8R;
                  int var55 = -772332527;
                  MioType0042 var54 = var93;
                  AuraModule var53 = var87;
                  float var8 = var53.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var54, var55);
                  int var56 = 1073741824;
                  float var9 = var8 + this.m$$9gqFWS04XarGtiQhBVX7X7Yacgh7GG8h9Md8RNAmEB1OjfljLxf0A34m5rf9UDJkcJHIw6LVUlebfnMzAMJTgk5c4WSWIJtwI * 2.0F;
                  NoSlowModule var89 = (NoSlowModule)NativeBridge.module(NoSlowModule.class);
                  int var58 = 1473745880;
                  NoSlowModule var57 = var89;
                  if (var57.m$$2FLY13yx5gMPILh1rrzq2pm83yWLD9fhlcyew85iiOBLdFZk9u0oeOoZbVt0zOANKF1CHF67satSOdb9i0qesS27B8DthlPbA(var58)) {
                     var9 += this.m$$9gqFWS04XarGtiQhBVX7X7Yacgh7GG8h9Md8RNAmEB1OjfljLxf0A34m5rf9UDJkcJHIw6LVUlebfnMzAMJTgk5c4WSWIJtwI;
                  }

                  MioType0042 var59 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
                  if (var59.getValue() == ElytraFlyModule.MioEnum0824.CONTROL) {
                     MioType0042 var60 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$FvPkjm2EbWQ975kMBTXzyyboBcWwsdzNTTiPjrUns5oAkf9Tu1KswsaGpw4v1myhwzHm99B1c4oRccvwHYEShG8JstkcVaBEB;
                     Float var61 = (Float)var60.getValue();
                     var9 += var61;
                  }

                  NoSlowModule var94 = (NoSlowModule)NativeBridge.module(NoSlowModule.class);
                  int var63 = 1473745880;
                  NoSlowModule var62 = var94;
                  int var10 = 3 + (var62.m$$2FLY13yx5gMPILh1rrzq2pm83yWLD9fhlcyew85iiOBLdFZk9u0oeOoZbVt0zOANKF1CHF67satSOdb9i0qesS27B8DthlPbA(var63) ? 1 : 0);
                  int var65 = 636483271;
                  MioType0707 var64 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
                  boolean var90;
                  if (var64.isActive(var65)) {
                     int var67 = -417009349;
                     MioType0707 var66 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
                     var90 = var66.m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(var67) <= var10;
                  } else {
                     var90 = var5 <= var9;
                  }

                  boolean var11 = var90;
                  if (var11 && this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 == -1) {
                     int var68 = 2103672663;
                     if (MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var68)) {
                        int var70 = 210115644;
                        AutoMaceModule var69 = this;
                        int var12 = var69.m$$jxSvxIGulpyl6xaGAHWvFmO1EncvMwDjXV2xhz4PemRZSDdoj9dxi7yJMXDFlqpYKUVANeDfUAFw6fHhi1wQBAAzkGsug97oi(var70);
                        if (var12 != -1) {
                           int var72 = -1867425045;
                           int var71 = var12;
                           this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                              var71, var72
                           );
                           int var91 = this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6;
                           MioEnum0098 var73 = MioEnum0098.CHESTPLATE;
                           int var95 = var73.m$$Zv1D9ITATMIFFxlT5YgvsX6hnquvQhxPKsSVcy5OB0ApgScmDcO7GusTN9BIA5MEbh2sWCf2Igm5by70pFAlMSjO2DutEA0ys();
                           int var76 = -95176377;
                           int var75 = var95;
                           int var74 = var91;
                           MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var74, var75, var76);
                        }
                     }
                  }
               }
            }
         }
      } else {
         int var21 = -178748028;
         AutoMaceModule var20 = this;
         var20.m$$D2IWkr2ueHxsXZSGWIxU2VsLn4goj5USmOqyfUsBi2DcgrxV3GPpi0EkcG3T0nIOUXVyZxEjNzzGBFktCat9U1SeyO9uw877g(var21);
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0508 var1) {
      MioType0508 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Pre) {
         if (this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT
            && this.m$$YK4zDWnePETaga2qtadLB9LqaXhGJgXeGIZgJN80bDtlYL21ZLonlENijlmE64YGjyKQZrcwOW6TyZimdaUuBE1xITR63k2bs
            && this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null) {
            this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = false;
            int var4 = -1036018400;
            MioType0557 var3 = this.m$$0ZGavhIAtrTVyk2sMobHtDndxRMpUni0gBVSpb7sgqbPzxNWltte9zZOgQ87JdRiqdQEsGSUdO73jfwAklsXplXVkR9d4MPn6;
            var3.reset(var4);
         }
      }
   }

   @MioContract0703
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = false;
      this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c = null;
      MioType0557 var2 = this.m$$0ZGavhIAtrTVyk2sMobHtDndxRMpUni0gBVSpb7sgqbPzxNWltte9zZOgQ87JdRiqdQEsGSUdO73jfwAklsXplXVkR9d4MPn6;
      var2.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
      int var4 = 943661039;
      MioType0052 var3 = this.m$$T011L6ftmGwk6PXBdZLgLNSitOezB6UoYn1nwckMPDtG8l1PxubR0ifplaWQzlZLoHMU4Z2cNKYZyfHM1EEEVUpVGeeiNrv9h;
      var3.reset(var4);
      int var6 = -811738718;
      MioType0707 var5 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
      var5.reset(var6);
   }

   public boolean m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Predicate var1) {
      AutoMaceModule var2 = this;
      if (var2.isToggled()
         && this.m$$YK4zDWnePETaga2qtadLB9LqaXhGJgXeGIZgJN80bDtlYL21ZLonlENijlmE64YGjyKQZrcwOW6TyZimdaUuBE1xITR63k2bs
         && this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null) {
         Entity var4 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
         Predicate var3 = var1;
         if (var3.test(var4)) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$qvTLNlOUQJ1rtigGiOJQMcjWnZFZV42iTRRULd9HiZF67V8kuvhAl3kt1lFTHc47GRk3U79KtI0dYyrrxBisirSQy50O6616r(int var1) {
      Predicate<Entity> lambdaLocal3 = var1x -> {
         ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Entity var2x = var1x;
         float var10000 = var2x.distanceTo((Entity)var3x);
         int var4 = 1092616192;
         if (var10000 <= 10.0F) {
            int var7 = -592275402;
            Entity var6 = var1x;
            AutoMaceModule var5 = this;
            if (var5.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(var6, var7)) {
               return true;
            }
         }

         return false;
      };
      AutoMaceModule var2 = this;
      return var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(lambdaLocal3);
   }

   private double m$$8yvcXC4RBRAH4zjnbH617Ig93oeohHmUOUCAOldoT2AjVQr0iqNTFHf2fG0TQi2QYltFy9v0fRFiBiTMztdyNuVIvEsB08Ici(int var1) {
      FireworksModule var10000 = (FireworksModule)NativeBridge.module(FireworksModule.class);
      int var3 = (-642667401 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
      FireworksModule var2 = var10000;
      if (!var2.m$$xp3BtP5YGpOrFhHUKVIFXEI8cBxPttcHOUD4HrERfoRfCawTbGc1EO6Y5NEuIPZSZxi2BqoXboD06bmygkdZLDU472ipHK2cT(var3)) {
         long var4 = 9218868437227405312L;
         return Double.POSITIVE_INFINITY;
      }

      int var8 = (573859382 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      Entity var7 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
      AutoMaceModule var6 = this;
      double var11;
      if (var6.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(var7, var8)) {
         long var9 = 4621819117588971520L;
         var11 = 10.0;
      } else {
         var11 = 0.0;
      }

      return var11;
   }

   private boolean m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(Entity var1, int var2) {
      int var5 = ((277713662 + var2 >>> 15 | 277713662 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
      Entity var4 = var1;
      MioType0265 var3 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
      double var10000 = var3.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var4, var5);
      long var6 = 4633641066610819072L;
      return var10000 <= 60.0;
   }

   public Entity m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(int var1) {
      return !this.m$$YK4zDWnePETaga2qtadLB9LqaXhGJgXeGIZgJN80bDtlYL21ZLonlENijlmE64YGjyKQZrcwOW6TyZimdaUuBE1xITR63k2bs
         ? null
         : this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
   }

   private void m$$uHljFKOjEUmhFDTus5zJdNFv9hzWmk7LSyDL4Ufp92Gy43PVtnUdO2cmtPuXVvLDifodoFKe7tqHCSZ8eLk9SCgsy2h3j8O87(int var1) {
      if (this.m$$D2d817pBsomEvQYlnMx1ehbW07HJZY81jMIvpmhoUoT3OTciLQLWBunAJHA8rWdnEARsRz4HkKDLsrxRsGHErfoboQzwfIwFB > 0) {
         boolean var10001 = this.m$$D2d817pBsomEvQYlnMx1ehbW07HJZY81jMIvpmhoUoT3OTciLQLWBunAJHA8rWdnEARsRz4HkKDLsrxRsGHErfoboQzwfIwFB
            == (((1599332802 + (protectionSeed ^ var1) ^ 16) >>> 10 | (1599332802 + (protectionSeed ^ var1) ^ 16) << 22) - (var1 << 15) ^ 1508734691);
         int var4 = (-1984397925 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
         boolean var3 = var10001;
         MioType1739 var2 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
         var2.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var3, var4);
         this.m$$D2d817pBsomEvQYlnMx1ehbW07HJZY81jMIvpmhoUoT3OTciLQLWBunAJHA8rWdnEARsRz4HkKDLsrxRsGHErfoboQzwfIwFB--;
      } else {
         int var5 = (907058774 ^ var1 >>> 4) - 815024356 ^ protectionSeed & var1;
         if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var5)) {
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var6).isOnGround()) {
               MioType0557 var10000 = this.m$$0ZGavhIAtrTVyk2sMobHtDndxRMpUni0gBVSpb7sgqbPzxNWltte9zZOgQ87JdRiqdQEsGSUdO73jfwAklsXplXVkR9d4MPn6;
               int var7 = -266286212;
               int var10002 = (Integer.reverseBytes(var7) ^ var1 - 37) + 43 << 16;
               int var8 = -266286212;
               int var9 = (var10002 | (Integer.reverseBytes(var8) ^ var1 - 37) + 43 >>> 16) ^ -1277497873;
               int var13 = Integer.reverse(var9) - 37;
               long var11 = 500L;
               MioType0557 var10 = var10000;
               if (!var10.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var11, var13)
                  && !this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT) {
                  int var16 = (
                        (((1709086929 ^ protectionSeed + var1) >>> 7 | (1709086929 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                           | (((1709086929 ^ protectionSeed + var1) >>> 7 | (1709086929 ^ protectionSeed + var1) << 25) ^ var1) << 29
                     )
                     ^ protectionSeed;
                  boolean var15 = true;
                  MioType1739 var14 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                  var14.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var15, var16);
               }
            }
         }
      }
   }

   private void m$$3k0PrJq3O8KtstSayckwrNeLIwhr1GTEcsZn80jRbew95sjOUs42tZv0F75FqHisRnunmwRKxz4GBX1CAH72qVktkUiPvmxHu(int var1) {
      int var10 = ((900036734 + var1 >>> 5 | 900036734 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      AutoMaceModule var9 = this;
      if (!var9.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ(var10)) {
         int var12 = (1279742540 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
         MioType0707 var11 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
         var11.reset(var12);
      } else {
         double var4;
         label69: {
            ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10000 = ((Entity)var13).getY();
            Entity var14 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
            double var2 = var10000 - var14.getBoundingBox().maxY;
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var97 = ((Entity)var15).getEntityPos();
            Entity var16 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
            Vec3d var10001 = var16.getEntityPos();
            int var17 = -1250776719;
            int var10002 = (Integer.reverseBytes(var17) ^ var1 - 37) + 43 << 16;
            int var18 = -1250776719;
            int var19 = (var10002 | (Integer.reverseBytes(var18) ^ var1 - 37) + 43 >>> 16) ^ -1277497873;
            int var22 = Integer.reverse(var19) - 37;
            Vec3d var21 = var10001;
            Vec3d var20 = var97;
            var4 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var20, var21, var22);
            MioType0042 var23 = this.m$$FQRvYQK955JbSvoxLp9OAgVO8zfyjql7BwrpexITuUCr2XCKPrh3OzduRTIYoHMgEJGmAka64YL744xpnMvm0OL9cvD7Nnpk3;
            Float var24 = (Float)var23.getValue();
            if (!(var2 > var24.floatValue())) {
               int var26 = -2137273664 - (1277497913 | var1) ^ var1 >>> 1;
               AutoMaceModule var25 = this;
               if (!var25.m$$wmOQherYlA1stEepUBrGTRrNOu3ASn0xEznf8E8gAjAUva5R7fZ3Uvh72fGf0KGfo6v96o4qULyE4T4NUoPKRDtMZ1WJxDGnJ(var26)) {
                  break label69;
               }
            }

            this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT = true;
         }

         boolean var98;
         label64: {
            ElytraFlyModule var27 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
            if (var27.isToggled()) {
               MioType0042 var28 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
               if (var28.getValue() == ElytraFlyModule.MioEnum0824.CONTROL) {
                  var98 = true;
                  break label64;
               }
            }

            var98 = false;
         }

         boolean var6;
         label78: {
            var6 = var98;
            if (this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT) {
               MioType0042 var29 = this.m$$eHm9ZAtRpvORoPOHQpOlP27AcrHUvSIUbSw8Skf9T9237eMpTaKoR2pJW38mDPF8wfCvCOThJdnGO2WAonDT9hmTvYCnMhECu;
               Boolean var30 = (Boolean)var29.getValue();
               label55:
               if (var30) {
                  int var31 = ((-1233844678 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1233844678 - (protectionSeed ^ var1) ^ var1 + 31) << 19)
                     ^ -1277497897;
                  if (!MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var31)) {
                     int var32 = (int)(-2013175543L ^ var1 >>> 8);
                     if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var32)) {
                        break label55;
                     }
                  }

                  AuraModule var99 = (AuraModule)NativeBridge.module(AuraModule.class);
                  int var35 = 1913575283 - (1277497913 | var1) ^ var1 >>> 1;
                  MioType0042 var34 = ((AuraModule)NativeBridge.module(AuraModule.class)).m$$BjWkOyIP7tm8ZbEBJ5OBqtXUcJdhmyqD81eTzGt0aRZzsQInqg57s5tELsyxo5r7CRF0rKYuSiyig2VWk3KM2ZrioZNNBZZnr;
                  AuraModule var33 = var99;
                  float var7 = var33.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var34, var35);
                  if (var6) {
                     MioType0042 var36 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$UIKb97YpDuDAqF4SOyMGvuExhMPt1LBjdSJM4Pm8EVxhZGSvH91K2wNkXGMdK2joyHdzzDYFRWb9CDFUljT46Qtrkfv4OETOK;
                     Float var37 = (Float)var36.getValue();
                     float var100 = var37;
                     FireworksModule var108 = (FireworksModule)NativeBridge.module(FireworksModule.class);
                     int var40 = ((1098309347 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                        - ((protectionSeed ^ var1) & 0xFF);
                     boolean var39 = false;
                     FireworksModule var38 = var108;
                     float var8 = var100
                        + var38.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var39, var40);
                     MioType0707 var101 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
                     Entity var109 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
                     double var115 = var7;
                     double var10003 = var8;
                     MioType0042 var41 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$FvPkjm2EbWQ975kMBTXzyyboBcWwsdzNTTiPjrUns5oAkf9Tu1KswsaGpw4v1myhwzHm99B1c4oRccvwHYEShG8JstkcVaBEB;
                     Float var42 = (Float)var41.getValue();
                     double var10004 = var42.floatValue();
                     MioType0042 var43 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$7AXwnVx2RBFlEq1jOm2tEyhJYeOXzPIZG15yiVEzteGNVpCP0wqbNhM3y3g21THCkNA0mjKPSbQnbwMac5SQOI1JzQRlNIFF2;
                     Float var44 = (Float)var43.getValue();
                     double var53 = var44.floatValue();
                     double var51 = var10004;
                     double var49 = var10003;
                     double var47 = var115;
                     Entity var46 = var109;
                     MioType0707 var45 = var101;
                     var45.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var46, var47, var49, var51, var53
                     );
                  } else {
                     MioType0707 var102 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
                     Entity var110 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
                     double var116 = var7;
                     int var55 = ((-1720134263 + (protectionSeed - var1) >>> 6 | -1720134263 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
                     int var57 = Integer.reverseBytes(var55) ^ protectionSeed;
                     AutoMaceModule var56 = this;
                     double var63 = var56.m$$8yvcXC4RBRAH4zjnbH617Ig93oeohHmUOUCAOldoT2AjVQr0iqNTFHf2fG0TQi2QYltFy9v0fRFiBiTMztdyNuVIvEsB08Ici(var57);
                     boolean var62 = true;
                     double var60 = var116;
                     Entity var59 = var110;
                     MioType0707 var58 = var102;
                     var58.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var59, var60, var62, var63);
                  }
                  break label78;
               }
            }

            int var66 = ((1636140074 + var1 >>> 15 | 1636140074 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            MioType0707 var65 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
            var65.reset(var66);
         }

         if (var6) {
            int var68 = (int)(625466247L ^ var1 >>> 8);
            MioType0707 var67 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
            if (var67.isActive(var68)) {
               ElytraFlyModule var103 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
               MioType0707 var111 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
               int var69 = (1980652168 ^ var1 << 3) + 11786989 ^ var1;
               int var71 = Integer.reverse(var69) - protectionSeed;
               MioType0707 var70 = var111;
               int var112 = var70.m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l(var71) ? -1 : 0;
               int var74 = ((2047049054 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF);
               int var73 = var112;
               ElytraFlyModule var72 = var103;
               var72.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var73, var74);
            } else if (this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT) {
               MioType0042 var75 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$UIKb97YpDuDAqF4SOyMGvuExhMPt1LBjdSJM4Pm8EVxhZGSvH91K2wNkXGMdK2joyHdzzDYFRWb9CDFUljT46Qtrkfv4OETOK;
               Float var76 = (Float)var75.getValue();
               float var113 = var76;
               int var77 = 22528071;
               int var117 = (Integer.reverseBytes(var77) ^ var1 - 37) + 43 << 16;
               int var78 = 22528071;
               int var79 = (var117 | (Integer.reverseBytes(var78) ^ var1 - 37) + 43 >>> 16) ^ -1277497873;
               int var80 = Integer.reverse(var79) - 37;
               if (var4 < var113 * Float.intBitsToFloat(var80)) {
                  ElytraFlyModule var104 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
                  int var83 = (((1158402495 ^ var1 + 14) + 19 >>> 19 | (1158402495 ^ var1 + 14) + 19 << 13) ^ protectionSeed) - 14;
                  byte var82 = -1;
                  ElytraFlyModule var81 = var104;
                  var81.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var82, var83);
               }
            } else {
               ElytraFlyModule var105 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
               int var84 = (-1359553002 ^ var1 << 3) + 11786989 ^ var1;
               int var87 = Integer.reverse(var84) - protectionSeed;
               byte var86 = 1;
               ElytraFlyModule var85 = var105;
               var85.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var86, var87);
            }
         }

         MioType0626 var106 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         int var88 = (-227249664 ^ var1 << 3) + 11786989 ^ var1;
         int var90 = Integer.reverse(var88) - protectionSeed;
         MioType0626 var89 = var106;
         var89.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var90);
         MioType0626 var107 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         int var92 = (((1793353778 ^ var1 + 18) + 19 >>> 19 | (1793353778 ^ var1 + 18) + 19 << 13) ^ protectionSeed) - 18;
         AutoMaceModule var91 = this;
         float[] var114 = var91.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(var92);
         int var118 = (2013255646 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         boolean var96 = true;
         int var95 = var118;
         float[] var94 = var114;
         MioType0626 var93 = var107;
         var93.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var94, var95, var96);
      }
   }

   private void m$$NeYCh7oJfjjmTXHOhbYdIpZTkPdExD1gpO9hpmbPb0wS8lrnjvhhTdr4xWE2jGlm8JsoulCD14UNx1MWLQJNNvNBK2FMGXcx0(int var1) {
      if (this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null) {
         int var4 = (-1985393594 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
         if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var4)) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var5).isOnGround()) {
               int var7 = ((-506778271 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF);
               ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!MioType0869.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5((Entity)var6, var7)) {
                  MioType0557 var10000 = this.m$$KweJheituLm8EhOk2eSvKeSCZbFDXRUAOtmxq4nKNexNvad9vFByQym3R8w9Xdu3LhrUvDNon32ZKj3BtuvY9aZM5W5oai4zr;
                  int var8 = -1218962401;
                  int var10002 = (Integer.reverseBytes(var8) ^ var1 - 37) + 43 << 16;
                  int var9 = -1218962401;
                  int var10 = (var10002 | (Integer.reverseBytes(var9) ^ var1 - 37) + 43 >>> 16) ^ -1277497873;
                  int var14 = Integer.reverse(var10) - 37;
                  long var12 = 400L;
                  MioType0557 var11 = var10000;
                  if (var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var14)) {
                     int var15 = (1534205671 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
                     int var2 = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var15);
                     boolean var17 = true;
                     Item var16 = Items.FIREWORK_ROCKET;
                     MioType1253.MioType1254 var3 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                        var16, var17
                     );
                     MioType1253.MioType1254 var18 = var3;
                     if (var18.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
                        MioType1253.MioType1254 var19 = var3;
                        MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19);
                        ClientPlayerInteractionManager var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                        ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        MioType1253.MioType1254 var20 = var3;
                        Hand var23 = var20.c();
                        ClientPlayerEntity var22 = var10001;
                        ClientPlayerInteractionManager var21 = var32;
                        var21.interactItem((PlayerEntity)var22, var23);
                        MioType0038 var33 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
                        MioType1253.MioType1254 var24 = var3;
                        Hand var34 = var24.c();
                        MioEnum0366 var27 = MioEnum0366.INTERACT;
                        Hand var26 = var34;
                        MioType0038 var25 = var33;
                        var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27);
                        MioType1253.MioType1254 var29 = var3;
                        int var28 = var2;
                        MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29);
                        int var31 = (1940474449 + (~var1 & protectionSeed) ^ var1 >>> 3) - -815024360;
                        MioType0557 var30 = this.m$$KweJheituLm8EhOk2eSvKeSCZbFDXRUAOtmxq4nKNexNvad9vFByQym3R8w9Xdu3LhrUvDNon32ZKj3BtuvY9aZM5W5oai4zr;
                        var30.reset(var31);
                     }

                     return;
                  }
               }

               return;
            }
         }
      }
   }

   private void m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx(int var1) {
      if (this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null) {
         int var4 = (((692301071 ^ var1 + 9) + 18 >>> 18 | (692301071 ^ var1 + 9) + 18 << 14) ^ protectionSeed) - 9;
         Entity var3 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
         AutoMaceModule var2 = this;
         if (var2.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var3, var4)) {
            this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c = null;
         }
      }

      if (this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c == null) {
         int var5 = 1236451953;
         int var10001 = (Integer.reverseBytes(var5) ^ var1 - 37) + 43 << 16;
         int var6 = 1236451953;
         int var7 = (var10001 | (Integer.reverseBytes(var6) ^ var1 - 37) + 43 >>> 16) ^ -1277497873;
         int var9 = Integer.reverse(var7) - 37;
         AutoMaceModule var8 = this;
         var8.m$$73LD5do3QLVgoKGJqSp9RvUUL5mFSJiFjOb4FBnsLz6xqMy8y7QrGxUIFATsf0MXiKrnvKQ49L65rgXc5A4GpfqZvkgm6iB6k(var9);
      }

      int var11 = ((-2065583814 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-2065583814 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1277497897;
      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((PlayerEntity)var10, var11)) {
         this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c = null;
      }
   }

   private void m$$pLzInQkcFdij81xYWQrkU3Hi6LzIjiyM1gqTOsLXfW2TtZ6V91961IC8QuSK2Hxn3behxf5bhK3p3b3xXSQ3MbEj91uoTQmjd(int var1) {
      Predicate<ItemStack> var10001 = MioType0373::m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW;
      boolean var3 = true;
      Predicate<ItemStack> lambdaLocal2 = var10001;
      MioType1253.MioType1254 var4 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         lambdaLocal2, var3
      );
      this.m$$YK4zDWnePETaga2qtadLB9LqaXhGJgXeGIZgJN80bDtlYL21ZLonlENijlmE64YGjyKQZrcwOW6TyZimdaUuBE1xITR63k2bs = var4.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S();
   }

   private void m$$73LD5do3QLVgoKGJqSp9RvUUL5mFSJiFjOb4FBnsLz6xqMy8y7QrGxUIFATsf0MXiKrnvKQ49L65rgXc5A4GpfqZvkgm6iB6k(int var1) {
      Function<Entity, Integer> lambdaLocal3 = this::m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx;
      Comparator var10000 = Comparator.comparing(lambdaLocal3);
      MioType0042 var4 = this.m$$hZXwO4xSQ6uPlmsLXK0YmP4ZETxcBApUnSMkx7a6K7OEjsmB1XzSa0DZYo4MAmxZAEo3a38UF8oPEcyXEicTU6QSzniQdVJcq;
      MioEnum0512 var5 = (MioEnum0512)var4.getValue();
      Comparator var7 = var5.m$$E3FJPmntuPH4HAbmtV3N98zrR7PpaE5WTaT8nNuSNUve7TccQ2ASeNfpBSy2DXakSnE441eV45VtHQxqJ4zBJE4IzxWaUcPxS();
      Comparator var6 = var10000;
      Comparator var2 = var6.thenComparing(var7);
      MioType1443 var10001 = new MioType1443();
      int var9 = (-900097624 + (~var1 & protectionSeed) ^ var1 >>> 3) - -815024360;
      MioType0042 var8 = this.m$$4fk4zuSSb9j6imHLTMUceIN3eo2mmL7P0GbPtmBAyZG5E78QK0qtb3tXyV45yUBUR3NUdFve4OiEfQQHO0q2lx3NYgNc10Tsi;
      float var10002;
      if (var8.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var9)) {
         int var10 = ((587956322 + (protectionSeed - var1) >>> 6 | 587956322 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var11 = Integer.reverseBytes(var10) ^ protectionSeed;
         var10002 = Float.intBitsToFloat(var11);
      } else {
         MioType0042 var12 = this.m$$4fk4zuSSb9j6imHLTMUceIN3eo2mmL7P0GbPtmBAyZG5E78QK0qtb3tXyV45yUBUR3NUdFve4OiEfQQHO0q2lx3NYgNc10Tsi;
         Float var13 = (Float)var12.getValue();
         var10002 = var13;
      }

      int var16 = (int)(445010984L ^ var1 >>> 8);
      float var15 = var10002;
      MioType1443 var14 = var10001;
      var10001 = var14.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var15, var16);
      int var19 = ((159638876 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      boolean var18 = true;
      MioType1443 var17 = var10001;
      var10001 = var17.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var18, var19);
      MioType0042 var20 = this.m$$W06KGhpWvIoV0mF2VYbuNl5XM7hhPsOhue7zKXEFqtCR4PVzxtYyI54LpyTZ79j9Jp5x7vfnqrU4o3IXQtc66YCDKvwcPUBLF;
      Boolean var21 = (Boolean)var20.getValue();
      boolean var55 = !var21;
      int var24 = (-223864360 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
      boolean var23 = var55;
      MioType1443 var22 = var10001;
      var10001 = var22.m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(var23, var24);
      Predicate<Entity> lambdaLocal26 = this::m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt;
      MioType1443 var25 = var10001;
      var10001 = var25.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(lambdaLocal26);
      MioType0042 var27 = this.m$$NKF9E9uBaTOTJ9da3oObPb1eCrG3RTI0aBlk8DZvauXhRsWf5O2yyUJRZN5sIkpzhtm2cmOiGy7naZycee7fpJc7uT8T23zul;
      Boolean var28 = (Boolean)var27.getValue();
      boolean var56 = var28;
      int var31 = ((-514893754 + var1 >>> 15 | -514893754 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      boolean var30 = var56;
      MioType1443 var29 = var10001;
      var10001 = var29.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(var30, var31);
      MioType0042 var32 = this.m$$Yaq7uSbiAgiUSH4gzaRSdKO89H8jWepza92cGx2E2ibCh7LJTtgilscZDJVguLZLNGleNhSvsOd9AsVHaRpLKBR9HPXNqLOdm;
      Boolean var33 = (Boolean)var32.getValue();
      boolean var57 = var33;
      int var36 = ((-769124342 + var1 >>> 15 | -769124342 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      boolean var35 = var57;
      MioType1443 var34 = var10001;
      var10001 = var34.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var35, var36);
      MioType0042 var37 = this.m$$2MXV0fRoRjE9zLWopnKahmET6l9s3PKKJJwytkH2LZmHRO3LNE7ltd92GOQZZklENuG5ZUivv3MxjjBkhlTq07jQDZxjOlvse;
      Boolean var38 = (Boolean)var37.getValue();
      boolean var58 = var38;
      int var39 = ((-1294293156 + (protectionSeed - var1) >>> 6 | -1294293156 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var42 = Integer.reverseBytes(var39) ^ protectionSeed;
      boolean var41 = var58;
      MioType1443 var40 = var10001;
      var10001 = var40.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(var41, var42);
      Comparator var44 = var2;
      MioType1443 var43 = var10001;
      var10001 = var43.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var44);
      int var46 = ((1605886280 + var1 >>> 5 | 1605886280 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      MioType1443 var45 = var10001;
      this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c = var45.m$$ek4o8RnwSluoVK5UdOtKdnzwmuMQyoqp2LtaASzc1lMmJRHkH3O7I2Bs3PCLPr8ribc1K1Pznu2XCjcNgwrtSdqipU8feQjfd(
         var46
      );
   }

   private int m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(Entity var1) {
      if (var1 instanceof PlayerEntity var2) {
         int var5 = -662346780;
         PlayerEntity var4 = var2;
         MioType0973 var3 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         return var3.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var4, var5) ? 0 : 1;
      } else {
         return 1;
      }
   }

   private boolean m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(Entity var1) {
      MioType0042 var7 = this.m$$eHm9ZAtRpvORoPOHQpOlP27AcrHUvSIUbSw8Skf9T9237eMpTaKoR2pJW38mDPF8wfCvCOThJdnGO2WAonDT9hmTvYCnMhECu;
      Boolean var8 = (Boolean)var7.getValue();
      int var2 = var8 ? 3 : 1;
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var3 = ((Entity)var9).getEyePos();
      Entity var10 = var1;
      Vec3d var4 = var10.getEntityPos();
      MioType0042 var11 = this.m$$4fk4zuSSb9j6imHLTMUceIN3eo2mmL7P0GbPtmBAyZG5E78QK0qtb3tXyV45yUBUR3NUdFve4OiEfQQHO0q2lx3NYgNc10Tsi;
      Float var12 = (Float)var11.getValue();
      double var15 = var12.floatValue();
      Vec3d var14 = var4;
      Vec3d var13 = var3;
      if (!var13.isInRange((Position)var14, var15)) {
         return false;
      }

      Entity var17 = var1;
      Box var10000 = var17.getBoundingBox();
      double var19 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      Box var18 = var10000;
      Box var5 = var18.expand(var19);
      int[] var6 = new int[]{0};
      BiFunction<Object, BlockPos, Boolean> var10003 = (var4x, var5x) -> {
         BlockPos var8x = var5x;
         ClientWorld var7x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var6x = ((World)var7x).getBlockState(var8x);
         BlockPos var10x = var5x;
         Box var9x = var5;
         if (var9x.contains(var10x)) {
            return null;
         }

         BlockPos var13x = var5x;
         ClientWorld var12x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var11x = var6x;
         VoxelShape var14x = ((AbstractBlockState)var11x).getCollisionShape((BlockView)var12x, var13x);
         if (!var14x.isEmpty()) {
            if (++var6[0] > var2) {
               boolean var15x = true;
               return var15x;
            }

            int var18x = 1016048828;
            BlockPos var17x = var5x;
            AutoMaceModule var16 = this;
            if (var16.m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(var17x, var18x)) {
               return null;
            }

            boolean var19x = true;
            return var19x;
         } else {
            return null;
         }
      };
      Function<Object, Boolean> lambdaLocal25 = var0 -> {
         boolean var1x = false;
         return var1x;
      };
      BiFunction<Object, BlockPos, Boolean> lambdaLocal24 = var10003;
      Object var23 = null;
      Vec3d var22 = var4;
      Vec3d var21 = var3;
      Boolean var26 = (Boolean)BlockView.raycast(var21, var22, var23, lambdaLocal24, lambdaLocal25);
      return !var26;
   }

   private boolean m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(BlockPos var1, int var2) {
      int var3 = 0;
      Box var4 = new Box(var1);
      long var7 = 4602678819172646912L;
      long var9 = -4620693217682128896L;
      long var11 = 4602678819172646912L;
      double var18 = 0.5;
      double var16 = -0.5;
      double var14 = 0.5;
      Box var13 = var4;
      var4 = var13.expand(var14, var16, var18);
      Box var20 = var4;
      Iterable var21 = BlockPos.iterate(var20);
      Iterator var5 = var21.iterator();

      while (true) {
         Iterator var22 = var5;
         if (!var22.hasNext()) {
            int var30 = (-889685660 ^ var2 << 3) + 11786989 ^ var2;
            return var3 > Integer.reverse(var30) - protectionSeed;
         }

         Iterator var23 = var5;
         BlockPos var6 = (BlockPos)var23.next();
         BlockPos var25 = var6;
         ClientWorld var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var10000 = ((World)var24).getBlockState(var25);
         BlockPos var28 = var6;
         ClientWorld var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var26 = var10000;
         VoxelShape var29 = ((AbstractBlockState)var26).getCollisionShape((BlockView)var27, var28);
         if (var29.isEmpty()) {
            var3++;
         }
      }
   }

   private boolean m$$wmOQherYlA1stEepUBrGTRrNOu3ASn0xEznf8E8gAjAUva5R7fZ3Uvh72fGf0KGfo6v96o4qULyE4T4NUoPKRDtMZ1WJxDGnJ(int var1) {
      int var2 = 0;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var3 = ((Entity)var6).getBoundingBox();
      double var8 = var3.maxY;
      Box var7 = var3;
      var3 = var7.withMinY(var8);
      long var10 = 4607182418800017408L;
      long var12 = 4607182418800017408L;
      double var19 = 1.0;
      double var17 = 0.0;
      double var15 = 1.0;
      Box var14 = var3;
      var3 = var14.expand(var15, var17, var19);
      Box var21 = var3;
      Iterable var22 = BlockPos.iterate(var21);
      Iterator var4 = var22.iterator();

      while (true) {
         Iterator var23 = var4;
         if (!var23.hasNext()) {
            return var2 > ((-1562784726 + var1 >>> 5 | -1562784726 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         }

         Iterator var24 = var4;
         BlockPos var5 = (BlockPos)var24.next();
         BlockPos var25 = var5;
         var5 = var25.up();
         BlockPos var27 = var5;
         ClientWorld var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var10000 = ((World)var26).getBlockState(var27);
         BlockPos var30 = var5;
         ClientWorld var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var28 = var10000;
         VoxelShape var31 = ((AbstractBlockState)var28).getCollisionShape((BlockView)var29, var30);
         if (!var31.isEmpty()) {
            var2++;
         }
      }
   }

   private int m$$jxSvxIGulpyl6xaGAHWvFmO1EncvMwDjXV2xhz4PemRZSDdoj9dxi7yJMXDFlqpYKUVANeDfUAFw6fHhi1wQBAAzkGsug97oi(int var1) {
      java.util.function.Predicate<net.minecraft.item.ItemStack> var10000 = this::m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl;
      boolean var4 = false;
      Predicate<ItemStack> lambdaLocal3 = var10000;
      int var2 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal3, var4);
      if (var2 == -1) {
         var10000 = ItemStack::isEmpty;
         boolean var6 = false;
         Predicate<ItemStack> lambdaLocal5 = var10000;
         var2 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal5, var6);
      }

      return var2;
   }

   private void m$$D2IWkr2ueHxsXZSGWIxU2VsLn4goj5USmOqyfUsBi2DcgrxV3GPpi0EkcG3T0nIOUXVyZxEjNzzGBFktCat9U1SeyO9uw877g(int var1) {
      if (this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 != -1) {
         int var10000 = this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6;
         MioEnum0098 var2 = MioEnum0098.CHESTPLATE;
         int var10001 = var2.m$$Zv1D9ITATMIFFxlT5YgvsX6hnquvQhxPKsSVcy5OB0ApgScmDcO7GusTN9BIA5MEbh2sWCf2Igm5by70pFAlMSjO2DutEA0ys();
         int var5 = ((-433624175 + var1 >>> 5 | -433624175 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         int var4 = var10001;
         int var3 = var10000;
         MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4, var5);
         int var6 = ((-1615594725 + (protectionSeed ^ var1) ^ 32) >>> 10 | (-1615594725 + (protectionSeed ^ var1) ^ 32) << 22) - (var1 << 10) ^ 719;
         if (MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var6)) {
            int var8 = ((821502955 + var1 >>> 15 | 821502955 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            AutoMaceModule var7 = this;
            var7.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var8);
         }

         this.m$$1FWve8dQNIx9cl426bNO8PMWDrNVtML7xPBDzPwWEbYApH0zb3Zjg2QqG5MiOFJR2ROTcsKRy7WmujSosqoj8ugfFF4m5WQE6 = -1;
      }
   }

   private void m$$GtumiE1eJlWfGzOIBymwNfCycEeUj4m9yy3Wn4KRzgn0dxtUC7xZCBzMaV4XNB6gqlzikJfTSbBubSBTYcFXfQr17zC7b88Ye(int var1) {
      if (this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ == -1) {
         Predicate<ItemStack> var10000 = var0 -> {
            Item var2x = Items.ELYTRA;
            ItemStack var1x = var0;
            if (var1x.isOf(var2x)) {
               int var4x = 2129156140;
               ItemStack var3x = var0;
               if (MioType1623.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3x, var4x) > 1) {
                  return true;
               }
            }

            return false;
         };
         boolean var5 = false;
         Predicate<ItemStack> lambdaLocal4 = var10000;
         int var20 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal4, var5);
         int var7 = (-1850647831 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 16777216;
         int var6 = var20;
         int var2 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var6, var7);
         if (var2 != -1) {
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var21 = ((PlayerEntity)var8).getInventory();
            MioEnum0098 var9 = MioEnum0098.CHESTPLATE;
            int var11 = var9.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb();
            PlayerInventory var10 = var21;
            ItemStack var3 = var10.getStack(var11);
            MioEnum0098 var12 = MioEnum0098.CHESTPLATE;
            int var10001 = var12.m$$Zv1D9ITATMIFFxlT5YgvsX6hnquvQhxPKsSVcy5OB0ApgScmDcO7GusTN9BIA5MEbh2sWCf2Igm5by70pFAlMSjO2DutEA0ys();
            int var15 = ((-1652813796 + (protectionSeed ^ var1) ^ 33) >>> 10 | (-1652813796 + (protectionSeed ^ var1) ^ 33) << 22) - (var1 << 14) ^ 5755;
            int var14 = var10001;
            int var13 = var2;
            MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var13, var14, var15);
            int var17 = -994250819 - (1277497913 | var1) ^ var1 >>> 1;
            AutoMaceModule var16 = this;
            var16.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var17);
            ItemStack var19 = var3;
            AutoMaceModule var18 = this;
            if (var18.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var19)) {
               this.m$$PlMM9fg1MUt9atRxajjjTCyx3b5nWTwa0NDfqt0HAt1T1grAcZIUMpPSrUFxj8ytUzovA58lnPEH1tk5E32DqS7x5VrwXE0vZ = var2;
            }
         }
      }
   }

   private boolean m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(Entity var1, int var2) {
      Entity var3 = var1;
      if (!var3.isAlive()) {
         return true;
      }

      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var4).getEyePos();
      Entity var5 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
      Vec3d var10001 = var5.getEntityPos();
      MioType0042 var6 = this.m$$4fk4zuSSb9j6imHLTMUceIN3eo2mmL7P0GbPtmBAyZG5E78QK0qtb3tXyV45yUBUR3NUdFve4OiEfQQHO0q2lx3NYgNc10Tsi;
      Float var7 = (Float)var6.getValue();
      double var10 = var7.floatValue();
      Vec3d var9 = var10001;
      Vec3d var8 = var10000;
      if (!var8.isInRange((Position)var9, var10)) {
         return true;
      }

      ClientWorld var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Entity var12 = var1;
      int var14 = var12.getId();
      ClientWorld var13 = var18;
      if (var13.getEntityById(var14) == null) {
         return true;
      }

      int var17 = ((-868340976 + var2 >>> 5 | -868340976 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      Entity var16 = var1;
      MioType0973 var15 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
      return var15.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var16, var17);
   }

   private boolean m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(ItemStack var1) {
      TagKey var3 = ItemTags.CHEST_ARMOR;
      ItemStack var2 = var1;
      return var2.isIn(var3);
   }

   private void m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(int var1) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var3 = (-1107743817 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      AntiCheatModule var2 = var10000;
      if (var2.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var3)) {
         MioType0042 var4 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$J45aiz3r6mnO6q2WLzGCm7Mm7X3YZSmUWJa4eN3igPnEiJd8xm9Xz8IS0qbzL75rLEdid1lboJPyvXV7tzfj7WiSGUB8BIx10;
         if (var4.getValue() == MioEnum1289.MOTION) {
            if (this.m$$D2d817pBsomEvQYlnMx1ehbW07HJZY81jMIvpmhoUoT3OTciLQLWBunAJHA8rWdnEARsRz4HkKDLsrxRsGHErfoboQzwfIwFB != 0) {
               return;
            }

            this.m$$D2d817pBsomEvQYlnMx1ehbW07HJZY81jMIvpmhoUoT3OTciLQLWBunAJHA8rWdnEARsRz4HkKDLsrxRsGHErfoboQzwfIwFB = (-658636649 ^ var1 >>> 4) - 815024356
               ^ protectionSeed & var1;
            return;
         }
      }

      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ((PlayerEntity)var5).startGliding();
      int var6 = (1304387499 + (~var1 & protectionSeed) ^ var1 >>> 3) - -815024360;
      MioType1000.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var6);
   }

   public float[] m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(int var1) {
      Entity var6 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
      Vec3d var10000 = var6.getEntityPos();
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10001 = ((Entity)var7).getEyePos();
      int var10 = ((437043909 + (protectionSeed ^ var1) ^ 30) >>> 10 | (437043909 + (protectionSeed ^ var1) ^ 30) << 22) - (var1 << 14) ^ 46042;
      Vec3d var9 = var10001;
      Vec3d var8 = var10000;
      float var28 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var8, var9, var10);
      int var11 = (
            (((1120894546 ^ protectionSeed + var1) >>> 7 | (1120894546 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((1120894546 ^ protectionSeed + var1) >>> 7 | (1120894546 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      boolean var2 = var28 < Float.intBitsToFloat(var11);
      Entity var12 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
      var10000 = var12.getEntityPos();
      Entity var13 = this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c;
      double var10002 = var13.getHeight();
      double var19 = 0.0;
      double var17 = var10002;
      double var15 = 0.0;
      Vec3d var14 = var10000;
      Vec3d var3 = var14.add(var15, var17, var19);
      int var22 = (
            (((-1563078718 ^ protectionSeed + var1) >>> 7 | (-1563078718 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1563078718 ^ protectionSeed + var1) >>> 7 | (-1563078718 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      Vec3d var21 = var3;
      float[] var4 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var21, var22);
      if (this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT) {
         int var24 = (int)(-1649254623L ^ var1 >>> 8);
         MioType0707 var23 = this.m$$whNCIwDqocRwrDNfPWjVLl7NMd0YDCiHQrv8CurNN81I7CiUZ4Chcu5cPUlLQMJRlNZf26KLYnL3xPCBjMqeAemrOjMdJNvFw;
         float[] var5 = var23.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE(var24);
         return var5 != null ? var5 : var4;
      } else {
         float[] var30 = new float[(int)(9881527L ^ var1 >>> 8)];
         float var25 = var4[0]
            + (var2 ? ((-259449822 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-259449822 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1277497897 : 0);
         var30[0] = MathHelper.wrapDegrees(var25);
         MioType0042 var26 = this.m$$JkDwGAnCUlgkoAaIi6NNdTvUcRLwcUtn31lYDRhfpEfEs3FF4NvR9ELnkHQoViGhP5PuVsIzQNG5Wykn39dOvHKRCUKCAN37R;
         Float var27 = (Float)var26.getValue();
         var30[1] = -var27;
         return var30;
      }
   }

   public boolean m$$RwiKpY35cv4d6LGi7wQQsf3AxBQRU1b6msKsBsy32jJn3uKiC82aQDXnpwXxUGLhH93pcTN3xQmLNLsi5okKK1jkXYsedbDAS(int var1) {
      return this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT;
   }

   public boolean m$$T9B3qjC2eUlnJC3OyYQ6ouUEhXd2YLrB4VSkNgdMJ2RJL6kgVlUkSYQ7MnelDt6ffTnMytlI7R9YJgv0t925qGvxVppYrH6Cy(int var1) {
      return this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null
         && this.m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT;
   }

   public boolean m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ(int var1) {
      if (this.m$$TsMeBUzHdcoc5vGbloEOWHquGa8KFRxvVHuq0Wx78xvPArGJNlurxkKVxmVPCW6eq3Kbwg0f8xuPwZsFM2LHFbGRYYlr2Mi0c != null) {
         MioType0557 var10000 = this.m$$19wEHE5jnJmphOUCVYaqw9ER4htbwuX4efbzxYbSh4Rwcv9Bctxy43ju4DBgVqI9XpE8G1PDS0VacNfMRsayBZBXUTA4MNAIO;
         int var2 = (843963457 ^ var1 << 3) + 11786989 ^ var1;
         int var6 = Integer.reverse(var2) - protectionSeed;
         long var4 = 100L;
         MioType0557 var3 = var10000;
         if (!var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var6)
            && this.m$$YK4zDWnePETaga2qtadLB9LqaXhGJgXeGIZgJN80bDtlYL21ZLonlENijlmE64YGjyKQZrcwOW6TyZimdaUuBE1xITR63k2bs) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "u\u001e=\t+\f\u00d1\u00a0\u00a4",
         "5\u0086\u00bbd\u00e0o\u00a8\u00c9\u008c\u001c\u00f2\u00a2\u00c6\u0095\u00e8\u00fa\u00de\u00db\u00ec\u0092\u00f4\u0019\u0013\u00c0\u00891~\u00ee\u00b3\u0097\u001b4)*\u00eb\u00f5\u009d\u009c\u00f8I\u00ee`\u00a1\u00bf\u0011\u00ca3\u0015\u00f9\u00aa\u00d8\u009f\u00f1\u00eaz4\u00f3\u00b0\u00d77\u00b5\u000f\u00ea\u00b0F\u00ac\u00d4\u00b5\u00d1\u0012\u00cd\u00c6\u0007\u0019Li!\u00ec\u0005\u00d6%=",
         "\u00fe\f\u00c25\u00efEz\u0080",
         "\u00cePt7\u0002\u00ec\u00f0\u0010"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         -1268030444275847109L,
         6043607166475677804L,
         9135986590133991442L,
         -6275427618125278191L,
         -3400881977700777681L,
         -6631580991252910744L,
         7232390790421438823L,
         3876571724847261044L,
         -5415880914458114592L,
         2287160733430567692L,
         7127498616433440997L,
         -8592935538389266631L,
         1544698259044416080L,
         3716296381731203690L,
         4170988893747433371L,
         735122017203090859L,
         -8283038381305899833L,
         -8174334571871677341L,
         -1714681352708276622L,
         -4062467356828948584L,
         8142998630031873018L,
         -8028249947946674803L,
         1386567480740849561L,
         -5565607623349857863L,
         2439772737767424427L,
         -3367126446828412016L,
         -6551171674475447715L,
         -8973508232146454110L,
         -7646480754280838587L,
         -4670247764137727503L,
         3782038327752279745L,
         -2126272275642498628L,
         -3603617908450033663L,
         1525564800144834399L,
         -963566024005862846L,
         -5448692041250944358L,
         -5029713210923191059L,
         8526372807476342723L,
         3699622961949117930L,
         5213956384669769729L,
         -4829415160512316738L,
         -1000060043940618553L,
         -938541009756536267L,
         -901679586174310070L,
         8250256867576306984L,
         3189835883329577833L,
         -3796074264527971845L,
         3041607706134202058L,
         -6977087079828870857L,
         1933328040940504518L,
         1179479520353748187L,
         -2801025162713702297L,
         43321562066739435L,
         7255398810991096113L,
         6082141187904665460L,
         1812907851791368778L,
         -5977903137950565826L,
         -6505132541421252272L,
         3565018716141078618L,
         7957549062632666340L,
         288124136022555891L,
         3009951942054877937L,
         8982795691499927880L,
         -503170749113856941L,
         -4108941095467655946L,
         8083027657397711299L,
         -2021544486998629410L,
         1711781650688014533L,
         2120660805552733859L,
         4268653236968016349L,
         2139344699049727621L,
         -1803690172168553521L,
         -9009181771201015528L,
         8372085737930651741L,
         -930530902464669565L,
         -2046798891932299188L,
         2268914818320085348L,
         -9071944416734469146L,
         -3790950858295447196L,
         -3691490979435265344L,
         3665394364203619424L,
         -2498605042109244981L,
         -4391206707637968832L,
         4147800032244484487L,
         -742224706653739967L,
         4696569534217940901L,
         -446753293900924141L,
         -1533854478519884445L,
         5245979243945961199L,
         4204771081987850422L,
         -5071927763202313351L,
         -6610430824846475458L,
         -1372149012968965302L,
         7370303150092914639L,
         5502800390804743237L,
         -4906430736037464337L,
         6626042945670282316L,
         3025955806205237637L,
         -1655200064282432302L,
         -137693526614332484L,
         3367058217525079834L,
         1810950365734473011L,
         -6235806587846861840L,
         -7295401810626309589L,
         -1351090070223618480L,
         -2005544361549744454L,
         482277475496375439L,
         1644579390985594287L,
         5153304625097871127L,
         -2069586623150690054L,
         -8865427079177240503L,
         -2618056015085793061L,
         -3593347674142491700L,
         5881809850999632638L,
         -6992985296460410L,
         -7690289273916558172L,
         -3713199896034554859L,
         -6381831464922830724L,
         -2393316913092333892L,
         3064837122723387986L,
         -1224703473537045154L,
         -5063466394275087776L,
         4859868106615265504L,
         -6294760996428738971L,
         -5367532877144751692L,
         4945852402419760347L,
         -5904313411001681630L,
         7335701350168488227L,
         7319293018685764944L,
         8705410806582983423L,
         -8627805352867698622L,
         -3956200724362207458L,
         -3211098890915491103L,
         -7382400342638531902L,
         7225103240534958681L,
         3256904112931821154L,
         7291667261265675811L,
         4164280697456971503L,
         5797616819387255823L,
         5920296355392477549L,
         8240946119180945582L,
         7585720742672390933L,
         -3282882983264205100L,
         9121693154032692456L,
         8736747343626773943L,
         8616292768054117751L,
         -2615716499758040475L,
         7334262568668129934L,
         -400034488935423596L,
         296761891197073133L,
         -1265195542392712149L,
         6824974495457617257L,
         7743177681455020195L,
         3692206257992794450L,
         2757613587461064689L,
         6057198389611137805L,
         9057258443120309644L,
         9202158040290983452L,
         5710686422815630669L,
         7198530030261333317L,
         6689053890010526176L,
         3870970579614719604L,
         6070014550709738050L,
         8439259365872266116L,
         -5600443541610624233L,
         -3985816746086571361L,
         7336883778033922375L,
         8304275548874424737L,
         -7393517036637027531L,
         5419977859257938592L,
         -3365259806579931622L,
         5489319713733625308L,
         -8430897043052794143L,
         6749145790075800968L,
         336210509246588837L,
         -742737692002133733L,
         4683237488587125433L,
         -2616252577001527098L,
         5046398818263159648L,
         -1957321646159683871L,
         -5025785515258333284L,
         8661071378809785021L,
         -987632259979559201L,
         -7642619729087688493L,
         8510269373315778329L,
         7513423771377110415L,
         -416812819711764713L,
         -200453085935036542L,
         4375213670750782991L,
         8261722914620932834L,
         -4812012556072006815L,
         -2334570981998692557L,
         6076049893125579170L,
         -25463079217060211L,
         9148360867201909547L,
         -1593456052224914242L,
         8873938100372099040L,
         894697293449656941L,
         -8722120681736505479L,
         -6637369863017014419L,
         1586082091492934102L,
         4103357291046281801L,
         4292792871668026956L,
         8707523217516146887L,
         2445393937477117121L,
         4235854136805829354L,
         2540153612417855210L,
         8386791766128793285L,
         -5674431067535603484L,
         -6197904386765433075L,
         7747250357490287235L,
         -6298657625121962649L,
         877942855647981345L,
         -344827729164987807L,
         -6337895342171497181L,
         -8967182611159789821L,
         7871099126670395431L,
         8237512947645631527L
      };
      g = var2;
      Integer[] var3 = new Integer[218];
      h = var3;
      long[] var4 = new long[]{
         -7109117324974290756L,
         9159485771521916911L,
         6238947045646984809L,
         -9121496554187373223L,
         -2436477957675499249L,
         1196177850946356867L,
         5889537200521970706L,
         2747390025058293589L,
         -2977673719761300696L,
         -8189643987256302100L,
         9141353603477596494L,
         4027465849332462684L,
         8414918525151203856L,
         2952562731212306331L,
         1725725088068087122L,
         4659882859613943411L,
         4586211811245315388L,
         162332178325668512L,
         -3887132484942900821L,
         8031876637219151785L,
         6576768296381879733L,
         4487495855202966568L,
         8334981440193172289L,
         9034821684221202918L,
         1220137175285410564L,
         108633569844393204L,
         1733862210643258845L,
         3035244058850266271L,
         1673651725998475855L,
         1563556655981789273L,
         8004503485794448320L,
         325351309523377637L,
         657479072474711307L,
         4159778572313533257L,
         2895880325478301854L,
         1758871128550871837L,
         6213141125958915469L
      };
      i = var4;
      Long[] var5 = new Long[37];
      j = var5;
      Object[] var6 = new Object[]{
         "N6K_{<N6\\\u0003w3T}\\\u001dw&S\f\u000eF/l",
         "9C58IL9C\"dEC#\b\"zEV$yw.\u0012\u0017",
         boolean.class,
         "W\u001f%dk.W\u001f28g!MT2&g4J%b\u007f5u",
         float.class,
         "\fVP\n@f\u0007YAE(f\tVR",
         int.class,
         ".\u001eC_fx \u0017\u0004Wacm\u0016I\u0016FNz1&@n!1<^F\\v\u0010B\u000fjbD 9\u000bhhB{*;EC_\u0000M\u0019y]T4,!Bi&\u0012*\"\u0007AZ\u0017M\"x[o&+\u0014\u000bIY6I<^9Bv9^x~V;\b.teq\u0015\u001d\u001f{av\u00071\u0000j:[\u0013(\u0019\u007fw",
         "-=\u001b8^K-=\fdRD7v\fzRQ0\u0007]\"\u0000",
         double.class,
         "\u0003S\b!\u0019\u001f\u0003S\u001f}\u0015\u0010\u0019\u0018\u001fc\u0015\u0005\u001eiM=MA",
         "H[\u0007\fa>FR@\u0004f%\u000bS\rEG=JSC20\b|\u000b\u007f\bc\u001ak\rn\fN\u0010wiE1r\u0014V\u0007sYF\u001aVop7D#\u0014iA\"0eqDO$J Cnl'O\u001epP@6@5\u0011Dj(0#\u0013QZ)P\u0000O\nc,jhR\u000e]\u0000GbV\u0006\u007f\u0000_\bl\u000fG%X",
         "=0",
         "bw\u001a\u000e%Cbw\rR)Lx<\rL)Y\u007fMY\u0014~",
         "WTZp8mY]\u001dx?v\u0014\\P9aUtk\u0000Gbc\u007f[Mjb;\b\u0003\u001cv\u001dxPA S\u0007m\tt<Z\u0019rHV\u0007S\"kC|8~8O`A\u001fh\u000bl\u0002YDnej~]FL0WNe2)\u0010iuR\u0010m\u00170`b,X\tRsiM[\u0018Iu\tBz zW^\u0013T5",
         "\tY[4a`\u0002VJ{\u0000n\t]N!",
         "\u000e[#\t {\u0000Rd\u0001'`MS)@\u0004!\u0019xE3yF4qz\u0002\rX\r\u000b4\r\u0006S,\nO=1A \tc\u0000\u0006'\u001b\u000b}\u0003-sZSI,\u0004P\u000b]O\u0015\u0019&+P~\u00153r\u0006k9\f~^!IZ\u0002!NP_BV\u001dWV]l'\fy.KI'\u0007-\tPE\b?]2v[\u000f\f",
         "E^",
         "I+aBsZG\"&JtA\n#k\u000bPmi\t\u001dkNxE\u0007+x.BR\u001a:u@F\u0010\u001f*x\"dp)\u0005XQ@F>8\u001eBCG=8v(vL|\tiltB6\bniSe9y\u0019Xw}\u0007;])\rP\u0004\u0016F{|o\u001b\u001akXz`\u0017\u000eAO_n*8z,v`|}_T",
         void.class,
         "\u0002\u000fW\bA \f\u0006\u0010\u0000F;A\u0007]AG\u000bY$K\u0013x& X)\u0002c\u001a\u0015\u0007\u001a*[\u0019\u000b\b#Umw\r,,Vy\u001bW:>\u0004C\"\u0015\u00031<l\u0004!\u001b6Pl\u0004!\u0010N\u0001Lx^X;0\u0010+#.\u0016\u0004R\u0018)#\u0015\\X~\u0015\u001f\u0013\u0001z\u0000#\u0010;3\\'\"\rL?l\u001bV\u0019*\u0010~",
         "A\u000f7\u0004K*O\u0006p\fL1\u0002\u0007=M\u00122\u0014\\s\u0007gwd\u000f.+G\u000ba\u0001S\"\u0013\u0015~<i,S.\u00158X\u0005E\u0001V.{\u000ef2x+vY\u0014/\u001e\"O[{\u000fE\fu\ff&\u001d\u0003j/q\u0006I>l/g*h8W\u001eC/o\u0002P1v/n\u0001j\bqw@SjP{!Y\bn\rm",
         "$*B)dS*#\u0005!cHg\"H`<\u000f\r\u001e-\tzd;?\u0001(<\u000e(9\r\u0000L\b\u0011\u0019&\u0014=o=\n5 n_\u001e\u007f.\u0016\u007fW\u0010.X%GM+\f4%t};,\u0019*jw\n\u007f-\u0013HS/\u0006?*ui&\b\u000e\rbD\u0004\u0019\u0019|_t\u000f\u000e&*U\u0005\u0013\u0006\u0001\u000e~~\u001c-X\u0003`",
         "\u00056\u0011qD_\u000b?VyCDF>\u001b8XW^;HKNcP8Z.ah.\u001feX{_\r&t(J|\u001bbkx[x=*vMTz<>IFZA\u0004\u0014WS^Z\u00066qrJZ\u0012){qCx.\u001f{FkDY\u0015ImEF0\u001aTqAd\u00018rY{r\u0001\u000bm,F\t\"cxwd",
         "\u0015&[l)\u0017\u0015&L0%\u0018\u000fmL.%\r\b\u001c\u001eu}L",
         "\u001d$\u0016MC\u001b\u0013-QED\u0000^,\u001c\u0004\u0013L#\u0014[u[A:\u0010Mg`\u001fC,L\u0014H\u001b6\bIWz\u0004# \tbx\u001e\u0013\nPS|\u000e;\u0005on\\\u00052\u0015\u000eBF18\"]wo2\u0014\u0006\faF\u0001\u0004+PRZ\u0010\u001c\u0010rro\u001d\u0000/BO\u00123D\u0012juxC82\u0000us7G*OSf",
         "E2@^q)N=Q\u0011\u001b*Z1ZZ",
         long.class,
         "8{\u0001Ek[3t\u0010\n\u0007X=v\u0012E+",
         "\u0005\u0011\u0017C+4\u000b\u0018PK,/F\u0019\u001d\n2\u0016\u0010\u001dZ|#.\u0006E_B\u001acZ<rO\u0012\f'.Tw\b*&7O|\u00048\u0001$cw1m \u001e\f[*\u0001\u001c\u0006w`.\f->Ww\u000f\u0010\u0010%QAw5\u001a'RO\t\b\u0012\ftz8l<;Sz,\u0014\u0000F|E\u001a?\u0004<SL\u000fi\u001f#Kmp",
         "\u0003=b(\u0017t\u001d5xgzn\u0004,u;Xu\u0006.",
         "{%e\u0017]\fe-\u007fX\u0015\f\u007f'g\u001f\u001c\u0017?\u0002f\u0018\u0010\rx+}",
         "hRIQ\nHf[\u000eY\rS+ZC\u0018+UIF\u000bM(EwB\r\u0004[ws\u000e\u0006S\u0002\u007fm@^M\u0014\u00171a0h\u0019\u0014OB^y\u0004\u0014JB\u000bD)vdr\fx\u0006OW^\u001fP\rmu[\u0004\t\u0004tnF\nI&\u0010pPQ\u0004\u0010RlbPrSstT\u0014m)LJURN&~qg\u000e\b[",
         "L\u000f%_lHG\u00004\u0010\u000bJR\u000b4[0",
         "H\u000f&Q\u0005\u0017V\u0007<\u001eM\u0017L\r$YD\f\f>\"UO\u000bA\u000f$U",
         "Ng}>b\u007fNgjbnpT,j|neS];#7",
         "\u0019\u000f\"\u0014#%\u0019\u000f5H/*\u0003D5V/?\u00045g\u0003|~",
         "I8!2X\bW0;}\u0010\bM:#:\u0019\u0013\r\u001b>\u0015\u0003\u0013@-><\u0018",
         "/g.C\u0014\u0014/g9\u001f\u0018\u001b5,9\u0001\u0018\u000e2]h^NI",
         "\u000b#\u0001`V\u0003\u0005*FhQ\u0018H+\u000b)V&U-JDu< \u000b|zn5U(gc[\t3(IfM.V*VC\u000e\u0014\r\u0017lwy^U%kbM[1\u0010Nw]\t\u0002>zio^\u0000veNq*\u001cpmdJ:\u0003\u0014iGE^#\u000b~X\u000e\\+#|~\f-70]ek[\u000ev]xg",
         "\u001b-S\u0018^ \u001b-DDR/\u0001fDZR:\u0006\u0017\u0016\u0000\u0005x",
         "SOF\u0004EH]F\u0001\fBS\u0010GLM\u001eHpE0\u0003\u0015@\no!\u0010o`k]\u0005,Z~rd#\u001fI~Rs#\n\u001bei\u001d\u0004%nqN\u007f>9u}\u000fI&\b[]V~\u001a\u0004mB__]3\u0015cRd&\u001e\\Rl\u007f\u0012\u0011\u001chPN;XnH\u007f`,\u0005TV|r\u001aP\u0018`\u007f\u001c$-v",
         "\u001b3\u0018~aW\u0015:_vfLX;\u00127Kt\"\u0010G'0o\u0014\u001c^f;[>\u0006tCP~\u0007\u0010O!znA&QXB\t\u0010\u0003NDFT\u000fg[\u007f\\m'\u0015q_da,.\u0002p{\b\u0010/OEls \u0000B`;\u007f\u000f#pYAO\u00002]C_K8\u001cRw{q:7B PT\u0013\u0003N#9",
         "wg!?+\u0019wg6c'\u0016m,6}'\u0003j]d'sG",
         "#=so~\u0017-44gy\f`5y&V(}i\u001fD\u007f\u001a\u001c`\u0013G'\u001b \u000f$jyK;a)N@\u001b\u00024?Ps\u0014{0\u00164m6 49z#,\r7?p\"N\u00057%fy\u0013\u0006\u0015\u0013Py\rvm,e]M-\u0013jR\"H?\u000bjHT\bv\u00192CE\u000b\u0016,0ArLy4eTO",
         "``uzICni2rNX#h\u007f3y\u001aT<\u0018P\u0016\u001aoQjU\u0016\u001fkh\u0011rMAEV+{jfFd4\u007f\u0019tab:#ja=t\u0011XB@}w0Arg`_+cO}DQ/_BM{O\nEZO|r\u001eDI|nQ\u0013Ev\u001cg1\u0018B\u0015\u001fxFhmXn81\u001ema",
         "jK\nWUCdBM_RX)C\u0000\u001e\f\\cj@\u000f~{h@}s~\u0014K\u0016tvOcRDt\\\u000f~0vI}H\u001fs~N\u0002zVMiTcsjhd\u001dQ\u000e\u001aQfEWWOOBSX[Os\u001d~~MyO[rL\r]NZ~kNYdm\u001d\r\rfBoe\thAJVlJr",
         "Jp?ZG\u0007DyxR@\u001c\tx5\u0013{1\u0017ttaF\u0004bM[Ge\u000fIyU\u007fa\njYUy~\r~'XBo\"cDWt_\n]{'Oj\n\u001e K\u000fG\u001dtxg\u000e\\\u000fN}T\u0000x\"v!Z\u0005\u001d&B{gsx0abauE]\u001e_kr\u0016+E|'R\u001e\u000bMZ#[d",
         "rFe,%3rFrp)<h\rrn))o| 1xc",
         "\u001fZ#[Pv\u0011SdSWm\\R)\u0012aZ\u001fpFoi\\\u0019{yd\tR\u0005\u000b;sIh\u001bF@\u0006i/\u001cmj~t]FJ`\u000f\u0001c\u001d}UC^X0GD\u0007\u000bt+i_^hlGYe|zX\u0013u`\u0000v(\u0005qn\u0007I]>lc\u0001\r-@\u0007>qX!\"i9qAL0yf\u007fw",
         "\u001eY\u0015b=(\u0010PRj:3]Q\u001f+\u0017~5]kx9\u0002?xJK #\u0001eqF\u001a\u000b\u0003snM=4\u0014\u0004uee(*XV>lq\u0015q\fj\u0002~BX\u000ez;\u001d\u0003oLD\u001d3\tFqZ,\u0006\u0001\tk7\u0003>*U_\u007f,q>\t\n7\u001dv)~Ae\"p4sU;\u0000>$~YN\u0000",
         "<l\u0013h*N2eT`-U\u007fd\u0019!\u0012\u0011\u000beSPzd\u0005=\u007f\\\u001bV\u0012|m\\\tr4ZMm\u0012\u0018;kel0T=nof\u0000FabK|tv\u0010jS4\u0005\u00173OuC/D\u001cGDB$Y\u0004jWD0s\u001b\u007fgD I2YWW+L0pUt\nv\u0000^Gs\rRh@eV\f",
         "\u0010\u000fm?\u0012(\u001e\u0006*7\u00153S\u0007gv\u0002\u0017\u000e3\";O\u00173#\u0005(/\u00001Z7`\u001as\u0011\u0005\"?\u0018\u00151;\u0001%\u001a$- \u0019g7\u0012H(\u001b;+\r8>tj\r\u0010>Z\n'\u0001\u00061<6\u0002\u00024J+\u0005\u001a\u0010\n%+!%\u000f\u0012\u0019\u00103\u001d\u0003\u0012\u0018\u000b/\u0015B\t*S(**\u001d\t\u0012\u001b\u00198",
         "Ei$*}sK`c\"zh\u0006a.cGoYUo\u0002]vGaAwNH{Af\u007f%)\u001dA83-FKt>>EOZKiur,LI]\u0000GFK}k\rfugasqXor?L\rynXiPs,jDh;?Mk\u0011T21!Ygi]q Y\u001fX\\>Y,a<?\u000fL8E(.\u0013\\EKV?)@rAda&|u]JS\u0016yXZXlsqi\u001aHI\u0016`XF|k7c]kkG6'u\\yPwa-_oP~CqeOS\r$O\\;\u007f.C~MCY>EDy^g\twwr\u007fG(Eh{j|4#+fNc\n",
         "$8Mz\u001e\u0002$8Z&\u0012\r>sZ8\u0012\u00189\u0002\u000fgK",
         "Vq\r\bVTXxJ\u0000QO\u0015y\u0007AVq\b\u007fF,uk}Yp\u0012nb\bzk\u000b[^nzE\u000eMy\u000bxZ+\u000eCPE`\u001fy\t\bwg\nM\flBB\u001f]^_lv\u0001o\t]$i&q}A\"a\fJm^Fe/E\t~Yr0\u000e\u000bvqp\u0016\fzjbQ\rk\fS$Q\u0010g\u001fV0\u00071wbXN\u0016\u000bkUR|H\u0004WRNRz4R\u007fI@EQZN\tP`4K\u007fUdB\u0015Hzxsn\u0014\fROayUJ\nLwy\\hVvWz/\u000fhO#V\fhY^[p\u001cncjFN+\\Pagn\nnOhrU\u0016\b\fuVJ(",
         "\u000f\u0014aAD\u0016\u0001\u001d&IC\rL\u001ck\b\u001d7%>(D])(>\u001cyj2,\u0004\u0018Ej),86\u001da\u0018-\u0002?[l-#!(gk?\u0007\u001b7XG\n-\u001d\biA!\r@5B\u0019\u0003\u0006\u0013\u0018KA;7C\u0018Ge/\u0000+\u0004uW\n4\u0015\u0006eA\u001c,6\u0016eF<Q6}\u001cfLR0$j\u001f",
         "@,_['\u0007@,H\u0007+\bZgH\u0019+\u001d]\u0016\u001aG|V",
         "8\n:Ite6\u0003}As~{\u00020\u0000Y9\u0018\u0018C\u0013pp\r\u0005d\u001d+[l_Ftti\u0014Z]\u0013\\};Xx\u0012IM,!xmw}e\u0006#ttd\u0006>y\u0015+9` %\u0016(Oe\u0016ueQM;.qbSX\u0005\u0006#MHF8\u001cSeI=b\u001bECVSf\u001bQbjd7\u0017MK,",
         "ev|\u0002< evk^0/\u007f=k@0:xL>\u001fg",
         "Wj(\u00044nWj?X8aM!?F8tJPm\u0018o>",
         "N#}I|y@*:A{b\r+w\u0000PUT\u00036H^ l+\u0016\u0017yQL\"\u0002B[.\u0015\u00017OlGQq$P xA5;r\\Sm 5cWYaq&NWY{\u00024NtEP'\u0007cTAf1:\u001cX_r$8e_!\u0011!;r#OW\u0016\u0019Hrp\u0017\u0013diYsw\u007f\u0016iT",
         "F\u0013S\u0007G\u000fH\u001a\u0014\u000f@\u0014\u0005\u001bYN\u001fQX0L9F\u0019_FOROTJ$\u000f\fV0H\u0000>'e\u0012@G\u00159C3E\u0013)\u0006E\u0004}//\u0018A\u0010Q\u0005\t\u001fdTj\u001eE\u0003M,Q=L3|1S0\u0010\u0000}.z@\f&M\u0005s\u0015>[\u001e\r\\\u001b9]|X|#</\u001f\u0018\u001f:\u0019\f\u001d",
         "J*oi8UT\"u&_TE9x|yR",
         "V\u0018n+~kV\u0018ywrdLSyirqK\"(3+2",
         "T>R\u0007\rJT>E[\u0001ENuEE\u0001PI\u0004\u0014\u001aS\u001b",
         "X^Ye\\OX^N9P@B\u0015N'PUEd\u001f}\u0004",
         "v r\u0013w.}/c\\\u00106y3e\u00105'",
         "3\u0013q]n\u00068\u001c`\u0012\u0013\u001e+\u001bi[",
         "+ \u000f\u0014\u007f\u0016%)H\u001cx\rh(\u0005]F-\ftO\u001a!\u0003\f*S\u001b$43?R\u0000g\b$)\u0013O/4\u0001\u0010e0C(\u0014\u0002e0^;tw\u00103O(u&\u0019A@\u001a2$x\u0014`=/\u0010\u0016='J\u0003#WM_M\u007f+C@`@\u0005pd\tR#rqd C,?\u000frK_-p\u0013Y\u000eD",
         "byf7\u007f=lp!?x&!ql~/(A)~\n^#Dn91^amLy\u0017N'N}\u0006\u001f#\u0019yf\u0000.W5=L\u001f\" j:f\n)T%K\u007f\u0012 Y\u001cak\u0012\u000fB9}W)mu\u0002zh/\u0015Y!nT\u0002cs\u0006=T\u0002?G\b\\.:/!dFX|\u0003U\u000b\\K\u0011+Q",
         "$/",
         "ec",
         "\u0011U\u0003SyA\u001f\\D[~ZR]\t\u001aC]\riH{YD\u0013]f\u000eJz/}A\u0006!\u001bI}\u001fJ)t\u001fH\u0019GA}\u000ewN\fv\u001e\u0018uzyCt\u001fALtbG3]T\b\\]&\u0003kt}\\\fUw\n(X\u0010T\u001cFIYEh\u0015H%k3Uz\b$kKd{G]\u001e5\u0000\u0018vH",
         "!n\u0001~V\u0019/gFvQ\u0002bf\u000b7e.\u0004Xz`MC\u0000G]%e\u001a\u001dYA$j2\u0016JY I\u001e\u0016rn`\u000f1\u0006?kjx\u0015*|hj[&9G\u0017In,\u0016E\u0017U\f tB\u007f \f46}\u0016x|.\u000b_~p\r,>Ewz\\\u00065Qhw[\u0001\u0001{NbU\u0006\u0002MC~f",
         "\u0012@\nvt\u0010\u001cIM~s\u000bQH\u0000?IG\u000bbuTq\u0011Nl\u0016xG\r(dS}g\u0018\rN\u001crR4Ir\u001doU+&TmnN0\bbjHG-\u0014d\u001dQE\u00138_hON\u001dFRK)y\u0006\u0007wGb.\t,dLhXG\u0011C\\]X\u000e\u001dNryqO,i\u0017}M\u0011.TOBI",
         "B\u0016%(y,L\u001fb ~7\u0001\u001e/a{(h@:0Z,\u001d\u001c96Y/K:e)~%b\u001cF\u0010X\u0017\u0017\u001f@\r(\u0005X\u0012Z\u000e|\u0000\u0017\u0003Cs[/U:A\u0006R(b5x|D2Z\u0000E#V*IEb/G\u0019\u0019\u0005f3g-W\u001aJ(a-u\u0002e\rC\rMGz<c\u0014}\u001bj\u0016W",
         "j|q\u001b5hj|fG9gp7fY9rwF7\u0000n0",
         "\u0007\u001e`(gtr>k'v;\u00130`,rag",
         "C-6g\u0014~M$qo\u0013e\u0000%<.5{G\u001bQ\\'(J\u001dK2)}c\u0003hC\u0005T\u0016)~l\u001cY|?a2\tFep(f:)O/`;<zB\u0003sC-a\u0016\u0004A_\nk\u001c\u001cb~\u0011r\u0016\u001dM2\bcD\u0018*}0'\u001d&n]\r&W\u0000_M\fed\u000fPr)Eo}{\u007f\f",
         "&\u0010p~\u00014(\u00197v\u0006/e\u0018z7=<\"G\u000eE\u000f\r\u001c\u0010\u0013$!c\u000e@&b92\u007fB6f\u001d/3A\u0011E\"\u0019<\rm`*\u0010-\u001b\u0017T;\t\"\u0005\u001d!-\u001e\"!\u0006}8\u001a1&({1(z-&e\u00191x\u0002\u0006Q\u001d!\u000e#mr\u000bj1>(e!\"=\u0001iZ[8\u0002$\u000bx]",
         "uXlUjX~W}\u001a\tUkQ",
         "eWm,\r\u0004k^*$\n\u001f&_ge\u001d/l\n-'\u0002\\P\u0004v\u0016\n#Ly\u000e\u0007\n\"pD\u0017qQ>0d p\r\u0007]ss#\"\bxS\t\u0005\u0000\u0012I~\n\u0000'\u001f<x6&\u0016\tj\u00070\r%1:H\")+\u0003\\D\u0004\u00135\u0013iZ\u0011)R\u0003bQz\u00032^j~\u0010\n\u0014\u0005i\n\u0015/ ",
         "u(xp\u0015{ct\u007fz.%#9`jI<CM_il\u0018uH\\E\u0014}VOerp1VyeZq/eyFYP|c_{Rd\u0010tu!JV+`[u\u007fR>Mu\u007fb\u0013:Ii' SzsM DV\rwn Tj;ei\u007fv@\nK|G!k\u00112*w`C.~XH\u001bA?fj+~\u0013-4{\u001a\"Oxcv'\u007fW/}\u0015#!\u001e)pgy\u007fWx>\u0015",
         "+H2TbLj\u001fb\u0019XJy\f2\u000f4x)@jUX\u0016uH>\u000beKm\u001f h",
         "A*Cs\u0006oWvDy=1\u0017;@Z\u00067VVc@s\u0011`hxI\u00062{qMu`2Ut[R\u00050JQ\u0018h^\rpeo\"\u0006?wp['b\nReKuQ$f{y\"Sly\\gVOjqv\\FP\u000euUS\"p\u0011bJ\u0018 x9`l\u001aQd*Aw}']lAjq\u0018\u00012\u0004|N|\\2Ey!$[kPxEy[*U\u0017",
         "fT\u0002'\u001aO.\nUaC\u007f9\tO#\"\u00169\u0006_6\\\u0012&\u0016A_",
         "Q--sW`M-&24x\u0013f\u000fxuB\\0y?Y]O1\u0013\u0010oR`\u000b3\u001f\u000eCD\u000e%~[z]w\u001e\u0019QZF;-\u001fOW^p\u000f)[gO\u0014x\rle^r\u000e!_R\u0004\u0016{$uZb\u001a\u001d3fmr(\u00050FRu\u0004 >\u007ftC{\u001e{opN\rr?K-\u0000u,B\b{\u0000!,&U{A$C.Nx\u0004q1+I|OJ",
         "y\u0019r\u0019|\u001c|]`\n\u001a\u0010$\u0018X\tf\n\u001e\u0003\\\f}\u0018>d.\u000e%\u001a-\u0000s\u000ed\u001fB^n\u0012$I|Z~Yyq",
         "\u0014OaE(\u0014\u0013S#\u001e\u0011\u000b\u0007\u001f\u0002<@\u0005y\u000e8 w\u000fKP7\u001cp\u0013eb\u0007\u0019]\u0014w]b\u0011lTgx\u0007\u0000]\bSZ&\u0003X%Dv'Gp\u0012Vaf\u0001(\u0011@ao#t+`b\u001cDJ\u0012\u0014N?#{\u0003lh/%A7qV\u0018\u0017r<Pv9%m5EM%C.(aR\u001b|.VK\u000fd\u001fo\u0001\u001bB^Bq\n\u0013U#\u0001u\u0002S3g\u001d)\u0002H\u000e:\u0005~\u001c+\r>\u0018)\bVN:\u0010inGI;G*\u001cBN?\f\u0011",
         "cO\u007fQ\r*a\u0001s\u0001\u0005R?]!w.\u0002:/c\u0005\u001e?\u00175_jN\b05A~+ 4\u0003Rw3\u0017\u001d\bCr0jj\u0001PR+\u0000\"AT\bI- /K[*\u0014+NQa:#\u0004\u000fD\b217>au,)\u0002\u0011v}\b8\n\u0015Fq\r\u0011&\u000e3\u00042\u001f\u0010;@Y\u0010(7/|[tk;Ia[I6#\u001e\u007f8H4e\u001ab\\\u00154$\u001f\r\u0002\b(dI3\u0006\u0018c9q",
         "\u000e\u0019E\\\u00071Y\f\u0019[a&^\u0002\u001aA\r\u0014\nFA\u001fa}S\u001aB@\u001c>W\u0012\u0002&_#WF\u001c[\u001c'_\u0006z\u0018\u0001'\u000b\u0018\u0007[\u0005/K~GA^9U\f\u0010T\u0002>3",
         "c\u001fV\r0Id\u0003\u0014V\tR'*\u0002HhM1cUR6X3\u0007\bRw]\\Z\b\fePa\u0007\u0010[{3",
         "\"2x.4\u0002a?|\u007f0gz'on8\u001b|!\u0002-aZcc2e?\r%:\u0002",
         "Mx>r2d\u0000sjc^b\u0011n0n2PG)m6g\u0007Auos8u\u0016`3t^",
         "\u0002ds$]b\u001edxe>z@/\u007feea\u001cBRhZg\u001dg#eWP%CBkpz+:PsUa)|QwnAVs}g\u0002G\u0001fGGeS\u0000d\u007f$Ro\r<lW{O MylFN/^C\\xr m@\\p`Rm]u_&\u0013ZW\\wm\u000fLfhQ.Sd|\u0015\u0002yShrq_y\u0012m\u001d)X \u0007lytXa\u0002\u0003",
         "I#h\u0018N<B9vWr'O8}UraD|{F\u0016<D=~)\u001e'Gx+[\u001b C3\u0010",
         "\u0013;tM\u0015\u001b\u001ftxIxG\\)g\u0017E\u00195[\u007fK<yNLV\u0013Dp\u0000Xw\nGD9u_\u001c3\u00190ni\u0010\u0000\u001b)T 2'E hY+H`IU^28i\u0015C{\u001cE^\u0010k&\u001a\u0019p\bC%K(f>FG@\br\tXW4\u001c^\u000eD\u007f\u000f\u001b{>K\\\u00018s7DbqACHixL\u001c[\u001fw\u001bM\u001e\u001d\u001bj\u007f\u0010\u001e\\\u001e\u0005xO\u0017\u001e\u001d<t\u0000\u001b\u001ap",
         "G7T\r])KxX\t0u\b%gc\\T{FBZ\n fDDu{IUk^p\nSvpB\u007foPk6jZL)c4ZU\u007fs\u001d4pz\rHVsI\tv(\u001emBI\u000b\u007fayccM!}HiSI`\u001f0dRSi]Kyzhrkqr\u007f\rRofkL[Tout1\tq\u001ceX\fTiK{;\rV/Of_PVnJ\tX\u000f_,I0T@S($",
         ")nW\"*{h9\u0007o\u0010}{*Wy|O+j\b!\u0010!v.\u0007ej~w6Ew\u0010",
         "\u0015\u0002\u007fJ\u0000\u0018\t\u0002t\u000bc\u0000WI*\u0018[=\u0001'h@$U8\u0019j\u00078\f\n\u000er\u0004\u0019#\u0016!P\u0004\u0003\u001fB*M6\b\u001e)\u0003!C\u0001?\u0011\bnJ^\u001e\u0019\"L\u0000__\u00077oC-ZF+h;\u0002\u001e!\u0003l\u001d\u0006\u001a!&a\t_*15(0*%D_h%\u0000\u0019\u00188p#\u001d\u0000\u000b%l{_\u0003D\u000e~\u001f\u0002\u0003\u0005\u000b\u0011\u0017\u0019\u0000@^c\u0012\u001e\u0004\u000be",
         "B\u000f\b\u000b\r\u000eM_S\\u_FMg\u000e\u0011MF1P\u0001\u0017PBOT\u001e\u0007N+",
         "%I\u001cXPs0\u0001OR*)lUn\u001bd\u000e\u0018\u001cE\\W\u0014\u0000Eci@)<'\u0018f\u001b|2\u0003y\u001fr4)4\u001e\u007fv%\u001cIEfW\u0017\u0006$]M\u0015\u0010+\u0012z\u001ac\u0017-?MX`\u00171CopC/\u001b\u001fn\u001c\u0016u-'\u001f\u001dt0\u0000 SYhp23am\u0016\r2\t|Iw'\u0018\tx I3=\u001d\u0012AO71E#",
         "5&\b{\u00012#z\u000fq:lc76Pkb\u001d&\fL\\h/x\u0003p[t\u0001J3uvs\u0013uV}G3\u0003P3lvo7r\u0012osB ^\u0013+[u2IRm\u0003v$I[O_L\u0004J((aupf\u000bOPd\b@\u001bIjP\u0015~,{Y[4^\rIFR!e\u0011/\u0005O\u0005z/\u0010]7)z\u000fqYh~cj)[1#xWtCf=\u001bVv\u0005b \u007f\u000bvDgO",
         "hSK\u0017'V\u007f]O\u001bY\u000b.\u001cOO\u001e\u001fd\\C{\u000b-?m}LbS@\t^P<\u0011;J\u001f[\u0007!2UBud+|\nqq\u001b$P|ola*Snd\u00177T|\t\u001fB\u0000\u0000o\u000f\u0014A\u000b\bk\bb\u0010\u0016)eHPg`<[HrR2#O\raF(\fbTSZ\u0019\u0015Gw\u0011+d\t=JIY3\u001caM/\u0017?Qi_KJ?\u0010l0\u0016G&\u0010oINQ4\u000eh0",
         "&\u0016Qhxu0JVbC+p\u0007oC\u0012%\u000e\u0016U_%/<HZc\"3\u0012zjf\u000f4\u0000E\u000fn>t\u0010`j\u007f\u000f($BK|\n\u00053nJ8\"2!y\u000b~z17y\u0002\\&\u000b\u0017zq;\u00182cVR\\)#\u001bpBZ\u0013\u0017\u0006Nuh \u001c'nTZ?\u00152UH<|\b\u0016Jv\u0003\u007f(c@\\g\"(\"E3:y~5TA`'7d\u001a3o9+g\u0010Aj>/,+",
         "~cyw5.|-u'=V\"q'n4m\r!S#\u001d\u0019?\u001aqP,\u0016\u001a\u001eU_\u0002\u0006\n\u001c;u\u0006&\u001f!wu\f\u0011\u001a\u00117^6\u001b\u001d3lD\"\u001d.\"Wt\u0003=~\u0010L \u001dk\u0001\u0010v_\u0014\u0004\u001c\u000f{\u007fv\u001c>:[t+\u001a\u007fca{=9$1YZ\u0000\u000b{b1\u007f4\u0016\u0004g`BLj!b`q(7!#e\u001eu7\u007f1h#(/(/\u000b",
         "B\u001aq?\u000b\u0018\u0011Ge+3VHFg*tF!\u001b{\u007f_K\u001cFc(A(B\u001aq?\u000b\u0018\u0011Ge+3",
         "RJtrR:NJ\u007f31\"\u0010\u0001g\u000fv\u0015xrJ<J\b\u0002\u0012  [xGp[ \r\u001e\\\u0017c1q\u000ee\u0013p#{$CL`\u001ep.RtE\u0019j\u0018D\u0016]\u0007R\u000eeI[rs\u0016qF],r\u0018dMU\u0004u7\u0003MD(m\u000e@ATra}ntc=r\fVFTrLzn|DC\u000e\u007f\\\u0011  O(\f\\\u001a\u007fWxWB~\"W9R-#\"\t+_\u0010~:^5<",
         "7btt\u001bB<xj;'Fp.jzJa\u0005pPt{A=|=zh\u0013\u001cOu=\u0018s7HB*xH\u001cFl&yy7z1\tYAfF\\\"A\u0019`i@;zde{\\$\u0016R:lf+zs68V\b]\u0019\u0002Mm~\u001d\u001a\u0004bcu\u0017x\rr=\u000bHf\u001f8u\u001f\u001ao\u0000nMEKY9977N^=r\f",
         "+&fE\u0001kp?oY\u0005Twhrr\u0007\fw<\u0002\u0006(\u0015/\u0003\u001bt\u0002l@\u0019\u0012q?0]\"\u0012s\u001c\u000bt!\u001ed\"0B \"U<\u001a[\u007f\u0018V\b\u001bC\u000b\u0018A2*^\u001d\u0007t3%`\u0006\u001ac\u0004\u0004^}a\b[\u0006I\"\u0017A3eL)#Y=\u0016q(n^\u0007\f/\"3u\u00029\\$1zbmq\u007f#\u0004\u0010$y/aIb",
         "])\u000f{e.YvXb\u00003Wl\u0015\u001ai)Xw\u0000dm6Hii#awVtT~y H\u0017",
         "\u0010y\u0016Fn$\u0007w\u0012J\u0010yV6KCkRCA\u0012\u000bl$@*\u001bFyF\u0000t\u0002\"{b1_1\u0000s%\u001aA\u0017!vq&~\u0011\u0016NM `\u0015\u0002bg\u0006g0FY|J{\u0019>b_CK(#`R\u001fx)<I\"\u0003^\u0019\u0017@w1#J\u001foy6%(JOA3WK\n,X\u0016tIz,zEq\u001d\u001eqz\u0004tr\u0016jyA!\u0000\u0013m}\n\u001a",
         "J\r:\u001cnZ\u001c\\m\u0003PO[\u0019<'+\u0011*h4)\u0019X<J(\u0005`o\u0016J\t7*a\bk)\u00034MFx\u0017>*o\u0010\u000bdX\u0011O*R7 kq/h(\u0003o{\u0013H5\u0015\u001fRJ\u0005\u0011]/c\u000bN/'\u001beKn-\u0018\u001eR\u0019_0\u0005\u001eh3v\u0019;2dFI\rW3X&oegmMHO3\u0015:X\u0014HUZ7\u0015\rS'\r\"I\n5i\u0001oA\u0018Q4\u0001.Dw\u000f)\u001dn\u0012I\u000b9V3*",
         "Jd\u0014y9\u001fVd\u001f8Z\u0007\b/54'\u0007ENC%\u0018\u0006{m5:\u001d#nr\u001f7\u001c\for\u0011\u00057?F?\u001fy+\u0013\u001f\\\u001ct\u00198Vl\u001cp6\u0012X^1w*0oI\b\r3<\u0018S<\u0002d\r]g\b)9 J_!\"\u0010\u001fNX0\u0014\u000b\tjS\u0014\u0011 [\u001bq1w0R\u0014R\u0017Hf\u0004\u001bh\u0015,;\u0004Zmz$ \u0007\u001f8\b!'\u0003T\u0003",
         "\u0014pj!o\n\u0018?f%\u0002V[bla3\u000eIp[X[Q\u00076yQBb&\u0004f$o\n\u0017\u000b>B3w\u0005\f>Z{o\u00117{w<k\u0015?eXs\r\u001c\fN~dJ7+k]@|37:@hUI\bbmrl9\u0016a'bN40`pyB'-xXsB\u0019\u0001W\u007fyn\u001c\u0002W\u001d;RO\"f fJ\u0018<\u0005!d\f\u001c!a|dM\u0019Nf#m\u000f\u001awjla\u000bw",
         "m\u000bQn`'z\u001d[t\u001d {\u001e^lq\u0012+^\u0005;\u001dyp]Udy$p\u001cP\u000b!upZAt&)zb",
         "Vy }C}T'7%rq^y3q5a7#.xJiJ`*p\n\u000fVy }C}T'7%r",
         "\u001fU\u00187\u0005\u001f\u0013\u001a\u00143hCPG\u001ahTAL1\u0011t3B\u0001\f)HU{\u0010,\u000bH\u0004@\u000e\u0014\u0012v-\u007f\r\f\u000esRb\u0000\u0002>P\u001aME\u000f2n*|<\b70/\u0019=Q=pS~7//qX\\\u001d\u0001\u001c2+\u001f$\u0019\u0011vRv7\t\u001cM\u0007Y\u0006\u0017,g\u0011G\u00046Ge\u0005\u007f\u001e\u0005\u001b\u000bT@C\u0000\u0018o\t@\u0002\u0005w4PF@Q\u0014u\u0007\u0016\rk",
         "vg&Y<0%7?\u00032A)\"<9>\u001e\t$e<\t\u001d\u0016\u001a0\u0003\u000e/\u0013\b$\n:\u001d\u0003\u0005\u0005\u0005\u001f3\u00160\u001e>\u001b\u0002\u0017`\u0016\u0001r-,\u00143\u001d\u001d#/f>_\u0002\u001e\u0010a\u001e[\t\u001c,=a\u000f\u0005/\u001f\u00025X\u001b|4\u0013'\u001a1xs\u00172 \u000e%\u0000#$;1-%\u0018\u0002*\u000e;5\"=\u0016C();9\r=,6+'d/;*bb\u0016*<.)Y",
         "&5\u00177\u00141|k^fZCz#\u000b\f+y'`x<\u00073bel\u0019\u0015\u007f^6\u001b\u0007(\u0012%TZ1&'#eBfP;[?\u007f4\u000e!YQE\u0017\u001b%vVd\u0012\u0019}plN\u0007(\u0019QR\u0017=\u0017\u0005]F\u001c\u001a\u0011%ShH\u001c$\u0013Q~d>'8}I^.!>XhD\u001e /^>\u001a\u0005kz~7K=V'f`U^",
         "\t+\b=\f)\u000bu\u001fe=?\u000f)\t\u0016\\'\u0013\u0013\u0001\u0010Z&\u0002+\u000b\\_d\u000b?[%Y0\u0005sfb]?P)\u001b!Y7\u0010O",
         ">\u0006\u0017]t?\u007fQG\u0010N9lB\u0017\u0006\"\u000b>\u0005NQ\u007f\\<YH\u001b(.kL\u0014\u001cN",
         "K70L\u0010@\u0017\u007f-\n\u0012=\u0017#l\u0006fl\"O\u001a\u001avb*v0GHL\u001be|JxT=w2\u0004LQ4}\n(HRCm)=f\u0002\fH\u000b=pZ*D\u000f8yqIo8\u000ePe\u0010B\u00014zL\u0003m)8WF9F\t\u0006a\u0003Cf\n4k\u00011I\u001cLtSN20Gyz7q\u0019\u001c(\u0004\u00137,\u0015\u0015Y\u000b`2v",
         "'^vbB$;^}#!<e\u0015t\u001e\u001c\u0013\tG\\ic\u0001\rir/\u001bf\u0002UT\u0002Zc\nyC=ng3fu\u0017h\u0006%b`kH\u0000\fwq\ry\";\u0001&:\u001c\u0005pTDhx%\"wrmj>\u0010Pq7h79RAhP\u0003pA\u007f\u0014D(3A!\u0013B\u001a\u000bRskK7r\u0002aS\u001d?vRw7@?7W\u0018jM&7Ta2[4)S\u0018",
         "\u0007y0\u0002!FJrd\u0013M@[o>\u001e!r\u000b#dHMB\\~`E&\u001f\u0007r!y",
         "\u00158??-\u0003\u0006=<fD\u0002F/\u000f>\u000f\u0005/^\u001c\u0001$:\t^? ? T_f\u001a'\u0002\u000bY&=\u0003\u0015S]\u000f\u0012t)*}\u000b:'\r+S\r<{\u000e'G:\u0015\u000bZ'9m2\".\u000er0%!)%Dnn/9\u000ed'gx7\u0003x\u0012f\u0015&&\\\u0004\u0019\u001b\u00175>\u000f\u001a~ 7bf^-Y[o.`\"\t\u00008Vb\"X\u0001l2?\"\u0019\u0004\u0003l\">YR=h2u\u0004j",
         "\u0004w>\u001cm,\u0004\u007f(\u0002wVT~#~(6Y,>\u0003k2QlX@v2\u0005r%\u0003r:E\u0014",
         "\u0001R\u0005-\u000b\u0017GK\u000foqLR\u0001\u0015\"\u0016U2u*!3q\u0004p)\rK\u0014'w\u0010:/X'A\u0010\u0012.F\u0014A3\u0011\u000f\u0015\u0012g\u000e\u001a;y\u0005MT\u0002\tB\u0011c\u00007\rW<M\n*LS8QRh\f\u0013\u0002uU\f\td\u0006VU\u001c5R\u0014Q\n>\u001fc:D2i4xC\u0012\u0002(\u001cG\u000f`=S\u0001D\u0003A\u000e)@B\u0017Qoj\u0010\u0011\u0012NR7\bF\f-",
         "Kp)<\u0014\t\u000fg58\u0015{\u00177ag\u0001\u0004\u0017j\u001f\u00187\u0014\nY<\u0006S')\\.m\\:M!\u0003\u0012<\u0017(\"\u0003:39\u001dI4\u0016S\t-]0\u0012\u00126.c\u00011\r6<x/m\u0016B\rg'c\u0015\u0005-f\u0002d\u0003'0_<\f(\u0004?jw#1\u0001\u0002}\u001f6\fC\"J-\u0003\u001c:OV\u0002am\u0012\u0014y-5\u0013\u0016\u000bi3\\\u0001\u0001\u0017 v.\u0004\u0006\u0013kM",
         "@+%\"S\u0015\\+.c0\r\u0002`\u0013rj)\u001f,/yu\u0016kw{yj!r \u001bSb\te0\u0011\\|\u0005OvrsW\"\u0011';Zu+c&tbQ'\u001ew+N\r\u0018\u001ep%jUWR&1}^,k)\u0017x\u007fSp\u0014$O_\u0005r\u0010&ny\u0004v|z_O$Vv\u0013nO\u0019a5\u0012\u0013\f\u000e\u0011'$wQ\u000eP\"K*QPB/vwI\u0007\\L",
         "x\u0007a\u001e\"ZtHm\u001aO\u00067\u0015\u007fy%\u001d[]||&=Ik6R\nZUbrE>\u0001z\u007fHo\u0015\u000f#Bq\u001ew\u0019f^0d\u000eY ^\\d%^XK|a5\u0001jbIRt^qagO\u000b:d]vF0!FG\u007fc\f\u001dPEVZ&^{SA}\u0013\u0012\\upyu[EET\"v\u0002#Um\u001f+\u001atK\u000e\u001e)\\pVjC)\u001du9m\u001c _v\u0000aS,[\u001b",
         "5r)(.Sxy}9BUid'4.g?!zor0\u007fq(6?Rhg\",B",
         ")\b%.R:%G)*?ff\u001a\u0006qXM)|t|\u0002=rN\u001bqEa8K\u0015[\u0006y,]8]Qs \u000b6Qxh!RsOB:7\t'hTy(f4rQ3u]\b`\u0002Y\u0016}\u0014oY;\u0013\u000fsr\u0003CpF4y\\q\u0003\u000b\u0017jBy5\u007fw{|Cpiu#}`vt\u0006\u0012\u0005\u007f0\br,\u0001o{UJ.Y<!Y.sY}$6),P?'\u000f%c\\;J",
         "vyxie`jys(\u0006x42X>FR)f&`~ODai)M[t_/e={F~R4_^\"#i\u0011iAWdy2D~iGq4X@{PL\u0002kfYOM\u001aC[)}&1^-YB'\u0000\u007f'$R+6X!~[G\u0007tZwbo\by%B[ydg_\u007fDfX:{'uy<g{fp\u00164|x#%d1{|h\u001e",
         "\u0006={\u0019\u001e>\u00113\u007f\u0015`c@rCe1m>cyy\u0006g\f=vE\u0001{\"\u000fF@,|00#H\u001d< \u0015FY,`\u00147gZ)M\u0003\u001bf\u001e\u0001z\u0011\f'XYy\u0007\f.z\u0005C'\u000f]\u001d;zS#~z\nk+\u0005n|0_6;YN\u0003T\u0017\u001bx|\u001c]\u0002 d\u001a_@&?Z%Yj\u0013 r\\\u0001|\u0001>u%\\`S5pA\u0001`\u00120\u001f\u001c\u0001>\u0000=\"A\u0019i\u001e^s_\u0005=W,vX\u0001vl",
         "]~sm\u0019\u000eYuz.h\u000eVit.\u0013\u0019qfe9\u0013t\u0007q&?\u0007\u0010Zqg:hH](r;\f\u0015]iwT",
         "\u00064x(\u001a5\u0017*n*|>T|^7\u001b\u0015\u001b\u001a,:Ae@(C7\u00069\n-M\u001dE!\u001e;`\u001b\u0012+\u0012mn\u0017;0\u00134+\t\u0001b\u0005o\u007f.\u0017!\u001a\u0000l4\u0012kG;P&A\u0001$\u001bL)\u001ac!i+4@\u001bB l?\u001f)1mO,\u0001!\u0007\u0019/=?\u001bB\u000f-e>8D\u0012^TCc\u0018l(7\u00024H!\u0012h\u001ad\u0013?v5\u001a%\u0016P+5D7\u001bmv-\u0013)x",
         "t\u001d\u0007.6#?^Yr\f7)\b\u001cSK\u0000A{1`w\u001d;\u001b[|fm~y |0\u000be\u001e\u0018mL\u001b\\\u001a\u000b\u007fF1zE\u001bBM;k}>EW\r}\u001f&[o\u001b\\@ .N\u0003HO&pO\r]D.XH\":D?tP\u001byH/.\\hW}\u0018aO\u0019oO/.qoWu?\u001f04:O\u000e{m4{Ja#jmnK\u0005~j,k$X~4>f\u0019\u0005fc \u0005",
         "\u0014&_GJ\u001b\u0010yXHA\"Hd\u0018oR@l*RlA\u001dn9\u000f\u0012c\u001dM\r}\u0010Ff\u007f\u0001\u0005YFFi-[Ru]B\u0015TEUHC&OxKI`\u0010dJKYw6fH}_Q\u0012RkVz_3uVi|U:}\u0010s\u001ed\u0019jcS\u001eQ:\u000b\u0010}I}\t{wM\u001eh\u0001_p,\u001eKw_GHCK6Z(@XHs\u000fZE_L84",
         "\u000f[(\bi.PZ0J{TYV,cn.W]?8+>Y\u000b!Rq5\rB78",
         "#ze\u0017\u007f(u~ \u001d\u0018?b)[Uh17fbl|0~W|Cff,GB\\D\n\rt\"\u001bf\u0011\u0000j_Dq\u0010 `sC\u007f\u001d+e+\u001eb\u0003\u001fd$\u0017J3 XaBW$!{xLt;3ny\u0019%\u0006\u0013T+bH3!||^z\u001a\u0010?XiJc\u0016I\u007fjs\u0001'Tu''b.9 Df5~t\u001a\u001b~e%j~F~$ \u0005v]}auwsZy*N",
         "N/\f\u0000T]B`\u0000\u00049\u0001\u0001=?|h\u000f\u007f,\u0005`_\u0005Mr\n\\X\u0019c@:Yu\u001eq\u007f_QD^aZ:@u\u0002Ux\u001bCp/BT\u001a\u0007X\u0018PC[A\u0000\u001bFCRc\\!f@!\u0004b\u0018\u0012l\u0002cS\tjJ\u0012ei=wt%WZ6VT\u0004eE?Co\u0018\u0003\u0006\"gp&<Z\u001bPuR]\\\u001f\\-c_\u0007\u000b\u0011|ZSH\u0007\u0015\u0011",
         "%aPJBAx:\\\u000b~O/w]\u0013\u0012}{3\u0005E~\u0014\"o\u0005\u0012\u0003W&gEt@J&3[\t\u0003N.s=J\u001eNzm@\t\u001aF:\u000bZ\u001e\u0013\u0014~`\u0007E\u001fUB",
         "]}>\u00064l\u0010vj\u0017Xj\u0001k0\u001a4XV,kDh\u000fRw4E>r\u0011s<\u0005X",
         "-X\u0010*d:;\u0004\u0017 _d{I\u0012%\u0018p1\t\u001e\u0011\rBj8 &d<\u0015\\\u0003::~n\u001fB1\u0001Ng\u0000\u001f\u001fbD)_,\u001b\u001dK\u0005)2\u0006gE\u0006;9}1;)\\B(\u0006o:ZI+\rg>]?z\u0010F0\u001d\r\rfS\u000e\u001d/84L\u001aX<,.c7\u0001\u000e0\u001fz\u0012\"LAcgh\u000e\u001d%>g)\u000br}9><\n\u0016 9\u007f9eN'`j8\u0001\u0013'!oW",
         "D}=>\u001f\u0002Ca\u007fe&\u001dW-s9i\u0007\u0014c}VE\u0015'b~vd\u001f\u0004P=J~;=LaHv\b\u0010Bi@jCJlFZO\u0003\u0017d]Cv ?hzvx&\u0006=\u007f|o@\u001fAAlH;4`Nak!\u001cH;:\u0017\u001a\u001d@?:Z\u001c@m^^[$*^I~e7\tjO\u0007\u001a\u001eDjmcG\u001e\u0005o\u0002>J\u0007\u0005l{f\\\u0015\u001bk\u0002",
         "\r\u0014^SdEJL@\u000f-)QHC\r8Ec\u001c\u0007Uo\u00154\u001c\u000e\fa\u0012X[V\u0012=[4",
         "qV_\nPO*V\u0012W,L=\u0018GsuHi{|Zjx P\u001furH}}F|}CrMOb\u001dC)NeBf\u0018HTkPIhw}mt^T-\tX\u0000Om\u007fs@^N[shLLer@HlM\u001dO\u007fU@\t\u0017jU\bl~vBHKC\rlHJ\u0005Zn@yp\u000fS0\u0013\u0011q\b\u0018SRF!E\"\fJ\u0016z[FQJW\u007f4\u001cPH\u0011wI_T@Q\u0011",
         "&R>-\"\u0013:R5lA\u000bd\u0019o'\u0005\"uY7'\u0018*\u0016Z7_\u000e,1n(-\u001b\u0010\u0015h\u0014!$ \u0013w1R#)\"\t\u001eV'\u0015\fGnl8+9\u0005!#\u0018\u0014\u0007E\r]\u000f'\u0014N>$\u0004>)v*z?-\u0011\taX\u007fS2Z\u0000w|'tz(r8<6V?y\u007f\u000f\u0002\u000b3\u001c}\bw^?x \b6[Pp;\u000bs\u000e\"u<\u000f85",
         "fQYx;/aM\u001b#\u00020u\u0001_1d\u0004;G-\u001d\u007f50f\u001a,E%\u0004\\\u0005\rl2\u0004B]xP\u0010\u0001m8\u0000Ze\u001c\u0015\t\u0005y'\u0002j<<\u007f7'T!%~<'\u0010\u001c'x>\u0016g'\u000fp\u0010<H\u00018\\?\u0004M\r3D\u000b!k(qn6\tR\u000b\u0011{\u0019c\u0016\\.k1=\u0016\u0002A>3fF\t%c3'Cfxcm5N[%{:+-",
         "0E`\u0007Ue7Y\"\\lz#\u0015\u0003~=t]\u00049b\n~oZ6^\rbAh\u0006[ eSWcS\u0011%Cr\u0006B ywP'A%T`|&\u0005\rcrkgCU`dkna\tZDh\u001d\u00067c0D>a\u0006rHb.g<FU\\\u0019U\u000fMt|8g\u0010DaG$\u0001SYEX\u001a>S'o\u0005e]\u0012p?H_\u0000\f{7_\"C\bsw9a^\b'iD\"Z\u0000g\u000f\u0007?ZTyrD;R\u0014\u001f1Y;\u0006\nbr]3Flsu\\d\u0005\u001evrX/>",
         "d9ITB\u0016)2\u001dE.\u00108/GHB\"oo\u0017\u0015\u001eul2\u001fCMH1*H].",
         "Z\u0002\n /_\r\u0017V'IH\n\u0019U=%z]Y\u0005bs-\u001e\u001bG4sA\u000b\u0014OfI\u0013\u0007\u0001\r<4P\u0003\tMZpL_\tVg-T\b\u00175",
         "\u0017\u000f)\u001926\u001b@%\u001d_jX\u001d\u0003n?M\u001bS\fJeo%\u0001\u001f\u001f<]\u0010v$^ciN\r-b\u0013H.n\nx#CD|z\u0019<6DV\te8L\b\t\u001bN `\u000b\t\u001cA\u0018u0z{_\u0015nJT*\u0019!K,O G%T8\f+|3JEU\u0014|\u001fS.j\u0002~\u0018K2Z\u0002%81\u0012P#D<nEIFFa`H\\\u007fJ.lL1",
         "+.v*\"wf%\";Nqw8x6\"C%\u007f!a\u007f\u0014'#'+(fp6{,N",
         "@x%\u001d^\\\u0013)-X;\u0003\u00178u@W1Cy.\u0016\u0000f@8o\u0019\u0003XD($D;\\\u0006>+\u001f\u0005X\u0016uv'",
         "R\u0016\"J<jN\u0016)\u000b_r\u0010]\u000b\u0005=V^\u0017\b\u0016`TMJv4`wy8t\u0011\u001bEu@=\u0011;SY\u001e6\" xa\u0011!\u00025yR\n\u001c\u001c4Zd!.\u001c$MB#,*\"kf\u0017\u000f\u0001\u0007eG02>\u0001oN8t$c^m/\u0007\u0004ckNNt*4G}>\u0013\u001acRu\u001a\u0014{cq\u0003\u001a#\u001f>qB\u001fL\u0017%r\u0007J>\u0012\"vLq",
         "Z*V\u0004\u0011TLvQ\u000e*\n\f;N\u001eM\u0013lOq\u001dh7ZJr1\u0010RyMK\u0006t\u001ey{K.u\u0000J{h-TSL]U&`?[w\u000f>R\u0004OY[\u000bV\u0011bwQ\u0016\u0017\u0015fk\tTWU\\O\u000e0R\"Xl\u000e n\u0014JkQ\u0002D%d~iUo>\u001d(Y\u0014G\u0001QZfo\u0013U\u0010~K\u001dI\u000bY/\u0005oF\u0015E,\u000f\u001dC\u0012Ag4",
         "Byv!Wz^y}`4b\u00002\u007fhpeEo\"r\u007f@N~~Qk?fG\u007fLEn\u001cCqOMEuZGSxEV&F}]_\u0017^ast[beeAdvoyF!NN]G~^\u000emPyhr\u000fNFyUs\u007fyreyz^WjT(KugKQ{PNb\u001d~s\u0010\u000b?L\"\"sJh\u001co\u0018,R8Gq|qRyB\u001e!q\fkO#|i[u,",
         "^\u0013Aw4EHOF}\u000f\u001b\b\u0002S!V>\u0018j\u0018|i\u0013U\u001fZqV\u0011xTACH\u000fHle_p=ova]`#U\u001e{]I>hVA%^:\u001ct\u001cE~$ERnNfDuWfG><x\u0015\u0013x7\u001fAR\u001fbu\u001b\u001e\u0014oxH\u0014x_\u0012zF\"y\u0017AgbBhaX\u001c3\u0018\u001bELxn\u0018Z@# iAOAG}i\u0000J.\u001fz0\u0015KJBzq\u0010$BYy4EVG^}\u007f~",
         "\u0011=>\u0016W)Pjn[m/Cy>M\u0001\u001d\u0013;d\u001amvH:5E\t+H{0*",
         "`Zdg#I3\n}=-8\u000b c\u000b\rY2\u000bxg\u0006\u0005`\u001a[\u0005\u0018\u0007\u0000=|>']aY[=.Ia=[`<q\u0002\u0015E\naG\u0000-V37E=&%0`v4*|\u0015&t#=t\u0007\u0000`\";Kk\u0016|<$$8&J7XX=\u0001h\u001f\n\"\u000b\u0007x2.\\*ex)\u0004W\u001a\\Zf\u0007kg%\\2\t'Z`^f\u000ft>=^'\n\u001b",
         "jn\u0014XG*)f\u0012\bLP6-\u00078fm\u0001QO\u0012{l\rg{\u0001r`)0N2Jl\u000ehy\u000fF\u001c\t[[\u000fZ\u001c5Cq'_>(>F\u000ff)=ez]X6\b?{\u0003~\n)n\u0017=_\u0002\u001doK.\u001d\bnm\u0015)Bm\rQa\u001aO0\u0018GF\u001ao*\u0017ZL n9ck{\u0002 l5>@\rD15\u007fEb\u00191kmH_D)<s+",
         "\u0005\u0004U{:\f\u0019\u0004^:Y\u0014GOC\u000e+0\r:X!\u0017\u001d\n\u0001\u000bs) 4:A)\u0004J+\u0002\u0005\u000e+0\t\u0002J\u000f`\u001e\u0012?|1\u001d!\u0005<\u0001\u0016%#U=\nshOR\"pz\u0000\f0 \u0001\n)\u0017P\tV*)\u001fV\t[\tb\tP\t\u0000:\t*2X~ \u0014\u0013ZZF-\u0005(\u000e\u0001WJe\u0017T\bT.8\u0017\u0015\r;&#\u0014PXI#$\u0010\u001bc",
         "\u0019?\u000263mO;G<Te\u0019;\u0010zT#\u0012\u007f\u0016i0~\u0012>\u0013\u00068e\u0011{Ft=b\u00150}",
         "{@q1Bd}D}isyxRj\u001e\u0014``Vv4\u0015j\u0018\\s(\u00174yZw$O\u0005{@q1Bd}D}is",
         "dX\u0005\u001b\u0011\u0011fV\u0006U\u0004c8\u0010\u0010I\u0010\u0005=ZpJ\u000e3\u0005\u007f|K\u0016:gc}C^-\u0002\f@G\u001419\u0003|T$,\u001cC\u007fv2$\u0011eVG\t\u001f\u0018meD>R&lxg+)\u001bXuq\u0016$\u001da~K,\u0002bF\\u6Zl]`l,\n/Bcs$ \u001b^\u0005dQ2$\f`VnZ<\u0004PIS\u0007$SN*R\u0005bWSN\u000f\u0005#R<F\u0014\u0006f\u0007NC\u0013\u0002-<",
         ":Z~5\r)1@`z1-}\u0016oDJs\fggJx:\u001aE{f\u0001\r0EZTK\u0003.dz`U/`wD]K\r6\u00047;p-\f]dC\n\u0013\tg{`\u000e\u00195Gfv~0l\nB>N\u0001-A|Dz\u0007ma~{\u007f0?Pcf\u007f\n\u0015yJXS\u0006`F^4R:\u0000`6\u0004Sw2J;}U#<\u0006\u00068Ww:UbeW6?:?e\t$2\u0007b}^:Q",
         "uI T\u0005Wc\u0015'^>\t#X8NY\u0010C,\u0007M|4u)\u0004a\u0004QV.=V`\u001dV\u0018=~a\u0003e\u0018\u001e}@Pc>#vt<t\u0014ynF\u0007`:-[B\u0012M\u0014'F\u0003\u0016I\b\u007f\u0004CVs,x`F!w\u000fxpz\u0017e\b'RP&K\u001d\u001f\u0005{=2K/DS\u0002~9\u0010?YRi\u0015'^]\r>\fB\u0006_Tc\u0017\u007f[G\u0003}t{\u0005\u000e\u0005p\u0006![GT>t",
         "}t~F%\u0002ljhDC\t/<[\u0000\u001aQdhlJ\u001f3Lkn[\u0011\fnv*\u0005<*laL\u0003'U9pW\u0004<USUk\u0000\u000e\u001dN+lp2U_u(]%\u0016F/U~\u0000\u0007Z-[\u0000#\u000eQ*)Z\u0003(Gpp{\u001e38bJb\u0003\u000b3q+\u0006\u007f=2w+\u0000\u0004*ou_:>QfnxF'\u0006b~\u0014\u0006%Sh\u007fp[%\u0012m\u0010-[{\u0000`-pC,\u001e\u0003",
         "&c]79Zjy\u001d=\u0006Sx*\\=|GhH@<X\u000646R:Hk2h}\u001c6N\u0014XN\u0015=L>a\u001f\u001aJ\t\u0006Mo\u0012wM\t]^/{K7K\u00107df+}d)@\u0006-oQo;Q?]B\u0014;wdmA+6\b\rhrghT6_B:<|\u0004{yjt|>w\u001dV9\u000e4:\u001a5xYdw j`\t?iD7`H:\u0006\u00197>Z7;D/iDT",
         "a`E\u0011dD}`NP\u0007\\#+R^zU3VK|ZW\u007feZbvkk?jR;W\u007fLnajCEgs`;[VHjN<KaB\u0016\u007fV\u0003MVWza\\O[NGjG]hQ_N\u0006QeuKIimcmiC\u0006V8oQHsPVd_mIfcO}vpRBv >\bn9\u0010LyPpeY ;_0lDDf_qi+\u0019f\u0001cd\u0016D~V}\u0007",
         "7I'\u001dwy+I,\\\u0014au\u00024lpf\u0017m\u000eNYY<N\u0007`Hy\"\u0013;nxB\u0017PxLf[<MvhOu\u0015juqz|h\u0014\u0006](?\u0001p5JIh\u001e\u0014\"Ih\\$~\u0017RPH8@.@sJ\u001aCvPmD\u0012u\u001b\u001cy@:\u001f\u0012g{\u007f(\u0014)\u0017v4\u001e\u001ev,(bfE&Hub'@I@nab\u0015;Eie).",
         "l&K;u5ibY(\u001363<B6M13&FJ)$-e\u0013t-4f8+",
         "\u0016\u00165 k1QN+|\"]JJ(~71x\u0019n od/@>snaD\u001de\u007f/]\u0016N.$58UC*u1]",
         "[E,/S\u0015\u001a\u0012|bi\u0013\t\u0001,t\u0005!YBw\"iI\\\u001dp)\n\b\u000bM=\u0013S\n\u001eCt-W\u001aU\u001eL",
         ";`K@YF40\u0010\u0017!\u001d~r&lp\u0013\u0000c\u001cpG\u00192=\u0013L@\u0005\u001c\u000f#Im\u0002\u000e0FA\\B\u001e\u0015#Pm\u001e*7\u0002Sh3=\u001b\u0003\u0017@\u0004/\fBQ\u0018\u00079\fKsD=\u0019\u000f8\u0014z\u0004m#\u001bsK\u0015\u0015\u0005\u000buq!\b;<GB*)\u001b\u001du]#< \u0001\u0013\u001e>\u0018??,\u0018\u0012=n\u000bFB\u0019i'\u001d,\u0018\u0012 d\u0000CF\u00023cJ,HFc2\u0002\u0012G\u00168ez",
         "ae\u0004}?7aa\u0001t|^=a\u0011,*2\u000f5Tuu^amU .c<u\u0002>M",
         "?@\r@40w\u001eZ\u0006m\u0000f\u0019K~apzp\tY4leMTAcr\u0006",
         "<\u001f!\bu\u000e{\u0004k\u0001\u0011\nkSZ\u001baR\u001eG[\u0016->\u0004-}/K4)4b)O_\u001a\u0019u)h\u000f\u00190IR(\u0001\u0001%!\u0000X2\f\u0001Q\u001bJT=4P+a%\u001d-q\u000e|\u001e\u0004D-TJ\u0014.<J\u0006W\u0017:<y\u0001R=yF_\u0005/S8;h\r{\u001f~\u0007U&aQ\u001b\u001dzj-\tx\u0014\u007f\u000ep\t9\u0011\u0010",
         "-B\\,8)w\u001c\u0015}v[qT@\u001a.gN90\u0007z6z\"\u0013|\u0016\u0001JB]\u0003\u00002EI=\u000b|\nrH*#\u0007$u(Q!$>e\u001735\"cF(R\u00046\u0016p*77\f\"iA\"\u001f)\u0018LF.\u000f\u000b5,'4\u0004\tdNF)u6\u0018Y%\u0002\u000e\u001f*n8\u0015:- %%\u0015\u001cGb/\u0004\u0000!<j,\u0000\f~G",
         "\u0013\u001ae5\u0012[I\u00111|\u00041D\u0017p`\nMV\u001df\u0005ZPC\u0011{t\f^N\u001f7\u0005Z[E@{o\u0000P\u0011\tm\u0005",
         "\\\tjk3\u0014J\u0007?lXM\fI\u000e4cFf$j\u000bfIy\\\u0014\u0010\u0014\u0014]#\u0014\u001c:\u0010\u0011\u0007im>\u0015r\tl>\nMy;\"8\u0001U\u001aY\u001e9?oL^*76gf//?1lM\u0015\n\u0005\u001drxYk'%LI\"4\u000b>YB\u0015)\n<WL\"\u001e\r8w_<\u001ed2f\u001b\u0015kUdN\u001f\u000e<19N^\u000bSl9\u0010L\u0006n1!GRe",
         "u1\u001bD9'rm\u0011|#55a\u001a\u0010\u0011cp<BGF!&<\u001a\u0000%?te}E'`%b@\u0018?7;\u0001",
         "\rUHj\u0007!\u001b[\u001dmlx]\u0015(4'\u007f4d;\u000b\f@\u0012d\u0018*\u0017ZOeA\u0010\u000fx\u0010c\u00017+oHg(\u0018\\S1G,0\u000fw0i*6St<}\u001d\u001f# <\u0003J8\nT\u0015H\u0017/\tS>~Id\u0007C\u0015^\u0000mPM\u0018B5l=\\=f#\u00133m.\u0004(\u0010VZ,XAT\u0011 \u0014G\u001d(\bw\u0010Wqh\n\"\u001aV\u00155\nc\u001f9H5Tq\u0012\u0004\u0015-\u0003oq",
         "Kuo.4V\u001c,j&u&\u0017a(-Cb#t?f}\u001b\u001d\b\\VIFK7~et\u001c\n(4,|y6\u00015ymB\u0019<ih=\u001b\u0013,C]IJ<\u001fg&p\u001e\u0015 Cp_L,1<eJo4\u000eJ.Ff<s;ldZ)\nh}<GJ4ilV\u001cM\u00074[qF\u0016\u0015n^\r\u001a\u0014roxiG\u00143j\u00174GJ!g*i_\u001d?\u0004",
         "3EOh9w/ED)Zoq\u000e^<\u001dS=O[\b>CdY]\u00147r\u0000h[\u0016\u0006P'df$aC\u0006D\u0019)\u0017x;L\u0011\u0014je\u0014@h\u0004$c`x\u001e7\b1\u0000\\Af`d\u0012L\u0019\u001a\u0015d:\u001c_hdma[|\u001d+Ga~\u001d\u001f\u0007m\u0005a{\u0015&O\u000f\u001b~\u001b*F\u0012DcYflbIN=;l#L!`;21A\u001c=#e/\"",
         ">yh_g\u000b%6i\u0002\t\u0016+:b\u0007e$\u007fy=\\5s{!=\u001ao\u0001,4a\u001d\tN!yx\u0006{\u00194%\u007f``\u0015$&k\u001ed\n48\u0002\u0018{\r<8n\u0010e\r#Ff\u0002g\u0003!&=Q3HF/d\u0002i\u001a8+{\u0012ws",
         "}W\nR,2kY_UGk-\u0017\u000e\u00167D:YP\u0016\u000eS>\u007fK\u0006+O8UC\u0015>D|\u0006a\u0010 c:vX\f\u0005o`RR\u000b!d`XsW\u0001TL[\u007f]=M=RI\u0003\tDaAv)\u0019hP{Q\u0016<?sPu\u000b;4[iX4\u001cl~|\\0\u000eVPCz(,2`]pl{h>P\\\b&h\u007fU3U&6mX\u000e\b>as;",
         "k\")\u001c\u001f\\#v4\r\u001a=75i*=l9Kx\u0010![3y&\u001f\u001d\\/W\u0014/\u0018q(E+J\u0010@hU\u000e/\u0001q4a,\u000e\u0002t\u0019v\u0000\u000fF\\.d\u0017N\u0000\u0004-r\u0017G\"X\u0017R\u00144Ef.&8\u0017\"W?^\u001e\u0007$m\u000bC 0\u0016^\u0000b\u0000\u0011$A\tw;\rB\u0002\u0014S$3}\u0004ie)\u0012\u0006\fja%M}\u0004n|t\u0018\u0012\u0001>}+J}Q(|~M\u000fT/x5v",
         "z\r\u0005fZ7vB\tb7k5\u001f\u0015!Z1Rs\u001b\u0003Ym`RV\"uP\u007f\n&\u0003eh}XU3L^yC\u0014\u0018w>Z\u000b%\u001aKTWa\u0001%[me]7\u0013|W@T\u0011\u0007}0)t!4lVYH\u001b\u0017qKcT-:QDz^13xCV\t0+pChA\n3ynp]\u0000Z\u000eo!_\tgSwvAjfQ1r\\\u000e;Qpw3\tdX2t\n\u0005+T6\u0019",
         "O\u0004|Z\u0016f\t\u0000yRphI$tL\u001fm_\u0014\u0013\u001a\u00111^\u001b.G\tf@x",
         "*6\u0004\u001fc\t)j\u000e\u0001=1vb\u001d\u00199]D?ZCf1*>\u0000Ge]mf\u001e\u001b,1*?\u001b\u001d!Okd\n\u0010e1",
         "\u001csV\u0007=\u0002I.J\u000bEZ_;K\u0007\u001c\u007fOS\u0000Z#R\u0002&BW\u001cP/mYe\u0002N\u001fU}y:|8Oy{*b\u0002'c{\u0003\u007f?oY\u0003\u0014{KM\u0004c4e\u0012kvh,\u0005\"n~at}/,\u000b^}^\u0016k\u0007D?ZI-w^\u0002U/f\n\\\fc..YA(\u0003?X@:y\u000f\u0015/DE~S\u001f\u0017\u0007\\zT\u001csZ\\;Qs+]\u0005.P\u0017v]D+?",
         "gIK'M-g\u0013\u00133\u0001I;\u0019^-[%\tN\u0013t\rI#IG3P5:\u001eC#<pe\bN)Gxf\fBv<pc\n\u001a0Ls5DH*<",
         "]\n?Yp:\u001c]o\u0014J<\u000fN?\u0002&\u000e[\raUpYXN%[rg\\^n\u0006J",
         "0\b\u001fi\u007f\u0005q_O$E\u0003bL\u001f2)15\u000bDluf1P\u001bm#\u001brT\u0013-E",
         "^N\u0003\u0010j7\u0003\u0015\u000fQV9TX\u000eI:\u000b\u0000\u001cW\u0012VbY@VH+!]H\u0016.16T\u001aRElmX[n",
         "\u0004?x<M\r\u00004q\u007f<\r\u000f(\u007f\u007fG\u001abjt:W\u0018\u00067t{Rw^0-nS\u0013\u00030lk<",
         "\\k3Y$f@k8\u0018G~\u001e 3-\u000bc\f29\u00186Bn`\u001a6!k|\\'\u000b>_\t}\r\n\u0006Bke\u001e\u000f#$wo\u0011\u0001{V\rP`Q(GjQg#\u001bRti\u0010\u0011&&QPf&\fj\fH\u0012\u0005\u0006]P|bP%Vww'\u0003\u0019G{BaQ\u0000i\n4 W\u000e]~k\u0001h %Tm8\t$z\u0003t]Q&#^o`\f>t@\f",
         "YL.\u001eI\u001cEL%_*\u0004\u001b\u0007\u0006B{*W\u0014'mD\u0003UN\u001c\u007fj&WA\u0011Ck\u0019ew#wF,Ggy@R&\u0006K8J@9]\u0013?t\u001a\u0005MM\"QJ\u0001kG:\u0013Z>z\u0011\"`N\u0004\u0007i;HW\u0005|gy\u0013w'G\u0012\u0005pn8um\u0006Ql+t\u0011\u000eje1\\[x/\u0016\u0007\b@/KK\u0007IE@CP\u0004\f\u00102FW\u0000G+",
         "MK\u0019\u0015G^\nPS\u001c#Z\u001a\u0007z\t\u001as\u0007jt>\u007fzwef\u0007Gc\u000bzG\tXo\bKN\u000e^AoKX/`DmuC\u0006\u001ex|\u0013a\u000fLd]Nd\u001cd\u0000yVS+e\u000e|jaJfr\\K\u0012\f|tX\u0011i\u0018F\u0002\\Z\u0017O[q\u007fOm,Ax\fgU\u000bnv\u000eZSw\u001fY\t@G\u0013BYHE(",
         "V}\u0011jOjQaS1vuE-A\u0012/`\u001bPH\u0018\u0007tSNd(9H#=h\bIA\u0015\u007fn<\u001a^)0C#Fy$eS.\u0013B9n\u007f+\u0018(\u000fJr>Ji\ree6<)\u0019ATj( $jbb)~/8^:\u001dQ\u0007Fo9)S$@|\u000e\u000br\u000eXP9\r\\\u0014mgSJvVjA7\u0017v\u0017o.o\u0010/\u0002nJ2\u0010n\u0007\u0001",
         "\u0016!`!\"hP8jcX3ErA\u0016\u00024\u0007&f\u00009:\u0017\u001ap\u0002\u001d\u0019\u000e\u001bv66;W1@`i5\u00053x\u00003/P.4/2?\u0012eg/\u00074*\fg\u0001)\u0012R\u00050'\u0014\u0014\u00070r`\b\u0014/fJ\u0014\to-\u0019e\u0002\u0019\u0011S\u0012s\r$6P8n=\u0005\u0011\u000e56\u0019\u0011:\u000f=7_gn\tb0<&9Y/\nc>i\u00021n>>(\u0007^3>`:\ncn&7$i",
         "Hk\u0007?v1\u0005`S.\u001a7\u0014}\t#v\u0005C:Wz+R\u0015{\f\u007f! \u0010|\b4\u001a",
         "\u0004Q\u0005}D\u0013\u0018Q\u000e<'\u000bF\u001a&\u0012h4*\u000b$!z\u0013RZ\r*\u001d,1q\u00103y\u0003\u0016|4\u001ce\u0014,G\u0010<d\u0011&G\b\u0015j\u0004\u0011i0\u0001@4 \t/'\u001d+V\r\u00177A\u001e/N'\u0010z\u0003U\u0007$\u0012\u001e$\u0017U/uf3\u0012\u000b\fp|''D\u0014'I\u0015\u0003u[\u0012\u001a%#u\u000fL\u001b^\f\u000e\u00143\u001c\u0002\u00066R-\u001f\u0002\t\u000b\u000f5H\u001cj",
         "\u0015\by>\u0013\u0016\u0010\u0019ye\u001c+IDl}\u0013LP$\u0018B\u0010it\u0012\u001dA<\u0011\u00111\u001ax\u000bu]1,x#tC\u0002,[ U\u0010\u0004\nf+a|\u0013 <3SG\u0007\u000eh\u0006WR* b\u001b\u0016V.<:YV\u0016\u0014\u0018==Sa\u0010;=-oW\u0002<b\u000fEf,)ZXn}U\u007fj\u0019FB\u0019\rUb\u0014\u0014\b|=\u0001UCX1\u0007[J\u0014\u0004#:\u0006RC\u001a@9\u0002O\u0014\u000e=z\u0006GTh",
         "\u0019tiK<\u0012\u0015h4NRLD'GY+dYoW\u0019\"c\u0017;:v4\u0016/kz\u0015\u001dIWYAs1USkL\u0010>[$Ft\u0013\u0002r!K6Hll0A4hm\u00131Id\u0011\r[0TKtmE\u0002InClB\u001843R4s4JPg<\u0013Vy@\u0015,L\u000bPkW\u0000\u0011\u00150M)nOW`dM3O\u0016e\u000bE(LS0y@/H\u0018\u000b",
         "\u0016RLKG6K\t@\n{8\u001cDA\u0012\u0017\nJ\u0005\u001cJF]OXEM\u001d \f\\M\r{:\u001bU\u001fI\u0010g@Y^u",
         "Eu\u0015\u0001{y\u0016(\u0001\u0015C#A*\u001a\u0014*/x$\u001a\u0004.I\u001f,F\u0015 tB4\u0011\u000bC",
         "|\u000b,$<Ej\u0005y#W\u001c,Kwgo<J.qB.)M#Ju\u0010FD\u001djdo&Z\u0018$u4A9)N#\u0019\u0003i\u0015H%\f\tK9^P\t%;\u001ezsn#K8gg7\u0018\u007f8-C8@^#su\u0011Gi\u0018iwf&Y\u001bdx0(n\u001ckS\u0007EP\u001c{V0G\\\u001es\u001a*De\u0019yf3\u0013a\t\u0015&1Fk\bq{1\u0007ng,{o\u0015cZqc8\u000b\u0000",
         " [[YDpa\u0000JT\u0000\u000e|\u0006]]\\bNQ\u001f\u0007\u00016\u0019\u0013\u001eW\u0004`a\bQVY\u000e Z@\u0003\u0000bg\u0002^_I\u000e \u0002H\fIg \u0006M\u0005\n\u000e",
         "i7\u000b\u001bh\u0007o3\u0007CY\rm-\u000e\u0016#\u0007l'v\u001b;\bz/\u0016@h\\1H\u0015\u0000$\u0002;)\u0013\u0004(Z\n",
         ":yJc%[j7Hc\u001aD{d7\u0002jMm\u0006\u0007&&Q*7,\u001aPS,\u0007+:Bb5\r,\u0014*p<pE\u001ftE\u0011xE?Q^\u00142\u0015\rvy\u0010\u0010(\u0015yel,H\"@\u001e-\u0001\u0017\u0018ag-q+\u001bjH7\r\tg*j\u0010\t0gSp\u0005uK\u000fab3u\u001c4PO\bp1_#@o$\u0016b~X8:u",
         "\u0006\u0013})_gX\u001fn{E\u0005ZR!\u001fx8\u0006\u001e5:e\\T L\u000enoe\u0001W'Xep\u000eF.P>c\u001cv*_F\u0003?r}z<v%<\u001ba4t:1\u0004xo^;69uL\u007f,`&CD\u0000O7\u000fDld\u0001A\u001bX<U\u001c5\u0014~\\\u007f%_\u000b\u007fIA\u001ff\u001bzXa\u0017L\u0001?9YAf*[dY\u0000cE\u0003c\u0000\u0015b!^cA\u0010\r)E`\u0004E\u007f,BdO~",
         "#`[9Y;$<Q\u0001C)c0Zmq\u007f&m\u0002=&+`9B0CyrkS\u0001\u001f%'<^<B=p\"=",
         "}\u001c_wM>rL\u0004 5e8\u000eU@i\\yx\fXqa-y\fC\rpLXVgdD[c,#sre\u001e5z\tYFc,cW;Kf\bA\u000e;E\u0012\u000berQpE\u0002`EIqG%[\u000f~Fg\u0011&uFyG\u0012DiZe[S@|Q{A\u001c!|ITZ\u0013&DkqA\u0016\u001b\tf+I\u0001\u007fTfjLn\"T8xAS\u007fLof\"",
         "]@\u00104\u0013zZ\\Ro*z\u000fGBq*<\u0004\u0003DbNa\u0004BA\rFz\u0007\u0007\u0014\u007fC}\u0003L/",
         "\u0015p\u000f`7+\tp\u0004!T3W;Q *=+\\]\u000b\u001e\f2W]#60\u0011W_hk\u0017\u0014&Z691\u001bW\u0004\f\u0013\u000b0^&581'-(3\n\u000f\u0001/\u0000(\u0012\n5W\u000fk:\u0019CK80n\u000f*s\u001d\u001f%g\u0005/\u000f\u000b\u001a71v=\u0014&*\u0017f',\n\u0017\u0005Z\u001a\u001blf:|\u0000Qh0D|\u000e550\u0005yao42Cq\u001c,0:\u0003\u0017",
         "<g1rE\"a<=3y,6q<+\u0015\u001ed4eqCIb<=rB%%d#.\u000bIbld \u001at?t3>y",
         "\u0018\u000fc59{YX3x\u0003}JKcnoO\u001a\u000798\u0003\u007fMZ=5h\"\u0016V|\t",
         "+l:8l\u0016(00&2.w8#>6BEec``..3`5>Js3!0Q\u0011*5cd2P}e.^"
      };
      m = var6;
      String[] var7 = new String[223];
      var7[2] = "java/lang/Boolean";
      var7[4] = "java/lang/Float";
      var7[6] = "java/lang/Integer";
      var7[9] = "java/lang/Double";
      var7[19] = "java/lang/Void";
      var7[27] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoMace";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Automatically flies towards an enemy to smash them.\n\u0001Requires Aura module enabled.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Unlimited";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "%s, %.1f";
   }
}
