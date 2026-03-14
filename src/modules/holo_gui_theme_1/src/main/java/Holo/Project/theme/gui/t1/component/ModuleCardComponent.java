/**
 * Карточка модуля (Feature) с рендером настроек.
 *
 * <p>1:1 порт из оригинала {@code padej.holo.implement.menu.components.implement.module.ModuleComponent}
 * (756 строк). Содержит все визуальные/UX элементы оригинала:</p>
 * <ul>
 *   <li>Hover-масштабирование (1.0 + hoverOutput * 0.05)</li>
 *   <li>Animated outline (default → client color)</li>
 *   <li>Collapse/expand с arrow rotation animation</li>
 *   <li>CheckComponent для enable toggle</li>
 *   <li>Bind display + bind mode</li>
 *   <li>Scissor clipping для settings</li>
 *   <li>Visual coords interpolation (smooth movement)</li>
 *   <li>Settings rendered bottom-to-top</li>
 *   <li>Copy/Paste config (Ctrl+C/V) — JSON сериализация всех настроек</li>
 *   <li>Localized "Enable" text через GuiLocalization</li>
 *   <li>isHover с проверкой menu bounds</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.BindSetting;
import Holo.Project.api.feature.setting.ColorSetting;
import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.MultiSelectSetting;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.feature.setting.TextSetting;
import Holo.Project.api.feature.setting.ValueSetting;
import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.rendering.util.StringUtil;
import Holo.Project.theme.gui.t1.component.setting.AbstractSettingComponent;
import Holo.Project.theme.gui.t1.component.setting.SelectSettingComponent;
import Holo.Project.theme.gui.t1.component.setting.MultiSelectSettingComponent;
import Holo.Project.theme.gui.t1.component.setting.SettingComponentFactory;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.rendering.util.ScissorStack;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Карточка модуля (Feature).
 *
 * <p>Оригинальные размеры:</p>
 * <ul>
 *   <li>Header с enable: 46px (showEnable=true) или 28px (showEnable=false)</li>
 *   <li>Outline round: 5.0F</li>
 *   <li>Header round: 5.0F, 0.0F, 5.0F, 0.0F (верхние углы)</li>
 *   <li>Outline thickness: 2.2F, softness: 1.0F</li>
 *   <li>Arrow: 10x10 текстура, вращение -90° → +90° (180°)</li>
 * </ul>
 */
public final class ModuleCardComponent extends BaseComponent {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    /** Compact JSON serializer for copy/paste (1:1 с оригиналом GSON_COMPACT). */
    private static final Gson GSON_COMPACT = new Gson();

    /** Высота заголовка с enable чекбоксом (1:1: isShowEnable ? 46 : 28) */
    private static final int HEADER_WITH_ENABLE = 46;

    /** Высота заголовка без enable чекбокса */
    private static final int HEADER_NO_ENABLE = 28;

    /** Позиция имени модуля X без стрелки (1:1: x + 9.0F) */
    private static final float NAME_X_NO_ARROW = 9.0f;

    /** Позиция имени модуля X со стрелкой (1:1: x + 18.0F) */
    private static final float NAME_X_WITH_ARROW = 18.0f;

    /** Позиция имени модуля Y (1:1: y + 8.0F) */
    private static final float NAME_Y = 8.0f;

    /** Позиция текста enable Y (1:1: y + 29.0F) */
    private static final float ENABLE_TEXT_Y = 29.0f;

    /** CheckComponent offset X от правого края (1:1: x + width - 16) */
    private static final float CHECK_X_OFFSET = -16.0f;

    /** CheckComponent offset Y от верха карточки (1:1: y + 27) */
    private static final float CHECK_Y_OFFSET = 27.0f;

    /** Размер стрелки (1:1: 10x10) */
    private static final float ARROW_SIZE = 10.0f;

    /** Позиция стрелки (1:1: x + 4.0F, y + 4.0F) */
    private static final float ARROW_X_OFFSET = 4.0f;
    private static final float ARROW_Y_OFFSET = 4.0f;

    /** Цвет текста bind (1:1: ARGB(255, 135, 136, 148) = 0xFF878894) */
    private static final int BIND_TEXT_COLOR = 0xFF878894;

    /** Cooldown copy/paste в мс (1:1: 150L) */
    private static final long COPY_PASTE_COOLDOWN_MS = 150L;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    private final Feature feature;
    private final CheckComponent checkComponent = new CheckComponent();

