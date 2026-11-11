package dev.kuruma.features.hud.watermark;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.features.hud.icons.IconStyle;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

import java.util.Objects;

/**
 * Soup-compatible Watermark renderer.
 *
 * <p>Default Mono/FPS geometry: a 16 px panel at the configured position, 5 px horizontal padding,
 * an 8 px frame icon at {@code x-1, y+4} and regular Inter 15 text at {@code x+10, y+6.5}. All
 * strings and widths are cached by the state/metrics pair; render allocates no collections and
 * builds no number strings.</p>
 */
final class WatermarkRenderer {
    private static final String NAMESPACE = "kuruma_features_hud";
    private static final WatermarkComponent[] COMPONENT_VALUES = WatermarkComponent.values();
    private static final int FONT_SIZE = 15;
    private static final float TEXT_Y_OFFSET = 5.0f;
    private static final float ICON_Y_OFFSET = 4.0f;
    private static final float ICON_X_OFFSET = -1.0f;
    private static final int COMPONENT_ICON_SIZE = 8;
    private static final int SOURCE_ICON_SIZE = 32;
    private static final int CLIENT_ICON_SOURCE_SIZE = 256;
    private static final float CLIENT_ICON_SIZE = 14.8f;

    private final WatermarkSettings settings;
    private final WatermarkState state;
    private final WatermarkMetrics metrics;
    private final ThemeService theme;
    private final IconStyle iconStyle;
    private final WatermarkLayout layout = new WatermarkLayout();
    private final WatermarkComponent[] components = new WatermarkComponent[WatermarkLayout.MAX_COMPONENTS];
    private final float[] widths = new float[WatermarkLayout.MAX_COMPONENTS];
    private final Identifier[] iconIds = new Identifier[COMPONENT_VALUES.length];

    WatermarkRenderer(
        WatermarkSettings settings,
        WatermarkState state,
        ThemeService theme,
        IconStyle iconStyle
    ) {
        this.settings = settings;
        this.state = state;
        this.metrics = new WatermarkMetrics();
        this.theme = theme;
        this.iconStyle = Objects.requireNonNull(iconStyle, "iconStyle");
        for (WatermarkComponent component : COMPONENT_VALUES) {
            String path = component.iconTexture();
            iconIds[component.ordinal()] = path == null
                ? null
                : Identifier.fromNamespaceAndPath(NAMESPACE, path);
        }
    }

    void render(GuiGraphics graphics, int x, int y) {
        int count = collectComponents();
        if (count == 0) {
            return;
        }
        for (int i = 0; i < count; i++) {
            widths[i] = metrics.width(components[i], state, iconStyle.showIcons());
        }
        WatermarkStyle style = settings.style();
        layout.compute(style, components, widths, count);
        if (style == WatermarkStyle.MONO) {
            renderMono(graphics, x, y);
        } else {
            renderSplit(graphics, x, y);
        }
    }

    private int collectComponents() {
        int count = 0;
        for (WatermarkComponent component : COMPONENT_VALUES) {
            if (settings.isEnabled(component)) {
                components[count++] = component;
            }
        }
        return count;
    }

