package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.HitColor;
import dev.kuruma.hooks.HitColorRenderState;
import dev.kuruma.hooks.SelfNameTag;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
abstract class LivingEntityRenderStateMixin implements HitColorRenderState, SelfNameTag.State,
    dev.kuruma.hooks.TargetRingsRenderState {

    @Unique private HitColor.Flash kuruma$flash;
    @Unique private SelfNameTag kuruma$selfNameTag;
    @Unique private boolean kuruma$ringMask;

    @Override
    public HitColor.Flash kuruma$hitColor() {
        return kuruma$flash;
    }

    @Override
    public void kuruma$hitColor(HitColor.Flash flash) {
        kuruma$flash = flash;
    }

    @Override
    public SelfNameTag kuruma$selfNameTag() {
        return kuruma$selfNameTag;
    }

    @Override
    public void kuruma$selfNameTag(SelfNameTag tag) {
        kuruma$selfNameTag = tag;
    }

    @Override
    public boolean kuruma$ringMask() {
        return kuruma$ringMask;
    }

    @Override
    public void kuruma$ringMask(boolean marked) {
        kuruma$ringMask = marked;
    }
}
