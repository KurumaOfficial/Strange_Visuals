package dev.kuruma.features.hud.moduleslist;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.SdfPanelBatchRenderState;
import dev.kuruma.render.text.GuiTextBatchRenderState;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.GuiGraphics;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Soup-compatible ModulesList renderer.
 *
 * <p>Mirrors Soup's fallback path: {@code padding=4}, {@code lineHeight=12}, {@code sideLineWidth=2.5},
 * a 3 px rounded 70% panel per row, a 100 ms linear slide/fade, Soup's index-based color gradients
 * and right/left alignment around the GUI centre. The feature list, localized names and widths are
 * rebuilt on client tick or locale change only; the render loop uses pre-sized arrays and cached
 * strings.</p>
 */
final class ModulesListRenderer {
    static final int FONT_SIZE = 15;
    static final float PADDING = 4.0f;
    static final float LINE_HEIGHT = 12.0f;
    static final float SIDE_LINE_WIDTH = 2.5f;
    static final float SLIDE_DISTANCE = 20.0f;
    static final float PLACEHOLDER_PADDING = 5.0f;
    static final float PLACEHOLDER_HEIGHT = 16.0f;
    static final int DEFAULT_RIGHT_OFFSET = 105;

    private static final float ANIMATION_THRESHOLD = 0.01f;
    private static final float RIGHT_GAP = -0.4f;
    private static final float LEFT_GAP = -2.1f;
    private static final float TEXT_Y_OFFSET = 4.0f;
    private static final float SIDE_LINE_EXTRA_HEIGHT = 0.45f;
    private static final int SIDE_LINE_GRADIENT_STEP = 20;
    private static final int TEXT_GRADIENT_STEP = 70;
    private static final int PLACEHOLDER_NONE = 0;
    private static final int PLACEHOLDER_HUD_ONLY = 1;
    private static final int PLACEHOLDER_DEFAULT = 2;
    private static final String[] EXCLUDED_IDS = {"language", "bright", "fog", "time", "light"};
    private static final ModulesListRowState[] EMPTY_ROWS = new ModulesListRowState[0];

    private final ModulesListSettings settings;
    private final ThemeService theme;
    private final FeatureCatalog catalog;
    private final LocalizationService localization;
    private final ModulesListRowState hudRow = ModulesListRowState.category("HUD");
    private final ModulesListRowState worldRow = ModulesListRowState.category("World");
    private final String[] placeholderTexts = new String[3];
    private final float[] placeholderWidths = new float[3];

    private List<Feature> features;
    private ModulesListRowState[] rows = EMPTY_ROWS;
    private ModulesListRowState[] sorted = EMPTY_ROWS;
    private ModulesListRowState[] rowStates = EMPTY_ROWS;
    private float[] rowY = new float[0];
    private float[] rowAnimation = new float[0];
    private float[] rowTextX = new float[0];
    private float[] rowLineX = new float[0];
    private int[] rowLineColor = new int[0];
    private int[] rowTextColor = new int[0];
    private int visibleCount;
    private float cachedMaxWidth;
    private KurumaLocale nameLocale;
    private boolean nameLowercase;
    private boolean nameRefreshNeeded = true;
    private boolean ticked;
    private int placeholderIndex = PLACEHOLDER_DEFAULT;

