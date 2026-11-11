package dev.kuruma.features.hud.tablist.mixin;

import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.tablist.TabListColors;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Re-colors the background of friend rows in the vanilla tab list.
 *
 * <p>The row background is the third {@code GuiGraphics.fill} call in
 * {@link PlayerTabOverlay#render}. The first {@code PlayerInfo.getGameMode} call in the row loop
 * identifies the entry whose name is about to be drawn; the name itself uses the
 * {@code drawString(Font, Component, int, int, int)} overload. The friend fill is submitted just
 * before that name, matching Soup's overlay order.</p>
 */
@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
    @Unique
    private int kuruma$x1;
    @Unique
    private int kuruma$y1;
    @Unique
    private int kuruma$x2;
    @Unique
    private int kuruma$y2;
    @Unique
    private boolean kuruma$hasBackground;
    @Unique
    private PlayerInfo kuruma$player;

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$reset(
        GuiGraphics graphics,
        int mouseX,
        Scoreboard scoreboard,
        Objective objective,
        CallbackInfo callbackInfo
    ) {
        kuruma$hasBackground = false;
        kuruma$player = null;
    }

    @Redirect(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V",
            ordinal = 2
        )
    )
    private void kuruma$captureBackground(
        GuiGraphics graphics,
        int x1,
        int y1,
        int x2,
        int y2,
        int color
    ) {
        graphics.fill(x1, y1, x2, y2, color);
        kuruma$x1 = x1;
        kuruma$y1 = y1;
        kuruma$x2 = x2;
        kuruma$y2 = y2;
        kuruma$hasBackground = true;
        kuruma$player = null;
    }

    @Redirect(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/multiplayer/PlayerInfo;"
                + "getGameMode()Lnet/minecraft/world/level/GameType;",
            ordinal = 0
        )
    )
    private GameType kuruma$capturePlayer(PlayerInfo info) {
        kuruma$player = info;
        return info.getGameMode();
    }

    @Redirect(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphics;"
                + "drawString(Lnet/minecraft/client/gui/Font;"
                + "Lnet/minecraft/network/chat/Component;III)V"
        )
    )
    private void kuruma$drawName(
        GuiGraphics graphics,
        Font font,
        Component text,
        int x,
        int y,
        int color
    ) {
        if (kuruma$hasBackground
            && kuruma$player != null
            && TabListColors.isFriend(kuruma$player)) {
            graphics.fill(
                kuruma$x1,
                kuruma$y1,
                kuruma$x2,
                kuruma$y2,
                TabListColors.color()
            );
        }
        int nameX = x;
        if (kuruma$player != null && TabListColors.isClientUser(kuruma$player)) {
            graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                TabListColors.badgeTexture(),
                x,
                y - 1,
                0.0f,
                0.0f,
                10,
                10,
                256,
                256,
                256,
                256,
                HudPaint.multiplyAlpha(TabListColors.badgeColor(), 0.9f)
            );
            nameX += 12;
        }
        kuruma$hasBackground = false;
        kuruma$player = null;
        graphics.drawString(font, text, nameX, y, color);
    }
}