    /** Ссылка на контроллер для menu bounds и drag state. */
    @Nullable
    private final CategoryController categoryController;
    @Nullable
    private final FeatureManagerService featureManagerService;

    /** true если collapsed (settings скрыты). Начинается collapsed если canCollapse(). */
    private boolean collapsed;

    /** Binding mode: пользователь нажимает клавишу для привязки. */
    private boolean binding = false;

    /** Cached hover state (1:1 с оригиналом isHovered). */
    private boolean isHovered = false;

    /** Кэш высоты раскрытых настроек. */
    private float cachedExpandedHeight = 0.0f;

    /** Последнее время копирования (1:1 с оригиналом lastCopyTime). */
    private long lastCopyTime = 0L;

    /** Последнее время вставки (1:1 с оригиналом lastPasteTime). */
    private long lastPasteTime = 0L;

    /** Реальные компоненты настроек, созданные через фабрику */
    private final List<AbstractSettingComponent> settingComponents = new ArrayList<>();

    // Анимации (1:1 с оригиналом)
    /** Hover animation: 200ms (1:1: DecelerateAnimation.setMs(200).setValue(1.0)) */
    private final Animation hoverAnimation = Animations.hover();

    /** Arrow rotation: 300ms decelerate (1:1: DecelerateAnimation.setMs(300).setValue(1.0)) */
    private final Animation arrowRotationAnimation = Animations.decelerate(300);

    /** Collapse animation: 250ms decelerate (1:1: DecelerateAnimation.setMs(250).setValue(1.0)) */
    private final Animation collapseAnimation = Animations.decelerate(250);

    /** Outline color animation: 300ms decelerate (1:1: DecelerateAnimation.setMs(300).setValue(1.0)) */
    private final Animation outlineColorAnimation = Animations.decelerate(300);

    // Visual coords interpolation (1:1 с оригиналом)
    private float visualX = -1.0f;
    private float visualY = -1.0f;
    private float prevX = -1.0f;
    private float prevY = -1.0f;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    public ModuleCardComponent(
        @NotNull Feature feature,
        @Nullable CategoryController categoryController,
        @Nullable FeatureManagerService featureManagerService
    ) {
        this.feature = feature;
        this.categoryController = categoryController;
        this.featureManagerService = featureManagerService;

        // Создаём компоненты настроек через фабрику
        for (Setting<?> setting : feature.settings().all()) {
            AbstractSettingComponent component = SettingComponentFactory.create(setting);
            if (component != null) {
                settingComponents.add(component);
            }
        }

        // Начальное состояние: collapsed если есть что сворачивать
        this.collapsed = canCollapse();
        collapseAnimation.setDirection(collapsed ? Direction.BACKWARDS : Direction.FORWARDS);
    }

    // ═══════════════════════════════════════════════════════════════
    // Public API
    // ═══════════════════════════════════════════════════════════════

    public Feature feature() {
        return feature;
    }

    public boolean isExpanded() {
        return !collapsed;
    }

    public boolean isBinding() {
        return binding;
    }

    /**
     * Высота карточки (с учётом collapse animation).
     * 1:1 с оригиналом getComponentHeight().
     */
    public int cardHeight() {
        int baseHeight = feature.showEnable() ? HEADER_WITH_ENABLE : HEADER_NO_ENABLE;
        if (settingComponents.isEmpty()) {
            return baseHeight;
        }
        float animProgress = collapseAnimation.getOutputFloat();
        return Math.round(baseHeight + cachedExpandedHeight * animProgress);
    }

    /**
     * Принудительно синхронизирует визуальные координаты с фактическими.
     * 1:1 с оригиналом forceVisualSync(). Вызывается при смене категории
     * чтобы карточки не «скользили» с предыдущих позиций.
     */
    public void forceVisualSync() {
        this.visualX = this.prevX = this.x;
        this.visualY = this.prevY = this.y;
    }

    /**
     * Обновление layout — кэширование высоты.
     * Вызывается каждый tick.
     */
    public void updateLayout() {
        for (AbstractSettingComponent component : settingComponents) {
            component.updateVisibilityAnimation();
        }
        cachedExpandedHeight = calcExpandedSettingsHeight();
    }

    /**
     * Возвращает компоненты настроек.
     */
    public List<AbstractSettingComponent> getComponents() {
        return settingComponents;
    }

    // ═══════════════════════════════════════════════════════════════
    // Render (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // ─── Visual coords interpolation (1:1) ───
        interpolateVisualCoords();
        float offsetX = visualX - x;
        float offsetY = visualY - y;

