/**
 * TrinketFeature — физический шарик-иконка в InventoryScreen GUI.
 *
 * <p>1:1 порт {@code modules/other/Trinket.java} + {@code PhysicsIconRenderer.java}
 * из оригинального Holo_Visuals.</p>
 *
 * <h2>Архитектура:</h2>
 * <p>Рендерится через {@code MixinInventoryScreen} (inject TAIL в render/init/mouse*).
 * Физика обновляется каждый кадр внутри {@link #renderInInventory}.</p>
 *
 * <h2>Физика (1:1 PhysicsIconRenderer):</h2>
 * <ul>
 *   <li>Гравитация: {@code velocityY += gravity * weight * timeMult}</li>
 *   <li>Трение: {@code velocity *= pow(friction, timeMult)}</li>
 *   <li>Отскок от экрана и UI-прямоугольников</li>
 *   <li>Drag: mouse-захват с throw-velocity при отпускании</li>
 * </ul>
 *
 * <h2>Рендер:</h2>
 * <ul>
 *   <li>Trail — bloom.png QUADS, additive blend (ONE / ONE_MINUS_SRC_COLOR)</li>
 *   <li>Icon — {@code textures/gui/trinket/{type}.png} с ARGB-тинтом</li>
 *   <li>Particles — 2D TrinketParticle, текстуры {@code textures/gui/particles/*}</li>
 * </ul>
 *
 * <h2>Звук:</h2>
 * <p>8 типов bounce-звука, cooldown 100ms, порог velocity 2.0.</p>
 *
 * @author Kuruma (порт)
 * @since 4.0.0
 */
