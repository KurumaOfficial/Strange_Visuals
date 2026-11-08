package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.ItemOverlayService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Applies the ItemOverlay scale, durability bar, stack count and cooldown to vanilla item drawing.
 *
 * <p>Every hook is a no-op while the feature is disabled. Custom paths cancel only the matching
 * vanilla decoration; the item scale wraps the single core item-draw method so every GUI item
 * participates exactly once.</p>
 */
@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {
    @Unique
    private boolean kuruma$itemScaling;

    @Inject(
        method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;III)V",
        at = @At("HEAD")
    )
    private void kuruma$scaleItemStart(
        LivingEntity entity,
        Level level,
        ItemStack stack,
        int x,
        int y,
        int seed,
        CallbackInfo callbackInfo
    ) {
        ItemOverlayService overlay = KurumaCore.itemOverlayService();
        if (overlay == null || kuruma$itemScaling) {
            return;
        }
        float scale = overlay.itemScale();
        if (scale == 1.0f) {
            return;
        }
        kuruma$itemScaling = true;
        GuiGraphics graphics = (GuiGraphics) (Object) this;
        float centerX = x + 8.0f;
        float centerY = y + 8.0f;
        graphics.pose().pushMatrix();
        graphics.pose().translate(centerX, centerY);
        graphics.pose().scale(scale, scale);
        graphics.pose().translate(-centerX, -centerY);
    }

    @Inject(
        method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;III)V",
        at = @At("RETURN")
    )
    private void kuruma$scaleItemEnd(
        LivingEntity entity,
        Level level,
        ItemStack stack,
        int x,
        int y,
        int seed,
        CallbackInfo callbackInfo
    ) {
        if (!kuruma$itemScaling) {
            return;
        }
        GuiGraphics graphics = (GuiGraphics) (Object) this;
        graphics.pose().popMatrix();
        kuruma$itemScaling = false;
    }

    @Inject(
        method = "renderItemBar(Lnet/minecraft/world/item/ItemStack;II)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void kuruma$customItemBar(
        ItemStack stack,
        int x,
        int y,
        CallbackInfo callbackInfo
    ) {
        ItemOverlayService overlay = KurumaCore.itemOverlayService();
        if (overlay != null && overlay.renderItemBar((GuiGraphics) (Object) this, stack, x, y)) {
            callbackInfo.cancel();
        }
    }

    @Inject(
        method = "renderItemCount(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void kuruma$customItemCount(
        Font font,
        ItemStack stack,
        int x,
        int y,
        String stackCountText,
        CallbackInfo callbackInfo
    ) {
        ItemOverlayService overlay = KurumaCore.itemOverlayService();
        if (overlay != null && overlay.renderItemCount(
            (GuiGraphics) (Object) this,
            font,
            stack,
            x,
            y,
            stackCountText
        )) {
            callbackInfo.cancel();
        }
    }

    @Inject(
        method = "renderItemCooldown(Lnet/minecraft/world/item/ItemStack;II)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void kuruma$customItemCooldown(
        ItemStack stack,
        int x,
        int y,
        CallbackInfo callbackInfo
    ) {
        ItemOverlayService overlay = KurumaCore.itemOverlayService();
        if (overlay == null) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        float progress = player == null
            ? 0.0f
            : player.getCooldowns().getCooldownPercent(
                stack,
                minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(true)
            );
        if (overlay.renderItemCooldown((GuiGraphics) (Object) this, x, y, progress)) {
            callbackInfo.cancel();
        }
    }
}
