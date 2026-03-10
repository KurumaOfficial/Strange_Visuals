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

import Holo.Project.api.HoloApiVersion;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.util.HoloLogger;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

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

    /**
     * Собирает диагностику в структурированном виде.
     *
     * @return данные диагностики
     */
    @NotNull
    public DiagnosticsData collect() {
        List<ModuleInfo> modules = new ArrayList<>();
        List<FeatureInfo> features = new ArrayList<>();

        // Модули
        FabricLoader.getInstance().getAllMods().stream()
            .filter(mod -> mod.getMetadata().getId().startsWith("holo_"))
            .forEach(mod -> {
                modules.add(new ModuleInfo(
                    mod.getMetadata().getId(),
                    mod.getMetadata().getVersion().getFriendlyString(),
                    HealthStatus.ok()
                ));
            });

        // Фичи
        featureManager.forEachWithStatus((id, feature, status, sourceModId) -> {
            features.add(new FeatureInfo(
                id,
                feature.displayName(),
                feature.settings().enabled().isEnabled(),
                status,
                sourceModId
            ));
        });

        return new DiagnosticsData(
            HoloApiVersion.VERSION,
            modules,
            features,
            themeManager.getActiveGuiThemeId(),
            themeManager.getActiveHudThemeId()
        );
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DATA CLASSES
    // ═══════════════════════════════════════════════════════════════════════════════

    public record DiagnosticsData(
        String apiVersion,
        List<ModuleInfo> modules,
        List<FeatureInfo> features,
        String activeGuiTheme,
        String activeHudTheme
    ) {}

    public record ModuleInfo(
        String id,
        String version,
        HealthStatus status
    ) {}

    public record FeatureInfo(
        String id,
        String displayName,
        boolean enabled,
        HealthStatus status,
        String sourceModId
    ) {}
}
