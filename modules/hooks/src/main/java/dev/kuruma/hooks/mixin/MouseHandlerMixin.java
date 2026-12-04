package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.FreeLookCamera;
import dev.kuruma.api.client.GuiZoom;
import dev.kuruma.api.client.LookCapture;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.ZoomCamera;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Sends mouse turns to an open feature pointer, else to the free-look camera while it is held,
 * instead of the player, and forwards
 * fresh mouse button presses to the runtime as {@link KeyboardHandlerMixin} does keys, so a feature
 * bound to a mouse button acts on it.
 *
 * <p>A press is forwarded only while no screen is open and the mouse is grabbed: the click that
 * gives the window its mouse back stays vanilla's. When the runtime acts on the press vanilla never
 * sees it; the release always reaches vanilla, which only lets go of the button.
 */
@Mixin(MouseHandler.class)
abstract class MouseHandlerMixin {

    @WrapOperation(method = "turnPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    private void kuruma$turn(LocalPlayer player, double yaw, double pitch, Operation<Void> original) {
        LookCapture capture = RuntimeBridge.override(OverrideSlots.LOOK_CAPTURE);
        FreeLookCamera free = RuntimeBridge.override(OverrideSlots.FREE_LOOK);
        if (capture != null) {
            capture.turn(yaw, pitch);
        } else if (free != null) {
            free.turn(yaw, pitch);
        } else {
            original.call(player, yaw, pitch);
        }
    }

    /**
     * The mouse as the magnified interface sees it: the point of the unmagnified picture under the cursor. Everything a
     * screen is told about the mouse - clicks, wheel, moves, the position it draws hover with - comes through these two
     * (ADR-0453).
     */
    @ModifyReturnValue(method = "getScaledXPos(Lcom/mojang/blaze3d/platform/Window;)D", at = @At("RETURN"))
    private double kuruma$zoomedX(double scaled) {
        GuiZoom zoom = RuntimeBridge.override(OverrideSlots.GUI_ZOOM);
        float scale = zoom == null ? 1.0f : zoom.scale();
        return scale == 1.0f ? scaled : zoom.pivotX() + (scaled - zoom.pivotX()) / scale;
    }

    @ModifyReturnValue(method = "getScaledYPos(Lcom/mojang/blaze3d/platform/Window;)D", at = @At("RETURN"))
    private double kuruma$zoomedY(double scaled) {
        GuiZoom zoom = RuntimeBridge.override(OverrideSlots.GUI_ZOOM);
        float scale = zoom == null ? 1.0f : zoom.scale();
        return scale == 1.0f ? scaled : zoom.pivotY() + (scaled - zoom.pivotY()) / scale;
    }

    /** A drag moves the unmagnified picture by the hand's move over the factor. */
    @ModifyExpressionValue(method = "handleAccumulatedMovement", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/MouseHandler;getScaledXPos(Lcom/mojang/blaze3d/platform/Window;D)D"))
    private double kuruma$zoomedDragX(double delta) {
        GuiZoom zoom = RuntimeBridge.override(OverrideSlots.GUI_ZOOM);
        float scale = zoom == null ? 1.0f : zoom.scale();
        return scale == 1.0f ? delta : delta / scale;
    }

    @ModifyExpressionValue(method = "handleAccumulatedMovement", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/MouseHandler;getScaledYPos(Lcom/mojang/blaze3d/platform/Window;D)D"))
    private double kuruma$zoomedDragY(double delta) {
        GuiZoom zoom = RuntimeBridge.override(OverrideSlots.GUI_ZOOM);
        float scale = zoom == null ? 1.0f : zoom.scale();
        return scale == 1.0f ? delta : delta / scale;
    }

    @Inject(method = "onScroll", at = @At("HEAD"), cancellable = true)
    private void kuruma$zoomScroll(long window, double horizontal, double vertical, CallbackInfo callbackInfo) {
        ZoomCamera zoom = RuntimeBridge.override(OverrideSlots.ZOOM_CAMERA);
        if (zoom != null && window == Minecraft.getInstance().getWindow().handle() && zoom.scroll(vertical)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
    private void kuruma$button(long window, MouseButtonInfo info, int action, CallbackInfo callbackInfo) {
        if (action != GLFW.GLFW_PRESS) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.screen != null || window != minecraft.getWindow().handle() || !minecraft.mouseHandler.isMouseGrabbed()) {
            return;
        }
        if (RuntimeBridge.press(info.button())) {
            callbackInfo.cancel();
        }
    }
}
