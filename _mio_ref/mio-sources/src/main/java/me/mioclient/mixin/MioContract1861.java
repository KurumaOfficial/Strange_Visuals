package me.mioclient.mixin;

import me.mioclient.MioClient;
import me.mioclient.NoRenderModule;
import net.minecraft.client.font.GlyphMetrics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlyphMetrics.class)
public interface MioContract1861 {
   @Inject(method = "getShadowOffset()F", at = @At("HEAD"), cancellable = true)
   default void m$$6VfeBbPaLGnbefBt6Vgypq3xtB1fP6HzBmuEYMa8eHAqJj71BLlgB43EMvFqXBua6GlX2TOwuMCBZGvwnaw4QXNynlQ9T8lwv(CallbackInfoReturnable var1) {
      NoRenderModule var2 = (NoRenderModule)MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf
         .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(NoRenderModule.class);
      if (var2.isToggled() && (Boolean)var2.m$$1AeWhgJPZi9oBUYWMgXWpf41cPtjulQ1QRUUrhPuxUCd51UWBPNZ41ggn8by6ORVhjJHJsHHg4ctre7MMJ5lxa06KvpcyctTq.getValue()) {
         var1.setReturnValue(0.6F);
      } else {
         var1.setReturnValue(1.0F);
      }
   }
}
