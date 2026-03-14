/**
 * Список модулей (Feature) для активной категории.
 *
 * <p>1:1 порт из оригинала {@code CategoryComponent} (646 строк).</p>
 *
 * <p>Содержит все функции оригинала:</p>
 * <ul>
 *   <li>Сортировка модулей по кол-ву настроек (рекурсивно, больше → выше)</li>
 *   <li>Deep search по имени/описанию/значениям Select/MultiSelect + рекурсивно GroupSetting</li>
 *   <li>Scroll clamping: {@code MathHelper.clamp(scroll, -maxScrollHeight, 0)}</li>
 *   <li>Scissor clipping для области контента</li>
 *   <li>Persistent column assignment (bottom-to-top) + CLIENT special logic</li>
 *   <li>Тултипы для модулей и настроек при hover</li>
 *   <li>Scroll speed: {@code amount * 20}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.api.feature.setting.MultiSelectSetting;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.theme.gui.GuiDataSource;
import Holo.Project.theme.gui.t1.component.setting.AbstractSettingComponent;
import Holo.Project.theme.gui.t1.model.GuiCategory;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.rendering.util.ScissorStack;
import Holo.Project.theme.gui.t1.window.WindowManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ModuleListComponent extends BaseComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 с оригиналом CategoryComponent)
    // ═══════════════════════════════════════════════════════════════

    /** Ширина одной колонки модулей (1:1: 130) */
    private static final int COLUMN_WIDTH = 130;

    /** Горизонтальный зазор между колонками (1:1: 10) */
    private static final int COLUMN_GAP = 10;

    /** Вертикальный зазор между карточками (1:1: 10) */
    private static final int ROW_GAP = 10;

    /** Левый отступ от края меню до контента (1:1: menuScreen.x + 42) */
    private static final int LEFT_OFFSET = 42;

    /** Верхний отступ до контента (1:1: menuScreen.y + 32) */
    private static final int TOP_OFFSET = 32;

    /** Отступ для scissor-области X (1:1: 33.0F) */
    private static final float SCISSOR_OFFSET_X = 33.0f;

    /** Отступ для scissor-области Y (1:1: 28.0F) */
    private static final float SCISSOR_OFFSET_Y = 28.0f;

    /** Скорость скролла (1:1: amount * 20.0) */
    private static final double SCROLL_SPEED = 20.0;

    /** Скорость сглаживания скролла (1:1: MathUtil.interpolateSmooth(2.0, ...)) */
    private static final double SMOOTH_FACTOR = 2.0;

    // ═══════════════════════════════════════════════════════════════
    // Зависимости
    // ═══════════════════════════════════════════════════════════════

    private GuiDataSource dataSource;
    @Nullable
    private FeatureManagerService featureManagerService;
    private final CategoryController categoryController;
    private final SearchComponent searchComponent;
    private final ModuleDescriptionComponent descriptionComponent;

    // ═══════════════════════════════════════════════════════════════
    // Состояние
    // ═══════════════════════════════════════════════════════════════

    private final List<ModuleCardComponent> cards = new ArrayList<>();
    private final List<ModuleCardComponent> visibleCards = new ArrayList<>();
    private final List<ModuleCardComponent> prevVisibleCards = new ArrayList<>();

    /** Persistent column assignments (1:1 с оригиналом assignedColumns) */
    private final Map<ModuleCardComponent, Integer> assignedColumns = new HashMap<>();

    /** Категория при последнем assignColumns (1:1: lastCategory) */
    @Nullable
    private GuiCategory lastCategory = null;

    /** Поисковый запрос при последнем assignColumns (1:1: lastSearchText) */
    private String lastSearchText = "";

    /** Был ли первый рендер завершён (для forceVisualSync) */
    private boolean isFirstRenderComplete = false;

    /** Флаг первой инициализации колонок */
    private boolean isColumnsInitialized = false;

    private double scroll = 0.0;
    private double smoothedScroll = 0.0;

    /** Последние координаты мыши (для тултипов, 1:1: this.mouseX/mouseY) */
    private int lastMouseX = 0;
    private int lastMouseY = 0;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    public ModuleListComponent(
        GuiDataSource dataSource,
        CategoryController categoryController,
        SearchComponent searchComponent,
        ModuleDescriptionComponent descriptionComponent
    ) {
        this.dataSource = dataSource;
        this.categoryController = categoryController;
        this.searchComponent = searchComponent;
        this.descriptionComponent = descriptionComponent;
    }

    // ═══════════════════════════════════════════════════════════════
    // Public API
    // ═══════════════════════════════════════════════════════════════

    public void setDataSource(GuiDataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void setFeatureManagerService(@Nullable FeatureManagerService featureManagerService) {
        this.featureManagerService = featureManagerService;
    }

    /**
     * Перестроить список карточек.
     *
     * <p>1:1: сортировка по кол-ву настроек (countAllSettings, рекурсивно).
     * Больше настроек → выше в списке.</p>
     */
    public void refresh() {
        cards.clear();
        assignedColumns.clear();
        isColumnsInitialized = false;
        isFirstRenderComplete = false;
        lastCategory = null;
        lastSearchText = "";

        if (dataSource == null) {
            return;
        }

        // 1:1 с оригиналом: сортируем по количеству настроек (больше = выше)
        List<Feature> sortedFeatures = new ArrayList<>(dataSource.features());
        sortedFeatures.sort(Comparator.comparingInt(
            (Feature f) -> countAllSettings(f)).reversed()
        );

        for (Feature feature : sortedFeatures) {
            cards.add(new ModuleCardComponent(feature, categoryController, featureManagerService));
        }
    }

    @Override
    public void tick() {
        for (ModuleCardComponent card : cards) {
            card.updateLayout();
            card.tick();
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;

        GuiCategory category = categoryController.currentCategory();

        // Если это специальная категория (HOME, PERSONAL_INFO) — модули не рендерим
        if (category == GuiCategory.HOME || category == GuiCategory.PERSONAL_INFO) {
            return;
        }

        // Собираем видимые карточки
        visibleCards.clear();
        for (ModuleCardComponent card : cards) {
            if (isFeatureVisible(card.feature(), category)) {
                visibleCards.add(card);
            }
        }

        // 1:1: переназначаем колонки при смене категории или поискового запроса
        String currentSearchText = searchComponent.text().toLowerCase();
        if (!isColumnsInitialized) {
            isColumnsInitialized = true;
            lastCategory = category;
            lastSearchText = currentSearchText;
            assignColumns(category);
        } else if (category != lastCategory || !currentSearchText.equals(lastSearchText)) {
            lastCategory = category;
            lastSearchText = currentSearchText;
            assignColumns(category);
        }

        // forceVisualSync для карт, которые появились в новом фрейме (1:1)
        for (ModuleCardComponent card : visibleCards) {
            if (!prevVisibleCards.contains(card)) {
                card.forceVisualSync();
            }
        }

        // 1:1: при первом рендере — принудительно синхронизируем все карточки
        boolean forceSync = !isFirstRenderComplete;

        // Scissor: обрезаем контент областью (1:1: scissorManager.push)
        ScissorStack.push(
            context,
            x + SCISSOR_OFFSET_X,
            y + SCISSOR_OFFSET_Y,
            width - SCISSOR_OFFSET_X,
            height - SCISSOR_OFFSET_Y - 1.0f
        );

        // Рассчитываем высоты колонок для bottom-to-top рендеринга (1:1: calculateOffsets)
        int[] offsets = calculateOffsets();

        // Рендерим карточки bottom-to-top (1:1: for i = size-1 downto 0)
        for (int i = visibleCards.size() - 1; i >= 0; i--) {
            ModuleCardComponent card = visibleCards.get(i);
            int cardH = card.cardHeight() + ROW_GAP;
            int column = getCardColumn(card);

            float cardX = x + LEFT_OFFSET + column * (COLUMN_WIDTH + COLUMN_GAP);
            float cardY = (float) (y + TOP_OFFSET + ROW_GAP + offsets[column] - cardH + smoothedScroll);

            card.position(cardX, cardY).size(COLUMN_WIDTH, card.cardHeight());

            if (forceSync) {
                card.forceVisualSync();
            }

            card.render(context, mouseX, mouseY, delta);
            offsets[column] -= cardH;
        }

        if (!isFirstRenderComplete) {
            isFirstRenderComplete = true;
        }

        ScissorStack.pop(context);

        // Тултипы (1:1: renderTooltips) — рендерятся ПОСЛЕ scissor.pop
        renderTooltips(context);

        // 1:1: scroll clamping
        int maxScrollHeight = calculateMaxScrollHeight();
        scroll = MathHelper.clamp(scroll, -maxScrollHeight, 0.0);

        // 1:1: smoothed scroll (MathUtil.interpolateSmooth(2.0, smoothed, target))
        smoothedScroll = interpolateSmooth(SMOOTH_FACTOR, smoothedScroll, scroll);

        prevVisibleCards.clear();
        prevVisibleCards.addAll(visibleCards);
    }

    // ═══════════════════════════════════════════════════════════════
    // Tooltips (1:1 с оригиналом renderTooltips)
    // ═══════════════════════════════════════════════════════════════

    /**
     * 1:1 с оригиналом CategoryComponent.renderTooltips().
     *
     * <p>Логика:</p>
     * <ol>
     *   <li>Если мышь над окном WindowManager — не показываем тултип</li>
     *   <li>Если мышь над заголовком карточки — показываем описание модуля</li>
     *   <li>Если мышь над конкретной настройкой — показываем описание настройки</li>
     *   <li>Иначе — скрываем тултип</li>
     * </ol>
     */
    private void renderTooltips(DrawContext context) {
        if (descriptionComponent == null) {
            return;
        }

        WindowManager windowManager = WindowManager.getInstance();
        if (windowManager.isMouseOverAnyWindow(lastMouseX, lastMouseY)) {
            return;
        }

        for (ModuleCardComponent card : visibleCards) {
            if (!card.isHover(lastMouseX, lastMouseY)) {
                continue;
            }

            // 1:1: проверяем hover над заголовком
            float headerHeight = card.feature().showEnable() ? 40.0f : 28.0f;
            if (lastMouseY < card.getY() + headerHeight) {
                descriptionComponent.setHoveredFeature(card.feature());
                descriptionComponent.render(context, lastMouseX, lastMouseY, 0.0f);
                return;
            }

            // 1:1: проверяем hover над конкретной настройкой
            for (AbstractSettingComponent settingComponent : card.getComponents()) {
                if (settingComponent.isHover(lastMouseX, lastMouseY)) {
                    descriptionComponent.setHoveredSetting(settingComponent.getSetting());
                    descriptionComponent.render(context, lastMouseX, lastMouseY, 0.0f);
                    return;
                }
            }
            break;
        }

        descriptionComponent.hide();
    }

    // ═══════════════════════════════════════════════════════════════
    // Search (1:1 deep search)
    // ═══════════════════════════════════════════════════════════════

    /**
     * 1:1 с оригиналом shouldRenderComponent / searchInSetting.
     *
     * <p>Deep search по:</p>
     * <ul>
     *   <li>Имени модуля (displayName)</li>
     *   <li>Имени настройки (displayName)</li>
     *   <li>Описанию настройки (description)</li>
     *   <li>Значениям SelectSetting (options)</li>
     *   <li>Значениям MultiSelectSetting (options)</li>
     *   <li>Рекурсивно GroupSetting.children()</li>
     * </ul>
     */
    private boolean isFeatureVisible(Feature feature, GuiCategory category) {
        if (category == GuiCategory.SEARCH) {
            String search = searchComponent.text().toLowerCase();
            if (search.isEmpty()) {
                return false;
            }
            // Поиск по имени модуля
            if (feature.displayName().toLowerCase().contains(search)) {
                return true;
            }
            // Deep search по настройкам (1:1)
            return feature.settings().all().stream()
                .anyMatch(setting -> searchInSetting(setting, search));
        }

        if (category.isSpecial()) {
            return false;
        }

        FeatureCategory featureCategory = category.featureCategory();
        return featureCategory != null && feature.category() == featureCategory;
    }

    /**
     * 1:1 с оригиналом CategoryComponent.searchInSetting().
     *
     * <p>Рекурсивно ищет searchText в:</p>
     * <ul>
     *   <li>setting.displayName()</li>
     *   <li>setting.description()</li>
     *   <li>SelectSetting.options()</li>
     *   <li>MultiSelectSetting.options()</li>
     *   <li>GroupSetting.children() (рекурсия)</li>
     * </ul>
     */
    @SuppressWarnings("rawtypes")
    private boolean searchInSetting(Setting<?> setting, String searchText) {
        // По имени настройки
        if (setting.displayName().toLowerCase().contains(searchText)) {
            return true;
        }
        // По описанию настройки
        if (setting.description() != null && setting.description().toLowerCase().contains(searchText)) {
            return true;
        }
        // По значениям SelectSetting
        if (setting instanceof SelectSetting selectSetting) {
            List<?> options = selectSetting.options();
            if (options != null) {
                for (Object option : options) {
                    if (option.toString().toLowerCase().contains(searchText)) {
                        return true;
                    }
                }
            }
        }
        // По значениям MultiSelectSetting
        if (setting instanceof MultiSelectSetting multiSelectSetting) {
            List<?> options = multiSelectSetting.options();
            if (options != null) {
                for (Object option : options) {
                    if (option.toString().toLowerCase().contains(searchText)) {
                        return true;
                    }
                }
            }
        }
        // Рекурсивно для GroupSetting
        if (setting instanceof GroupSetting groupSetting) {
            return groupSetting.children().stream()
                .anyMatch(child -> searchInSetting(child, searchText));
        }
        return false;
    }

    // ═══════════════════════════════════════════════════════════════
    // Column assignment (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    /**
     * 1:1 с оригиналом CategoryComponent.assignColumns().
     *
     * <p>Bottom-to-top итерация по видимым карточкам, с persistent Map.</p>
     * <p>Специальная логика для CLIENT: "Theme"→col0, "Fake Player"/"Key Bind"→col1.</p>
     */
    private void assignColumns(GuiCategory category) {
        assignedColumns.clear();
        int columnIndex = 0;

        for (int i = cards.size() - 1; i >= 0; i--) {
            ModuleCardComponent card = cards.get(i);
            Feature feature = card.feature();

            // Фильтруем: только карточки, видимые для данной категории
            if (!isFeatureVisible(feature, category)) {
                continue;
            }

            // 1:1: специальная логика для CLIENT категории
            if (category == GuiCategory.CLIENT) {
                String featureName = feature.displayName();
                int targetColumn = switch (featureName) {
                    case "Theme" -> 0;
                    case "Fake Player", "Key Bind" -> 1;
                    default -> columnIndex++ % 2;
                };
                assignedColumns.put(card, targetColumn);
            } else {
                // Стандартное распределение по колонкам
                assignedColumns.put(card, columnIndex % 2);
                columnIndex++;
            }
        }
    }

    /**
     * Получает назначенную колонку для карточки.
     *
     * @param card карточка
     * @return 0 или 1
     */
    private int getCardColumn(ModuleCardComponent card) {
        return assignedColumns.getOrDefault(card, 0);
    }

    // ═══════════════════════════════════════════════════════════════
    // Scroll math (1:1)
    // ═══════════════════════════════════════════════════════════════

    /**
     * 1:1 с оригиналом CategoryComponent.calculateOffsets().
     *
     * <p>Суммирует высоты видимых карточек по колонкам (bottom-to-top).</p>
     */
    private int[] calculateOffsets() {
        int[] offsets = new int[2];
        for (int i = visibleCards.size() - 1; i >= 0; i--) {
            ModuleCardComponent card = visibleCards.get(i);
            int cardH = card.cardHeight() + ROW_GAP;
            int column = getCardColumn(card);
            offsets[column] += cardH;
        }
        return offsets;
    }

    /**
     * 1:1 с оригиналом CategoryComponent.calculateMaxScrollHeight().
     *
     * <p>{@code maxScroll = max(col0, col1) - visibleHeight}</p>
     */
    private int calculateMaxScrollHeight() {
        int[] offsets = calculateOffsets();
        int maxColumnHeight = Math.max(offsets[0], offsets[1]);
        int visibleHeight = (int) (height - 38);
        int maxScroll = maxColumnHeight - visibleHeight;
        return Math.max(0, maxScroll);
    }

    /**
     * 1:1 с оригиналом MathUtil.interpolateSmooth().
     *
     * @param speed   скорость интерполяции (1:1: 2.0)
     * @param current текущее значение
     * @param target  целевое значение
     * @return новое значение
     */
    private static double interpolateSmooth(double speed, double current, double target) {
        return current + (target - current) * speed * 0.1;
    }

    // ═══════════════════════════════════════════════════════════════
    // Settings count (1:1 с оригиналом countAllSettings)
    // ═══════════════════════════════════════════════════════════════

    /**
     * 1:1 с оригиналом CategoryComponent.countAllSettings().
     *
     * <p>Рекурсивно подсчитывает все настройки, включая вложенные в GroupSetting.</p>
     */
    private static int countAllSettings(Feature feature) {
        int count = 0;
        for (Setting<?> setting : feature.settings().all()) {
            count++;
            if (setting instanceof GroupSetting groupSetting) {
                count += countSettingsInGroup(groupSetting);
            }
        }
        return count;
    }

    /**
     * 1:1 с оригиналом CategoryComponent.countSettingsInGroup().
     */
    private static int countSettingsInGroup(GroupSetting group) {
        int count = 0;
        for (Setting<?> setting : group.children()) {
            count++;
            if (setting instanceof GroupSetting nested) {
                count += countSettingsInGroup(nested);
            }
        }
        return count;
    }

    // ═══════════════════════════════════════════════════════════════
    // Input handling
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // 1:1: проверка что клик внутри области контента
        if (!GuiMath.isHovered(mouseX, mouseY,
            x + SCISSOR_OFFSET_X, y + SCISSOR_OFFSET_Y,
            width - SCISSOR_OFFSET_X, height - SCISSOR_OFFSET_Y)) {
            return false;
        }

        for (ModuleCardComponent card : visibleCards) {
            if (card.isHover(mouseX, mouseY) && card.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        descriptionComponent.hide();
        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (ModuleCardComponent card : visibleCards) {
            // 1:1: mouseReleased вызывается для всех видимых карточек (не только hovered)
            card.mouseReleased(mouseX, mouseY, button);
        }
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        for (ModuleCardComponent card : visibleCards) {
            if (card.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        // 1:1: проверка что курсор в области контента
        if (!GuiMath.isHovered(mouseX, mouseY,
            x + SCISSOR_OFFSET_X, y + SCISSOR_OFFSET_Y,
            width - SCISSOR_OFFSET_X, height - SCISSOR_OFFSET_Y)) {
            return false;
        }

        // 1:1: сначала проверяем внутренний скролл компонентов (dropdown и т.п.)
        for (ModuleCardComponent card : visibleCards) {
            if (card.isHover(mouseX, mouseY) && card.mouseScrolled(mouseX, mouseY, amount)) {
                return true;
            }
        }

        // 1:1: скорость скролла = amount * 20.0
        scroll += amount * SCROLL_SPEED;
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        for (ModuleCardComponent card : visibleCards) {
            if (card.keyPressed(keyCode, scanCode, modifiers)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        for (ModuleCardComponent card : visibleCards) {
            if (card.keyReleased(keyCode, scanCode, modifiers)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        for (ModuleCardComponent card : visibleCards) {
            if (card.charTyped(chr, modifiers)) {
                return true;
            }
        }
        return false;
    }
}