        // ─── Hover + enabled animations ───
        this.isHovered = isHover(mouseX, mouseY);
        hoverAnimation.setDirection(isHovered ? Direction.FORWARDS : Direction.BACKWARDS);

        boolean isEnabled = feature.settings().enabled() instanceof BooleanSetting bs && bs.isEnabled();
        outlineColorAnimation.setDirection(isEnabled ? Direction.FORWARDS : Direction.BACKWARDS);

        // ─── Hover scale (1:1: 1.0 + (output - 1.0) * 0.05) ───
        float hoverOutput = hoverAnimation.getOutputFloat();
        float scale = 1.0f + (hoverOutput - 1.0f) * 0.05f;

        // Обновляем высоту
        this.height = cardHeight();

        context.getMatrices().push();
        context.getMatrices().translate(offsetX, offsetY, 0.0f);

        // Scale вокруг центра карточки
        float cx = x + width / 2.0f;
        float cy = y + height / 2.0f;
        context.getMatrices().translate(cx, cy, 0.0f);
        context.getMatrices().scale(scale, scale, 1.0f);
        context.getMatrices().translate(-cx, -cy, 0.0f);

        // ─── Header background (1:1: guiRectColor2, rounded top corners) ───
        ShapeRenderer.drawRoundedRect(
            context.getMatrices(),
            x, y, width, 18.0f,
            5.0f, 0.0f, 5.0f, 0.0f,
            GuiColors.GUI_RECT_COLOR_2
        );

