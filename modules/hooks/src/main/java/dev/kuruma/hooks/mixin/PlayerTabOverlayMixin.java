package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.TabView;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.Style5TabHooks;
import dev.kuruma.hooks.TabLookHooks;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Adapts the position, backgrounds and latency display of the vanilla player list. */
@Mixin(PlayerTabOverlay.class)
abstract class PlayerTabOverlayMixin {

    @WrapOperation(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V", ordinal = 2))
    private void kuruma$slotBackground(GuiGraphics graphics, int x1, int y1, int x2, int y2, int color,
                                      Operation<Void> original, @Local(index = 5) List<PlayerInfo> players,
                                      @Local(index = 22) int rowIndex) {
        String name = players.get(rowIndex).getProfile().name();
        int own = TabLookHooks.selfBackground(name);
        int friend = own != 0 ? own : RuntimeBridge.tabFriendBackground(name);
        if (friend != 0 && (RuntimeBridge.override(OverrideSlots.TAB_VIEW) != null || TabLookHooks.replacesBackground())) {
            original.call(graphics, x1, y1, x2, y2, friend);
            return;
        }
        original.call(graphics, x1, y1, x2, y2, color);
        if (friend != 0) {
            graphics.fill(x1, y1, x2, y2, friend);
        }
    }

    @Inject(method = "setVisible", at = @At("HEAD"))
    private void kuruma$tabVisibility(boolean visible, CallbackInfo ci) {
        RuntimeBridge.updateTab(visible);
    }

    // Vanilla has already chosen rows and columns at this point; its subsequent layout uses these locals.
    @Inject(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/Minecraft;isLocalServer()Z"))
    private void kuruma$style4Layout(GuiGraphics graphics, int screenWidth, Scoreboard scoreboard, Objective objective,
                                     CallbackInfo ci, @Local(index = 5) List<PlayerInfo> players,
                                     @Local(index = 8) int nameWidth, @Local(index = 9) int scoreWidth,
                                     @Local(index = 11) LocalIntRef rows, @Local(index = 12) LocalIntRef columns,
                                     @Share("pingWidth") LocalIntRef pingWidth) {
        TabView style4 = RuntimeBridge.override(OverrideSlots.TAB_VIEW);
        if (style4 == null) {
            return;
        }
        int ping = RuntimeBridge.tabPingWidth(players, style4.numericPing());
        pingWidth.set(ping);
        if (style4.columns() > 0) {
            int score = objective != null && objective.getRenderType() == ObjectiveCriteria.RenderType.HEARTS ? 90 : scoreWidth;
            int count = RuntimeBridge.tabColumnCount(style4.columns(), players.size(), screenWidth, 9 + nameWidth + score + ping);
            columns.set(count);
            rows.set(Math.ceilDiv(players.size(), count));
        }
    }

    @ModifyReturnValue(method = "getPlayerInfos", at = @At("RETURN"))
    private List<PlayerInfo> kuruma$friendsFirst(List<PlayerInfo> players) {
        return TabLookHooks.order(players);
    }

    @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;isLocalServer()Z"))
    private boolean kuruma$headsInSingleplayer(boolean local) {
        return TabLookHooks.localServer(local);
    }

    @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/Connection;isEncrypted()Z"))
    private boolean kuruma$heads(boolean encrypted) {
        return TabLookHooks.heads(encrypted);
    }

    @ModifyExpressionValue(method = "render", at = @At(value = "CONSTANT", args = "intValue=13"))
    private int kuruma$pingWidth(int original, @Share("pingWidth") LocalIntRef pingWidth) {
        return Math.max(original, pingWidth.get());
    }

    @ModifyExpressionValue(method = "render", at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;header:Lnet/minecraft/network/chat/Component;", ordinal = 0))
    private Component kuruma$header(Component header) {
        TabView style4 = RuntimeBridge.override(OverrideSlots.TAB_VIEW);
        return style4 != null && style4.hideDecorations() ? null : TabLookHooks.header(header);
    }

    @ModifyExpressionValue(method = "render", at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;footer:Lnet/minecraft/network/chat/Component;", ordinal = 0))
    private Component kuruma$footer(Component footer) {
        TabView style4 = RuntimeBridge.override(OverrideSlots.TAB_VIEW);
        return style4 != null && style4.hideDecorations() ? null : TabLookHooks.footer(footer);
    }

    @Inject(method = "renderPingIcon", at = @At("HEAD"), cancellable = true)
    private void kuruma$numericPing(GuiGraphics graphics, int cellWidth, int x, int y, PlayerInfo player, CallbackInfo ci) {
        if (RuntimeBridge.drawNumericPing(graphics, cellWidth, x, y, player)
            || TabLookHooks.drawPing(graphics, cellWidth, x, y, player)) {
            ci.cancel();
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$unfold(net.minecraft.client.gui.GuiGraphics graphics, int width, net.minecraft.world.scores.Scoreboard scoreboard,
                               net.minecraft.world.scores.Objective objective, org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        graphics.pose().pushMatrix();
        dev.kuruma.hooks.RuntimeBridge.transformTab(graphics.pose(), width);
        Style5TabHooks.begin(graphics);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void kuruma$unfolded(net.minecraft.client.gui.GuiGraphics graphics, int width, net.minecraft.world.scores.Scoreboard scoreboard,
                                 net.minecraft.world.scores.Objective objective, org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        Style5TabHooks.end(graphics);
        graphics.pose().popMatrix();
    }

    /** Style 5's own list swallows every background rectangle and draws one panel instead (ADR-0463). */
    @WrapOperation(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;fill(IIIII)V"))
    private void kuruma$style5Panel(GuiGraphics graphics, int x1, int y1, int x2, int y2, int color,
                                    Operation<Void> original) {
        if (!Style5TabHooks.fill(x1, y1, x2, y2)) {
            original.call(graphics, x1, y1, x2, y2, color);
        }
    }
}
