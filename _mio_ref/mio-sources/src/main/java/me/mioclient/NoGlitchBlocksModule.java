package me.mioclient;

import net.minecraft.block.Block;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class NoGlitchBlocksModule extends Module {
   private MioType0042 m$$gQwA9iWQaC07VuXbWxcv2cM7zJgOgTEaoXj2hsYzPqPh1ehxaRZnRfaGMxswApebl3KulaQZlBgnO3ujSg5WfjFpfAvE8VoR9;
   public MioType0042 m$$UeWQ9GXvldv8OfyFtq4V45nwbRGMBobP6trP3nJ5KQJohHzRWoeGhkzhtWS0tQB232MVKS2rrgRtA6dn3qdPFlU87nxbCk2oX;

   public NoGlitchBlocksModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.RED))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.PLAYER
      );
      NoGlitchBlocksModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0469 var1) {
      MioType0469 var6 = var1;
      Hand var2 = var6.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
      Hand var8 = var2;
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var9 = ((LivingEntity)var7).getStackInHand(var8);
      Item var3 = var9.getItem();
      MioType0042 var10 = this.m$$gQwA9iWQaC07VuXbWxcv2cM7zJgOgTEaoXj2hsYzPqPh1ehxaRZnRfaGMxswApebl3KulaQZlBgnO3ujSg5WfjFpfAvE8VoR9;
      Boolean var11 = (Boolean)var10.getValue();
      if (var11 && var3 instanceof BlockItem var4) {
         MioType0469 var12 = var1;
         BlockHitResult var13 = var12.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
         BlockPos var5 = var13.getBlockPos();
         MioType0469 var14 = var1;
         BlockHitResult var15 = var14.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
         Direction var17 = var15.getSide();
         BlockPos var16 = var5;
         BlockPos var10000 = var16.offset(var17);
         BlockItem var18 = var4;
         Block var10001 = var18.getBlock();
         boolean var21 = false;
         Block var20 = var10001;
         BlockPos var19 = var10000;
         if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20, var21)) {
            MioType0469 var22 = var1;
            Hand var30 = var22.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
            MioType0469 var23 = var1;
            BlockHitResult var25 = var23.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
            Hand var24 = var30;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
            ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType0469 var26 = var1;
            Hand var28 = var26.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
            ClientPlayerEntity var27 = var31;
            var27.swingHand(var28);
            MioType0469 var29 = var1;
            var29.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1706 var1) {
      MioType0042 var2 = this.m$$UeWQ9GXvldv8OfyFtq4V45nwbRGMBobP6trP3nJ5KQJohHzRWoeGhkzhtWS0tQB232MVKS2rrgRtA6dn3qdPFlU87nxbCk2oX;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType1706 var4 = var1;
         var4.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoGlitchBlocks";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes sure there are no ghost blocks as you interact with them. \n\u0001Not recommended on 2b2t/Grim servers.";
   }
}
