/**
 * Менеджер конфигов — 1:1 порт оригинала {@code ConfigManagerComponent}.
 *
 * <h2>Функционал (1:1 оригинал):</h2>
 * <ul>
 *   <li>Поле поиска/фильтрации конфигов</li>
 *   <li>Scrollable список с анимацией появления/исчезновения карточек (300ms)</li>
 *   <li>Кнопки load (клик по карточке), delete (иконка trash), rename (иконка edit)</li>
 *   <li>Inline-переименование прямо в карточке</li>
 *   <li>Индикатор активного конфига (4px dot, CLIENT_COLOR)</li>
 *   <li>Анимация hover для иконок edit/delete (150ms)</li>
 *   <li>Кэш конфигов (refresh каждые 3000ms, 1:1 оригинал)</li>
 *   <li>Защита от удаления последнего конфига</li>
 * </ul>
 *
 * <h3>Layout (1:1 оригинал):</h3>
 * <pre>
 *   y        → y+18  : Header (заголовок)
 *   y+27            : Input field, h=15 (inputY = y+HEADER+PADDING)
 *   y+46            : Instruction text (3 состояния: empty / exists / new)
 *   y+65     → end  : Scrollable list (listHeight = height-79)
 * </pre>
 *
 * <h3>Persistence:</h3>
 * <ul>
 *   <li>{@link #loadConfig(String)} — загружает снимок состояния фич из {@code ClientConfigService}</li>
 *   <li>{@link #saveCurrentConfig(String)} — сохраняет текущий runtime-state фич через {@code ClientConfigService}</li>
 * </ul>
 *
 * @author Kuruma (1:1 порт оригинала)
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.config.ClientConfig;
import Holo.Project.api.config.ClientConfigService;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiLocalization;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.rendering.util.ScissorStack;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConfigManagerComponent extends BaseComponent {

    // ── Константы (1:1 оригинал) ─────────────────────────────────────────────

    private static final float HEADER_HEIGHT        = 18.0f;
    private static final float INPUT_HEIGHT         = 15.0f;
    private static final float CONFIG_ENTRY_HEIGHT  = 14.0f;
    private static final float CONFIG_ENTRY_SPACING = 2.0f;
    /** Шаг между карточками = height + spacing (1:1: entryY = listStart + index*16) */
    private static final float ENTRY_STEP           = CONFIG_ENTRY_HEIGHT + CONFIG_ENTRY_SPACING; // 16
    private static final float PADDING              = 9.0f;
    private static final float MIN_CARD_HEIGHT      = 130.0f;
    private static final float ICON_SIZE            = 8.4f;
    private static final float DOT_SIZE             = 4.0f; // индикатор активного конфига

    /** Интервал кэширования конфигов (1:1: lastConfigRefresh 3000ms) */
    private static final long REFRESH_INTERVAL_MS = 3000L;

    // ── Сервис ───────────────────────────────────────────────────────────────

    @Nullable private ClientConfigService configService;

    // ── Состояние ввода ───────────────────────────────────────────────────────

    /** true — поле поиска имеет фокус */
    private boolean typing            = false;
    private String  inputText         = "";
    private int     cursorPosition    = 0;
    private float   xOffset           = 0.0f;

    // ── Inline-переименование ─────────────────────────────────────────────────

    /** Имя конфига, который сейчас переименовывается (null — нет) */
    @Nullable private String editingConfigName   = null;
    /** Текст в поле переименования */
    private String  editingText           = "";
    private int     editingCursorPosition = 0;
    private float   editingXOffset        = 0.0f;

    // ── Кэш конфигов ─────────────────────────────────────────────────────────

    private List<ClientConfig> cachedConfigs    = new ArrayList<>();
    private long               lastConfigRefresh = 0L;

    // ── Анимации ─────────────────────────────────────────────────────────────

    @Nullable private Animation hoverAnimation;
    @Nullable private Animation typingAnimation;
    private final Map<String, Animation> cardAppearAnimations    = new HashMap<>();
    private final Map<String, Boolean>   cardDisappearing        = new HashMap<>();
    private final Map<String, Animation> editIconHoverAnimations = new HashMap<>();
    private final Map<String, Animation> delIconHoverAnimations  = new HashMap<>();

    // ── Скролл ───────────────────────────────────────────────────────────────

    private double listScrollOffset       = 0.0;
    private double smoothListScrollOffset = 0.0;

    // ── Setter-инъекция ───────────────────────────────────────────────────────

    public void setConfigService(@Nullable ClientConfigService service) {
        this.configService = service;
    }

    public boolean isTyping() {
        return typing;
    }

    public void stopTyping() {
        typing = false;
    }

    // ── Render ────────────────────────────────────────────────────────────────

    @Override
    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        // 1:1 оригинал line 72: height пересчитывается в каждом кадре
        height = getComponentHeight();
        if (hoverAnimation  == null) hoverAnimation  = Animations.decelerate(200);
        if (typingAnimation == null) typingAnimation = Animations.decelerate(200, 0.3);

        boolean isHovered = GuiMath.isHovered(mouseX, mouseY, x, y, width, height);
        hoverAnimation.setDirection(isHovered ? Direction.FORWARDS : Direction.BACKWARDS);
        typingAnimation.setDirection(typing   ? Direction.FORWARDS : Direction.BACKWARDS);

        // Обновляем кэш конфигов каждые REFRESH_INTERVAL_MS (1:1 оригинал)
        refreshConfigsIfNeeded();

        // Hover scale (1:1 оригинал: scale = 1.0 + (hoverAnim-1.0)*0.05, из центра)
        float scale = 1.0f + ((float) hoverAnimation.getOutput() - 1.0f) * 0.05f;
        context.getMatrices().push();
        context.getMatrices().translate(x + width / 2.0f, y + height / 2.0f, 0.0f);
        context.getMatrices().scale(scale, scale, 1.0f);
        context.getMatrices().translate(-(x + width / 2.0f), -(y + height / 2.0f), 0.0f);

        // 1. Заголовок bg (1:1: h=18, скруглён сверху, getGuiRectColor2)
        ShapeRenderer.drawRoundedRect(
            context.getMatrices(),
            x, y, width, HEADER_HEIGHT,
            5.0f, 0.0f, 5.0f, 0.0f,
            GuiColors.GUI_RECT_COLOR_2
        );

        // 2. Внешний outline (1:1: r=5, thickness=2.2, softness=1.0, fill=transparent, outline=0.56)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x, y, width, height,
            5.0f, 2.2f, 1.0f,
            GuiColors.getGuiRectColor(0.0f),
            GuiColors.withAlpha(GuiColors.OUTLINE_COLOR, 0.56f)
        );

        // 3. Заголовок текст (1:1: y+7.0f, drawCenteredString)
        FontRenderer font14 = Fonts.getSize(14);
        String title = GuiLocalization.get("ui.config_manager");
        font14.drawCenteredString(context.getMatrices(), title, x + width / 2.0f, y + 7.0f, GuiColors.TEXT_COLOR);

        // 4. Input field (поиск/создание)
        renderInputField(context, mouseX, mouseY);

        // 5. Список конфигов
        renderConfigsList(context, mouseX, mouseY);

        context.getMatrices().pop();
    }

    // ═══════════════════════════════════════════════════════════════
    // renderInputField
    // ═══════════════════════════════════════════════════════════════

    private void renderInputField(@NotNull DrawContext context, int mouseX, int mouseY) {
        FontRenderer font13 = Fonts.getSize(13);
        float inputY = y + HEADER_HEIGHT + PADDING; // y + 27

        // 1:1 оригинал: getGuiRectColor(0.5 + typingAnim*0.3), outline=getOutline()
        float typingVal = (float) typingAnimation.getOutput();
        int inputBg = GuiColors.getGuiRectColor(0.5f + typingVal * 0.3f);

        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x + PADDING, inputY, width - PADDING * 2, INPUT_HEIGHT,
            2.0f, 2.0f, 0.0f,
            inputBg, GuiColors.OUTLINE_COLOR
        );

        float textFieldX = x + PADDING + 3.0f;
        float textFieldY = inputY + 6.0f; // 1:1 оригинал

        ScissorStack.push(
            context,
            x + PADDING + 3.0f, inputY,
            width - PADDING * 2 - 6.0f, INPUT_HEIGHT
        );

        String displayText = inputText.isEmpty() && !typing
            ? GuiLocalization.get("ui.config.placeholder")
            : inputText;
        int textColor = inputText.isEmpty() && !typing
            ? GuiColors.DESCRIPTION_COLOR
            : GuiColors.TEXT_COLOR;

        font13.drawString(
            context.getMatrices(), displayText,
            textFieldX - xOffset, textFieldY,
            textColor
        );

        ScissorStack.pop(context);

        // Мигающий курсор (1:1 оригинал)
        if (typing && System.currentTimeMillis() % 1000L < 500L) {
            float cursorX = font13.getStringWidth(inputText.substring(0, cursorPosition));
            context.fill(
                (int) (textFieldX - xOffset + cursorX),
                (int) (inputY + 2.0f),
                (int) (textFieldX - xOffset + cursorX + 1.0f),
                (int) (inputY + 11.0f),
                GuiColors.TEXT_COLOR
            );
        }

        // Инструкция под input: 3 состояния (1:1 оригинал), font10, centered
        FontRenderer font10 = Fonts.getSize(10);
        String instruction = getInputInstruction();
        font10.drawCenteredString(
            context.getMatrices(), instruction,
            x + width / 2.0f, inputY + INPUT_HEIGHT + 4.0f,
            GuiColors.DESCRIPTION_COLOR
        );
    }

    /** Возвращает инструкцию под полем ввода по 3 состояниям (1:1 оригинал). */
    @NotNull
    private String getInputInstruction() {
        if (inputText.isEmpty()) {
            return GuiLocalization.get("ui.config.instruction_empty");
        }
        boolean exists = cachedConfigs.stream().anyMatch(c -> c.name().equalsIgnoreCase(inputText));
        return exists
            ? GuiLocalization.get("ui.config.instruction_exists")
            : GuiLocalization.get("ui.config.instruction_new");
    }

    // ═══════════════════════════════════════════════════════════════
    // renderConfigsList
    // ═══════════════════════════════════════════════════════════════

    private void renderConfigsList(@NotNull DrawContext context, int mouseX, int mouseY) {
        // Плавный скролл (1:1: interpolateSmooth factor=4.0)
        smoothListScrollOffset += (listScrollOffset - smoothListScrollOffset) / 4.0;

        // Фильтрация по inputText
        List<ClientConfig> configs = getFilteredConfigs();

        // listStartY = y + HEADER_HEIGHT + 15 + 18 + 14 = y + 65 (1:1 оригинал)
        float listStartY = y + HEADER_HEIGHT + 15.0f + 18.0f + 14.0f;
        float listHeight = height - 79.0f; // 1:1 оригинал: height-74-5
        if (listHeight <= 0) return;

        // Empty state (1:1 оригинал: emptyY = listStartY+15)
        if (configs.isEmpty()) {
            float emptyY = listStartY + 15.0f;
            FontRenderer ef12 = Fonts.getSize(12);
            FontRenderer ef10 = Fonts.getSize(10);
            if (inputText.trim().isEmpty()) {
                ef12.drawCenteredString(context.getMatrices(),
                    GuiLocalization.get("ui.config.empty_title"),
                    x + width / 2.0f, emptyY, GuiColors.DESCRIPTION_COLOR);
                ef10.drawCenteredString(context.getMatrices(),
                    GuiLocalization.get("ui.config.empty_subtitle"),
                    x + width / 2.0f, emptyY + 12.0f,
                    GuiColors.withAlpha(GuiColors.DESCRIPTION_COLOR, 0.4f));
            } else {
                ef12.drawCenteredString(context.getMatrices(),
                    GuiLocalization.get("ui.config.no_match_title"),
                    x + width / 2.0f, emptyY, GuiColors.DESCRIPTION_COLOR);
                ef10.drawCenteredString(context.getMatrices(),
                    GuiLocalization.get("ui.config.no_match_subtitle"),
                    x + width / 2.0f, emptyY + 12.0f,
                    GuiColors.withAlpha(GuiColors.DESCRIPTION_COLOR, 0.4f));
            }
            return;
        }

        ScissorStack.push(
            context,
            x + PADDING, listStartY, width - PADDING * 2, listHeight
        );

        FontRenderer font12 = Fonts.getSize(12);
        float entryX = x + PADDING;
        float entryW = width - PADDING * 2;

        for (int i = 0; i < configs.size(); i++) {
            // Flush pending batch с текущим (list) scissor ДО начала рендера карточки.
            // Критично: если следующая карточка — rename-mode, её renderInlineRenameField()
            // вызывает ScissorStack.push(rename scissor) → context.draw(), что преждевременно
            // сбрасывает батч ПРЕДЫДУЩИХ карточек с rename-скиссором (узким полем).
            // Иконки предыдущих карточек оказываются за пределами rename-скиссора → невидимы.
            // Явный flush здесь гарантирует, что каждая карточка сбрасывается с list-скиссором.
            context.draw();

            ClientConfig config = configs.get(i);
            String name = config.name();

            Animation anim = cardAppearAnimations.computeIfAbsent(name, k -> {
                Animation a = Animations.decelerate(300);
                a.setDirection(Direction.FORWARDS);
                return a;
            });

            boolean disappearing = Boolean.TRUE.equals(cardDisappearing.get(name));
            anim.setDirection(disappearing ? Direction.BACKWARDS : Direction.FORWARDS);

            float animVal = (float) anim.getOutput();
            if (animVal <= 0.01f && disappearing) continue;

            float entryY = listStartY + i * ENTRY_STEP - (float) smoothListScrollOffset;
            if (entryY + CONFIG_ENTRY_HEIGHT < listStartY || entryY > listStartY + listHeight) continue;

            boolean entryHovered = GuiMath.isHovered(mouseX, mouseY, entryX, entryY, entryW, CONFIG_ENTRY_HEIGHT);
            boolean isActive     = configService != null && configService.isActiveConfig(name);
            float scale = 0.8f + animVal * 0.2f;
            int   alpha = (int) (255 * animVal);

            // Позиции иконок (справа налево)
            float delIconX  = entryX + entryW - ICON_SIZE - 4.0f;
            float editIconX = delIconX - ICON_SIZE - 4.0f;
            float iconY     = entryY + (CONFIG_ENTRY_HEIGHT - ICON_SIZE) / 2.0f;

            // Hover-анимации иконок (150ms, 1:1 оригинал)
            Animation editHover = editIconHoverAnimations.computeIfAbsent(name,
                k -> Animations.decelerate(150));
            Animation delHover  = delIconHoverAnimations.computeIfAbsent(name,
                k -> Animations.decelerate(150));
            boolean editHovered = GuiMath.isHovered(mouseX, mouseY, editIconX, iconY, ICON_SIZE + 4.0f, CONFIG_ENTRY_HEIGHT);
            boolean delHovered  = GuiMath.isHovered(mouseX, mouseY, delIconX,  iconY, ICON_SIZE + 4.0f, CONFIG_ENTRY_HEIGHT);
            editHover.setDirection(editHovered ? Direction.FORWARDS : Direction.BACKWARDS);
            // delHover direction управляется в рендере иконки (зависит от canDeleteConfig)

            float centerX = entryX + entryW / 2.0f;
            float centerY = entryY + CONFIG_ENTRY_HEIGHT / 2.0f;
            context.getMatrices().push();
            context.getMatrices().translate(centerX, centerY, 0.0f);
            context.getMatrices().scale(scale, scale, 1.0f);
            context.getMatrices().translate(-centerX, -centerY, 0.0f);

            // Фон карточки (1:1: getGuiRectColor(0.4f) + animation alpha)
            int bgColor = GuiColors.withAlpha(GuiColors.GUI_RECT_COLOR, alpha);
            // Outline (1:1: hover→CLIENT_COLOR, else→OUTLINE + animation alpha)
            int cardOutline = GuiColors.withAlpha(
                entryHovered ? GuiColors.CLIENT_COLOR : GuiColors.OUTLINE_COLOR, alpha
            );
            ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                entryX, entryY, entryW, CONFIG_ENTRY_HEIGHT,
                2.0f, 2.0f, 0.0f,
                bgColor, cardOutline
            );

            if (name.equals(editingConfigName)) {
                // ── Inline rename field ─────────────────────────────────────
                renderInlineRenameField(context, entryX, entryY, entryW, alpha, font12);
            } else {
                // ── Обычная карточка ────────────────────────────────────────

                // Имя конфига (1:1: усечение >13 символов, activeIndicator appended)
                String activeIndicator = isActive ? GuiLocalization.get("ui.config.active_indicator") : "";
                String displayName;
                if (name.length() > 13) {
                    displayName = name.substring(0, 13) + "..." + activeIndicator;
                } else {
                    displayName = name + activeIndicator;
                }
                int nameColor = GuiColors.withAlpha(isActive ? GuiColors.CLIENT_COLOR : GuiColors.TEXT_COLOR, alpha);
                font12.drawString(
                    context.getMatrices(), displayName,
                    entryX + 5.0f,
                    entryY + (CONFIG_ENTRY_HEIGHT - 7.0f) / 2.0f,
                    nameColor
                );

                // Индикатор активного конфига (1:1: RIGHT side, dotX = entryX+entryW-44)
                if (isActive) {
                    float dotX = entryX + entryW - 44.0f;
                    float dotY = entryY + 7.0f - DOT_SIZE / 2.0f;
                    ShapeRenderer.drawRoundedRect(
                        context.getMatrices(),
                        dotX, dotY, DOT_SIZE, DOT_SIZE,
                        DOT_SIZE / 2.0f,
                        GuiColors.withAlpha(GuiColors.CLIENT_COLOR, alpha)
                    );
                }

                // Иконка edit
                float editHoverVal = (float) editHover.getOutput();
                int editColor = GuiColors.lerp(
                    GuiColors.withAlpha(GuiColors.DESCRIPTION_COLOR, alpha),
                    GuiColors.withAlpha(GuiColors.CLIENT_COLOR, alpha),
                    editHoverVal
                );
                GuiTextures.drawTintedTexture(
                    context, GuiTextures.EDIT,
                    (int) editIconX, (int) iconY,
                    (int) ICON_SIZE, (int) ICON_SIZE,
                    editColor
                );

                // Иконка delete (1:1 оригинал: всегда показывать, dim=0.27 когда canDelete=false)
                boolean canDelete = canDeleteConfig(configs);
                delHover.setDirection(delHovered && canDelete ? Direction.FORWARDS : Direction.BACKWARDS);
                int delColor;
                if (canDelete) {
                    float delHoverVal = (float) delHover.getOutput();
                    delColor = GuiColors.lerp(
                        GuiColors.withAlpha(GuiColors.DESCRIPTION_COLOR, alpha),
                        GuiColors.withAlpha(GuiColors.CLIENT_COLOR, alpha),
                        delHoverVal
                    );
                } else {
                    // 1:1 оригинал: disabledColor = description(0.27f) — dim icon, не кликабельна
                    delColor = GuiColors.multAlpha(GuiColors.withAlpha(GuiColors.DESCRIPTION_COLOR, alpha), 0.27f);
                }
                GuiTextures.drawTintedTexture(
                    context, GuiTextures.TRASH,
                    (int) delIconX, (int) iconY,
                    (int) ICON_SIZE, (int) ICON_SIZE,
                    delColor
                );
            }

            context.getMatrices().pop();
        }

        ScissorStack.pop(context);

        // Чистим завершённые анимации исчезновения
        cardDisappearing.entrySet().removeIf(e -> {
            if (!Boolean.TRUE.equals(e.getValue())) return false;
            Animation a = cardAppearAnimations.get(e.getKey());
            return a != null && a.getOutput() <= 0.01 && a.isFinished();
        });
    }

    /** Рендерит поле inline-переименования внутри карточки. */
    private void renderInlineRenameField(@NotNull DrawContext context,
            float entryX, float entryY, float entryW, int alpha,
            @NotNull FontRenderer font12) {
        // Фон поля
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            entryX + 2.0f, entryY + 2.0f, entryW - 4.0f, CONFIG_ENTRY_HEIGHT - 4.0f,
            2.0f, 1.0f, 0.5f,
            GuiColors.withAlpha(GuiColors.RECT_COLOR, alpha),
            GuiColors.withAlpha(GuiColors.CLIENT_COLOR, alpha)
        );

        float textX = entryX + 5.0f;
        float textY = entryY + (CONFIG_ENTRY_HEIGHT - 7.0f) / 2.0f;
        float maxW  = entryW - 10.0f;

        ScissorStack.push(
            context,
            entryX + 2.0f, entryY + 1.0f, entryW - 4.0f, CONFIG_ENTRY_HEIGHT - 2.0f
        );

        font12.drawString(
            context.getMatrices(), editingText,
            textX - editingXOffset, textY,
            GuiColors.withAlpha(GuiColors.TEXT_COLOR, alpha)
        );

        ScissorStack.pop(context);

        // Мигающий курсор поля переименования
        if (System.currentTimeMillis() % 1000L < 500L) {
            float cX = font12.getStringWidth(editingText.substring(0, editingCursorPosition));
            context.fill(
                (int) (textX - editingXOffset + cX),
                (int) (entryY + 3.0f),
                (int) (textX - editingXOffset + cX + 1.0f),
                (int) (entryY + CONFIG_ENTRY_HEIGHT - 3.0f),
                GuiColors.withAlpha(GuiColors.CLIENT_COLOR, alpha)
            );
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Ввод мыши и клавиатуры
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        float inputY = y + HEADER_HEIGHT + PADDING;
        float inputX = x + PADDING;
        float inputW = width - PADDING * 2;

        // Клик по полю поиска
        if (GuiMath.isHovered(mouseX, mouseY, inputX, inputY, inputW, INPUT_HEIGHT)) {
            typing = true;
            FontRenderer font12 = Fonts.getSize(12);
            float clickX = (float) mouseX - (inputX + 4.0f) + xOffset;
            cursorPosition = getCursorPositionForX(font12, inputText, clickX);
            return true;
        }

        // Клик вне поля поиска → убрать фокус
        if (typing) {
            typing = false;
        }

        if (configService == null) return false;

        float listStartY = y + HEADER_HEIGHT + 15.0f + 18.0f + 14.0f;
        float listHeight = height - 79.0f;
        if (!GuiMath.isHovered(mouseX, mouseY, x, listStartY, width, listHeight)) {
            // Клик вне списка отменяет переименование
            if (editingConfigName != null) {
                cancelRename();
            }
            return false;
        }

        List<ClientConfig> configs = getFilteredConfigs();
        float entryX = x + PADDING;
        float entryW = width - PADDING * 2;

        for (int i = 0; i < configs.size(); i++) {
            ClientConfig config = configs.get(i);
            String name = config.name();
            float entryY = listStartY + i * ENTRY_STEP - (float) smoothListScrollOffset;
            if (entryY + CONFIG_ENTRY_HEIGHT < listStartY || entryY > listStartY + listHeight) continue;

            float delIconX  = entryX + entryW - ICON_SIZE - 4.0f;
            float editIconX = delIconX - ICON_SIZE - 4.0f;
            float iconY     = entryY + (CONFIG_ENTRY_HEIGHT - ICON_SIZE) / 2.0f;

            if (!GuiMath.isHovered(mouseX, mouseY, entryX, entryY, entryW, CONFIG_ENTRY_HEIGHT)) continue;

            if (name.equals(editingConfigName)) {
                // Клик по полю переименования → позиционируем курсор
                FontRenderer font12 = Fonts.getSize(12);
                float clickX = (float) mouseX - (entryX + 5.0f) + editingXOffset;
                editingCursorPosition = getCursorPositionForX(font12, editingText, clickX);
                return true;
            }

            // Клик по иконке delete
            if (canDeleteConfig(configs)
                    && GuiMath.isHovered(mouseX, mouseY, delIconX, iconY, ICON_SIZE + 4.0f, CONFIG_ENTRY_HEIGHT)) {
                removeConfig(name);
                return true;
            }

            // Клик по иконке edit → начинаем переименование
            if (GuiMath.isHovered(mouseX, mouseY, editIconX, iconY, ICON_SIZE + 4.0f, CONFIG_ENTRY_HEIGHT)) {
                startRename(name);
                return true;
            }

            // Клик по карточке (не по иконкам) → загружаем конфиг
            loadConfig(name);
            return true;
        }

        return false;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        float listStartY = y + HEADER_HEIGHT + 15.0f + 18.0f + 14.0f;
        float listHeight = height - 79.0f;
        if (GuiMath.isHovered(mouseX, mouseY, x, listStartY, width, listHeight)) {
            int count = getFilteredConfigs().size();
            double maxScroll = Math.max(0.0, count * ENTRY_STEP - listHeight);
            listScrollOffset = MathHelper.clamp(
                listScrollOffset - amount * 15.0,
                0.0, maxScroll
            );
            return true;
        }
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        // Если в режиме переименования — обрабатываем в поле rename
        if (editingConfigName != null) {
            return handleRenameKeyPress(keyCode);
        }

        if (!typing) return false;

        return switch (keyCode) {
            case 257 -> { // ENTER → загрузить (если существует) или сохранить новый
                String trimmed = inputText.trim();
                if (!trimmed.isEmpty()) {
                    boolean exists = cachedConfigs.stream().anyMatch(c -> c.name().equalsIgnoreCase(trimmed));
                    if (exists) {
                        loadConfig(trimmed);
                    } else {
                        saveCurrentConfig(trimmed);
                    }
                    inputText = "";
                    cursorPosition = 0;
                    xOffset = 0.0f;
                    typing = false;
                    refreshNow();
                }
                yield true;
            }
            case 259 -> { // BACKSPACE
                if (cursorPosition > 0) {
                    inputText = inputText.substring(0, cursorPosition - 1)
                              + inputText.substring(cursorPosition);
                    cursorPosition--;
                    updateXOffset(Fonts.getSize(12), inputText, cursorPosition);
                }
                yield true;
            }
            case 261 -> { // DELETE
                if (cursorPosition < inputText.length()) {
                    inputText = inputText.substring(0, cursorPosition)
                              + inputText.substring(cursorPosition + 1);
                    updateXOffset(Fonts.getSize(12), inputText, cursorPosition);
                }
                yield true;
            }
            case 263 -> { // LEFT
                if (cursorPosition > 0) cursorPosition--;
                yield true;
            }
            case 262 -> { // RIGHT
                if (cursorPosition < inputText.length()) cursorPosition++;
                yield true;
            }
            case 256 -> { // ESC
                typing = false;
                yield true;
            }
            default -> false;
        };
    }

    private boolean handleRenameKeyPress(int keyCode) {
        return switch (keyCode) {
            case 257 -> { // ENTER → подтвердить переименование
                confirmRename();
                yield true;
            }
            case 256 -> { // ESC → отменить
                cancelRename();
                yield true;
            }
            case 259 -> { // BACKSPACE
                if (editingCursorPosition > 0) {
                    editingText = editingText.substring(0, editingCursorPosition - 1)
                                + editingText.substring(editingCursorPosition);
                    editingCursorPosition--;
                    updateXOffset(Fonts.getSize(12), editingText, editingCursorPosition);
                }
                yield true;
            }
            case 261 -> { // DELETE
                if (editingCursorPosition < editingText.length()) {
                    editingText = editingText.substring(0, editingCursorPosition)
                                + editingText.substring(editingCursorPosition + 1);
                }
                yield true;
            }
            case 263 -> { // LEFT
                if (editingCursorPosition > 0) editingCursorPosition--;
                yield true;
            }
            case 262 -> { // RIGHT
                if (editingCursorPosition < editingText.length()) editingCursorPosition++;
                yield true;
            }
            default -> false;
        };
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (chr < 32) return false;

        if (editingConfigName != null) {
            // Ввод в поле переименования
            FontRenderer font = Fonts.getSize(12);
            float maxW = (width - PADDING * 2 - 8.0f) * 2.0f;
            if (font.getStringWidth(editingText) >= maxW) return true;
            editingText = editingText.substring(0, editingCursorPosition) + chr + editingText.substring(editingCursorPosition);
            editingCursorPosition++;
            updateXOffset(font, editingText, editingCursorPosition);
            return true;
        }

        if (!typing) return false;
        FontRenderer font = Fonts.getSize(12);
        float maxW = (width - PADDING * 2 - 8.0f) * 2.0f;
        if (font.getStringWidth(inputText) >= maxW) return true;
        inputText = inputText.substring(0, cursorPosition) + chr + inputText.substring(cursorPosition);
        cursorPosition++;
        updateXOffset(font, inputText, cursorPosition);
        return true;
    }

    // ═══════════════════════════════════════════════════════════════
    // Логика конфигов
    // ═══════════════════════════════════════════════════════════════

    /**
     * Загружает конфиг.
     */
    private void loadConfig(@NotNull String name) {
        if (configService == null) return;
        configService.loadConfig(name);
    }

    /**
     * Сохраняет текущие настройки под именем.
     */
    private void saveCurrentConfig(@NotNull String name) {
        if (configService == null) return;
        configService.saveConfig(name);
        // Добавляем анимацию появления
        Animation anim = Animations.decelerate(300);
        anim.setDirection(Direction.FORWARDS);
        cardAppearAnimations.put(name, anim);
        cardDisappearing.remove(name);
    }

    /**
     * Удаляет конфиг с анимацией.
     * Если удаляемый был активным — загружает следующий доступный.
     */
    private void removeConfig(@NotNull String name) {
        if (configService == null) return;

        boolean wasActive = configService.isActiveConfig(name);

        // Анимация исчезновения
        cardDisappearing.put(name, true);
        Animation anim = cardAppearAnimations.computeIfAbsent(name, k -> {
            Animation a = Animations.decelerate(300);
            a.setDirection(Direction.BACKWARDS);
            return a;
        });
        anim.setDirection(Direction.BACKWARDS);

        configService.deleteConfig(name);

        // Если удалили активный — загружаем следующий (1:1 оригинал)
        if (wasActive) {
            List<ClientConfig> remaining = configService.getConfigs();
            if (!remaining.isEmpty()) {
                loadConfig(remaining.get(0).name());
            }
        }

        refreshNow();
    }

    /** Начинает переименование конфига. */
    private void startRename(@NotNull String name) {
        editingConfigName   = name;
        editingText         = name;
        editingCursorPosition = name.length();
        editingXOffset      = 0.0f;
        typing = false;
    }

    /** Подтверждает переименование (1:1 оригинал: Files.move + fallback copy+delete). */
    private void confirmRename() {
        if (editingConfigName == null || configService == null) {
            cancelRename();
            return;
        }
        String newName = editingText.trim();
        if (!newName.isEmpty() && !newName.equals(editingConfigName)) {
            configService.renameConfig(editingConfigName, newName);
            refreshNow();
        }
        cancelRename();
    }

    /** Отменяет переименование. */
    private void cancelRename() {
        editingConfigName   = null;
        editingText         = "";
        editingCursorPosition = 0;
        editingXOffset      = 0.0f;
    }

    /**
     * Проверяет, можно ли удалить конфиг (нельзя удалить последний, 1:1 оригинал).
     */
    private static boolean canDeleteConfig(@NotNull List<ClientConfig> configs) {
        return configs.size() > 1;
    }

    // ═══════════════════════════════════════════════════════════════
    // Кэш и фильтрация
    // ═══════════════════════════════════════════════════════════════

    /** Обновляет кэш конфигов каждые REFRESH_INTERVAL_MS (1:1 оригинал). */
    private void refreshConfigsIfNeeded() {
        long now = System.currentTimeMillis();
        if (now - lastConfigRefresh >= REFRESH_INTERVAL_MS) {
            refreshNow();
        }
    }

    /** Принудительно обновляет кэш. */
    private void refreshNow() {
        if (configService != null) {
            cachedConfigs = new ArrayList<>(configService.getConfigs());
        }
        lastConfigRefresh = System.currentTimeMillis();
    }

    /** Возвращает отфильтрованный список конфигов. */
    @NotNull
    private List<ClientConfig> getFilteredConfigs() {
        if (inputText.isEmpty()) return cachedConfigs;
        String lower = inputText.toLowerCase();
        List<ClientConfig> result = new ArrayList<>();
        for (ClientConfig c : cachedConfigs) {
            if (c.name().toLowerCase().contains(lower)) {
                result.add(c);
            }
        }
        return result;
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты
    // ═══════════════════════════════════════════════════════════════

    private void updateXOffset(@NotNull FontRenderer font, @NotNull String text, int cursor) {
        float maxW = width - PADDING * 2 - 8.0f;
        float textW = font.getStringWidth(text.substring(0, cursor));
        if (textW - xOffset > maxW) {
            xOffset = textW - maxW;
        } else if (textW - xOffset < 0) {
            xOffset = Math.max(0.0f, textW);
        }
    }

    private static int getCursorPositionForX(@NotNull FontRenderer font,
            @NotNull String text, float targetX) {
        if (targetX <= 0) return 0;
        for (int i = 1; i <= text.length(); i++) {
            if (font.getStringWidth(text.substring(0, i)) >= targetX) {
                return i - 1;
            }
        }
        return text.length();
    }

    /**
     * Возвращает рекомендуемую высоту компонента (1:1 оригинал).
     */
    public float getComponentHeight() {
        int count = cachedConfigs.size();
        if (count == 0) {
            return Math.max(20.0f + 50.0f, MIN_CARD_HEIGHT);
        }
        float listH = Math.min(count * ENTRY_STEP, 120.0f);
        return Math.max(20.0f + listH + 10.0f, MIN_CARD_HEIGHT);
    }
}
