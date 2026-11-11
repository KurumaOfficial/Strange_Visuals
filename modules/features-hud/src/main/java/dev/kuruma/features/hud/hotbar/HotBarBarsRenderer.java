package dev.kuruma.features.hud.hotbar;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

import java.util.Locale;

/**
 * Soup-style {@code Bars} health, armor, food, air and experience rows.
 *
 * <p>Only active in {@code Bars} mode. The vanilla status rows are suppressed by the HUD service,
 * so a broken bar render is visible instead of silently mixing both styles.</p>
 */
final class HotBarBarsRenderer {
    static final int HEALTH_START = HudPaint.multDark(-52429, 0.6f);
    static final int HEALTH_END = -43691;
    static final int ABSORPTION_START = HudPaint.multDark(-22016, 0.6f);
    static final int ABSORPTION_END = -8909;
    static final int ARMOR_START = HudPaint.multDark(-12285697, 0.6f);
    static final int ARMOR_END = -10048769;
    static final int FOOD_START = HudPaint.multDark(-30720, 0.6f);
    static final int FOOD_END = -21965;
    static final int AIR_START = HudPaint.multDark(-16733441, 0.6f);
    static final int AIR_END = -13382401;
    static final int EXPERIENCE_START = HudPaint.multDark(-16711936, 0.6f);
    static final int EXPERIENCE_END = -11141291;

    private static final Identifier HEALTH_ICON = icon("hp");
    private static final Identifier ARMOR_ICON = icon("armor");
    private static final Identifier FOOD_ICON = icon("food");
    private static final Identifier AIR_ICON = icon("air");
    private static final int ICON_SIZE = 6;
    private static final int SOURCE_ICON_SIZE = 32;
    private static final int BAR_TEXT_SIZE = 12;
    private static final float GLOW_SOFTNESS = 5.0f;

    private HotBarBarsRenderer() {
    }

    static void render(
        GuiGraphics graphics,
        Player player,
        HotBarSettings settings,
        HotBarState state,
        ThemePalette palette,
        int guiWidth,
        int guiHeight
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.gameMode == null || !minecraft.gameMode.canHurtPlayer()) {
            return;
        }

        int centerX = guiWidth / 2;
        int healthX = centerX - HotBarGeometry.BARS_OFFSET;
        int healthY = guiHeight - HotBarGeometry.BARS_TOP_OFFSET
            + HotBarGeometry.BARS_ROW_OFFSET;
        int hungerX = centerX + HotBarGeometry.BARS_OFFSET - HotBarGeometry.BARS_WIDTH;

