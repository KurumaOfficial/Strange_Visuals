/**
 * Сервис диагностики для TestMode.
 *
 * <p>Собирает и выводит информацию о:</p>
 * <ul>
 *   <li>Зарегистрированных модулях</li>
 *   <li>Фичах и их статусах</li>
 *   <li>Темах GUI/HUD</li>
 *   <li>Ошибках и проблемах</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.diagnostics;

import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.util.HoloLogger;
import net.fabricmc.loader.api.FabricLoader;
import org.jetbrains.annotations.NotNull;

public final class DiagnosticsService {

    private final FeatureManagerService featureManager;
    private final ThemeManagerService themeManager;

    public DiagnosticsService(
        @NotNull FeatureManagerService featureManager,
        @NotNull ThemeManagerService themeManager
    ) {
        this.featureManager = featureManager;
        this.themeManager = themeManager;
    }

    /**
     * Выводит диагностику в лог.
     */
    public void printDiagnostics() {
        HoloLogger.info("═══════════════════════════════════════════════════════════════");
        HoloLogger.info(" HOLO DIAGNOSTICS (TestMode)");
        HoloLogger.info("═══════════════════════════════════════════════════════════════");

        printModules();
        printFeatures();
        printThemes();

        HoloLogger.info("═══════════════════════════════════════════════════════════════");
    }

    private void printModules() {
        HoloLogger.info("");
        HoloLogger.info("MODULES:");

        // Ищем все Holo модули
        FabricLoader.getInstance().getAllMods().stream()
            .filter(mod -> mod.getMetadata().getId().startsWith("holo_"))
            .forEach(mod -> {
                String id = mod.getMetadata().getId();
                String version = mod.getMetadata().getVersion().getFriendlyString();
                HoloLogger.info("  [{}] v{} — OK", id, version);
            });
    }

    private void printFeatures() {
        HoloLogger.info("");
        HoloLogger.info("FEATURES ({} total, {} enabled):",
            featureManager.getFeatureCount(),
            featureManager.getEnabledFeatureCount());

        featureManager.forEachWithStatus((id, feature, status, sourceModId) -> {
            String enabledStr = feature.settings().enabled().isEnabled() ? "ON" : "OFF";
            String statusStr = formatStatus(status);

            HoloLogger.info("  {} [{}] — {} (from {})",
                id, enabledStr, statusStr, sourceModId);

            if (!status.isOk() && status.reason() != null) {
                HoloLogger.info("    └─ {}", status.reason());
            }
        });
    }

    private void printThemes() {
        HoloLogger.info("");
        HoloLogger.info("THEMES:");
        HoloLogger.info("  GUI: {} themes, active: {}",
            themeManager.getGuiThemeCount(),
            themeManager.getActiveGuiThemeId() != null ? themeManager.getActiveGuiThemeId() : "none");
        HoloLogger.info("  HUD: {} themes, active: {}",
            themeManager.getHudThemeCount(),
            themeManager.getActiveHudThemeId() != null ? themeManager.getActiveHudThemeId() : "none");
    }

    private String formatStatus(HealthStatus status) {
        return switch (status.status()) {
            case OK -> "OK";
            case DEGRADED -> "DEGRADED";
            case FAILED -> "FAILED";
        };
    }
}
