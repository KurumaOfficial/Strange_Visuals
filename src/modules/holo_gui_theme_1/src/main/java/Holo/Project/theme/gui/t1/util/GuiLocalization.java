/**
 * Утилита локализации для Theme 1.
 *
 * <p>Получает {@link Holo.Project.api.system.localization.LocalizationService}
 * через ServiceRegistry, без прямой зависимости от holo_core.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.util;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.system.localization.LocalizationService;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuiLocalization {

    @Nullable
    private static LocalizationService service;

    /** Rate-limit flag: логируем fallback только один раз */
    private static boolean fallbackLogged = false;

    private GuiLocalization() {
        throw new AssertionError("No instances");
    }

    @NotNull
    public static String get(@NotNull String key) {
        return service().get(key);
    }

    @NotNull
    public static String format(@NotNull String key, @NotNull Object... args) {
        return service().format(key, args);
    }

    @NotNull
    private static LocalizationService service() {
        if (service == null) {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core != null && core.isInitialized()) {
                service = core.services().get(LocalizationService.class).orElse(null);
            }
        }

        if (service == null) {
            if (!fallbackLogged) {
                HoloLogger.warn("LocalizationService not available in ServiceRegistry, using keys");
                fallbackLogged = true;
            }
            // ВАЖНО: НЕ кешируем NoopService в поле — иначе реальный LocalizationService
            // никогда не будет подобран после инициализации HoloCoreAccessor.
            return NoopLocalizationService.INSTANCE;
        }

        return service;
    }

    private enum NoopLocalizationService implements LocalizationService {
        INSTANCE;

        @Override
        @NotNull
        public String get(@NotNull String key) {
            return key;
        }

        @Override
        @NotNull
        public String format(@NotNull String key, @NotNull Object... args) {
            return key;
        }

        @Override
        public boolean has(@NotNull String key) {
            return false;
        }

        /** No-op: этот fallback используется только до инициализации HoloCoreAccessor. Смена языка не поддерживается. */
        @Override
        public void setLanguage(@NotNull String locale) {
            // no-op intentional — этот экземпляр заменяется реальным LocalizationService после инициализации
        }
    }
}
