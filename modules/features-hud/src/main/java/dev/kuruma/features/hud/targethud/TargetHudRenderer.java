package dev.kuruma.features.hud.targethud;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.HudParticleGeometry;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.PaletteColor;
import dev.kuruma.render.Pipelines;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

import static dev.kuruma.features.hud.HudParticleGeometry.CUBE_EDGES;
import static dev.kuruma.features.hud.HudParticleGeometry.LINE_THICKNESS;
import static dev.kuruma.features.hud.HudParticleGeometry.PYRAMID_EDGES;
import static dev.kuruma.features.hud.HudParticleGeometry.projectCube;
import static dev.kuruma.features.hud.HudParticleGeometry.projectPyramid;

/**
 * Soup-compatible TargetHud renderer.
 *
 * <p>Default path: a 100×36 rounded panel at the draggable position, 18 px name, 30×25 skin face,
 * 61 px health track with animated health, HP string, equipment row and optional item-use panel.
 * The 3D mode projects the selected entity anchor through the current camera; textured particle
 * modes use the ported Soup atlases, while Cube/Pyramid/Network2D remain separate parity items.</p>
 */
final class TargetHudRenderer {
    static final int DEFAULT_WIDTH = 100;
    static final int DEFAULT_HEIGHT = 36;
    static final int ROUND_WIDTH = 120;
    static final int ROUND_HEIGHT = 46;
    static final float HEALTH_BAR_WIDTH = 61.0f;
    static final String TEXTURE_NAMESPACE = "kuruma_features_hud";

    private static final String PARTICLE_PATH = "textures/hud/targethud/particles/";
    private static final Identifier[] MODE_TEXTURES = buildModeTextures();
    private static final Identifier[] GLYPH_TEXTURES = buildTextures(
        "glyph",
        new String[]{
            "abs", "arrow", "arrow_line", "circle", "cross", "inf", "line", "quad", "star",
            "triangle", "zigzag"
        }
    );
    private static final Identifier[] GLYPH_ALT_TEXTURES = buildTextures(
        "glyph_alt",
        new String[]{
            "abs", "arrow", "arrow_line", "blink_outline", "circle", "cross", "flower", "inf",
            "line", "quad", "logo", "logo_2", "triangle", "zigzag"
        }
    );
    private static final EquipmentSlot[] ITEM_SLOTS = {
        EquipmentSlot.MAINHAND,
        EquipmentSlot.OFFHAND,
        EquipmentSlot.FEET,
        EquipmentSlot.LEGS,
        EquipmentSlot.CHEST,
        EquipmentSlot.HEAD
    };
    private static final float EQUIPMENT_ROW_Y = -13.0f;
    private static final float EQUIPMENT_ITEM_Y = EQUIPMENT_ROW_Y + 0.5f;
    private static final float FACE_SIZE = 25.0f;
    private static final float ROUND_FACE_SIZE = 40.0f;
    private static final int FONT_SIZE = 18;
    private static final int HP_FONT_SIZE = 14;
    private static final int ROUND_HP_FONT_SIZE = 16;
    private static final int TRACK_COLOR = 0xFF060712;

    private final TargetHudSettings settings;
    private final TargetHudState state;
    private final ThemeService theme;
    private final List<Identifier> particleTextures = new ArrayList<>();
    private final float[] cubeProjection = new float[HudParticleGeometry.CUBE_PROJECTION_LENGTH];
    private final float[] pyramidProjection = new float[HudParticleGeometry.PYRAMID_PROJECTION_LENGTH];
    private final Vector3f projectView = new Vector3f();
    private final Quaternionf projectRotation = new Quaternionf();
    private final Vector4f projectClip = new Vector4f();
    private int[] linkCounts = new int[32];
    private int[] linkStamp = new int[32];
    private ItemStack usingItem;
    private boolean useAnimationInitialized;
    private long useAnimationStartMs;
    private float useAnimationFrom;
    private float useAnimationTo;

    TargetHudRenderer(TargetHudSettings settings, TargetHudState state, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.state = Objects.requireNonNull(state, "state");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    void reset() {
        state.reset();
        usingItem = null;
        useAnimationInitialized = false;
        useAnimationStartMs = 0L;
        useAnimationFrom = 0.0f;
        useAnimationTo = 0.0f;
    }

    /**
     * Advances target selection, retention, health, animation and particles once per client tick.
     */
    void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        long now = System.currentTimeMillis();
        Player previous = state.targetEntity();
        Player current = currentTarget(minecraft);
        state.targetEntity(current);
        if (current != null) {
            state.lastTarget(current);
            state.lastTargetTime(now);
        } else if (previous != null) {
            state.lastTargetTime(now);
        }

        Player display = displayTarget(minecraft, now);
        boolean show = display != null;
        if (display != null) {
            float health = Math.min(
                display.getHealth() + display.getAbsorptionAmount(),
                display.getMaxHealth()
            );
            state.updateHealth(health, display.getMaxHealth(), now);
            state.tickHealth(now);
            updateParticlesOnHurt(display);
            updateUsingItem(display, now);
        } else {
            state.tickHealth(now);
            updateUseAnimation(false, now);
        }

        if (show && settings.displayMode() == TargetHudDisplayMode.THREE_D) {
            show = canSee(display);
        }
        state.updateAnimation(
            show,
            settings.animationType(),
            Math.round(settings.animationSpeed()),
            now
        );
        tickParticles();
    }

