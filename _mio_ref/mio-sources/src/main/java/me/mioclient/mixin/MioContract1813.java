package me.mioclient.mixin;

import me.mioclient.MioClient;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityRenderer.class)
public interface MioContract1813 {
   @Inject(method = "getRenderDistance()I", at = @At("HEAD"), cancellable = true)
   private void m$$Dn9M0JYOq3k6wN6twaASj1459JDW56rUqkAnjdWwdTnm4Uz1LDJ0rr8ABxgDyWnAZCwvJ2oz9HPxLKPhXRVsrk2lkbdrYA2jJ(CallbackInfoReturnable var1) {
      if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ
         )
       {
         var1.setReturnValue(1024);
      }
   }
}
