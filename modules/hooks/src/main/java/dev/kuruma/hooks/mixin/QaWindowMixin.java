package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Keeps a screenshot client's window hidden until it is on the requested display. */
@Mixin(Window.class)
abstract class QaWindowMixin {

    @WrapOperation(method = "<init>", at = @At(value = "INVOKE", remap = false,
        target = "Lorg/lwjgl/glfw/GLFW;glfwCreateWindow(IILjava/lang/CharSequence;JJ)J"))
    private static long kuruma$createQaWindow(int width, int height, CharSequence title, long monitor, long share,
                                              Operation<Long> create) {
        if (System.getProperty("kuruma.qa.window") == null) {
            return create.call(width, height, title, monitor, share);
        }
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_FOCUSED, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_FOCUS_ON_SHOW, GLFW.GLFW_FALSE);
        return create.call(width, height, title, monitor, share);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void kuruma$showQaWindow(CallbackInfo ci) {
        String position = System.getProperty("kuruma.qa.window");
        if (position == null) {
            return;
        }
        long handle = ((Window) (Object) this).handle();
        var monitors = GLFW.glfwGetMonitors();
        int[] x = new int[1];
        int[] y = new int[1];
        if (monitors != null && position.equals("right")) {
            for (int i = 0; i < monitors.limit(); i++) {
                GLFW.glfwGetMonitorPos(monitors.get(i), x, y);
                if (x[0] > 0) {
                    GLFW.glfwSetWindowPos(handle, x[0] + 60, y[0] + 60);
                    GLFW.glfwShowWindow(handle);
                    return;
                }
            }
        }
        throw new IllegalStateException("The QA window needs an auxiliary monitor to the right");
    }
}