        // ─── Full outline (1:1: round 5.0, thickness 2.2, softness 1.0) ───
        int defaultOutline = GuiColors.withAlpha(GuiColors.OUTLINE_COLOR, 0.56f);
        int activeOutline = GuiColors.CLIENT_COLOR;
        float outlineProgress = outlineColorAnimation.getOutputFloat();
        int outlineColor = GuiColors.lerp(defaultOutline, activeOutline, outlineProgress);

        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, width, height,
            5.0f,    // round
            2.2f,    // thickness
            1.0f,    // softness
            GuiColors.withAlpha(GuiColors.RECT_DARKER_COLOR, 0.0f), // transparent fill
            outlineColor
        );

        // ─── Collapse arrow (1:1: 10x10, rotation -90→+90) ───
        if (canCollapse()) {
            arrowRotationAnimation.setDirection(collapsed ? Direction.FORWARDS : Direction.BACKWARDS);
            renderArrow(context, x + ARROW_X_OFFSET, y + ARROW_Y_OFFSET);
        }

        // ─── Module name (1:1: INTER_BOLD 14, offset depends on arrow) ───
        // displayName() уже локализовано (1:1 с оригиналом getLocalizedName())
        float nameOffX = canCollapse() ? NAME_X_WITH_ARROW : NAME_X_NO_ARROW;
        Fonts.getSize(14, Fonts.Type.INTER_BOLD)
            .drawString(context.getMatrices(), feature.displayName(),
                x + nameOffX, y + NAME_Y, GuiColors.TEXT_COLOR);

        // ─── Enable checkbox + text (1:1: localized "module.setting.enable") ───
        if (feature.showEnable()) {
            String enableText = GuiLocalization.get("module.setting.enable");
            Fonts.getSize(14, Fonts.Type.INTER_BOLD)
                .drawString(context.getMatrices(), enableText,
                    x + 9.0f, y + ENABLE_TEXT_Y, GuiColors.TEXT_COLOR);

            checkComponent.position(x + width + CHECK_X_OFFSET, y + CHECK_Y_OFFSET);
            checkComponent.size(8.0f, 8.0f);
            checkComponent.setRunnable(this::toggleFeatureThroughManager);
            checkComponent.setState(isEnabled);
            checkComponent.render(context, mouseX, mouseY, delta);
        }

        // ─── Bind display (1:1: only if showEnable && canBind) ───
        if (feature.showEnable() && feature.canBind()) {
            renderBind(context);
        }

        // ─── Settings (1:1: collapse animation + scissor + bottom-to-top render) ───
        renderSettings(context, mouseX, mouseY, delta, offsetY);

        context.getMatrices().pop();
    }

    // ═══════════════════════════════════════════════════════════════
    // Input (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // ─── Collapse arrow click (1:1: button==0, arrow area) ───
        if (canCollapse() && button == 0
            && GuiMath.isHovered(mouseX, mouseY,
                x + ARROW_X_OFFSET, y + ARROW_Y_OFFSET,
                ARROW_SIZE, ARROW_SIZE)) {
            collapsed = !collapsed;
            collapseAnimation.setDirection(collapsed ? Direction.BACKWARDS : Direction.FORWARDS);
            GuiSounds.playToggle(!collapsed);
            return true;
        }

        // ─── CheckComponent click ───
        if (checkComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        // ─── Bind click (1:1: showEnable && canBind) ───
        if (feature.showEnable() && feature.canBind()) {
            if (handleBindClick(mouseX, mouseY, button)) {
                return true;
            }
        }

        // ─── Settings click (1:1: only if animationProgress > 0.5) ───
        if (collapseAnimation.getOutputFloat() > 0.5f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (!component.shouldSkipRender()
                    && component.isHover(mouseX, mouseY)
                    && component.mouseClicked(mouseX, mouseY, button)) {
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (collapseAnimation.getOutputFloat() > 0.5f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (component.mouseReleased(mouseX, mouseY, button)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button,
                                double deltaX, double deltaY) {
        if (collapseAnimation.getOutputFloat() > 0.5f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (component.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (collapseAnimation.getOutputFloat() > 0.5f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (component.mouseScrolled(mouseX, mouseY, amount)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // ─── Bind key (1:1: Delete = unbind) ───
        if (binding && feature.canBind()) {
            int key = keyCode == 261 ? -1 : keyCode; // 261 = GLFW_KEY_DELETE
            if (key == -1) {
                GuiSounds.turnOff(1.0f, 1.3f);
            } else {
                GuiSounds.turnOn(1.0f, 1.3f);
            }
            feature.setKey(key);
            binding = false;
            return true;
        }

        // ─── Copy config: Ctrl+C (1:1 с оригиналом) ───
        if (keyCode == GLFW.GLFW_KEY_C && (modifiers & GLFW.GLFW_MOD_CONTROL) != 0 && isHovered) {
            copyModuleConfig();
            return true;
        }

        // ─── Paste config: Ctrl+V (1:1 с оригиналом) ───
        if (keyCode == GLFW.GLFW_KEY_V && (modifiers & GLFW.GLFW_MOD_CONTROL) != 0) {
            pasteModuleConfig();
        }

        // ─── Settings keyPressed ───
        if (collapseAnimation.getOutputFloat() > 0.5f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (component.keyPressed(keyCode, scanCode, modifiers)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (collapseAnimation.getOutputFloat() > 0.5f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (component.keyReleased(keyCode, scanCode, modifiers)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (collapseAnimation.getOutputFloat() > 0.5f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (component.charTyped(chr, modifiers)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void tick() {
        for (AbstractSettingComponent component : settingComponents) {
            component.tick();
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // isHover (1:1 с оригиналом: menu bounds + visibleTop/visibleBottom)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Проверяет, наведена ли мышь на карточку с учётом границ меню.
     *
     * <p>1:1 с оригиналом {@code ModuleComponent.isHover()}: мышь должна быть
     * внутри {@code menuLeft/menuRight/menuTop/menuBottom}, затем проверяется
     * видимая область карточки ({@code visibleTop/visibleBottom}), а также
     * hover на дочерних компонентах настроек.</p>
     */
    public boolean isHover(double mouseX, double mouseY) {
        // Получаем menu bounds (1:1: MenuScreen.INSTANCE.x/y/width/height)
        float menuLeft = categoryController != null ? categoryController.menuX() : x;
        float menuTop = categoryController != null ? categoryController.menuY() : y;
        float mw = categoryController != null ? categoryController.menuWidth() : width;
        float mh = categoryController != null ? categoryController.menuHeight() : height;
        float menuRight = menuLeft + mw;
        float menuBottom = menuTop + mh;

        // 1:1: мышь должна быть внутри границ меню
        if (mouseX < menuLeft || mouseX > menuRight || mouseY < menuTop || mouseY > menuBottom) {
            return false;
        }

        // 1:1: проверяем hover на дочерних компонентах настроек (если раскрыты)
        if (collapseAnimation.getOutputFloat() > 0.01f) {
            for (AbstractSettingComponent component : settingComponents) {
                if (component.isHover(mouseX, mouseY)
                    && component.getY() >= menuTop
                    && component.getY() <= menuBottom) {
                    return true;
                }
            }
        }

        // 1:1: проверяем hover на самой карточке
        boolean isModuleHovered = GuiMath.isHovered(mouseX, mouseY, x, y, width, this.height);
        if (!isModuleHovered) {
            return false;
        }

        // 1:1: дополнительная проверка visibleTop/visibleBottom
        float visibleTop = Math.max(y, menuTop);
        float visibleBottom = Math.min(y + this.height, menuBottom);
        return mouseY >= visibleTop && mouseY <= visibleBottom;
    }

    // ═══════════════════════════════════════════════════════════════
    // Private helpers
    // ═══════════════════════════════════════════════════════════════

    /** 1:1 с оригиналом: canCollapse = showEnable && has settings. */
    private boolean canCollapse() {
        return feature.showEnable() && !settingComponents.isEmpty();
    }

    /** Подсчёт высоты видимых настроек. */
    private float calcExpandedSettingsHeight() {
        float h = 0.0f;
        for (AbstractSettingComponent c : settingComponents) {
            if (!c.shouldSkipRender()) {
                h += (float) (c.getExpandedHeight() * c.getVisibilityProgress());
            }
        }
        return h;
    }

    /** Полная высота карточки в раскрытом состоянии. */
    private float expandedHeightFloat() {
        int base = feature.showEnable() ? HEADER_WITH_ENABLE : HEADER_NO_ENABLE;
        return cachedExpandedHeight + base;
    }

    /**
     * Интерполяция визуальных координат для плавного движения (1:1).
     *
     * <p>При перетаскивании меню ({@code categoryController.isMenuDragging()})
     * координаты обновляются мгновенно (1:1 с оригиналом).</p>
     */
    private void interpolateVisualCoords() {
        if (prevX < 0 || prevY < 0) {
            // Первый рендер — мгновенная инициализация
            visualX = prevX = x;
            visualY = prevY = y;
        } else if (categoryController != null && categoryController.isMenuDragging()) {
            // 1:1: Menu drag → instant coord sync
            visualX = x;
            visualY = y;
        } else {
            prevX = x;
            prevY = y;
            visualX = (float) GuiMath.smoothLerp(visualX, x, 0.35);
            visualY = (float) GuiMath.smoothLerp(visualY, y, 0.35);
        }
    }

    /**
     * Рисует bind индикатор (1:1 с оригиналом drawBind).
     */
    private void renderBind(DrawContext context) {
        String bindName = StringUtil.getBindName(feature.getKey());
        String display = binding ? "(" + bindName + ") ..." : bindName;
        float sw = Fonts.getSize(12, Fonts.Type.INTER_BOLD).getStringWidth(display);

        // Фон кнопки bind (1:1: round 2.0, thickness 2.0, softness 1.0)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x + width - sw - 15.0f, y + 4.5f,
            sw + 6.0f, 9.0f,
            2.0f, 2.0f, 1.0f,
            GuiColors.GUI_RECT_COLOR,
            GuiColors.OUTLINE_COLOR
        );

        Fonts.getSize(12, Fonts.Type.INTER_BOLD)
            .drawString(context.getMatrices(), display,
                x + width - 12.0f - sw, y + 8.0f, BIND_TEXT_COLOR);
    }

    /** Обработка клика по bind кнопке. */
    private boolean handleBindClick(double mouseX, double mouseY, int button) {
        String bindName = StringUtil.getBindName(feature.getKey());
        float sw = Fonts.getSize(12, Fonts.Type.INTER_BOLD).getStringWidth(bindName);

        if (GuiMath.isHovered(mouseX, mouseY,
                x + width - 15.0f - sw, y + 8.0f,
                sw + 6.0f, 9.0f) && button == 0) {
            GuiSounds.click(binding ? 0.8f : 1.8f);
            binding = !binding;
            return true;
        }

        if (binding && button >= 0) {
            GuiSounds.turnOn(1.0f, 1.3f);
            feature.setKey(button);
            binding = false;
            return true;
        }
        return false;
    }

    /**
     * Рисует стрелку collapse/expand (1:1 с оригиналом).
     * Текстура 10x10, вращение -90°→+90° (180°).
     */
    private void renderArrow(DrawContext context, float ax, float ay) {
        float progress = arrowRotationAnimation.getOutputFloat();
        float angle = -90.0f + progress * 180.0f;
        float acx = ax + ARROW_SIZE / 2.0f;
        float acy = ay + ARROW_SIZE / 2.0f;

        context.getMatrices().push();
        context.getMatrices().translate(acx, acy, 0.0f);
        context.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(angle));
        context.getMatrices().translate(-acx, -acy, 0.0f);

        // 1:1 оригинал: image().color(descriptionColor) — стрелка в цвете DESCRIPTION_COLOR
        GuiTextures.drawTintedTexture(
            context,
            GuiTextures.ARROW,
            (int) ax, (int) ay,
            (int) ARROW_SIZE, (int) ARROW_SIZE,
            GuiColors.DESCRIPTION_COLOR
        );

        context.getMatrices().pop();
    }

    /**
     * Рендерит раскрытые настройки с scissor clipping и bottom-to-top порядком (1:1).
     */
    private void renderSettings(DrawContext context, int mouseX, int mouseY,
                                float delta, float parentOffsetY) {
        if (settingComponents.isEmpty()) {
            return;
        }
        float animProgress = collapseAnimation.getOutputFloat();
        if (animProgress <= 0.01f) {
            return;
        }

        float expandedH = cachedExpandedHeight;
        float hiddenH = expandedH * (1.0f - animProgress);

        // Scissor (1:1: clip to settings area)
        float scissorY = feature.showEnable() ? y + 32.0f : y + 14.0f;
        float scissorH = height - (scissorY - y);
        boolean applyScissor = scissorH > 0;
        if (applyScissor) {
            ScissorStack.push(
                context,
                x, scissorY + parentOffsetY,
                width, scissorH
            );
        }

        context.getMatrices().push();
        context.getMatrices().translate(0.0f, -hiddenH, 0.0f);

        // Render settings bottom-to-top (1:1)
        float baseOffset = feature.showEnable() ? 42.0f : 24.0f;
        float settingOffset = y + baseOffset;
        int base = feature.showEnable() ? HEADER_WITH_ENABLE : HEADER_NO_ENABLE;

        for (int i = settingComponents.size() - 1; i >= 0; i--) {
            AbstractSettingComponent comp = settingComponents.get(i);
            if (comp.shouldSkipRender()) {
                continue;
            }
            double vp = comp.getVisibilityProgress();
            float animH = (float) (comp.getExpandedHeight() * vp);

            comp.position(x, settingOffset + (expandedHeightFloat() - base - animH));
            comp.size(width, comp.getExpandedHeight());
            comp.render(context, mouseX, mouseY, delta);
            settingOffset -= animH;
        }

        context.getMatrices().pop();

        if (applyScissor) {
            ScissorStack.pop(context);
        }

        // Deferred rendering: dropdown'ы Select/MultiSelect рендерятся ПОСЛЕ ScissorStack.pop(),
        // чтобы они не обрезались скиссором настроек модуля. Без этого выпадающий список
        // виден только в пределах высоты карточки (дёргается/обрезается).
        for (AbstractSettingComponent comp : settingComponents) {
            if (comp instanceof SelectSettingComponent sel) {
                sel.renderDropdownDeferred(context, mouseX, mouseY);
            } else if (comp instanceof MultiSelectSettingComponent multi) {
                multi.renderDropdownDeferred(context, mouseX, mouseY);
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Copy/Paste config (1:1 с оригиналом copyModuleConfig/pasteModuleConfig)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Копирует конфигурацию модуля в буфер обмена как JSON.
     *
     * <p>1:1 с оригиналом {@code ModuleComponent.copyModuleConfig()}:
     * cooldown 150ms, JSON содержит moduleId + moduleName + config
     * со всеми типами настроек. Звук: click(1.5f).</p>
     */
    private void copyModuleConfig() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastCopyTime < COPY_PASTE_COOLDOWN_MS) {
            return;
        }
        lastCopyTime = currentTime;

        try {
            JsonObject root = new JsonObject();
            JsonObject config = new JsonObject();

            root.addProperty("moduleId", feature.id());
            root.addProperty("moduleName", feature.displayName());

            // enabled + bind
            boolean isEnabled = feature.settings().enabled() instanceof BooleanSetting bs && bs.isEnabled();
            config.addProperty("enabled", isEnabled);
            config.addProperty("bind", feature.getKey());

            // Все настройки (1:1: итерация по module.settings())
            for (Setting<?> setting : feature.settings().all()) {
                saveSetting(setting, config);
            }

            root.add("config", config);
            String json = GSON_COMPACT.toJson(root);

            MinecraftClient client = MinecraftClient.getInstance();
            long windowHandle = client.getWindow().getHandle();
            GLFW.glfwSetClipboardString(windowHandle, json);

            GuiSounds.click(1.5f);
        } catch (Exception e) {
            // 1:1: catch-all — оригинал глушит полностью, мы логируем
            HoloLogger.error("Failed to copy config for '" + feature.id() + "'.", e);
        }
    }

    /**
     * Вставляет конфигурацию модуля из буфера обмена.
     *
     * <p>1:1 с оригиналом {@code ModuleComponent.pasteModuleConfig()}:
     * cooldown 150ms, проверяет moduleId, применяет enabled/bind +
     * все настройки. Звук: click(2.0f).</p>
     */
    private void pasteModuleConfig() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastPasteTime < COPY_PASTE_COOLDOWN_MS) {
            return;
        }
        lastPasteTime = currentTime;

        try {
            MinecraftClient client = MinecraftClient.getInstance();
            long windowHandle = client.getWindow().getHandle();
            String json = GLFW.glfwGetClipboardString(windowHandle);

            if (json == null || json.isBlank()) {
                return;
            }

            json = json.trim();
            JsonObject root = GSON_COMPACT.fromJson(json, JsonObject.class);
            if (root == null || !root.has("moduleId") || !root.has("config")) {
                return;
            }

            // 1:1: только для того же модуля
            String clipboardId = root.get("moduleId").getAsString();
            if (!clipboardId.equals(feature.id())) {
                return;
            }

            JsonObject config = root.getAsJsonObject("config");

            Boolean targetEnabled = config.has("enabled")
                ? config.get("enabled").getAsBoolean()
                : null;

            // Apply bind
            if (config.has("bind")) {
                feature.setKey(config.get("bind").getAsInt());
            }

            // Apply settings
            for (Setting<?> setting : feature.settings().all()) {
                try {
                    if ("enabled".equals(setting.id())) {
                        continue;
                    }
                    loadSetting(setting, config);
                } catch (Exception e) {
                    // 1:1: per-setting error isolation — оригинал глушит, мы логируем
                    HoloLogger.error("Failed to load setting '" + setting.id() + "' for feature '" + feature.id() + "'.", e);
                }
            }

            if (targetEnabled != null) {
                applyFeatureEnabledState(targetEnabled);
            }

            GuiSounds.click(2.0f);
        } catch (Exception e) {
            // 1:1: catch-all — оригинал глушит полностью, мы логируем
            HoloLogger.error("Failed to paste config for '" + feature.id() + "'.", e);
        }
    }

    /**
     * Сохраняет настройку в JSON объект (1:1 с оригиналом saveSetting).
     * Рекурсивно обрабатывает GroupSetting.
     */
    @SuppressWarnings("unchecked")
    private void saveSetting(Setting<?> setting, JsonObject target) {
        String key = setting.id();

        switch (setting) {
            case BooleanSetting bs -> target.addProperty(key, bs.isEnabled());
            case ValueSetting<?> vs -> target.addProperty(key, vs.value().doubleValue());
            case TextSetting ts -> {
                // 1:1: encode spaces and slashes
                String text = ts.value();
                text = text.replace(" ", "%%").replace("/", "++");
                target.addProperty(key, text);
            }
            case BindSetting bnd -> target.addProperty(key, bnd.value());
            case ColorSetting cs -> target.addProperty(key, cs.value());
            case SelectSetting<?> ss -> target.addProperty(key, String.valueOf(ss.value()));
            case MultiSelectSetting<?> ms -> {
                Set<?> selected = ms.value();
                String joined = selected.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
                target.addProperty(key, joined);
            }
            case MultiColorSetting mc -> {
                JsonObject colorObj = new JsonObject();
                colorObj.addProperty("selectedColorIndex", mc.selectedColorIndex());
                JsonArray colorsArr = new JsonArray();
                for (int i = 0; i < mc.colorCount(); i++) {
                    colorsArr.add(mc.getColor(i));
                }
                colorObj.add("colors", colorsArr);
                target.add(key, colorObj);
            }
            case GroupSetting gs -> {
                JsonObject groupObj = new JsonObject();
                groupObj.addProperty("state", gs.isEnabled());
                for (Setting<?> sub : gs.children()) {
                    saveSetting(sub, groupObj);
                }
                target.add(key, groupObj);
            }
            default -> { /* unknown setting type — skip */ }
        }
    }

    /**
     * Загружает настройку из JSON объекта (1:1 с оригиналом loadSetting).
     * Рекурсивно обрабатывает GroupSetting.
     */
    @SuppressWarnings("unchecked")
    private void loadSetting(Setting<?> setting, JsonObject source) {
        String key = setting.id();
        if (!source.has(key)) {
            return;
        }
        JsonElement element = source.get(key);

        switch (setting) {
            case BooleanSetting bs -> bs.setValue(element.getAsBoolean());
            case ValueSetting<?> vs -> {
                // Безопасный каст через Number → конкретный тип
                Number num = vs.value();
                if (num instanceof Float) {
                    ((ValueSetting<Float>) vs).setValue(element.getAsFloat());
                } else if (num instanceof Double) {
                    ((ValueSetting<Double>) vs).setValue(element.getAsDouble());
                } else if (num instanceof Integer) {
                    ((ValueSetting<Integer>) vs).setValue(element.getAsInt());
                } else if (num instanceof Long) {
                    ((ValueSetting<Long>) vs).setValue(element.getAsLong());
                }
            }
            case TextSetting ts -> {
                String text = element.getAsString();
                text = text.replace("%%", " ").replace("++", "/");
                ts.setValue(text);
            }
            case BindSetting bnd -> bnd.setValue(element.getAsInt());
            case ColorSetting cs -> cs.setValue(element.getAsInt());
            case SelectSetting<?> ss -> {
                // SelectSetting: значение как строка → нужно найти enum-вариант
                String strVal = element.getAsString();
                List<?> options = ss.options();
                for (Object opt : options) {
                    if (String.valueOf(opt).equals(strVal)) {
                        ((SelectSetting<Object>) ss).setValue(opt);
                        break;
                    }
                }
            }
            case MultiSelectSetting<?> ms -> {
                String raw = element.getAsString();
                List<String> names = new ArrayList<>(Arrays.asList(raw.split(",")));
                // 1:1: фильтруем невалидные значения, применяем через raw type
                // (MultiSelectSetting<T extends Enum<T>> — нельзя cast к Object)
                @SuppressWarnings("rawtypes")
                MultiSelectSetting rawMs = ms;
                List<?> allOptions = ms.options();
                for (Object opt : allOptions) {
                    String optName = String.valueOf(opt);
                    @SuppressWarnings("rawtypes")
                    Enum enumOpt = (Enum) opt;
                    if (names.contains(optName)) {
                        //noinspection unchecked
                        rawMs.select(enumOpt);
                    } else {
                        //noinspection unchecked
                        rawMs.deselect(enumOpt);
                    }
                }
            }
            case MultiColorSetting mc -> {
                if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
                    // Legacy format: single color int
                    mc.setColor(0, element.getAsInt());
                    return;
                }
                JsonObject colorObj = element.getAsJsonObject();
                if (colorObj.has("selectedColorIndex")) {
                    mc.setSelectedColorIndex(colorObj.get("selectedColorIndex").getAsInt());
                }
                if (colorObj.has("colors")) {
                    JsonArray arr = colorObj.getAsJsonArray("colors");
                    for (int i = 0; i < Math.min(arr.size(), mc.colorCount()); i++) {
                        mc.setColor(i, arr.get(i).getAsInt());
                    }
                }
            }
            case GroupSetting gs -> {
                JsonObject groupObj = element.getAsJsonObject();
                if (groupObj.has("state")) {
                    gs.setValue(groupObj.get("state").getAsBoolean());
                }
                for (Setting<?> sub : gs.children()) {
                    loadSetting(sub, groupObj);
                }
            }
            default -> { /* unknown setting type — skip */ }
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // equals / hashCode (1:1 с оригиналом: по module/feature)
    // ═══════════════════════════════════════════════════════════════

    private void toggleFeatureThroughManager() {
        boolean enabled = feature.settings().enabled().isEnabled();
        applyFeatureEnabledState(!enabled);
    }

    private void applyFeatureEnabledState(boolean targetEnabled) {
        boolean currentEnabled = feature.settings().enabled().isEnabled();
        if (currentEnabled == targetEnabled) {
            return;
        }
        if (featureManagerService == null) {
            HoloLogger.error("FeatureManagerService not registered. GUI cannot change feature '{}'.", feature.id());
            return;
        }

        boolean changed = targetEnabled
            ? featureManagerService.enable(feature.id())
            : featureManagerService.disable(feature.id());
        if (!changed) {
            HoloLogger.error("FeatureManagerService failed to apply enabled state for '{}'.", feature.id());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ModuleCardComponent that = (ModuleCardComponent) o;
        return feature.equals(that.feature);
    }

    @Override
    public int hashCode() {
        return Objects.hash(feature);
    }
}
