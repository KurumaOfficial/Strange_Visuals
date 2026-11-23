package kotakbaz.rain.mixin;

import kotakbaz.rain.render.state.OverlayRenderScope;

import net.minecraft.client.gui.DrawContext;

import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(DrawContext.class)
public abstract class MixinGuiGraphicsInventoryAnimation {
    @Shadow @Final private Matrix3x2fStack matrices;

    private void rain$transform(Args args, int i, int j, int k, int l, int i1) {
        if (OverlayRenderScope.isActive()) {
            int j1 = (Integer) args.get(i);
            int k1 = (Integer) args.get(j);
            int l1 = (Integer) args.get(k);
            int i2 = (Integer) args.get(l);
            args.set(i, Math.round(this.rain$transformX(j1, k1)));
            args.set(j, Math.round(this.rain$transformY(j1, k1)));
            args.set(k, Math.round(this.rain$transformX(l1, i2)));
            args.set(l, Math.round(this.rain$transformY(l1, i2)));
            if (i1 >= 0) {
                float f = (Float) args.get(i1);
                float f1 =
                        (float)
                                Math.sqrt(
                                        this.matrices.m00() * this.matrices.m00()
                                                + this.matrices.m01() * this.matrices.m01());
                args.set(i1, f * f1);
            }
        }
    }

    @ModifyArgs(
            method = "addSign",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/state/special/SignGuiElementRenderState;<init>(Lnet/minecraft/client/model/Model$SinglePartModel;Lnet/minecraft/block/WoodType;IIIIFLnet/minecraft/client/gui/ScreenRect;)V"))
    private void rain$transformSign(Args args) {
        this.rain$transform(args, 2, 3, 4, 5, 6);
    }

    private float rain$transformX(float f, float f1) {
        return this.matrices.m00() * f + this.matrices.m10() * f1 + this.matrices.m20();
    }

    private float rain$transformY(float f, float f1) {
        return this.matrices.m01() * f + this.matrices.m11() * f1 + this.matrices.m21();
    }

    @ModifyArgs(
            method = "addEntity",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/state/special/EntityGuiElementRenderState;<init>(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lorg/joml/Vector3f;Lorg/joml/Quaternionf;Lorg/joml/Quaternionf;IIIIFLnet/minecraft/client/gui/ScreenRect;)V"))
    private void rain$transformEntity(Args args) {
        this.rain$transform(args, 4, 5, 6, 7, 8);
    }

    @ModifyArgs(
            method = "addPlayerSkin",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/state/special/PlayerSkinGuiElementRenderState;<init>(Lnet/minecraft/client/render/entity/model/PlayerEntityModel;Lnet/minecraft/util/Identifier;FFFIIIIFLnet/minecraft/client/gui/ScreenRect;)V"))
    private void rain$transformSkin(Args args) {
        this.rain$transform(args, 5, 6, 7, 8, 9);
    }

    @ModifyArgs(
            method = "addBannerResult",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/state/special/BannerResultGuiElementRenderState;<init>(Lnet/minecraft/client/render/block/entity/model/BannerFlagBlockModel;Lnet/minecraft/util/DyeColor;Lnet/minecraft/component/type/BannerPatternsComponent;IIIILnet/minecraft/client/gui/ScreenRect;)V"))
    private void rain$transformBanner(Args args) {
        this.rain$transform(args, 3, 4, 5, 6, -1);
    }

    @ModifyArgs(
            method = "addBookModel",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/state/special/BookModelGuiElementRenderState;<init>(Lnet/minecraft/client/render/entity/model/BookModel;Lnet/minecraft/util/Identifier;FFIIIIFLnet/minecraft/client/gui/ScreenRect;)V"))
    private void rain$transformBook(Args args) {
        this.rain$transform(args, 4, 5, 6, 7, 8);
    }
}
