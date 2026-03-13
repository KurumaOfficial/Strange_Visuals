/**
 * Реализация {@link HudManagerService} — рендерит все зарегистрированные HUD элементы.
 *
 * <p>RECODE-аналог связки {@code DraggableRepository} + рендер-цикла из
 * {@code InGameHudMixin.onRender()} оригинала.</p>
 *
 * <h2>Жизненный цикл:</h2>
 * <ol>
 *   <li>{@code HoloCoreEntrypoint.initManagers()} → {@code new HudManager(eventBus, themeManager, featureManager)}</li>
 *   <li>{@code Feature.onRegister(ctx)} → {@code hudManagerService.register(this)}</li>
 *   <li>{@code RenderHudEvent} (каждый кадр) → {@code onRenderHud()} → render всех visible</li>
 * </ol>
 *
 * <h2>Порядок рендеринга:</h2>
 * <p>Элементы рендерятся в порядке регистрации (LinkedHashMap).
 * Для наложений (overlaps) этот порядок соответствует z-order снизу вверх.</p>
 *
 * <h2>Делегирование в тему (S014+):</h2>
 * <p>Если активная HUD тема предоставляет рендерер для элемента —
 * вызывается {@link HudElementRenderer#render(net.minecraft.client.gui.DrawContext, int, int, float)}.
 * Иначе — vanilla fallback: {@link HudElement#render(net.minecraft.client.gui.DrawContext, int, int, float)}.</p>
 *
 * <p>Маппинг оригинала: {@code HudStyleHelper.render()} → {@code theme.getRenderer(id).render()}</p>
 *
 * <h2>Позиции:</h2>
 * <p>Хранятся in-memory в рантайме и сериализуются через config persistence при save/load конфигов.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see HudManagerService
 * @see HudElement
 * @see HudElementRenderer
 */
package Holo.Project.core.hud;

