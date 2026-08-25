/**
 * Potions HUD renderer — HUD Theme 1.
 *
 * <p><strong>Status: 1:1 with {@code draggables/Potions.java} fallback (original).</strong></p>
 *
 * <p>Visual behaviour matches the original:</p>
 * <ul>
 *   <li>Split-container header (16px) + body, ShapeRenderer rounded-rect + outline.</li>
 *   <li>DarkPalette colours: BG=0xB21B1B22, DARKER=0xE5181820, OUTLINE=0xFF3B3B42, TEXT=0xFFD4D4D8.</li>
 *   <li>Header font {@code Fonts.getSize(15, INTER_DEFAULT)}; effect rows {@code Fonts.getSize(13, INTER_DEFAULT)}.</li>
 *   <li>Header: title at x+5/y+6.5; {@code potion.png} icon on right (F021 Icons colour).</li>
 *   <li>Effect rows: sprite 8×8, separator 0.5×7, name+level, right-aligned duration.</li>
 *   <li>Scale-around-centre animation per row (1:1 with {@code MathUtil.scale}).</li>
 *   <li>Blink ≤ 120 ticks: discrete 500 ms flip (approximation of {@code MathUtil.blinking+overCol}).</li>
 *   <li>Blur-backed shape deferred — common INFRA blocker for all HUD elements.</li>
 * </ul>
 */
