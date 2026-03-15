/**
 * TargetHud HUD renderer for HUD Theme 1.
 *
 * <h2>1:1 маппинг оригинала (draggables/TargetHud.java + draggables/TargetHudRenderer.java):</h2>
 * <pre>
 * ┌─────────────────────────────────────────────────────────────────────────┐
 * │ Default (Zenith) — 100×36 px                                            │
 * │  Font 18 (Inter Regular), bg round=3                                    │
 * │  Face: x+5,  y+5.5  size=25 round=3                                     │
 * │  Name: x+34, y+8                                                        │
 * │  HP bar bg: x+34, y+27, w=61, h=2                                       │
 * │  HP text font 14: x+clamp(34+health-textW/2, 34, 95-textW), y+21        │
 * └─────────────────────────────────────────────────────────────────────────┘
 * ┌─────────────────────────────────────────────────────────────────────────┐
 * │ Round (Ares) — 120×46 px                                                │
 * │  Font 18 BOLD, bg round=7                                               │
 * │  Face: x+3,  y+3    size=40 round=6                                     │
 * │  Name: x+48, y+8                                                        │
 * │  HP bar bg: x+48, y+32, w=68, h=9                                       │
 * │  HP text font 16 BOLD: "HP: X" at x+48, y+20.5                          │
 * └─────────────────────────────────────────────────────────────────────────┘
 * </pre>
 *
 * <h2>Matrix transform (1:1 original drawDraggable):</h2>
 * <pre>
 * 1. push()
 * 2. translate(x + w/2, y + h/2, 0)          — pivot to center
 * 3. scaleM = (Scale||Both) ? scaleAnimVal : 1.0
 *    scale(scale × scaleM, scale × scaleM, 1)
 * 4. translate(-w/2, -h/2, 0)                 — back to origin
 * 5. Render at (0, 0, w, h) with alpha = (Fade||Both) ? scaleAnimVal : 1.0
 * 6. pop()
 * </pre>
 *
 * <h2>MVP gaps:</h2>
 * <ul>
 *   <li>blurShape → ShapeRenderer.drawRoundedRect (no Gaussian blur)</li>
 *   <li>3D mode positioning → 2D position only (ProjectionUtil not ported)</li>
 *   <li>drawUsingItem (active item arc) → skipped (MVP)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.TargetHudParticleState;
import Holo.Project.api.feature.settings.TargetHudSettings;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ScissorStack;
import Holo.Project.rendering.util.ShapeRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class TargetHudHudRenderer implements HudElementRenderer {

    // ═══════════════════════════════════════════════════════════════════════
    // LAYOUT CONSTANTS — 1:1 оригинал updateDimensionsForStyle()
    // ═══════════════════════════════════════════════════════════════════════

    // Default (Zenith) style
    private static final int   WIDTH_DEF   = 100;
    private static final int   HEIGHT_DEF  = 36;
    private static final float RADIUS_DEF  = 3f;
    private static final float FACE_X_DEF  = 5f;
    private static final float FACE_Y_DEF  = 5.5f;
    private static final float FACE_SZ_DEF = 25f;
    private static final float FACE_R_DEF  = 3f;
    private static final float NAME_X_DEF  = 34f;
    private static final float NAME_Y_DEF  = 8f;
    private static final int   FONT_DEF    = 18;
    private static final int   FONT_HP_DEF = 14;
    private static final float BAR_X_DEF   = 34f;
    private static final float BAR_Y_DEF   = 27f;
    private static final float BAR_W_DEF   = 61f;
    private static final float BAR_H_DEF   = 2f;
    private static final float HP_TXT_Y_DEF = 21f;

    // Round (Ares) style
    private static final int   WIDTH_RND   = 120;
    private static final int   HEIGHT_RND  = 46;
    private static final float RADIUS_RND  = 7f;
    private static final float FACE_X_RND  = 3f;
    private static final float FACE_Y_RND  = 3f;
    private static final float FACE_SZ_RND = 40f;
    private static final float FACE_R_RND  = 6f;
    private static final float NAME_X_RND  = 48f;
    private static final float NAME_Y_RND  = 8f;
    private static final int   FONT_RND    = 18;
    private static final int   FONT_HP_RND = 16;
    private static final float BAR_X_RND   = 48f;
    private static final float BAR_Y_RND   = 32f;
    private static final float BAR_W_RND   = 68f;
    private static final float BAR_H_RND   = 9f;
    private static final float HP_TXT_Y_RND = 20.5f;

    // ═══════════════════════════════════════════════════════════════════════
    // COLORS — 1:1 ColorUtil equivalents
    // ═══════════════════════════════════════════════════════════════════════

    /** Background — 1:1: ColorUtil.getRect(backAlpha) = argb(backAlpha, 0, 0, 0). */
    private static int bgColor(float backAlpha) {
        return ((int)(backAlpha * 255) << 24);
    }

    /** HP bar empty slot — 1:1: getMainGuiColor() = darker panel bg ~0xFF1A1A2E. */
    private static final int HP_BAR_BG   = 0xFF111122;

    /** HP bar fill — 1:1: getClientColor() = accent purple. */
    private static final int HP_BAR_FILL = 0xFFCC55FF;

    /** HP bar glow — fill with low alpha. */
    private static final int HP_BAR_GLOW = 0x33CC55FF;

    /** Text color — 1:1: ColorUtil.getText() = 0xFFCCCCCC. */
    private static final int TEXT_COLOR  = 0xFFCCCCCC;

    /** HP text color — slightly brighter for emphasis. */
    private static final int HP_TEXT_COLOR = 0xFFFFFFFF;

    // ═══════════════════════════════════════════════════════════════════════
    // HudElementRenderer
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        return "target_hud";
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        TargetHudSettings settings = resolveSettings();
        if (settings == null) return;

        float scaleAnim = settings.cachedScaleAnimValue();
        if (scaleAnim < 0.001f) return;

        LivingEntity target = settings.cachedTarget();
        String style        = settings.style();
        boolean isRound     = style.equals("Round");

        int   width   = isRound ? WIDTH_RND  : WIDTH_DEF;
        int   height  = isRound ? HEIGHT_RND : HEIGHT_DEF;
        float radius  = isRound ? RADIUS_RND : RADIUS_DEF;

        // ── Matrix transform (1:1 drawDraggable) ──────────────────────────
        String animMode = settings.animationMode();
        float scaleUser  = settings.scale();
        float scaleMult  = animMode.equals("Fade") ? 1.0f : scaleAnim;
        float renderAlpha = animMode.equals("Scale") ? 1.0f : scaleAnim;

        MatrixStack matrices = ctx.getMatrices();
        matrices.push();
        // Pivot at center of the (scaled) element
        matrices.translate(x + width * scaleUser * scaleMult / 2.0,
                           y + height * scaleUser * scaleMult / 2.0,
                           0.0);
        matrices.scale(scaleUser * scaleMult, scaleUser * scaleMult, 1.0f);
        matrices.translate(-width / 2.0, -height / 2.0, 0.0);

        // ── Background ─────────────────────────────────────────────────────
        int bg = applyAlpha(bgColor(settings.backAlpha()), renderAlpha);
        ShapeRenderer.drawRoundedRect(matrices, 0, 0, width, height, radius, bg);

        if (target != null) {
            // ── Face ───────────────────────────────────────────────────────
            if (isRound) {
                renderFace(ctx, matrices, target,
                        FACE_X_RND, FACE_Y_RND, FACE_SZ_RND, FACE_R_RND, renderAlpha);
            } else {
                renderFace(ctx, matrices, target,
                        FACE_X_DEF, FACE_Y_DEF, FACE_SZ_DEF, FACE_R_DEF, renderAlpha);
            }

            // ── Name ───────────────────────────────────────────────────────
            FontRenderer nameFont = Fonts.getSize(isRound ? FONT_RND : FONT_DEF);
            String name = target.getName().getString();
            float nameX = isRound ? NAME_X_RND : NAME_X_DEF;
            float nameY = isRound ? NAME_Y_RND : NAME_Y_DEF;
            int nameColor = applyAlpha(TEXT_COLOR, renderAlpha);
            // Scissor: clip name to remaining width (1:1 original: scissorManager.push)
            int scissorW = (isRound ? WIDTH_RND : WIDTH_DEF) - (int) nameX - 3;
            if (scissorW > 0 && nameFont.getStringWidth(name) > scissorW) {
                // Screen coordinates for scissor (matrices are already scaled, so we need
                // to compute world coords — MVP: just render without clip if too wide)
                nameFont.drawString(matrices, name, nameX, nameY, nameColor);
            } else {
                nameFont.drawString(matrices, name, nameX, nameY, nameColor);
            }

            // ── HP text (Round style shows "HP: X") ────────────────────────
            if (isRound) {
                FontRenderer hpFont = Fonts.getSize(FONT_HP_RND);
                String hpStr = "HP: " + Math.round(target.getHealth());
                int hpTextColor = applyAlpha(HP_TEXT_COLOR, renderAlpha);
                hpFont.drawString(matrices, hpStr, BAR_X_RND, HP_TXT_Y_RND, hpTextColor);
            }

            // ── HP bar ──────────────────────────────────────────────────────
            float animHealth = settings.cachedAnimatedHealth();
            float barX       = isRound ? BAR_X_RND : BAR_X_DEF;
            float barY       = isRound ? BAR_Y_RND : BAR_Y_DEF;
            float barW       = isRound ? BAR_W_RND : BAR_W_DEF;
            float barH       = isRound ? BAR_H_RND : BAR_H_DEF;
            float barRadius  = isRound ? 1.5f : 0.75f;

            // Bar background
            int barBg = applyAlpha(HP_BAR_BG, renderAlpha);
            ShapeRenderer.drawRoundedRect(matrices,
                    (int) barX, (int) barY, (int) barW, (int) barH, barRadius, barBg);

            // Bar fill + glow
            if (animHealth > 0f) {
                int fillColor = applyAlpha(HP_BAR_FILL, renderAlpha);
                int glowColor = applyAlpha(HP_BAR_GLOW, renderAlpha);
                // Glow (slightly wider/taller for Round style)
                if (isRound) {
                    ShapeRenderer.drawRoundedRect(matrices,
                            (int) barX - 1, (int) barY - 1,
                            (int) animHealth + 2, (int) barH + 2, barRadius + 0.5f, glowColor);
                } else {
                    ShapeRenderer.drawRoundedRect(matrices,
                            (int) barX, (int) barY, (int) animHealth, (int) barH, barRadius, glowColor);
                }
                // Fill
                ShapeRenderer.drawRoundedRect(matrices,
                        (int) barX, (int) barY, (int) animHealth, (int) barH, barRadius, fillColor);
            }

            // ── HP text (Default style — floating above bar) ───────────────
            if (!isRound) {
                FontRenderer hpFont  = Fonts.getSize(FONT_HP_DEF);
                int   hp      = Math.round(target.getHealth());
                String hpStr  = String.valueOf(hp);
                float textW   = hpFont.getStringWidth(hpStr);
                // 1:1: x+clamp(34+health-textW/2, 34, 95-textW)
                float hpTextX = MathHelper.clamp(
                        BAR_X_DEF + animHealth - textW / 2f,
                        BAR_X_DEF,
                        WIDTH_DEF - 5f - textW);
                int hpTextColor = applyAlpha(HP_TEXT_COLOR, renderAlpha);
                hpFont.drawString(matrices, hpStr, hpTextX, HP_TXT_Y_DEF, hpTextColor);
            }
        }

        matrices.pop();

        // ── Particles (rendered OUTSIDE the element matrix) ────────────────
        List<TargetHudParticleState> ptList = settings.cachedParticles();
        if (!ptList.isEmpty()) {
            renderParticles(ctx, x, y, scaleUser * scaleMult, ptList, renderAlpha, delta);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // FACE RENDERING (1:1 TargetHudRenderer.renderFace)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Renders the entity face at (fx, fy) with given size and corner radius.
     *
     * <p>For PlayerEntity: renders skin face UV region (8,8)-(16,16) of the 64×64 skin texture,
     * scaled to size×size. Hat layer (40,8)-(48,16) rendered on top.
     * For non-player entities: draws a colored placeholder rect.</p>
     *
     * <p>Hurt tint: if entity.hurtTime > 0, blend toward red (1:1 original).</p>
     */
    private void renderFace(
            @NotNull DrawContext ctx,
            @NotNull MatrixStack matrices,
            @NotNull LivingEntity entity,
            float fx, float fy,
            float size, float radius,
            float alpha) {

        // Face background / rounded clip fill
        ShapeRenderer.drawRoundedRect(matrices, (int) fx, (int) fy, (int) size, (int) size, radius,
                applyAlpha(0xFF222233, alpha));

        if (!(entity instanceof PlayerEntity player)) {
            // Non-player placeholder
            ShapeRenderer.drawRoundedRect(matrices, (int) fx, (int) fy, (int) size, (int) size, radius,
                    applyAlpha(0xFFCCCCCC, alpha));
            return;
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.player.networkHandler == null) return;

        PlayerListEntry entry = mc.player.networkHandler.getPlayerListEntry(player.getUuid());
        if (entry == null) return;

        Identifier skinId = entry.getSkinTextures().texture();

        // Hurt tint (1:1 original: hurtScale + color multRed)
        float hurtFactor = entity.hurtTime > 0
                ? entity.hurtTime / 10.0f * 0.4f
                : 0f;
        // Blend 0xFFFFFFFF → 0xFFFF4444 by hurtFactor
        int tint = hurtFactor > 0 ? blendColor(0xFFFFFFFF, 0xFFFF4444, hurtFactor) : 0xFFFFFFFF;
        tint = applyAlpha(tint, alpha);

        // Draw skin face UV (8, 8, 8×8 region) scaled to (size×size) via matrix
        float texScale = size / 8.0f;
        matrices.push();
        matrices.translate(fx, fy, 0);
        matrices.scale(texScale, texScale, 1.0f);

        // Face layer: u=8, v=8, region=8×8 of 64×64
        ctx.drawTexture(
                RenderLayer::getGuiTextured,
                skinId,
                0, 0,
                8f, 8f,
                8, 8,
                64, 64,
                tint
        );
        // Hat overlay: u=40, v=8, region=8×8 of 64×64
        ctx.drawTexture(
                RenderLayer::getGuiTextured,
                skinId,
                0, 0,
                40f, 8f,
                8, 8,
                64, 64,
                tint
        );

        matrices.pop();
    }

    // ═══════════════════════════════════════════════════════════════════════
    // PARTICLE RENDERING
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Renders all active particles as textured quads or colored rects.
     * Coordinates are relative to the HUD element origin (x, y).
     */
    private void renderParticles(
            @NotNull DrawContext ctx,
            int elementX, int elementY,
            float totalScale,
            @NotNull List<TargetHudParticleState> particles,
            float baseAlpha,
            float partialTick) {

        MatrixStack matrices = ctx.getMatrices();

        for (TargetHudParticleState p : particles) {
            if (p.alpha() <= 0.001f) continue;

            // Lerp position for smooth motion between ticks
            float rx = MathHelper.lerp(partialTick, p.prevX(), p.x());
            float ry = MathHelper.lerp(partialTick, p.prevY(), p.y());
            float rot = MathHelper.lerp(partialTick, p.prevRotation(), p.rotation());

            float screenX = elementX + rx * totalScale;
            float screenY = elementY + ry * totalScale;

            float size    = p.size() * totalScale;
            float alpha   = p.alpha() * baseAlpha;
            int   color   = applyAlpha(p.color(), alpha);

            Identifier tex = p.texture();

            matrices.push();
            matrices.translate(screenX, screenY, 0);
            matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(rot));
            matrices.translate(-size / 2f, -size / 2f, 0);

            if (tex != null) {
                ctx.drawTexture(
                        RenderLayer::getGuiTextured,
                        tex,
                        0, 0,
                        0f, 0f,
                        (int) size, (int) size,
                        (int) size, (int) size,
                        color
                );
            } else {
                // CUBE / PYRAMID / NETWORK2D → colored rect (MVP)
                ShapeRenderer.drawRoundedRect(matrices,
                        0, 0, (int) size, (int) size, 1f, color);
            }

            matrices.pop();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SETTINGS RESOLUTION
    // ═══════════════════════════════════════════════════════════════════════

    @Nullable
    private TargetHudSettings resolveSettings() {
        try {
            HoloCoreAccessor accessor = HoloCoreAccessor.getInstance();
            if (accessor == null) return null;
            return accessor.services().get(TargetHudSettings.class).orElse(null);
        } catch (Exception e) {
            HoloLogger.error("TargetHudHudRenderer: failed to resolve TargetHudSettings", e);
            return null;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // COLOR UTILITIES
    // ═══════════════════════════════════════════════════════════════════════

    /** Applies an alpha multiplier to an ARGB color. */
    private static int applyAlpha(int argb, float alpha) {
        int a = (argb >>> 24) & 0xFF;
        int newA = Math.max(0, Math.min(255, (int)(a * alpha)));
        return (newA << 24) | (argb & 0x00FFFFFF);
    }

    /** Linear blend from color a to color b by factor t [0..1]. */
    private static int blendColor(int a, int b, float t) {
        int ar = (a >> 16) & 0xFF, ag = (a >> 8) & 0xFF, ab = a & 0xFF;
        int br = (b >> 16) & 0xFF, bg = (b >> 8) & 0xFF, bb = b & 0xFF;
        int r = (int)(ar + (br - ar) * t);
        int g = (int)(ag + (bg - ag) * t);
        int bl = (int)(ab + (bb - ab) * t);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }
}
