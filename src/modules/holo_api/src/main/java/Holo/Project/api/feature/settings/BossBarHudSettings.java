/**
 * Boss Bars HUD settings contract — F007 BossBars service interface.
 *
 * <h2>1:1 маппинг оригинала (modules/hud/BossBars.java):</h2>
 * <pre>
 * 0 настроек — только базовый enabled/category.
 * </pre>
 *
 * <h2>Renderer data (draggables/BossBars.java):</h2>
 * <pre>
 * BossBarHud.bossBars.values() → entries() — pre-computed List of BossBarEntry
 *
 * syncBossBars() — вызывается из MixinBossBarHud ПЕРЕД cancel ванильного рендера.
 * Фича сохраняет снапшот в виде List&lt;BossBarEntry&gt; — каждая запись содержит
 * имя, процент и ARGB-цвет (1:1 с getColor(bossInfo.getColor()) оригинала).
 * </pre>
 *
 * <h2>Архитектура:</h2>
 * <pre>
 * MixinBossBarHud.render() → HEAD inject → syncBossBars(bars) + cancel
 *                         ↘ BossBarHudSettings (ServiceRegistry)
 *                           ↓ BossBarsFeature.syncBossBars() → cachedEntries
 * HudManager.render()     → BossBarsHudRenderer.render() → entries()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.client.gui.hud.ClientBossBar;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;

public interface BossBarHudSettings {

    // ═══════════════════════════════════════════════════════════════════════
    // Renderer data (thread-safe snapshots)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Pre-computed boss bar entries for the current frame.
     *
     * <p>1:1 с оригиналом: {@code BossBarHud.bossBars.values()} — каждый
     * {@code ClientBossBar} конвертируется в {@link BossBarEntry} с pre-computed
     * ARGB-цветом из {@code getColor(bossInfo.getColor())}.</p>
     *
     * @return immutable snapshot — пустой если нет активных boss bars
     */
    @NotNull
    List<BossBarEntry> entries();

    // ═══════════════════════════════════════════════════════════════════════
    // Mixin callback
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Обновляет снапшот boss bars из данных BossBarHud.
     *
     * <p>Вызывается из {@code MixinBossBarHud} в HEAD inject перед отменой
     * ванильного рендера. Происходит строго на render thread — синхронизация не нужна.</p>
     *
     * <p>1:1 с оригиналом: {@code drawDraggable()} читал {@code bossBars.values()}
     * напрямую каждый кадр. Здесь данные кэшируются для рендерера.</p>
     *
     * @param bossBars актуальная коллекция boss bars из BossBarHud
     */
    void syncBossBars(@NotNull Collection<ClientBossBar> bossBars);
}
