package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.MioType1537;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TextFieldWidget.class)
public class MioType1900 {
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "renderWidget",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/TextFieldWidget;drawsBackground()Z", ordinal = 0)
   )
   public boolean m$$XPRivK6H7VQNMxhounV0mwfi2YrdAODJPvpMYryphBGqQlcSVL5cwpjdpBrk7uB8flB1ao4RcNeTdn6frXdKXLUDqTks3ms0s(boolean var1) {
      TextFieldWidget var2 = (TextFieldWidget)(java.lang.Object)(this);
      return var2 == MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 ? false : var1;
   }
}