    ModulesListRenderer(
        ModulesListSettings settings,
        ThemeService theme,
        FeatureCatalog catalog,
        LocalizationService localization
    ) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.localization = Objects.requireNonNull(localization, "localization");
        hudRow.name(hudRow.categoryLabel());
        worldRow.name(worldRow.categoryLabel());
    }

    /**
     * Clears cached rows so a re-enabled feature starts from a clean state.
     */
    void reset() {
        features = null;
        rows = EMPTY_ROWS;
        sorted = EMPTY_ROWS;
        visibleCount = 0;
        cachedMaxWidth = 0.0f;
        nameLocale = null;
        nameRefreshNeeded = true;
        ticked = false;
        placeholderIndex = PLACEHOLDER_DEFAULT;
        hudRow.reset();
        worldRow.reset();
    }

    /**
     * Rebuilds animations, ordering and row positions once per client tick.
     */
    void tick() {
        ensureRows();
        long now = System.currentTimeMillis();
        refreshNamesIfNeeded();

        boolean anyHud = false;
        boolean anyWorld = false;
        for (int i = 0; i < rows.length; i++) {
            ModulesListRowState row = rows[i];
            Feature feature = row.feature();
            boolean enabled = catalog.isEnabled(feature.id());
            FeatureCategory category = feature.category();
            if (enabled) {
                if (category == FeatureCategory.HUD) {
                    anyHud = true;
                } else if (category == FeatureCategory.WORLD) {
                    anyWorld = true;
                }
            }
            row.target(enabled && !isExcluded(feature.id()) && !isCategoryRow(category), now);
        }
        hudRow.target(anyHud, now);
        worldRow.target(anyWorld, now);

        int count = 0;
        for (int i = 0; i < rows.length; i++) {
            if (rows[i].value(now) > ANIMATION_THRESHOLD) {
                sorted[count++] = rows[i];
            }
        }
        if (hudRow.value(now) > ANIMATION_THRESHOLD) {
            sorted[count++] = hudRow;
        }
        if (worldRow.value(now) > ANIMATION_THRESHOLD) {
            sorted[count++] = worldRow;
        }
        sortVisible(count);

        float targetY = 0.0f;
        for (int i = 0; i < count; i++) {
            sorted[i].targetY(targetY);
            targetY += LINE_HEIGHT;
        }
        for (int i = 0; i < count; i++) {
            sorted[i].interpolateY();
        }
        visibleCount = count;
        updatePlaceholder();
        ticked = true;
    }

    /**
     * Draws the list at the supplied top-left position.
     *
     * @param graphics target GUI graphics
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     */
    void render(GuiGraphics graphics, int x, int y) {
        if (!ticked) {
            tick();
        }
        long now = System.currentTimeMillis();
        if (visibleCount == 0) {
            renderPlaceholder(graphics, x, y);
            return;
        }

        ThemePalette palette = theme.palette();
        int primary = theme.primaryClientColor();
        boolean sideLine = settings.sideLine();
        boolean gradientSideLine = settings.gradientSideLine();
        boolean gradientText = settings.gradientText();
        boolean rightSide = x > graphics.guiWidth() / 2.0f;
        float totalWidth = cachedMaxWidth + PADDING * 2.0f + (sideLine ? SIDE_LINE_WIDTH : 0.0f);
        int lineIndex = 0;
        int visible = 0;
        ensureRowBuffers(sorted.length);
        boolean batchPanels = KurumaRender.panelBatchEnabled();
        boolean batchText = KurumaRender.textBatchEnabled();
        SdfPanelBatchRenderState.Builder panelBatch = null;
        GuiTextBatchRenderState.Builder textBatch = null;

        for (int i = 0; i < visibleCount; i++) {
            ModulesListRowState row = sorted[i];
            float animation = row.value(now);
            if (animation < ANIMATION_THRESHOLD) {
                continue;
            }

            float textWidth = row.nameWidth();
            float lineWidth = textWidth + PADDING * 2.0f + (sideLine ? SIDE_LINE_WIDTH : 0.0f);
            float backgroundWidth = textWidth + PADDING * 2.0f;
            float backgroundX;
            float textX;
            float lineX;
            if (rightSide) {
                backgroundX = x + totalWidth - lineWidth
                    + (sideLine ? SIDE_LINE_WIDTH + RIGHT_GAP : 0.0f);
                textX = backgroundX + PADDING;
                lineX = x + totalWidth - SIDE_LINE_WIDTH;
            } else {
                backgroundX = x + (sideLine ? SIDE_LINE_WIDTH + LEFT_GAP : 0.0f);
                textX = backgroundX + PADDING;
                lineX = x;
            }

            float animatedY = y + row.currentY();
            float slideOffset = (1.0f - animation) * SLIDE_DISTANCE * (rightSide ? 1.0f : -1.0f);
            float slidBackgroundX = backgroundX + slideOffset;

            int lineColor;
            if (sideLine) {
                lineColor = gradientSideLine
                    ? HudPaint.fadeClientColor(primary, lineIndex * SIDE_LINE_GRADIENT_STEP)
                    : primary;
            } else {
                lineColor = primary;
            }
            int textColor = gradientText
                ? (gradientSideLine
                    ? lineColor
                    : HudPaint.fadeClientColor(primary, lineIndex * TEXT_GRADIENT_STEP))
                : palette.textColor();

            rowStates[visible] = row;
            rowY[visible] = animatedY;
            rowAnimation[visible] = animation;
            rowTextX[visible] = textX + slideOffset;
            rowLineX[visible] = lineX + slideOffset;
            rowLineColor[visible] = lineColor;
            rowTextColor[visible] = textColor;
            visible++;

            if (settings.showBackground()) {
                if (batchPanels) {
                    if (panelBatch == null) {
                        panelBatch = KurumaRender.panelBatch(graphics, visibleCount * 2);
                    }
                    if (panelBatch != null) {
                        HudPaint.panel(
                            panelBatch,
                            slidBackgroundX,
                            animatedY,
                            backgroundWidth,
                            LINE_HEIGHT,
                            palette,
                            animation
                        );
                    }
                } else {
                    HudPaint.panel(
                        graphics,
                        slidBackgroundX,
                        animatedY,
                        backgroundWidth,
                        LINE_HEIGHT,
                        palette,
                        animation
                    );
                }
            }
            lineIndex++;
        }

        KurumaRender.submitPanelBatch(graphics, panelBatch);
        for (int i = 0; i < visible; i++) {
            if (sideLine) {
                KurumaRender.solidQuad(
                    graphics,
                    rowLineX[i],
                    rowY[i],
                    SIDE_LINE_WIDTH,
                    LINE_HEIGHT + SIDE_LINE_EXTRA_HEIGHT,
                    HudPaint.multiplyAlpha(rowLineColor[i], rowAnimation[i])
                );
            }
            int textColor = HudPaint.multiplyAlpha(rowTextColor[i], rowAnimation[i]);
            if (batchText) {
                if (textBatch == null) {
                    textBatch = KurumaRender.textBatch(
                        graphics,
                        FONT_SIZE,
                        KurumaFontFamily.INTER_BOLD,
                        visibleCount
                    );
                }
                if (textBatch != null) {
                    textBatch.add(
                        rowStates[i].name(),
                        Math.round(rowTextX[i]),
                        Math.round(rowY[i] + TEXT_Y_OFFSET),
                        textColor,
                        rowStates[i].nameWidth()
                    );
                }
            } else {
                KurumaRender.text(
                    graphics,
                    rowStates[i].name(),
                    Math.round(rowTextX[i]),
                    Math.round(rowY[i] + TEXT_Y_OFFSET),
                    textColor,
                    FONT_SIZE,
                    KurumaFontFamily.INTER_BOLD
                );
            }
        }
        KurumaRender.submitTextBatch(graphics, textBatch);
    }

    private void ensureRowBuffers(int size) {
        if (rowStates.length >= size) {
            return;
        }
        rowStates = new ModulesListRowState[size];
        rowY = new float[size];
        rowAnimation = new float[size];
        rowTextX = new float[size];
        rowLineX = new float[size];
        rowLineColor = new int[size];
        rowTextColor = new int[size];
    }

    private void renderPlaceholder(GuiGraphics graphics, int x, int y) {
        if (settings.showBackground()) {
            HudPaint.panel(
                graphics,
                x,
                y,
                placeholderWidths[placeholderIndex],
                PLACEHOLDER_HEIGHT,
                theme.palette()
            );
        }
        KurumaRender.text(
            graphics,
            placeholderTexts[placeholderIndex],
            Math.round(x + PLACEHOLDER_PADDING),
            Math.round(y + PLACEHOLDER_PADDING + 0.5f),
            theme.palette().textColor(),
            FONT_SIZE,
            KurumaFontFamily.INTER_BOLD
        );
    }

    private void ensureRows() {
        List<Feature> current = catalog.features();
        if (current == features && rows != EMPTY_ROWS) {
            return;
        }
        features = current;
        rows = new ModulesListRowState[current.size()];
        for (int i = 0; i < current.size(); i++) {
            rows[i] = ModulesListRowState.feature(current.get(i));
        }
        sorted = new ModulesListRowState[current.size() + 2];
        nameRefreshNeeded = true;
    }

    private void refreshNamesIfNeeded() {
        KurumaLocale locale = localization.locale();
        boolean lowercase = settings.lowercase();
        if (!nameRefreshNeeded && locale == nameLocale && lowercase == nameLowercase) {
            return;
        }
        nameLocale = locale;
        nameLowercase = lowercase;
        nameRefreshNeeded = false;

        float maxWidth = 0.0f;
        for (int i = 0; i < rows.length; i++) {
            ModulesListRowState row = rows[i];
            Feature feature = row.feature();
            String name = localization.get(feature.nameKey());
            if (lowercase) {
                name = name.toLowerCase(Locale.ROOT);
            }
            row.name(name);
            row.nameWidth(KurumaFonts.width(name, FONT_SIZE));
            FeatureCategory category = feature.category();
            if (category != FeatureCategory.HUD && category != FeatureCategory.WORLD) {
                maxWidth = Math.max(maxWidth, row.nameWidth());
            }
        }
        hudRow.nameWidth(KurumaFonts.width(hudRow.name(), FONT_SIZE));
        worldRow.nameWidth(KurumaFonts.width(worldRow.name(), FONT_SIZE));
        maxWidth = Math.max(maxWidth, hudRow.nameWidth());
        maxWidth = Math.max(maxWidth, worldRow.nameWidth());
        cachedMaxWidth = maxWidth;

        placeholderTexts[PLACEHOLDER_NONE] = localization.get("module.moduleslist.placeholder.none");
        placeholderTexts[PLACEHOLDER_HUD_ONLY] = localization.get("module.moduleslist.placeholder.hud_only");
        placeholderTexts[PLACEHOLDER_DEFAULT] = localization.get("module.moduleslist.placeholder.default");
        for (int i = 0; i < placeholderTexts.length; i++) {
            placeholderWidths[i] = KurumaFonts.width(placeholderTexts[i], FONT_SIZE)
                + PLACEHOLDER_PADDING * 2.0f;
        }
    }

    private void updatePlaceholder() {
        int totalEnabled = 0;
        int hudEnabled = 0;
        for (int i = 0; i < rows.length; i++) {
            Feature feature = rows[i].feature();
            if (!catalog.isEnabled(feature.id())) {
                continue;
            }
            totalEnabled++;
            if (feature.category() == FeatureCategory.HUD) {
                hudEnabled++;
            }
        }
        if (totalEnabled == 0) {
            placeholderIndex = PLACEHOLDER_NONE;
        } else if (totalEnabled == hudEnabled) {
            placeholderIndex = PLACEHOLDER_HUD_ONLY;
        } else {
            placeholderIndex = PLACEHOLDER_DEFAULT;
        }
    }

    private void sortVisible(int count) {
        boolean byLength = settings.sortMode() == ModulesListSortMode.LENGTH;
        for (int i = 1; i < count; i++) {
            ModulesListRowState key = sorted[i];
            int j = i - 1;
            while (j >= 0 && compare(sorted[j], key, byLength) > 0) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = key;
        }
    }

    private static int compare(ModulesListRowState first, ModulesListRowState second, boolean byLength) {
        if (byLength) {
            return Float.compare(second.nameWidth(), first.nameWidth());
        }
        return Integer.compare(second.settingsCount(), first.settingsCount());
    }

    private static boolean isCategoryRow(FeatureCategory category) {
        return category == FeatureCategory.HUD || category == FeatureCategory.WORLD;
    }

    static boolean isExcluded(String id) {
        for (int i = 0; i < EXCLUDED_IDS.length; i++) {
            if (EXCLUDED_IDS[i].equals(id)) {
                return true;
            }
        }
        return false;
    }
}
