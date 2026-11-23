package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.RenderTweaksModule;

import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;

@Mixin(WorldRenderer.class)
public abstract class MixinWorldRendererHideMobs {
    @Redirect(
            method = "fillEntityRenderStates",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/WorldRenderer;getAndUpdateRenderState(Lnet/minecraft/entity/Entity;F)Lnet/minecraft/client/render/entity/state/EntityRenderState;"))
    private EntityRenderState rain$extractVisibleEntity(
            WorldRenderer worldrenderer, Entity entity, float f) {
        return this.rain$shouldHide(entity) ? null : this.getAndUpdateRenderState(entity, f);
    }

    private boolean rain$shouldHide(Entity entity) {
        return RenderTweaksModule.INSTANCE.isEnabled()
                && (Boolean) RenderTweaksModule.INSTANCE.getHideMobs().getValue()
                && entity instanceof MobEntity;
    }

    @Shadow
    private EntityRenderState getAndUpdateRenderState(Entity entity, float f) {
        throw new AssertionError();
    }

    @Redirect(
            method = "fillEntityRenderStates",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/entity/state/EntityRenderState;hasOutline()Z"))
    private boolean rain$appearsGlowing(EntityRenderState entityrenderstate) {
        return entityrenderstate != null && entityrenderstate.hasOutline();
    }

    @Redirect(
            method = "fillEntityRenderStates",
            at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z"))
    private boolean rain$addVisibleEntityState(List<EntityRenderState> list, Object object) {
        return object instanceof EntityRenderState entityrenderstate && list.add(entityrenderstate);
    }
}
