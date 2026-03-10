/**
 * Реестр сервисов для DI между модулями.
 *
 * <p>Модули регистрируют свои сервисы через ServiceRegistry,
 * другие модули получают их по интерфейсу.</p>
 *
 * <h2>Использование:</h2>
 * <pre>{@code
 * // Регистрация сервиса
 * services.register(ConfigService.class, new ConfigServiceImpl());
 *
 * // Получение сервиса
 * ConfigService config = services.get(ConfigService.class).orElseThrow();
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.service;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Supplier;

public interface ServiceRegistry {

    /**
     * Регистрирует сервис.
     *
     * @param serviceType тип сервиса (интерфейс)
     * @param implementation реализация
     * @param <T> тип сервиса
     * @throws IllegalStateException если сервис уже зарегистрирован
     */
    <T> void register(@NotNull Class<T> serviceType, @NotNull T implementation);

    /**
     * Регистрирует ленивый сервис.
     *
     * <p>Supplier вызывается только при первом запросе сервиса.</p>
     *
     * @param serviceType тип сервиса
     * @param supplier поставщик реализации
     * @param <T> тип сервиса
     */
    <T> void registerLazy(@NotNull Class<T> serviceType, @NotNull Supplier<T> supplier);

    /**
     * Получает сервис по типу.
     *
     * @param serviceType тип сервиса
     * @param <T> тип сервиса
     * @return сервис или empty если не зарегистрирован
     */
    @NotNull
    <T> Optional<T> get(@NotNull Class<T> serviceType);

    /**
     * Получает сервис или выбрасывает исключение.
     *
     * @param serviceType тип сервиса
     * @param <T> тип сервиса
     * @return сервис
     * @throws IllegalStateException если сервис не зарегистрирован
     */
    @NotNull
    default <T> T require(@NotNull Class<T> serviceType) {
        return get(serviceType).orElseThrow(() ->
            new IllegalStateException("Service not registered: " + serviceType.getName()));
    }

    /**
     * Проверяет, зарегистрирован ли сервис.
     *
     * @param serviceType тип сервиса
     * @return true если зарегистрирован
     */
    boolean isRegistered(@NotNull Class<?> serviceType);

    /**
     * Удаляет регистрацию сервиса.
     *
     * @param serviceType тип сервиса
     * @param <T> тип сервиса
     * @return true если был удалён
     */
    <T> boolean unregister(@NotNull Class<T> serviceType);
}
