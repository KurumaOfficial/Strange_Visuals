/**
 * Категории фич для группировки в GUI.
 *
 * <p>Соответствует категориям из оригинала для 1:1 совместимости.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature;

import org.jetbrains.annotations.NotNull;

public enum FeatureCategory {

    /** Визуальные улучшения (HUD, эффекты) */
    VISUAL("Visual", "visual"),

    /** Рендеринг игроков и сущностей */
    RENDER("Render", "render"),

    /** Боевые функции (TargetHUD, HitParticles) */
    COMBAT("Combat", "combat"),

    /** Движение и перемещение */
    MOVEMENT("Movement", "movement"),

    /** Клиентские функции (Discord RPC, уведомления) */
    CLIENT("Client", "client"),

    /**
     * HUD-элементы (броня, зелья, водяной знак и т.д.).
     *
     * <p>Используется внутренне для идентификации HUD-элементов
     * (например, в {@code ModulesListFeature} через {@code instanceof HudElement}).
     * В GUI-вкладке {@code GuiCategory} не отображается отдельно —
     * все HUD-фичи помещены в {@link #CLIENT}-вкладку, как в оригинале
     * (каждый элемент = отдельная фича со своими настройками и тогглом).</p>
     */
    HUD("HUD", "hud"),

    /** Прочие функции */
    OTHER("Other", "other");

    private final String displayName;
    private final String id;

    FeatureCategory(@NotNull String displayName, @NotNull String id) {
        this.displayName = displayName;
        this.id = id;
    }

    /**
     * Отображаемое имя для GUI.
     *
     * @return имя категории
     */
    @NotNull
    public String displayName() {
        return displayName;
    }

    /**
     * ID категории для сохранения в конфиге.
     *
     * @return уникальный ID
     */
    @NotNull
    public String id() {
        return id;
    }
}
