/**
 * Менеджер фич — центральная точка управления всеми Feature.
 *
 * <p>Отвечает за:</p>
 * <ul>
 *   <li>Обнаружение и регистрацию фич через entrypoints</li>
 *   <li>Включение/выключение фич</li>
 *   <li>Вызов tick/render ТОЛЬКО для enabled фич</li>
 *   <li>Health check и изоляцию ошибок</li>
 * </ul>
 *
 * <h2>ВАЖНО — Disabled = 0 работы:</h2>
 * <p>Выключенные фичи НЕ получают onTick/onRender.
 * Это обеспечивает нулевой overhead для disabled фич.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.feature;

import Holo.Project.api.event.EventBus;
import Holo.Project.api.event.events.RenderHudEvent;
import Holo.Project.api.event.events.TickEvent;
import Holo.Project.api.event.events.WorldChangeEvent;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.FeatureProvider;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.api.util.HoloLogger;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

public final class FeatureManager implements FeatureManagerService {

    private final MinecraftClient client;
    private final ServiceRegistry services;
    private final EventBus eventBus;

    /** Все зарегистрированные фичи по ID */
    private final Map<String, FeatureEntry> features = new ConcurrentHashMap<>();

    /** Кэш enabled фич для быстрого доступа в tick/render */
    private volatile List<FeatureEntry> enabledFeatures = List.of();

    /** Контекст для фич (переиспользуется) */
    private final FeatureContext featureContext;

    /** Флаг для отложенной пересборки кэша */
    private volatile boolean cacheInvalid = true;

    public FeatureManager(
        @NotNull MinecraftClient client,
        @NotNull ServiceRegistry services,
        @NotNull EventBus eventBus
    ) {
        this.client = Objects.requireNonNull(client, "client cannot be null");
        this.services = Objects.requireNonNull(services, "services cannot be null");
        this.eventBus = Objects.requireNonNull(eventBus, "eventBus cannot be null");

        this.featureContext = new FeatureContext(client, services, eventBus);

        // Подписываемся на события
        eventBus.subscribe(TickEvent.class, this::onTick);
        eventBus.subscribe(RenderHudEvent.class, this::onRenderHud);
        eventBus.subscribe(WorldChangeEvent.class, this::onWorldChange);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DISCOVERY & REGISTRATION
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Обнаруживает и регистрирует фичи через entrypoints.
     */
    public void discoverAndRegisterFeatures() {
        HoloLogger.debug("Discovering features via entrypoints...");

        List<EntrypointContainer<FeatureProvider>> containers =
            FabricLoader.getInstance().getEntrypointContainers(
                FeatureProvider.ENTRYPOINT_KEY,
                FeatureProvider.class
            );

        for (EntrypointContainer<FeatureProvider> container : containers) {
            String modId = container.getProvider().getMetadata().getId();

            try {
                FeatureProvider provider = container.getEntrypoint();
                List<Feature> provided = provider.provideFeatures();

                HoloLogger.debug("Provider '{}' from mod '{}' provides {} features",
                    provider.providerId(), modId, provided.size());

                for (Feature feature : provided) {
                    registerFeature(feature, modId);
                }
            } catch (Exception e) {
                HoloLogger.error("Failed to load features from mod '{}': {}", modId, e.getMessage());
            }
        }

        HoloLogger.info("Feature discovery complete: {} features registered", features.size());
    }

    /**
     * Регистрирует фичу.
     *
     * @param feature фича
     * @param sourceModId ID мода-источника
     */
    public void registerFeature(@NotNull Feature feature, @NotNull String sourceModId) {
        Objects.requireNonNull(feature, "feature cannot be null");
        Objects.requireNonNull(sourceModId, "sourceModId cannot be null");

        String id = feature.id();

        if (features.containsKey(id)) {
            HoloLogger.warn("Feature '{}' already registered, skipping duplicate from '{}'",
                id, sourceModId);
            return;
        }

        FeatureEntry entry = new FeatureEntry(feature, sourceModId);
        features.put(id, entry);

        // Вызываем onRegister
        try {
            feature.onRegister(featureContext);
            HoloLogger.debug("Feature registered: {} ({})", id, feature.displayName());
        } catch (Exception e) {
            entry.setStatus(HealthStatus.failed(e));
            HoloLogger.error("Feature '{}' failed during registration: {}", id, e.getMessage());
        }

        // Инвалидируем кэш
        cacheInvalid = true;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ENABLE / DISABLE
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Включает фичу.
     *
     * @param featureId ID фичи
     * @return true если успешно включена
     */
    @Override
    public boolean enable(@NotNull String featureId) {
        FeatureEntry entry = features.get(featureId);
        if (entry == null) {
            HoloLogger.warn("Cannot enable unknown feature: {}", featureId);
            return false;
        }

        if (entry.isEnabled()) {
            return true; // Уже включена
        }

        try {
            entry.feature.settings().enabled().setValue(true);
            entry.feature.onEnable(featureContext);
            entry.setStatus(HealthStatus.ok());
            cacheInvalid = true;

            HoloLogger.debug("Feature enabled: {}", featureId);
            return true;
        } catch (Exception e) {
            entry.setStatus(HealthStatus.failed(e));
            entry.feature.settings().enabled().setValue(false);
            HoloLogger.error("Failed to enable feature '{}': {}", featureId, e.getMessage());
            return false;
        }
    }

    /**
     * Выключает фичу.
     *
     * @param featureId ID фичи
     * @return true если успешно выключена
     */
    @Override
    public boolean disable(@NotNull String featureId) {
        FeatureEntry entry = features.get(featureId);
        if (entry == null) {
            return false;
        }

        if (!entry.isEnabled()) {
            return true; // Уже выключена
        }

        try {
            entry.feature.settings().enabled().setValue(false);
            entry.feature.onDisable(featureContext);
            cacheInvalid = true;

            HoloLogger.debug("Feature disabled: {}", featureId);
            return true;
        } catch (Exception e) {
            HoloLogger.error("Error during feature '{}' disable: {}", featureId, e.getMessage());
            // Всё равно считаем выключенной
            cacheInvalid = true;
            return true;
        }
    }

    /**
     * Переключает состояние фичи.
     *
     * @param featureId ID фичи
     * @return новое состояние (true = включена)
     */
    @Override
    public boolean toggle(@NotNull String featureId) {
        FeatureEntry entry = features.get(featureId);
        if (entry == null) {
            return false;
        }

        if (entry.isEnabled()) {
            disable(featureId);
            return false;
        } else {
            enable(featureId);
            return true;
        }
    }

    /**
     * Выключает все фичи.
     */
    public void disableAll() {
        for (String id : features.keySet()) {
            disable(id);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // TICK & RENDER (только для enabled фич!)
    // ═══════════════════════════════════════════════════════════════════════════════

    private void onTick(TickEvent event) {
        rebuildCacheIfNeeded();

        for (FeatureEntry entry : enabledFeatures) {
            if (!entry.status.isOperational()) {
                continue;
            }

            try {
                entry.feature.onTick(featureContext);
            } catch (Exception e) {
                handleFeatureError(entry, "tick", e);
            }
        }
    }

    private void onRenderHud(RenderHudEvent event) {
        rebuildCacheIfNeeded();

        RenderContext renderCtx = RenderContext.from(
            featureContext,
            event.drawContext(),
            event.tickDelta()
        );

        for (FeatureEntry entry : enabledFeatures) {
            if (!entry.status.isOperational()) {
                continue;
            }

            try {
                entry.feature.onRender(renderCtx);
            } catch (Exception e) {
                handleFeatureError(entry, "render", e);
            }
        }
    }

    private void onWorldChange(WorldChangeEvent event) {
        for (FeatureEntry entry : features.values()) {
            try {
                entry.feature.onWorldChange(featureContext);
            } catch (Exception e) {
                HoloLogger.error("Feature '{}' error on world change: {}",
                    entry.feature.id(), e.getMessage());
            }
        }
    }

    private void handleFeatureError(FeatureEntry entry, String phase, Exception e) {
        entry.errorCount++;

        // Логируем только первую ошибку
        if (entry.errorCount == 1) {
            HoloLogger.error("Feature '{}' error in {}: {}",
                entry.feature.id(), phase, e.getMessage());
        }

        // После 3 ошибок переводим в FAILED и отключаем
        if (entry.errorCount >= 3) {
            entry.setStatus(HealthStatus.failed("Too many errors: " + e.getMessage()));
            HoloLogger.error("Feature '{}' disabled due to repeated errors", entry.feature.id());

            // Принудительно выключаем
            try {
                entry.feature.settings().enabled().setValue(false);
                entry.feature.onDisable(featureContext);
            } catch (Exception disableEx) {
                // Логируем как debug — основная ошибка уже залогирована выше
                HoloLogger.debug("Error during emergency disable of '{}': {}",
                    entry.feature.id(), disableEx.getMessage());
            }

            cacheInvalid = true;
        }
    }

    private void rebuildCacheIfNeeded() {
        if (!cacheInvalid) {
            return;
        }

        List<FeatureEntry> enabled = new ArrayList<>();
        for (FeatureEntry entry : features.values()) {
            if (entry.isEnabled() && entry.status.isOperational()) {
                enabled.add(entry);
            }
        }

        enabledFeatures = List.copyOf(enabled);
        cacheInvalid = false;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // QUERIES
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает фичу по ID.
     *
     * @param featureId ID фичи
     * @return фича или null
     */
    @Override
    @NotNull
    public Optional<Feature> getFeature(@NotNull String featureId) {
        FeatureEntry entry = features.get(featureId);
        return Optional.ofNullable(entry != null ? entry.feature : null);
    }

    @Override
    public boolean hasFeature(@NotNull String featureId) {
        return features.containsKey(featureId);
    }

    @Override
    public boolean isEnabled(@NotNull String featureId) {
        FeatureEntry entry = features.get(featureId);
        return entry != null && entry.isEnabled();
    }

    /**
     * Получает все фичи.
     *
     * @return неизменяемая коллекция фич
     */
    @Override
    @NotNull
    public Collection<Feature> getAllFeatures() {
        return features.values().stream()
            .map(e -> e.feature)
            .toList();
    }

    /**
     * Получает фичи по категории.
     *
     * @param category категория
     * @return список фич
     */
    @Override
    @NotNull
    public Collection<Feature> getFeaturesByCategory(@NotNull FeatureCategory category) {
        return features.values().stream()
            .filter(e -> e.feature.category() == category)
            .map(e -> e.feature)
            .toList();
    }

    /**
     * Получает статус здоровья фичи.
     *
     * @param featureId ID фичи
     * @return статус или null если фича не найдена
     */
    @Override
    @Nullable
    public HealthStatus getFeatureStatus(@NotNull String featureId) {
        FeatureEntry entry = features.get(featureId);
        return entry != null ? entry.status : null;
    }

    /**
     * Возвращает количество зарегистрированных фич.
     *
     * @return количество фич
     */
    @Override
    public int getFeatureCount() {
        return features.size();
    }

    /**
     * Возвращает количество включённых фич.
     *
     * @return количество enabled фич
     */
    @Override
    public int getEnabledFeatureCount() {
        rebuildCacheIfNeeded();
        return enabledFeatures.size();
    }

    @Override
    public int getHealthyFeatureCount() {
        return (int) features.values().stream()
            .filter(e -> e.status.status() == HealthStatus.Status.OK)
            .count();
    }

    @Override
    public int getDegradedFeatureCount() {
        return (int) features.values().stream()
            .filter(e -> e.status.status() == HealthStatus.Status.DEGRADED)
            .count();
    }

    @Override
    public int getFailedFeatureCount() {
        return (int) features.values().stream()
            .filter(e -> e.status.status() == HealthStatus.Status.FAILED)
            .count();
    }

    /**
     * Итерирует по всем фичам с их статусами (для диагностики).
     *
     * @param consumer consumer (featureId, feature, status, sourceModId)
     */
    @Override
    public void forEachWithStatus(@NotNull FeatureManagerService.FeatureStatusConsumer consumer) {
        for (FeatureEntry entry : features.values()) {
            consumer.accept(entry.feature.id(), entry.feature, entry.status, entry.sourceModId);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INNER CLASSES
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final class FeatureEntry {
        final Feature feature;
        final String sourceModId;
        volatile HealthStatus status = HealthStatus.ok();
        volatile int errorCount = 0;

        FeatureEntry(Feature feature, String sourceModId) {
            this.feature = feature;
            this.sourceModId = sourceModId;
        }

        boolean isEnabled() {
            return feature.settings().enabled().isEnabled();
        }

        void setStatus(HealthStatus status) {
            this.status = status;
        }
    }
}
