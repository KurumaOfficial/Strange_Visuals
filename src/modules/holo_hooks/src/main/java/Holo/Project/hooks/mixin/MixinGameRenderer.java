/**
 * Mixin для GameRenderer — кастомное соотношение сторон (AspectRatio) + WorldRenderEvent.
 *
 * <p>Реализует функционал двух фич:</p>
 * <ul>
 *   <li><b>AspectRatio</b>: перехватывает {@code getBasicProjectionMatrix} в TAIL,
 *       подменяет матрицу проекции с кастомным aspect ratio</li>
 *   <li><b>WorldRenderEvent</b>: публикует событие рендера мира перед {@code renderHand},
 *       сохраняет матрицы в Render3DUtil и флашит очереди</li>
 * </ul>
 *
 * <p>Получает настройки через ServiceRegistry → AspectRatioSettings интерфейс,
 * чтобы не иметь прямой зависимости от реализации фичи.</p>
 *
 * <h2>1:1 с оригиналом (GameRendererMixin.java):</h2>
 * <pre>
 * getBasicProjectionMatrixHook → перехватывает в TAIL, cancellable=true
 * Если enabled: строит новую Matrix4f через setPerspective(fov, ratio, 0.05F, viewDistance*4)
 * Учитывает zoom (если zoom != 1.0F — применяет translate + scale)
 *
 * hookWorldRender → перехватывает renderWorld на FIELD renderHand:Z opcode=180 ordinal=0
 * Публикует WorldRenderEvent, сохраняет матрицы в Render3DUtil, флашит очереди
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.events.WorldRenderEvent;
import Holo.Project.api.feature.settings.AspectRatioSettings;
import Holo.Project.api.feature.settings.TotemPopSettings;
import Holo.Project.rendering.util.Render3DUtil;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(value = GameRenderer.class, priority = 1001)
public abstract class MixinGameRenderer {

    // ═══════════════════════════════════════════════════════════════════════════════
    // SHADOWS — поля GameRenderer, нужные для matrix4f расчёта и camera
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: client (private final MinecraftClient) — для доступа к camera через EntityRenderDispatcher */
    @Shadow @Final
    private MinecraftClient client;

    /** 1:1: zoom (private float) — масштаб при использовании spyglass */
    @Shadow
    private float zoom;

    /** 1:1: zoomX (private float) — смещение X при zoom */
    @Shadow
    private float zoomX;

    /** 1:1: zoomY (private float) — смещение Y при zoom */
    @Shadow
    private float zoomY;

    /** 1:1: viewDistance (private float) — дистанция рендеринга */
    @Shadow
    private float viewDistance;

    // ═══════════════════════════════════════════════════════════════════════════════
    // WORLD RENDER — WorldRenderEvent (HitBubbles + любые 3D-рендер фичи)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Публикует {@link WorldRenderEvent} перед рендером руки.
     *
     * <p>1:1: {@code GameRendererMixin.hookWorldRender}:</p>
     * <ol>
     *   <li>Берёт view-матрицу ({@code matrix4f} ordinal=2) из локальных переменных</li>
     *   <li>Применяет {@code multiplyPositionMatrix} + translate camera-pos.negate()</li>
     *   <li>Сохраняет proj/world матрицы в {@link Render3DUtil}</li>
     *   <li>Публикует {@link WorldRenderEvent} через eventBus</li>
     *   <li>Флашит 3D render-очереди (onWorldRender)</li>
     * </ol>
     */
    @Inject(
        method = "renderWorld",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/client/render/GameRenderer;renderHand:Z",
            opcode = 180,
            ordinal = 0
        )
    )
    public void holo$hookWorldRender(RenderTickCounter tickCounter, CallbackInfo ci,
            @Local(ordinal = 2) Matrix4f matrix4f) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return;

        // 1:1: создаём MatrixStack из view-матрицы с переносом в camera origin
        MatrixStack matrixStack = new MatrixStack();
        matrixStack.multiplyPositionMatrix(matrix4f);
        matrixStack.translate(this.client.getEntityRenderDispatcher().camera.getPos().negate());

        // 1:1: сохраняем матрицы для 3D rendering
        Render3DUtil.setLastProjMat(RenderSystem.getProjectionMatrix());
        Render3DUtil.setLastWorldSpaceMatrix(matrixStack.peek());

        // 1:1: публикуем событие
        core.events().publish(new WorldRenderEvent(matrixStack, tickCounter.getTickDelta(false)));

        // 1:1: флашим 3D render-очереди
        Render3DUtil.onWorldRender();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPER — получение настроек из ServiceRegistry
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает настройки AspectRatio из ServiceRegistry.
     *
     * @return настройки или null если недоступны
     */
    @Unique
    private static AspectRatioSettings holo$getAspectRatioSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return null;
        }
        Optional<AspectRatioSettings> opt = core.services().get(AspectRatioSettings.class);
        return opt.orElse(null);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ASPECT RATIO — подмена матрицы проекции
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Перехватывает {@code getBasicProjectionMatrix} и подменяет матрицу проекции
     * с кастомным aspect ratio.
     *
     * <p>1:1 с оригинальным {@code getBasicProjectionMatrixHook}:
     * строит новую матрицу через {@code Matrix4f.setPerspective(fov, factor, near, far)},
     * с учётом zoom-трансформации.</p>
     */
    @Inject(
        method = "getBasicProjectionMatrix",
        at = @At("TAIL"),
        cancellable = true
    )
    public void holo$getBasicProjectionMatrixHook(float fovDegrees, CallbackInfoReturnable<Matrix4f> cir) {
        AspectRatioSettings settings = holo$getAspectRatioSettings();
        if (settings == null || !settings.isEnabled()) {
            return;
        }

        // 1:1: создаём новую матрицу проекции с кастомным ratio
        MatrixStack matrixStack = new MatrixStack();
        matrixStack.peek().getPositionMatrix().identity();

        float factor = settings.getRatio();

        // 1:1: применяем zoom-трансформацию если нужно
        if (this.zoom != 1.0F) {
            matrixStack.translate(this.zoomX, -this.zoomY, 0.0F);
            matrixStack.scale(this.zoom, this.zoom, 1.0F);
        }

        // 1:1: перспективная матрица с кастомным aspect ratio
        matrixStack.peek()
            .getPositionMatrix()
            .mul(new Matrix4f().setPerspective(
                (float) (fovDegrees * (Math.PI / 180.0)),
                factor,
                0.05F,
                this.viewDistance * 4.0F
            ));

        cir.setReturnValue(matrixStack.peek().getPositionMatrix());
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // TOTEM POP — кастомный масштаб и прозрачность анимации тотема (F025)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Применяет кастомный масштаб и прозрачность к анимации тотема.
     *
     * <p>1:1 с оригинальным {@code GameRendererMixin.afterTranslateInject}:</p>
     * <pre>
     * matrices.scale(totemSize, totemSize, totemSize)
     * RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, totemAlpha)
     * </pre>
     *
     * <p>Инжектируется ПОСЛЕ первого translate-вызова внутри {@code renderFloatingItem},
     * чтобы scale/alpha применились к уже правильно позиционированному item.</p>
     */
    @Inject(
        method = "renderFloatingItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V",
            ordinal = 0,
            shift = At.Shift.AFTER
        )
    )
    private void holo$applyTotemScale(DrawContext context, float tickDelta, CallbackInfo ci) {
        TotemPopSettings settings = holo$getTotemPopSettings();
        if (settings == null || !settings.isEnabled()) return;

        // 1:1: matrices.scale(totemSize, totemSize, totemSize)
        MatrixStack matrices = context.getMatrices();
        float scale = settings.getTotemSize();
        matrices.scale(scale, scale, scale);

        // 1:1: RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, totemAlpha)
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, settings.getTotemAlpha());
    }

    /**
     * Сбрасывает цвет шейдера после рендера floating item тотема.
     *
     * <p>1:1 с оригинальным {@code GameRendererMixin.afterRenderFloatingItem}:</p>
     * <pre>
     * RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F)  // reset to opaque white
     * </pre>
     */
    @Inject(method = "renderFloatingItem", at = @At("TAIL"))
    private void holo$resetTotemColor(DrawContext context, float tickDelta, CallbackInfo ci) {
        TotemPopSettings settings = holo$getTotemPopSettings();
        if (settings == null || !settings.isEnabled()) return;

        // 1:1: RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F)
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HELPER — получение настроек TotemPop из ServiceRegistry
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает настройки TotemPop из ServiceRegistry.
     *
     * @return настройки или null если недоступны
     */
    @Unique
    private static TotemPopSettings holo$getTotemPopSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return null;
        return core.services().get(TotemPopSettings.class).orElse(null);
    }
}
