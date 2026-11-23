package me.mioclient.mixin;

import me.mioclient.FakeVanillaModule;
import me.mioclient.MioClient;
import me.mioclient.PanicComponent;
import me.mioclient.UIModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.widget.CheckboxWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.CheckboxWidget.Builder;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiplayerScreen.class)
public class MioType1859 extends Screen {
   private static FakeVanillaModule m$$YBflygeUfkyVKqTjP0ETTIMHcRSbgCdZVdahVAngzg4a5Gs5Ho5NCwg8abG1lgVlz2aVGJ47a4T2WvYjUKg54QRY9prrZLKdl;
   private static UIModule m$$NvSyoqPlOlh8ZXSxTVwxxZzT2ke4oxQ8htiGH6xQ3dHnwLncYjdin8fMfOsP9SzypEehUfdP7imnLYFPmy7TF7mka7Mt47oFY;
   private static int protectionSeed;

   protected MioType1859(Text var1) {
      super(var1);
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void m$$ss7s6SFl8lHu1FriRdsdoCPiA73UdI86VQbi265snFGby7JGp6tTJfTeehckXlAxGROQrQQ8t5Fo8Jlv6Rp84QgVsPL1j8kYB(CallbackInfo var1) {
      if (!PanicComponent.m$$OyX2E5PYYoSaRHDncmi6mVgv0l9ulBum2YkJ5DjJ8aGvVpoSJP3hnmktlQjahWJ52VlOuyeLaGrhk7qaNiyM12S8uOS8KteAx) {
         Builder var2 = CheckboxWidget.builder(Text.of("Vanilla"), this.textRenderer)
            .pos(
               ((int)(42757L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 21036L) & 65535,
               ((365061509 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (365061509 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
                  ^ protectionSeed >>> 16
            )
            .checked(((FakeVanillaModule)NativeBridge.module(FakeVanillaModule.class)).isToggled())
            .callback(
               (var0, var1x) -> ((FakeVanillaModule)NativeBridge.module(FakeVanillaModule.class))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1x)
            );
         this.addDrawableChild(var2.build());
      }
   }

   @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(KeyInput var1, CallbackInfoReturnable var2) {
      if (!(this.getFocused() instanceof TextFieldWidget)) {
         if (var1.key()
            == ((UIModule)NativeBridge.module(UIModule.class))
               .getKeybind()
               .m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(-116991107 ^ protectionSeed)) {
            var2.setReturnValue(false);
            var2.cancel();
            ((UIModule)NativeBridge.module(UIModule.class)).enable();
            MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(
                  900814001 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1
               )
               .m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(
                  (~(290816760 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)
               );
         }
      }
   }
}
