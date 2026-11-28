package local.flower.offline.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(
   targets = {"net.minecraft.class_1041"},
   remap = false
)
public abstract class WindowTitleMixin {
   @ModifyVariable(
      method = {"method_24286(Ljava/lang/String;)V"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      remap = false
   )
   private String easyEnd$title(String var1) {
      return "Cracked by https://t.me/EasyEndProject";
   }
}
