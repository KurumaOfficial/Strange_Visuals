package ru.method.linkenvisuals.api.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.events.impl.EventRender3D;
import ru.method.linkenvisuals.api.events.impl.EventRenderWorld;
import ru.method.linkenvisuals.api.events.impl.rotations.EventTrace;
import ru.method.linkenvisuals.modules.impl.render.AspectRatio;
import ru.method.linkenvisuals.modules.impl.render.NoRender;
import ru.method.linkenvisuals.modules.impl.render.Zoom;
import ru.method.linkenvisuals.utils.Wrapper;
import ru.method.linkenvisuals.utils.render.HandsRenderer;
import ru.method.linkenvisuals.utils.render.Render3D;
import ru.method.linkenvisuals.utils.render.ClickGuiRenderContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.objectweb.asm.Opcodes;
import org.joml.Matrix4fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin implements Wrapper {

    @Shadow private float zoom;
    @Shadow private float zoomX;
    @Shadow private float zoomY;
    @Shadow private float viewDistance;
    @Shadow protected abstract void renderHand(Camera camera, float tickDelta, Matrix4f matrix4f);
    @Unique private Matrix4f linkenvisuals$projectionMatrix;
    @Unique private Matrix4f linkenvisuals$perspectiveMatrix;
    @Unique private static int linkenvisuals$modelViewDepth = 0;

    @Unique
    private static void linkenvisuals$cleanupModelViewStack() {
        if (linkenvisuals$modelViewDepth <= 0) return;
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        int depth = linkenvisuals$modelViewDepth;
        linkenvisuals$modelViewDepth = 0;
        for (int i = 0; i < depth; i++) {
            try {
                modelViewStack.popMatrix();
            } catch (Exception ignored) {
                break;
            }
        }
    }

    @Inject(method = "renderWorld", at = @At("HEAD"), cancellable = true)
    public void renderWorld(RenderTickCounter renderTickCounter, CallbackInfo ci) {
        // Фирменный анимированный плащ: рисуем его FBO ДО ресинка юнита-0 ниже.
        ru.method.linkenvisuals.cosmetics.linken.LinkenCape.renderFrame();
        // Стерильный старт кадра мира — форс-ресинк текстур-юнита 0. HUD ПРОШЛОГО кадра (ватермарка
        // round.png / MSDF-глифы через BuiltText/RoundFontRenderer) оставляет свой атлас ФИЗИЧЕСКИ на
        // юните 0, при этом кэш GlStateManager и managed-слот RenderSystem рассинхронены (их
        // setShaderTexture(0,0) трогает только managed-массив). Из-за этого ванильный рендер энд-неба
        // (сэмплит юнит 0 «как есть») красился глифами атласа, а карты в рамках — тем более.
        // Простой bindTexture(0) не помогал: (1) не выставлял активный юнит 0 — чистился не тот юнит;
        // (2) _bindTexture cache-guarded — пропускает бинд, если кэш уже читает 0 при рассинхроне.
        // Лечим: активный юнит 0 → бинд ЗАВЕДОМО живого ненулевого id (color-attachment главного FBO) →
        // бинд 0. Первый бинд гарантирует, что второй не схлопнется guard'ом → кэш==физика==0, и все
        // последующие ванильные managed-бинды (небо/террейн/сущности/карты) ложатся верно.
        RenderSystem.activeTexture(org.lwjgl.opengl.GL13.GL_TEXTURE0);
        int linkenvisuals$liveTex = net.minecraft.client.MinecraftClient.getInstance().getFramebuffer().getColorAttachment();
        RenderSystem.bindTexture(linkenvisuals$liveTex);
        RenderSystem.bindTexture(0);
        RenderSystem.setShaderTexture(0, 0);
        net.minecraft.client.MinecraftClient client = net.minecraft.client.MinecraftClient.getInstance();
        boolean linkGuiOpen = client.currentScreen
                instanceof ru.method.linkenvisuals.screen.linkgui.LinkGuiScreen;
        if (linkGuiOpen) {
            ru.method.linkenvisuals.modules.impl.client.BoostFpsMode mode =
                    ru.method.linkenvisuals.modules.impl.client.UI.getBoostFpsMode();
            if (mode == ru.method.linkenvisuals.modules.impl.client.BoostFpsMode.MIDDLE) {
                // MIDDLE: вместо живого рендера мира показываем замороженный размытый снимок —
                // мир виден как фон, но кадр почти бесплатный (камера в открытом GUI не двигается).
                if (ru.method.linkenvisuals.utils.render.WorldSnapshotCache.isValid()) {
                    ru.method.linkenvisuals.utils.render.WorldSnapshotCache.blitTo(client.getFramebuffer());
                    ci.cancel();
                    return;
                }
                // Снимка ещё нет (первый кадр после открытия) — рендерим мир и захватим его в TAIL.
            } else {
                // DEFAULT: ничего не меняем — мир рендерится как обычно.
                ru.method.linkenvisuals.utils.render.WorldSnapshotCache.invalidate();
            }
        } else {
            ru.method.linkenvisuals.utils.render.WorldSnapshotCache.invalidate();
        }
        // Defensive: prevent leaking model-view pushes from crashing vanilla WorldRenderer.
        linkenvisuals$cleanupModelViewStack();
        Render3D.prepare();
    }

    @Inject(method = "renderWorld", at = @At("TAIL"))
    private void linkenvisuals$motionBlur(RenderTickCounter renderTickCounter, CallbackInfo ci) {
        // Мотион-блюр в самом конце renderWorld: мир (вкл. руку/мод-геометрию) уже отрендерен,
        // HUD ещё нет — смазывается только мир, интерфейс остаётся чётким.
        ru.method.linkenvisuals.modules.impl.render.MotionBlur motionBlur =
                LinkenVisuals.getInstance().getModuleManager().getModule(ru.method.linkenvisuals.modules.impl.render.MotionBlur.class);
        if (motionBlur != null && motionBlur.isToggled()) {
            motionBlur.renderCurrent();
        }
    }

    @Inject(method = "renderWorld", at = @At("TAIL"))
    private void linkenvisuals$captureWorldSnapshot(RenderTickCounter renderTickCounter, CallbackInfo ci) {
        // Захватываем отрендеренный мир в снимок один раз при открытии GUI в режиме MIDDLE. TAIL не
        // вызывается, когда HEAD отменил проход (снимок уже есть, либо HIGH) — захват происходит ровно раз.
        net.minecraft.client.MinecraftClient client = net.minecraft.client.MinecraftClient.getInstance();
        if (ru.method.linkenvisuals.modules.impl.client.UI.getBoostFpsMode()
                        == ru.method.linkenvisuals.modules.impl.client.BoostFpsMode.MIDDLE
                && client.currentScreen instanceof ru.method.linkenvisuals.screen.linkgui.LinkGuiScreen
                && !ru.method.linkenvisuals.utils.render.WorldSnapshotCache.isValid()) {
            ru.method.linkenvisuals.utils.render.WorldSnapshotCache.capture(client.getFramebuffer());
        }
    }


    @Redirect(
            method = "renderWorld",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/GameRenderer;renderHand(Lnet/minecraft/client/render/Camera;FLorg/joml/Matrix4f;)V"
            )
    )
    private void linkenvisuals$renderShaderHands(GameRenderer instance, Camera camera, float tickDelta, Matrix4f matrix4f) {
        if (!HandsRenderer.isActive()) {
            this.renderHand(camera, tickDelta, matrix4f);
            return;
        }

        // Рисуем руку ТОЛЬКО в глубину (цвет замаскирован) — её силуэт глубины задаёт маску шейдера.
        // КРИТИЧНО: перед этим принудительно чистим глубину главного FBO в 1.0. Ванильная очистка
        // перед рукой по факту не доходит до буфера, который блитит HandsRenderer (под Sodium/особыми
        // пайплайнами), поэтому там оставалась МИРОВАЯ глубина, depth-маска smoothstep(0.99,0.98)
        // давала 1 на всём экране и эффект красил весь экран, а не руку. Своя очистка гарантирует
        // «мир=1.0, рука<0.98» независимо от пайплайна. Рука в 1-м лице и так рисуется поверх мира,
        // так что стирание мировой глубины на этом шаге безопасно (ровно как делает ваниль).
        RenderSystem.colorMask(false, false, false, false);
        net.minecraft.client.MinecraftClient.getInstance().getFramebuffer().beginWrite(false);
        RenderSystem.depthMask(true);
        org.lwjgl.opengl.GL11.glClear(org.lwjgl.opengl.GL11.GL_DEPTH_BUFFER_BIT);
        this.renderHand(camera, tickDelta, matrix4f);
        RenderSystem.colorMask(true, true, true, true);
        HandsRenderer.render(viewDistance * 4.0f);
    }

    @Inject(at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/GameRenderer;renderHand:Z", opcode = Opcodes.GETFIELD, ordinal = 0), method = "renderWorld")
    public void onRenderWorld(RenderTickCounter renderTickCounter, CallbackInfo info, @Local(ordinal = 2) Matrix4f matrix4f3, @Local(ordinal = 1) float tickDelta, @Local MatrixStack matrixStack) {
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        boolean pushed = false;
        try {
            modelViewStack.pushMatrix();
            pushed = true;
            linkenvisuals$modelViewDepth++;
            modelViewStack.mul(matrix4f3);
            boolean clickGuiOpen = ClickGuiRenderContext.isClickGuiOpen();
            Render3D.setLastProjectionMatrix(matrix4f3);
            Render3D.setLastWorldSpaceMatrix(matrixStack.peek().copy());
            if (!clickGuiOpen) {
                EventRender3D.Game event = new EventRender3D.Game(renderTickCounter, matrixStack);
                LinkenVisuals.getInstance().getEventHandler().post(event);
                // Link GUI «остаётся в мире» при закрытии — billboard захваченной текстуры.
                ru.method.linkenvisuals.screen.linkgui.LinkGuiWorldClose.getInstance().renderWorld(matrixStack);
            }
            // FogBlur рисуем ВСЕГДА, в т.ч. при открытой Panel-ClickGui — фон мира должен мылиться и под GUI
            // (раньше ранний выход при открытой ClickGui гасил блюр). Мод-геометрию (ESP/глифы) при открытой
            // ClickGui по-прежнему НЕ рисуем — иначе она легла бы поверх интерфейса.
            ru.method.linkenvisuals.modules.impl.render.FogBlur fogBlur =
                    LinkenVisuals.getInstance().getModuleManager().getModule(ru.method.linkenvisuals.modules.impl.render.FogBlur.class);
            boolean fogActive = fogBlur != null && fogBlur.isToggled() && mc.player != null && !mc.gameRenderer.isRenderingPanorama();
            if (fogActive) {
                // Партиклы (depth-текстуры/кубы) рисуем ДО блюра с записью глубины — блюр мылит их по их
                // собственной дальности и они не пропадают. При открытой ClickGui мод-геометрии нет — пропускаем.
                if (!clickGuiOpen) {
                    Render3D.drawDepthTexturesPreFog();
                    // Кастом-хитбоксы — тоже depth-геометрия и должны быть ЧАСТЬЮ мира: рисуем их ДО блюра,
                    // чтобы туман размывал их вместе с миром, а не показывал резкими ПОВЕРХ тумана. Буферы
                    // DEPTH_QUADS/DEPTH_DEBUG_LINES заполняет ТОЛЬКО CustomHitBox — ранняя отрисовка ничего не задевает.
                    Render3D.drawDepth(Render3D.DEPTH_QUADS, Render3D.DEPTH_DEBUG_LINES, false);
                    // Молния киллэффекта — тоже часть мира: рисуем ДО блюра, чтобы туман размывал её
                    // по глубине окружения, а не оставлял резким пятном поверх размытого мира.
                    Render3D.drawLightning();
                }
                fogBlur.renderCurrent();
            }
            if (clickGuiOpen) {
                return;
            }
            // Без тумана хитбоксы/молнию рисуем здесь; при активном тумане они уже нарисованы ДО блюра.
            if (!fogActive) {
                Render3D.drawDepth(Render3D.DEPTH_QUADS, Render3D.DEPTH_DEBUG_LINES, false);
                Render3D.drawLightning();
            }
            Render3D.draw(Render3D.QUADS, Render3D.DEBUG_LINES, false);
            Render3D.drawVariableWidthLines(true);
            Render3D.drawVariableWidthLines(false);
            Render3D.drawTextures();
            Render3D.drawDepth(Render3D.DEPTH_SHINE_QUADS, Render3D.DEPTH_SHINE_DEBUG_LINES, true);
            Render3D.draw(Render3D.SHINE_QUADS, Render3D.SHINE_DEBUG_LINES, true);
            try {
                LinkenVisuals.getInstance().getEventHandler().post(new EventRenderWorld(renderTickCounter, matrixStack));
            } catch (Exception e) {
                LinkenVisuals.LOGGER.error("Error in EventRenderWorld:", e);
            }
        } catch (Exception e) {
            LinkenVisuals.LOGGER.error("Error in onRenderWorld:", e);
        } finally {
            try {
                if (pushed) {
                    modelViewStack.popMatrix();
                    linkenvisuals$modelViewDepth = Math.max(0, linkenvisuals$modelViewDepth - 1);
                }
            } catch (Exception e) {
                LinkenVisuals.LOGGER.error("Error popping matrix:", e);
                linkenvisuals$cleanupModelViewStack();
            }
        }
    }

    @Inject(method = "showFloatingItem", at = @At("HEAD"), cancellable = true)
    public void showFloatingItem(ItemStack floatingItem, CallbackInfo ci) {
        NoRender noRenderModule = LinkenVisuals.getInstance().getModuleManager().getModule(NoRender.class);
        if (noRenderModule != null && noRenderModule.isToggled() && noRenderModule.totem.getValue()) {
            ci.cancel();
        }
    }

    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    public void tiltViewWhenHurt(CallbackInfo ci) {
        NoRender noRenderModule = LinkenVisuals.getInstance().getModuleManager().getModule(NoRender.class);
        if (noRenderModule != null && noRenderModule.isToggled() && noRenderModule.hurtCam.getValue()) {
            ci.cancel();
        }
    }

    @Inject(method = "getBasicProjectionMatrix", at = @At("TAIL"), cancellable = true)
    public void getBasicProjectionMatrixHook(float fov, CallbackInfoReturnable<Matrix4f> cir) {
        AspectRatio aspectRatio = LinkenVisuals.getInstance().getModuleManager().getModule(AspectRatio.class);

        if (aspectRatio != null && aspectRatio.isToggled()) {
            Matrix4f matrix = linkenvisuals$projectionMatrix;
            if (matrix == null) {
                matrix = new Matrix4f();
                linkenvisuals$projectionMatrix = matrix;
            }
            matrix.identity();

            if (zoom != 1.0f) {
                matrix.translate(zoomX, -zoomY, 0.0f);
                matrix.scale(zoom, zoom, 1.0f);
            }

            Matrix4f perspective = linkenvisuals$perspectiveMatrix;
            if (perspective == null) {
                perspective = new Matrix4f();
                linkenvisuals$perspectiveMatrix = perspective;
            }

            perspective.setPerspective(
                    (float) (fov * 0.01745329238474369),
                    aspectRatio.ratio.getValue(),
                    0.05f,
                    viewDistance * 4.0f
            );

            matrix.mul(perspective);
            cir.setReturnValue(new Matrix4f(matrix));
        }
    }

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void linkenvisuals$getFov(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Float> cir) {
        Zoom zoom = LinkenVisuals.getInstance().getModuleManager().getModule(Zoom.class);
        if (zoom == null || !zoom.isToggled()) {
            return;
        }

        float multiplier = zoom.getFovMultiplier(tickDelta);
        if (multiplier == 1.0f) {
            return;
        }

        cir.setReturnValue(cir.getReturnValueF() * multiplier);
    }

    // @WrapOperation вместо @Redirect — тот же rotation-вызов могут редиректить reach/rotation-моды;
    // компонуемся, а не падаем required-@Redirect при конфликте.
    @WrapOperation(method = "findCrosshairTarget", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getRotationVec(F)Lnet/minecraft/util/math/Vec3d;"))
    public Vec3d findCrosshairTarget(Entity instance, float tickDelta, Operation<Vec3d> original) {
        if (instance == mc.player) {
            EventTrace event = new EventTrace(instance.getYaw(), instance.getPitch());
            LinkenVisuals.getInstance().getEventHandler().post(event);
            if (event.isCancelled()) {
                return instance.getRotationVector(event.getPitch(), event.getYaw());
            }
        }
        return original.call(instance, tickDelta);
    }
}
