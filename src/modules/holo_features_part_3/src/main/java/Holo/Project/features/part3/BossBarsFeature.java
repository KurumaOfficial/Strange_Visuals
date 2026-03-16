/**
 * BossBars HUD Feature — кастомные полоски здоровья боссов.
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * modules/hud/BossBars.java   →  BossBarsFeature (Feature, 0 настроек)
 * draggables/BossBars.java    →  BossBarsFeature (HudElement) + BossBarsHudRenderer
 *
 * super("BossBars", 0, 0, 0, 0, false)  →  defaultX=0, defaultY=0, canDrag=false
 *
 * 0 настроек — 1:1 с оригиналом.
 *
 * visible(): !bossBars.isEmpty()
 *          →  isVisible(): !cachedEntries.isEmpty()
 *
 * setX(screenWidth/2) в drawDraggable()
 *          →  рендерер сам вычисляет centerX = ctx.getScaledWindowWidth()/2
 *
 * drawDraggable(): per-bar: bg rect + tint rect + fill rect + boss name label
 *          →  BossBarsHudRenderer.render() (1:1 через syncBossBars snapshot)
 * </pre>
 *
 * <h2>Mixin integration:</h2>
 * <p>{@code MixinBossBarHud} (@Inject render HEAD, cancellable=true) отменяет
 * ванильный рендер boss bars, вызывая {@link BossBarHudSettings#syncBossBars}.
 * Это обеспечивает 1:1 с {@code BossBarHudMixin} оригинала.</p>
 *
 * <h2>Цвета (1:1 с BossBars.getColor()):</h2>
 * <pre>
 * RED    → new Color(16734900).getRGB() = 0xFFFF5AB4
 * BLUE   → new Color(8469759).getRGB()  = 0xFF8152FF
 * PINK   → new Color(16725815).getRGB() = 0xFFFF3737
 * GREEN  → new Color(41215).getRGB()    = 0xFF00A0FF
 * YELLOW → new Color(5635925).getRGB()  = 0xFF55FF55
 * default → 0xFF000000 | textFormat.getColorValue()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.settings.BossBarEntry;
import Holo.Project.api.feature.settings.BossBarHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class BossBarsFeature implements Feature, HudElement, BossBarHudSettings {

    // ═══════════════════════════════════════════════════════════════════════
    // State — render-thread snapshot (no concurrent access, render thread only)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Snapshot of active boss bars — updated each frame by MixinBossBarHud.
     *
     * <p>1:1 с оригиналом: {@code bossBars.values()} читался каждый кадр в
     * {@code drawDraggable()}.  Здесь snapshot обновляется при каждом вызове
     * {@code syncBossBars()} (из HEAD inject) и сразу же читается рендерером.</p>
     */
    private List<BossBarEntry> cachedEntries = Collections.emptyList();

    // Нет настроек — 0 settings (1:1 с оригиналом)
    private final BossBarsSettings settings = new BossBarsSettings();

    // ═══════════════════════════════════════════════════════════════════════
    // FEATURE — IDENTITY
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String id() {
        return "boss_bars";
    }

    @Override
    @NotNull
    public String displayName() {
        return "BossBars";
    }

    @Override
    @NotNull
    public String description() {
        return "Custom boss bars HUD";
    }

    @Override
    @NotNull
    public FeatureCategory category() {
        // CLIENT — отображается в CLIENT-вкладке GUI вместе с остальными HUD-модулями.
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
        // 1. Регистрируем HudElement в HudManagerService
        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager != null) {
            hudManager.register(this);
        } else {
            HoloLogger.error("BossBarsFeature: HudManagerService not found — HUD will not render");
        }

        // 2. Регистрируем себя как BossBarHudSettings в ServiceRegistry
        //    Mixin использует этот сервис для syncBossBars() + рендерер для entries()
        ctx.services().register(BossBarHudSettings.class, this);
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Элемент уже зарегистрирован в onRegister — ничего дополнительного
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        // Сбрасываем снапшот при отключении: ванильный рендер вернётся
        // (mixin перестанет отменять рендер через FeatureManagerService.isEnabled)
        cachedEntries = Collections.emptyList();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        // Данные обновляются в syncBossBars() из MixinBossBarHud.
        // onTick() не нужен для синхронизации — данные читаются на render thread.
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HUD ELEMENT
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public String elementId() {
        // Используется HudManager для поиска рендерера в HudTheme1.RENDERERS.
        return "boss_bars";
    }

    @Override
    @NotNull
    public String elementDisplayName() {
        return "BossBars";
    }

    @Override
    public boolean canDrag() {
        // 1:1 с оригиналом: super("BossBars", 0, 0, 0, 0, false) — canDrag=false
        return false;
    }

    @Override
    public int defaultX() {
        // 1:1 с оригиналом: super("BossBars", 0, 0, ...) → x=0
        // Рендерер самостоятельно вычисляет centerX = screenWidth/2
        // (оригинал: setX(screenWidth/2) каждый кадр в drawDraggable)
        return 0;
    }

    @Override
    public int defaultY() {
        // 1:1 с оригиналом: super("BossBars", 0, 0, ...) → y=0
        return 0;
    }

    @Override
    public boolean isVisible() {
        // 1:1 с оригиналом: visible() { return !getBossBarHud().bossBars.isEmpty(); }
        return !cachedEntries.isEmpty();
    }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        // 1:1: width = 156.0F (BAR_W)
        return 156;
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        // Динамическая высота: n баров × Y_STEP(22) + Y_START(10) + BAR_H(3.5)
        int n = cachedEntries.size();
        return n > 0 ? (int)(10f + n * 22f + 3.5f) : 0;
    }

    /** Vanilla fallback — active HUD theme provides {@code BossBarsHudRenderer}. */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {}

    // ═══════════════════════════════════════════════════════════════════════
    // BOSS BAR HUD SETTINGS — SERVICE IMPLEMENTATION
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public List<BossBarEntry> entries() {
        return cachedEntries;
    }

    @Override
    public void syncBossBars(@NotNull Collection<ClientBossBar> bossBars) {
        // Вызывается из MixinBossBarHud.holo$onRender() каждый кадр.
        // 1:1 с оригинальным drawDraggable() — данные читаются из bossBars.values().
        if (bossBars.isEmpty()) {
            cachedEntries = Collections.emptyList();
            return;
        }

        List<BossBarEntry> newEntries = new ArrayList<>(bossBars.size());
        for (ClientBossBar bar : bossBars) {
            Text name    = bar.getName();
            float pct    = bar.getPercent();
            int argb     = mapBossBarColor(bar.getColor());
            newEntries.add(new BossBarEntry(name, pct, argb));
        }
        cachedEntries = Collections.unmodifiableList(newEntries);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // COLOR MAPPING — 1:1 с BossBars.getColor() оригинала
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Маппинг цветов 1:1 с оригинальным {@code BossBars.getColor(BossBar.Color)}.
     *
     * <p>Оригинал использовал {@code new Color(int).getRGB()} — Java AWT Color с RGB.
     * {@code new Color(N).getRGB()} возвращает {@code 0xFF_RRGGBB}.</p>
     *
     * <pre>
     * RED    → new Color(16734900).getRGB() → 0xFFFF5AB4  (R=255, G=90,  B=180)
     * BLUE   → new Color(8469759).getRGB()  → 0xFF813CFF  (R=129, G=60,  B=255)
     * PINK   → new Color(16725815).getRGB() → 0xFFFF3737  (R=255, G=55,  B=55)
     * GREEN  → new Color(41215).getRGB()    → 0xFF00A0FF  (R=0,   G=160, B=255)
     * YELLOW → new Color(5635925).getRGB()  → 0xFF55FF55  (R=85,  G=255, B=85)
     * default → 0xFF000000 | textFormat.getColorValue() (PURPLE=#AA00AA, WHITE=#FFFFFF)
     * </pre>
     */
    private static int mapBossBarColor(@NotNull BossBar.Color color) {
        return switch (color) {
            case RED    -> 0xFFFF5AB4;
            case BLUE   -> 0xFF813CFF;
            case PINK   -> 0xFFFF3737;
            case GREEN  -> 0xFF00A0FF;
            case YELLOW -> 0xFF55FF55;
            default -> {
                // 1:1: new Color(color.getTextFormat().getColorValue()).getRGB()
                // Formatting.getColorValue() возвращает Integer (nullable) — обрабатываем null.
                Integer cv = color.getTextFormat().getColorValue();
                yield cv != null ? (0xFF000000 | cv) : 0xFFFFFFFF;
            }
        };
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SETTINGS — 0 settings (inner class)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * BossBars settings — 0 настроек, 1:1 с оригиналом.
     *
     * <p>Оригинальный {@code modules/hud/BossBars.java} имеет только
     * базовый enabled/category — никаких дополнительных setting-полей.</p>
     */
    private static final class BossBarsSettings extends AbstractFeatureSettings {
        private BossBarsSettings() {
            // Original Module.state defaults to false; keep RECODE disabled by default too.
            super(false);
        }
        // 0 дополнительных настроек — только базовый enabled
        // AbstractFeatureSettings предоставляет standard enabled setting
    }
}
