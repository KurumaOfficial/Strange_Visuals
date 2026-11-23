package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.hud.SaturationModule;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class MixinInGameHudSaturation {
    @Unique private static final Identifier RAIN_FOOD_HALF_HUNGER;
    @Unique private boolean rain$saturationRowRendered;
    @Unique private static final Identifier RAIN_FOOD_FULL;
    @Unique private static final Identifier RAIN_FOOD_EMPTY;
    @Unique private static final Identifier RAIN_FOOD_EMPTY_HUNGER;
    @Unique private static final Identifier RAIN_FOOD_HALF;
    @Unique private static final Identifier RAIN_FOOD_FULL_HUNGER;

    @Inject(method = "renderStatusBars", at = @At("HEAD"))
    private void rain$resetSaturationRowState(DrawContext drawcontext, CallbackInfo callbackinfo) {
        this.rain$saturationRowRendered = false;
    }

    @Inject(method = "renderFood", at = @At("TAIL"))
    private void rain$renderSaturation(
            DrawContext drawcontext,
            PlayerEntity playerentity,
            int i,
            int j,
            CallbackInfo callbackinfo) {
        if (SaturationModule.INSTANCE.isEnabled()) {
            int k =
                    Math.max(
                            0,
                            Math.min(
                                    20,
                                    Math.round(
                                            playerentity.getHungerManager().getSaturationLevel())));
            boolean flag = playerentity.hasStatusEffect(StatusEffects.HUNGER);
            Identifier identifier = flag ? RAIN_FOOD_EMPTY_HUNGER : RAIN_FOOD_EMPTY;
            Identifier identifier1 = flag ? RAIN_FOOD_HALF_HUNGER : RAIN_FOOD_HALF;
            Identifier identifier2 = flag ? RAIN_FOOD_FULL_HUNGER : RAIN_FOOD_FULL;
            boolean flag1 = SaturationModule.INSTANCE.shouldRenderEmptySlots();
            int l = i - 10;

            for (int i1 = 0; i1 < 10; i1++) {
                int j1 = j - i1 * 8 - 9;
                int k1 = i1 * 2 + 1;
                boolean flag2 = k1 < k;
                boolean flag3 = k1 == k;
                if (flag1 || flag2 || flag3) {
                    drawcontext.drawGuiTexture(
                            RenderPipelines.GUI_TEXTURED, identifier, j1, l, 9, 9);
                }

                if (flag2) {
                    drawcontext.drawGuiTexture(
                            RenderPipelines.GUI_TEXTURED, identifier2, j1, l, 9, 9);
                } else if (flag3) {
                    drawcontext.drawGuiTexture(
                            RenderPipelines.GUI_TEXTURED, identifier1, j1, l, 9, 9);
                }
            }

            this.rain$saturationRowRendered = flag1 || k > 0;
        }
    }

    @ModifyArg(
            method = "renderStatusBars",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/hud/InGameHud;renderAirBubbles(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/entity/player/PlayerEntity;III)V"),
            index = 3)
    private int rain$moveAirBubblesAboveSaturation(int i) {
        return this.rain$saturationRowRendered ? i - 10 : i;
    }

    static {
        RAIN_FOOD_EMPTY = Identifier.ofVanilla("hud/food_empty");
        RAIN_FOOD_HALF = Identifier.ofVanilla("hud/food_half");
        RAIN_FOOD_FULL = Identifier.ofVanilla("hud/food_full");
        RAIN_FOOD_EMPTY_HUNGER = Identifier.ofVanilla("hud/food_empty_hunger");
        RAIN_FOOD_HALF_HUNGER = Identifier.ofVanilla("hud/food_half_hunger");
        RAIN_FOOD_FULL_HUNGER = Identifier.ofVanilla("hud/food_full_hunger");
    }
}
