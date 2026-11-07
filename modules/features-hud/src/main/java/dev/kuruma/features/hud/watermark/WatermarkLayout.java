package dev.kuruma.features.hud.watermark;

/**
 * Allocation-free Soup line balancing for the Watermark.
 *
 * <p>Soup builds component lists and per-line lists every frame. Kuruma keeps fixed arrays and
 * reproduces the same width formulas, wrap tests and line ordering, so a multi-line Watermark is
 * pixel-compatible without per-frame collections.</p>
 */
final class WatermarkLayout {
    static final int MAX_COMPONENTS = 9;
    static final float CONTENT_MAX_WIDTH = 300.0f;
    static final float LINE_HEIGHT = 16.0f;
    static final float LINE_GAP = 4.0f;
    static final float PADDING = 5.0f;
    static final float SEPARATOR_SPACING = 10.0f;
    static final float ICON_GAP = 4.0f;

    private final int[] lineOf = new int[MAX_COMPONENTS];
    private final int[] tempLineOf = new int[MAX_COMPONENTS];
    private final int[] lineStart = new int[MAX_COMPONENTS];
    private final int[] lineEnd = new int[MAX_COMPONENTS];
    private final float[] lineWidth = new float[MAX_COMPONENTS];

    private WatermarkStyle style = WatermarkStyle.MONO;
    private WatermarkComponent[] components;
    private float[] widths;
    private boolean hasIcon;
    private int lineCount;
    private float contentWidth;
    private float totalHeight;

    void compute(
        WatermarkStyle style,
        WatermarkComponent[] components,
        float[] widths,
        int count
    ) {
        this.style = style;
        this.components = components;
        this.widths = widths;
        this.lineCount = 0;
        this.contentWidth = 0.0f;
        this.totalHeight = 0.0f;
        if (count <= 0) {
            return;
        }
        this.hasIcon = components[0] == WatermarkComponent.ICON;
        if (style == WatermarkStyle.MONO) {
            computeMono(count);
        } else {
            computeSplit(count);
        }
    }

    int lineCount() {
        return lineCount;
    }

    int lineStart(int line) {
        return lineStart[line];
    }

    int lineEnd(int line) {
        return lineEnd[line];
    }

    float lineWidth(int line) {
        return lineWidth[line];
    }

    float contentWidth() {
        return contentWidth;
    }

    float totalHeight() {
        return totalHeight;
    }

    private void computeMono(int count) {
        float total = 0.0f;
        for (int i = 0; i < count; i++) {
            total += monoFullWidth(i, i > (hasIcon ? 1 : 0));
        }
        if (total <= CONTENT_MAX_WIDTH) {
            singleLine(count);
            return;
        }
        for (int targetLines = 2; targetLines <= count; targetLines++) {
            if (tryMonoLines(count, targetLines, total)) {
                commitTemp(count);
                return;
            }
        }
        fallbackMono(count);
    }

    private boolean tryMonoLines(int count, int targetLines, float total) {
        float targetWidth = total / targetLines;
        int currentStart = 0;
        int linesUsed = 0;
        float currentWidth = 0.0f;
        boolean firstLine = true;

        for (int i = 0; i < count; i++) {
            int lineSize = i - currentStart;
            boolean needsSeparator = lineSize > 0 && (lineSize != 1 || !firstLine || !hasIcon);
            float widthNeeded = monoFullWidth(i, needsSeparator);
            boolean shouldWrap = lineSize > 0
                && linesUsed < targetLines - 1
                && Math.abs(currentWidth + widthNeeded - targetWidth)
                    > Math.abs(currentWidth - targetWidth);
            if (shouldWrap) {
                closeTempLine(currentStart, i, linesUsed);
                linesUsed++;
                currentStart = i;
                currentWidth = 0.0f;
                firstLine = false;
                widthNeeded = monoFullWidth(i, false);
            }
            tempLineOf[i] = linesUsed;
            currentWidth += widthNeeded;
        }
        if (currentStart < count) {
            linesUsed++;
        }
        if (linesUsed != targetLines) {
            return false;
        }
        return monoLinesFit(tempLineOf, count, linesUsed);
    }

    private void fallbackMono(int count) {
        int currentStart = 0;
        int linesUsed = 0;
        float currentWidth = 0.0f;
        boolean firstLine = true;

        for (int i = 0; i < count; i++) {
            int lineSize = i - currentStart;
            boolean needsSeparator = lineSize > 0 && (lineSize != 1 || !firstLine || !hasIcon);
            float widthNeeded = monoFullWidth(i, needsSeparator);
            if (lineSize > 0 && currentWidth + widthNeeded > CONTENT_MAX_WIDTH) {
                closeTempLine(currentStart, i, linesUsed);
                linesUsed++;
                currentStart = i;
                currentWidth = 0.0f;
                firstLine = false;
                widthNeeded = monoFullWidth(i, false);
            }
            tempLineOf[i] = linesUsed;
            currentWidth += widthNeeded;
        }
        if (currentStart < count) {
            linesUsed++;
        }
        commitTemp(count);
    }

    private boolean monoLinesFit(int[] assignment, int count, int linesUsed) {
        boolean fits = true;
        for (int line = 0; line < linesUsed; line++) {
            int start = -1;
            int end = -1;
            for (int i = 0; i < count; i++) {
                if (assignment[i] == line) {
                    if (start < 0) {
                        start = i;
                    }
                    end = i + 1;
                }
            }
            if (start < 0 || monoLineWidth(start, end) > CONTENT_MAX_WIDTH) {
                fits = false;
            }
        }
        return fits;
    }

