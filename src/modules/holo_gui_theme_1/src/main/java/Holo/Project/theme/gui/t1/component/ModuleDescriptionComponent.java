/**
 * Описание модуля / настройки.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.theme.gui.GuiDataSource;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class ModuleDescriptionComponent extends BaseComponent {

    private GuiDataSource dataSource;

    private Feature hoveredFeature;
    private Setting<?> hoveredSetting;
    private String description = "";
    private boolean visible = false;
    private String[] cachedLines = new String[0];
    private float cachedTextWidth = 0.0f;

    public ModuleDescriptionComponent(GuiDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void setDataSource(GuiDataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (!visible || description.isEmpty()) {
            return;
        }

        int screenWidth = context.getScaledWindowWidth();
        int screenHeight = context.getScaledWindowHeight();

        // 1:1 оригинал: lineHeight = 4.0F, fontSize = 16
        float lineHeight = 4.0f;
        FontRenderer font = Fonts.getSize(16);
        String[] lines = cachedLines;
        float textWidth = cachedTextWidth;
        float padding = 4.0f;
        float boxWidth = textWidth + padding * 2.0f;
        float boxHeight = lines.length * lineHeight + padding * 2.0f;

        // 1:1 оригинал: boxX = menuX + menuWidth/2 - boxWidth/2
        float boxX = x + width / 2.0f - boxWidth / 2.0f;
        float topY = y - boxHeight - 10.0f;
        // 1:1 оригинал: bottomY = menuY + 238 (hardcoded)
        float bottomY = y + 238.0f;
        float boxY = topY >= 10.0f ? topY : bottomY;

        boxX = Math.max(10.0f, Math.min(boxX, screenWidth - boxWidth - 10.0f));
        boxY = Math.max(10.0f, Math.min(boxY, screenHeight - boxHeight - 10.0f));

        // 1:1 оригинал: rectangle().render(ShapeProperties(round=4, softness=1, thickness=2, outline+fill))
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            boxX, boxY, boxWidth, boxHeight,
            4.0f, 2.0f, 1.0f,
            GuiColors.getGuiRectColor(0.5f),
            GuiColors.OUTLINE_COLOR
        );

        float textX = boxX + padding;
        // 1:1 оригинал: Fonts.getSize(16).drawString(matrices, line, textX, textY - 0.5F, textColor)
        float textY = boxY + padding;
        for (String line : lines) {
            font.drawString(context.getMatrices(), line, textX, textY - 0.5f, GuiColors.TEXT_COLOR);
            textY += lineHeight;
        }
    }

    public void setHoveredFeature(@Nullable Feature feature) {
        hoveredFeature = feature;
        hoveredSetting = null;
        if (feature == null) {
            hide();
            return;
        }

        if (dataSource == null) {
            hide();
            return;
        }

        String desc = dataSource.description(feature);
        if (desc != null && !desc.isEmpty()) {
            description = desc;
            rebuildCache();
            visible = true;
        } else {
            hide();
        }
    }

    public void setHoveredSetting(@Nullable Setting<?> setting) {
        hoveredSetting = setting;
        hoveredFeature = null;
        if (setting == null) {
            hide();
            return;
        }

        String desc = setting.description();
        if (desc != null && !desc.isEmpty()) {
            description = desc;
            rebuildCache();
            visible = true;
        } else {
            hide();
        }
    }

    public void setHoveredSettingDescription(@Nullable String descriptionKey) {
        hoveredSetting = null;
        hoveredFeature = null;
        if (descriptionKey == null || descriptionKey.isEmpty()) {
            hide();
            return;
        }

        String desc = GuiLocalization.get(descriptionKey);
        if (desc != null && !desc.isEmpty() && !desc.equals(descriptionKey)) {
            description = desc;
            rebuildCache();
            visible = true;
        } else {
            hide();
        }
    }

    public void hide() {
        visible = false;
        description = "";
        cachedLines = new String[0];
        cachedTextWidth = 0.0f;
        hoveredFeature = null;
        hoveredSetting = null;
    }

    private void rebuildCache() {
        FontRenderer font = Fonts.getSize(16);
        float maxWidth = 300.0f;
        if (description.isEmpty()) {
            cachedLines = new String[0];
            cachedTextWidth = 0.0f;
            return;
        }

        String[] words = description.split(" ");
        List<String> lines = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        for (String word : words) {
            String test = current.isEmpty() ? word : current + " " + word;
            if (font.getStringWidth(test) <= maxWidth) {
                current.setLength(0);
                current.append(test);
            } else {
                if (!current.isEmpty()) {
                    lines.add(current.toString());
                }
                current.setLength(0);
                current.append(word);
            }
        }

        if (!current.isEmpty()) {
            lines.add(current.toString());
        }

        cachedLines = lines.toArray(new String[0]);
        float width = 0.0f;
        for (String line : cachedLines) {
            width = Math.max(width, font.getStringWidth(line));
        }
        cachedTextWidth = width;
    }
}
