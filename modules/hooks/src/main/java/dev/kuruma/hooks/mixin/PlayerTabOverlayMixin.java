package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

/**
 * Highlights friends in the player list (TabList): each slot's background is filled (the third
 * {@code fill} of the render), then the slot's entry is taken from the list (the first
 * {@code List.get}); for a friend the friend colour is laid over that slot.
 */
@Mixin(PlayerTabOverlay.class)
abstract class PlayerTabOverlayMixin {

    @Unique
    private final int[] kuruma$slot = new int[4];

    @WrapOperation(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V", ordinal = 2))
    private void kuruma$slotBackground(GuiGraphics graphics, int x1, int y1, int x2, int y2, int color, Operation<Void> original) {
        original.call(graphics, x1, y1, x2, y2, color);
        kuruma$slot[0] = x1;
        kuruma$slot[1] = y1;
        kuruma$slot[2] = x2;
        kuruma$slot[3] = y2;
    }

    @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Ljava/util/List;get(I)Ljava/lang/Object;", ordinal = 0))
    private Object kuruma$friend(Object entry, @com.llamalad7.mixinextras.sugar.Local(argsOnly = true) GuiGraphics graphics) {
        if (entry instanceof PlayerInfo info) {
            int color = RuntimeBridge.tabFriendBackground(info.getProfile().name());
            if (color != 0) {
                graphics.fill(kuruma$slot[0], kuruma$slot[1], kuruma$slot[2], kuruma$slot[3], color);
            }
        }
        return entry;
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$unfold(net.minecraft.client.gui.GuiGraphics graphics, int width, net.minecraft.world.scores.Scoreboard scoreboard,
                               net.minecraft.world.scores.Objective objective, org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        graphics.pose().pushMatrix();
        dev.kuruma.hooks.RuntimeBridge.transformTab(graphics.pose(), width);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void kuruma$unfolded(net.minecraft.client.gui.GuiGraphics graphics, int width, net.minecraft.world.scores.Scoreboard scoreboard,
                                 net.minecraft.world.scores.Objective objective, org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        graphics.pose().popMatrix();
    }
}
