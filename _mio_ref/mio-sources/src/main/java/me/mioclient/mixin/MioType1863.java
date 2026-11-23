package me.mioclient.mixin;

import baritone.api.pathing.goals.GoalBlock;
import me.mioclient.FreecamModule;
import me.mioclient.MioContract1416;
import me.mioclient.MioType1312;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Pseudo
@Mixin(targets = "baritone/command/defaults/ComeCommand", remap = false)
public class MioType1863 {
   private static FreecamModule m$$O8lJ8zptBOFdExRTrc3A3rftGA44cmTfXhTVcqT4DTun4CF19rMRkh3pe60gxX389aelEDfP1crGPdRPxDszIAqRmSo1VWT3k;
   private static int protectionSeed;

   @ModifyArgs(
      method = "execute",
      at = @At(value = "INVOKE", target = "Lbaritone/api/process/ICustomGoalProcess;setGoalAndPath(Lbaritone/api/pathing/goals/Goal;)V"),
      remap = false
   )
   private void m$$XPRivK6H7VQNMxhounV0mwfi2YrdAODJPvpMYryphBGqQlcSVL5cwpjdpBrk7uB8flB1ao4RcNeTdn6frXdKXLUDqTks3ms0s(Args var1) {
      if (((FreecamModule)NativeBridge.module(FreecamModule.class)).isToggled()) {
         BlockPos var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
            .gameRenderer
            .getCamera()
            .getBlockPos();
         if (MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var2, 1388425473 ^ protectionSeed)
            && MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(
               var2.down(), ((int)(105963L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 44509L) & 65535
            )
            && !MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(
               var2.down(1182289189 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1),
               ((990652623 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (990652623 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
                  ^ protectionSeed << 8
            )) {
            var1.set(0, new GoalBlock(var2.down()));
         } else {
            var1.set(0, new GoalBlock(var2));
         }
      }
   }
}
