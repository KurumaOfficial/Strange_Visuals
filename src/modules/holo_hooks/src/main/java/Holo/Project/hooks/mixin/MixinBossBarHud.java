/**
 * Mixin для BossBarHud — отмена ванильного рендера boss bars.
 *
 * <h2>F007 BossBars integration:</h2>
 * <p>1:1 с {@code BossBarHudMixin} оригинала:</p>
 * <pre>
 * {@literal @}Mixin(BossBarHud.class)
 * {@literal @}Inject(method = "render", at = HEAD, cancellable = true)
 * if (BossBars.isEnabled()) ci.cancel();
 * </pre>
 *
 * <h2>RECODE дополнение (синхронизация данных):</h2>
 * <p>Дополнительно к cancel, mixin вызывает {@code BossBarHudSettings.syncBossBars()}
 * передавая актуальные данные из {@code BossBarHud.bossBars}. Это позволяет
 * {@code BossBarsHudRenderer} получать снапшот без прямого доступа к
 * приватному полю {@code BossBarHud.bossBars}.</p>
 *
 * <h2>Доступ к bossBars:</h2>
 * <p>{@code @Shadow} позволяет Mixin-фреймворку получить доступ к приватному полю
 * {@code bossBars} без access widener через bytecode-манипуляции при компиляции.</p>
 *
 * <h2>Известные расхождения (GAP):</h2>
 * <ul>
 *   <li>Нет — логика cancel и sync идентична оригиналу.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.mixin;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.settings.BossBarHudSettings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;
import java.util.UUID;

@Mixin(BossBarHud.class)
public abstract class MixinBossBarHud {

    // ═══════════════════════════════════════════════════════════════════════
    // @Shadow — доступ к приватному полю BossBarHud.bossBars
    // Mixin-фреймворк обрабатывает это через bytecode-трансформацию.
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Приватное поле {@code BossBarHud.bossBars} — LinkedHashMap, order=insertion.
     *
     * <p>1:1 с оригиналом: {@code getBossBarHud().bossBars.values()} использовалось
     * в {@code drawDraggable()} для итерации всех boss bars.</p>
     */
    @Shadow
    private Map<UUID, ClientBossBar> bossBars;

    // ═══════════════════════════════════════════════════════════════════════
    // INJECT — HEAD cancel ванильного рендера + sync данных
    // 1:1 с BossBarHudMixin.render() оригинала
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Перехватывает {@code BossBarHud.render()} в HEAD.
     *
     * <p>Если {@code boss_bars} фича включена:</p>
     * <ol>
     *   <li>Синхронизирует данные в {@code BossBarHudSettings.syncBossBars()} —
     *       рендерер получит актуальный снапшот.</li>
     *   <li>Отменяет ванильный рендер ({@code ci.cancel()}) — 1:1 с оригиналом.</li>
     * </ol>
     *
     * <p>Если фича отключена — mixin не влияет, ванильные boss bars отображаются.</p>
     */
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void holo$onRender(DrawContext context, CallbackInfo ci) {
        if (!holo$isBossBarsEnabled()) return;

        // Синхронизируем данные перед отменой рендера.
        // Рендерер (BossBarsHudRenderer) получит актуальный снапшот через entries().
        BossBarHudSettings settings = holo$getSettings();
        if (settings != null && bossBars != null) {
            settings.syncBossBars(bossBars.values());
        }

        // 1:1 с оригиналом: ci.cancel() отменяет ванильный рендер boss bars
        ci.cancel();
    }

    // ═══════════════════════════════════════════════════════════════════════
    // Helpers
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Проверяет, включена ли {@code boss_bars} фича через {@code FeatureManagerService}.
     *
     * <p>Паттерн идентичен {@code holo$isPotionsEnabled()} и {@code holo$isHotBarEnabled()}
     * в {@link MixinInGameHud}.</p>
     */
    @Unique
    private boolean holo$isBossBarsEnabled() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return false;
        return core.services().get(FeatureManagerService.class)
            .map(fm -> fm.isEnabled("boss_bars"))
            .orElse(false);
    }

    /**
     * Возвращает {@link BossBarHudSettings} из ServiceRegistry, или {@code null}.
     */
    @Unique
    private BossBarHudSettings holo$getSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return null;
        return core.services().get(BossBarHudSettings.class).orElse(null);
    }
}
