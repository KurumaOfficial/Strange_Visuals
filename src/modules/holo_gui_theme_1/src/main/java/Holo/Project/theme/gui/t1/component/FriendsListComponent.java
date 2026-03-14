/**
 * Список друзей — 1:1 порт оригинала {@code FriendsListComponent}.
 *
 * <h2>Функционал (1:1 оригинал):</h2>
 * <ul>
 *   <li>Поле ввода с автодополнением (fallback: только локальные друзья)</li>
 *   <li>Scrollable список с анимацией появления/исчезновения карточек (300ms)</li>
 *   <li>Добавление по Enter, удаление по иконке trash</li>
 *   <li>Плавный скролл (interpolation × 4.0, 1:1 оригинал)</li>
 *   <li>Scissor-обрезка списка и текста ввода</li>
 * </ul>
 *
 * <h3>Layout (1:1 оригинал):</h3>
 * <pre>
 *   y        → y+18  : Header (заголовок)
 *   y+27            : Input field, h=15 (inputY = y+HEADER+PADDING)
 *   y+46            : Instruction text
 *   y+65     → end  : Scrollable list (listHeight = height-74)
 * </pre>
 *
 * <h3>TODO (SERVER):</h3>
 * <ul>
 *   <li>Автодополнение через {@code mc.getNetworkHandler().getPlayerList()} — FALLBACK: только локальные друзья</li>
 *   <li>Онлайн-статус {@link Holo.Project.api.friend.Friend#online()} — всегда {@code false} в FALLBACK</li>
 * </ul>
 *
 * @author Kuruma (1:1 порт оригинала)
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.friend.Friend;
import Holo.Project.api.friend.FriendService;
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

public final class FriendsListComponent extends BaseComponent {

    // ── Константы (1:1 оригинал) ─────────────────────────────────────────────

    private static final float HEADER_HEIGHT        = 18.0f;
    private static final float INPUT_HEIGHT         = 15.0f;
    private static final float FRIEND_ENTRY_HEIGHT  = 14.0f;
    private static final float FRIEND_ENTRY_SPACING = 2.0f;
    /** Шаг между карточками = height + spacing (1:1: entryY = listStart + index*16) */
    private static final float ENTRY_STEP           = FRIEND_ENTRY_HEIGHT + FRIEND_ENTRY_SPACING; // 16
    private static final float PADDING              = 9.0f;
    private static final float MIN_CARD_HEIGHT      = 130.0f;
    private static final float ICON_SIZE            = 8.4f;

    // ── Сервис ───────────────────────────────────────────────────────────────

    @Nullable private FriendService friendService;

    // ── Состояние ────────────────────────────────────────────────────────────

    /** true — поле ввода имеет фокус (1:1: static boolean typing в оригинале) */
    private boolean typing         = false;
    private String  inputText      = "";
    private int     cursorPosition = 0;
    private long    lastClickTime  = 0L;
    /** Смещение текста для скролла ввода (длинный текст) */
    private float   xOffset        = 0.0f;

    // ── Анимации ─────────────────────────────────────────────────────────────

    @Nullable private Animation hoverAnimation;
    @Nullable private Animation typingAnimation;
    private final Map<String, Animation> cardAppearAnimations = new HashMap<>();
    private final Map<String, Boolean>   cardDisappearing     = new HashMap<>();

    // ── Скролл ───────────────────────────────────────────────────────────────

    private double listScrollOffset       = 0.0;
    private double smoothListScrollOffset = 0.0;

    // ── Setter-инъекция ───────────────────────────────────────────────────────

    public void setFriendService(@Nullable FriendService service) {
        this.friendService = service;
    }

    public boolean isTyping() {
        return typing;
    }

    /** Снимает фокус ввода (вызывается при переключении фокуса между компонентами). */
    public void stopTyping() {
        typing = false;
    }

    // ── Render ────────────────────────────────────────────────────────────────

    @Override
    public void render(@NotNull DrawContext context, int mouseX, int mouseY, float delta) {
        // 1:1 оригинал line 57: height пересчитывается в каждом кадре
        height = getComponentHeight();
        // Lazy init анимаций (1:1 оригинал: DecelerateAnimation 200ms)
        if (hoverAnimation  == null) hoverAnimation  = Animations.decelerate(200);
        if (typingAnimation == null) typingAnimation = Animations.decelerate(200, 0.3);

        boolean isHovered = GuiMath.isHovered(mouseX, mouseY, x, y, width, height);
        hoverAnimation.setDirection(isHovered ? Direction.FORWARDS : Direction.BACKWARDS);
        typingAnimation.setDirection(typing   ? Direction.FORWARDS : Direction.BACKWARDS);

        // Hover scale (1:1 оригинал: scale = 1.0 + (hoverAnim-1.0)*0.05, из центра компонента)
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
        String title = GuiLocalization.get("ui.friends_list");
        font14.drawCenteredString(context.getMatrices(), title, x + width / 2.0f, y + 7.0f, GuiColors.TEXT_COLOR);

        // 4. Input field
        renderInputField(context, mouseX, mouseY);

        // 5. Список друзей
        renderFriendsList(context, mouseX, mouseY);

        context.getMatrices().pop();
    }

    // ═══════════════════════════════════════════════════════════════
    // renderInputField
    // ═══════════════════════════════════════════════════════════════

    private void renderInputField(@NotNull DrawContext context, int mouseX, int mouseY) {
        FontRenderer font13 = Fonts.getSize(13);
        float inputY = y + HEADER_HEIGHT + PADDING; // y + 27 (1:1 оригинал)

        // 1:1 оригинал: getGuiRectColor(0.5 + typingAnim*0.3)
        float typingVal = (float) typingAnimation.getOutput();
        int inputBg = GuiColors.getGuiRectColor(0.5f + typingVal * 0.3f);
        // 1:1 оригинал: outline = getOutline() (всегда, не CLIENT_COLOR при typing)
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            x + PADDING, inputY, width - PADDING * 2, INPUT_HEIGHT,
            2.0f, 2.0f, 0.0f,
            inputBg,
            GuiColors.OUTLINE_COLOR
        );

        float textFieldX = x + PADDING + 3.0f;
        float textFieldY = inputY + 6.0f; // 1:1 оригинал: inputY + 6

        // Scissor для обрезки текста в поле
        ScissorStack.push(
            context,
            x + PADDING + 3.0f, inputY,
            width - PADDING * 2 - 6.0f, INPUT_HEIGHT
        );

        String displayText = inputText.isEmpty() && !typing
            ? GuiLocalization.get("ui.friends.placeholder")
            : inputText;
        int textColor = inputText.isEmpty() && !typing
            ? GuiColors.DESCRIPTION_COLOR
            : GuiColors.TEXT_COLOR;

        // Автодополнение (1:1 оригинал: INTER_DEFAULT, alpha=0.47)
        if (!inputText.isEmpty() && typing) {
            String suggestion = getSuggestion(inputText);
            if (suggestion != null) {
                String remaining = suggestion.substring(inputText.length());
                float textW = font13.getStringWidth(inputText);
                Fonts.getSize(13, Fonts.Type.INTER_DEFAULT).drawString(
                    context.getMatrices(), remaining,
                    textFieldX - xOffset + textW, textFieldY,
                    GuiColors.withAlpha(GuiColors.DESCRIPTION_COLOR, 0.47f)
                );
            }
        }

        font13.drawString(
            context.getMatrices(), displayText,
            textFieldX - xOffset, textFieldY,
            textColor
        );

        ScissorStack.pop(context);

        // Мигающий курсор (1:1 оригинал: w=0.5, h=9, y+2..y+11)
        if (typing && System.currentTimeMillis() % 1000L < 500L) {
            float cursorX = font13.getStringWidth(inputText.substring(0, cursorPosition));
            context.fill(
                (int) (textFieldX - xOffset + cursorX),
                (int) (inputY + 2.0f),
                (int) (textFieldX - xOffset + cursorX + 1.0f),
                (int) (inputY + 11.0f), // 1:1 оригинал: height=9
                GuiColors.TEXT_COLOR
            );
        }

        // Инструкция (1:1: 2 состояния, font10, drawCenteredString)
        FontRenderer font10 = Fonts.getSize(10);
        String instruction = inputText.isEmpty()
            ? GuiLocalization.get("ui.friends.instruction_empty")
            : GuiLocalization.get("ui.friends.instruction_add");
        font10.drawCenteredString(
            context.getMatrices(), instruction,
            x + width / 2.0f, inputY + INPUT_HEIGHT + 4.0f,
            GuiColors.DESCRIPTION_COLOR
        );
    }

    // ═══════════════════════════════════════════════════════════════
    // renderFriendsList
    // ═══════════════════════════════════════════════════════════════

    private void renderFriendsList(@NotNull DrawContext context, int mouseX, int mouseY) {
        if (friendService == null) return;

        // Плавный скролл (1:1 оригинал: interpolateSmooth factor=4.0)
        smoothListScrollOffset += (listScrollOffset - smoothListScrollOffset) / 4.0;

        List<Friend> friends = new ArrayList<>(friendService.getFriends());
        String searchText = inputText.toLowerCase();

        // listStartY = y + HEADER_HEIGHT + 15 + 18 + 14 = y + 65 (1:1 оригинал)
        float listStartY = y + HEADER_HEIGHT + 15.0f + 18.0f + 14.0f;
        float listHeight = height - 74.0f; // 1:1 оригинал
        if (listHeight <= 0) return;

        // Empty state (1:1 оригинал: emptyY = y+80 = listStartY+15)
        if (friends.isEmpty()) {
            float emptyY = listStartY + 15.0f;
            Fonts.getSize(12).drawCenteredString(
                context.getMatrices(),
                GuiLocalization.get("ui.friends.empty_title"),
                x + width / 2.0f, emptyY,
                GuiColors.DESCRIPTION_COLOR
            );
            Fonts.getSize(10).drawCenteredString(
                context.getMatrices(),
                GuiLocalization.get("ui.friends.empty_subtitle"),
                x + width / 2.0f, emptyY + 12.0f,
                GuiColors.withAlpha(GuiColors.DESCRIPTION_COLOR, 0.4f)
            );
            return;
        }

        // Фильтрация по поиску (1:1 оригинал: visibleIndex счётчик)
        List<Friend> visibleFriends = new ArrayList<>();
        if (searchText.isEmpty()) {
            visibleFriends.addAll(friends);
        } else {
            for (Friend f : friends) {
                if (f.username().toLowerCase().contains(searchText)) {
                    visibleFriends.add(f);
                }
            }
        }

        // Clamping scroll (1:1 оригинал)
        double maxScroll = Math.max(0.0, visibleFriends.size() * ENTRY_STEP - listHeight);
        listScrollOffset = MathHelper.clamp(listScrollOffset, 0.0, maxScroll);

        ScissorStack.push(
            context,
            x + PADDING, listStartY, width - PADDING * 2, listHeight
        );

        FontRenderer font12 = Fonts.getSize(12);
        float entryX = x + PADDING;
        float entryW = width - PADDING * 2;

        for (int i = 0; i < visibleFriends.size(); i++) {
            Friend friend = visibleFriends.get(i);
            String name = friend.username();

            // Lazy init анимации карточки (300ms, 1:1 оригинал)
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

            // Отсекаем невидимые
            if (entryY + FRIEND_ENTRY_HEIGHT < listStartY || entryY > listStartY + listHeight) continue;

            // Hover: только если курсор в зоне списка (1:1 оригинал: withinScrollableArea)
            boolean withinArea = mouseX >= x + PADDING && mouseX <= x + width - PADDING
                && mouseY >= listStartY && mouseY <= listStartY + listHeight;
            boolean entryHovered = withinArea
                && mouseY >= entryY && mouseY <= entryY + FRIEND_ENTRY_HEIGHT;

            // Scale-анимация появления (1:1: scale = 0.8 + anim*0.2, alpha = 255*anim)
            float scale = 0.8f + animVal * 0.2f;
            int   alpha = (int) (255 * animVal);

            float centerX = entryX + entryW / 2.0f;
            float centerY = entryY + FRIEND_ENTRY_HEIGHT / 2.0f;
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
                entryX, entryY, entryW, FRIEND_ENTRY_HEIGHT,
                2.0f, 2.0f, 0.0f,
                bgColor, cardOutline
            );

            // Имя (1:1: x+9+5, INTER_BOLD font12)
            font12.drawString(
                context.getMatrices(), name,
                entryX + 5.0f,
                entryY + (FRIEND_ENTRY_HEIGHT - 7.0f) / 2.0f,
                GuiColors.withAlpha(GuiColors.TEXT_COLOR, alpha)
            );

            // Иконка удаления (1:1: trash.png, цвет = hover→CLIENT, else→DESCRIPTION)
            float iconX = entryX + entryW - ICON_SIZE - 4.0f;
            float iconY = entryY + (FRIEND_ENTRY_HEIGHT - ICON_SIZE) / 2.0f;
            boolean trashHovered = withinArea
                && GuiMath.isHovered(mouseX, mouseY, iconX, iconY, ICON_SIZE + 4.0f, FRIEND_ENTRY_HEIGHT);
            int baseIconColor = trashHovered ? GuiColors.CLIENT_COLOR : GuiColors.DESCRIPTION_COLOR;
            GuiTextures.drawTintedTexture(
                context, GuiTextures.TRASH,
                (int) iconX, (int) iconY,
                (int) ICON_SIZE, (int) ICON_SIZE,
                GuiColors.withAlpha(baseIconColor, alpha)
            );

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

    // ═══════════════════════════════════════════════════════════════
    // Ввод мыши и клавиатуры
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        float inputY = y + HEADER_HEIGHT + PADDING;
        float inputX = x + PADDING;
        float inputW = width - PADDING * 2;

        // Клик по полю ввода → устанавливаем фокус
        if (GuiMath.isHovered(mouseX, mouseY, inputX, inputY, inputW, INPUT_HEIGHT)) {
            lastClickTime = System.currentTimeMillis();
            typing = true;
            // Позиционирование курсора по X клика (1:1 оригинал)
            FontRenderer font12 = Fonts.getSize(12);
            float clickX = (float) mouseX - (inputX + 4.0f) + xOffset;
            cursorPosition = getCursorPositionForX(font12, clickX);
            return true;
        }

        // Клик вне поля → снимаем фокус
        if (typing) {
            typing = false;
        }

        if (friendService == null) return false;

        // Клик по иконке удаления в списке
        float listStartY = y + HEADER_HEIGHT + 15.0f + 18.0f + 14.0f;
        float listHeight = height - 74.0f;
        if (GuiMath.isHovered(mouseX, mouseY, x, listStartY, width, listHeight)) {
            List<Friend> allFriends = friendService.getFriends();
            String searchText = inputText.toLowerCase();
            List<Friend> visibleFriends = new ArrayList<>();
            if (searchText.isEmpty()) {
                visibleFriends.addAll(allFriends);
            } else {
                for (Friend f : allFriends) {
                    if (f.username().toLowerCase().contains(searchText)) visibleFriends.add(f);
                }
            }
            float entryX = x + PADDING;
            float entryW = width - PADDING * 2;
            for (int i = 0; i < visibleFriends.size(); i++) {
                String name = visibleFriends.get(i).username();
                float entryY = listStartY + i * ENTRY_STEP - (float) smoothListScrollOffset;
                if (entryY + FRIEND_ENTRY_HEIGHT < listStartY || entryY > listStartY + listHeight) continue;
                float iconX = entryX + entryW - ICON_SIZE - 4.0f;
                float iconY = entryY + (FRIEND_ENTRY_HEIGHT - ICON_SIZE) / 2.0f;
                if (GuiMath.isHovered(mouseX, mouseY, iconX, iconY, ICON_SIZE + 4.0f, FRIEND_ENTRY_HEIGHT)) {
                    removeFriend(name);
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        float listStartY = y + HEADER_HEIGHT + 15.0f + 18.0f + 14.0f;
        float listHeight = height - 74.0f;
        if (GuiMath.isHovered(mouseX, mouseY, x, listStartY, width, listHeight)) {
            // 1:1 оригинал: используем видимый (отфильтрованный) счётчик для maxScroll
            int count = getVisibleFriendsCount();
            double maxScroll = Math.max(0.0, count * ENTRY_STEP - listHeight);
            listScrollOffset = MathHelper.clamp(
                listScrollOffset - amount * 15.0, // 1:1 оригинал: × 15
                0.0, maxScroll
            );
            return true;
        }
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!typing) return false;

        return switch (keyCode) {
            case 257 -> { // ENTER → добавить друга
                addFriend();
                yield true;
            }
            case 259 -> { // BACKSPACE
                if (cursorPosition > 0) {
                    inputText = inputText.substring(0, cursorPosition - 1)
                              + inputText.substring(cursorPosition);
                    cursorPosition--;
                    updateXOffset(Fonts.getSize(12));
                }
                yield true;
            }
            case 261 -> { // DELETE
                if (cursorPosition < inputText.length()) {
                    inputText = inputText.substring(0, cursorPosition)
                              + inputText.substring(cursorPosition + 1);
                    updateXOffset(Fonts.getSize(12));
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
            case 256 -> { // ESC → убрать фокус
                typing = false;
                yield true;
            }
            case 258 -> { // TAB → применить автодополнение
                String suggestion = getSuggestion(inputText);
                if (suggestion != null) {
                    inputText = suggestion;
                    cursorPosition = inputText.length();
                    updateXOffset(Fonts.getSize(12));
                }
                yield true;
            }
            default -> false;
        };
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (!typing) return false;
        if (chr < 32) return false;
        FontRenderer font = Fonts.getSize(12);
        float maxW = (width - PADDING * 2 - 8.0f) * 2.0f;
        if (font.getStringWidth(inputText) >= maxW) return true;
        inputText = inputText.substring(0, cursorPosition) + chr + inputText.substring(cursorPosition);
        cursorPosition++;
        updateXOffset(font);
        return true;
    }

    // ═══════════════════════════════════════════════════════════════
    // Логика
    // ═══════════════════════════════════════════════════════════════

    private void addFriend() {
        if (friendService == null) return;
        String name = inputText.trim();
        if (name.isEmpty()) return;
        if (!friendService.isFriend(name)) {
            friendService.addFriend(name);
            // Инициализируем анимацию появления
            Animation anim = Animations.decelerate(300);
            anim.setDirection(Direction.FORWARDS);
            cardAppearAnimations.put(name, anim);
            cardDisappearing.remove(name);
        }
        inputText = "";
        cursorPosition = 0;
        xOffset = 0.0f;
    }

    private void removeFriend(@NotNull String name) {
        if (friendService == null) return;
        // Запускаем анимацию исчезновения
        cardDisappearing.put(name, true);
        Animation anim = cardAppearAnimations.computeIfAbsent(name, k -> {
            Animation a = Animations.decelerate(300);
            a.setDirection(Direction.BACKWARDS);
            return a;
        });
        anim.setDirection(Direction.BACKWARDS);
        friendService.removeFriend(name);
    }

    /**
     * Возвращает предложение автодополнения.
     *
     * <p><b>TODO: SERVER</b> — в оригинале использует
     * {@code mc.getNetworkHandler().getPlayerList()} для tab-complete по всем игрокам сервера.
     * В FALLBACK используем только локальных друзей.</p>
     *
     * @param input текущий ввод
     * @return полное имя для подстановки или {@code null}
     */
    @Nullable
    private String getSuggestion(@NotNull String input) {
        if (input.isEmpty()) return null;
        String lower = input.toLowerCase();
        // TODO: SERVER — mc.getNetworkHandler().getPlayerList() for server tab-complete
        if (friendService != null) {
            for (Friend friend : friendService.getFriends()) {
                String name = friend.username();
                if (name.toLowerCase().startsWith(lower) && !name.equalsIgnoreCase(input)) {
                    return name;
                }
            }
        }
        return null;
    }

    /**
     * Обновляет xOffset чтобы курсор был виден (1:1 оригинал).
     */
    private void updateXOffset(@NotNull FontRenderer font) {
        float maxW = width - PADDING * 2 - 8.0f;
        float textW = font.getStringWidth(inputText.substring(0, cursorPosition));
        if (textW - xOffset > maxW) {
            xOffset = textW - maxW;
        } else if (textW - xOffset < 0) {
            xOffset = Math.max(0.0f, textW);
        }
    }

    /**
     * Вычисляет позицию курсора по X-позиции клика.
     */
    private int getCursorPositionForX(@NotNull FontRenderer font, float targetX) {
        if (targetX <= 0) return 0;
        for (int i = 1; i <= inputText.length(); i++) {
            if (font.getStringWidth(inputText.substring(0, i)) >= targetX) {
                return i - 1;
            }
        }
        return inputText.length();
    }

    /** Возвращает кол-во видимых (после фильтра) друзей (1:1 оригинал getScroll). */
    private int getVisibleFriendsCount() {
        if (friendService == null) return 0;
        if (inputText.isEmpty()) return friendService.getFriends().size();
        String lower = inputText.toLowerCase();
        int count = 0;
        for (Friend f : friendService.getFriends()) {
            if (f.username().toLowerCase().contains(lower)) count++;
        }
        return count;
    }

    private int getFriendsCount() {
        return friendService != null ? friendService.getFriends().size() : 0;
    }

    /**
     * Возвращает рекомендуемую высоту компонента (1:1 оригинал).
     *
     * @return высота в px, минимум {@value MIN_CARD_HEIGHT}
     */
    public float getComponentHeight() {
        int count = getFriendsCount();
        if (count == 0) {
            return Math.max(20.0f + 50.0f, MIN_CARD_HEIGHT);
        }
        float listH = Math.min(count * ENTRY_STEP, 120.0f);
        return Math.max(20.0f + listH + 10.0f, MIN_CARD_HEIGHT);
    }
}
