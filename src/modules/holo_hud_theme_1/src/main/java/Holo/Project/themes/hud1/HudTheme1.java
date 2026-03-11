/**
 * HUD Theme 1 (Default) — RECODE-аналог {@code DefaultHudStyle} из оригинала.
 *
 * <p>Предоставляет стилизованные рендереры для HUD элементов.
 * Каждый рендерер зарегистрирован по {@code elementId} и вызывается
 * {@link Holo.Project.core.hud.HudManager} вместо vanilla fallback.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * DefaultHudStyle.registerRenderers()  →  HudTheme1.RENDERERS (статическая инициализация)
 * HudStyle.getRenderer(elementId)      →  HudTheme1.getRenderer(elementId)
 * </pre>
 *
 * <h2>Текущие рендереры (S014, F006, F016, F019, F013, F011):</h2>
 * <ul>
 *   <li>{@code "armor"}        → {@link Holo.Project.themes.hud1.renderers.ArmorHudRenderer}</li>
 *   <li>{@code "potions"}      → {@link Holo.Project.themes.hud1.renderers.PotionsHudRenderer}</li>
 *   <li>{@code "watermark"}    → {@link Holo.Project.themes.hud1.renderers.WatermarkHudRenderer}</li>
 *   <li>{@code "modules_list"} → {@link Holo.Project.themes.hud1.renderers.ModulesListHudRenderer}</li>
 *   <li>{@code "hot_keys"}     → {@link Holo.Project.themes.hud1.renderers.HotKeysHudRenderer}</li>
 * </ul>
 *
 * <p>Остальные HUD-элементы пока не имеют themed renderer внутри этого модуля
 * и поэтому честно уходят в vanilla fallback через {@link Holo.Project.core.hud.HudManager}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1;

import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.theme.HudTheme;
import Holo.Project.themes.hud1.renderers.ArmorHudRenderer;
import Holo.Project.themes.hud1.renderers.ConsumableHudRenderer;
import Holo.Project.themes.hud1.renderers.CoolDownsHudRenderer;
import Holo.Project.themes.hud1.renderers.HotKeysHudRenderer;
import Holo.Project.themes.hud1.renderers.ModulesListHudRenderer;
import Holo.Project.themes.hud1.renderers.PotionsHudRenderer;
import Holo.Project.themes.hud1.renderers.HotBarHudRenderer;
import Holo.Project.themes.hud1.renderers.WatermarkHudRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public final class HudTheme1 implements HudTheme {

    // ═══════════════════════════════════════════════════════════════════════
    // RENDERERS REGISTRY
    // Аналог DefaultHudStyle.registerRenderers() — registerRenderer(new XxxRenderer())
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Карта рендереров: elementId → HudElementRenderer.
     *
     * <p>Инициализируется один раз при загрузке класса.
     * Неизменяема — потокобезопасна без синхронизации.</p>
     */
    private static final Map<String, HudElementRenderer> RENDERERS = Map.ofEntries(
        // S014: ArmorHudRenderer — первый рендерер, MVP-тест системы
        Map.entry("armor",        new ArmorHudRenderer()),
        // F016: PotionsHudRenderer
        Map.entry("potions",      new PotionsHudRenderer()),
        // F019: WatermarkHudRenderer
        Map.entry("watermark",    new WatermarkHudRenderer()),
        // F013: ModulesListHudRenderer
        Map.entry("modules_list", new ModulesListHudRenderer()),
        // F011: HotKeysHudRenderer
        Map.entry("hot_keys",     new HotKeysHudRenderer()),
        // F010: HotBarHudRenderer
        Map.entry("hot_bar",      new HotBarHudRenderer()),
        // F009: CoolDownsHudRenderer
        Map.entry("cool_downs",   new CoolDownsHudRenderer()),
        // F008: ConsumableHudRenderer
        Map.entry("consumable",   new ConsumableHudRenderer())

        // Непокрытые элементы намеренно не регистрируются: HudManager
        // использует vanilla fallback element.render(...).
    );

    // ═══════════════════════════════════════════════════════════════════════
    // HudTheme
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "holo_hud_theme_1";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Theme 1";
    }

    @Override
    @NotNull
    public String description() {
        return "Default HUD theme (legacy style from original Holo)";
    }

    /**
     * Возвращает рендерер для заданного elementId.
     *
     * <p>Аналог {@code HudStyle.getRenderer(elementId)} из оригинала.</p>
     *
     * @param elementId ID элемента (например {@code "armor"})
     * @return рендерер или {@code null} если тема не поддерживает этот элемент
     */
    @Override
    @Nullable
    public HudElementRenderer getRenderer(@NotNull String elementId) {
        return RENDERERS.get(elementId);
    }
}
