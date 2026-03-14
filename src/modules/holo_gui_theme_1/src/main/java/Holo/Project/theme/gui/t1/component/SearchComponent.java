/**
 * Поисковый компонент — полный 1:1 порт оригинала.
 *
 * <p>Функционал:
 * <ul>
 *   <li>Анимированное раскрытие 17→78px при фокусе</li>
 *   <li>Hover-масштабирование (1.0→1.15)</li>
 *   <li>Плавная select-анимация (цвет outline)</li>
 *   <li>Автодополнение (overlay серым курсивом) по модулям и настройкам</li>
 *   <li>Tab-completion</li>
 *   <li>Мигающий курсор с навигацией ← →</li>
 *   <li>Scissor-обрезка текста</li>
 *   <li>xOffset для длинного текста</li>
 *   <li>Enter для выхода из режима набора</li>
 *   <li>Лимит ширины текста (59px)</li>
 *   <li>Клик → позиционирование курсора по X</li>
 *   <li>Deep search по настройкам (рекурсивно по GroupSetting)</li>
 *   <li>'/' и '.' блокируются только при пустом тексте (1:1 оригинал)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.theme.gui.GuiDataSource;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.model.GuiCategory;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.rendering.util.ScissorStack;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public final class SearchComponent extends BaseComponent {

    // ── Константы 1:1 из оригинала ──
    private static final float COLLAPSED_WIDTH = 17.0f;
    private static final float EXPANDED_WIDTH  = 78.0f;
    private static final float WIDTH_RANGE     = EXPANDED_WIDTH - COLLAPSED_WIDTH; // 61
    private static final float ICON_SIZE       = 7.0f;
    private static final float MAX_TEXT_WIDTH  = 59.0f;

    // ── Зависимости ──
    private final CategoryController categoryController;

    // ── Анимации (1:1 оригинал: DecelerateAnimation 200ms, таблица 13.4) ──
    private Animation hoverAnimation;   // lazy: Animations.decelerate(200)
    private Animation selectAnimation;  // lazy: Animations.decelerate(200)

    // ── Состояние ──
    private boolean typing         = false;
    private int     cursorPosition = 0;
    private long    lastClickTime  = 0L;
    private float   animatedWidth  = COLLAPSED_WIDTH;
    private float   xOffset        = 0.0f;
    private String  text           = "";
    private GuiCategory previousCategory = GuiCategory.VISUAL;

    // ── Источник данных (для autocomplete / deep search) ──
    @Nullable
    private GuiDataSource dataSource;

    public SearchComponent(@NotNull CategoryController categoryController) {
        this.categoryController = categoryController;
    }

    // ── Public API ──

    public float animationProgress() {
        return (animatedWidth - COLLAPSED_WIDTH) / WIDTH_RANGE;
    }

    @NotNull
    public String text() {
        return text;
    }

    public boolean isTyping() {
        return typing;
    }

    public void setText(@Nullable String text) {
        this.text = text != null ? text : "";
        this.cursorPosition = this.text.length();
    }

    public void setCursorPosition(int position) {
        this.cursorPosition = Math.max(0, Math.min(position, this.text.length()));
    }

    public void setPreviousCategory(@NotNull GuiCategory category) {
        this.previousCategory = category;
    }

    public void setDataSource(@Nullable GuiDataSource dataSource) {
        this.dataSource = dataSource;
    }

    // ── Render ──

    @Override
    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        FontRenderer font = Fonts.getSize(12);

        // xOffset обновляется ДО рендера (1:1 оригинал)
        updateXOffset(font, cursorPosition);

        // Ширина анимации
        float targetWidth = typing ? EXPANDED_WIDTH : COLLAPSED_WIDTH;
        animatedWidth = MathHelper.lerp(delta * 0.5f, animatedWidth, targetWidth);
        width  = animatedWidth;
        height = 17.0f;

        // Состояние hover / selection
        boolean isSearchSelected = categoryController.currentCategory() == GuiCategory.SEARCH;
        boolean isHovered = GuiMath.isHovered(mouseX, mouseY, x, y, width, height);

        // Ленивая инициализация (1:1 оригинал: DecelerateAnimation 200ms, таблица 13.4)
        if (hoverAnimation  == null) hoverAnimation  = Animations.decelerate(200);
        if (selectAnimation == null) selectAnimation = Animations.decelerate(200);

        // Анимации (1:1: hoverAnimation=0.15 value → +15% scale; selectAnimation=1.0 value)
        hoverAnimation.setDirection(isHovered
            ? Direction.FORWARDS
            : Direction.BACKWARDS);
        selectAnimation.setDirection(isSearchSelected
            ? Direction.FORWARDS
            : Direction.BACKWARDS);

        float hoverScale     = 1.0f + hoverAnimation.getOutputFloat() * 0.15f;
        float selectProgress = selectAnimation.getOutputFloat();

        // Цвета (1:1 оригинал)
        int outlineColor = GuiColors.lerp(GuiColors.OUTLINE_COLOR, GuiColors.CLIENT_COLOR, selectProgress);
        // 1:1 оригинал: iconColor = overCol(descriptionColor, clientColor, selectProgress)
        int iconColor = GuiColors.lerp(GuiColors.DESCRIPTION_COLOR, GuiColors.CLIENT_COLOR, selectProgress);

        // Scale от центра (1:1 оригинал: MathUtil.scale)
        float centerX = x + width  / 2.0f;
        float centerY = y + height / 2.0f;
        context.getMatrices().push();
        context.getMatrices().translate(centerX, centerY, 0.0f);
        context.getMatrices().scale(hoverScale, hoverScale, 1.0f);
        context.getMatrices().translate(-centerX, -centerY, 0.0f);

        // Фон: скруглённый прямоугольник с outline (1:1 оригинал: round=3, thickness=2, softness=1)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, width, height,
            3.0f, 2.0f, 1.0f,
            GuiColors.getGuiRectColor(0.5f),
            outlineColor
        );

        // Иконка поиска: позиция интерполируется при раскрытии (1:1 оригинал)
        float iconY = y + (height - ICON_SIZE) / 2.0f;
        float iconX;
        if (animatedWidth < EXPANDED_WIDTH - 1.0f) {
            float progress = (animatedWidth - COLLAPSED_WIDTH) / WIDTH_RANGE;
            float collapsedIconX = x + 5.0f;
            float expandedIconX  = x + width - ICON_SIZE - 5.0f;
            iconX = MathHelper.lerp(progress, collapsedIconX, expandedIconX);
        } else {
            iconX = x + width - ICON_SIZE - 5.0f;
        }

        // 1:1 оригинал: image().color(iconColor) — тинт DESCRIPTION→CLIENT_COLOR при select
        GuiTextures.drawTintedTexture(
            context,
            GuiTextures.SEARCH,
            (int) iconX, (int) iconY,
            (int) ICON_SIZE, (int) ICON_SIZE,
            iconColor
        );

        // Текст + автодополнение + курсор (только при достаточном раскрытии)
        float textProgress = (animatedWidth - COLLAPSED_WIDTH) / WIDTH_RANGE;
        float textAlpha = Math.max(0.0f, Math.min(1.0f, (textProgress - 0.2f) / 0.6f));

        if (textAlpha > 0.01f) {
            // Scissor: обрезка текста в пределах поля (1:1 оригинал)
            ScissorStack.push(
                context,
                x + 1.0f, y,
                width - ICON_SIZE - 8.0f, height
            );

            // Автодополнение (1:1 оригинал: серый курсив поверх)
            if (!text.isEmpty() && typing && dataSource != null) {
                String searchText = text.toLowerCase();
                int autocompleteAlpha = (int) (textAlpha * 119.0f) << 24;
                int autocompleteColor = autocompleteAlpha | 0x777777;

                String completion = findAutocompleteCompletion(searchText);
                if (completion != null) {
                    String remaining = completion.substring(text.length());
                    float textWidth = font.getStringWidth(text);
                    FontRenderer italicFont = Fonts.getSize(12, Fonts.Type.INTER_DEFAULT);
                    italicFont.drawString(
                        context.getMatrices(), remaining,
                        x + 4.0f + textWidth,
                        y + height / 2.0f - 1.0f,
                        autocompleteColor
                    );
                }
            }

            // Основной текст (1:1 оригинал: без xOffset, без alpha — ColorUtil.getDescription() напрямую)
            font.drawString(
                context.getMatrices(), text,
                x + 4.0f,
                y + height / 2.0f - 1.0f,
                GuiColors.DESCRIPTION_COLOR
            );

            ScissorStack.pop(context);

            // Мигающий курсор (1:1 оригинал: 0.5×7px, пульсация 500ms)
            long currentTime = System.currentTimeMillis();
            boolean cursorVisible = typing && currentTime % 1000L < 500L;
            if (cursorVisible && textAlpha > 0.5f) {
                float cursorX = font.getStringWidth(text.substring(0, cursorPosition));
                int cursorColor = ((int) (textAlpha * 255.0f) << 24) | 0xFFFFFF;
                context.fill(
                    (int) (x + 4.0f - xOffset + cursorX),
                    (int) (y + height / 2.0f - 3.5f),
                    (int) (x + 4.0f - xOffset + cursorX + 0.5f),
                    (int) (y + height / 2.0f + 3.5f),
                    cursorColor
                );
            }
        }

        context.getMatrices().pop();
    }

    // ── Input: mouseClicked (1:1 оригинал) ──

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (GuiMath.isHovered(mouseX, mouseY, x, y, width, height) && button == 0) {
            long currentTime = System.currentTimeMillis();

            if (currentTime - lastClickTime < 250L && typing) {
                // Двойной клик → курсор в конец
                cursorPosition = text.length();
            } else {
                boolean wasTyping = typing;
                typing = true;
                lastClickTime = currentTime;

                if (wasTyping && animatedWidth > 73.0f) {
                    // Повторный клик в развёрнутом поле → позиционирование курсора (1:1)
                    cursorPosition = getCursorIndexAt(mouseX);
                } else {
                    text = "";
                    cursorPosition = 0;
                    xOffset = 0.0f;
                }

                if (categoryController.currentCategory() != GuiCategory.SEARCH) {
                    previousCategory = categoryController.currentCategory();
                }

                if (!text.isEmpty()) {
                    categoryController.setCategory(GuiCategory.SEARCH);
                }
            }
            return true;
        }

        if (typing) {
            typing = false;
            if (text.isEmpty() && categoryController.currentCategory() == GuiCategory.SEARCH) {
                // 1:1 оригинал: звук смены категории при деактивации поиска
                GuiSounds.changeCategory();
                categoryController.setCategory(previousCategory);
            }
        }
        return false;
    }

    // ── Input: charTyped (1:1 оригинал) ──

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (!typing) {
            return false;
        }

        // Лимит ширины текста (1:1 оригинал: 59px)
        if (Fonts.getSize(12).getStringWidth(text) >= MAX_TEXT_WIDTH) {
            return true;
        }

        // '/' и '.' блокируются только при пустом тексте (1:1 оригинал)
        if ((chr == '/' || chr == '.') && text.isEmpty()) {
            return true;
        }

        // Первый символ → переключение на SEARCH (1:1 оригинал)
        if (text.isEmpty()) {
            if (categoryController.currentCategory() != GuiCategory.SEARCH) {
                previousCategory = categoryController.currentCategory();
                // 1:1 оригинал: звук смены категории (тот же паттерн, что Home/User/Category)
                GuiSounds.changeCategory();
                categoryController.setCategory(GuiCategory.SEARCH);
            }
        }

        text = text.substring(0, cursorPosition) + chr + text.substring(cursorPosition);
        cursorPosition++;
        return true;
    }

    // ── Input: keyPressed (1:1 оригинал: switch по keyCodes) ──

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!typing) {
            return false;
        }

        switch (keyCode) {
            case 257 -> { // Enter → закрыть набор
                typing = false;
                if (text.isEmpty() && categoryController.currentCategory() == GuiCategory.SEARCH) {
                    // 1:1 оригинал: звук смены категории
                    GuiSounds.changeCategory();
                    categoryController.setCategory(previousCategory);
                }
                return true;
            }
            case 258 -> { // Tab → автодополнение
                handleTabCompletion();
                return true;
            }
            case 259 -> { // Backspace
                if (cursorPosition > 0) {
                    text = text.substring(0, cursorPosition - 1) + text.substring(cursorPosition);
                    cursorPosition--;
                    // Если текст стал пустым → вернуться к предыдущей категории (1:1)
                    if (text.isEmpty() && categoryController.currentCategory() == GuiCategory.SEARCH) {
                        // 1:1 оригинал: звук смены категории
                        GuiSounds.changeCategory();
                        categoryController.setCategory(previousCategory);
                    }
                }
                return true;
            }
            case 262 -> { // → (right arrow)
                if (cursorPosition < text.length()) {
                    cursorPosition++;
                }
                return true;
            }
            case 263 -> { // ← (left arrow)
                if (cursorPosition > 0) {
                    cursorPosition--;
                }
                return true;
            }
            default -> {
                return false;
            }
        }
    }

    // ── Приватные методы ──

    /**
     * Вычисляет xOffset для прокрутки текста когда курсор выходит за видимую область (1:1 оригинал).
     */
    private void updateXOffset(@NotNull FontRenderer font, int cursorPos) {
        float cursorX = font.getStringWidth(text.substring(0, Math.min(cursorPos, text.length())));
        float availableWidth = width - ICON_SIZE - 12.0f;
        if (cursorX < xOffset) {
            xOffset = cursorX;
        } else if (cursorX - xOffset > availableWidth) {
            xOffset = cursorX - availableWidth;
        }
    }

    /**
     * Вычисляет позицию курсора по X-координате мыши (1:1 оригинал).
     */
    private int getCursorIndexAt(double mouseX) {
        FontRenderer font = Fonts.getSize(12);
        float relativeX = (float) mouseX - x - 4.0f + xOffset;
        int position;
        for (position = 0; position < text.length(); position++) {
            float textWidth = font.getStringWidth(text.substring(0, position + 1));
            if (textWidth > relativeX) {
                break;
            }
        }
        return position;
    }

    /**
     * Tab-completion: заполняет текст первым совпавшим модулем или настройкой (1:1 оригинал).
     */
    private void handleTabCompletion() {
        if (text.isEmpty() || dataSource == null) {
            return;
        }
        String searchText = text.toLowerCase();

        // Сначала ищем по модулям
        for (Feature feature : dataSource.features()) {
            if (feature.displayName().toLowerCase().startsWith(searchText)) {
                text = feature.displayName();
                cursorPosition = text.length();
                return;
            }
        }

        // Затем по настройкам (рекурсивно)
        findFirstMatchingSetting(searchText).ifPresent(setting -> {
            text = setting.displayName();
            cursorPosition = text.length();
        });
    }

    /**
     * Находит строку для autocomplete overlay (1:1 оригинал).
     * Возвращает полное имя модуля/настройки или null.
     */
    @Nullable
    private String findAutocompleteCompletion(@NotNull String searchText) {
        if (dataSource == null) {
            return null;
        }

        // Сначала по модулям
        for (Feature feature : dataSource.features()) {
            if (feature.displayName().toLowerCase().startsWith(searchText)) {
                return feature.displayName();
            }
        }

        // Затем по настройкам (рекурсивно)
        return findFirstMatchingSetting(searchText)
            .map(Setting::displayName)
            .orElse(null);
    }

    /**
     * Deep search: ищет первую настройку, имя которой начинается с searchText (1:1 оригинал).
     * Рекурсивно обходит GroupSetting.children().
     */
    @NotNull
    private Optional<Setting<?>> findFirstMatchingSetting(@NotNull String searchText) {
        if (dataSource == null) {
            return Optional.empty();
        }

        return dataSource.features().stream()
            .flatMap(feature -> feature.settings().all().stream())
            .flatMap(setting -> findMatchingSettingRecursive(setting, searchText).stream())
            .findFirst();
    }

    /**
     * Рекурсивный обход настроек (1:1 оригинал: проникает в GroupSetting.children()).
     */
    @NotNull
    private Optional<Setting<?>> findMatchingSettingRecursive(@NotNull Setting<?> setting, @NotNull String searchText) {
        if (setting.displayName().toLowerCase().startsWith(searchText)) {
            return Optional.of(setting);
        }
        if (setting instanceof GroupSetting group) {
            return group.children().stream()
                .flatMap(child -> findMatchingSettingRecursive(child, searchText).stream())
                .findFirst();
        }
        return Optional.empty();
    }
}
