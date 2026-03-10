/**
 * Запись клиентского конфига (пресета настроек).
 *
 * <p>P2: создан для разблокировки ConfigManagerComponent на HOME странице GUI Theme 1.</p>
 *
 * @param name           имя конфига
 * @param lastModifiedMs время последнего изменения (Unix millis)
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.config;

import org.jetbrains.annotations.NotNull;

public record ClientConfig(@NotNull String name, long lastModifiedMs) {}