package Holo.Project.features.part4;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.ColorSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiColorSettingImpl;
import Holo.Project.api.feature.setting.impl.MultiSelectSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.TargetHudParticleType;
import Holo.Project.api.feature.settings.TrinketRect;
import Holo.Project.api.feature.settings.TrinketRenderService;
import Holo.Project.api.feature.settings.TrinketSettings;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class TrinketFeature implements Feature, TrinketRenderService {

    // ═══════════════════════════════════════════════════════════════════════
    // CONSTANTS (1:1 PhysicsIconRenderer)
    // ═══════════════════════════════════════════════════════════════════════

    /** Целевое время кадра (60 fps) в миллисекундах. */
    private static final float TARGET_FRAME_TIME   = 16.67f;
    /** Cooldown между bounce-звуками (мс). */
    private static final long  BOUNCE_SOUND_COOLDOWN = 100L;
    /** Интервал сохранения trail-кадров (мс). */
    private static final long  TRAIL_SAVE_INTERVAL  = 16L;
    /** Минимальная скорость для звука и отскока. */
    private static final float MIN_BOUNCE_SPEED     = 2.0f;
    /** Порог остановки (below → velocity → 0). */
    private static final float REST_THRESHOLD       = 0.5f;
    /** Максимальная скорость после броска. */
    private static final float MAX_THROW_SPEED      = 25.0f;
    /** Количество записей позиции для throw-velocity (drag history). */
    private static final int   DRAG_HISTORY_SIZE    = 6;

    private static final String NS_CORE = "holo_core";
    private static final Identifier BLOOM_TEX =
        Identifier.of(NS_CORE, "textures/gui/particles/bloom/bloom.png");

    // ═══════════════════════════════════════════════════════════════════════
    // PHYSICS STATE (1:1 PhysicsIconRenderer fields)
    // ═══════════════════════════════════════════════════════════════════════

    private float posX         = 100.0f;
    private float posY         = 100.0f;
    private float velocityX    = 3.0f;
    private float velocityY    = 2.0f;
    private boolean isDragging = false;
    private float dragOffsetX  = 0.0f;
    private float dragOffsetY  = 0.0f;
    private int   screenW      = 800;
    private int   screenH      = 600;
    private long  lastUpdateTime = 0L;

    // ═══════════════════════════════════════════════════════════════════════
    // TRAIL STATE
    // ═══════════════════════════════════════════════════════════════════════

    /** Кольцевой буфер trail-кадров. */
    private final ArrayDeque<TrailFrame> trailFrames = new ArrayDeque<>();
    private long lastTrailSave = 0L;

    // ═══════════════════════════════════════════════════════════════════════
    // PARTICLE STATE
    // ═══════════════════════════════════════════════════════════════════════

    private final List<TrinketParticle> particles = new ArrayList<>(128);
    private final Random rng = new Random();

    // ═══════════════════════════════════════════════════════════════════════
    // SOUND STATE
    // ═══════════════════════════════════════════════════════════════════════

    private long lastBounceSound = 0L;

    // ═══════════════════════════════════════════════════════════════════════
    // DRAG HISTORY (for throw velocity)
    // ═══════════════════════════════════════════════════════════════════════

    private final ArrayDeque<PositionRecord> dragHistory = new ArrayDeque<>(DRAG_HISTORY_SIZE);

    // ═══════════════════════════════════════════════════════════════════════
    // UI COLLISION
    // ═══════════════════════════════════════════════════════════════════════

    /** Список UI-прямоугольников для коллизии (обновляется каждый кадр из миксина). */
    private volatile List<TrinketRect> uiRects = List.of();

    // ═══════════════════════════════════════════════════════════════════════
    // SETTINGS
    // ═══════════════════════════════════════════════════════════════════════

    private final TrinketFeatureSettings settings = new TrinketFeatureSettings();

    // ═══════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════

    @Override @NotNull public String          id()          { return "trinket"; }
    @Override @NotNull public String          displayName() { return "Trinket"; }
    @Override @NotNull public String          description() { return "Physics ball icon that bounces inside your inventory"; }
    @Override @NotNull public FeatureCategory category()    { return FeatureCategory.OTHER; }
    @Override @NotNull public FeatureSettings settings()    { return settings; }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        ctx.services().register(TrinketSettings.class, settings);
        ctx.services().register(TrinketRenderService.class, this);
    }

    /** Trinket не рендерится через onRender — только через MixinInventoryScreen. */
    @Override
    public void onRender(@NotNull Holo.Project.api.feature.context.RenderContext ctx) {
        // Намеренно пусто: рендер через MixinInventoryScreen.holo$renderTrinket()
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PUBLIC API (called by MixinInventoryScreen)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Обновляет размер экрана при открытии инвентаря.
     * 1:1: SurvivalInventoryMixin init TAIL.
     */
    @Override
    public void updateScreenSize(int width, int height) {
        screenW = width;
        screenH = height;
        // Сброс позиции к центру если была за пределами
        posX = Math.min(posX, screenW - settings.iconSize() / 2.0f);
        posY = Math.min(posY, screenH - settings.iconSize() / 2.0f);
        posX = Math.max(posX, settings.iconSize() / 2.0f);
        posY = Math.max(posY, settings.iconSize() / 2.0f);
    }

    /**
     * Устанавливает UI-прямоугольники для коллизии.
     * 1:1: SurvivalInventoryMixin setUIRectangles.
     */
    @Override
    public void setUIRects(@NotNull List<TrinketRect> rects) {
        this.uiRects = rects;
    }

    /**
     * Основной метод рендера — вызывается из MixinInventoryScreen.
     * 1:1: PhysicsIconRenderer.render().
     *
     * @param context DrawContext
     * @param mouseX  позиция мыши X
     * @param mouseY  позиция мыши Y
     * @param delta   tick delta
     */
    @Override
    public void renderInInventory(@NotNull DrawContext context,
                                  int mouseX, int mouseY, float delta) {
        if (!settings.isEnabled()) return;

        long now         = System.currentTimeMillis();
        float timeMult   = lastUpdateTime == 0L
                           ? 1.0f
                           : (now - lastUpdateTime) / TARGET_FRAME_TIME;
        timeMult         = Math.min(timeMult, 3.0f); // cap at 3× to avoid jumps
        lastUpdateTime   = now;

        // ── Physics or drag ──────────────────────────────────────────────
        if (isDragging) {
            float targetX = mouseX - dragOffsetX;
            float targetY = mouseY - dragOffsetY;
            velocityX = (targetX - posX);
            velocityY = (targetY - posY);
            posX = targetX;
            posY = targetY;
            // Record drag history for throw
            if (dragHistory.size() >= DRAG_HISTORY_SIZE) dragHistory.pollFirst();
            dragHistory.addLast(new PositionRecord(posX, posY, now));
        } else {
            updatePhysics(timeMult);
        }

        // ── Save trail frame ─────────────────────────────────────────────
        if (settings.enableTrail() && (now - lastTrailSave) >= TRAIL_SAVE_INTERVAL) {
            int maxFrames = Math.max(1, (int) settings.trailLength());
            trailFrames.addLast(new TrailFrame(posX, posY, now));
            while (trailFrames.size() > maxFrames) trailFrames.pollFirst();
            lastTrailSave = now;
        }

        // ── Update particles ─────────────────────────────────────────────
        particles.removeIf(p -> !p.update());

        int accentColor = getClientColor();

        // ── Render order: particles → trail → icon ───────────────────────
        renderParticles(context);
        if (settings.enableTrail()) renderTrail(context, accentColor);
        renderIcon(context, accentColor);
    }

    /**
     * Обработка нажатия мыши.
     * 1:1: PhysicsIconRenderer.handleMouseClick.
     */
    @Override
    public void handleMouseClick(double mouseX, double mouseY, int button) {
        if (!settings.isEnabled() || button != 0) return;
        float half = settings.iconSize() / 2.0f;
        float dist = (float) Math.sqrt(
            Math.pow(mouseX - posX, 2) + Math.pow(mouseY - posY, 2));
        if (dist <= half + 4.0f) {
            isDragging    = true;
            dragOffsetX   = (float)(mouseX - posX);
            dragOffsetY   = (float)(mouseY - posY);
            velocityX     = 0;
            velocityY     = 0;
            dragHistory.clear();
            dragHistory.addLast(new PositionRecord(posX, posY, System.currentTimeMillis()));
        }
    }

    /**
     * Обработка отпускания мыши.
     * 1:1: PhysicsIconRenderer.handleMouseRelease — throw velocity из истории.
     */
    @Override
    public void handleMouseRelease(double mouseX, double mouseY, int button) {
        if (button != 0 || !isDragging) return;
        isDragging = false;

        // Рассчитываем throw-velocity из истории позиций
        if (dragHistory.size() >= 2) {
            PositionRecord oldest = dragHistory.peekFirst();
            PositionRecord newest = dragHistory.peekLast();
            if (oldest != null && newest != null) {
                long dt = newest.timestamp() - oldest.timestamp();
                if (dt > 0) {
                    float throwX = (newest.x() - oldest.x()) / dt * TARGET_FRAME_TIME;
                    float throwY = (newest.y() - oldest.y()) / dt * TARGET_FRAME_TIME;
                    float speed  = (float) Math.sqrt(throwX * throwX + throwY * throwY);
                    if (speed > MAX_THROW_SPEED) {
                        float scale  = MAX_THROW_SPEED / speed;
                        throwX *= scale;
                        throwY *= scale;
                    }
                    velocityX = throwX;
                    velocityY = throwY;
                }
            }
        }
        dragHistory.clear();
    }

    /**
     * Обработка перетаскивания мыши.
     * 1:1: PhysicsIconRenderer.handleMouseDrag.
     */
    @Override
    public void handleMouseDrag(double mouseX, double mouseY, int button,
                                double deltaX, double deltaY) {
        // Позиция обновляется в renderInInventory когда isDragging=true
    }

    /**
     * Проверяет, находится ли курсор над иконкой.
     * 1:1: PhysicsIconRenderer.isMouseOver.
     *
     * @return true если курсор в пределах иконки (радиус + 4 пикселя)
     */
    @Override
    public boolean isMouseOver(double mouseX, double mouseY) {
        if (!settings.isEnabled()) return false;
        float half = settings.iconSize() / 2.0f + 4.0f;
        float dx   = (float)(mouseX - posX);
        float dy   = (float)(mouseY - posY);
        return dx * dx + dy * dy <= half * half;
    }

    /**
     * Быстрая проверка включена ли фича.
     *
     * @return true если фича активна
     */
    @Override
    public boolean isActive() {
        return settings.isEnabled();
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PHYSICS (1:1 PhysicsIconRenderer.updatePhysics)
    // ═══════════════════════════════════════════════════════════════════════

    private void updatePhysics(float timeMult) {
        float gravity       = settings.gravity();
        float weight        = settings.weight();
        float friction      = settings.friction();
        float bounce        = settings.bounce();
        float groundFric    = settings.groundFriction();
        float half          = settings.iconSize() / 2.0f;

        // Apply gravity
        velocityY += gravity * weight * timeMult;

        // Apply air friction (exponential: friction^timeMult ≈ 1 - (1-friction)*timeMult for small t)
        float frictionFactor = (float) Math.pow(friction, timeMult);
        velocityX *= frictionFactor;
        velocityY *= frictionFactor;

        // Move
        posX += velocityX * timeMult;
        posY += velocityY * timeMult;

        // ── Boundary collisions ──────────────────────────────────────────
        boolean bounced = false;

        // Left
        if (posX - half < 0) {
            posX = half;
            float speed = Math.abs(velocityX);
            velocityX = speed * bounce;
            if (speed > MIN_BOUNCE_SPEED) bounced = true;
        }
        // Right
        if (posX + half > screenW) {
            posX = screenW - half;
            float speed = Math.abs(velocityX);
            velocityX = -speed * bounce;
            if (speed > MIN_BOUNCE_SPEED) bounced = true;
        }
        // Top
        if (posY - half < 0) {
            posY = half;
            float speed = Math.abs(velocityY);
            velocityY = speed * bounce;
            if (speed > MIN_BOUNCE_SPEED) bounced = true;
        }
        // Bottom (ground) — apply groundFriction on X when touching floor
        if (posY + half > screenH) {
            posY = screenH - half;
            float speed = Math.abs(velocityY);
            velocityY = -speed * bounce;
            velocityX *= groundFric;
            if (speed > MIN_BOUNCE_SPEED) bounced = true;
        }

        // ── UI rect collisions ───────────────────────────────────────────
        for (TrinketRect rect : uiRects) {
            if (bounceFromRect(rect, half, bounce, groundFric)) bounced = true;
        }

        // ── Rest threshold ────────────────────────────────────────────────
        if (Math.abs(velocityX) < REST_THRESHOLD) velocityX = 0;
        if (Math.abs(velocityY) < REST_THRESHOLD) velocityY = 0;

        // ── Bounce effects ────────────────────────────────────────────────
        if (bounced) {
            float speed = (float) Math.sqrt(velocityX * velocityX + velocityY * velocityY);
            if (settings.enableParticles()) spawnBounceParticles(posX, posY);
            playBounceSound(speed);
        }
    }

    /**
     * Отскок от UI-прямоугольника.
     * 1:1: PhysicsIconRenderer.bounceFromRect.
     *
     * @return true если произошёл отскок
     */
    private boolean bounceFromRect(@NotNull TrinketRect rect, float half,
                                   float bounce, float groundFric) {
        float bLeft   = posX - half;
        float bRight  = posX + half;
        float bTop    = posY - half;
        float bBottom = posY + half;

        float rLeft   = rect.x();
        float rRight  = rect.x() + rect.width();
        float rTop    = rect.y();
        float rBottom = rect.y() + rect.height();

        // AABB overlap check
        if (bRight < rLeft || bLeft > rRight || bBottom < rTop || bTop > rBottom) {
            return false;
        }

        // Determine minimum overlap axis
        float overlapLeft   = bRight - rLeft;
        float overlapRight  = rRight - bLeft;
        float overlapTop    = bBottom - rTop;
        float overlapBottom = rBottom - bTop;

        float minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                                    Math.min(overlapTop, overlapBottom));

        boolean bounced = false;
        float speed;

        if (minOverlap == overlapLeft) {
            // Ball came from left → push left, invert X
            posX = rLeft - half;
            speed = Math.abs(velocityX);
            velocityX = -speed * bounce;
            bounced = speed > MIN_BOUNCE_SPEED;
        } else if (minOverlap == overlapRight) {
            posX = rRight + half;
            speed = Math.abs(velocityX);
            velocityX = speed * bounce;
            bounced = speed > MIN_BOUNCE_SPEED;
        } else if (minOverlap == overlapTop) {
            posY = rTop - half;
            speed = Math.abs(velocityY);
            velocityY = -speed * bounce;
            velocityX *= groundFric;
            bounced = speed > MIN_BOUNCE_SPEED;
        } else {
            posY = rBottom + half;
            speed = Math.abs(velocityY);
            velocityY = speed * bounce;
            bounced = speed > MIN_BOUNCE_SPEED;
        }
        return bounced;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // TRAIL RENDER (1:1 PhysicsIconRenderer.renderTrails)
    // ═══════════════════════════════════════════════════════════════════════

    private void renderTrail(@NotNull DrawContext context, int accentColor) {
        if (trailFrames.size() < 2) return;

        float iconSize      = settings.iconSize();
        float sizeModifier  = settings.trailSizeModifier();
        float minSpeed      = settings.minSpeed();
        int   trailRgb      = "Custom".equals(settings.trailColorMode())
                              ? settings.trailColor() : accentColor;

        // Вычислить текущую скорость
        float currentSpeed  = (float) Math.sqrt(velocityX * velocityX + velocityY * velocityY);
        float speedFactor   = Math.min(currentSpeed / Math.max(minSpeed, 0.1f), 1.0f);

        if (speedFactor < 0.01f) return;

        TrailFrame[] frames = trailFrames.toArray(new TrailFrame[0]);
        int frameCount      = frames.length;

        // Additive bloom blend
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(
            GlStateManager.SrcFactor.ONE,
            GlStateManager.DstFactor.ONE_MINUS_SRC_COLOR
        );
        RenderSystem.setShaderTexture(0, BLOOM_TEX);

        MatrixStack matrices = context.getMatrices();
        matrices.push();

        var buffer = Tessellator.getInstance()
            .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

        for (int i = 0; i < frameCount; i++) {
            float progress  = (float) i / (frameCount - 1); // 0 = oldest, 1 = newest
            float sizePx    = iconSize * (1.0f - progress * 0.66f) * speedFactor * sizeModifier + 10.0f;
            float alpha     = (1.0f - progress) * speedFactor * 0.8f;
            if (alpha <= 0.01f) continue;

            int color = applyAlpha(trailRgb, alpha);

            float x = frames[i].x();
            float y = frames[i].y();
            float half = sizePx / 2.0f;

            var mat = matrices.peek().getPositionMatrix();
            buffer.vertex(mat, x - half, y - half, 0).texture(0, 0).color(color);
            buffer.vertex(mat, x - half, y + half, 0).texture(0, 1).color(color);
            buffer.vertex(mat, x + half, y + half, 0).texture(1, 1).color(color);
            buffer.vertex(mat, x + half, y - half, 0).texture(1, 0).color(color);
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        matrices.pop();

        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
    }

    // ═══════════════════════════════════════════════════════════════════════
    // ICON RENDER (1:1 PhysicsIconRenderer.renderIcon)
    // ═══════════════════════════════════════════════════════════════════════

    private void renderIcon(@NotNull DrawContext context, int accentColor) {
        float size = settings.iconSize();
        int   iconX = (int)(posX - size / 2.0f);
        int   iconY = (int)(posY - size / 2.0f);
        int   iconW = (int) size;
        int   iconH = (int) size;

        int tint = "Custom".equals(settings.iconColorMode())
                   ? settings.iconColor() : accentColor;

        Identifier iconTex = getIconTexture(settings.iconType());

        context.drawTexture(
            RenderLayer::getGuiTextured,
            iconTex,
            iconX, iconY,
            0.0f, 0.0f,
            iconW, iconH,
            iconW, iconH,
            tint
        );
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PARTICLE RENDER (1:1 TargetHudParticle render pipeline)
    // ═══════════════════════════════════════════════════════════════════════

    private void renderParticles(@NotNull DrawContext context) {
        if (particles.isEmpty()) return;

        MatrixStack matrices = context.getMatrices();
        matrices.push();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        Identifier currentTex = null;

        for (TrinketParticle p : particles) {
            if (p.isDead()) continue;
            if (p.texture == null) {
                // CUBE/PYRAMID: draw colored rect via DrawContext (no texture)
                int color = applyAlpha(p.color, p.cachedAlpha);
                float half = p.size / 2.0f;
                context.fill((int)(p.x - half), (int)(p.y - half),
                              (int)(p.x + half), (int)(p.y + half),
                              color);
                continue;
            }

            // Switch texture if needed
            if (!p.texture.equals(currentTex)) {
                if (currentTex != null) {
                    // flush current batch - not needed since we use immediate tessellator
                }
                currentTex = p.texture;
                RenderSystem.setShaderTexture(0, currentTex);
            }

            float half = p.size / 2.0f;
            int   color = applyAlpha(p.color, p.cachedAlpha);

            // Render textured quad with rotation
            matrices.push();
            matrices.translate(p.x, p.y, 0);
            matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(p.rotation));

            var mat    = matrices.peek().getPositionMatrix();
            var buffer = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

            buffer.vertex(mat, -half, -half, 0).texture(0, 0).color(color);
            buffer.vertex(mat, -half,  half, 0).texture(0, 1).color(color);
            buffer.vertex(mat,  half,  half, 0).texture(1, 1).color(color);
            buffer.vertex(mat,  half, -half, 0).texture(1, 0).color(color);

            BufferRenderer.drawWithGlobalProgram(buffer.end());
            matrices.pop();
        }

        // NETWORK2D — draw lines between nearby particles of type NETWORK2D
        renderNetwork2D(matrices);

        RenderSystem.disableBlend();
        matrices.pop();
    }

    /**
     * Рисует Network2D линии между частицами (MVP: Tessellator LINES).
     */
    private void renderNetwork2D(@NotNull MatrixStack matrices) {
        float linkDist  = settings.linkDistance();
        int   maxLinks  = settings.maxLinks();

        List<TrinketParticle> netParticles = new ArrayList<>();
        for (TrinketParticle p : particles) {
            if (p.type == TargetHudParticleType.NETWORK2D && !p.isDead()) {
                netParticles.add(p);
            }
        }
        if (netParticles.size() < 2) return;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        var mat    = matrices.peek().getPositionMatrix();
        var buffer = Tessellator.getInstance()
            .begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);

        for (int i = 0; i < netParticles.size(); i++) {
            TrinketParticle a   = netParticles.get(i);
            int   linksDrawn    = 0;
            for (int j = i + 1; j < netParticles.size() && linksDrawn < maxLinks; j++) {
                TrinketParticle b = netParticles.get(j);
                float dx          = a.x - b.x;
                float dy          = a.y - b.y;
                float dist        = (float) Math.sqrt(dx * dx + dy * dy);
                if (dist > linkDist) continue;

                float alpha = (1.0f - dist / linkDist) * Math.min(a.cachedAlpha, b.cachedAlpha);
                int colorA  = applyAlpha(a.color, alpha);
                int colorB  = applyAlpha(b.color, alpha);

                buffer.vertex(mat, a.x, a.y, 0).color(colorA);
                buffer.vertex(mat, b.x, b.y, 0).color(colorB);
                linksDrawn++;
            }
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PARTICLE SPAWN (1:1 PhysicsIconRenderer.spawnBounceParticles)
    // ═══════════════════════════════════════════════════════════════════════

    private void spawnBounceParticles(float x, float y) {
        Set<TargetHudParticleType> modes = settings.particleMode();
        if (modes.isEmpty()) return;

        int   count     = settings.particleCount();
        float size      = settings.particleSize();
        float speed     = settings.particleSpeed();
        float maxRadius = settings.particleMaxRadius();
        float lifetime  = settings.particleLifetime();

        int accentColor       = getClientColor();
        int[] resolvedColors  = settings.resolvedParticleColors(accentColor);
        String colorAnimation = settings.particleColorAnimation();
        long   timeMs         = System.currentTimeMillis();

        // Collect available particle types from multi-select
        TargetHudParticleType[] typeArr = modes.toArray(new TargetHudParticleType[0]);

        for (int i = 0; i < count; i++) {
            TargetHudParticleType type = typeArr[rng.nextInt(typeArr.length)];

            // Color determination (1:1 PhysicsIconRenderer.getParticleColor)
            int pColor;
            if ("Custom".equals(settings.particleColorMode())) {
                if ("Vertex".equals(colorAnimation)) {
                    pColor = resolvedColors[i % resolvedColors.length];
                } else { // Wave
                    float timeProgress = (float)((timeMs / 10L) % (resolvedColors.length * 360L)) / 360.0f;
                    int idx1 = (int) Math.floor(timeProgress) % resolvedColors.length;
                    int idx2 = (idx1 + 1) % resolvedColors.length;
                    float lerp = timeProgress - (int) Math.floor(timeProgress);
                    pColor = lerpColor(resolvedColors[idx1], resolvedColors[idx2], lerp);
                }
            } else {
                pColor = accentColor;
            }

            particles.add(new TrinketParticle(x, y, type, pColor,
                speed, size, lifetime, maxRadius, rng));
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SOUND (1:1 PhysicsIconRenderer.handleBounceSound)
    // ═══════════════════════════════════════════════════════════════════════

    private void playBounceSound(float speed) {
        long now = System.currentTimeMillis();
        if (now - lastBounceSound < BOUNCE_SOUND_COOLDOWN) return;
        if (speed < MIN_BOUNCE_SPEED) return;

        float volume = settings.soundVolume();
        if (volume <= 0.0f) return;

        Identifier soundId = soundIdFor(settings.soundType());
        SoundEvent  event  = Registries.SOUND_EVENT.get(soundId);
        if (event == null) return;

        lastBounceSound = now;
        float pitch = 0.8f + rng.nextFloat() * 0.4f; // slight pitch variation
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world != null) {
            mc.getSoundManager().play(PositionedSoundInstance.master(event, pitch, volume));
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════════════

    /** Возвращает Identifier иконки по названию типа. */
    @NotNull
    private static Identifier getIconTexture(@NotNull String iconType) {
        String name = switch (iconType) {
            case "Ball"     -> "ball";
            case "Banana"   -> "banana";
            case "Cat"      -> "cat";
            case "Donut"    -> "donut";
            case "Flame"    -> "flame";
            case "Flower"   -> "flower";
            case "Gem"      -> "gem";
            case "Ghost"    -> "ghost";
            case "MCTiers"  -> "mctiers";
            default         -> "atom";  // Atom
        };
        return Identifier.of(NS_CORE, "textures/gui/trinket/" + name + ".png");
    }

    /** Маппинг soundType → SoundEvent Identifier. */
    @NotNull
    private static Identifier soundIdFor(@NotNull String soundType) {
        return Identifier.of(NS_CORE, switch (soundType) {
            case "8Bit"      -> "8bit";
            case "Glass"     -> "glass";
            case "DrumBass"  -> "drum_bass";
            case "AimBooster"-> "aimbooster_hit";
            case "Plastic"   -> "plastic_ball";
            case "Blip"      -> "blip";
            case "Pop"       -> "pop";
            default          -> "trinket_hit"; // Default
        });
    }

    /** Получает текущий цвет темы клиента. */
    private static int getClientColor() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return 0xFFFFFFFF;
        return core.services()
            .get(ThemeColorService.class)
            .map(tcs -> tcs.getClientColor(ThemeType.HUD, "theme1"))
            .orElse(0xFFFFFFFF);
    }

    /** Применяет alpha (0..1) к ARGB цвету. */
    private static int applyAlpha(int argb, float alpha) {
        int a = Math.min(255, (int)((argb >>> 24) * alpha));
        return (a << 24) | (argb & 0x00FFFFFF);
    }

    /** Линейная интерполяция двух ARGB цветов. */
    private static int lerpColor(int a, int b, float t) {
        int ar = (a >> 16) & 0xFF, ag = (a >> 8) & 0xFF, ab = a & 0xFF, aa = (a >> 24) & 0xFF;
        int br = (b >> 16) & 0xFF, bg = (b >> 8) & 0xFF, bb = b & 0xFF, ba = (b >> 24) & 0xFF;
        int r  = (int)(ar + (br - ar) * t);
        int g  = (int)(ag + (bg - ag) * t);
        int bl = (int)(ab + (bb - ab) * t);
        int al = (int)(aa + (ba - aa) * t);
        return (al << 24) | (r << 16) | (g << 8) | bl;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // INNER RECORDS
    // ═══════════════════════════════════════════════════════════════════════

    /** Trail frame — позиция шарика в момент времени. */
    public record TrailFrame(float x, float y, long timestamp) {}

    /** Позиция для расчёта throw-velocity при drag. */
    private record PositionRecord(float x, float y, long timestamp) {}

    // ═══════════════════════════════════════════════════════════════════════
    // SETTINGS INNER CLASS
    // ═══════════════════════════════════════════════════════════════════════

    private static final class TrinketFeatureSettings
            extends AbstractFeatureSettings
            implements TrinketSettings {

        // ── Physics ─────────────────────────────────────────────────────────
        private final FloatSettingImpl gravity;
        private final FloatSettingImpl weight;
        private final FloatSettingImpl friction;
        private final FloatSettingImpl bounce;
        private final FloatSettingImpl groundFriction;

        // ── Trail ────────────────────────────────────────────────────────────
        private final BooleanSettingImpl        enableTrail;
        private final SelectSettingImpl<String> trailColorMode;
        private final ColorSettingImpl          trailColor;
        private final FloatSettingImpl          minSpeed;
        private final FloatSettingImpl          trailLength;
        private final FloatSettingImpl          trailSizeModifier;

        // ── Appearance ───────────────────────────────────────────────────────
        private final SelectSettingImpl<String> iconType;
        private final SelectSettingImpl<String> iconColorMode;
        private final ColorSettingImpl          iconColor;
        private final FloatSettingImpl          iconSize;

        // ── Sound ────────────────────────────────────────────────────────────
        private final SelectSettingImpl<String> soundType;
        private final FloatSettingImpl          soundVolume;

        // ── Particles ────────────────────────────────────────────────────────
        private final BooleanSettingImpl                      enableParticles;
        private final MultiSelectSettingImpl<TargetHudParticleType> particleMode;
        private final FloatSettingImpl                        particleCount;
        private final FloatSettingImpl                        particleSize;
        private final FloatSettingImpl                        particleSpeed;
        private final FloatSettingImpl                        particleMaxRadius;
        private final FloatSettingImpl                        particleLifetime;

        // ── ParticleColor ─────────────────────────────────────────────────────
        private final SelectSettingImpl<String> particleColorMode;
        private final SelectSettingImpl<String> particleColorCount;
        private final MultiColorSettingImpl     particleColors;
        private final SelectSettingImpl<String> particleColorAnimation;

        // ── Network ───────────────────────────────────────────────────────────
        private final FloatSettingImpl linkDistance;
        private final FloatSettingImpl maxLinks;

        TrinketFeatureSettings() {

            // ── Physics ────────────────────────────────────────────────────────
            this.gravity       = register(new FloatSettingImpl("gravity",       "Gravity",        0.5f, 0.0f, 2.0f));
            this.weight        = register(new FloatSettingImpl("weight",        "Weight",         1.0f, 0.0f, 1.5f));
            this.friction      = register(new FloatSettingImpl("friction",      "Friction",       0.98f, 0.8f, 1.0f));
            this.bounce        = register(new FloatSettingImpl("bounce",        "Bounce",         0.7f, 0.0f, 1.0f));
            this.groundFriction= register(new FloatSettingImpl("ground_friction","Ground Friction",0.9f, 0.7f, 1.0f));

            // ── Trail ──────────────────────────────────────────────────────────
            this.enableTrail = register(new BooleanSettingImpl("enable_trail", "Enable Trail", true));
            this.trailColorMode = register(new SelectSettingImpl<>(
                "trail_color_mode", "Trail Color Mode", null,
                "Sync", List.of("Sync", "Custom")
            ));
            this.trailColor = register(new ColorSettingImpl(
                "trail_color", "Trail Color", null, 0xFFFFFFFF, false
            ));
            this.trailColor.visibleWhen(() ->
                enableTrail.value() && "Custom".equals(trailColorMode.value())
            );
            this.minSpeed = register(new FloatSettingImpl("min_speed", "Min Speed", 0.5f, 0.1f, 5.0f));
            this.trailLength = register(new FloatSettingImpl("trail_length", "Trail Length", 15.0f, 5.0f, 30.0f));
            this.trailSizeModifier = register(new FloatSettingImpl("trail_size_modifier", "Trail Size", 1.0f, 0.5f, 2.0f));
            // Make trail settings visible only when trail enabled
            this.trailColorMode.visibleWhen(() -> enableTrail.value());
            this.minSpeed.visibleWhen(() -> enableTrail.value());
            this.trailLength.visibleWhen(() -> enableTrail.value());
            this.trailSizeModifier.visibleWhen(() -> enableTrail.value());

            // ── Appearance ─────────────────────────────────────────────────────
            this.iconType = register(new SelectSettingImpl<>(
                "icon_type", "Icon Type", null,
                "Atom", List.of("Atom", "Ball", "Banana", "Cat", "Donut",
                                "Flame", "Flower", "Gem", "Ghost", "MCTiers")
            ));
            this.iconColorMode = register(new SelectSettingImpl<>(
                "icon_color_mode", "Icon Color Mode", null,
                "Sync", List.of("Sync", "Custom")
            ));
            this.iconColor = register(new ColorSettingImpl(
                "icon_color", "Icon Color", null, 0xFFFFFFFF, false
            ));
            this.iconColor.visibleWhen(() -> "Custom".equals(iconColorMode.value()));
            this.iconSize = register(new FloatSettingImpl("icon_size", "Icon Size", 16.0f, 8.0f, 32.0f));

            // ── Sound ──────────────────────────────────────────────────────────
            this.soundType = register(new SelectSettingImpl<>(
                "sound_type", "Sound Type", null,
                "Default", List.of("Default", "8Bit", "Glass", "DrumBass",
                                   "AimBooster", "Plastic", "Blip", "Pop")
            ));
            this.soundVolume = register(new FloatSettingImpl("sound_volume", "Sound Volume", 1.0f, 0.0f, 2.0f));

            // ── Particles ──────────────────────────────────────────────────────
            this.enableParticles = register(new BooleanSettingImpl("enable_particles", "Enable Particles", true));

            this.particleMode = register(new MultiSelectSettingImpl<>(
                "particle_mode", "Particle Mode", null,
                TargetHudParticleType.class,
                EnumSet.of(TargetHudParticleType.BLOOM, TargetHudParticleType.STARS)
            ));
            this.particleMode.visibleWhen(() -> enableParticles.value());

            this.particleCount    = register(new FloatSettingImpl("particle_count",     "Particle Count",    7.0f,  1.0f,  20.0f));
            this.particleSize     = register(new FloatSettingImpl("particle_size",      "Particle Size",     6.0f,  4.0f,  10.0f));
            this.particleSpeed    = register(new FloatSettingImpl("particle_speed",     "Particle Speed",    3.0f,  1.0f,  10.0f));
            this.particleMaxRadius= register(new FloatSettingImpl("particle_max_radius","Max Radius",        50.0f, 20.0f, 100.0f));
            this.particleLifetime = register(new FloatSettingImpl("particle_lifetime",  "Particle Lifetime", 2.0f,  0.5f,   5.0f));
            this.particleCount.visibleWhen(()     -> enableParticles.value());
            this.particleSize.visibleWhen(()      -> enableParticles.value());
            this.particleSpeed.visibleWhen(()     -> enableParticles.value());
            this.particleMaxRadius.visibleWhen(() -> enableParticles.value());
            this.particleLifetime.visibleWhen(()  -> enableParticles.value());

            // ── ParticleColor ──────────────────────────────────────────────────
            this.particleColorMode = register(new SelectSettingImpl<>(
                "particle_color_mode", "Color Mode", null,
                "Sync", List.of("Sync", "Custom")
            ));
            this.particleColorMode.visibleWhen(() -> enableParticles.value());

            this.particleColorCount = register(new SelectSettingImpl<>(
                "particle_color_count", "Color Count", null,
                "Solo", List.of("Solo", "Duo", "Triple", "Quartet")
            ));
            this.particleColorCount.visibleWhen(() ->
                enableParticles.value() && "Custom".equals(particleColorMode.value())
            );

            this.particleColors = register(new MultiColorSettingImpl(
                "particle_colors", "Particle Colors",
                new int[]{ -1499549, -13273872, -6596170, -409301 },
                new String[]{ "Color 1", "Color 2", "Color 3", "Color 4" }
            ));
            this.particleColors.visibleWhen(() ->
                enableParticles.value() && "Custom".equals(particleColorMode.value())
            );

            this.particleColorAnimation = register(new SelectSettingImpl<>(
                "particle_color_animation", "Color Animation", null,
                "Wave", List.of("Wave", "Vertex")
            ));
            this.particleColorAnimation.visibleWhen(() ->
                enableParticles.value() && "Custom".equals(particleColorMode.value())
            );

            // ── Network ────────────────────────────────────────────────────────
            this.linkDistance = register(new FloatSettingImpl("link_distance", "Link Distance", 50.0f, 10.0f, 150.0f));
            this.maxLinks     = register(new FloatSettingImpl("max_links",     "Max Links",      3.0f,  1.0f,  10.0f));
            this.linkDistance.visibleWhen(() ->
                enableParticles.value() && particleMode.value().contains(TargetHudParticleType.NETWORK2D)
            );
            this.maxLinks.visibleWhen(() ->
                enableParticles.value() && particleMode.value().contains(TargetHudParticleType.NETWORK2D)
            );

            // ── Groups (1:1 с оригиналом Trinket.java) ─────────────────────────
            register(new GroupSettingImpl(
                "physics_group", "Physics", false, false,
                List.of(gravity, weight, friction, bounce, groundFriction)
            ));
            register(new GroupSettingImpl(
                "trail_group", "Trail", false, false,
                List.of(enableTrail, trailColorMode, trailColor, minSpeed, trailLength, trailSizeModifier)
            ));
            register(new GroupSettingImpl(
                "appearance_group", "Appearance", false, false,
                List.of(iconType, iconColorMode, iconColor, iconSize)
            ));
            register(new GroupSettingImpl(
                "sound_group", "Sound", false, false,
                List.of(soundType, soundVolume)
            ));
            register(new GroupSettingImpl(
                "particles_group", "Particles", false, false,
                List.of(enableParticles, particleMode, particleCount, particleSize,
                        particleSpeed, particleMaxRadius, particleLifetime)
            ));
            register(new GroupSettingImpl(
                "particle_color_group", "Particle Colors", false, false,
                List.of(particleColorMode, particleColorCount, particleColors, particleColorAnimation)
            )).visibleWhen(() -> enableParticles.value());
            register(new GroupSettingImpl(
                "network_group", "Network", false, false,
                List.of(linkDistance, maxLinks)
            )).visibleWhen(() ->
                enableParticles.value() && particleMode.value().contains(TargetHudParticleType.NETWORK2D)
            );
        }

        // ── TrinketSettings getters ─────────────────────────────────────────────

        @Override public boolean isEnabled()          { return enabled().value(); }

        // Physics
        @Override public float gravity()              { return gravity.value(); }
        @Override public float weight()               { return weight.value(); }
        @Override public float friction()             { return friction.value(); }
        @Override public float bounce()               { return bounce.value(); }
        @Override public float groundFriction()       { return groundFriction.value(); }

        // Trail
        @Override public boolean enableTrail()        { return enableTrail.value(); }
        @Override @NotNull public String trailColorMode() { return trailColorMode.value(); }
        @Override public int trailColor()             { return trailColor.value(); }
        @Override public float minSpeed()             { return minSpeed.value(); }
        @Override public float trailLength()          { return trailLength.value(); }
        @Override public float trailSizeModifier()    { return trailSizeModifier.value(); }

        // Appearance
        @Override @NotNull public String iconType()   { return iconType.value(); }
        @Override @NotNull public String iconColorMode() { return iconColorMode.value(); }
        @Override public int iconColor()              { return iconColor.value(); }
        @Override public float iconSize()             { return iconSize.value(); }

        // Sound
        @Override @NotNull public String soundType()  { return soundType.value(); }
        @Override public float soundVolume()          { return soundVolume.value(); }

        // Particles
        @Override public boolean enableParticles()    { return enableParticles.value(); }
        @Override @NotNull public Set<TargetHudParticleType> particleMode() { return particleMode.value(); }
        @Override public int particleCount()          { return Math.round(particleCount.value()); }
        @Override public float particleSize()         { return particleSize.value(); }
        @Override public float particleSpeed()        { return particleSpeed.value(); }
        @Override public float particleMaxRadius()    { return particleMaxRadius.value(); }
        @Override public float particleLifetime()     { return particleLifetime.value(); }

        // ParticleColor
        @Override @NotNull public String particleColorMode()  { return particleColorMode.value(); }
        @Override @NotNull public String particleColorCount() { return particleColorCount.value(); }
        @Override @NotNull public List<Integer> particleColors() { return particleColors.value(); }
        @Override @NotNull public String particleColorAnimation() { return particleColorAnimation.value(); }

        // Network
        @Override public float linkDistance()         { return linkDistance.value(); }
        @Override public int maxLinks()               { return Math.round(maxLinks.value()); }
    }
}
