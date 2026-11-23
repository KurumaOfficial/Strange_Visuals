package me.mioclient;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class MioType1122 extends MioType0246 {
   public MioType1122(ChestStealerModule var1) {
      super(var1);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0469 var1) {
      ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      MioType0469 var3 = var1;
      Hand var5 = var3.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
      ClientPlayerEntity var4 = var10000;
      ItemStack var18 = ((LivingEntity)var4).getStackInHand(var5);
      TagKey var7 = ItemTags.SHULKER_BOXES;
      ItemStack var6 = var18;
      if (var6.isIn(var7)) {
         ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         MioType0469 var8 = var1;
         BlockHitResult var9 = var8.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
         BlockPos var11 = var9.getBlockPos();
         ClientWorld var10 = var19;
         BlockState var2 = ((World)var10).getBlockState(var11);
         BlockState var12 = var2;
         Block var13 = ((AbstractBlockState)var12).getBlock();
         if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13)) {
            ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!var14.isSneaking()) {
               return;
            }
         }

         MioType0530 var20 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
         Runnable var10001 = () -> {
            MioType0469 var6x = var1;
            BlockHitResult var1x = var6x.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
            BlockHitResult var7x = var1x;
            BlockPos var10000x = var7x.getBlockPos();
            BlockHitResult var8x = var1x;
            Direction var10x = var8x.getSide();
            BlockPos var9x = var10000x;
            BlockPos var2x = var9x.offset(var10x);
            Direction var12x = Direction.UP;
            BlockPos var11x = var2x;
            List var13x = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11x, var12x);
            Direction var3x = (Direction)var13x.getFirst();
            BlockPos var14x = var2x;
            Vec3d var27 = var14x.toCenterPos();
            double var17x = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            Direction var16x = var3x;
            Vec3d var15x = var27;
            Vec3d var4x = var15x.offset(var16x, var17x);
            BlockHitResult var5x = new BlockHitResult(var4x, var3x, var2x, false);
            MioType0469 var19x = var1;
            Hand var28 = var19x.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
            BlockHitResult var21 = var5x;
            Hand var20x = var28;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20x, var21);
            MioType0626 var29 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            int var23 = 738368793;
            BlockPos var22 = var2x;
            float[] var10001x = MioType0626.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var22, var23);
            short var26 = 1000;
            float[] var25 = var10001x;
            MioType0626 var24 = var29;
            var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26);
         };
         byte var17 = 2;
         Runnable var16 = var10001;
         MioType0530 var15 = var20;
         var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