    private float monoFullWidth(int index, boolean needsSeparator) {
        if (index == 0 && hasIcon) {
            return LINE_HEIGHT + ICON_GAP;
        }
        float width = widths[index] + PADDING * 2.0f;
        if (needsSeparator) {
            width += SEPARATOR_SPACING;
        }
        return width;
    }

    private float monoLineWidth(int start, int end) {
        float width = 0.0f;
        boolean firstLine = start == 0;
        boolean iconInLine = firstLine && hasIcon;
        for (int i = start; i < end; i++) {
            int local = i - start;
            if (i == 0 && iconInLine) {
                width += LINE_HEIGHT + ICON_GAP;
            } else {
                width += widths[i] + PADDING * 2.0f;
                if (local > (iconInLine ? 1 : 0)) {
                    width += SEPARATOR_SPACING;
                }
            }
        }
        return width;
    }

    private void computeSplit(int count) {
        float total = 0.0f;
        for (int i = 0; i < count; i++) {
            total += splitFullWidth(i);
            if (i > 0) {
                total += ICON_GAP;
            }
        }
        if (total <= CONTENT_MAX_WIDTH) {
            singleLine(count);
            return;
        }
        for (int targetLines = 2; targetLines <= count; targetLines++) {
            if (trySplitLines(count, targetLines, total)) {
                commitTemp(count);
                return;
            }
        }
        fallbackSplit(count);
    }

    private boolean trySplitLines(int count, int targetLines, float total) {
        float targetWidth = total / targetLines;
        int currentStart = 0;
        int linesUsed = 0;
        float currentWidth = 0.0f;

        for (int i = 0; i < count; i++) {
            float fullWidth = splitFullWidth(i);
            float widthToAdd = fullWidth + (i > currentStart ? ICON_GAP : 0.0f);
            boolean shouldWrap = i > currentStart
                && linesUsed < targetLines - 1
                && Math.abs(currentWidth + widthToAdd - targetWidth)
                    > Math.abs(currentWidth - targetWidth);
            if (shouldWrap) {
                closeTempLine(currentStart, i, linesUsed);
                linesUsed++;
                currentStart = i;
                currentWidth = 0.0f;
                widthToAdd = fullWidth;
            }
            tempLineOf[i] = linesUsed;
            currentWidth += widthToAdd;
        }
        if (currentStart < count) {
            linesUsed++;
        }
        if (linesUsed != targetLines) {
            return false;
        }
        return splitLinesFit(tempLineOf, count, linesUsed);
    }

    private void fallbackSplit(int count) {
        int currentStart = 0;
        int linesUsed = 0;
        float currentWidth = 0.0f;

        for (int i = 0; i < count; i++) {
            float fullWidth = splitFullWidth(i);
            float widthToAdd = fullWidth + (i > currentStart ? ICON_GAP : 0.0f);
            if (i > currentStart && currentWidth + widthToAdd > CONTENT_MAX_WIDTH) {
                closeTempLine(currentStart, i, linesUsed);
                linesUsed++;
                currentStart = i;
                currentWidth = 0.0f;
                widthToAdd = fullWidth;
            }
            tempLineOf[i] = linesUsed;
            currentWidth += widthToAdd;
        }
        if (currentStart < count) {
            linesUsed++;
        }
        commitTemp(count);
    }

    private boolean splitLinesFit(int[] assignment, int count, int linesUsed) {
        boolean fits = true;
        for (int line = 0; line < linesUsed; line++) {
            int start = -1;
            int end = -1;
            for (int i = 0; i < count; i++) {
                if (assignment[i] == line) {
                    if (start < 0) {
                        start = i;
                    }
                    end = i + 1;
                }
            }
            if (start < 0 || splitLineWidth(start, end) > CONTENT_MAX_WIDTH) {
                fits = false;
            }
        }
        return fits;
    }

    private float splitFullWidth(int index) {
        return components[index] == WatermarkComponent.ICON
            ? widths[index]
            : widths[index] + PADDING * 2.0f;
    }

    private float splitLineWidth(int start, int end) {
        float width = 0.0f;
        for (int i = start; i < end; i++) {
            width += splitFullWidth(i);
            if (i > start) {
                width += ICON_GAP;
            }
        }
        return width;
    }

    private void singleLine(int count) {
        for (int i = 0; i < count; i++) {
            lineOf[i] = 0;
        }
        lineCount = 1;
        lineStart[0] = 0;
        lineEnd[0] = count;
        lineWidth[0] = style == WatermarkStyle.MONO ? monoLineWidth(0, count) : splitLineWidth(0, count);
        contentWidth = lineWidth[0];
        totalHeight = LINE_HEIGHT;
    }

    private void closeTempLine(int start, int end, int line) {
        for (int i = start; i < end; i++) {
            tempLineOf[i] = line;
        }
    }

    private void commitTemp(int count) {
        int lines = 0;
        for (int i = 0; i < count; i++) {
            lineOf[i] = tempLineOf[i];
            lines = Math.max(lines, lineOf[i] + 1);
        }
        lineCount = lines;
        for (int line = 0; line < lines; line++) {
            lineStart[line] = -1;
            lineEnd[line] = -1;
            lineWidth[line] = 0.0f;
        }
        for (int i = 0; i < count; i++) {
            int line = lineOf[i];
            if (lineStart[line] < 0) {
                lineStart[line] = i;
            }
            lineEnd[line] = i + 1;
        }
        contentWidth = 0.0f;
        for (int line = 0; line < lines; line++) {
            lineWidth[line] = style == WatermarkStyle.MONO
                ? monoLineWidth(lineStart[line], lineEnd[line])
                : splitLineWidth(lineStart[line], lineEnd[line]);
            contentWidth = Math.max(contentWidth, lineWidth[line]);
        }
        totalHeight = lines * LINE_HEIGHT + (lines - 1) * LINE_GAP;
    }
}
