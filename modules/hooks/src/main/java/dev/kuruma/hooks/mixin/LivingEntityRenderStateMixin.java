package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.HitColor;
import dev.kuruma.hooks.HitColorRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
abstract class LivingEntityRenderStateMixin implements HitColorRenderState {

    @Unique private HitColor.Flash kuruma$flash;

    @Override
    public HitColor.Flash kuruma$hitColor() {
        return kuruma$flash;
    }

    @Override
    public void kuruma$hitColor(HitColor.Flash flash) {
        kuruma$flash = flash;
    }
}