    private void renderMono(GuiGraphics graphics, int x, int y) {
        boolean hasIcon = components[0] == WatermarkComponent.ICON;
        ThemePalette palette = theme.palette();
        float currentY = y;

        for (int line = 0; line < layout.lineCount(); line++) {
            int start = layout.lineStart(line);
            int end = layout.lineEnd(line);
            boolean iconInLine = start == 0 && hasIcon;
            float lineContentWidth = 0.0f;
            int nonIconCount = 0;
            for (int i = start; i < end; i++) {
                if (i != 0 || !iconInLine) {
                    lineContentWidth += widths[i];
                    nonIconCount++;
                }
            }
            if (nonIconCount > 1) {
                lineContentWidth += WatermarkLayout.SEPARATOR_SPACING * (nonIconCount - 1);
            }

            float iconWidth = iconInLine ? WatermarkLayout.LINE_HEIGHT : 0.0f;
            float gapWidth = iconInLine ? WatermarkLayout.ICON_GAP : 0.0f;
            float backgroundX = x + iconWidth + gapWidth;

            if (lineContentWidth > 0.0f && settings.showBackground()) {
                HudPaint.panel(
                    graphics,
                    backgroundX,
                    currentY,
                    lineContentWidth + WatermarkLayout.PADDING * 2.0f,
                    WatermarkLayout.LINE_HEIGHT,
                    palette
                );
            }

            float currentX = x;
            for (int i = start; i < end; i++) {
                int local = i - start;
                if (local == 1 && iconInLine) {
                    currentX = backgroundX + WatermarkLayout.PADDING;
                } else if (local == 0 && !iconInLine) {
                    currentX = backgroundX + WatermarkLayout.PADDING;
                }
                renderComponent(graphics, components[i], currentX, currentY, palette);
                currentX += widths[i];
                boolean isIconInList = local == 0 && iconInLine;
                if (!isIconInList && i < end - 1) {
                    currentX += WatermarkLayout.SEPARATOR_SPACING;
                }
            }

            renderMonoSeparators(graphics, start, end, iconInLine, backgroundX, currentY, palette);
            currentY += WatermarkLayout.LINE_HEIGHT + WatermarkLayout.LINE_GAP;
        }
    }

    private void renderMonoSeparators(
        GuiGraphics graphics,
        int start,
        int end,
        boolean iconInLine,
        float backgroundX,
        float y,
        ThemePalette palette
    ) {
        int separatorColor = separatorColor(palette);
        float currentX = 0.0f;
        for (int local = 0; local < end - start - 1; local++) {
            int index = start + local;
            if (local == 0 && iconInLine) {
                currentX += widths[index];
                continue;
            }
            if (local == 1 && iconInLine) {
                currentX = backgroundX + WatermarkLayout.PADDING;
            } else if (local == 0) {
                currentX = backgroundX + WatermarkLayout.PADDING;
            }
            currentX += widths[index];
            float separatorX = currentX + WatermarkLayout.SEPARATOR_SPACING * 0.5f;
            HudPaint.divider(
                graphics,
                separatorX,
                y + 4.0f,
                WatermarkLayout.LINE_HEIGHT - 8.0f,
                separatorColor
            );
            currentX += WatermarkLayout.SEPARATOR_SPACING;
        }
    }

    private void renderSplit(GuiGraphics graphics, int x, int y) {
        ThemePalette palette = theme.palette();
        float currentY = y;
        for (int line = 0; line < layout.lineCount(); line++) {
            int start = layout.lineStart(line);
            int end = layout.lineEnd(line);
            float currentX = x;
            for (int i = start; i < end; i++) {
                WatermarkComponent component = components[i];
                float fullWidth = component == WatermarkComponent.ICON
                    ? widths[i]
                    : widths[i] + WatermarkLayout.PADDING * 2.0f;
                if (component != WatermarkComponent.ICON && settings.showBackground()) {
                    HudPaint.panel(
                        graphics,
                        currentX,
                        currentY,
                        fullWidth,
                        WatermarkLayout.LINE_HEIGHT,
                        palette
                    );
                }
                float renderX = component == WatermarkComponent.ICON
                    ? currentX
                    : currentX + WatermarkLayout.PADDING;
                renderComponent(graphics, component, renderX, currentY, palette);
                currentX += fullWidth;
                if (i < end - 1) {
                    currentX += WatermarkLayout.ICON_GAP;
                }
            }
            currentY += WatermarkLayout.LINE_HEIGHT + WatermarkLayout.LINE_GAP;
        }
    }

