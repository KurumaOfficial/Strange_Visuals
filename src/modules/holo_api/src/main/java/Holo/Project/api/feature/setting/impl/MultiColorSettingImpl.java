/**
 * Implementation of MultiColorSetting.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class MultiColorSettingImpl extends AbstractSetting<List<Integer>> implements MultiColorSetting {

    private final List<String> colorNames;
    private final boolean hasAlpha;
    private int selectedColorIndex;

    public MultiColorSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull List<Integer> defaultColors,
        @NotNull List<String> colorNames,
        boolean hasAlpha
    ) {
        super(id, displayName, description,
            normalizeColors(defaultColors, colorNames, hasAlpha),
            SettingType.MULTI_COLOR
        );
        this.colorNames = List.copyOf(colorNames);
        this.hasAlpha = hasAlpha;
        this.selectedColorIndex = 0;
    }

    public MultiColorSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @NotNull List<Integer> defaultColors,
        @NotNull List<String> colorNames
    ) {
        this(id, displayName, null, defaultColors, colorNames, true);
    }

    public MultiColorSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @NotNull int[] defaultColors,
        @NotNull String[] colorNames
    ) {
        this(id, displayName, null,
            Arrays.stream(defaultColors).boxed().toList(),
            Arrays.asList(colorNames),
            true
        );
    }

    public MultiColorSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull int[] defaultColors,
        @NotNull String[] colorNames,
        boolean hasAlpha
    ) {
        this(id, displayName, description,
            Arrays.stream(defaultColors).boxed().toList(),
            Arrays.asList(colorNames),
            hasAlpha
        );
    }

    @Override
    public int colorCount() {
        return colorNames.size();
    }

    @Override
    public int getColor(int index) {
        return value().get(index);
    }

    @Override
    public void setColor(int index, int color) {
        List<Integer> current = value();
        if (index < 0 || index >= current.size()) {
            throw new IndexOutOfBoundsException("Color index out of range: " + index);
        }
        int normalized = normalizeColor(color, hasAlpha);
        if (Objects.equals(current.get(index), normalized)) {
            return;
        }
        List<Integer> updated = new ArrayList<>(current);
        updated.set(index, normalized);
        setValue(updated);
    }

    @Override
    public boolean hasAlpha() {
        return hasAlpha;
    }

    @Override
    @NotNull
    public List<String> colorNames() {
        return Collections.unmodifiableList(colorNames);
    }

    @Override
    public int selectedColorIndex() {
        return selectedColorIndex;
    }

    @Override
    public void setSelectedColorIndex(int index) {
        if (index < 0 || index >= colorCount()) {
            throw new IndexOutOfBoundsException("Selected color index out of range: " + index);
        }
        this.selectedColorIndex = index;
    }

    @Override
    @NotNull
    protected List<Integer> validate(@NotNull List<Integer> value) {
        return normalizeColors(value, colorNames, hasAlpha);
    }

    private static List<Integer> normalizeColors(
        @NotNull List<Integer> colors,
        @NotNull List<String> names,
        boolean hasAlpha
    ) {
        Objects.requireNonNull(colors, "colors cannot be null");
        Objects.requireNonNull(names, "names cannot be null");
        if (colors.size() != names.size()) {
            throw new IllegalArgumentException(
                "Color count (" + colors.size() + ") does not match names count (" + names.size() + ")"
            );
        }

        List<Integer> normalized = new ArrayList<>(colors.size());
        for (Integer color : colors) {
            if (color == null) {
                throw new IllegalArgumentException("Color value cannot be null");
            }
            normalized.add(normalizeColor(color, hasAlpha));
        }
        return List.copyOf(normalized);
    }

    private static int normalizeColor(int color, boolean hasAlpha) {
        if (!hasAlpha) {
            return (color & 0x00FFFFFF) | 0xFF000000;
        }
        return color;
    }
}
