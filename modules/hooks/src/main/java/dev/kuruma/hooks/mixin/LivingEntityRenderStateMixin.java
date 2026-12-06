package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.HitColor;
import dev.kuruma.hooks.BodyGlowRenderState;
import dev.kuruma.hooks.CharacterRenderState;
import dev.kuruma.hooks.HitColorRenderState;
import dev.kuruma.hooks.SelfNameTag;
import dev.kuruma.hooks.TargetRingsRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
abstract class LivingEntityRenderStateMixin implements HitColorRenderState, SelfNameTag.State, BodyGlowRenderState, TargetRingsRenderState,
    CharacterRenderState {

    @Unique private HitColor.Flash kuruma$flash;
    @Unique private SelfNameTag kuruma$selfNameTag;
    @Unique private boolean kuruma$bodyGlow;
    @Unique private boolean kuruma$ringMask;
    @Unique private float kuruma$hurtProgress = -1.0f;
    @Unique private boolean kuruma$character;

    @Override
    public boolean kuruma$character() {
        return kuruma$character;
    }

    @Override
    public void kuruma$character(boolean character) {
        kuruma$character = character;
    }

    @Override
    public boolean kuruma$ringMask() {
        return kuruma$ringMask;
    }

    @Override
    public void kuruma$ringMask(boolean marked) {
        kuruma$ringMask = marked;
    }

    @Override
    public boolean kuruma$bodyGlow() {
        return kuruma$bodyGlow;
    }

    @Override
    public void kuruma$bodyGlow(boolean glow) {
        kuruma$bodyGlow = glow;
    }

    @Override
    public float kuruma$hurtProgress() {
        return kuruma$hurtProgress;
    }

    @Override
    public void kuruma$hurtProgress(float progress) {
        kuruma$hurtProgress = progress;
    }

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
}
