/**
 * Окно выбора цвета.
 * Портирован 1:1 из padej.holo.implement.menu.components.implement.window.implement.settings.color.ColorWindow
 *
 * <p>Содержит компоненты:</p>
 * <ul>
 *   <li>HueComponent - поле насыщенности/яркости (138x50)</li>
 *   <li>SaturationComponent - слайдер оттенка (138x4)</li>
 *   <li>AlphaComponent - слайдер прозрачности (138x4)</li>
 *   <li>ColorEditorComponent - hex input + alpha %</li>
 *   <li>ColorPresetComponent - список пресетов</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.window;

import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.window.component.*;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Окно выбора цвета (Color Picker).
 */
public final class ColorWindow extends AbstractWindow {

    // ═══════════════════════════════════════════════════════════════
    // Константы (1:1 с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    /** Стандартная ширина окна */
    public static final int DEFAULT_WIDTH = 150;

    /** Стандартная высота окна (динамическая, но нужна константа для совместимости) */
    public static final int DEFAULT_HEIGHT = 165;

    /** Высота заголовка для drag */
    private static final float HEADER_HEIGHT = 17.0f;

    /** Round окна */
    private static final float WINDOW_ROUND = 6.0f;

    /** Thickness outline */
    private static final float WINDOW_THICKNESS = 2.0f;

    /** Softness outline */
    private static final float WINDOW_SOFTNESS = 1.0f;

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    /** Список всех компонентов */
    private final List<AbstractComponent> components = new ArrayList<>();

    /** Компоненты */
    private final HueComponent hueComponent;
    private final SaturationComponent saturationComponent;
    private final AlphaComponent alphaComponent;
    private final ColorEditorComponent colorEditorComponent;
    private final ColorPresetComponent colorPresetComponent;

    /** Получатель текущего цвета */
    private final Supplier<Integer> colorGetter;

    /** Установщик цвета */
    private final Consumer<Integer> colorSetter;

    /** Получатель пресетов */
    private final Supplier<int[]> presetsGetter;

    // HSB компоненты (внутреннее состояние)
    private float hue = 0.0f;
    private float saturation = 1.0f;
    private float brightness = 1.0f;
    private float alpha = 1.0f;

    // ═══════════════════════════════════════════════════════════════
    // Конструктор
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт окно выбора цвета.
     *
     * @param colorGetter   получатель текущего цвета (ARGB)
     * @param colorSetter   установщик цвета (ARGB)
     * @param presetsGetter получатель списка пресетов (может быть null)
     */
    public ColorWindow(
            @NotNull Supplier<Integer> colorGetter,
            @NotNull Consumer<Integer> colorSetter,
            Supplier<int[]> presetsGetter
    ) {
        this.colorGetter = colorGetter;
        this.colorSetter = colorSetter;
        this.presetsGetter = presetsGetter;

        this.width = DEFAULT_WIDTH;

        // Разбираем начальный цвет на HSB
        parseColorToHSB(colorGetter.get());

        // Создаём компоненты
        this.hueComponent = new HueComponent(
            () -> hue,
            () -> saturation,
            () -> brightness,
            this::setSaturation,
            this::setBrightness
        );

        this.saturationComponent = new SaturationComponent(
            () -> hue,
            this::setHue
        );

        this.alphaComponent = new AlphaComponent(
            () -> alpha,
            this::setAlpha,
            this::getCurrentColor
        );

        this.colorEditorComponent = new ColorEditorComponent(
            this::getCurrentColor,
            this::setColor,
            () -> alpha,
            this::setAlpha
        );

        this.colorPresetComponent = new ColorPresetComponent(
            presetsGetter != null ? presetsGetter : () -> new int[0],
            this::setColor
        );

        // Добавляем компоненты в список
        components.addAll(Arrays.asList(
            hueComponent,
            saturationComponent,
            alphaComponent,
            colorEditorComponent,
            colorPresetComponent
        ));
    }

    /**
     * Создаёт окно выбора цвета без пресетов.
     */
    public ColorWindow(
            @NotNull Supplier<Integer> colorGetter,
            @NotNull Consumer<Integer> colorSetter
    ) {
        this(colorGetter, colorSetter, null);
    }

