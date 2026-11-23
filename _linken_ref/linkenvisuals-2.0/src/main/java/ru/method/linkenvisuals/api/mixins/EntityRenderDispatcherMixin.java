package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.managers.system.ModuleManager;
import ru.method.linkenvisuals.modules.impl.render.CustomHitBox;
import ru.method.linkenvisuals.utils.render.ColorUtils;

import java.awt.Color;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

    @Unique private static Color cachedColor = null;
    @Unique private static long lastColorUpdate = 0;
    @Unique private static final long COLOR_CACHE_TIME = 16; 

    @Unique
    private static boolean isCustomHitBoxActive() {
        LinkenVisuals instance = LinkenVisuals.getInstance();
        if (instance == null) {
            return false;
        }

        ModuleManager moduleManager = instance.getModuleManager();
        if (moduleManager == null) {
            return false;
        }

        CustomHitBox customHitBox = moduleManager.getModule(CustomHitBox.class);
        return customHitBox != null && customHitBox.isToggled();
    }

    @Unique
    private static Color getHitboxColor() {
        long currentTime = System.currentTimeMillis();

        if (cachedColor == null || currentTime - lastColorUpdate > COLOR_CACHE_TIME) {
            cachedColor = ColorUtils.getGlobalColor();
            lastColorUpdate = currentTime;
        }

        return cachedColor;
    }

    @Inject(method = "renderHitbox", at = @At("HEAD"), cancellable = true)
    private static void cancelSelfHitbox(MatrixStack matrices, VertexConsumer vertices, Entity entity, float red, float green, float blue, float alpha, CallbackInfo ci) {
        LinkenVisuals instance = LinkenVisuals.getInstance();
        if (instance == null || entity == null || instance.mc.player == null) {
            return;
        }

        if (instance.mc.player == null || !entity.getUuid().equals(instance.mc.player.getUuid())) {
            return;
        }

        ModuleManager moduleManager = instance.getModuleManager();
        if (moduleManager == null) {
            return;
        }

        CustomHitBox customHitBox = moduleManager.getModule(CustomHitBox.class);
        if (customHitBox != null) {
            boolean isFirstPerson = instance.mc.options.getPerspective().isFirstPerson();
            if (!customHitBox.shouldRenderSelf() || isFirstPerson) {
                ci.cancel();
            }
        }
    }

    @ModifyVariable(method = "renderHitbox", at = @At("HEAD"), ordinal = 1, argsOnly = true)
    private static float modifyRed(float originalRed) {
        if (!isCustomHitBoxActive()) {
            cachedColor = null;
            return originalRed;
        }

        return getHitboxColor().getRed() / 255.0f;
    }

    @ModifyVariable(method = "renderHitbox", at = @At("HEAD"), ordinal = 2, argsOnly = true)
    private static float modifyGreen(float originalGreen) {
        if (!isCustomHitBoxActive()) {
            return originalGreen;
        }

        return getHitboxColor().getGreen() / 255.0f;
    }

    @ModifyVariable(method = "renderHitbox", at = @At("HEAD"), ordinal = 3, argsOnly = true)
    private static float modifyBlue(float originalBlue) {
        if (!isCustomHitBoxActive()) {
            return originalBlue;
        }

        return getHitboxColor().getBlue() / 255.0f;
    }
}

