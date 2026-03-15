package Holo.Project.api.feature.settings;

import Holo.Project.api.feature.setting.MultiColorSetting;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Контракт настроек фичи CrossHair.
 *
 * <p>1:1 порт 31 настройки из оригинального {@code CrossHair.java}.</p>
 *
 * <h2>Настройки по группам:</h2>
 * <pre>
 *   Appearance:
 *     style            SelectSetting  "Cross"  ["Cross","Blob","Ring"]
 *     animationType    SelectSetting  "Ease Out" (Blob only)
 *
 *   CrossSize (Cross only):
 *     crossWidth       FloatSetting   4.0  [2..10]
 *     crossHeight      FloatSetting   1.0  [1..4]
 *
 *   BlobSize (Blob only):
 *     blobSize         FloatSetting   6.0  [4..16]
 *     blobThickness    FloatSetting   2.0  [1..5]
 *     outlineThickness FloatSetting   3.5  [0..10]
 *
 *   BlobMultipliers (Blob only):
 *     attackSizeMultiplier   FloatSetting  0.9 [0..2]
 *     entityWidthMultiplier  FloatSetting  0.7 [0..2]
 *     entityHeightMultiplier FloatSetting  0.2 [0..1]
 *     hitStretchMultiplier   FloatSetting  3.0 [0..5]
 *
 *   Fill (Blob only):
 *     enableFill       BooleanSetting  true
 *     fillMaxAlpha     FloatSetting    0.5  [0..1]
 *
 *   BlobSpeeds (Blob only):
 *     colorAnimationSpeed  FloatSetting  2.0 [1..10]
 *     hitAnimationSpeed    FloatSetting  5.0 [1..10]
 *
 *   RingSize (Ring only):
 *     ringSize         FloatSetting  18.0 [15..30]
 *     ringThickness    FloatSetting   0.3 [0.1..0.5]
 *     ringRoundness    FloatSetting  0.15 [0..0.3]
 *
 *   Position (Cross only):
 *     attackIndent     FloatSetting  10.0 [0..20]
 *     indent           FloatSetting   0.0 [0..5]
 *
 *   Dynamic:
 *     dynamic          BooleanSetting  false
 *     dynamicInvert    BooleanSetting  true  (visible: dynamic)
 *     dynamicRange     FloatSetting   15.0   [5..30]  (visible: dynamic)
 *     dynamicSpeed     FloatSetting    3.0   [1..10]  (visible: dynamic)
 *     dynamicBackSpeed FloatSetting    5.0   [1..10]  (visible: dynamic)
 *
 *   BasicColors:
 *     invertColor      BooleanSetting  false (Cross only)
 *     colorMode        SelectSetting  "Sync" ["Sync","Custom"]
 *     targetColor      ColorSetting   0xFFFF5555
 *
 *   CustomColors (visible: colorMode=Custom AND NOT invertColor on Cross):
 *     customColorsCount SelectSetting  "Solo" ["Solo","Duo","Triple","Quartet"]
 *     customColors      MultiColorSetting (4 colors)
 *     colorAnimation    SelectSetting  "Wave" ["Wave","Static"]
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface CrossHairSettings {

    boolean isEnabled();

    // ═══════════════════════════════════════════════════════════════
    // APPEARANCE
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: styleSetting — "Cross"/"Blob"/"Ring" */
    @NotNull String getStyle();

    /** 1:1: animationTypeSetting — Blob animation type */
    @NotNull String getAnimationType();

    // ═══════════════════════════════════════════════════════════════
    // CROSS SIZE
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: size1Setting — Cross arm length (px). Default 4.0 [2..10] */
    float getCrossWidth();

    /** 1:1: size2Setting — Cross arm thickness (px). Default 1.0 [1..4] */
    float getCrossHeight();

    // ═══════════════════════════════════════════════════════════════
    // BLOB SIZE
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: blobSizeSetting — Base radius of blob. Default 6.0 [4..16] */
    float getBlobSize();

    /** 1:1: blobThicknessSetting — Border thickness. Default 2.0 [1..5] */
    float getBlobThickness();

    /** 1:1: outlineThicknessSetting — Outline thickness. Default 3.5 [0..10] */
    float getOutlineThickness();

    // ═══════════════════════════════════════════════════════════════
    // BLOB MULTIPLIERS
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: attackSizeMultiplierSetting. Default 0.9 [0..2] */
    float getAttackSizeMultiplier();

    /** 1:1: entityWidthMultiplierSetting. Default 0.7 [0..2] */
    float getEntityWidthMultiplier();

    /** 1:1: entityHeightMultiplierSetting. Default 0.2 [0..1] */
    float getEntityHeightMultiplier();

    /** 1:1: hitStretchMultiplierSetting. Default 3.0 [0..5] */
    float getHitStretchMultiplier();

    // ═══════════════════════════════════════════════════════════════
    // BLOB FILL
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: enableFillSetting. Default true */
    boolean isEnableFill();

    /** 1:1: fillMaxAlphaSetting [0..1]. Default 0.5 */
    float getFillMaxAlpha();

    // ═══════════════════════════════════════════════════════════════
    // BLOB SPEEDS
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: colorAnimationSpeedSetting [1..10]. Default 2.0 */
    float getColorAnimationSpeed();

    /** 1:1: hitAnimationSpeedSetting [1..10]. Default 5.0 */
    float getHitAnimationSpeed();

    // ═══════════════════════════════════════════════════════════════
    // RING SIZE
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: ringSizeSetting [15..30]. Default 18.0 */
    float getRingSize();

    /** 1:1: ringThicknessSetting [0.1..0.5]. Default 0.3 */
    float getRingThickness();

    /** 1:1: ringRoundnessSetting [0..0.3]. Default 0.15 */
    float getRingRoundness();

    // ═══════════════════════════════════════════════════════════════
    // POSITION
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: attackSetting — attack indent [0..20]. Default 10.0 */
    float getAttackIndent();

    /** 1:1: indentSetting — base indent [0..5]. Default 0.0 */
    float getIndent();

    // ═══════════════════════════════════════════════════════════════
    // DYNAMIC
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: dynamicSetting. Default false */
    boolean isDynamic();

    /** 1:1: dynamicInvertSetting. Default true */
    boolean isDynamicInvert();

    /** 1:1: dynamicRangeSetting [5..30]. Default 15.0 */
    float getDynamicRange();

    /** 1:1: dynamicSpeedSetting [1..10]. Default 3.0 */
    float getDynamicSpeed();

    /** 1:1: dynamicBackSpeedSetting [1..10]. Default 5.0 */
    float getDynamicBackSpeed();

    // ═══════════════════════════════════════════════════════════════
    // COLORS
    // ═══════════════════════════════════════════════════════════════

    /** 1:1: invertColorSetting (Cross only). Default false */
    boolean isInvertColor();

    /** 1:1: colorMode — "Sync"/"Custom". Default "Sync" */
    @NotNull String getColorMode();

    /** 1:1: targetColorSetting — target entity color. Default 0xFFFF5555 */
    int getTargetColor();

    /** 1:1: customColorsCount — "Solo"/"Duo"/"Triple"/"Quartet". Default "Solo" */
    @NotNull String getCustomColorsCount();

    /** 1:1: customColors MultiColorSetting (4 colors). */
    @NotNull MultiColorSetting getCustomColors();

    /** 1:1: colorAnimation — "Wave"/"Static". Default "Wave" */
    @NotNull String getColorAnimation();

    // ═══════════════════════════════════════════════════════════════
    // HELPERS
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает массив цветов в соответствии с {@link #getCustomColorsCount()}.
     *
     * <p>1:1: {@code CrossHair.getCustomColors()} из оригинала.</p>
     */
    default int @NotNull [] getResolvedCustomColors() {
        if (!"Custom".equals(getColorMode())) return new int[0];
        List<Integer> colors = getCustomColors().value();
        if (colors.isEmpty()) return new int[0];
        return switch (getCustomColorsCount()) {
            case "Solo"    -> new int[]{ colors.get(0) };
            case "Duo"     -> new int[]{ colors.get(0), colors.get(1) };
            case "Triple"  -> new int[]{ colors.get(0), colors.get(1), colors.get(2) };
            default        -> new int[]{ colors.get(0), colors.get(1), colors.get(2), colors.get(3) }; // Quartet
        };
    }
}