        renderHealth(
            graphics,
            player,
            settings,
            state,
            palette,
            healthX,
            healthY
        );
        if (state.displayedArmor() > 0.0f) {
            renderArmor(
                graphics,
                settings,
                state,
                palette,
                healthX,
                healthY - HotBarGeometry.BARS_ROW_GAP
            );
        }
        renderHunger(
            graphics,
            player,
            settings,
            state,
            palette,
            hungerX,
            healthY
        );
        if (player.getAirSupply() < player.getMaxAirSupply()) {
            renderAir(
                graphics,
                player,
                settings,
                state,
                palette,
                hungerX,
                healthY - HotBarGeometry.BARS_ROW_GAP
            );
        }
        if (settings.experienceBar()) {
            renderExperience(
                graphics,
                player,
                settings,
                centerX - HotBarGeometry.BARS_OFFSET,
                guiHeight - HotBarGeometry.EXP_BAR_BOTTOM_OFFSET
            );
        }
    }

    private static void renderHealth(
        GuiGraphics graphics,
        Player player,
        HotBarSettings settings,
        HotBarState state,
        ThemePalette palette,
        int x,
        int y
    ) {
        barPanel(graphics, x, y, palette);
        int filled = fillWidth(state.displayedHealth() / player.getMaxHealth());
        drawFill(graphics, settings, x, y, filled, HEALTH_START, HEALTH_END, false);

        float maxAbsorption = player.getMaxAbsorption();
        if (state.displayedAbsorption() > 0.0f && maxAbsorption > 0.0f) {
            int absorptionWidth = fillWidth(state.displayedAbsorption() / maxAbsorption);
            drawGlow(graphics, settings, x, y, absorptionWidth, ABSORPTION_END);
            drawGradient(
                graphics,
                x + 1,
                y + 1,
                absorptionWidth - 2,
                HotBarGeometry.BARS_HEIGHT - 2,
                ABSORPTION_START,
                ABSORPTION_END,
                false
            );
        }

        if (settings.barsText()) {
            String text = String.format(
                Locale.ROOT,
                "%.1f",
                state.displayedHealth() + state.displayedAbsorption()
            );
            drawBarText(graphics, text, x, y, palette);
        }
        drawIcon(graphics, HEALTH_ICON, x + 2, y + 1, palette);
    }

    private static void renderArmor(
        GuiGraphics graphics,
        HotBarSettings settings,
        HotBarState state,
        ThemePalette palette,
        int x,
        int y
    ) {
        barPanel(graphics, x, y, palette);
        int filled = fillWidth(state.displayedArmor() / 20.0f);
        drawFill(graphics, settings, x, y, filled, ARMOR_START, ARMOR_END, false);
        if (settings.barsText()) {
            drawBarText(graphics, String.format(Locale.ROOT, "%.0f", state.displayedArmor()), x, y, palette);
        }
        drawIcon(graphics, ARMOR_ICON, x + 2, y + 1, palette);
    }

    private static void renderHunger(
        GuiGraphics graphics,
        Player player,
        HotBarSettings settings,
        HotBarState state,
        ThemePalette palette,
        int x,
        int y
    ) {
        barPanel(graphics, x, y, palette);
        float total = state.displayedFood() + player.getFoodData().getSaturationLevel();
        int filled = fillWidth(total / 40.0f);
        int barX = x + HotBarGeometry.BARS_WIDTH - filled;
        drawFill(graphics, settings, barX, y, filled, FOOD_START, FOOD_END, true);
        if (settings.barsText()) {
            drawBarText(graphics, String.format(Locale.ROOT, "%.0f", total), x, y, palette);
        }
        drawIcon(graphics, FOOD_ICON, x + HotBarGeometry.BARS_WIDTH - 8, y + 1, palette);
    }

    private static void renderAir(
        GuiGraphics graphics,
        Player player,
        HotBarSettings settings,
        HotBarState state,
        ThemePalette palette,
        int x,
        int y
    ) {
        barPanel(graphics, x, y, palette);
        int filled = fillWidth(state.displayedAir() / player.getMaxAirSupply());
        int barX = x + HotBarGeometry.BARS_WIDTH - filled;
        drawFill(graphics, settings, barX, y, filled, AIR_START, AIR_END, true);
        if (settings.barsText()) {
            drawBarText(graphics, String.format(Locale.ROOT, "%.0f", state.displayedAir()), x, y, palette);
        }
        drawIcon(graphics, AIR_ICON, x + HotBarGeometry.BARS_WIDTH - 8, y + 1, palette);
    }

    private static void renderExperience(
        GuiGraphics graphics,
        Player player,
        HotBarSettings settings,
        int x,
        int y
    ) {
        int filled = (int) (HotBarGeometry.EXP_BAR_WIDTH
            * Math.max(0.0f, Math.min(1.0f, player.experienceProgress)));
        if (filled <= 0) {
            return;
        }
        if (settings.barsGlow()) {
            KurumaRender.gradientRoundedRect(
                graphics,
                x,
                y,
                filled,
                HotBarGeometry.EXP_BAR_HEIGHT,
                HotBarGeometry.BARS_RADIUS,
                1.5f,
                HudPaint.multiplyAlpha(EXPERIENCE_END, 0.2f),
                HudPaint.multiplyAlpha(EXPERIENCE_END, 0.2f),
                HudPaint.multiplyAlpha(EXPERIENCE_END, 0.2f),
                HudPaint.multiplyAlpha(EXPERIENCE_END, 0.2f)
            );
        }
        drawGradient(
            graphics,
            x + 1,
            y + 1,
            filled - 2,
            HotBarGeometry.EXP_BAR_HEIGHT - 2,
            EXPERIENCE_START,
            EXPERIENCE_END,
            false
        );
    }

    private static void barPanel(
        GuiGraphics graphics,
        int x,
        int y,
        ThemePalette palette
    ) {
        HudPaint.panel(
            graphics,
            x,
            y,
            HotBarGeometry.BARS_WIDTH,
            HotBarGeometry.BARS_HEIGHT,
            HotBarGeometry.BARS_RADIUS,
            palette
        );
    }

    private static int fillWidth(float progress) {
        float clamped = Math.max(0.0f, Math.min(1.0f, progress));
        return (int) (HotBarGeometry.BARS_WIDTH * clamped);
    }

    private static void drawFill(
        GuiGraphics graphics,
        HotBarSettings settings,
        int x,
        int y,
        int filled,
        int start,
        int end,
        boolean rightToLeft
    ) {
        if (filled <= 0) {
            return;
        }
        drawGlow(graphics, settings, x, y, filled, end);
        drawGradient(
            graphics,
            x + 1,
            y + 1,
            filled - 2,
            HotBarGeometry.BARS_HEIGHT - 2,
            start,
            end,
            rightToLeft
        );
    }

    private static void drawGlow(
        GuiGraphics graphics,
        HotBarSettings settings,
        int x,
        int y,
        int filled,
        int color
    ) {
        if (!settings.barsGlow() || filled <= 0) {
            return;
        }
        int glow = HudPaint.multiplyAlpha(color, 0.2f);
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            filled,
            HotBarGeometry.BARS_HEIGHT,
            HotBarGeometry.BARS_RADIUS,
            GLOW_SOFTNESS,
            glow,
            glow,
            glow,
            glow
        );
    }

    private static void drawGradient(
        GuiGraphics graphics,
        int x,
        int y,
        int width,
        int height,
        int start,
        int end,
        boolean rightToLeft
    ) {
        if (width <= 0 || height <= 0) {
            return;
        }
        int left = rightToLeft ? end : start;
        int right = rightToLeft ? start : end;
        KurumaRender.gradientRoundedRect(
            graphics,
            x,
            y,
            width,
            height,
            HotBarGeometry.BARS_RADIUS - 1,
            0.5f,
            left,
            right,
            left,
            right
        );
    }

    private static void drawBarText(
        GuiGraphics graphics,
        String text,
        int x,
        int y,
        ThemePalette palette
    ) {
        float width = KurumaFonts.width(text, BAR_TEXT_SIZE, KurumaFontFamily.INTER_BOLD);
        int textX = Math.round(x + HotBarGeometry.BARS_WIDTH / 2.0f - width / 2.0f);
        int textY = y + Math.max(1, (HotBarGeometry.BARS_HEIGHT - 8) / 2);
        KurumaRender.text(
            graphics,
            text,
            textX,
            textY,
            palette.textColor(),
            BAR_TEXT_SIZE,
            KurumaFontFamily.INTER_BOLD
        );
    }

    private static void drawIcon(
        GuiGraphics graphics,
        Identifier icon,
        int x,
        int y,
        ThemePalette palette
    ) {
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            icon,
            x,
            y,
            0.0f,
            0.0f,
            ICON_SIZE,
            ICON_SIZE,
            SOURCE_ICON_SIZE,
            SOURCE_ICON_SIZE,
            palette.textColor()
        );
    }

    private static Identifier icon(String name) {
        return Identifier.fromNamespaceAndPath(
            "kuruma_features_hud",
            "textures/hud/hotbar/" + name + ".png"
        );
    }
}
