package kotakbaz.rain.mixin;

import kotakbaz.rain.inventory.InventoryLayoutManager;
import kotakbaz.rain.render.access.TargetHudAlphaAccess;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.ItemGuiElementRenderState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
public class MixinGuiRendererInventoryGhost {
    @Unique private static final int GHOST_COLOR = 1728053247;
    @Unique private float rain$targetHudItemAlpha = 1.0F;
    @Unique private boolean rain$renderingGhostItem;

    @Inject(method = "prepareItem", at = @At("RETURN"))
    private void rain$finishGhostItem(
            ItemGuiElementRenderState itemguielementrenderstate,
            float f,
            float f1,
            int i,
            int j,
            CallbackInfo callbackinfo) {
        this.rain$renderingGhostItem = false;
        this.rain$targetHudItemAlpha = 1.0F;
    }

    @Inject(method = "prepareItem", at = @At("HEAD"))
    private void rain$identifyGhostItem(
            ItemGuiElementRenderState itemguielementrenderstate,
            float f,
            float f1,
            int i,
            int j,
            CallbackInfo callbackinfo) {
        float f2 =
                itemguielementrenderstate.pose().m00() * itemguielementrenderstate.x()
                        + itemguielementrenderstate.pose().m10() * itemguielementrenderstate.y()
                        + itemguielementrenderstate.pose().m20();
        float f3 =
                itemguielementrenderstate.pose().m01() * itemguielementrenderstate.x()
                        + itemguielementrenderstate.pose().m11() * itemguielementrenderstate.y()
                        + itemguielementrenderstate.pose().m21();
        this.rain$renderingGhostItem =
                InventoryLayoutManager.INSTANCE.isGhostPosition(Math.round(f2), Math.round(f3));
        this.rain$targetHudItemAlpha =
                ((TargetHudAlphaAccess) (Object) itemguielementrenderstate)
                        .rain$getTargetHudAlpha();
    }

    @ModifyArg(
            method = "prepareItem",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/render/state/TexturedQuadGuiElementRenderState;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/texture/TextureSetup;Lorg/joml/Matrix3x2f;IIIIFFFFILnet/minecraft/client/gui/ScreenRect;Lnet/minecraft/client/gui/ScreenRect;)V"),
            index = 11)
    private int rain$applyItemAlpha(int i) {
        int j = this.rain$renderingGhostItem ? 1728053247 : i;
        if (this.rain$targetHudItemAlpha >= 1.0F) {
            return j;
        }

        int k = Math.round((j >>> 24 & 0xFF) * this.rain$targetHudItemAlpha);
        int l = Math.round((j >>> 16 & 0xFF) * this.rain$targetHudItemAlpha);
        int i1 = Math.round((j >>> 8 & 0xFF) * this.rain$targetHudItemAlpha);
        int j1 = Math.round((j & 0xFF) * this.rain$targetHudItemAlpha);
        return k << 24 | l << 16 | i1 << 8 | j1;
    }
}
