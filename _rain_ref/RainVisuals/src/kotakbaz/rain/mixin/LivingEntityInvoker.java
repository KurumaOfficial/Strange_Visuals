package kotakbaz.rain.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface LivingEntityInvoker {
    public @Invoker("playHurtSound") void rain$playHurtSound(DamageSource damagesource);

    public @Invoker("tryUseDeathProtector") boolean rain$tryUseDeathProtector(
            DamageSource damagesource);
}
