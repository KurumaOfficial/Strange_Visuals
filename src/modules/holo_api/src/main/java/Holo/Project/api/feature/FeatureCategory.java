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
     * HUD-элементы (броня, зелья, водород и т.d.).
     *
     * <p>Элементы с этой категорией регистрируются в HudManager, но
     * НЕ отображаются в вкладках GUI — управляются через HudFeature (CLIENT).</p>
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
