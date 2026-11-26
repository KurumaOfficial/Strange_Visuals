package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.gui.CosmeticDoll;
import dev.kuruma.render.ItemDecorations;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets the item overlay size items about their centre and draw their durability bar, count and
 * cooldown in place of vanilla's, in every screen.
 */
@Mixin(GuiGraphics.class)
abstract class GuiGraphicsMixin implements ItemDecorations {

    @Unique
    private int kuruma$scaled;

    @Unique
    private boolean kuruma$hideItemBar;

    @Shadow
    public abstract Matrix3x2fStack pose();

    @Shadow
    public abstract void renderItemDecorations(Font font, ItemStack stack, int x, int y);

    @Override
    public void kuruma$renderDecorationsWithoutBar(Font font, ItemStack stack, int x, int y) {
        boolean previous = kuruma$hideItemBar;
        kuruma$hideItemBar = true;
        try {
            renderItemDecorations(font, stack, x, y);
        } finally {
            kuruma$hideItemBar = previous;
        }
    }

    @Inject(method = "submitEntityRenderState", at = @At("HEAD"))
    private void kuruma$orientDoll(EntityRenderState state, float scale, Vector3f offset, Quaternionf orientation,
                                 Quaternionf camera, int x, int y, int right, int bottom, CallbackInfo callback) {
        CosmeticDoll.orient(state);
    }

    @Inject(method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;"
        + "Lnet/minecraft/world/item/ItemStack;III)V", at = @At("HEAD"))
    private void kuruma$scaleItem(LivingEntity entity, Level level, ItemStack stack, int x, int y, int seed,
                                  CallbackInfo callbackInfo) {
        float scale = RuntimeBridge.itemScale();
        if (scale == 1.0f) {
            return;
        }
        kuruma$scaled++;
        pose().pushMatrix();
        pose().translate(x + 8, y + 8);
        pose().scale(scale, scale);
        pose().translate(-(x + 8), -(y + 8));
    }

    @Inject(method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;"
        + "Lnet/minecraft/world/item/ItemStack;III)V", at = @At("RETURN"))
    private void kuruma$unscaleItem(LivingEntity entity, Level level, ItemStack stack, int x, int y, int seed,
                                    CallbackInfo callbackInfo) {
        if (kuruma$scaled > 0) {
            kuruma$scaled--;
            pose().popMatrix();
        }
    }

    @Inject(method = "renderItemBar", at = @At("HEAD"), cancellable = true)
    private void kuruma$itemBar(ItemStack stack, int x, int y, CallbackInfo callbackInfo) {
        if (kuruma$hideItemBar || RuntimeBridge.decorateBar((GuiGraphics) (Object) this, stack, x, y)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderItemCount", at = @At("HEAD"), cancellable = true)
    private void kuruma$itemCount(Font font, ItemStack stack, int x, int y, String text, CallbackInfo callbackInfo) {
        if (RuntimeBridge.decorateCount((GuiGraphics) (Object) this, font, stack, x, y, text)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderItemCooldown", at = @At("HEAD"), cancellable = true)
    private void kuruma$itemCooldown(ItemStack stack, int x, int y, CallbackInfo callbackInfo) {
        if (RuntimeBridge.decorateCooldown((GuiGraphics) (Object) this, stack, x, y)) {
            callbackInfo.cancel();
        }
    }
}