    /**
     * Renders the target HUD at the supplied persisted position.
     *
     * @param graphics   GUI graphics
     * @param x          element left edge
     * @param y          element top edge
     * @param partialTick render partial tick
     */
    void render(GuiGraphics graphics, int x, int y, float partialTick) {
        long now = System.currentTimeMillis();
        float animation = state.value(now);
        Player target = state.lastTarget();
        TargetHudStyle style = settings.style();
        float width = style == TargetHudStyle.ROUND ? ROUND_WIDTH : DEFAULT_WIDTH;
        float height = style == TargetHudStyle.ROUND ? ROUND_HEIGHT : DEFAULT_HEIGHT;
        float userScale = settings.scale();

        float originX;
        float originY;
        float particleDepth = 1.0f;
        boolean renderPanel = target != null && animation >= 0.01f;
        boolean renderParticleOverlay = true;
        if (settings.displayMode() == TargetHudDisplayMode.THREE_D && target != null) {
            ScreenPoint point = project(graphics, target, partialTick, height);
            if (point == null) {
                renderPanel = false;
                renderParticleOverlay = false;
                originX = x + width / 2.0f;
                originY = y + height / 2.0f;
            } else {
                particleDepth = point.depthFactor();
                originX = point.x + settings.xOffset();
                originY = point.y;
            }
        } else {
            originX = x + width / 2.0f;
            originY = y + height / 2.0f;
        }

        if (renderPanel) {
            float scaleMultiplier = settings.animationMode() == TargetHudAnimationMode.FADE
                ? 1.0f
                : animation;
            float alpha = settings.animationMode() == TargetHudAnimationMode.SCALE
                ? 1.0f
                : animation;
            graphics.pose().pushMatrix();
            try {
                graphics.pose().translate(originX, originY);
                graphics.pose().scale(
                    userScale * scaleMultiplier,
                    userScale * scaleMultiplier
                );
                graphics.pose().translate(-width / 2.0f, -height / 2.0f);
                Visibility visibility = visibility(target);
                if (style == TargetHudStyle.ROUND) {
                    renderRound(graphics, target, width, height, alpha, visibility);
                } else {
                    renderDefault(graphics, target, width, height, alpha, visibility);
                }
                renderItemUse(graphics, target, partialTick, alpha, now);
            } finally {
                graphics.pose().popMatrix();
            }
        }

        // Soup renders particles and links from InGameHudMixin after the panel, without the
        // panel's scale/fade animation. Keep the user scale but do not inherit animation alpha.
        if (renderParticleOverlay && !state.particles().isEmpty()) {
            graphics.pose().pushMatrix();
            try {
                graphics.pose().translate(originX, originY);
                graphics.pose().scale(userScale, userScale);
                graphics.pose().translate(-width / 2.0f, -height / 2.0f);
                renderParticles(graphics, partialTick, particleDepth);
                renderNetworkLinks(graphics, partialTick);
            } finally {
                graphics.pose().popMatrix();
            }
        }
    }

    private void renderDefault(
        GuiGraphics graphics,
        Player target,
        float width,
        float height,
        float alpha,
        Visibility visibility
    ) {
        ThemePalette palette = theme.palette();
        drawPanel(graphics, 0.0f, 0.0f, width, height, 3, alpha);
        float health = displayHealth(visibility);
        String name = displayName(target, visibility);
        drawName(graphics, name, 34.0f, 8.0f, width, height, palette.textColor(), FONT_SIZE, alpha);

        drawHealthTrack(graphics, 34.0f, 27.0f, HEALTH_BAR_WIDTH, 2.0f, 1.0f, alpha);
        drawHealthBar(graphics, 34.0f, 27.0f, health, 2.0f, 1.0f, alpha, 0.0f, 2.0f);

        String hp = healthString(target, visibility);
        float textWidth = KurumaFonts.width(hp, HP_FONT_SIZE, KurumaFontFamily.INTER_BOLD);
        float textX = Math.max(34.0f, Math.min(34.0f + health - textWidth / 2.0f, 95.0f - textWidth));
        drawText(graphics, hp, textX, 21.0f, palette.textColor(), HP_FONT_SIZE, KurumaFontFamily.INTER_BOLD, alpha);

        renderFace(graphics, target, 5.0f, 5.5f, 3.0f, FACE_SIZE, alpha, visibility);
        renderEquipment(graphics, target, width, alpha);
    }