package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.IconsHudSettings;
import Holo.Project.api.feature.settings.PotionsHudEntry;
import Holo.Project.api.feature.settings.PotionsHudSettings;
import Holo.Project.api.feature.settings.PotionsHudState;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.themes.hud1.resources.HudTextures;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public final class PotionsHudRenderer implements HudElementRenderer {

    // ── Layout constants (1:1 with draggables/Potions.java fallback) ──────────
    /** Header height. Original: {@code headerHeight = 16.0F}. */
    private static final float HEADER_H        = 16f;
    /** Initial Y offset for the first row. Original: {@code offset = 7}. */
    private static final float BODY_START_Y    = 7f;
    /** Row height multiplied by animation progress. Original: {@code offset += (int)(11.0F * animation)}. */
    private static final float EFFECT_ROW_H    = 11f;
    /** Minimum container width. Original: {@code maxWidth = 80}. */
    private static final float MIN_WIDTH       = 80f;
    /** Header title X offset. Original: {@code padding = 5.0F}. */
    private static final float HEADER_TEXT_X   = 5f;
    /** Header title Y offset. Original: {@code (int)(getY() + 6.5F)}. */
    private static final float HEADER_TEXT_Y   = 6.5f;
    private static final int   HEADER_ICON_SIZE = 8;
    private static final int   HEADER_ICON_PAD  = 4;
    /** Header icon Y. Original: {@code getY() + 4}. */
    private static final float HEADER_ICON_Y   = 4f;
    /** Effect sprite X. Original: {@code getX() + 5}. */
    private static final float SPRITE_X        = 5f;
    /** Effect sprite Y relative to row centre. Original: {@code (int)centerY - 2}. */
    private static final float SPRITE_Y        = -2f;
    /** Separator X. Original: {@code getX() + 14}. */
    private static final float SEP_X           = 14f;
    /** Separator Y relative to row centre. Original: {@code centerY - 1.0F}. */
    private static final float SEP_Y           = -1f;
    /** Separator width. Original: {@code 0.5}. */
    private static final float SEP_W           = 0.5f;
    /** Separator height. Original: {@code 7.0}. */
    private static final float SEP_H           = 7f;
    /** Effect text X. Original: {@code getX() + 18}. */
    private static final float TEXT_X          = 18f;
    /** Effect text Y relative to row centre. Original: {@code centerY + 1.0F}. */
    private static final float TEXT_Y          = 1f;
    /** Duration right padding. Original: {@code getX() + getWidth() - 5 - durationWidth}. */
    private static final float DUR_RIGHT_PAD   = 5f;
    /** Rounded corner radius. Original: {@code round(4.0F)}. */
    private static final float CORNER_R        = 4f;

    // ── DarkPalette colours (1:1) ─────────────────────────────────────────────
    /** {@code ColorUtil.getRect(0.7F)} in DarkPalette. */
    private static final int   BG_COLOR        = 0xB21B1B22;
    /** {@code ColorUtil.getRectDarker(0.9F)} in DarkPalette. */
    private static final int   BG_DARKER       = 0xE5181820;
    /** {@code ColorUtil.getOutline()} in DarkPalette. */
    private static final int   OUTLINE_COLOR   = 0xFF3B3B42;
    /** {@code ColorUtil.getText()} in DarkPalette. */
    private static final int   TEXT_COLOR      = 0xFFD4D4D8;
    private static final float OUTLINE_THICKNESS = 2f;
    private static final float EDGE_SOFTNESS     = 1f;

    // ── Effect name colours (coloredEffects) ─────────────────────────────────
    /** Beneficial: {@code -11141291 = 0xFF55FF55}. */
    private static final int   COLOR_BENEFICIAL = 0xFF55FF55;
    /** Harmful / blink: {@code -43691 = 0xFFFF5555}. */
    private static final int   COLOR_HARMFUL    = 0xFFFF5555;
    /** Blink threshold. Original: {@code effect.getDuration() <= 120}. */
    private static final int   BLINK_TICKS      = 120;

    // ── Fallback states ───────────────────────────────────────────────────────
    private static final PotionsHudState DEFAULT_STATE = new PotionsHudState() {
        @Override public boolean showHeader()    { return true; }
        @Override public boolean darkenHeader()  { return true; }
        @Override public boolean romanNumerals() { return false; }
        @Override public boolean coloredEffects(){ return true; }
        @Override public @NotNull List<PotionsHudEntry> entries() { return List.of(); }
    };

    private static final IconsHudSettings DEFAULT_ICONS = new IconsHudSettings() {
        @Override public boolean isEnabled()    { return false; }
        @Override public boolean showIcons()    { return true; }
        @Override public boolean coloredIcons() { return false; }
        @Override public boolean iconGradient() { return false; }
        @Override public int     getIconColor() { return TEXT_COLOR; }
    };

    // ── One-shot warning flags ────────────────────────────────────────────────
    private static volatile boolean missingStateWarned;
    private static volatile boolean stateResolutionFailedLogged;
    private static volatile boolean layoutModeWarned;
    private static volatile boolean missingIconsWarned;

    @Override
    @NotNull
    public String elementId() {
        return "potions";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Potions (Theme 1)";
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Render — 1:1 with draggables/Potions.java fallback
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }

        ResolvedPotionsData resolved = resolveState(client);
        List<PotionsHudEntry> entries = resolved.entries();
        PotionsHudSettings settings   = resolved.settings();
        boolean showHeader  = settings.showHeader();
        boolean darkenHdr   = settings.darkenHeader();
        boolean layoutMode  = resolveIsLayoutMode();

        if (entries.isEmpty() && !layoutMode) {
            return;
        }

        FontRenderer headerFont = Fonts.getSize(15, Fonts.Type.INTER_DEFAULT);
        FontRenderer bodyFont   = Fonts.getSize(13, Fonts.Type.INTER_DEFAULT);
        MatrixStack  matrices   = ctx.getMatrices();

        // ── Compute dynamic width (1:1: maxWidth = max(fontPotion.getStringWidth(label+dur)+30, 80)) ──
        float totalWidth = MIN_WIDTH;
        for (PotionsHudEntry entry : entries) {
            float rowW = bodyFont.getStringWidth(entry.label() + entry.durationText()) + 30f;
            if (rowW > totalWidth) {
                totalWidth = rowW;
            }
        }
        if (showHeader) {
            float headerMinW = headerFont.getStringWidth("Potions") + 22f;
            if (headerMinW > totalWidth) {
                totalWidth = headerMinW;
            }
        }

        // ── Compute dynamic height ──────────────────────────────────────────
        float bodyHeight = BODY_START_Y;
        for (PotionsHudEntry entry : entries) {
            bodyHeight += Math.round(EFFECT_ROW_H * entry.visibility());
        }
        float headerH     = showHeader ? HEADER_H : 0f;
        float totalHeight = headerH + bodyHeight;

        // ── Background: split-container with outline (1:1 blurShape pattern, no blur — INFRA) ──
        if (showHeader) {
            int headerColor = darkenHdr ? BG_DARKER : BG_COLOR;
            // Upper half: rounded top corners (TL=4, TR=0, BL=4, BR=0) — 1:1 round(4,0,4,0)
            ShapeRenderer.drawRoundedRect(matrices, x, y, totalWidth, HEADER_H,
                    4f, 0f, 4f, 0f, headerColor);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalWidth, HEADER_H,
                    CORNER_R, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
            // Lower half: rounded bottom corners (TL=0, TR=4, BL=0, BR=4) — 1:1 round(0,4,0,4)
            ShapeRenderer.drawRoundedRect(matrices, x, y + HEADER_H, totalWidth, bodyHeight,
                    0f, 4f, 0f, 4f, BG_COLOR);
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y + HEADER_H, totalWidth, bodyHeight,
                    CORNER_R, OUTLINE_THICKNESS, EDGE_SOFTNESS, 0, OUTLINE_COLOR);
        } else {
            // Single block: all corners rounded — 1:1 round(4)
            ShapeRenderer.drawRoundedRectOutline(matrices, x, y, totalWidth, totalHeight,
                    CORNER_R, OUTLINE_THICKNESS, EDGE_SOFTNESS, BG_COLOR, OUTLINE_COLOR);
        }

        // ── Header content ────────────────────────────────────────────────────
        if (showHeader) {
            // Title: x+5, y+6.5 — 1:1 with font.drawString(matrix, getName(), getX()+padding, getY()+6.5F, getText())
            headerFont.drawString(matrices, "Potions",
                    x + HEADER_TEXT_X, y + HEADER_TEXT_Y, TEXT_COLOR);
            // Icon: textures/potion.png, right side — 1:1 image().setTexture("textures/potion.png") at x+w-8-4
            HudTextures.drawIcon(
                    ctx,
                    HudTextures.POTION,
                    (int) (x + totalWidth - HEADER_ICON_SIZE - HEADER_ICON_PAD),
                    (int) (y + HEADER_ICON_Y),
                    HEADER_ICON_SIZE,
                    resolveIconSettings().getIconColor()   // F021
            );
        }

        if (entries.isEmpty()) {
            return; // layout-mode placeholder: background drawn, no rows
        }

        // ── Effect rows with per-row scale animation ──────────────────────────
        // 1:1 with MathUtil.scale(matrix, centerX, centerY, 1.0F, animation, () -> { ... })
        float offsetY = headerH + BODY_START_Y;
        float centerX = x + totalWidth / 2f;
        boolean blink = (System.currentTimeMillis() / 500L) % 2L == 0L;

        for (PotionsHudEntry entry : entries) {
            float visibility = entry.visibility();
            if (visibility <= 0.01f) {
                continue;
            }

            float centerY = y + offsetY;

            matrices.push();
            applyScaleAround(matrices, centerX, centerY, visibility);

            // Effect sprite: x+5, centerY−2 (8×8)
            drawEffectSprite(ctx, client,
                    (int) (x + SPRITE_X), (int) (centerY + SPRITE_Y),
                    entry.effect(), visibility);

            // Separator: x+14, centerY−1, w=0.5, h=7 — 1:1 rectangle().render(x+14, centerY-1, 0.5, 7)
            ShapeRenderer.drawRoundedRect(matrices,
                    x + SEP_X, centerY + SEP_Y, SEP_W, SEP_H, 0f,
                    applyAlpha(OUTLINE_COLOR, visibility));

            // Effect name — 1:1 fontPotion.drawString(matrix, name+lvl, getX()+18, centerY+1, nameColor)
            int nameColor = applyAlpha(resolveNameColor(entry.effect(), settings), visibility);
            bodyFont.drawString(matrices, entry.label(),
                    x + TEXT_X, centerY + TEXT_Y, nameColor);

            // Duration (right-aligned) — 1:1 fontPotion.drawString(…, getX()+getWidth()-5-fontWidth, centerY+1, …)
            float durationX = x + totalWidth - DUR_RIGHT_PAD
                    - bodyFont.getStringWidth(entry.durationText());
            int durationColor = applyAlpha(resolveDurationColor(entry.durationTicks(), blink), visibility);
            bodyFont.drawString(matrices, entry.durationText(),
                    durationX, centerY + TEXT_Y, durationColor);

            matrices.pop();

            offsetY += Math.round(EFFECT_ROW_H * visibility);
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Helpers
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Replicates {@code MathUtil.scale(matrix, cx, cy, 1f, scale, λ)}.
     * Scales all subsequent draws toward/away from the given pivot point.
     */
    private static void applyScaleAround(
            @NotNull MatrixStack matrices,
            float cx, float cy, float scale
    ) {
        matrices.translate(cx, cy, 0f);
        matrices.scale(scale, scale, 1f);
        matrices.translate(-cx, -cy, 0f);
    }

    /** Draws a status effect sprite (8×8) with alpha multiplier. */
    private static void drawEffectSprite(
            @NotNull DrawContext ctx,
            @NotNull MinecraftClient client,
            int x, int y,
            @NotNull StatusEffectInstance effect,
            float alpha
    ) {
        var sprite = client.getStatusEffectSpriteManager().getSprite(effect.getEffectType());
        if (sprite == null) {
            return;
        }
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, clamp(alpha));
        ctx.drawSpriteStretched(RenderLayer::getGuiTextured, sprite, x, y, 8, 8);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }

    /**
     * Effect name colour.
     * 1:1 with original: beneficial={@code -11141291=0xFF55FF55}, harmful={@code -43691=0xFFFF5555}.
     */
    private static int resolveNameColor(
            @NotNull StatusEffectInstance effect,
            @NotNull PotionsHudSettings settings
    ) {
        if (!settings.coloredEffects()) {
            return TEXT_COLOR;
        }
        return effect.getEffectType().value().isBeneficial() ? COLOR_BENEFICIAL : COLOR_HARMFUL;
    }

    /**
     * Duration text colour.
     * Blink ≤ 120 ticks: discrete 500 ms flip (approximation of {@code MathUtil.blinking + overCol}).
     */
    private static int resolveDurationColor(int ticks, boolean blink) {
        if (ticks == -1 || ticks > BLINK_TICKS) {
            return TEXT_COLOR;
        }
        return blink ? TEXT_COLOR : COLOR_HARMFUL;
    }

    private static int applyAlpha(int color, float alphaFactor) {
        int alpha = Math.round(((color >>> 24) & 0xFF) * clamp(alphaFactor));
        return (alpha << 24) | (color & 0x00FFFFFF);
    }

    private static float clamp(float v) {
        return Math.max(0f, Math.min(1f, v));
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Service resolution
    // ─────────────────────────────────────────────────────────────────────────

    @NotNull
    private static ResolvedPotionsData resolveState(@NotNull MinecraftClient client) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return fallbackState(client, DEFAULT_STATE);
        }
        try {
            PotionsHudState state = core.services().get(PotionsHudState.class).orElse(null);
            if (state != null) {
                return new ResolvedPotionsData(state, state.entries());
            }
            warnMissingState();
            PotionsHudSettings settings = core.services().get(PotionsHudSettings.class).orElse(DEFAULT_STATE);
            return fallbackState(client, settings);
        } catch (IllegalStateException e) {
            if (!stateResolutionFailedLogged) {
                stateResolutionFailedLogged = true;
                HoloLogger.error("PotionsHudRenderer: failed to resolve potion HUD services; using fallback", e);
            }
            return fallbackState(client, DEFAULT_STATE);
        }
    }

    @NotNull
    private static ResolvedPotionsData fallbackState(
            @NotNull MinecraftClient client,
            @NotNull PotionsHudSettings settings
    ) {
        if (client.player == null) {
            return new ResolvedPotionsData(settings, List.of());
        }
        ArrayList<PotionsHudEntry> entries = new ArrayList<>(client.player.getStatusEffects().size());
        for (StatusEffectInstance effect : client.player.getStatusEffects()) {
            entries.add(PotionsHudEntry.from(effect, settings.romanNumerals(), 1.0f));
        }
        return new ResolvedPotionsData(settings, entries.isEmpty() ? List.of() : List.copyOf(entries));
    }

    private static void warnMissingState() {
        if (missingStateWarned) {
            return;
        }
        missingStateWarned = true;
        HoloLogger.warn("PotionsHudRenderer: PotionsHudState service is missing; falling back to live player effects");
    }

    private static boolean resolveIsLayoutMode() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) {
                return false;
            }
            return core.services().get(HudManagerService.class)
                    .map(HudManagerService::isLayoutMode)
                    .orElseGet(() -> {
                        if (!layoutModeWarned) {
                            layoutModeWarned = true;
                            HoloLogger.warn("PotionsHudRenderer: HudManagerService missing; layout placeholder disabled");
                        }
                        return false;
                    });
        } catch (Exception e) {
            if (!layoutModeWarned) {
                layoutModeWarned = true;
                HoloLogger.error("PotionsHudRenderer: failed to probe HudManagerService layout mode", e);
            }
            return false;
        }
    }

    private static IconsHudSettings resolveIconSettings() {
        try {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core == null || !core.isInitialized()) {
                return DEFAULT_ICONS;
            }
            return core.services().get(IconsHudSettings.class).orElseGet(() -> {
                if (!missingIconsWarned) {
                    missingIconsWarned = true;
                    HoloLogger.warn("PotionsHudRenderer: IconsHudSettings missing — using TEXT_COLOR for icons");
                }
                return DEFAULT_ICONS;
            });
        } catch (Exception e) {
            if (!missingIconsWarned) {
                missingIconsWarned = true;
                HoloLogger.error("PotionsHudRenderer: failed to resolve IconsHudSettings", e);
            }
            return DEFAULT_ICONS;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Internal records
    // ─────────────────────────────────────────────────────────────────────────

    private record ResolvedPotionsData(
            @NotNull PotionsHudSettings settings,
            @NotNull List<PotionsHudEntry> entries
    ) {
    }
}
