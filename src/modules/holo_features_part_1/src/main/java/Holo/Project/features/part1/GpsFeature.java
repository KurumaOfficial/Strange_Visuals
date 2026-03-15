/**
 * GpsFeature — навигационный GPS-компас.
 *
 * <p>1:1 порт оригинального {@code modules/world/Gps.java}.</p>
 *
 * <h2>Функционал:</h2>
 * <ul>
 *   <li>Команда {@code /gps clear} — сброс цели</li>
 *   <li>Команда {@code /gps <x> <z>} — цель по XZ (ignoreY=true)</li>
 *   <li>Команда {@code /gps <x> <y> <z>} — цель по XYZ</li>
 *   <li>Стрелка на экране (Point / Crosshair) с анимацией расширения при беге</li>
 *   <li>Иконка на месте цели (world→screen проекция)</li>
 *   <li>Опциональный текст дистанции</li>
 *   <li>Авто-сброс цели при достижении</li>
 * </ul>
 *
 * <h2>Настройки (12 шт., 4 группы):</h2>
 * <pre>
 *   anchorType       SelectSetting ["Point","Crosshair"]    default="Point"
 *   ── arrowGroup:
 *      arrowType     SelectSetting ["Fill","Outline"]       default="Fill"
 *      arrowSize     FloatSetting  16.0 [8..32]
 *      compassRadius FloatSetting  50.0 [30..100]
 *   ── markerGroup:
 *      showBeam      BooleanSetting                         default=true
 *      markerSize    FloatSetting  16.0 [8..32]
 *   ── distanceGroup:
 *      showDistance  BooleanSetting                         default=false
 *      distancePos   SelectSetting ["Arrow","Location Icon"] default="Arrow"
 *      distTextPos   SelectSetting ["Above","Follow","Bottom"] (conditional)
 *      distanceColor ColorSetting  0xFFFFFFFF
 *   ── autoDeleteGroup:
 *      autoDelete    BooleanSetting                         default=false
 *      autoDelDist   FloatSetting  5.0 [1..10] (visible: autoDelete)
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.ColorSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.setting.impl.GroupSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.GpsSettings;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ColorUtil;
import Holo.Project.rendering.util.Render3DUtil;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector4f;

import java.util.List;

public final class GpsFeature implements Feature, GpsSettings {

    // ═══════════════════════════════════════════════════════════════════════════════
    // TEXTURE IDENTIFIERS
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final Identifier ARROW_FILL_TEX =
        Identifier.of("holo_core", "textures/gui/arrows/arrow_fill.png");
    private static final Identifier ARROW_OUTLINE_TEX =
        Identifier.of("holo_core", "textures/gui/arrows/arrow_outline.png");
    private static final Identifier LOC_ICON_TEX =
        Identifier.of("holo_core", "textures/icons/loc.png");

    // ═══════════════════════════════════════════════════════════════════════════════
    // STATE  (volatile для безопасности render / game threads)
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Текущая цель навигации или {@code null}. */
    private volatile @Nullable BlockPos targetPos = null;

    /** Игнорировать ли Y-координату (режим /gps x z). */
    private volatile boolean ignoreY = false;

    // ═══════════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ═══════════════════════════════════════════════════════════════════════════════

    private @Nullable ThemeColorService colorService = null;
    private boolean colorServiceWarned = false;

    /**
     * 1:1: {@code DecelerateAnimation(150ms).setValue(12.0)} из оригинала.
     * При беге анимация идёт ВПЕРЁД (вплоть до 12 dp), иначе — НАЗАД к 0.
     */
    private @Nullable Animation radiusAnim = null;

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS
    // ═══════════════════════════════════════════════════════════════════════════════

    private final GpsFeatureSettings settings = new GpsFeatureSettings();

    // ═══════════════════════════════════════════════════════════════════════════════
    // FEATURE INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String id()          { return "gps"; }
    @Override @NotNull public String displayName() { return "Gps"; }
    @Override @NotNull public String description() { return "Navigation compass pointing to a set target location"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.MOVEMENT; }
    @Override @NotNull public FeatureSettings settings()  { return settings; }

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        // Регистрируем как GpsSettings-сервис
        ctx.services().register(GpsSettings.class, this);

        // Получаем ThemeColorService
        colorService = ctx.services().get(ThemeColorService.class).orElse(null);
        if (colorService == null) {
            HoloLogger.warn("[GpsFeature] ThemeColorService not found — arrow will use white fallback");
        }

        // Создаём анимацию расширения компаса (1:1: DecelerateAnimation(150).setValue(12))
        AnimationFactory animFactory = ctx.services().require(AnimationFactory.class);
        radiusAnim = animFactory.decelerate(150, 12.0);

        // Регистрируем клиентскую команду /gps
        registerCommand();
    }

    /**
     * 1:1: {@code onTick(TickEvent)}.
     * Обновляет направление radiusAnim и проверяет авто-удаление цели.
     */
    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        Animation anim = radiusAnim;
        if (anim == null) return;

        MinecraftClient mc = ctx.client();
        if (mc.player == null) return;

        // 1:1: radiusAnim → FORWARDS при беге, BACKWARDS иначе
        anim.setDirection(mc.player.isSprinting() ? Direction.FORWARDS : Direction.BACKWARDS);

        // 1:1: autoDelete — сброс цели при приближении
        BlockPos pos = this.targetPos;
        if (settings.autoDelete.value() && pos != null) {
            double dx = pos.getX() - mc.player.getX();
            double dz = pos.getZ() - mc.player.getZ();
            float dist = (float) Math.sqrt(dx * dx + dz * dz);
            if (dist <= settings.autoDeleteDistance.value()) {
                this.targetPos = null;
                this.ignoreY   = false;
                mc.player.sendMessage(Text.literal("§aTarget reached!"), false);
            }
        }
    }

    /**
     * 1:1: {@code onDraw(DrawEvent)}.
     * Рисует стрелку (в первом лице) и иконку цели (в любой перспективе).
     */
    @Override
    public void onRender(@NotNull RenderContext ctx) {
        BlockPos pos = this.targetPos;
        if (pos == null) return;

        MinecraftClient mc = ctx.client();
        if (mc.player == null) return;

        MatrixStack matrices = ctx.drawContext().getMatrices();
        float tickDelta = ctx.tickDelta();

        // ── Arrow: только в first-person + HUD visible ──────────────────────────
        if (!mc.options.hudHidden
                && mc.options.getPerspective() == Perspective.FIRST_PERSON) {

            float sw     = mc.getWindow().getScaledWidth();
            float sh     = mc.getWindow().getScaledHeight();
            float size   = settings.arrowSize.value();
            float anchorX, anchorY, posY;

            if ("Point".equals(settings.anchorType.value())) {
                anchorX = sw / 2.0f;
                anchorY = sh / 4.0f;
                posY    = anchorY;
            } else { // Crosshair
                anchorX = sw / 2.0f;
                anchorY = sh / 2.0f;
                float r = settings.compassRadius.value()
                        + (radiusAnim != null ? radiusAnim.getOutputFloat() : 0f);
                posY = anchorY - r;
            }

            float yaw = getRotationToTarget(mc, tickDelta) - getInterpolatedYaw(mc, tickDelta);

            Identifier arrowTex = "Fill".equals(settings.arrowType.value())
                ? ARROW_FILL_TEX : ARROW_OUTLINE_TEX;

            int color     = getThemeColor();
            int baseColor = ColorUtil.multAlpha(ColorUtil.multDark(color, 0.4f), 0.5f);

            // GL setup
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.blendFunc(
                GlStateManager.SrcFactor.SRC_ALPHA,
                GlStateManager.DstFactor.ONE_MINUS_CONSTANT_ALPHA);
            RenderSystem.setShaderTexture(0, arrowTex);
            RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);

            // Matrix rotation around anchor
            matrices.push();
            matrices.translate(anchorX, anchorY, 0f);
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(yaw));
            matrices.translate(-anchorX, -anchorY, 0f);

            Matrix4f mat = matrices.peek().getPositionMatrix();

            // 1:1: quad с градиентом (яркий кончик, тёмное основание)
            var buf = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            buf.vertex(mat, anchorX - size / 2f, posY + size, 0f).texture(0f, 1f).color(baseColor);
            buf.vertex(mat, anchorX + size / 2f, posY + size, 0f).texture(1f, 1f).color(baseColor);
            buf.vertex(mat, anchorX + size / 2f, posY,        0f).texture(1f, 0f).color(color);
            buf.vertex(mat, anchorX - size / 2f, posY,        0f).texture(0f, 0f).color(color);
            BufferRenderer.drawWithGlobalProgram(buf.end());

            // GL cleanup
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();

            // Дистанция у стрелки
            if (settings.showDistance.value()
                    && "Arrow".equals(settings.distancePosition.value())) {
                renderDistanceOnArrow(
                    matrices, mc, tickDelta,
                    anchorX, anchorY, posY, size, yaw);
            }

            matrices.pop();
        }

        // ── Location icon: в любой перспективе ──────────────────────────────────
        if (settings.showBeam.value()) {
            renderLocationIcon(matrices, mc, tickDelta);
        }
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (radiusAnim == null) return HealthStatus.failed("AnimationFactory not available");
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // GPS SETTINGS INTERFACE
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override public boolean isEnabled()               { return settings.enabled().value(); }
    @Override public @Nullable BlockPos getTargetPos() { return targetPos; }
    @Override public boolean isIgnoreY()               { return ignoreY; }
    @Override public String getAnchorType()            { return settings.anchorType.value(); }
    @Override public String getArrowType()             { return settings.arrowType.value(); }
    @Override public float getArrowSize()              { return settings.arrowSize.value(); }
    @Override public float getCompassRadius()          { return settings.compassRadius.value(); }
    @Override public boolean isShowBeam()              { return settings.showBeam.value(); }
    @Override public float getMarkerSize()             { return settings.markerSize.value(); }
    @Override public boolean isShowDistance()          { return settings.showDistance.value(); }
    @Override public String getDistancePosition()      { return settings.distancePosition.value(); }
    @Override public String getDistanceTextPosition()  { return settings.distanceTextPosition.value(); }
    @Override public int getDistanceColor()            { return settings.distanceColor.value(); }
    @Override public boolean isAutoDelete()            { return settings.autoDelete.value(); }
    @Override public float getAutoDeleteDistance()     { return settings.autoDeleteDistance.value(); }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDERING HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * 1:1: {@code renderDistanceOnArrow()}.
     * Рисует текст дистанции рядом со стрелкой в 3 позициях.
     */
    private void renderDistanceOnArrow(
            MatrixStack matrices,
            MinecraftClient mc,
            float tickDelta,
            float anchorX, float anchorY,
            float posY, float size, float yaw) {

        float dist = getDistanceToTarget(mc, tickDelta);
        String text = String.format("%.1fm", dist);
        FontRenderer font = Fonts.getSize(15, Fonts.Type.INTER_BOLD);
        float tw = font.getStringWidth(text);
        int distColor = settings.distanceColor.value();

        if ("Point".equals(settings.anchorType.value())) {
            float textX = anchorX - tw / 2.0f;
            switch (settings.distanceTextPosition.value()) {
                case "Above" -> {
                    font.drawString(matrices, text, textX, posY - 10f, distColor);
                }
                case "Follow" -> {
                    font.drawString(matrices, text, textX, posY + size + 4f, distColor);
                }
                case "Bottom" -> {
                    // 1:1: pop ротацию, рисуем в мировых координатах, re-push
                    matrices.pop();
                    font.drawString(matrices, text, textX, posY + size + 4f, distColor);
                    matrices.push();
                    matrices.translate(anchorX, anchorY, 0f);
                    matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(yaw));
                    matrices.translate(-anchorX, -anchorY, 0f);
                }
                default -> { /* noop */ }
            }
        } else {
            // Crosshair mode — текст всегда снизу от стрелки
            float textX = anchorX - tw / 2.0f;
            font.drawString(matrices, text, textX, posY + size + 4f, distColor);
        }
    }

    /**
     * 1:1: {@code renderLocationIcon()}.
     * Проецирует мировую позицию цели на экран и рисует иконку loc.png.
     */
    private void renderLocationIcon(
            MatrixStack matrices,
            MinecraftClient mc,
            float tickDelta) {

        BlockPos pos = this.targetPos;
        if (pos == null) return;

        // 1:1: targetY в зависимости от ignoreY
        double targetY;
        if (ignoreY) {
            float yOffset = mc.player.getHeight() / 2.0f;
            targetY = MathHelper.lerp(tickDelta,
                mc.player.prevY + yOffset,
                mc.player.getY() + yOffset);
        } else {
            targetY = pos.getY() + 0.5;
        }

        Vec3d worldPos  = new Vec3d(pos.getX() + 0.5, targetY, pos.getZ() + 0.5);
        Vec3d screenPos = worldSpaceToScreenSpace(worldPos, mc);

        // depth <= 0 → за камерой
        if (screenPos.z <= 0.0) return;

        float sw     = mc.getWindow().getScaledWidth();
        float sh     = mc.getWindow().getScaledHeight();
        float margin = 100.0f;
        if (screenPos.x < -margin || screenPos.x > sw + margin
                || screenPos.y < -margin || screenPos.y > sh + margin) return;

        float iconSize = settings.markerSize.value();
        float x = (float) screenPos.x;
        float y = (float) screenPos.y;

        int color     = getThemeColor();
        int baseColor = ColorUtil.multAlpha(ColorUtil.multDark(color, 0.4f), 0.5f);

        RenderSystem.enableBlend();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.blendFunc(
            GlStateManager.SrcFactor.SRC_ALPHA,
            GlStateManager.DstFactor.ONE_MINUS_CONSTANT_ALPHA);
        RenderSystem.setShaderTexture(0, LOC_ICON_TEX);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR);

        matrices.push();
        Matrix4f mat = matrices.peek().getPositionMatrix();

        var buf = Tessellator.getInstance()
            .begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buf.vertex(mat, x - iconSize / 2f, y + iconSize, 0f).texture(0f, 1f).color(baseColor);
        buf.vertex(mat, x + iconSize / 2f, y + iconSize, 0f).texture(1f, 1f).color(baseColor);
        buf.vertex(mat, x + iconSize / 2f, y,            0f).texture(1f, 0f).color(color);
        buf.vertex(mat, x - iconSize / 2f, y,            0f).texture(0f, 0f).color(color);
        BufferRenderer.drawWithGlobalProgram(buf.end());

        matrices.pop();

        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();

        // Дистанция у иконки
        if (settings.showDistance.value()
                && "Location Icon".equals(settings.distancePosition.value())) {
            float dist = getDistanceToTarget(mc, tickDelta);
            String text = String.format("%.1fm", dist);
            FontRenderer font = Fonts.getSize(15, Fonts.Type.INTER_BOLD);
            float tw = font.getStringWidth(text);
            font.drawString(matrices, text,
                x - tw / 2f, y + iconSize + 4f,
                settings.distanceColor.value());
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // MATH HELPERS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * 1:1: {@code getRotationToTarget()} — угол atan2 от игрока к цели.
     *
     * @return углы в градусах (отрицательный atan2 для корректной ориентации компаса)
     */
    private float getRotationToTarget(MinecraftClient mc, float tickDelta) {
        double px = MathHelper.lerp(tickDelta, mc.player.prevX, mc.player.getX());
        double pz = MathHelper.lerp(tickDelta, mc.player.prevZ, mc.player.getZ());
        BlockPos pos = this.targetPos;
        if (pos == null) return 0f;
        double dx = pos.getX() - px;
        double dz = pos.getZ() - pz;
        return (float) (-(Math.atan2(dx, dz) * (180.0 / Math.PI)));
    }

    /**
     * 1:1: {@code getInterpolatedYaw()} — интерполированный yaw игрока.
     */
    private float getInterpolatedYaw(MinecraftClient mc, float tickDelta) {
        return MathHelper.lerp(tickDelta, mc.player.prevYaw, mc.player.getYaw());
    }

    /**
     * 1:1: {@code getDistanceToTarget()} — XZ-дистанция до цели с интерполяцией.
     */
    private float getDistanceToTarget(MinecraftClient mc, float tickDelta) {
        double px = MathHelper.lerp(tickDelta, mc.player.prevX, mc.player.getX());
        double pz = MathHelper.lerp(tickDelta, mc.player.prevZ, mc.player.getZ());
        BlockPos pos = this.targetPos;
        if (pos == null) return 0f;
        double dx = pos.getX() - px;
        double dz = pos.getZ() - pz;
        return (float) Math.sqrt(dx * dx + dz * dz);
    }

    /**
     * 1:1 инлайн-порт {@code ProjectionUtil.worldSpaceToScreenSpace(Vec3d)}.
     *
     * <p>Использует {@link Render3DUtil#lastWorldSpaceMatrix} и
     * {@link Render3DUtil#lastProjMat} для матричного преобразования
     * 3D-координат в 2D-координаты экрана (scaled pixels).</p>
     *
     * @param worldPos позиция в мировом пространстве
     * @param mc       MinecraftClient
     * @return {@code Vec3d(screenX, screenY, depth)} — depth ≤ 0 означает «за камерой»
     */
    private Vec3d worldSpaceToScreenSpace(Vec3d worldPos, MinecraftClient mc) {
        // Копируем матрицы — потокобезопасно
        Matrix4f worldMat = new Matrix4f(Render3DUtil.lastWorldSpaceMatrix.getPositionMatrix());
        Matrix4f projMat  = new Matrix4f(Render3DUtil.lastProjMat);

        // World position → clip space
        Vector4f pos = new Vector4f((float) worldPos.x, (float) worldPos.y, (float) worldPos.z, 1.0f);
        pos.mul(worldMat);

        Vector4f clip = new Vector4f();
        projMat.transform(pos, clip);

        // Позади камеры
        if (clip.w() <= 0f) return new Vec3d(0, 0, -1);

        // NDC → scaled screen coordinates
        float ndcX =  clip.x() / clip.w();
        float ndcY =  clip.y() / clip.w();
        float ndcZ =  clip.z() / clip.w();

        float sw = mc.getWindow().getScaledWidth();
        float sh = mc.getWindow().getScaledHeight();

        float screenX = (ndcX * 0.5f + 0.5f) * sw;
        float screenY = (1.0f - (ndcY * 0.5f + 0.5f)) * sh;

        return new Vec3d(screenX, screenY, ndcZ);
    }

    /**
     * Возвращает текущий цвет темы или белый fallback.
     * 1:1: {@code ColorUtil.getClientColor()}.
     */
    private int getThemeColor() {
        if (colorService != null) {
            return colorService.getClientColor(ThemeType.HUD, "theme1");
        }
        if (!colorServiceWarned) {
            colorServiceWarned = true;
            HoloLogger.warn("[GpsFeature] ThemeColorService unavailable — using white (0xFFFFFFFF)");
        }
        return 0xFFFFFFFF;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // COMMAND REGISTRATION
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * 1:1: {@code registerCommands()} из оригинала.
     *
     * <p>Регистрирует:</p>
     * <ul>
     *   <li>{@code /gps clear}       — сброс цели</li>
     *   <li>{@code /gps <x> <y>}     — цель XZ (второй аргумент = Z, ignoreY=true)</li>
     *   <li>{@code /gps <x> <y> <z>} — цель XYZ (ignoreY=false)</li>
     * </ul>
     */
    private void registerCommand() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(
                ClientCommandManager.literal("gps")
                    .then(ClientCommandManager.literal("clear")
                        .executes(ctx -> {
                            targetPos = null;
                            ignoreY   = false;
                            ((FabricClientCommandSource) ctx.getSource())
                                .sendFeedback(Text.literal("§aGPS cleared."));
                            return 1;
                        })
                    )
                    .then(ClientCommandManager.argument("x", IntegerArgumentType.integer())
                        .then(ClientCommandManager.argument("y", IntegerArgumentType.integer())
                            // /gps <x> <y>  → x,z mode (y is actually z)
                            .executes(ctx -> {
                                int x = IntegerArgumentType.getInteger(ctx, "x");
                                int z = IntegerArgumentType.getInteger(ctx, "y");
                                targetPos = new BlockPos(x, 0, z);
                                ignoreY   = true;
                                ((FabricClientCommandSource) ctx.getSource())
                                    .sendFeedback(Text.literal(
                                        "§aGPS set to X=" + x + " Z=" + z));
                                return 1;
                            })
                            // /gps <x> <y> <z>  → full 3D mode
                            .then(ClientCommandManager.argument("z", IntegerArgumentType.integer())
                                .executes(ctx -> {
                                    int x = IntegerArgumentType.getInteger(ctx, "x");
                                    int y = IntegerArgumentType.getInteger(ctx, "y");
                                    int z = IntegerArgumentType.getInteger(ctx, "z");
                                    targetPos = new BlockPos(x, y, z);
                                    ignoreY   = false;
                                    ((FabricClientCommandSource) ctx.getSource())
                                        .sendFeedback(Text.literal(
                                            "§aGPS set to X=" + x + " Y=" + y + " Z=" + z));
                                    return 1;
                                })
                            )
                        )
                    )
            )
        );
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SETTINGS CLASS
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Настройки GpsFeature.
     *
     * <p>1:1 с оригиналом: 12 настроек, 4 группы.</p>
     */
    public static final class GpsFeatureSettings extends AbstractFeatureSettings {

        // ── Top-level ─────────────────────────────────────────────────────────────

        /** anchorType — "Point" | "Crosshair", default="Point". */
        public final SelectSettingImpl<String> anchorType;

        // ── arrowGroup ────────────────────────────────────────────────────────────

        /** arrowType — "Fill" | "Outline", default="Fill". */
        public final SelectSettingImpl<String> arrowType;

        /** arrowSize — 16.0 px [8..32]. */
        public final FloatSettingImpl arrowSize;

        /** compassRadius — 50.0 dp [30..100], radius in Crosshair mode. */
        public final FloatSettingImpl compassRadius;

        // ── markerGroup ───────────────────────────────────────────────────────────

        /** showBeam — показывать иконку на месте цели. */
        public final BooleanSettingImpl showBeam;

        /** markerSize — 16.0 px [8..32]. */
        public final FloatSettingImpl markerSize;

        // ── distanceGroup ─────────────────────────────────────────────────────────

        /** showDistance — показывать текст дистанции. */
        public final BooleanSettingImpl showDistance;

        /** distancePosition — "Arrow" | "Location Icon". */
        public final SelectSettingImpl<String> distancePosition;

        /**
         * distanceTextPosition — "Above" | "Follow" | "Bottom".
         * Видна только когда showDistance=true, distancePosition="Arrow", anchorType="Point".
         */
        public final SelectSettingImpl<String> distanceTextPosition;

        /** distanceColor — 0xFFFFFFFF (white). */
        public final ColorSettingImpl distanceColor;

        // ── autoDeleteGroup ───────────────────────────────────────────────────────

        /** autoDelete — авто-сброс при достижении цели. */
        public final BooleanSettingImpl autoDelete;

        /** autoDeleteDistance — 5.0 blocks [1..10], visible when autoDelete=true. */
        public final FloatSettingImpl autoDeleteDistance;

        public GpsFeatureSettings() {
            // ── anchorType ────────────────────────────────────────────────────────
            this.anchorType = register(new SelectSettingImpl<>(
                "anchor_type", "Anchor",
                "Arrow anchor position on screen",
                "Point", List.of("Point", "Crosshair")
            ));

            // ── arrowGroup settings ───────────────────────────────────────────────
            this.arrowType = register(new SelectSettingImpl<>(
                "arrow_type", "Arrow Type",
                "Arrow texture style",
                "Fill", List.of("Fill", "Outline")
            ));
            this.arrowSize = register(new FloatSettingImpl(
                "arrow_size", "Arrow Size",
                16.0f, 8.0f, 32.0f
            ));
            this.compassRadius = register(new FloatSettingImpl(
                "arrow_radius", "Compass Radius",
                50.0f, 30.0f, 100.0f
            ));

            // ── markerGroup settings ──────────────────────────────────────────────
            this.showBeam = register(new BooleanSettingImpl(
                "show_beam", "Show Beacon",
                "Show location icon at target position",
                true
            ));
            this.markerSize = register(new FloatSettingImpl(
                "marker_size", "Marker Size",
                16.0f, 8.0f, 32.0f
            ));

            // ── distanceGroup settings ────────────────────────────────────────────
            this.showDistance = register(new BooleanSettingImpl(
                "show_distance", "Show Distance",
                "Display distance to target",
                false
            ));
            this.distancePosition = register(new SelectSettingImpl<>(
                "distance_position", "Distance Position",
                "Where to display distance text",
                "Arrow", List.of("Arrow", "Location Icon")
            ));
            this.distanceTextPosition = register(new SelectSettingImpl<>(
                "distance_text_pos", "Text Position",
                "Distance text placement (Point + Arrow only)",
                "Bottom", List.of("Above", "Follow", "Bottom")
            ));
            // 1:1: visible when showDistance=true AND distancePosition="Arrow" AND anchorType="Point"
            this.distanceTextPosition.visibleWhen(() ->
                showDistance.value()
                    && "Arrow".equals(distancePosition.value())
                    && "Point".equals(anchorType.value())
            );

            this.distanceColor = register(new ColorSettingImpl(
                "distance_color", "Distance Color",
                "Distance text color",
                0xFFFFFFFF, true
            ));

            // ── autoDeleteGroup settings ──────────────────────────────────────────
            this.autoDelete = register(new BooleanSettingImpl(
                "auto_delete", "Auto Delete",
                "Clear target automatically when reached",
                false
            ));
            this.autoDeleteDistance = register(new FloatSettingImpl(
                "auto_delete_dist", "Delete Distance",
                5.0f, 1.0f, 10.0f
            ));
            // 1:1: visible only when autoDelete=true
            this.autoDeleteDistance.visibleWhen(this.autoDelete::value);

            // ── Groups (1:1 с оригиналом, false=no checkbox) ─────────────────────
            register(new GroupSettingImpl(
                "arrow_group", "Arrow",
                false, false,
                List.of(arrowType, arrowSize, compassRadius)
            ));
            register(new GroupSettingImpl(
                "marker_group", "Marker",
                false, false,
                List.of(showBeam, markerSize)
            ));
            register(new GroupSettingImpl(
                "distance_group", "Distance",
                false, false,
                List.of(showDistance, distancePosition, distanceTextPosition, distanceColor)
            ));
            register(new GroupSettingImpl(
                "auto_delete_group", "Auto Delete",
                false, false,
                List.of(autoDelete, autoDeleteDistance)
            ));
        }
    }
}