    private void renderRound(
        GuiGraphics graphics,
        Player target,
        float width,
        float height,
        float alpha,
        Visibility visibility
    ) {
        ThemePalette palette = theme.palette();
        drawPanel(graphics, 0.0f, 0.0f, width, height, 7, alpha);
        float health = displayHealth(visibility);
        float healthBarWidth = health * 68.0f / HEALTH_BAR_WIDTH;
        String name = displayName(target, visibility);
        drawName(
            graphics,
            name,
            48.0f,
            7.0f,
            width,
            height,
            palette.textColor(),
            FONT_SIZE,
            alpha
        );

        drawHealthTrack(graphics, 48.0f, 32.0f, 68.0f, 9.0f, 2.0f, alpha);
        drawHealthBar(graphics, 48.0f, 32.0f, healthBarWidth, 9.0f, 2.0f, alpha, 1.0f, 5.0f);

        String hp = "HP: " + healthString(target, visibility);
        drawText(
            graphics,
            hp,
            48.0f,
            20.5f,
            palette.textColor(),
            ROUND_HP_FONT_SIZE,
            KurumaFontFamily.INTER_BOLD,
            alpha
        );
        renderFace(graphics, target, 3.0f, 3.0f, 6.0f, ROUND_FACE_SIZE, alpha, visibility);
    }

    private void updateUsingItem(Player target, long nowMs) {
        boolean using = target.isUsingItem() && !target.getActiveItem().isEmpty();
        if (using) {
            usingItem = target.getActiveItem();
        }
        updateUseAnimation(using, nowMs);
    }

    private void updateUseAnimation(boolean visible, long nowMs) {
        float next = visible ? 1.0f : 0.0f;
        if (!useAnimationInitialized) {
            useAnimationInitialized = true;
            useAnimationFrom = 0.0f;
            useAnimationTo = next;
            useAnimationStartMs = nowMs;
            return;
        }
        if (next != useAnimationTo) {
            useAnimationFrom = useAnimation(nowMs);
            useAnimationTo = next;
            useAnimationStartMs = nowMs;
        }
    }

    private float useAnimation(long nowMs) {
        if (!useAnimationInitialized) {
            return 0.0f;
        }
        float progress = (nowMs - useAnimationStartMs) / 200.0f;
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        float eased = 1.0f - (clamped - 1.0f) * (clamped - 1.0f);
        return useAnimationFrom + (useAnimationTo - useAnimationFrom) * eased;
    }

    private void renderItemUse(
        GuiGraphics graphics,
        Player target,
        float partialTick,
        float alpha,
        long nowMs
    ) {
        if (usingItem == null || usingItem.isEmpty()) {
            return;
        }
        float animation = useAnimation(nowMs);
        if (animation < 0.01f) {
            return;
        }
        float panelX = -(24.0f + 5.0f) * animation;
        float panelY = 6.0f;
        float panelAlpha = alpha * animation;
        drawPanel(graphics, panelX, panelY, 24.0f, 24.0f, 12, 0.7f, panelAlpha);

        float progress = 0.0f;
        if (target.isUsingItem()) {
            int duration = baseUseDuration(usingItem.getUseAnimation());
            if (duration < 0) {
                duration = Math.max(1, usingItem.getUseDuration(target));
            }
            if (duration > 0) {
                progress = Math.max(
                    0.0f,
                    Math.min(1.0f, target.getTicksUsingItem(partialTick) / (float) duration)
                );
            }
        }
        if (progress > 0.0f) {
            int primary = theme.primaryClientColor();
            KurumaRender.arc(
                graphics,
                panelX,
                panelY,
                24.0f,
                24.0f,
                0.4f,
                0.2f,
                progress * 360.0f,
                HudPaint.fadeClientColor(primary, 0),
                HudPaint.fadeClientColor(primary, 200)
            );
        }
        graphics.renderItem(usingItem, Math.round(panelX + 3.0f), Math.round(panelY + 3.0f));
    }

    /**
     * Returns Soup's special use duration for the item-use arc.
     *
     * <p>Soup's {@code ItemUtil.maxUseTick} overrides food, crossbow/spear and bow durations instead
     * of using the stack's own use duration. A negative value means the stack duration should be
     * used; zero suppresses the arc.</p>
     *
     * @param animation item use animation
     * @return fixed duration, {@code 0} to suppress, or {@code -1} for the stack value
     */
    static int baseUseDuration(ItemUseAnimation animation) {
        return switch (animation) {
            case EAT, DRINK -> 32;
            case CROSSBOW, SPEAR -> 10;
            case BOW -> 20;
            case BLOCK -> 0;
            default -> -1;
        };
    }

