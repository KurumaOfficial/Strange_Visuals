package Holo.Project.api.feature.settings;

import org.jetbrains.annotations.Nullable;

/**
 * Контракт настроек модуля ItemOverlay.
 *
 * <h2>Маппинг 1:1 с оригиналом (ItemOverlay.java) — 15 настроек в 6 группах:</h2>
 * <pre>
 * [general]
 *   enableItemScale   — BooleanSetting, default=false
 *   itemScale         — ValueSetting(float), default=1.0, [0.5..2.0] (vis: enableItemScale)
 *
 * [durability]
 *   customDurabilityBar  — BooleanSetting, default=true
 *   durabilityBarShadow  — BooleanSetting, default=true (vis: customDurabilityBar)
 *
 * [durabilityColor]
 *   barColorMode        — SelectSetting [Sync/Custom], default=Sync (vis: customDurabilityBar)
 *   customBarColorsCount— SelectSetting [Solo/Duo/Triple/Quartet], default=Solo (vis: custom+Custom)
 *   customBarColors     — MultiColorSetting, default=[-1499549,-13273872,-6596170,-409301]
 *   barColorAnimation   — SelectSetting [Wave/Static], default=Wave (vis: custom+Custom)
 *
 * [stackCount]
 *   customStackCount    — BooleanSetting, default=true
 *   useCustomFont       — BooleanSetting, default=true (vis: customStackCount)
 *   addPrefix           — BooleanSetting, default=true (vis: customStackCount)
 *   enableCustomColor   — BooleanSetting, default=false (vis: customStackCount)
 *   stackCountColor     — ColorSetting, default=0xFFFFFFFF (vis: customStackCount+enableCustomColor)
 *
 * [cooldown]
 *   customCooldown      — BooleanSetting, default=true
 *   cooldownStyle       — SelectSetting [Bar/Ring], default=Bar (vis: customCooldown)
 *   showCooldownNumber  — BooleanSetting, default=false (vis: customCooldown)
 *
 * [cooldownColor]
 *   cooldownColorMode   — SelectSetting [Sync/Custom], default=Sync (vis: customCooldown)
 *   cooldownColor       — ColorSetting, default=0xFFFFFFFF (vis: customCooldown)
 *   cooldownAlpha       — ValueSetting(float), default=0.5, [0.0..1.0] (vis: customCooldown)
 * </pre>
 *
 * <h2>Ключевой метод getCustomBarColors():</h2>
 * <pre>
 * barColorMode != "Custom" → null (используется ClientColor)
 * "Solo"    → [customBarColors[0]]
 * "Duo"     → [customBarColors[0], customBarColors[1]]
 * "Triple"  → [customBarColors[0], customBarColors[1], customBarColors[2]]
 * "Quartet" → все 4 цвета
 * </pre>
 *
 * <h2>Использование:</h2>
 * <p>Регистрируется в ServiceRegistry при загрузке {@code ItemOverlayFeature}.
 * {@code MixinDrawContext} и {@code ItemOverlayRenderer} получают через
 * {@code HoloCoreAccessor → services().get(ItemOverlaySettings.class)}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface ItemOverlaySettings {

    // ─── Module state ─────────────────────────────────────────────────────────────

    boolean isEnabled();

    /**
     * Возвращает текущий цвет акцента темы клиента (для Sync-режимов).
     *
     * <p>1:1: {@code ColorUtil.getClientColor()} из оригинала.</p>
     *
     * @return ARGB цвет акцента темы
     */
    int getClientAccentColor();

    // ─── General ──────────────────────────────────────────────────────────────────

    boolean isEnableItemScale();
    float   getItemScale();

    // ─── Durability ───────────────────────────────────────────────────────────────

    boolean isCustomDurabilityBar();
    boolean isDurabilityBarShadow();

    // ─── Durability Color ─────────────────────────────────────────────────────────

    /** "Sync" или "Custom" */
    String  getBarColorMode();

    /** "Solo" / "Duo" / "Triple" / "Quartet" */
    String  getCustomBarColorsCount();

    /** Все 4 raw ARGB цвета */
    int[]   getRawBarColors();

    /** "Wave" или "Static" */
    String  getBarColorAnimation();

    /**
     * Возвращает массив цветов для durability bar в зависимости от count-настройки.
     *
     * <p>1:1 с оригинальным {@code getCustomBarColors()}:</p>
     * <ul>
     *   <li>barColorMode != "Custom" → null</li>
     *   <li>"Solo"    → int[1]</li>
     *   <li>"Duo"     → int[2]</li>
     *   <li>"Triple"  → int[3]</li>
     *   <li>"Quartet" → int[4]</li>
     * </ul>
     *
     * @return массив цветов или null если нужен ClientColor
     */
    @Nullable
    int[] getCustomBarColors();

    // ─── Stack Count ──────────────────────────────────────────────────────────────

    boolean isCustomStackCount();
    boolean isUseCustomFont();
    boolean isAddPrefix();
    boolean isEnableCustomColor();
    int     getStackCountColor();

    // ─── Cooldown ─────────────────────────────────────────────────────────────────

    boolean isCustomCooldown();

    /** "Bar" или "Ring" */
    String  getCooldownStyle();
    boolean isShowCooldownNumber();

    // ─── Cooldown Color ───────────────────────────────────────────────────────────

    /** "Sync" или "Custom" */
    String  getCooldownColorMode();
    int     getCooldownColor();
    float   getCooldownAlpha();
}
