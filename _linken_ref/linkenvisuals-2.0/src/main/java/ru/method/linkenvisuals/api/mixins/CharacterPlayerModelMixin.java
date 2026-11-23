package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.cosmetics.character.RudyCharacter;

@Mixin(PlayerEntityModel.class)
public class CharacterPlayerModelMixin implements ru.method.linkenvisuals.api.accessors.ICharacterModel {
    @Unique private boolean linkenvisuals$rudy;

    public boolean linkenvisuals$isRudyModel() { return linkenvisuals$rudy; }

    @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V", at = @At("TAIL"))
    private void linkenvisuals$characterPose(PlayerEntityRenderState state, CallbackInfo ci) {
        linkenvisuals$rudy = RudyCharacter.active(state);
        if (linkenvisuals$rudy) RudyCharacter.pose((PlayerEntityModel) (Object) this, state);
    }

    @Inject(method = "setArmAngle", at = @At("TAIL"))
    private void linkenvisuals$wingGrip(Arm arm, MatrixStack matrices, CallbackInfo ci) {
        if (linkenvisuals$rudy) {
            // Vanilla grip is 10px below the shoulder; Rudy's wing is only about 6px long.
            matrices.translate(arm == Arm.RIGHT ? .0625f : -.0625f, -.25f, -.10f);
        }
    }
}