    private void drawPanel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        float alpha
    ) {
        drawPanel(graphics, x, y, width, height, radius, settings.backAlpha(), alpha);
    }

    private void drawPanel(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        int radius,
        float fillAlpha,
        float alpha
    ) {
        ThemePalette palette = theme.palette();
        int fill = HudPaint.multiplyAlpha(palette.rectColor(), fillAlpha * alpha);
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            radius,
            0.5f,
            fill,
            fill,
            fill,
            fill
        );
        KurumaRender.outlineRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            radius,
            1.0f,
            HudPaint.multiplyAlpha(palette.outlineColor(), alpha)
        );
    }

    private void drawHealthTrack(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        float radius,
        float alpha
    ) {
        int color = HudPaint.multiplyAlpha(TRACK_COLOR, alpha);
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            Math.max(1, Math.round(radius)),
            0.5f,
            color,
            color,
            color,
            color
        );
    }

    private void drawHealthBar(
        GuiGraphics graphics,
        float x,
        float y,
        float width,
        float height,
        float radius,
        float alpha,
        float glowExpand,
        float glowSoftness
    ) {
        if (width <= 0.0f) {
            return;
        }
        int primary = theme.primaryClientColor();
        int glow = HudPaint.multiplyAlpha(primary, 0.2f * alpha);
        KurumaRender.gradientRoundedRect(
            graphics,
            x - glowExpand,
            y - glowExpand,
            width + glowExpand * 2.0f,
            height + glowExpand * 2.0f,
            Math.max(1, Math.round(radius)),
            glowSoftness,
            glow,
            glow,
            glow,
            glow
        );
        int color = HudPaint.multiplyAlpha(primary, alpha);
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            Math.max(1, Math.round(radius)),
            0.5f,
            color,
            color,
            color,
            color
        );
    }

    private void renderFace(
        GuiGraphics graphics,
        Player target,
        float x,
        float y,
        float radius,
        float size,
        float alpha,
        Visibility visibility
    ) {
        if (visibility != Visibility.FULL) {
            if (visibility == Visibility.PARTIAL) {
                int color = HudPaint.multiplyAlpha(theme.palette().rectColor(), 0.2f * alpha);
                KurumaRender.gradientRoundedRect(
                    graphics,
                    x,
                    y,
                    size,
                    size,
                    Math.max(1, Math.round(radius)),
                    1.0f,
                    color,
                    color,
                    color,
                    color
                );
                KurumaRender.outlineRoundedRect(
                    graphics,
                    x,
                    y,
                    size,
                    size,
                    Math.max(1, Math.round(radius)),
                    2.0f,
                    HudPaint.multiplyAlpha(theme.palette().outlineColor(), alpha)
                );
            }
            return;
        }
        if (!(target instanceof AbstractClientPlayer clientPlayer)) {
            return;
        }
        Identifier texture = clientPlayer.getSkin().body().texturePath();

        int background = HudPaint.multiplyAlpha(theme.palette().rectColor(), alpha);
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            size,
            size,
            Math.max(1, Math.round(radius)),
            0.5f,
            background,
            background,
            background,
            background
        );

        float hurtScale = 1.0f;
        if (target.hurtTime > 0) {
            float hurtProgress = target.hurtTime / 10.0f;
            hurtScale = (float) (1.0 - 0.075 * Math.sin(hurtProgress * Math.PI));
        }
        int tint = paletteTint(target);
        graphics.pose().pushMatrix();
        float centerX = x + size / 2.0f;
        float centerY = y + size / 2.0f;
        graphics.pose().translate(centerX, centerY);
        graphics.pose().scale(hurtScale, hurtScale);
        graphics.pose().translate(-centerX, -centerY);
        blitFace(graphics, texture, x, y, size, 8.0f, tint, alpha);
        blitFace(graphics, texture, x, y, size, 40.0f, tint, alpha);
        graphics.pose().popMatrix();
    }

    private void blitFace(
        GuiGraphics graphics,
        Identifier texture,
        float x,
        float y,
        float size,
        float u,
        int tint,
        float alpha
    ) {
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            texture,
            Math.round(x),
            Math.round(y),
            u,
            8.0f,
            Math.round(size),
            Math.round(size),
            8,
            8,
            64,
            64,
            HudPaint.multiplyAlpha(tint, alpha)
        );
    }

    private int paletteTint(Player target) {
        int color = 0xFFFFFFFF;
        if (target.hurtTime <= 0) {
            return color;
        }
        float factor = 1.0f + target.hurtTime / 4.0f;
        int green = Math.min(255, Math.round(255 / factor));
        int blue = Math.min(255, Math.round(255 / factor));
        return 0xFFFF0000 | (green << 8) | blue;
    }

    private void renderEquipment(GuiGraphics graphics, Player target, float width, float alpha) {
        int count = 0;
        for (int i = 0; i < ITEM_SLOTS.length; i++) {
            if (!target.getItemBySlot(ITEM_SLOTS[i]).isEmpty()) {
                count++;
            }
        }
        if (count == 0) {
            return;
        }
        float startX = width / 2.0f - count * 5.5f;
        drawPanel(graphics, startX, EQUIPMENT_ROW_Y, count * 11.0f, 11.0f, 3, alpha);
        float itemX = startX + 0.5f;
        Minecraft minecraft = Minecraft.getInstance();
        for (int i = 0; i < ITEM_SLOTS.length; i++) {
            ItemStack stack = target.getItemBySlot(ITEM_SLOTS[i]);
            if (stack.isEmpty()) {
                continue;
            }
            graphics.pose().pushMatrix();
            graphics.pose().translate(itemX, EQUIPMENT_ITEM_Y);
            graphics.pose().scale(0.5f, 0.5f);
            graphics.renderItem(stack, 0, 0);
            graphics.renderItemDecorations(minecraft.font, stack, 0, 0);
            graphics.pose().popMatrix();
            itemX += 11.0f;
        }
    }

    /**
     * Draws the target name and clips it to the panel when Soup would do so.
     *
     * <p>Soup only scissor-clips names wider than 60 px; shorter names render unclipped even if
     * they reach the panel edge. {@code GuiGraphics.enableScissor} applies the current pose itself,
     * so the local panel bounds are passed directly.</p>
     */
    private void drawName(
        GuiGraphics graphics,
        String name,
        float x,
        float y,
        float panelWidth,
        float panelHeight,
        int color,
        int size,
        float alpha
    ) {
        if (KurumaFonts.width(name, size, KurumaFontFamily.INTER_BOLD) <= 60.0f) {
            drawText(graphics, name, x, y, color, size, KurumaFontFamily.INTER_BOLD, alpha);
            return;
        }
        graphics.enableScissor(
            0,
            0,
            (int) Math.ceil(panelWidth - 1.0f),
            (int) Math.ceil(panelHeight)
        );
        drawText(graphics, name, x, y, color, size, KurumaFontFamily.INTER_BOLD, alpha);
        graphics.disableScissor();
    }

    private void drawText(
        GuiGraphics graphics,
        String text,
        float x,
        float y,
        int color,
        int size,
        KurumaFontFamily family,
        float alpha
    ) {
        KurumaRender.text(
            graphics,
            text,
            Math.round(x),
            Math.round(y),
            HudPaint.multiplyAlpha(color, alpha),
            size,
            family
        );
    }

    private String displayName(Player target, Visibility visibility) {
        return visibility == Visibility.FULL ? target.getName().getString() : "???";
    }

    private float displayHealth(Visibility visibility) {
        float health = state.animatedHealth();
        return visibility == Visibility.FULL ? health : HEALTH_BAR_WIDTH;
    }

    private String healthString(Player target, Visibility visibility) {
        if (visibility != Visibility.FULL) {
            return "??";
        }
        float health = Math.min(
            target.getHealth() + target.getAbsorptionAmount(),
            target.getMaxHealth()
        );
        return String.format(Locale.ROOT, "%.1f", health).replace(".0", "");
    }

    private Player currentTarget(Minecraft minecraft) {
        if (!(minecraft.hitResult instanceof EntityHitResult entityHit)) {
            return null;
        }
        if (!(entityHit.getEntity() instanceof Player player)) {
            return null;
        }
        if (player.isDeadOrDying() || !player.isAlive()) {
            return null;
        }
        return visibility(player) == Visibility.INVISIBLE ? null : player;
    }

    private Player displayTarget(Minecraft minecraft, long now) {
        Player target = state.targetEntity();
        if (target != null) {
            return target;
        }
        if (minecraft.screen instanceof ChatScreen
            && minecraft.player != null
            && minecraft.player.isAlive()) {
            state.lastTarget(minecraft.player);
            state.lastTargetTime(now);
            return minecraft.player;
        }
        Player last = state.lastTarget();
        if (last == null || !last.isAlive()) {
            return null;
        }
        if (settings.liveTime() <= 0.0f) {
            return null;
        }
        return now - state.lastTargetTime() < (long) (settings.liveTime() * 1000.0f) ? last : null;
    }

    private Visibility visibility(Player player) {
        if (!player.isInvisible()) {
            return Visibility.FULL;
        }
        if (!player.hasEffect(MobEffects.INVISIBILITY) && !player.isCurrentlyGlowing()) {
            return player.getArmorValue() > 0 ? Visibility.PARTIAL : Visibility.INVISIBLE;
        }
        return Visibility.PARTIAL;
    }

    private boolean canSee(Player target) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) {
            return false;
        }
        if (minecraft.player.distanceToSqr(target) > 16.0 * 16.0) {
            return false;
        }
        if (!minecraft.player.hasLineOfSight(target)) {
            return false;
        }
        return visibility(target) != Visibility.INVISIBLE;
    }

    private ScreenPoint project(
        GuiGraphics graphics,
        Player target,
        float partialTick,
        float hudHeight
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        Camera camera = minecraft.gameRenderer.getMainCamera();
        Vec3 cameraPos = camera.position();
        double entityX = Mth.lerp(partialTick, target.xo, target.getX());
        double entityY = Mth.lerp(partialTick, target.yo, target.getY());
        double entityZ = Mth.lerp(partialTick, target.zo, target.getZ());
        double height = target.getBbHeight();
        double anchorOffset = switch (settings.anchor()) {
            case HEAD -> height * 0.85;
            case BODY -> height * 0.5;
            case FEET -> 0.1;
        };
        projectView.set(
            (float) (entityX - cameraPos.x),
            (float) (entityY + anchorOffset - cameraPos.y),
            (float) (entityZ - cameraPos.z)
        );
        projectRotation.set(camera.rotation()).conjugate();
        projectView.rotate(projectRotation);
        Matrix4f projection = minecraft.gameRenderer.getProjectionMatrix(
            minecraft.options.fov().get().floatValue()
        );
        projectClip.set(projectView.x, projectView.y, projectView.z, 1.0f);
        projection.transform(projectClip);
        if (projectClip.w <= 0.0f) {
            return null;
        }
        float ndcX = projectClip.x / projectClip.w;
        float ndcY = projectClip.y / projectClip.w;
        float ndcZ = projectClip.z / projectClip.w;
        if (ndcZ < -1.0f || ndcZ > 1.0f) {
            return null;
        }
        float screenX = (ndcX * 0.5f + 0.5f) * graphics.guiWidth();
        float screenY = (1.0f - (ndcY * 0.5f + 0.5f)) * graphics.guiHeight();
        if (screenX < 0.0f || screenY < 0.0f
            || screenX > graphics.guiWidth() || screenY > graphics.guiHeight()) {
            return null;
        }
        float centerY = screenY;
        switch (settings.anchor()) {
            case HEAD -> centerY -= hudHeight / 2.0f + 5.0f;
            case FEET -> centerY += hudHeight / 2.0f + 5.0f;
            case BODY -> {
            }
        }
        float depth = Math.max(0.0f, Math.min(1.0f, ndcZ * 0.5f + 0.5f));
        return new ScreenPoint(screenX, centerY, particleDepthFactor(depth));
    }

    private void updateParticlesOnHurt(Player target) {
        if (!settings.particles() || target.hurtTime != 9) {
            if (target.hurtTime == 8) {
                state.sentParticles(false);
            }
            state.lastHurtTime(target.hurtTime);
            return;
        }
        if (!state.sentParticles() && state.lastHurtTime() != 9) {
            spawnParticles(target);
            state.sentParticles(true);
        }
        state.lastHurtTime(target.hurtTime);
    }

    private void spawnParticles(Player target) {
        TargetHudParticleMode mode = selectedParticleMode();
        if (mode == null) {
            return;
        }
        int count = settings.particleCount();
        float size = settings.particleSize();
        float speed = settings.particleSpeed();
        float lifetime = settings.particleLifetime();
        float maxRadius = settings.particleMaxRadius();
        float spawnX;
        float spawnY;
        if (settings.particleSpawnLoc() == TargetHudSpawnLocation.HP_BAR) {
            if (settings.style() == TargetHudStyle.ROUND) {
                spawnX = 48.0f + state.animatedHealth() * 68.0f / HEALTH_BAR_WIDTH;
                spawnY = 36.5f;
            } else {
                spawnX = 34.0f + state.animatedHealth();
                spawnY = 28.0f;
            }
        } else if (settings.style() == TargetHudStyle.ROUND) {
            spawnX = 23.0f;
            spawnY = 23.0f;
        } else {
            spawnX = 15.0f;
            spawnY = 18.0f;
        }

        for (int i = 0; i < count; i++) {
            Identifier texture = textureFor(mode);
            float motionX = (float) (Math.random() * 2.0 - 1.0) * speed;
            float motionY = (float) (Math.random() * 2.0 - 1.0) * speed;
            state.particles().add(
                new TargetHudParticle(
                    spawnX,
                    spawnY,
                    motionX,
                    motionY,
                    size,
                    particleColor(i),
                    mode,
                    texture,
                    lifetime,
                    speed,
                    maxRadius
                )
            );
        }
    }

    private TargetHudParticleMode selectedParticleMode() {
        List<TargetHudParticleMode> selected = settings.particleMode().selected();
        if (selected.isEmpty()) {
            return TargetHudParticleMode.STARS;
        }
        return selected.get(ThreadLocalRandom.current().nextInt(selected.size()));
    }

    private static Identifier textureFor(TargetHudParticleMode mode) {
        if (mode == TargetHudParticleMode.GLYPH) {
            return GLYPH_TEXTURES[ThreadLocalRandom.current().nextInt(GLYPH_TEXTURES.length)];
        }
        if (mode == TargetHudParticleMode.THINGS) {
            return GLYPH_ALT_TEXTURES[
                ThreadLocalRandom.current().nextInt(GLYPH_ALT_TEXTURES.length)
            ];
        }
        return mode.hasTexture() ? MODE_TEXTURES[mode.ordinal()] : null;
    }

    private static Identifier[] buildModeTextures() {
        TargetHudParticleMode[] modes = TargetHudParticleMode.values();
        Identifier[] textures = new Identifier[modes.length];
        for (int i = 0; i < modes.length; i++) {
            String path = modes[i].texturePath();
            textures[i] = path == null
                ? null
                : Identifier.fromNamespaceAndPath(TEXTURE_NAMESPACE, PARTICLE_PATH + path);
        }
        return textures;
    }

    private static Identifier[] buildTextures(String folder, String[] names) {
        Identifier[] textures = new Identifier[names.length];
        for (int i = 0; i < names.length; i++) {
            textures[i] = Identifier.fromNamespaceAndPath(
                TEXTURE_NAMESPACE,
                PARTICLE_PATH + folder + "/" + names[i] + ".png"
            );
        }
        return textures;
    }

    private int particleColor(int index) {
        if (settings.particleColorMode() == TargetHudColorMode.CUSTOM) {
            int count = switch (settings.particleColorCount()) {
                case SOLO -> 1;
                case DUO -> 2;
                case TRIPLE -> 3;
                case QUARTET -> 4;
            };
            int bucket;
            if (settings.particleColorAnimation() == TargetHudParticleColorAnimation.VERTEX) {
                bucket = index % count;
            } else {
                float phase = (System.currentTimeMillis() / 1000.0f + index * 0.1f) % 1.0f;
                bucket = (int) (phase * count);
            }
            return colorAt(settings.particleColors(), bucket);
        }
        return theme.primaryClientColor();
    }

    private static int colorAt(dev.kuruma.api.setting.MultiColor colors, int index) {
        return switch (index) {
            case 0 -> colors.color1();
            case 1 -> colors.color2();
            case 2 -> colors.color3();
            default -> colors.color4();
        };
    }

    private void tickParticles() {
        List<TargetHudParticle> particles = state.particles();
        for (int i = particles.size() - 1; i >= 0; i--) {
            if (particles.get(i).update()) {
                particles.remove(i);
            }
        }
    }

    private void renderParticles(
        GuiGraphics graphics,
        float partialTick,
        float depthScale
    ) {
        List<TargetHudParticle> particles = state.particles();
        particleTextures.clear();
        for (int i = 0; i < particles.size(); i++) {
            TargetHudParticle particle = particles.get(i);
            float particleAlpha = particle.alpha();
            if (particleAlpha <= 0.01f) {
                continue;
            }
            Identifier texture = particle.texture();
            if (texture != null) {
                if (!particleTextures.contains(texture)) {
                    particleTextures.add(texture);
                }
            } else if (particle.type() == TargetHudParticleMode.CUBE
                || particle.type() == TargetHudParticleMode.PYRAMID) {
                float x = particle.previousX()
                    + (particle.x() - particle.previousX()) * partialTick;
                float y = particle.previousY()
                    + (particle.y() - particle.previousY()) * partialTick;
                renderGeometricBloom(graphics, x, y, particle, particleAlpha, depthScale);
            }
        }

        // Soup groups textured particles by atlas before flushing the batch.
        for (int textureIndex = 0; textureIndex < particleTextures.size(); textureIndex++) {
            Identifier texture = particleTextures.get(textureIndex);
            for (int i = 0; i < particles.size(); i++) {
                TargetHudParticle particle = particles.get(i);
                if (particle.alpha() <= 0.01f
                    || !texture.equals(particle.texture())) {
                    continue;
                }
                float x = particle.previousX()
                    + (particle.x() - particle.previousX()) * partialTick;
                float y = particle.previousY()
                    + (particle.y() - particle.previousY()) * partialTick;
                float rotation = particle.previousRotation()
                    + (particle.rotation() - particle.previousRotation()) * partialTick;
                renderTexturedParticle(
                    graphics,
                    texture,
                    x,
                    y,
                    rotation,
                    particle,
                    particle.alpha(),
                    depthScale
                );
            }
        }

        // Soup queues Cube and Pyramid wireframes and flushes them after the textured batch.
        renderGeometricPass(
            graphics,
            particles,
            partialTick,
            depthScale,
            TargetHudParticleMode.CUBE
        );
        renderGeometricPass(
            graphics,
            particles,
            partialTick,
            depthScale,
            TargetHudParticleMode.PYRAMID
        );
    }

    private void renderGeometricPass(
        GuiGraphics graphics,
        List<TargetHudParticle> particles,
        float partialTick,
        float depthScale,
        TargetHudParticleMode mode
    ) {
        for (int i = 0; i < particles.size(); i++) {
            TargetHudParticle particle = particles.get(i);
            if (particle.type() != mode || particle.alpha() <= 0.01f) {
                continue;
            }
            float x = particle.previousX() + (particle.x() - particle.previousX()) * partialTick;
            float y = particle.previousY() + (particle.y() - particle.previousY()) * partialTick;
            float rotation = particle.previousRotation()
                + (particle.rotation() - particle.previousRotation()) * partialTick;
            if (mode == TargetHudParticleMode.CUBE) {
                renderCube(graphics, x, y, rotation, particle, particle.alpha(), depthScale);
            } else {
                renderPyramid(
                    graphics,
                    x,
                    y,
                    rotation,
                    particle,
                    particle.alpha(),
                    depthScale
                );
            }
        }
    }

    private void renderTexturedParticle(
        GuiGraphics graphics,
        Identifier texture,
        float x,
        float y,
        float rotation,
        TargetHudParticle particle,
        float alpha,
        float depthScale
    ) {
        int size = Math.max(1, Math.round(particle.size() * depthScale));
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().rotate((float) Math.toRadians(rotation));
        graphics.blit(
            Pipelines.GUI_TEXTURED_ADDITIVE,
            texture,
            -size / 2,
            -size / 2,
            0.0f,
            0.0f,
            size,
            size,
            256,
            256,
            256,
            256,
            color
        );
        graphics.pose().popMatrix();
    }

    private void renderGeometricBloom(
        GuiGraphics graphics,
        float x,
        float y,
        TargetHudParticle particle,
        float alpha,
        float depthScale
    ) {
        int size = HudPaint.geometricBloomSize(particle.size() * depthScale);
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        graphics.blit(
            Pipelines.GUI_TEXTURED_ADDITIVE,
            MODE_TEXTURES[TargetHudParticleMode.BLOOM.ordinal()],
            Math.round(x - size / 2.0f),
            Math.round(y - size / 2.0f),
            0.0f,
            0.0f,
            size,
            size,
            256,
            256,
            256,
            256,
            color
        );
    }

    private void renderCube(
        GuiGraphics graphics,
        float centerX,
        float centerY,
        float rotation,
        TargetHudParticle particle,
        float alpha,
        float depthScale
    ) {
        float[] projected = projectCube(particle.size() * depthScale, rotation, cubeProjection);
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        for (int i = 0; i < CUBE_EDGES.length; i++) {
            int a = CUBE_EDGES[i][0];
            int b = CUBE_EDGES[i][1];
            KurumaRender.line(
                graphics,
                centerX + projected[a * 2],
                centerY + projected[a * 2 + 1],
                centerX + projected[b * 2],
                centerY + projected[b * 2 + 1],
                LINE_THICKNESS,
                color
            );
        }
    }

    private void renderPyramid(
        GuiGraphics graphics,
        float centerX,
        float centerY,
        float rotation,
        TargetHudParticle particle,
        float alpha,
        float depthScale
    ) {
        float[] projected = projectPyramid(particle.size() * depthScale, rotation, pyramidProjection);
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        for (int i = 0; i < PYRAMID_EDGES.length; i++) {
            int a = PYRAMID_EDGES[i][0];
            int b = PYRAMID_EDGES[i][1];
            KurumaRender.line(
                graphics,
                centerX + projected[a * 2],
                centerY + projected[a * 2 + 1],
                centerX + projected[b * 2],
                centerY + projected[b * 2 + 1],
                LINE_THICKNESS,
                color
            );
        }
    }

    private void renderNetworkLinks(GuiGraphics graphics, float partialTick) {
        List<TargetHudParticle> particles = state.particles();
        if (particles.size() < 2) {
            return;
        }
        if (linkCounts.length < particles.size()) {
            linkCounts = new int[particles.size()];
            linkStamp = new int[particles.size()];
        }
        for (int i = 0; i < particles.size(); i++) {
            linkCounts[i] = 0;
        }
        float maxDistance = settings.linkDistance();
        int maxLinks = settings.maxLinks();
        int color = theme.primaryClientColor();
        int stamp = 0;
        for (int i = 0; i < particles.size(); i++) {
            TargetHudParticle first = particles.get(i);
            if (first.type() != TargetHudParticleMode.NETWORK_2D
                || linkCounts[i] >= maxLinks) {
                continue;
            }
            float firstX = first.previousX() + (first.x() - first.previousX()) * partialTick;
            float firstY = first.previousY() + (first.y() - first.previousY()) * partialTick;
            int currentStamp = ++stamp;
            while (linkCounts[i] < maxLinks) {
                int nearest = -1;
                float nearestDistance = maxDistance;
                float nearestX = 0.0f;
                float nearestY = 0.0f;
                for (int j = i + 1; j < particles.size(); j++) {
                    TargetHudParticle second = particles.get(j);
                    if (second.type() != TargetHudParticleMode.NETWORK_2D
                        || linkCounts[j] >= maxLinks
                        || linkStamp[j] == currentStamp) {
                        continue;
                    }
                    float secondX = second.previousX()
                        + (second.x() - second.previousX()) * partialTick;
                    float secondY = second.previousY()
                        + (second.y() - second.previousY()) * partialTick;
                    float dx = secondX - firstX;
                    float dy = secondY - firstY;
                    float distance = (float) Math.sqrt(dx * dx + dy * dy);
                    if (distance <= 0.01f
                        || distance >= nearestDistance
                        || distance >= maxDistance) {
                        continue;
                    }
                    nearest = j;
                    nearestDistance = distance;
                    nearestX = secondX;
                    nearestY = secondY;
                }
                if (nearest < 0) {
                    break;
                }
                float linkAlpha = Math.min(
                    1.0f - nearestDistance / maxDistance,
                    Math.min(first.alpha(), particles.get(nearest).alpha())
                );
                if (linkAlpha > 0.01f) {
                    KurumaRender.line(
                        graphics,
                        firstX,
                        firstY,
                        nearestX,
                        nearestY,
                        LINE_THICKNESS,
                        PaletteColor.withAlpha(color, linkAlpha)
                    );
                    linkCounts[i]++;
                    linkCounts[nearest]++;
                }
                linkStamp[nearest] = currentStamp;
            }
        }
    }

    enum Visibility {
        FULL,
        PARTIAL,
        INVISIBLE
    }

    /**
     * Returns Soup's 3D particle depth scale.
     *
     * <p>Soup clamps {@code 1 - depth / 10} to {@code [0.1, 1]}, where {@code depth} is the
     * normalized NDC depth {@code z * 0.5 + 0.5}. The resulting scale is close to one but keeps
     * particles slightly smaller on the far side of the target.</p>
     *
     * @param depth normalized depth in {@code [0, 1]}
     * @return particle scale in {@code [0.9, 1]}
     */
    static float particleDepthFactor(float depth) {
        return Math.max(0.1f, Math.min(1.0f, 1.0f - depth / 10.0f));
    }

    private record ScreenPoint(float x, float y, float depthFactor) {
    }
}
