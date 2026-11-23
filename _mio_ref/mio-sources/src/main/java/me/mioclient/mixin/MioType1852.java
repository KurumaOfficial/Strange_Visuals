package me.mioclient.mixin;

import me.mioclient.AntiQuitModule;
import me.mioclient.IllegalDisconnectModule;
import me.mioclient.MioType0376;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class MioType1852 extends Screen {
   private static AntiQuitModule m$$2qD9lqBNP1JviDDJMAyODbyLIam8jQIFh7DBHJNdv7dWA9FrwAy0x6r1PnS3GqigUobUb600AZ4vPjKVOgJqMp2BDVNKMFc8K;
   private static IllegalDisconnectModule m$$8IKh2dKpdcBFGkOaSZV8P1W5ymtBmAiulCg60jF6jB4Ob3nAfEKDCrCos0hv3iWwaw1xjJBfUnPn5ktss3Ha0OJvHKhpobjuT;
   @Unique
   private static boolean m$$V6KUHTxvM4aWJYs4DAUyxJnZyqxSIuv5hQ7lluJbWuaQ4EgCnwqAhsb5N5x3zuNpEdWYEYmALBVX62f5WtPTRxoKAL2av06Kx;
   private static int protectionSeed;

   protected MioType1852(Text var1) {
      super(var1);
   }

   @Inject(method = "method_72129()V", at = @At("HEAD"), cancellable = true)
   private void m$$XPRivK6H7VQNMxhounV0mwfi2YrdAODJPvpMYryphBGqQlcSVL5cwpjdpBrk7uB8flB1ao4RcNeTdn6frXdKXLUDqTks3ms0s(CallbackInfo var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (((AntiQuitModule)NativeBridge.module(AntiQuitModule.class)).isToggled()
         && (Boolean)((AntiQuitModule)NativeBridge.module(AntiQuitModule.class))
            .m$$FZ0P1PVNZIjBvNqnqivjhk5OkZ3UrGijejOmKGDGBabjDjJGyvyM8gCMbjbBgZzCwMnlUF6ff6ez2MnX3REw5ENXfgpFMTCMc
            .getValue()
         && !m$$V6KUHTxvM4aWJYs4DAUyxJnZyqxSIuv5hQ7lluJbWuaQ4EgCnwqAhsb5N5x3zuNpEdWYEYmALBVX62f5WtPTRxoKAL2av06Kx) {
         var2.setScreen(new MioType0376(() -> {
            m$$V6KUHTxvM4aWJYs4DAUyxJnZyqxSIuv5hQ7lluJbWuaQ4EgCnwqAhsb5N5x3zuNpEdWYEYmALBVX62f5WtPTRxoKAL2av06Kx = true;
            var2.getAbuseReportContext().tryShowDraftScreen(var2, this, () -> this.client.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT), true);
         }));
         var1.cancel();
      } else {
         if (((IllegalDisconnectModule)NativeBridge.module(IllegalDisconnectModule.class)).isToggled() && var2.player != null && !var2.isInSingleplayer()) {
            ((IllegalDisconnectModule)NativeBridge.module(IllegalDisconnectModule.class))
               .m$$HCgPUZBFI095QwCUgBZu709SEhq9GekdL5qJ3zfMexbvHMNbpY8Ysdgl8JpnLMmZiiBz4lyvGu94e3A2G0Ss3NBLfqcCTO0Cr(
                  (53309 ^ protectionSeed >>> 16 & 65535) << 16 | 6527 - (protectionSeed & 65535) & 65535
               );
            var1.cancel();
         }
      }
   }
}