import Holo.Project.api.event.EventBus;
import Holo.Project.api.event.EventPriority;
import Holo.Project.api.event.events.RenderHudEvent;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.api.hud.HudElementSettingsProvider;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.hud.HudPosition;
import Holo.Project.api.theme.HudTheme;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.core.gui.HoloGuiHostScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class HudManager implements HudManagerService {

    // ═══════════════════════════════════════════════════════════════════════
    // CONSTANTS
    // ═══════════════════════════════════════════════════════════════════════

    /** Радиус snap-прилипания (в scaled pixels) — 1:1 с оригиналом. */
    private static final int SNAP_RADIUS = 3;

    /** Цвет snap-линий — белый, непрозрачный. */
    private static final int SNAP_LINE_COLOR = 0xFFFFFFFF;

    // ═══════════════════════════════════════════════════════════════════════
    // DRAG STATE
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Состояние перетаскивания для одного HUD-элемента.
     *
     * <p>Аналог полей {@code dragging}, {@code dragX}, {@code dragY},
     * {@code width}, {@code height} из {@code AbstractDraggable} оригинала.</p>
     */
    private static final class DragState {
        /** Элемент сейчас перетаскивается. */
        boolean dragging;
        /** Смещение от позиции элемента до курсора при захвате. 1:1: dragX = x - mouseX */
        int offsetX;
        /** Смещение от позиции элемента до курсора при захвате. 1:1: dragY = y - mouseY */
        int offsetY;
        /** Кэш ширины с последнего кадра рендера (для hitbox и snap). */
        int cachedWidth;
        /** Кэш высоты с последнего кадра рендера (для hitbox и snap). */
        int cachedHeight;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // STATE
    // ═══════════════════════════════════════════════════════════════════════

    /** Зарегистрированные элементы в порядке добавления. */
    private final Map<String, HudElement> elements = new LinkedHashMap<>();

    /** Позиции элементов (id → pos). Хранит и незарегистрированные для переживания disable/enable. */
    private final Map<String, HudPosition> positions = new LinkedHashMap<>();

    /** Состояния перетаскивания (id → DragState). Параллельна с elements. */
    private final Map<String, DragState> dragStates = new LinkedHashMap<>();

    /** Кэш List<HudElement> — пересобирается при изменении реестра. */
    private volatile List<HudElement> cachedList = List.of();

    /** Флаг инвалидации кэша. */
    private boolean cacheInvalid = true;

    /**
     * ThemeManagerService — для получения активной HUD темы и её рендереров.
     * Аналог {@code StyleManager.getInstance().getCurrentHudStyle()} из оригинала.
     */
    @Nullable
    private final ThemeManagerService themeManager;

    /**
     * FeatureManagerService — для проверки enabled-состояния HUD-фичи.
     * 1:1 с оригиналом: {@code Module.isEnabled()} проверяется перед рендером драггабла.
     */
    @Nullable
    private final FeatureManagerService featureManager;

    /** @deprecated Оставлен для бинарной совместимости. Включённость управляется через FeatureManagerService. */
    @Deprecated
    @Nullable
    private HudElementSettingsProvider settingsProvider;

    /**
     * Элементы, для которых уже выдано предупреждение об отсутствии рендерера.
     * Исключает спам в лог.
     */
    private final Set<String> noRendererWarned = new HashSet<>();

    // ═══════════════════════════════════════════════════════════════════════
    // INIT
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Создаёт HudManager и подписывается на {@link RenderHudEvent}.
     *
     * <p>Приоритет HIGH — HudManager рендерится раньше фич, т.к. HUD
     * должен отрисоваться до GUI-оверлеев.</p>
     *
     * @param eventBus      шина событий, не null
     * @param themeManager  менеджер тем для делегирования рендера, может быть null
     * @param featureManager менеджер фич для проверки enabled-состояния, может быть null
     */
    public HudManager(@NotNull EventBus eventBus, @Nullable ThemeManagerService themeManager,
                      @Nullable FeatureManagerService featureManager) {
        Objects.requireNonNull(eventBus, "eventBus cannot be null");
        this.themeManager = themeManager;
        this.featureManager = featureManager;
        eventBus.subscribe(RenderHudEvent.class, EventPriority.HIGH, this::onRenderHud);
        HoloLogger.debug("HudManager initialized, subscribed to RenderHudEvent");
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudManagerService — REGISTRATION
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    public void register(@NotNull HudElement element) {
        Objects.requireNonNull(element, "element cannot be null");
        String id = element.elementId();

        if (elements.containsKey(id)) {
            HoloLogger.warn("HudElement '{}' already registered, skipping duplicate", id);
            return;
        }

        elements.put(id, element);

        // Инициализируем позицию дефолтной, если ещё не сохранена (survive disable/enable)
        positions.computeIfAbsent(id, k -> new HudPosition(element.defaultX(), element.defaultY()));

        // Создаём состояние drag для этого элемента
        dragStates.put(id, new DragState());

        cacheInvalid = true;
        HoloLogger.debug("HudElement registered: '{}' ('{}')", id, element.elementDisplayName());
    }

    @Override
    public void unregister(@NotNull String elementId) {
        Objects.requireNonNull(elementId, "elementId cannot be null");

        if (elements.remove(elementId) != null) {
            // Позицию НЕ удаляем — она переживёт disable/enable цикл
            dragStates.remove(elementId);
            cacheInvalid = true;
            HoloLogger.debug("HudElement unregistered: '{}'", elementId);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudManagerService — QUERIES
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public List<HudElement> elements() {
        rebuildCacheIfNeeded();
        return cachedList;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudManagerService — POSITION MANAGEMENT
    // ═══════════════════════════════════════════════════════════════════════

    @Override
    @Nullable
    public HudPosition getPosition(@NotNull String elementId) {
        return positions.get(elementId);
    }

    @Override
    public void setPosition(@NotNull String elementId, @NotNull HudPosition pos) {
        Objects.requireNonNull(pos, "pos cannot be null");

        HudPosition stored = positions.get(elementId);
        if (stored != null) {
            // Мутируем существующий объект — без аллокации
            stored.set(pos.x(), pos.y());
        } else {
            positions.put(elementId, pos.copy());
        }
    }

    @Override
    public void resetPosition(@NotNull String elementId) {
        HudElement element = elements.get(elementId);
        if (element == null) return;

        HudPosition pos = positions.get(elementId);
        if (pos != null) {
            pos.set(element.defaultX(), element.defaultY());
        } else {
            positions.put(elementId, new HudPosition(element.defaultX(), element.defaultY()));
        }
    }

    @Override
    public void resetAllPositions() {
        for (Map.Entry<String, HudElement> entry : elements.entrySet()) {
            HudElement el = entry.getValue();
            HudPosition pos = positions.get(entry.getKey());
            if (pos != null) {
                pos.set(el.defaultX(), el.defaultY());
            }
        }
        HoloLogger.debug("HudManager: all positions reset to defaults");
    }

    @Override
    @NotNull
    public Map<String, HudPosition> getAllPositions() {
        return Collections.unmodifiableMap(positions);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // RENDER LOOP
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Обрабатывает {@link RenderHudEvent} — рендерит все видимые HUD элементы.
     *
     * <h2>Порядок для каждого элемента:</h2>
     * <ol>
     *   <li>Если {@code featureManager.isEnabled(id) == false} — пропускаем (1:1: Module.isEnabled())</li>
     *   <li>Если {@code element.isVisible() == false} — пропускаем</li>
     *   <li>Если элемент перетаскивается — обновляем его позицию из мыши + snap</li>
     *   <li>Определяем рендерер: глобальная тема</li>
     *   <li>Если рендерер найден — рендерим и кэшируем размер</li>
     * </ol>
     *
     * <p>Snap-линии рисуются прямо в этом методе поверх InGameHud.</p>
     */
    private void onRenderHud(@NotNull RenderHudEvent event) {
        rebuildCacheIfNeeded();

        MinecraftClient mc = MinecraftClient.getInstance();

        // Auto-release: если LMB больше не зажата — останавливаем drag.
        // Это заменяет mouseReleased inject (ChatScreen не объявляет этот метод в 1.21.4).
        if (isDraggingAny() && mc != null && mc.getWindow() != null) {
            long handle = mc.getWindow().getHandle();
            if (GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_RELEASE) {
                handleMouseReleased(0, 0, 0);
            }
        }

        // Получаем scaled mouse coordinates — 1:1 с оригиналом (mc.mouse / scaleFactor)
        int mouseX = 0;
        int mouseY = 0;
        int windowWidth = 856;
        int windowHeight = 480;
        if (mc != null && mc.getWindow() != null) {
            double scale = mc.getWindow().getScaleFactor();
            mouseX = (int)(mc.mouse.getX() / scale);
            mouseY = (int)(mc.mouse.getY() / scale);
            windowWidth  = mc.getWindow().getScaledWidth();
            windowHeight = mc.getWindow().getScaledHeight();
        }

        // Глобальная HUD-тема (fallback если per-element стиль не задан)
        HudTheme globalTheme = resolveActiveTheme();

        List<HudElement> snapshot = cachedList;
        int size = snapshot.size();

        for (int i = 0; i < size; i++) {
            HudElement element = snapshot.get(i);
            String id = element.elementId();

            // 1. Feature enabled check — 1:1: Module.isEnabled() в оригинале
            if (featureManager != null && !featureManager.isEnabled(id)) {
                continue;
            }

            HudPosition pos = positions.get(id);
            if (pos == null) {
                continue;
            }

            DragState drag = dragStates.get(id);

            // 2. Element visibility check.
            // Исключение 1: если элемент активно перетаскивается — рендерим ВСЕГДА.
            // Исключение 2: если активен layout mode (ChatScreen/HoloGuiHostScreen) И элемент
            //   canDrag() — рендерим даже без контента (нет зелий, брони и т.д.).
            //   1:1 с оригиналом: ChatScreenMixin рендерил все draggables вне зависимости от canDraw().
            boolean isDragging = drag != null && drag.dragging;
            boolean inLayoutMode = isLayoutMode() && element.canDrag();
            if (!element.isVisible() && !isDragging && !inLayoutMode) {
                continue;
            }

            // 3. Drag: обновляем позицию из мыши + вычисляем snap (1:1 с оригиналом)
            if (drag != null && drag.dragging && element.canDrag()) {
                int w = drag.cachedWidth  > 0 ? drag.cachedWidth  : element.getWidth(event.drawContext());
                int h = drag.cachedHeight > 0 ? drag.cachedHeight : element.getHeight(event.drawContext());

                int newX = mouseX + drag.offsetX;
                int newY = mouseY + drag.offsetY;

                // Snap к другим элементам (radius = SNAP_RADIUS) — 1:1 с оригиналом
                for (int j = 0; j < size; j++) {
                    if (i == j) continue;
                    HudElement other = snapshot.get(j);
                    String otherId = other.elementId();
                    if (!other.canDrag()) continue;
                    if (featureManager != null && !featureManager.isEnabled(otherId)) continue;
                    if (!other.isVisible()) continue;

                    HudPosition otherPos = positions.get(otherId);
                    if (otherPos == null) continue;
                    DragState otherDrag = dragStates.get(otherId);

                    int ow = (otherDrag != null && otherDrag.cachedWidth  > 0) ? otherDrag.cachedWidth  : other.getWidth(event.drawContext());
                    int oh = (otherDrag != null && otherDrag.cachedHeight > 0) ? otherDrag.cachedHeight : other.getHeight(event.drawContext());
                    int ox = otherPos.x();
                    int oy = otherPos.y();

                    // Snap правого края THIS к левому краю OTHER
                    if (Math.abs(newX + w - ox) <= SNAP_RADIUS) {
                        newX = ox - w;
                        drawVerticalSnapLine(event.drawContext(), ox, windowHeight);
                    }
                    // Snap левого края THIS к правому краю OTHER
                    if (Math.abs(newX - (ox + ow)) <= SNAP_RADIUS) {
                        newX = ox + ow;
                        drawVerticalSnapLine(event.drawContext(), newX, windowHeight);
                    }
                    // Snap нижнего края THIS к верхнему краю OTHER
                    if (Math.abs(newY + h - oy) <= SNAP_RADIUS) {
                        newY = oy - h;
                        drawHorizontalSnapLine(event.drawContext(), windowWidth, oy);
                    }
                    // Snap верхнего края THIS к нижнему краю OTHER
                    if (Math.abs(newY - (oy + oh)) <= SNAP_RADIUS) {
                        newY = oy + oh;
                        drawHorizontalSnapLine(event.drawContext(), windowWidth, newY);
                    }
                    // Y-align snap (одинаковый Y) — 1:1 с оригиналом
                    if (Math.abs(newY - oy) <= SNAP_RADIUS) {
                        newY = oy;
                        drawHorizontalSnapLine(event.drawContext(), windowWidth, newY);
                    }
                }

                // Snap к центру экрана — 1:1 с оригиналом
                int centerX = (windowWidth  - w) / 2;
                int centerY = (windowHeight - h) / 2;
                if (Math.abs(newX - centerX) <= SNAP_RADIUS) {
                    newX = centerX;
                    drawVerticalSnapLine(event.drawContext(), windowWidth / 2, windowHeight);
                }
                if (Math.abs(newY - centerY) <= SNAP_RADIUS) {
                    newY = centerY;
                    drawHorizontalSnapLine(event.drawContext(), windowWidth, windowHeight / 2);
                }

                // Clamp к экрану — 1:1 с оригиналом
                newX = Math.max(0, Math.min(newX, windowWidth  - w));
                newY = Math.max(0, Math.min(newY, windowHeight - h));

                pos.set(newX, newY);
            }

            try {
                boolean renderingDisabled = isRenderingDisabled(id);
                HudElementRenderer renderer = renderingDisabled ? null : resolveRenderer(id, globalTheme);

                if (renderer != null) {
                    renderer.render(event.drawContext(), pos.x(), pos.y(), event.tickDelta());

                    // Кэшируем размер после рендера (используется в hitbox для drag)
                    if (drag != null) {
                        drag.cachedWidth  = element.getWidth(event.drawContext());
                        drag.cachedHeight = element.getHeight(event.drawContext());
                    }
                } else if (!renderingDisabled) {
                    if (noRendererWarned.add(id)) {
                        HoloLogger.warn(
                            "HUD element '{}' has no renderer in current theme — using vanilla fallback element.render()",
                            id
                        );
                    }

                    element.render(event.drawContext(), pos.x(), pos.y(), event.tickDelta());
                    if (drag != null) {
                        drag.cachedWidth  = element.getWidth(event.drawContext());
                        drag.cachedHeight = element.getHeight(event.drawContext());
                    }
                }
            } catch (Exception e) {
                HoloLogger.error("HudElement '" + id + "' render error", e);
            }
        }
    }

    /**
     * Определяет рендерер для конкретного элемента.
     *
     * <p>Использует глобальную активную HUD-тему.
     * Если settingsProvider задан (deprecated, backward compat) — учитывает per-element стиль.
     * Приоритет: HudElement.hudStyleId() → settingsProvider → globalTheme.</p>
     */
    @Nullable
    private HudElementRenderer resolveRenderer(@NotNull String elementId, @Nullable HudTheme globalTheme) {
        // 1. Per-element стиль из HudElement.hudStyleId() (настройка "HUD Style" каждой фичи)
        HudElement el = elements.get(elementId);
        if (el != null) {
            String styleId = el.hudStyleId();
            if ("None".equals(styleId)) return null;
            if (!styleId.isEmpty()) {
                HudTheme perTheme = (themeManager != null)
                    ? themeManager.getHudTheme(styleId).orElse(globalTheme)
                    : globalTheme;
                return (perTheme != null) ? perTheme.getRenderer(elementId) : null;
            }
        }
        // 2. Per-element стиль: только для backward compat с устаревшим settingsProvider
        if (settingsProvider != null) {
            String styleId = settingsProvider.getStyle(elementId);
            if ("None".equals(styleId)) return null;
            if (!styleId.isEmpty()) {
                HudTheme perTheme = (themeManager != null)
                    ? themeManager.getHudTheme(styleId).orElse(globalTheme)
                    : globalTheme;
                return (perTheme != null) ? perTheme.getRenderer(elementId) : null;
            }
        }
        // 3. Глобальная тема
        return (globalTheme != null) ? globalTheme.getRenderer(elementId) : null;
    }

    /**
     * Получает активную HUD тему из ThemeManagerService.
     */
    @Nullable
    private HudTheme resolveActiveTheme() {
        if (themeManager == null) return null;
        String activeId = themeManager.getActiveHudThemeId();
        if (activeId == null) return null;
        return themeManager.getHudTheme(activeId).orElse(null);
    }

    private boolean isRenderingDisabled(@NotNull String elementId) {
        HudElement element = elements.get(elementId);
        if (element != null) {
            String styleId = element.hudStyleId();
            if ("None".equals(styleId)) {
                return true;
            }
            if (!styleId.isEmpty()) {
                return false;
            }
        }

        return settingsProvider != null && "None".equals(settingsProvider.getStyle(elementId));
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudManagerService — SETTINGS PROVIDER
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * @deprecated Включённость HUD-фич управляется через {@code FeatureManagerService}.
     * Метод оставлен для бинарной совместимости.
     */
    @Deprecated
    @Override
    public void setSettingsProvider(@NotNull HudElementSettingsProvider provider) {
        this.settingsProvider = provider;
        HoloLogger.warn("HudManager.setSettingsProvider() is deprecated. Enable/disable via FeatureManager.");
    }

    @Override
    public boolean isElementEnabled(@NotNull String elementId) {
        if (featureManager != null) return featureManager.isEnabled(elementId);
        if (settingsProvider != null) return settingsProvider.isEnabled(elementId);
        return true;
    }

    @Override
    @NotNull
    public String getElementStyleId(@NotNull String elementId) {
        HudElement element = elements.get(elementId);
        if (element != null) {
            return element.hudStyleId();
        }
        if (settingsProvider != null) return settingsProvider.getStyle(elementId);
        return "";
    }

    // ═══════════════════════════════════════════════════════════════════════
    // HudManagerService — DRAG & DROP
    // 1:1 с оригинальным AbstractDraggable + ChatScreenMixin механизмом
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Обрабатывает нажатие мыши — запускает drag на элементе под курсором.
     *
     * <p>Аналог {@code AbstractDraggable.mouseClicked()} из оригинала.
     * Вызывается из {@code MixinChatScreen} — 1:1 с {@code ChatScreenMixin.onMouseClicked()}.</p>
     */
    @Override
    public void handleMouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return; // Только LMB — 1:1 с оригиналом

        rebuildCacheIfNeeded();
        List<HudElement> snapshot = cachedList;

        // Итерируем в обратном порядке — «верхний» элемент (последний рендеренный) захватывается первым
        for (int i = snapshot.size() - 1; i >= 0; i--) {
            HudElement element = snapshot.get(i);
            String id = element.elementId();

            // canDrag() = false у Armor (фиксированная позиция) — 1:1 с оригиналом
            if (!element.canDrag()) continue;
            if (featureManager != null && !featureManager.isEnabled(id)) continue;
            // isVisible() НЕ проверяем — 1:1 с оригиналом: AbstractDraggable.mouseClicked()
            // не проверяет видимость. Элемент можно перетащить даже без активных эффектов/брони.

            HudPosition pos = positions.get(id);
            DragState drag = dragStates.get(id);
            if (pos == null || drag == null) continue;

            // Hitbox: используем кэшированный размер с последнего рендера
            int w = drag.cachedWidth  > 0 ? drag.cachedWidth  : 80;
            int h = drag.cachedHeight > 0 ? drag.cachedHeight : 20;

            // Проверяем попадание курсора в hitbox — 1:1 с оригиналом
            if (mouseX >= pos.x() && mouseX <= pos.x() + w &&
                mouseY >= pos.y() && mouseY <= pos.y() + h) {

                drag.dragging = true;
                // Смещение = позиция элемента минус позиция курсора — 1:1: dragX = x - mouseX
                drag.offsetX = (int)(pos.x() - mouseX);
                drag.offsetY = (int)(pos.y() - mouseY);

                HoloLogger.debug("HUD drag started: '{}' at ({}, {})", id, pos.x(), pos.y());
                return; // Только один элемент за раз — 1:1 с оригиналом
            }
        }
    }

    /**
     * Обрабатывает отпускание мыши — завершает drag.
     *
     * <p>Аналог {@code AbstractDraggable.mouseReleased()} из оригинала.</p>
     */
    @Override
    public void handleMouseReleased(double mouseX, double mouseY, int button) {
        for (Map.Entry<String, DragState> entry : dragStates.entrySet()) {
            if (entry.getValue().dragging) {
                entry.getValue().dragging = false;
                HoloLogger.debug("HUD drag ended: '{}'", entry.getKey());
            }
        }
        // TODO(S014-v2): после завершения drag триггерить сохранение позиций HUD в конфиг.
    }

    /**
     * Проверяет, перетаскивается ли хотя бы один HUD-элемент прямо сейчас.
     */
    @Override
    public boolean isDraggingAny() {
        for (DragState state : dragStates.values()) {
            if (state.dragging) return true;
        }
        return false;
    }

    /**
     * Проверяет, активен ли layout mode (режим редактирования HUD).
     *
     * <p>Layout mode = любой экран открыт во время игры (ChatScreen или HoloGuiHostScreen).
     * В этом режиме ВСЕ draggable HUD-элементы показываются даже если isVisible()==false.</p>
     *
     * <p>1:1 с оригиналом: ChatScreenMixin рендерил все драггабли при открытом чате.</p>
     */
    @Override
    public boolean isLayoutMode() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.currentScreen == null) return false;
        return mc.currentScreen instanceof HoloGuiHostScreen
            || mc.currentScreen instanceof ChatScreen;
    }

    /**
     * Рендерит поверх GUI только активно перетаскиваемые HUD-элементы.
     *
     * <p>Вызывается из {@code HoloGuiHostScreen.render()} ПОСЛЕ рендера GUI темы.
     * Фиксирует z-order: перетаскиваемый элемент отображается ПОВЕРХ GUI панели.
     * 1:1 с оригиналом: {@code ChatScreenMixin.render()} рендерил dragging-элемент
     * поверх ChatScreen.</p>
     */
    @Override
    public void renderDraggingOverlay(@NotNull DrawContext ctx, float delta) {
        if (!isDraggingAny()) return;

        rebuildCacheIfNeeded();
        HudTheme globalTheme = resolveActiveTheme();

        for (HudElement element : cachedList) {
            String id = element.elementId();
            DragState drag = dragStates.get(id);
            if (drag == null || !drag.dragging) continue;

            HudPosition pos = positions.get(id);
            if (pos == null) continue;

            try {
                if (isRenderingDisabled(id)) {
                    continue;
                }

                HudElementRenderer renderer = resolveRenderer(id, globalTheme);
                if (renderer != null) {
                    renderer.render(ctx, pos.x(), pos.y(), delta);
                } else {
                    element.render(ctx, pos.x(), pos.y(), delta);
                }
            } catch (Exception e) {
                HoloLogger.error("HUD overlay render error for '" + id + "'", e);
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════
    // SNAP LINE HELPERS
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Рисует вертикальную snap-линию.
     * 1:1 с оригиналом: белая линия во всю высоту экрана.
     */
    private static void drawVerticalSnapLine(@NotNull DrawContext ctx, int x, int windowHeight) {
        ctx.fill(x, 0, x + 1, windowHeight, SNAP_LINE_COLOR);
    }

    /**
     * Рисует горизонтальную snap-линию.
     * 1:1 с оригиналом: белая линия во всю ширину экрана.
     */
    private static void drawHorizontalSnapLine(@NotNull DrawContext ctx, int windowWidth, int y) {
        ctx.fill(0, y, windowWidth, y + 1, SNAP_LINE_COLOR);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // CACHE + DIAGNOSTICS
    // ═══════════════════════════════════════════════════════════════════════

    private void rebuildCacheIfNeeded() {
        if (!cacheInvalid) {
            return;
        }
        // Копируем values() в неизменяемый список
        cachedList = List.copyOf(elements.values());
        cacheInvalid = false;
    }

    // ═══════════════════════════════════════════════════════════════════════
    // DIAGNOSTICS
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Возвращает количество зарегистрированных элементов.
     *
     * @return кол-во элементов
     */
    public int getElementCount() {
        return elements.size();
    }
}
