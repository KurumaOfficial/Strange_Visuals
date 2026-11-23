package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.player.NameProtectModule;

import net.minecraft.text.TextVisitFactory;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextVisitFactory.class)
public class MixinTextVisitFactory {
    @ModifyVariable(method = "visitFormatted", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private static String rain$protectName(String s) {
        return NameProtectModule.INSTANCE.protectString(s);
    }
}
