package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.ZoomModule;

import net.minecraft.client.Mouse;
import net.minecraft.client.gui.Click;

import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = Mouse.class, priority = 500)
public class MixinZoomMouse {
    @Unique private static final Vector3f rain$mouseVec;

    @ModifyArgs(
            method = "onMouseButton",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/Screen;mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z"))
    private void rain$transformMouseDownCoordinates(Args args) {
        if (ZoomModule.INSTANCE.shouldTransformScreenMouse()) {
            Click click = (Click) args.get(0);
            rain$mouseVec.set((float) click.x(), (float) click.y(), 1.0F);
            rain$mouseVec.mul(ZoomModule.INSTANCE.getMouseTransform());
            args.set(0, new Click(rain$mouseVec.x, rain$mouseVec.y, click.buttonInfo()));
        }
    }

    @ModifyArgs(
            method = "onMouseButton",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/Screen;mouseReleased(Lnet/minecraft/client/gui/Click;)Z"))
    private void rain$transformMouseUpCoordinates(Args args) {
        if (ZoomModule.INSTANCE.shouldTransformScreenMouse()) {
            Click click = (Click) args.get(0);
            rain$mouseVec.set((float) click.x(), (float) click.y(), 1.0F);
            rain$mouseVec.mul(ZoomModule.INSTANCE.getMouseTransform());
            args.set(0, new Click(rain$mouseVec.x, rain$mouseVec.y, click.buttonInfo()));
        }
    }

    @ModifyArgs(
            method = "onMouseScroll",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/Screen;mouseScrolled(DDDD)Z"))
    private void rain$transformMouseScrollCoordinates(Args args) {
        if (ZoomModule.INSTANCE.shouldTransformScreenMouse()) {
            rain$mouseVec.set(
                    ((Number) args.get(0)).floatValue(), ((Number) args.get(1)).floatValue(), 1.0F);
            rain$mouseVec.mul(ZoomModule.INSTANCE.getMouseTransform());
            args.set(0, (double) rain$mouseVec.x);
            args.set(1, (double) rain$mouseVec.y);
        }
    }

    static {
        rain$mouseVec = new Vector3f();
    }
}
