/**
 * Статус здоровья компонента для диагностики.
 *
 * <p>Используется для:</p>
 * <ul>
 *   <li>Отображения состояния в TestMode</li>
 *   <li>Автоматического отключения сломанных фич</li>
 *   <li>Логирования проблем</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.health;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public record HealthStatus(
    @NotNull Status status,
    @Nullable String reason
) {

    /**
     * Возможные состояния здоровья.
     */
    public enum Status {
        /** Всё работает нормально */
        OK,

        /** Работает с ограничениями */
        DEGRADED,

        /** Не работает */
        FAILED
    }

    public HealthStatus {
        Objects.requireNonNull(status, "status cannot be null");
    }

    /**
     * Создаёт статус OK (всё хорошо).
     *
     * @return статус OK
     */
    @NotNull
    public static HealthStatus ok() {
        return new HealthStatus(Status.OK, null);
    }

    /**
     * Создаёт статус DEGRADED (работает с ограничениями).
     *
     * @param reason причина деградации
     * @return статус DEGRADED
     */
    @NotNull
    public static HealthStatus degraded(@NotNull String reason) {
        Objects.requireNonNull(reason, "reason cannot be null for DEGRADED status");
        return new HealthStatus(Status.DEGRADED, reason);
    }

    /**
     * Создаёт статус FAILED (не работает).
     *
     * @param reason причина отказа
     * @return статус FAILED
     */
    @NotNull
    public static HealthStatus failed(@NotNull String reason) {
        Objects.requireNonNull(reason, "reason cannot be null for FAILED status");
        return new HealthStatus(Status.FAILED, reason);
    }

    /**
     * Создаёт статус FAILED из исключения.
     *
     * @param exception исключение, вызвавшее отказ
     * @return статус FAILED
     */
    @NotNull
    public static HealthStatus failed(@NotNull Throwable exception) {
        Objects.requireNonNull(exception, "exception cannot be null");
        String message = exception.getMessage();
        return new HealthStatus(
            Status.FAILED,
            message != null ? message : exception.getClass().getSimpleName()
        );
    }

    /**
     * Проверяет, что статус OK.
     *
     * @return true если OK
     */
    public boolean isOk() {
        return status == Status.OK;
    }

    /**
     * Проверяет, что статус не FAILED.
     *
     * @return true если OK или DEGRADED
     */
    public boolean isOperational() {
        return status != Status.FAILED;
    }

    /**
     * Проверяет, что статус FAILED.
     *
     * @return true если FAILED
     */
    public boolean isFailed() {
        return status == Status.FAILED;
    }

    @Override
    public String toString() {
        if (reason == null) {
            return status.name();
        }
        return status.name() + ": " + reason;
    }
}