    // ═══════════════════════════════════════════════════════════════
    // Render
    // ═══════════════════════════════════════════════════════════════

    @Override
    protected void drawWindow(DrawContext context, int mouseX, int mouseY, float delta) {
        // Фон окна с outline (1:1 с оригиналом)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, width, height,
            WINDOW_ROUND,
            WINDOW_THICKNESS,
            WINDOW_SOFTNESS,
            GuiColors.MAIN_GUI_COLOR,
            GuiColors.OUTLINE_COLOR
        );

        // Позиционируем компоненты
        alphaComponent.position(x, y);
        hueComponent.position(x, y);
        saturationComponent.position(x, y);
        colorEditorComponent.position(x, y);

        // ColorPresetComponent определяет высоту окна
        colorPresetComponent.position(x, y);
        float calculatedHeight = colorPresetComponent.getWindowHeight() - 20.0f;
        this.height = calculatedHeight;

        // Рендерим все компоненты
        for (AbstractComponent component : components) {
            component.render(context, mouseX, mouseY, delta);
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Input (делегируем компонентам)
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Проверяем draggable header (1:1 с оригиналом)
        draggable(GuiMath.isHovered(mouseX, mouseY, x, y, width, HEADER_HEIGHT));

        // Делегируем компонентам
        for (AbstractComponent component : components) {
            component.mouseClicked(mouseX, mouseY, button);
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        for (AbstractComponent component : components) {
            component.mouseScrolled(mouseX, mouseY, amount);
        }

        return super.mouseScrolled(mouseX, mouseY, amount);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        for (AbstractComponent component : components) {
            component.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
        }

        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        for (AbstractComponent component : components) {
            component.mouseReleased(mouseX, mouseY, button);
        }

        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        for (AbstractComponent component : components) {
            component.charTyped(chr, modifiers);
        }

        return super.charTyped(chr, modifiers);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        for (AbstractComponent component : components) {
            component.keyPressed(keyCode, scanCode, modifiers);
        }

        return super.keyPressed(keyCode, scanCode, modifiers);
    }
    // ═══════════════════════════════════════════════════════════════
    // Color manipulation (внутренние методы)
    // ═══════════════════════════════════════════════════════════════

    private void setHue(float value) {
        this.hue = value;
        applyColor();
    }

    private void setSaturation(float value) {
        this.saturation = value;
        applyColor();
    }

    private void setBrightness(float value) {
        this.brightness = value;
        applyColor();
    }

    private void setAlpha(float value) {
        this.alpha = value;
        applyColor();
    }

    private void setColor(int argb) {
        parseColorToHSB(argb);
        colorSetter.accept(argb);
    }

    private void parseColorToHSB(int argb) {
        int a = (argb >> 24) & 0xFF;
        int r = (argb >> 16) & 0xFF;
        int g = (argb >> 8) & 0xFF;
        int b = argb & 0xFF;

        float[] hsb = Color.RGBtoHSB(r, g, b, null);
        hue = hsb[0];
        saturation = hsb[1];
        brightness = hsb[2];
        alpha = a / 255.0f;
    }

    private int getCurrentColor() {
        int rgb = Color.HSBtoRGB(hue, saturation, brightness);
        int a = (int) (alpha * 255);
        return (a << 24) | (rgb & 0x00FFFFFF);
    }

    private void applyColor() {
        colorSetter.accept(getCurrentColor());
    }

    // ═══════════════════════════════════════════════════════════════
    // Getters (для компатибильности с оригиналом)
    // ═══════════════════════════════════════════════════════════════

    public List<AbstractComponent> getComponents() {
        return components;
    }

    public HueComponent getHueComponent() {
        return hueComponent;
    }

    public SaturationComponent getSaturationComponent() {
        return saturationComponent;
    }

    public AlphaComponent getAlphaComponent() {
        return alphaComponent;
    }

    public ColorEditorComponent getColorEditorComponent() {
        return colorEditorComponent;
    }

    public ColorPresetComponent getColorPresetComponent() {
        return colorPresetComponent;
    }
}
