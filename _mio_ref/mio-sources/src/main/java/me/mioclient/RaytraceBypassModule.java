package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class RaytraceBypassModule extends Module {
   private static final Vec2f[] m$$7QeC32QyR21Wjr0ywzCyMdD6Zl3keVZU9HLVhSnoK9hFlvNHMcMG1gkTGvv3cX6AbpWuQprE11kuTNFIxz757fRvGkYIiaq02;
   private MioType0042 m$$qzEWI6JHbMbkopa6gsTMEYtKvvypR40EXauU11MQLNqBXH5vVArpmIWNcG1beLTrAGg69T7RJAed6pMDFg9GJTtkclgsZLZfU;
   private MioType0042 m$$vjVcUejqSiJLlxO60NqYdvxBsMNlsJ9j1HgdhFUFg03OVbbjpxvqFRAb3pb9GdK1PPhWFXTkJjXOlOHqzq85fz8lHMPu33x7P;
   private MioType0042 m$$QmyC8NPD1BoopcPgqVWY6Hf1qGtwi8akMFWhIMzWCurvHOVhuimcUP162ixrqGudBIvpo2XfKL6254tDYVcKyXmjelcEe09El;
   private MioType0042 m$$DLSCcPYTKZSRFjHYhcR48otPFC1RzaESL0t4o51aFEcMy0xYpVs9mnNy0Bz7F33k603rSPa2tJyWniPT3a2fOAUQqbAtuDOKo;
   private MioType0042 m$$At0AyOXm4fY1kxmsF5kEZwwgAhVZK9kqzhsmdMFok82BxKEUWahujmMSTh6lx3hN8AjP9BlYZllKYZ13cPHRYieDZNQHDxBdn;
   private MioType0042 m$$vKEWAiZkkN5CJrGpXrkm2ZjnbFHTDBn4vxtvAwUs79LeMU6nNqt8l3NSU1J7HdSG0A0CEf19yhFYGQ5HESFZt2xT8UbWMYClZ;
   private MioType0042 m$$VvhhfXbwHRBmiiecPD8pv6Ivz21Zi6maG6718naBwI9IQjFtWhpiNVwfbC42GqRrAHRd5lOiUMHyps0Cpw3r39I6DxfweLxIL;
   private MioType0042 m$$17joclT8GniHgRFWJCBzYefBoAhJpg6a1Y5oUzJ8Q9euUv0jHckc07aZt4mIxpZW22U6FQAd0kxsTuKghjKXADWtwavTfvFOm;
   private MioType0042 m$$7HfKyTeQ61VS4BSOhYUvoQSFP3hjN5fvoQVEUXGw0HqlobcSrzhUPxKsi1VIFHPQYzUl8n3s6uAMbLFhcJOZ33d1jJ7MS86r5;
   private MioType0042 m$$O3tAjNoVlT7bKgM5wNgmvHebFcTjHqLPJHIslo2QovdLugjBYZo5sT8GfQlgCy2DtQnvzsiZqaebax3t5NcrajrJQaDybTM1a;
   private MioType0042 m$$cCfiGoBzPclmbuVv18dcpbP0wZjD8wlWFJKJaczYQ0QgMC8oX6yqs6ippKV7e9h9SElNYZuxH6DQa4ZXK7Jl94QXhm28lKNXo;
   private MioType0042 m$$rkyyd1tx5qVKKOB37u8xHW5ZrV8SqigwYhhov29Qe96G8oCAGZAVAzsTGtDZfVuuMe3BUlJjCQZHNaUebEVWkaqJ4RrU2bOvT;
   private final MioType0557 m$$sWCHte1e4CYPvt3S0L4nAl55RJwjByS19y7WeKkI02MgAP5rm7efrFiSnPU6UkBL99grukl8lxsXApkBjlfOu5XnJhleAS28B;
   private int m$$DePYD85AKUdNlBoAawi5VDI5DPy93aH0oJ9fA86tymatMoTGn2QgIjjP31eFfQcBZtCVc3AykZHNIPl4g8NKhxOwgwo9Fz1yC;
   private float[] m$$RUwlgEjqCc2eTsiMtc8f6gqmJk3y42JQenySBeEwwqA5REF2aKCCuwLKz6rg6411X6BLhZ089Ub6cCT0bDgnnFsc5NmoFZlPi;
   private static int protectionSeed = 1693003706;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public RaytraceBypassModule() {
      super(recoveredText$0(), recoveredText$1().formatted(Formatting.YELLOW), MioEnum1311.EXPLOIT);
      RaytraceBypassModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$sWCHte1e4CYPvt3S0L4nAl55RJwjByS19y7WeKkI02MgAP5rm7efrFiSnPU6UkBL99grukl8lxsXApkBjlfOu5XnJhleAS28B = new MioType0557();
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -1000)
   private void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(MioType0516 var1) {
      if (this.m$$RUwlgEjqCc2eTsiMtc8f6gqmJk3y42JQenySBeEwwqA5REF2aKCCuwLKz6rg6411X6BLhZ089Ub6cCT0bDgnnFsc5NmoFZlPi != null) {
         MioType0042 var2 = this.m$$vjVcUejqSiJLlxO60NqYdvxBsMNlsJ9j1HgdhFUFg03OVbbjpxvqFRAb3pb9GdK1PPhWFXTkJjXOlOHqzq85fz8lHMPu33x7P;
         if (var2.getValue() == RaytraceBypassModule.MioEnum0189.MOTION) {
            short var5 = 1000;
            float[] var4 = this.m$$RUwlgEjqCc2eTsiMtc8f6gqmJk3y42JQenySBeEwwqA5REF2aKCCuwLKz6rg6411X6BLhZ089Ub6cCT0bDgnnFsc5NmoFZlPi;
            MioType0626 var3 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
            this.m$$DePYD85AKUdNlBoAawi5VDI5DPy93aH0oJ9fA86tymatMoTGn2QgIjjP31eFfQcBZtCVc3AykZHNIPl4g8NKhxOwgwo9Fz1yC++;
            int var10000 = this.m$$DePYD85AKUdNlBoAawi5VDI5DPy93aH0oJ9fA86tymatMoTGn2QgIjjP31eFfQcBZtCVc3AykZHNIPl4g8NKhxOwgwo9Fz1yC;
            MioType0042 var6 = this.m$$QmyC8NPD1BoopcPgqVWY6Hf1qGtwi8akMFWhIMzWCurvHOVhuimcUP162ixrqGudBIvpo2XfKL6254tDYVcKyXmjelcEe09El;
            Integer var7 = (Integer)var6.getValue();
            if (var10000 > var7) {
               this.m$$RUwlgEjqCc2eTsiMtc8f6gqmJk3y42JQenySBeEwwqA5REF2aKCCuwLKz6rg6411X6BLhZ089Ub6cCT0bDgnnFsc5NmoFZlPi = null;
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractBlockC2SPacket var2
         )
       {
         MioType0557 var10000 = this.m$$sWCHte1e4CYPvt3S0L4nAl55RJwjByS19y7WeKkI02MgAP5rm7efrFiSnPU6UkBL99grukl8lxsXApkBjlfOu5XnJhleAS28B;
         MioType0042 var5 = this.m$$DLSCcPYTKZSRFjHYhcR48otPFC1RzaESL0t4o51aFEcMy0xYpVs9mnNy0Bz7F33k603rSPa2tJyWniPT3a2fOAUQqbAtuDOKo;
         Integer var6 = (Integer)var5.getValue();
         long var10001 = var6.intValue();
         int var10 = -1642444778;
         long var8 = var10001;
         MioType0557 var7 = var10000;
         if (var7.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var8, var10)) {
            PlayerInteractBlockC2SPacket var11 = var2;
            Hand var26 = var11.getHand();
            PlayerInteractBlockC2SPacket var12 = var2;
            BlockHitResult var15 = var12.getBlockHitResult();
            Hand var14 = var26;
            RaytraceBypassModule var13 = this;
            var13.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14, var15);
         }
      }

      MioType1552.MioType1555 var16 = var1;
      if (var16.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerActionC2SPacket var24) {
         PlayerActionC2SPacket var17 = var24;
         if (var17.getAction() == Action.START_DESTROY_BLOCK) {
            Hand var27 = Hand.MAIN_HAND;
            PlayerActionC2SPacket var18 = var24;
            BlockPos var19 = var18.getPos();
            Vec3d var10004 = var19.toCenterPos();
            PlayerActionC2SPacket var20 = var24;
            BlockHitResult var23 = new BlockHitResult(var10004, null, var20.getPos(), false);
            Hand var22 = var27;
            RaytraceBypassModule var21 = this;
            var21.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var22, var23);
         }
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Hand var1, BlockHitResult var2) {
      MioType0042 var8 = this.m$$qzEWI6JHbMbkopa6gsTMEYtKvvypR40EXauU11MQLNqBXH5vVArpmIWNcG1beLTrAGg69T7RJAed6pMDFg9GJTtkclgsZLZfU;
      Boolean var9 = (Boolean)var8.getValue();
      if (!var9) {
         BlockHitResult var10 = var2;
         Vec3d var10000 = ((HitResult)var10).getPos();
         int var12 = 100281933;
         Vec3d var11 = var10000;
         if (MioType1312.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var11, var12)) {
            return;
         }
      }

      ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var13.isUsingItem()) {
         Hand var15 = var1;
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var76 = ((LivingEntity)var14).getStackInHand(var15);
         Item var17 = Items.EXPERIENCE_BOTTLE;
         ItemStack var16 = var76;
         if (var16.isOf(var17)) {
            return;
         }
      }

      Object var3 = null;
      boolean var4 = false;
      MioType0042 var18 = this.m$$vKEWAiZkkN5CJrGpXrkm2ZjnbFHTDBn4vxtvAwUs79LeMU6nNqt8l3NSU1J7HdSG0A0CEf19yhFYGQ5HESFZt2xT8UbWMYClZ;
      Boolean var19 = (Boolean)var18.getValue();
      if (var19) {
         BlockHitResult var20 = var2;
         Vec3d var77 = ((HitResult)var20).getPos();
         MioType0042 var21 = this.m$$At0AyOXm4fY1kxmsF5kEZwwgAhVZK9kqzhsmdMFok82BxKEUWahujmMSTh6lx3hN8AjP9BlYZllKYZ13cPHRYieDZNQHDxBdn;
         Integer var22 = (Integer)var21.getValue();
         double var10002 = var22.intValue();
         double var28 = 0.0;
         double var26 = var10002;
         double var24 = 0.0;
         Vec3d var23 = var77;
         var77 = var23.add(var24, var26, var28);
         int var31 = 628622988;
         Vec3d var30 = var77;
         float[] var5 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var30, var31);
         float var10001 = var5[0];
         float var84 = var5[1];
         int var35 = -480291730;
         float var34 = var84;
         float var33 = var10001;
         RaytraceBypassModule var32 = this;
         HitResult var6 = var32.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var33, var34, var35);
         HitResult var37 = var6;
         RaytraceBypassModule var36 = this;
         if (!var36.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var37)) {
            BlockHitResult var38 = var2;
            Vec3d var81 = ((HitResult)var38).getPos();
            int var40 = 628622988;
            Vec3d var39 = var81;
            var10001 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var39, var40)[0];
            int var41 = 1127481344;
            float var43 = var10001 + 180.0F;
            RaytraceBypassModule var42 = this;
            var6 = var42.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var43);
         }

         HitResult var45 = var6;
         RaytraceBypassModule var44 = this;
         if (!var44.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var45)) {
            var4 = true;
         }

         if (var4) {
            MioType0042 var46 = this.m$$cCfiGoBzPclmbuVv18dcpbP0wZjD8wlWFJKJaczYQ0QgMC8oX6yqs6ippKV7e9h9SElNYZuxH6DQa4ZXK7Jl94QXhm28lKNXo;
            Boolean var47 = (Boolean)var46.getValue();
            if (!var47) {
               return;
            }
         }

         if (var4) {
            MioType0042 var48 = this.m$$cCfiGoBzPclmbuVv18dcpbP0wZjD8wlWFJKJaczYQ0QgMC8oX6yqs6ippKV7e9h9SElNYZuxH6DQa4ZXK7Jl94QXhm28lKNXo;
            Boolean var49 = (Boolean)var48.getValue();
            if (var49) {
               BlockHitResult var50 = var2;
               var77 = ((HitResult)var50).getPos();
               int var52 = 628622988;
               Vec3d var51 = var77;
               float var7 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var51, var52)[0];
               float[] var83 = new float[]{var7, 0.0F};
               MioType0042 var53 = this.m$$rkyyd1tx5qVKKOB37u8xHW5ZrV8SqigwYhhov29Qe96G8oCAGZAVAzsTGtDZfVuuMe3BUlJjCQZHNaUebEVWkaqJ4RrU2bOvT;
               Float var54 = (Float)var53.getValue();
               var83[1] = var54;
               this.m$$RUwlgEjqCc2eTsiMtc8f6gqmJk3y42JQenySBeEwwqA5REF2aKCCuwLKz6rg6411X6BLhZ089Ub6cCT0bDgnnFsc5NmoFZlPi = var83;
               int var57 = 1625725507;
               float[] var56 = this.m$$RUwlgEjqCc2eTsiMtc8f6gqmJk3y42JQenySBeEwwqA5REF2aKCCuwLKz6rg6411X6BLhZ089Ub6cCT0bDgnnFsc5NmoFZlPi;
               RaytraceBypassModule var55 = this;
               var55.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var56, var57);
               return;
            }
         }

         HitResult var58 = var6;
         var3 = var58.getPos();
      } else {
         BlockHitResult var59 = var2;
         Vec3d var80 = ((HitResult)var59).getPos();
         MioType0042 var60 = this.m$$At0AyOXm4fY1kxmsF5kEZwwgAhVZK9kqzhsmdMFok82BxKEUWahujmMSTh6lx3hN8AjP9BlYZllKYZ13cPHRYieDZNQHDxBdn;
         Integer var61 = (Integer)var60.getValue();
         double var85 = var61.intValue();
         double var67 = 0.0;
         double var65 = var85;
         double var63 = 0.0;
         Vec3d var62 = var80;
         var3 = var62.add(var63, var65, var67);
      }

      if (var3 != null) {
         int var70 = 628622988;
         Vec3d var69 = (Vec3d)var3;
         float[] var75 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var69, var70);
         this.m$$RUwlgEjqCc2eTsiMtc8f6gqmJk3y42JQenySBeEwwqA5REF2aKCCuwLKz6rg6411X6BLhZ089Ub6cCT0bDgnnFsc5NmoFZlPi = var75;
         int var73 = 1625725507;
         float[] var72 = var75;
         RaytraceBypassModule var71 = this;
         var71.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var72, var73);
      }
   }

   private void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(float[] var1, int var2) {
      MioType0042 var3 = this.m$$vjVcUejqSiJLlxO60NqYdvxBsMNlsJ9j1HgdhFUFg03OVbbjpxvqFRAb3pb9GdK1PPhWFXTkJjXOlOHqzq85fz8lHMPu33x7P;
      if (var3.getValue() == RaytraceBypassModule.MioEnum0189.PACKET) {
         float var10000 = var1[0];
         float var10001 = var1[1];
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var7 = ((Entity)var4).isOnGround();
         float var6 = var10001;
         float var5 = var10000;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
      } else {
         MioType0042 var8 = this.m$$vjVcUejqSiJLlxO60NqYdvxBsMNlsJ9j1HgdhFUFg03OVbbjpxvqFRAb3pb9GdK1PPhWFXTkJjXOlOHqzq85fz8lHMPu33x7P;
         if (var8.getValue() == RaytraceBypassModule.MioEnum0189.CLIENT) {
            float var10 = var1[0];
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((Entity)var9).setYaw(var10);
            float var12 = var1[1];
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((Entity)var11).setPitch(var12);
         }
      }

      this.m$$DePYD85AKUdNlBoAawi5VDI5DPy93aH0oJ9fA86tymatMoTGn2QgIjjP31eFfQcBZtCVc3AykZHNIPl4g8NKhxOwgwo9Fz1yC = 1;
      MioType0557 var16 = this.m$$sWCHte1e4CYPvt3S0L4nAl55RJwjByS19y7WeKkI02MgAP5rm7efrFiSnPU6UkBL99grukl8lxsXApkBjlfOu5XnJhleAS28B;
      int var13 = ((-1851019368 + (protectionSeed - var2) >>> 6 | -1851019368 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
      int var15 = Integer.reverseBytes(var13) ^ protectionSeed;
      MioType0557 var14 = var16;
      var14.reset(var15);
   }

   private HitResult m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(float var1, float var2, int var3) {
      short var10000 = 3796;
      ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var15 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      ClientPlayerEntity var14 = var10001;
      Vec3d var4 = ((Entity)var14).getCameraPosVec(var15);
      long var35 = 1248912264353123158L;
      float var5 = var2 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      float var6 = -var1 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      double var16 = var6;
      float var7 = MathHelper.cos(var16);
      double var18 = var6;
      float var8 = MathHelper.sin(var18);
      double var20 = var5;
      float var9 = MathHelper.cos(var20);
      double var22 = var5;
      float var10 = MathHelper.sin(var22);
      int var24 = (1302134776 ^ protectionSeed & var3) - (protectionSeed ^ var3) ^ (protectionSeed | var3);
      float var11 = Float.intBitsToFloat(var24);
      Vec3d var12 = new Vec3d(var8 * var9, -var10, var7 * var9);
      double var36 = var12.x * var11;
      double var10002 = var12.y * var11;
      double var30 = var12.z * var11;
      double var28 = var10002;
      double var26 = var36;
      Vec3d var25 = var4;
      Vec3d var13 = var25.add(var26, var28, var30);
      ClientWorld var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      RaycastContext var33 = new RaycastContext(
         var4,
         var13,
         ShapeType.OUTLINE,
         FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
      );
      ClientWorld var32 = var34;
      return ((BlockView)var32).raycast(var33);
   }

   private HitResult m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(float var1) {
      MioType0042 var5 = this.m$$7HfKyTeQ61VS4BSOhYUvoQSFP3hjN5fvoQVEUXGw0HqlobcSrzhUPxKsi1VIFHPQYzUl8n3s6uAMbLFhcJOZ33d1jJ7MS86r5;
      Float var6 = (Float)var5.getValue();
      float var2 = var1 - var6;

      while (true) {
         MioType0042 var7 = this.m$$7HfKyTeQ61VS4BSOhYUvoQSFP3hjN5fvoQVEUXGw0HqlobcSrzhUPxKsi1VIFHPQYzUl8n3s6uAMbLFhcJOZ33d1jJ7MS86r5;
         Float var8 = (Float)var7.getValue();
         if (!(var2 < var1 + var8)) {
            return null;
         }

         float var3 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;

         while (true) {
            MioType0042 var9 = this.m$$O3tAjNoVlT7bKgM5wNgmvHebFcTjHqLPJHIslo2QovdLugjBYZo5sT8GfQlgCy2DtQnvzsiZqaebax3t5NcrajrJQaDybTM1a;
            Float var10 = (Float)var9.getValue();
            if (!(var3 < -var10)) {
               MioType0042 var19 = this.m$$7HfKyTeQ61VS4BSOhYUvoQSFP3hjN5fvoQVEUXGw0HqlobcSrzhUPxKsi1VIFHPQYzUl8n3s6uAMbLFhcJOZ33d1jJ7MS86r5;
               Float var20 = (Float)var19.getValue();
               var2 += var20;
               break;
            }

            int var14 = 793495773;
            float var13 = var3;
            float var12 = var2;
            RaytraceBypassModule var11 = this;
            HitResult var4 = var11.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var12, var13, var14);
            HitResult var16 = var4;
            RaytraceBypassModule var15 = this;
            if (var15.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16)) {
               return var4;
            }

            MioType0042 var17 = this.m$$7HfKyTeQ61VS4BSOhYUvoQSFP3hjN5fvoQVEUXGw0HqlobcSrzhUPxKsi1VIFHPQYzUl8n3s6uAMbLFhcJOZ33d1jJ7MS86r5;
            Float var18 = (Float)var17.getValue();
            var3 += var18;
         }
      }
   }

   private HitResult m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(float var1, float var2, int var3) {
      int var13 = (-480225683 + (var3 & 3) ^ 512) - (var3 & 65536) ^ 0;
      float var12 = var2;
      float var11 = var1;
      RaytraceBypassModule var10 = this;
      HitResult var4 = var10.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var11, var12, var13);
      HitResult var15 = var4;
      RaytraceBypassModule var14 = this;
      if (!var14.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15)) {
         return null;
      }

      for (Vec2f var8 : m$$7QeC32QyR21Wjr0ywzCyMdD6Zl3keVZU9HLVhSnoK9hFlvNHMcMG1gkTGvv3cX6AbpWuQprE11kuTNFIxz757fRvGkYIiaq02) {
         int var9 = 0;

         while (true) {
            MioType0042 var16 = this.m$$17joclT8GniHgRFWJCBzYefBoAhJpg6a1Y5oUzJ8Q9euUv0jHckc07aZt4mIxpZW22U6FQAd0kxsTuKghjKXADWtwavTfvFOm;
            Integer var17 = (Integer)var16.getValue();
            if (var9 >= var17) {
               break;
            }

            float var10003 = var8.x;
            MioType0042 var18 = this.m$$VvhhfXbwHRBmiiecPD8pv6Ivz21Zi6maG6718naBwI9IQjFtWhpiNVwfbC42GqRrAHRd5lOiUMHyps0Cpw3r39I6DxfweLxIL;
            Float var19 = (Float)var18.getValue();
            float var10002 = var1 + var10003 * var19 * var9;
            float var10004 = var8.y;
            MioType0042 var20 = this.m$$VvhhfXbwHRBmiiecPD8pv6Ivz21Zi6maG6718naBwI9IQjFtWhpiNVwfbC42GqRrAHRd5lOiUMHyps0Cpw3r39I6DxfweLxIL;
            Float var21 = (Float)var20.getValue();
            var10003 = var2 + var10004 * var21 * var9;
            int var25 = -1269135139 - (-1693003707 | var3) ^ var3 >>> 1;
            float var24 = var10003;
            float var23 = var10002;
            RaytraceBypassModule var22 = this;
            HitResult var27 = var22.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var23, var24, var25);
            RaytraceBypassModule var26 = this;
            if (!var26.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var27)) {
               return null;
            }

            var9++;
         }
      }

      return var4;
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(HitResult var1) {
      if (var1 == null) {
         return false;
      }

      HitResult var2 = var1;
      return var2.getType() == Type.MISS;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "|>\u0007t[\f|>\u0010(W\u0003fu\u00106W\u0016a\u0004Ai\u000f";
      m[1] = "lT<\rpalT+Q|nv\u001f+O|{qnz\u0010$,a])PnW0\u0005x";
      m[2] = "\u0013\u0002s}\n\r\u0018\rb2b\r\u0016\u0002q";
      m[3] = float.class;
      n[3] = "java/lang/Float";
      m[4] = "nG\u0002|Et`NEtBo-O\b5\u001aYniIDtKMNMrK)QWv|zWLjedmbgJVdG\\h\u001aO'\u001dyuq\u0019Y\u001c}rJXp[w[n[`cwntbyEnHqGUAlVXmT\u0019KLIg\u007fJWBeHBUwEd|V}HlzGVJ";
      m[5] = int.class;
      n[5] = "java/lang/Integer";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = ";p\u0012\u0018G.5yU\u0010@5xx\u0018Q\u001e\u0016\u0018OH/\u001d \u0013\u007f\u0005\u0002\u001dxd'T\u001eb;<eh;x.ePt2f1$rO;](/Xp\u0016G\f\feW\u0000t/n}\f\u0006\u001a)\u0012y\u000e$O\u0014\"AzAo*\u0019vX\u0005hs\fFd0v\u0011\u001fM\u00053g\n\u0019-\n\u0012_9;z[<J";
      m[8] = "art{>\u0010j}e4_\u001eavan";
      m[9] = "N\u0013<.M\u001bE\u001c-a*\u0019P\u0017-*\u0011";
      m[10] = "+^mGKM Q|\b'N.S~G\u000b";
      m[11] = "t1h9\u000fxt1\u007fe\u0003wnz\u007f{\u0003bi\u000b.#Q";
      m[12] = double.class;
      n[12] = "java/lang/Double";
      m[13] = ";udfg\u0012;us:k\u001d!>s$k\b&O!\u007f3B";
      m[14] = "{??sID{?(/EKat(1E^f\u0005zj\u001d\u001f";
      m[15] = "T\u001d]\f\u0011xZ\u0014\u001a\u0004\u0016c\u0017\u0015WE\u0013|~KB\u00142x\u000b\u0017A\u00121{]1\u001d\r\u0016qt\u0017>40C\u0001\u00148)@QN\u0019\"*\u0014T\u0001\b;W3{C19\":|t>\u0000X,fL\u000b=\u0007>~_N\u001a\u000b/M\u000f\u000e\u001e\u0017\u000fyA\u00112\f\tyc\t\u001d)+Y[L\u0002\u0018\u000b@k\u0010\u00122?";
      m[16] = "{Q";
      m[17] = void.class;
      n[17] = "java/lang/Void";
      m[18] = "\u001a=v\u0001\u0015e\u001a=a]\u0019j\u0000vaC\u0019\u007f\u0007\u00071\u0016N9";
      m[19] = "pnyc\"Apnn?.Nj%n!.[mT:yy";
      m[20] = "1]Kz3p1]\\&?\u007f+\u0016\\8?j,g\u000efh!";
      m[21] = ";D~Y=Q5M9Q:JxLt\u0010\u0019\u000b,g\u0018cdl\u0001n'R\u0010r8\u0014i]\u001by\u0019\u0015\u0012m,k\u0015\u0016>P\u001b\r.\u0014 S0YoL\u0014|\u0019z>B\u0012E\u0004\f\u001eO#E.X3td\\ct\u0014V\u0007R<de@\u001f\u0006\u0000}cB1w\u0011S\u001bT\u0014w\u001a\u0007<O\u0018X\"w\u0007i\u0006_\u0011";
      m[22] = "O0";
      m[23] = ":@";
      m[24] = "*)GmQm*)P1]b0bP/]w7\u0013\u0000v\u000f6";
      m[25] = "`\\*`\u0019\u0014`\\=<\u0015\u001bz\u0017=\"\u0015\u000e}fh}L";
      m[26] = "(\u001ab?\u001c!(\u001auc\u0010.2Qu}\u0010;5 %(Dq";
      m[27] = "|\u001aEbWlr\u0013\u0002jPw?\u0012O+d[Y,>|L6]3\u00199do@-\u00058kGK>\u001d<HkK\u0006*|\u000eD[K/vy`w\b,vZSd3SUoYK1SI\rU)6;<\rAk\tRd}[V+:l\fYc13f]sh%,kZt\\\u000f\n~Ts_9\u0007bg";
      m[28] = "z~\u0006\r\n*twA\u0005\r19v\fD)\u001dZ\\z$7\bvRL7W2aO]:96#JM7[\u0014C|b\u0017(0uk_Q;3th_9Q\u0006\u007f)n&\u0015\u0004qco!\u0010#Vl\u001eV!\u0007NR\\\u0012P}cQq\t\u0002\f\\N}$!\nSBi\u000e6/]\u007f_5U\u0006S)\u001a\u0010-";
      m[29] = "4#d%\u007f@4#sysO.hsgsZ)\u0019\"3&\u001f";
      m[30] = "L\u0019'-8WL\u00190q4XVR0o4MQ#a;a\b\u0006\u001f?b&M}Nk7b";
      m[31] = "6J\u0005O\u0019@6J\u0012\u0013\u0015O,\u0001\u0012\r\u0015Z+pCRG\u0011";
      m[32] = "n)U3zu` \u0012;}n-!_z`uT-\f;p\"2$\r\tE-m\u001c/*f[A|\u001f'dV;>\b(\u007f\u007fj\u0004J.z)O\u000e,<Zt2u\u001dm\"Pj?+\u001fDvP5!-cHm.69~{Z}HfK-5\u0002=oK+Z=.\u0012ihk\u0001\u000e*fN7.I8+";
      m[33] = "a\r4\u0017{5a\r#Kw:{F#Uw/|7r\f/j";
      m[34] = "Z$L\u001e\u0016\u000bZ$[B\u001a\u0004@o[\\\u001a\u0011G\u001e\n\bCW";
      m[35] = long.class;
      n[35] = "java/lang/Long";
      m[36] = "\\\u000fi\n\r:R\u0006.\u0002\n!\u001f\u0007cC!\u0016F/\"\u000b/c~\u0007\u0002T\b\u0012^\u000e\u0016\u0001*m\u0007-#\f\u001d\u0004C]0\u0013Q;S\u0019/1-\u0010\u007f\f! &\u001as]2\r&\u001ai. \r\u0005\u0006B\u000b\u0013 %\u0002t\u001d._)\u001c`\b,&.b\u0003\r/1R\fE:\r\u000b\u00033\u0005?p*(0eS\u0002*%";
      m[37] = ",DZ\u000f\u000e\u0014%\\\u0019I5\u001c.I@RY.z\b\u001b\n\tysUFGQD}\t\u001d\f5C*\u000bRKI\u0007:^]5";
      m[38] = "`=@\u000e#\u001c7-\u0019\bD\u00198?~\u001f \u00053C\u001b\u0016\"\u0006' \u001cG|F^";
      m[39] = "J\f +=MOD\" R]\u0016HQ#.G,SU&5U\f4 \"4B\tW'sj\u0002p\u000er| B\fJb)/<";
      m[40] = "\f|Z!2hJsA`\\j\u001a/[);sz[d*\u001eWL^g\u0006f2oY^1\u0002~oo^\u0019\u0003`\\o}\u001a\"3ZI@\u0011\u0016_Mc\u001a\t$dYMN< qtcD!aup\u007f\u001cc!5J[\u001b\u0007$BNx\u001b\u0017\u0018t\\\u007fD52Erj|b\u0019^\u000b<L#1aGNsX0~\t:B!05V=!3 aVj\u001fi!oV\u0003K)1>Gr^aco6";
      m[41] = "E\u0003\u001a\u0015&\u000fKEJ\u0012\u001a\u001a\u0018F\u0013\u000ev(L\u0002HP\u001aO\u0015\\\u0001\r'AI\u0007Ji*\u001f\u0013H\u0017T$CH\u0003sYz\u0019\u0007^NW&BL:CPs\u0003IJM\u0016#\u0004u";
      m[42] = "t\u0019$\u00159U,\u0011qjeT1\t}\u0006W\u0000rV*V\u0000\tt\u0000fVp\u00072Paj";
      m[43] = "co=\u00139\u0013`m1\u0003T\u007f_/]95Ft412i\u0014e\u0017S,ktB0h\u00131\u0015&\u0017k\u001a%\u0015B\u00176\b\u001dvj\t\\U+tR\u001ae\u0003)IYifT\u001a@U0C\u0012\u0018WB8Q4\fVD\u0007=\"\u0010H[hn\u0012&C'\u0014k5\u0004kun]3\u0014FQ\u0010|Q\u0014]{\u001bLh3D :=\u00036A+j\fS4Ke.oTe\u0015%W";
      m[44] = "`\u000eJ/Hsn\u0004Zx'*n\u001cSsK\u0018:Z\b*\u001dOg\u0010\b,V2c\u001cB\u007f'";
      m[45] = "E6,r}QL.o4FYG;6/*k\u0013zmv|<\u001a'0:\"\u0001\u0014{kqF\u0006Cy$6:BS,+H";
      m[46] = "9>U\t\u001d+0q\u001b\u0015z,p#i\u0013$r5oHVCt3h@\t5\b&le\u001b(-\u0000MF'$*\u0004eF5K1.~E; pdqf\u0014Js5KN)#\"d2\u001e\u0004=\r\u0005LM/\u0006\u00105Un\u0015K\u0011\u00177E,\u0000\u000e?lX\u0001\u001c\u0004\u0004eoQ\u0002\u0007.j~\u000f\u001bp.^hk\u001cp?`[\t\u0010q$h$";
      m[47] = "IO\u001dEN]\u000f@\u0006\u0004 __\u001c\u0004A\u0018\u007f9y\u0002dYj>t9Sg\u00057J\u0019B\u0018e)OWSC\u0002J~=\u0005n@\u001aB;\u0003{J8n-v~fHI\tU\u0019`8o\u0014A@[\fo^eO\u0003-t\u0000Sf\u0004\u001aO\u001aQ\u0011e*L\u0017^Gk\u001dK\u0018up\u0006#K\bpG\u0004/I\u0000<OSC\u000f\u0003L\\_\u000bOf\u0007@\\\rI\u0005\u0000\u0011\u0002M0\fMM\u000b\u0002A\u0019\u0005\u001fZs";
      m[48] = "BU(*d4I\u0007w|^,CCur2\u001e\u0013\u000f.+^sG\u0001gk\"7WTh\u0015npGC)e`6\u0017D\u0015";
      m[49] = "]\u001d\u000b2u/\u0007W\f;\u0007;R\u001c\u0001v\u0007z_\u0001\u0012sd}\u000e_R\nm0RV\u001d{xx\u0000\u0007l";
      m[50] = "`0y9/U:1w9F\u000ef0w>*<2s(izk;u~%z\u001b53.\"F";
      m[51] = "\u007fgt\nF\"%-s\u00034)11zrOw@@r|}>VbnP\u0004\t|bObN\u0007bCoVP+,PQkN\tz#\"\ru)@zqu\u000f\u0017E@nV\u000b\u001dy`s@{4 -W\bK\u0005afir\u007f\u0003!FkMz4swvPz\u000eY^_nV\u0002,aK\u0002W>LG#2S%&p\"YV - \u0013\tT*cdp\u000e\u0005t#\u001d/Q\f<fwk\u000fPu\u001d";
      m[52] = "T|\u001f?\u0017\u0010_.@i-\bUjBgA:\u0005'\u00130-\u0001I)\u001bcT\u0001\u0002v\u001c\u0000\u001c\r\u0007q\u0018xH\u001d\u0003n\"";
      m[53] = "Hgi[uyH$-\\\u001esB&6XrA\u0016`k\u0003%\u0016D&8_w(\u001e'6_\u001e";
      m[54] = "e\u000bF\u0001x\u0015e]B\u0002\u0005J5OyTaX53\u001aOjD<]BB:KX";
      m[55] = "u*A\u0019\u0015?3%ZX{=cy@>\t<v%f-\u00047s3\u0001\n=fw(j1\u0005!s2sX@h7\u0017u\u0019?&\u0003m\u0005?\u0004\u0011\u00021C!1\u001a~/E\r\u001a\b?3y\u0002\u001a!\u007f\ff[\u001e#p8x\u0004>d \nY\u0007\u0019\u0002#:D\fB;\u0016\u0018b:Eb\u0003mkQ\u0004\u001f.\u000bF`A1q'D\u001c\u0005!$(:Y\u000bf0lV\u0001\u00033O";
      m[56] = "ko\u0006\bS\u0004x?FHo\u0000)\u007fY\\(\u0014c?Uh=&8\u000ek_TXGjHC\n\u001a<)\tH1*56TfR {igb-/W\u001fy\u007fW!T\rr\u0004\u0001_{j\tQ6\u000bhl\u0002R=\u0003lkt\u0003 \"b+FtV7\\+dA\u0004(HnwU\u001e\u0007e7EI/\u001e@\u0014\u00078_\\l/\u0005HQ\u001a<(9\u0003\u000f\u0003{*Z\u0004^];SVQ_Z`#E]\u0017\u001a\u0005";
      m[57] = "&rK\u0003.tqb\u0012\u0005IjurF\u00012}R}W\u00162\u0010#lM\u00050s$=\u0013EI+xjU\u0002*,)4\u0015{";
      m[58] = "Jb\u0006\fB\"T2\f\u00043z\u0004s(=btzb\u0012!U~H<\u001d\u001dRbf\u000e-\u0018\u007fet1H\u0010N%d\u0014-\u0001\u007fyP6\f\u0002zTG\u001a\rFRcU\rL\u0000\n`C\rE\"VZc\u000e6Ehc\u0017\"\u0015\"Yro\u0004\u0005$cFr:2\u0016PMS\u001a\u0013$ODF!\u000fB\fYb>1}\tv\u0016-\n\u0001MfC\"tGZ!Z!\b\u0003JtU_H\u001e\u000boS5\f@W&(5\u0005\u0010\u0002nY MBS\u001f";
      m[59] = "o;U{\u0004\u0005w(Ncu\u000bb=Rv\u001996~\r-Onn%Lq\u0013\u0017v!T|u\u0005s/RxK_r!R\u0011";
      m[60] = "\u0010+p8\u0005aPr|89pH(f7P|q&f'T\u001a\u0013,:*BpWrfc9";
      m[61] = "\"$\u001c \u007f:'l\u001e+\u0010%|{N5N\"|aJI*\"&nY5n2sa'";
      m[62] = "-\u0007W\u000f^)&U\bYd1,\u0011\nW\b\u0003zSV\rZT{\u0004TB\u001a(?\u0014\u0001Md>0\u0000[A\u0015+xR\n0";
      m[63] = "gw>:\u0001\ri}.mnTie'f\u0002f=#|?U1gd%\u007f\u0005\u0001i%*zn";
      m[64] = "\u0002a>\u0011\u0019\u0005\u0006mtBh\u001d\u000bmeN\u0004/Z/8\u0014XxV(lUT\bXn<Rh";
      m[65] = "umbQ\u007f,-e7.#-0};B\u0011ys\"l\u0015Fypc%K{/,b=.";
      m[66] = "6Eo\bxebUk\u0017BxjY0\b.J<\u001cmP~\u001dn\u0014!\b{%<\u0019i\u0015B!d\u001d \u0014(e:Aio";
      m[67] = "\n'\u0012wuN\u0004+\u0018q\u0013WOd\u001dWh\t>\u0015\u0015YZ@(7\tu#w\u00027(Giy\u001c\u0016\bswUR\u00056Niw\u0004vE(RW>/\u0016P(i;\u0015\ts,c\u00075\u0014e\\J^x0-l{\u001f3\u000eWX}_\u0013\fh]J\r\"\u0011u]p'\u000b8Kq|R4,'p@2\u0012D\u0017#\u000b\n4Hg-MZ3t,sT\u001d1\u0017+\"\n]HHt+B\u0018\"\f*w\u000bc";
      m[68] = "\u001fQb\u0016Yf\u001cSn\u00064>\u001c\f\u000e\u0010k\u001e\u001aU\u000b'h\u0001$\u00004 Z\u00046\u0014=\u0014h\u0014;521F\u0001\u000e.\t5w\u0000^&6\\X;*\u0003*3V8X\u000eh,k\u0007_.l'i;\u0003Q8+Z\b<\u0005o5\t#-\u0017-\u001f\rd)\u0002\u0017 P\u0017\u001d\u0014\f\u001fX2&2\u001d N\"\u001c\r!m\t*\b\b7\u0003Q'X\u0007S\u0007E5V\u0018\"\u0012\rg\u0007i";
      m[69] = "WBGxJO\u0011M\\9$MA\u0011\ra}Y,XZ^\u001a\u0011\u0016Rr\u007f@fV`[Gh\u0014\tME0HO2\u0007XGKVTPbbUF1L@cvF.z\u0003[iK\fGcc\u0018R\u0004|VmH\u00161O\u0005SET\u0013zGnyv\u0013WZ>kp]Pd\\^y2_`y\u007fI#\r_\u0001\u001eASOB}ZQ\u0006@<;M\u0016\u001fC@\u007f]C\u0010=\u0007aBV\u0014^\u00000\u001c\u0016m\u0004L?[\u0011\u0001\\Dj$";
      m[70] = "&\u0015\fWi\u00045EL\u0017U\u0000d\u0005o'\u0004\u000e\u001a\u0014U;3\u0004(JZ\u00074\u0018\u0006xj\u0002\u0019\u001f\u0014G\u000f\n(_\u0004bj\u001b\u0019\u00030@K\u0018\u001c.'lJ\\4\u00195{\u000b\u001al\u001a#{\u000280 \u0003xq_\u000e\u0019wTR8?\b\u000frB>\u0005<\u0012Lu\f673lT>)>&WHXj#\u0002Hvg:\fx\u0016V\u0017)\u00000V3\\5\u00036PP[d]v)Y\u00168T9XL^j\u0005H";
      m[71] = "C\\xEA\u001bC\u001f<B*\u0011I\u001d'FF#\u001d[z\u001d\u0014tH\u0010x\u0018I\rH['\u001f*";
      m[72] = "=CDM\u0000@{L_\fnB+\u0010EE\t[KdzF,\u007f}ayjT\u001a^f@]0V^P@u1HmPcv\u0010\u001bkv^}$w|\\\u0004e\u0016LhrPP\u0012YE\\ZMS]A@\u0002\u000f\u0013\u001d{d\u0005k\u0016j\u007fG\u0005{*\\m@ZY\u0000mCUb\u000e+v:\u0003RO\u0003Ivqm4WW9C\u0006X\u000f_l<\u0003WVW|VG\t\n\u001e\u0007";
      m[73] = "'d)&<3,6vp\u0006+&rt~j\u0019q2$#6Nwm,i}$33p \u0006";
      m[74] = "\"Y\u001d\u0010Yg)\u000bBFc\u007f#O@H\u000fMp\n\u0019\u0012c&-\u000bPT\tbsW\u0019/";
      m[75] = "@~a~a\u001d\u0006qz?\u000f\u001fV-zcH\u000b\u001cmvW]9G\\H`4G88k|j\u0005C{*wQ5JdwY2?\u0004;D]M0(MZ@7>+_Q;a@\u00048*nV\u0014\u0017>!m]\u001c\u00139W<@=\u001dyeK6(#yG~d77<Tj~\u0018\u001aefvO\u0001?F$\u00075\u0013Dsd{q\u0003\u0011|\u001a=fD\b\u007ffyv\u0011\u0007\u0001!gi\u0004\u0003b&67Dz8j9pC\u0016`bl\u000f";
      m[76] = "2TX~@L9\u0006\u0007(zT3B\u0005&\u0016fe\u0000Y|E1dW[3\u0004M G\u000e<z[/ST0\u000bNg\u0001\u0005A";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "RaytraceBypass";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Does magic to bypass NCP raytracing. \n%sPatched in newer NCP versions.";
   }

   static {
      String[] var34 = new String[]{
         "\u000eAh\u00d9\u00e4K\u00d9\u00ce\u001f1\u0087]\u00bbq\u0097s\u00acY\u0098\u0015.\u00f1\u00a2\u00e9_\u0015\u00ae\u00e7\u00ec\u00d8\u0006D\u00e4\u00e9\u00bf\u00b0\\\u00f7\u008a\u00c6\u0080\u00a4>\u00baU=\u00abN\u00f4\u0083\u00fa\u00bd\u001eco\u0087\u0004\u0082\u00e7\u0087\u00f7\u00dc\u00bfQM\u007f\u00db\u00c5\u008a5",
         "S\u000e\u000b\u00f8E\u0084\u00f7\u00b8\u00b3\u00a7\f\u00c3\u008cF"
      };
      e = var34;
      String[] var35 = new String[2];
      f = var35;
      long[] var36 = new long[]{
         7691797271813103929L,
         -6067433364011145240L,
         -6949715258838761181L,
         -3305892977578511186L,
         7388040476657370178L,
         3045751234856627198L,
         8101745923318876907L,
         8586162462038428905L,
         -5813435636392770732L,
         1174703817940233281L,
         788218872985086729L,
         -7286183183277227601L,
         7955435291540955566L,
         -812945184693275259L,
         -6260694817615534093L,
         483807691365849341L,
         -37348216056332571L,
         -562352020578159817L,
         4904304367402174018L,
         3779818866452557111L,
         -7519332663927887942L,
         -7023056856599320383L,
         -2826888708818566234L,
         3250199164066298487L,
         2123743152815332061L,
         -3944021080151212708L,
         4429624410679330053L,
         8689853795776915898L,
         8624891734474564640L,
         -6234898748460570547L,
         -4162342967091357899L,
         1250456527979651375L,
         8859426703468364345L,
         2670248057003194659L,
         4080993311885428012L,
         1272719354400200924L,
         3530667377495391152L,
         5396593423320615205L,
         -4528661779634657120L,
         2199102471624344498L,
         -4741761869018709171L,
         6533812631635575383L,
         -8607606837300730399L,
         -8472718770278487458L,
         -7977813285700364450L,
         -6787847255279860975L,
         -678376128246576063L,
         4156658862251219366L,
         5432545430750046330L,
         2294589112078165941L,
         1402533643844419607L,
         -1013992606695717931L,
         -4285737826551802365L,
         -6048213495904719053L,
         -3172214112790921421L,
         7481270412485259357L,
         2988375315422522781L,
         455028247947269996L,
         -43102883919755077L,
         -8488487541130948020L,
         -5053567333658190141L,
         -3546145472247633550L,
         9116165383078635351L,
         5540310274873601218L,
         -4658870598054071895L,
         6893929274325022829L,
         -7505933958655520962L,
         -7381480390978034003L,
         2008928894193143037L,
         -9150741564998951668L,
         5151177569383080016L,
         951630343339236586L,
         3485197053061215942L,
         -1456237931485718221L,
         8165341784509233293L,
         -920321912073517940L,
         1452247031733396580L,
         -6756666589664700739L,
         6860130930554881730L,
         -5243702403434663928L,
         -5322602017173654394L,
         3033042271850111316L,
         -4757461539269293059L,
         8169169842405503263L,
         3951063128570698652L,
         -6106870191705902186L,
         -1366224359002979658L
      };
      g = var36;
      Integer[] var37 = new Integer[87];
      h = var37;
      long[] var38 = new long[]{
         4293076669095412346L,
         1096343634147764298L,
         3982937790320959835L,
         4762427031786488759L,
         2503987569860588241L,
         3479504220228794597L,
         872177944986624862L
      };
      i = var38;
      Long[] var39 = new Long[7];
      j = var39;
      Object[] var40 = new Object[]{
         "|>\u0007t[\f|>\u0010(W\u0003fu\u00106W\u0016a\u0004Ai\u000f",
         "lT<\rpalT+Q|nv\u001f+O|{qnz\u0010$,a])PnW0\u0005x",
         "\u0013\u0002s}\n\r\u0018\rb2b\r\u0016\u0002q",
         float.class,
         "nG\u0002|Et`NEtBo-O\b5\u001aYniIDtKMNMrK)QWv|zWLjedmbgJVdG\\h\u001aO'\u001dyuq\u0019Y\u001c}rJXp[w[n[`cwntbyEnHqGUAlVXmT\u0019KLIg\u007fJWBeHBUwEd|V}HlzGVJ",
         int.class,
         boolean.class,
         ";p\u0012\u0018G.5yU\u0010@5xx\u0018Q\u001e\u0016\u0018OH/\u001d \u0013\u007f\u0005\u0002\u001dxd'T\u001eb;<eh;x.ePt2f1$rO;](/Xp\u0016G\f\feW\u0000t/n}\f\u0006\u001a)\u0012y\u000e$O\u0014\"AzAo*\u0019vX\u0005hs\fFd0v\u0011\u001fM\u00053g\n\u0019-\n\u0012_9;z[<J",
         "art{>\u0010j}e4_\u001eavan",
         "N\u0013<.M\u001bE\u001c-a*\u0019P\u0017-*\u0011",
         "+^mGKM Q|\b'N.S~G\u000b",
         "t1h9\u000fxt1\u007fe\u0003wnz\u007f{\u0003bi\u000b.#Q",
         double.class,
         ";udfg\u0012;us:k\u001d!>s$k\b&O!\u007f3B",
         "{??sID{?(/EKat(1E^f\u0005zj\u001d\u001f",
         "T\u001d]\f\u0011xZ\u0014\u001a\u0004\u0016c\u0017\u0015WE\u0013|~KB\u00142x\u000b\u0017A\u00121{]1\u001d\r\u0016qt\u0017>40C\u0001\u00148)@QN\u0019\"*\u0014T\u0001\b;W3{C19\":|t>\u0000X,fL\u000b=\u0007>~_N\u001a\u000b/M\u000f\u000e\u001e\u0017\u000fyA\u00112\f\tyc\t\u001d)+Y[L\u0002\u0018\u000b@k\u0010\u00122?",
         "{Q",
         void.class,
         "\u001a=v\u0001\u0015e\u001a=a]\u0019j\u0000vaC\u0019\u007f\u0007\u00071\u0016N9",
         "pnyc\"Apnn?.Nj%n!.[mT:yy",
         "1]Kz3p1]\\&?\u007f+\u0016\\8?j,g\u000efh!",
         ";D~Y=Q5M9Q:JxLt\u0010\u0019\u000b,g\u0018cdl\u0001n'R\u0010r8\u0014i]\u001by\u0019\u0015\u0012m,k\u0015\u0016>P\u001b\r.\u0014 S0YoL\u0014|\u0019z>B\u0012E\u0004\f\u001eO#E.X3td\\ct\u0014V\u0007R<de@\u001f\u0006\u0000}cB1w\u0011S\u001bT\u0014w\u001a\u0007<O\u0018X\"w\u0007i\u0006_\u0011",
         "O0",
         ":@",
         "*)GmQm*)P1]b0bP/]w7\u0013\u0000v\u000f6",
         "`\\*`\u0019\u0014`\\=<\u0015\u001bz\u0017=\"\u0015\u000e}fh}L",
         "(\u001ab?\u001c!(\u001auc\u0010.2Qu}\u0010;5 %(Dq",
         "|\u001aEbWlr\u0013\u0002jPw?\u0012O+d[Y,>|L6]3\u00199do@-\u00058kGK>\u001d<HkK\u0006*|\u000eD[K/vy`w\b,vZSd3SUoYK1SI\rU)6;<\rAk\tRd}[V+:l\fYc13f]sh%,kZt\\\u000f\n~Ts_9\u0007bg",
         "z~\u0006\r\n*twA\u0005\r19v\fD)\u001dZ\\z$7\bvRL7W2aO]:96#JM7[\u0014C|b\u0017(0uk_Q;3th_9Q\u0006\u007f)n&\u0015\u0004qco!\u0010#Vl\u001eV!\u0007NR\\\u0012P}cQq\t\u0002\f\\N}$!\nSBi\u000e6/]\u007f_5U\u0006S)\u001a\u0010-",
         "4#d%\u007f@4#sysO.hsgsZ)\u0019\"3&\u001f",
         "L\u0019'-8WL\u00190q4XVR0o4MQ#a;a\b\u0006\u001f?b&M}Nk7b",
         "6J\u0005O\u0019@6J\u0012\u0013\u0015O,\u0001\u0012\r\u0015Z+pCRG\u0011",
         "n)U3zu` \u0012;}n-!_z`uT-\f;p\"2$\r\tE-m\u001c/*f[A|\u001f'dV;>\b(\u007f\u007fj\u0004J.z)O\u000e,<Zt2u\u001dm\"Pj?+\u001fDvP5!-cHm.69~{Z}HfK-5\u0002=oK+Z=.\u0012ihk\u0001\u000e*fN7.I8+",
         "a\r4\u0017{5a\r#Kw:{F#Uw/|7r\f/j",
         "Z$L\u001e\u0016\u000bZ$[B\u001a\u0004@o[\\\u001a\u0011G\u001e\n\bCW",
         long.class,
         "\\\u000fi\n\r:R\u0006.\u0002\n!\u001f\u0007cC!\u0016F/\"\u000b/c~\u0007\u0002T\b\u0012^\u000e\u0016\u0001*m\u0007-#\f\u001d\u0004C]0\u0013Q;S\u0019/1-\u0010\u007f\f! &\u001as]2\r&\u001ai. \r\u0005\u0006B\u000b\u0013 %\u0002t\u001d._)\u001c`\b,&.b\u0003\r/1R\fE:\r\u000b\u00033\u0005?p*(0eS\u0002*%",
         ",DZ\u000f\u000e\u0014%\\\u0019I5\u001c.I@RY.z\b\u001b\n\tysUFGQD}\t\u001d\f5C*\u000bRKI\u0007:^]5",
         "`=@\u000e#\u001c7-\u0019\bD\u00198?~\u001f \u00053C\u001b\u0016\"\u0006' \u001cG|F^",
         "J\f +=MOD\" R]\u0016HQ#.G,SU&5U\f4 \"4B\tW'sj\u0002p\u000er| B\fJb)/<",
         "\f|Z!2hJsA`\\j\u001a/[);sz[d*\u001eWL^g\u0006f2oY^1\u0002~oo^\u0019\u0003`\\o}\u001a\"3ZI@\u0011\u0016_Mc\u001a\t$dYMN< qtcD!aup\u007f\u001cc!5J[\u001b\u0007$BNx\u001b\u0017\u0018t\\\u007fD52Erj|b\u0019^\u000b<L#1aGNsX0~\t:B!05V=!3 aVj\u001fi!oV\u0003K)1>Gr^aco6",
         "E\u0003\u001a\u0015&\u000fKEJ\u0012\u001a\u001a\u0018F\u0013\u000ev(L\u0002HP\u001aO\u0015\\\u0001\r'AI\u0007Ji*\u001f\u0013H\u0017T$CH\u0003sYz\u0019\u0007^NW&BL:CPs\u0003IJM\u0016#\u0004u",
         "t\u0019$\u00159U,\u0011qjeT1\t}\u0006W\u0000rV*V\u0000\tt\u0000fVp\u00072Paj",
         "co=\u00139\u0013`m1\u0003T\u007f_/]95Ft412i\u0014e\u0017S,ktB0h\u00131\u0015&\u0017k\u001a%\u0015B\u00176\b\u001dvj\t\\U+tR\u001ae\u0003)IYifT\u001a@U0C\u0012\u0018WB8Q4\fVD\u0007=\"\u0010H[hn\u0012&C'\u0014k5\u0004kun]3\u0014FQ\u0010|Q\u0014]{\u001bLh3D :=\u00036A+j\fS4Ke.oTe\u0015%W",
         "`\u000eJ/Hsn\u0004Zx'*n\u001cSsK\u0018:Z\b*\u001dOg\u0010\b,V2c\u001cB\u007f'",
         "E6,r}QL.o4FYG;6/*k\u0013zmv|<\u001a'0:\"\u0001\u0014{kqF\u0006Cy$6:BS,+H",
         "9>U\t\u001d+0q\u001b\u0015z,p#i\u0013$r5oHVCt3h@\t5\b&le\u001b(-\u0000MF'$*\u0004eF5K1.~E; pdqf\u0014Js5KN)#\"d2\u001e\u0004=\r\u0005LM/\u0006\u00105Un\u0015K\u0011\u00177E,\u0000\u000e?lX\u0001\u001c\u0004\u0004eoQ\u0002\u0007.j~\u000f\u001bp.^hk\u001cp?`[\t\u0010q$h$",
         "IO\u001dEN]\u000f@\u0006\u0004 __\u001c\u0004A\u0018\u007f9y\u0002dYj>t9Sg\u00057J\u0019B\u0018e)OWSC\u0002J~=\u0005n@\u001aB;\u0003{J8n-v~fHI\tU\u0019`8o\u0014A@[\fo^eO\u0003-t\u0000Sf\u0004\u001aO\u001aQ\u0011e*L\u0017^Gk\u001dK\u0018up\u0006#K\bpG\u0004/I\u0000<OSC\u000f\u0003L\\_\u000bOf\u0007@\\\rI\u0005\u0000\u0011\u0002M0\fMM\u000b\u0002A\u0019\u0005\u001fZs",
         "BU(*d4I\u0007w|^,CCur2\u001e\u0013\u000f.+^sG\u0001gk\"7WTh\u0015npGC)e`6\u0017D\u0015",
         "]\u001d\u000b2u/\u0007W\f;\u0007;R\u001c\u0001v\u0007z_\u0001\u0012sd}\u000e_R\nm0RV\u001d{xx\u0000\u0007l",
         "`0y9/U:1w9F\u000ef0w>*<2s(izk;u~%z\u001b53.\"F",
         "\u007fgt\nF\"%-s\u00034)11zrOw@@r|}>VbnP\u0004\t|bObN\u0007bCoVP+,PQkN\tz#\"\ru)@zqu\u000f\u0017E@nV\u000b\u001dy`s@{4 -W\bK\u0005afir\u007f\u0003!FkMz4swvPz\u000eY^_nV\u0002,aK\u0002W>LG#2S%&p\"YV - \u0013\tT*cdp\u000e\u0005t#\u001d/Q\f<fwk\u000fPu\u001d",
         "T|\u001f?\u0017\u0010_.@i-\bUjBgA:\u0005'\u00130-\u0001I)\u001bcT\u0001\u0002v\u001c\u0000\u001c\r\u0007q\u0018xH\u001d\u0003n\"",
         "Hgi[uyH$-\\\u001esB&6XrA\u0016`k\u0003%\u0016D&8_w(\u001e'6_\u001e",
         "e\u000bF\u0001x\u0015e]B\u0002\u0005J5OyTaX53\u001aOjD<]BB:KX",
         "u*A\u0019\u0015?3%ZX{=cy@>\t<v%f-\u00047s3\u0001\n=fw(j1\u0005!s2sX@h7\u0017u\u0019?&\u0003m\u0005?\u0004\u0011\u00021C!1\u001a~/E\r\u001a\b?3y\u0002\u001a!\u007f\ff[\u001e#p8x\u0004>d \nY\u0007\u0019\u0002#:D\fB;\u0016\u0018b:Eb\u0003mkQ\u0004\u001f.\u000bF`A1q'D\u001c\u0005!$(:Y\u000bf0lV\u0001\u00033O",
         "ko\u0006\bS\u0004x?FHo\u0000)\u007fY\\(\u0014c?Uh=&8\u000ek_TXGjHC\n\u001a<)\tH1*56TfR {igb-/W\u001fy\u007fW!T\rr\u0004\u0001_{j\tQ6\u000bhl\u0002R=\u0003lkt\u0003 \"b+FtV7\\+dA\u0004(HnwU\u001e\u0007e7EI/\u001e@\u0014\u00078_\\l/\u0005HQ\u001a<(9\u0003\u000f\u0003{*Z\u0004^];SVQ_Z`#E]\u0017\u001a\u0005",
         "&rK\u0003.tqb\u0012\u0005IjurF\u00012}R}W\u00162\u0010#lM\u00050s$=\u0013EI+xjU\u0002*,)4\u0015{",
         "Jb\u0006\fB\"T2\f\u00043z\u0004s(=btzb\u0012!U~H<\u001d\u001dRbf\u000e-\u0018\u007fet1H\u0010N%d\u0014-\u0001\u007fyP6\f\u0002zTG\u001a\rFRcU\rL\u0000\n`C\rE\"VZc\u000e6Ehc\u0017\"\u0015\"Yro\u0004\u0005$cFr:2\u0016PMS\u001a\u0013$ODF!\u000fB\fYb>1}\tv\u0016-\n\u0001MfC\"tGZ!Z!\b\u0003JtU_H\u001e\u000boS5\f@W&(5\u0005\u0010\u0002nY MBS\u001f",
         "o;U{\u0004\u0005w(Ncu\u000bb=Rv\u001996~\r-Onn%Lq\u0013\u0017v!T|u\u0005s/RxK_r!R\u0011",
         "\u0010+p8\u0005aPr|89pH(f7P|q&f'T\u001a\u0013,:*BpWrfc9",
         "\"$\u001c \u007f:'l\u001e+\u0010%|{N5N\"|aJI*\"&nY5n2sa'",
         "-\u0007W\u000f^)&U\bYd1,\u0011\nW\b\u0003zSV\rZT{\u0004TB\u001a(?\u0014\u0001Md>0\u0000[A\u0015+xR\n0",
         "gw>:\u0001\ri}.mnTie'f\u0002f=#|?U1gd%\u007f\u0005\u0001i%*zn",
         "\u0002a>\u0011\u0019\u0005\u0006mtBh\u001d\u000bmeN\u0004/Z/8\u0014XxV(lUT\bXn<Rh",
         "umbQ\u007f,-e7.#-0};B\u0011ys\"l\u0015Fypc%K{/,b=.",
         "6Eo\bxebUk\u0017BxjY0\b.J<\u001cmP~\u001dn\u0014!\b{%<\u0019i\u0015B!d\u001d \u0014(e:Aio",
         "\n'\u0012wuN\u0004+\u0018q\u0013WOd\u001dWh\t>\u0015\u0015YZ@(7\tu#w\u00027(Giy\u001c\u0016\bswUR\u00056Niw\u0004vE(RW>/\u0016P(i;\u0015\ts,c\u00075\u0014e\\J^x0-l{\u001f3\u000eWX}_\u0013\fh]J\r\"\u0011u]p'\u000b8Kq|R4,'p@2\u0012D\u0017#\u000b\n4Hg-MZ3t,sT\u001d1\u0017+\"\n]HHt+B\u0018\"\f*w\u000bc",
         "\u001fQb\u0016Yf\u001cSn\u00064>\u001c\f\u000e\u0010k\u001e\u001aU\u000b'h\u0001$\u00004 Z\u00046\u0014=\u0014h\u0014;521F\u0001\u000e.\t5w\u0000^&6\\X;*\u0003*3V8X\u000eh,k\u0007_.l'i;\u0003Q8+Z\b<\u0005o5\t#-\u0017-\u001f\rd)\u0002\u0017 P\u0017\u001d\u0014\f\u001fX2&2\u001d N\"\u001c\r!m\t*\b\b7\u0003Q'X\u0007S\u0007E5V\u0018\"\u0012\rg\u0007i",
         "WBGxJO\u0011M\\9$MA\u0011\ra}Y,XZ^\u001a\u0011\u0016Rr\u007f@fV`[Gh\u0014\tME0HO2\u0007XGKVTPbbUF1L@cvF.z\u0003[iK\fGcc\u0018R\u0004|VmH\u00161O\u0005SET\u0013zGnyv\u0013WZ>kp]Pd\\^y2_`y\u007fI#\r_\u0001\u001eASOB}ZQ\u0006@<;M\u0016\u001fC@\u007f]C\u0010=\u0007aBV\u0014^\u00000\u001c\u0016m\u0004L?[\u0011\u0001\\Dj$",
         "&\u0015\fWi\u00045EL\u0017U\u0000d\u0005o'\u0004\u000e\u001a\u0014U;3\u0004(JZ\u00074\u0018\u0006xj\u0002\u0019\u001f\u0014G\u000f\n(_\u0004bj\u001b\u0019\u00030@K\u0018\u001c.'lJ\\4\u00195{\u000b\u001al\u001a#{\u000280 \u0003xq_\u000e\u0019wTR8?\b\u000frB>\u0005<\u0012Lu\f673lT>)>&WHXj#\u0002Hvg:\fx\u0016V\u0017)\u00000V3\\5\u00036PP[d]v)Y\u00168T9XL^j\u0005H",
         "C\\xEA\u001bC\u001f<B*\u0011I\u001d'FF#\u001d[z\u001d\u0014tH\u0010x\u0018I\rH['\u001f*",
         "=CDM\u0000@{L_\fnB+\u0010EE\t[KdzF,\u007f}ayjT\u001a^f@]0V^P@u1HmPcv\u0010\u001bkv^}$w|\\\u0004e\u0016LhrPP\u0012YE\\ZMS]A@\u0002\u000f\u0013\u001d{d\u0005k\u0016j\u007fG\u0005{*\\m@ZY\u0000mCUb\u000e+v:\u0003RO\u0003Ivqm4WW9C\u0006X\u000f_l<\u0003WVW|VG\t\n\u001e\u0007",
         "'d)&<3,6vp\u0006+&rt~j\u0019q2$#6Nwm,i}$33p \u0006",
         "\"Y\u001d\u0010Yg)\u000bBFc\u007f#O@H\u000fMp\n\u0019\u0012c&-\u000bPT\tbsW\u0019/",
         "@~a~a\u001d\u0006qz?\u000f\u001fV-zcH\u000b\u001cmvW]9G\\H`4G88k|j\u0005C{*wQ5JdwY2?\u0004;D]M0(MZ@7>+_Q;a@\u00048*nV\u0014\u0017>!m]\u001c\u00139W<@=\u001dyeK6(#yG~d77<Tj~\u0018\u001aefvO\u0001?F$\u00075\u0013Dsd{q\u0003\u0011|\u001a=fD\b\u007ffyv\u0011\u0007\u0001!gi\u0004\u0003b&67Dz8j9pC\u0016`bl\u000f",
         "2TX~@L9\u0006\u0007(zT3B\u0005&\u0016fe\u0000Y|E1dW[3\u0004M G\u000e<z[/ST0\u000bNg\u0001\u0005A"
      };
      m = var40;
      String[] var41 = new String[77];
      var41[3] = "java/lang/Float";
      var41[5] = "java/lang/Integer";
      var41[6] = "java/lang/Boolean";
      var41[12] = "java/lang/Double";
      var41[17] = "java/lang/Void";
      var41[35] = "java/lang/Long";
      n = var41;
      Vec2f[] var10000 = new Vec2f[8];
      int var25 = -1082130432;
      int var26 = 1065353216;
      var10000[0] = new Vec2f(-1.0F, 1.0F);
      int var27 = 1065353216;
      var10000[1] = new Vec2f(0.0F, 1.0F);
      int var28 = 1065353216;
      int var29 = 1065353216;
      var10000[2] = new Vec2f(1.0F, 1.0F);
      int var30 = -1082130432;
      var10000[3] = new Vec2f(-1.0F, 0.0F);
      int var31 = 1065353216;
      var10000[4] = new Vec2f(1.0F, 0.0F);
      int var32 = -1082130432;
      var10000[5] = new Vec2f(-1.0F, 0.0F);
      var10000[6] = new Vec2f(0.0F, 0.0F);
      int var33 = 1065353216;
      var10000[7] = new Vec2f(1.0F, 0.0F);
      m$$7QeC32QyR21Wjr0ywzCyMdD6Zl3keVZU9HLVhSnoK9hFlvNHMcMG1gkTGvv3cX6AbpWuQprE11kuTNFIxz757fRvGkYIiaq02 = var10000;
   }

   public enum MioEnum0189 implements MioContract1193 {
      PACKET("Packet"),
      CLIENT("Client"),
      MOTION("Motion");

      private final String m$$kR1faCtG2hAUbk16eA320n1YVeOooncDereuuFlnZcMBh0VKKWW5XswDYlLN0W4T5JrJcJI6zhCxXIqZS8YTTsPfDVoioVN4b;

      MioEnum0189(String var3) {
         this.m$$kR1faCtG2hAUbk16eA320n1YVeOooncDereuuFlnZcMBh0VKKWW5XswDYlLN0W4T5JrJcJI6zhCxXIqZS8YTTsPfDVoioVN4b = var3;
      }

      @Override
      public String getName() {
         return this.m$$kR1faCtG2hAUbk16eA320n1YVeOooncDereuuFlnZcMBh0VKKWW5XswDYlLN0W4T5JrJcJI6zhCxXIqZS8YTTsPfDVoioVN4b;
      }

      // $VF: synthetic method
      private static RaytraceBypassModule.MioEnum0189[] m$$kSt4kNP9roJ9aJEmqibnpAYPjPhwS69J0kw4NHlZ3G9YkBi4VCr1g4k1fQxcbl7MKwte0jDVtY0etLHQarrHHYIZIVFQnLyWu() {
         return new RaytraceBypassModule.MioEnum0189[]{PACKET, CLIENT, MOTION};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private RaytraceBypassModule m$$FJ6ByIAGbgrFPPF3DMD4Aw726Osz4vukQdAECtNartiyi3EcD8WqeYsWwgnhKO7Vm3AVyX6WxhYeRBwaZNtytY0bF6NOeRb8N;

      public VisibilityRule01(RaytraceBypassModule var1) {
         this.m$$FJ6ByIAGbgrFPPF3DMD4Aw726Osz4vukQdAECtNartiyi3EcD8WqeYsWwgnhKO7Vm3AVyX6WxhYeRBwaZNtytY0bF6NOeRb8N = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$FJ6ByIAGbgrFPPF3DMD4Aw726Osz4vukQdAECtNartiyi3EcD8WqeYsWwgnhKO7Vm3AVyX6WxhYeRBwaZNtytY0bF6NOeRb8N.m$$vjVcUejqSiJLlxO60NqYdvxBsMNlsJ9j1HgdhFUFg03OVbbjpxvqFRAb3pb9GdK1PPhWFXTkJjXOlOHqzq85fz8lHMPu33x7P;
         return var2.getValue() == RaytraceBypassModule.MioEnum0189.MOTION;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