    private void renderComponent(
        GuiGraphics graphics,
        WatermarkComponent component,
        float x,
        float y,
        ThemePalette palette
    ) {
        boolean icons = iconStyle.showIcons();
        float textX = icons ? x + WatermarkMetrics.ICON_OFFSET : x;
        switch (component) {
            case ICON -> renderClientIcon(graphics, x, y, palette);
            case CLIENT_NAME -> drawText(graphics, "Kuruma", x, y, clientNameColor());
            case ROLE -> {
                if (icons) {
                    drawComponentIcon(graphics, component, x, y);
                }
                drawText(graphics, "USER", textX, y, palette.textColor());
            }
            case USER -> {
                if (icons) {
                    drawComponentIcon(graphics, component, x, y);
                }
                drawText(graphics, state.userText(), textX, y, palette.textColor());
            }
            case FPS -> {
                if (icons) {
                    drawComponentIcon(graphics, component, x, y);
                }
                drawText(graphics, state.fpsText(), textX, y, palette.textColor());
            }
            case SERVER_IP -> {
                if (icons) {
                    drawComponentIcon(graphics, component, x, y);
                }
                drawText(graphics, state.serverText(), textX, y, palette.textColor());
            }
            case PING -> {
                if (icons) {
                    drawComponentIcon(graphics, component, x, y);
                }
                drawText(graphics, state.pingText(), textX, y, palette.textColor());
            }
            case MEMORY -> {
                if (icons) {
                    drawComponentIcon(graphics, component, x, y);
                }
                drawText(graphics, state.memoryText(), textX, y, palette.textColor());
            }
            case CPU -> {
                if (icons) {
                    drawComponentIcon(graphics, component, x, y);
                }
                drawText(graphics, state.cpuText(), textX, y, palette.textColor());
            }
        }
    }

    private void renderClientIcon(GuiGraphics graphics, float x, float y, ThemePalette palette) {
        if (settings.showBackground()) {
            HudPaint.panel(graphics, x, y, WatermarkLayout.LINE_HEIGHT, WatermarkLayout.LINE_HEIGHT, palette);
        }
        float offset = (WatermarkLayout.LINE_HEIGHT - CLIENT_ICON_SIZE) * 0.5f;
        float iconX = Math.round(x + offset);
        float iconY = Math.round(y + offset + 0.5f);
        Identifier icon = iconIds[WatermarkComponent.ICON.ordinal()];
        int color = HudPaint.fadeClientColor(theme.primaryClientColor());
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            icon,
            (int) iconX,
            (int) iconY,
            0.0f,
            0.0f,
            Math.round(CLIENT_ICON_SIZE),
            Math.round(CLIENT_ICON_SIZE),
            CLIENT_ICON_SOURCE_SIZE,
            CLIENT_ICON_SOURCE_SIZE,
            CLIENT_ICON_SOURCE_SIZE,
            CLIENT_ICON_SOURCE_SIZE,
            color
        );
    }

    private void drawComponentIcon(
        GuiGraphics graphics,
        WatermarkComponent component,
        float x,
        float y
    ) {
        Identifier icon = iconIds[component.ordinal()];
        if (icon == null) {
            return;
        }
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            icon,
            Math.round(x + ICON_X_OFFSET),
            Math.round(y + ICON_Y_OFFSET),
            0.0f,
            0.0f,
            COMPONENT_ICON_SIZE,
            COMPONENT_ICON_SIZE,
            SOURCE_ICON_SIZE,
            SOURCE_ICON_SIZE,
            SOURCE_ICON_SIZE,
            SOURCE_ICON_SIZE,
            iconStyle.color(theme)
        );
    }

    private static void drawText(
        GuiGraphics graphics,
        String text,
        float x,
        float y,
        int color
    ) {
        KurumaRender.text(
            graphics,
            text,
            Math.round(x),
            Math.round(y + TEXT_Y_OFFSET),
            color,
            FONT_SIZE,
            KurumaFontFamily.INTER
        );
    }

    private int separatorColor(ThemePalette palette) {
        if (!settings.coloredSeparators()) {
            return HudPaint.multBright(
                HudPaint.multiplyAlpha(palette.outlineColor(), 0.75f),
                0.5f
            );
        }
        return settings.separatorGradient()
            ? HudPaint.fadeClientColor(theme.primaryClientColor())
            : theme.primaryClientColor();
    }

    private int clientNameColor() {
        int primary = theme.primaryClientColor();
        return HudPaint.mix(HudPaint.darker(primary), HudPaint.brighter(primary), 0.5f);
    }
}
