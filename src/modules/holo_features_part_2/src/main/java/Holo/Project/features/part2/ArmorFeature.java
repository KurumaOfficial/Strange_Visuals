/**
 * Armor Feature — отображение состояния брони игрока на HUD.
 *
 * <p>Перенос из оригинала: {@code modules/hud/Armor.java} (Module) +
 * {@code draggables/Armor.java} (AbstractDraggable).</p>
 *
 * <h2>Архитектурное разделение (оригинал → RECODE):</h2>
 * <pre>
 * Оригинал: modules/hud/Armor.java     → логика + настройки   (этот класс)
 * Оригинал: draggables/Armor.java      → позиция + рендер     (этот класс, HudElement)
 * Оригинал: DefaultHudStyle/HudStyleHelper → визуальный стиль → holo_hud_theme_1 (ArmorHudRenderer)
 * </pre>
 *
 * <h2>Рендеринг:</h2>
 * <p>Делегирован в {@code ArmorHudRenderer} (holo_hud_theme_1) через HudManager.
 * Метод {@link #render} намеренно пустой — fallback запрещён архитектурно.
 * Включение/выключение отслеживает {@code FeatureManagerService} — 1:1 с Module.isEnabled() оригинала.</p>
 *
 * <h2>Настройки:</h2>
 * <p>0 настроек — 1:1 с оригиналом ({@code modules/hud/Armor.java} имеет только
 * базовые enabled/category).</p>
 *
 * <h2>Дефолтная позиция:</h2>
 * <p>1:1 с оригиналом: {@code super("Armor", 0, 0, 82, 22)} → x=0, y=0.
 * Пользователь перетаскивает в нужное место через HUD-редактор (клавиша H).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.hud.HudElement;

import java.util.List;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ArmorFeature implements Feature, HudElement {

    // Настроек нет — 1:1 с оригиналом (modules/hud/Armor.java)
    private final ArmorSettings settings = new ArmorSettings();
    private boolean hudManagerAvailable = false;

    // Кэш клиента — заполняется в onRegister
    private MinecraftClient client;

    // ═══════════════════════════════════════════════════════════════════════
    // FEATURE — IDENTITY
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "armor";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Armor";
    }

    @Override
    @NotNull
    public String description() {
        return "Armor durability";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        // CLIENT — отображается в CLIENT-вкладке GUI вместе с остальными HUD-модулями.
        // HudManager проверяет FeatureManagerService.isEnabled("armor") перед рендером.
        return FeatureCategory.CLIENT;
    }

    @Override
    @NotNull
    public FeatureSettings settings() {
        return settings;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // FEATURE — LIFECYCLE
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client = ctx.client();

        // Регистрируем себя как HudElement в HudManagerService
        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager != null) {
            hudManager.register(this);
            hudManagerAvailable = true;
        } else {
            hudManagerAvailable = false;
            HoloLogger.error("ArmorFeature: HudManagerService not found — HUD element will not render");
        }
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Элемент уже зарегистрирован в onRegister — ничего дополнительного не нужно
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Элемент остаётся в HudManager — unregister только при уничтожении фичи
        // isVisible() вернёт false когда фича выключена
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // Нет tick-логики у Armor
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Рендер делается через HudElement.render() → HudManager.onRenderHud()
        // Этот метод намеренно пуст
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) {
            return HealthStatus.failed("HudManagerService not available");
        }
        return HealthStatus.ok();
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — IDENTITY
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        return "armor";
    }

    @Override
    @NotNull
    public String elementDisplayName() {
        return "Armor";
    }

    @Override
    @NotNull
    public String hudStyleId() {
        return HudElement.styleDisplayToId(settings.hudStyle.value());
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — VISIBILITY
    // 1:1 с оригиналом: visible() = любой непустой слот брони
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public boolean isVisible() {
        if (client == null || client.player == null) {
            return false;
        }
        // HudManager проверяет FeatureManagerService.isEnabled("armor") до вызова isVisible().
        // Здесь проверяем только игровое условие: у игрока есть броня.
        for (ItemStack stack : client.player.getArmorItems()) {
            if (!stack.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — DEFAULT POSITION
    // 1:1 с оригиналом: super("Armor", 0, 0, 82, 22)
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public int defaultX() {
        return 0;  // 1:1 с оригиналом
    }

    @Override
    public int defaultY() {
        return 0;  // 1:1 с оригиналом
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — DRAGGABLE
    // 1:1 с оригиналом: super("Armor", 0, 0, 82, 22, false) — canDrag=false
    // Armor НЕ перетаскивается пользователем; позиция вычисляется авто (рендерером).
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public boolean canDrag() {
        return false; // 1:1 с оригиналом: canDrag=false
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — SIZE
    // 1:1 с оригиналом: width=82, height=22 (4 слота * 20px + 2px отступ)
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return 82;  // 1:1 с оригиналом
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return 22;  // 1:1 с оригиналом
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — RENDER
    //
    // Рендеринг ДЕЛЕГИРОВАН в ArmorHudRenderer (holo_hud_theme_1).
    // HudManager вызывает ArmorHudRenderer.render() напрямую через тему.
    // Этот метод НЕ должен вызываться — fallback запрещён.
    // Если всё же вызван — HudManager залогирует предупреждение один раз.
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Intentionally empty.
        // Rendering is delegated to ArmorHudRenderer (holo_hud_theme_1) via HudManager.
        // If this method is called, it means no theme renderer was found —
        // HudManager handles the warning (see HudManager.onRenderHud()).
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SETTINGS (нет дополнительных настроек — 1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Настройки ArmorFeature.
     *
     * <p>Содержит только базовую настройку {@code enabled}.
     * 1:1 с оригиналом: {@code modules/hud/Armor.java} не имеет доп. настроек.</p>
     */
    private static final class ArmorSettings extends AbstractFeatureSettings {
        final SelectSettingImpl<String> hudStyle = register(new SelectSettingImpl<>(
            "hud_style",
            "HUD Style",
            "Default",
            List.of("Default", "Theme 1", "Theme 2", "Theme 3", "None")
        ));
    }
}
