/**
 * Компонент пользователя (кнопка профиля) — 1:1 порт оригинала.
 *
 * <p>Функционал (1:1 оригинал UserComponent):
 * <ul>
 *   <li>Hover-масштабирование (1.0→1.15) через DecelerateAnimation 200ms</li>
 *   <li>Плавная select-анимация (alpha fade + двойной rectangle с clientColor)</li>
 *   <li>Скруглённый прямоугольник (ShapeRenderer: round=4, thickness=2, softness=0.5)</li>
 *   <li>Иконка user (аватар Discord если {@link Holo.Project.api.discord.DiscordService#getAvatarTexture()} != null, иначе статичная иконка USER)</li>
 *   <li>Индикатор статуса (зелёный/серый кружок — 1:1 оригинал: 2 вложенных drawCircle; цвет = {@link Holo.Project.api.discord.DiscordService#isOnline()})</li>
 *   <li>Username с scissor-обрезкой</li>
 *   <li>Роль (анимированный градиент darker→brighter CLIENT_COLOR — из {@link Holo.Project.api.discord.DiscordService#getRole()})</li>
 *   <li>Звук смены категории</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.discord.DiscordService;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.rendering.util.ShapeRenderer;
import Holo.Project.theme.gui.t1.model.GuiCategory;
import Holo.Project.theme.gui.t1.resources.GuiTextures;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.rendering.util.ScissorStack;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class UserComponent extends BaseComponent {

    // ── Константы 1:1 из оригинала ──
    private static final float BOX_OFFSET_X = 5.0f;
    private static final float BOX_OFFSET_Y = -30.0f;
    private static final float BOX_WIDTH    = 54.0f;
    private static final float BOX_HEIGHT   = 16.0f;
    private static final float ROUND        = 4.0f;
    private static final float THICKNESS    = 2.0f;
    private static final float SOFTNESS     = 0.5f;

    // ── Discord status indicator colors (1:1 оригинал: online=0xFF26C68C зелёный) ──
    private static final int STATUS_ONLINE  = 0xFF26C68C;  // зелёный, Discord Online (1:1 оригинал: -14236020)
    private static final int STATUS_OFFLINE = 0xFF747F8D;  // серый, Discord Offline

    // ── Зависимости ──
    private final CategoryController categoryController;

    // ── Анимации (1:1 оригинал: DecelerateAnimation, таблица 13.4) ──
    // hover: 200ms (Hover scale), select: 300ms (Selection color)
    private Animation hoverAnimation;   // lazy: Animations.decelerate(200)
    private Animation selectAnimation;  // lazy: Animations.decelerate(300)

    // ── Кеш username ──
    private String cachedUsername = "";

    // ── Discord service (P2 · инжектируется из DefaultGuiThemeRenderer) ──
    @Nullable
    private DiscordService discordService;

    public UserComponent(CategoryController categoryController) {
        this.categoryController = categoryController;
    }

    /**
     * Инжектирует Discord сервис (P2).
     *
    * <p>Вызывается из {@link Holo.Project.theme.gui.t1.DefaultGuiThemeRenderer} в {@code onOpen}.
    * При {@code null} компонент переходит в явно деградированный режим
    * (offline state + fallback role label).</p>
     *
     * @param service Discord сервис; {@code null} если недоступен
     */
    public void setDiscordService(@Nullable DiscordService service) {
        this.discordService = service;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        boolean isUserCategory = categoryController.currentCategory() == GuiCategory.PERSONAL_INFO;

        float boxX = x + BOX_OFFSET_X;
        float boxY = y + BOX_OFFSET_Y;

        boolean isHovered = GuiMath.isHovered(mouseX, mouseY, boxX, boxY, BOX_WIDTH, BOX_HEIGHT);

        // Ленивая инициализация (1:1 оригинал: DecelerateAnimation, таблица 13.4)
        if (hoverAnimation  == null) hoverAnimation  = Animations.decelerate(200);
        if (selectAnimation == null) selectAnimation = Animations.decelerate(300);

        // ── Обновление анимаций (1:1) ──
        hoverAnimation.setDirection(isHovered
            ? Direction.FORWARDS
            : Direction.BACKWARDS);
        selectAnimation.setDirection(isUserCategory
            ? Direction.FORWARDS
            : Direction.BACKWARDS);

        // 1:1 оригинал: hoverScale = 1.0 + hoverAnimation.getOutput() (max +15%)
        float hoverScale     = 1.0f + hoverAnimation.getOutputFloat() * 0.15f;
        float selectProgress = selectAnimation.getOutputFloat();

        // Scale от центра (1:1 оригинал: MathUtil.scale(matrix, centerX, centerY, hoverScale, ...))
        float centerX = boxX + BOX_WIDTH  / 2.0f;
        float centerY = boxY + BOX_HEIGHT / 2.0f;
        context.getMatrices().push();
        context.getMatrices().translate(centerX, centerY, 0.0f);
        context.getMatrices().scale(hoverScale, hoverScale, 1.0f);
        context.getMatrices().translate(-centerX, -centerY, 0.0f);

        // ── Основной rectangle (1:1: round=4, thickness=2, softness=0.5) ──
        ShapeRenderer.drawRoundedRectOutline(
            context.getMatrices(),
            boxX, boxY, BOX_WIDTH, BOX_HEIGHT,
            ROUND, THICKNESS, SOFTNESS,
            GuiColors.getGuiRectColor(0.5f),
            GuiColors.OUTLINE_COLOR
        );

        // ── Двойной rectangle при select (1:1 оригинал) ──
        // Оригинал: if (anim != 0) rectangle(outlineColor=clientColor(anim), color=guiRectColor2(anim/2))
        if (selectProgress > 0.0f) {
            int clientColorWithAlpha = GuiColors.withAlpha(GuiColors.CLIENT_COLOR, selectProgress);
            int rectColor2WithAlpha  = GuiColors.withAlpha(GuiColors.GUI_RECT_COLOR_2, selectProgress / 2.0f);
            ShapeRenderer.drawRoundedRectOutline(
                context.getMatrices(),
                boxX, boxY, BOX_WIDTH, BOX_HEIGHT,
                ROUND, THICKNESS, SOFTNESS,
                rectColor2WithAlpha,
                clientColorWithAlpha
            );
        }

        // ── Иконка (аватар Discord если есть, иначе статичный USER) ──
        // 1:1 оригинал: Render2DUtil.drawTexture(context, discord.getAvatarId(), x+8, y-27, 10, 5, 0, 10, 14, guiRectColor(1.0))
        // Стаб: discordService.getAvatarTexture() == null → GuiTextures.USER (до подключения Discord SDK)
        Identifier avatarTex = discordService != null ? discordService.getAvatarTexture() : null;
        Identifier iconTex   = avatarTex != null ? avatarTex : GuiTextures.USER;
        context.drawTexture(
            RenderLayer::getGuiTextured,
            iconTex,
            (int) (boxX + 3.0f),
            (int) (boxY + 3.0f),
            0.0f,
            0.0f,
            10,
            10,
            10,
            10
        );

        // ── Индикатор статуса (2 вложенных кружка) ──
        // 1:1 оригинал: drawCircle(x+15, y-20.5, 3.5, guiRectColor(1.0)) + drawCircle(x+15.75, y-19.75, 2.0, -14236020)
        // Цвет: online=0xFF26C68C (зелёный), offline=0xFF747F8D (серый Discord)
        boolean online = discordService != null && discordService.isOnline();
        int statusColor = online ? STATUS_ONLINE : STATUS_OFFLINE;
        ShapeRenderer.drawRoundedRect(       // внешний кружок (фон): cx=boxX+10, cy=boxY+9.5, r=3.5
            context.getMatrices(),
            boxX + 6.5f, boxY + 6.0f, 7.0f, 7.0f, 3.5f,
            GuiColors.getGuiRectColor(1.0f)
        );
        ShapeRenderer.drawRoundedRect(       // внутренний кружок: cx=boxX+10.75, cy=boxY+10.25, r=2.0
            context.getMatrices(),
            boxX + 8.75f, boxY + 8.25f, 4.0f, 4.0f, 2.0f,
            statusColor
        );

        // ── Scissor для текста (1:1 оригинал: scissor.push(53×15)) ──
        ScissorStack.push(context, boxX + 0.5f, boxY + 0.5f, 53.0f, 15.0f);

        // ── Username ──
        MinecraftClient client = MinecraftClient.getInstance();
        FontRenderer font = Fonts.getSize(8);
        String username = client.player != null
            ? client.player.getName().getString()
            : client.getSession().getUsername();
        if (!username.equals(cachedUsername)) {
            cachedUsername = username;
        }

        // 1:1 оригинал: textColor = isUserCategory ? clientColor : descriptionColor
        int textColor = isUserCategory ? GuiColors.CLIENT_COLOR : GuiColors.DESCRIPTION_COLOR;
        // 1:1 оригинал: username — INTER_BOLD font, y = boxY+6.0f (= this.x+20, this.y-24)
        Fonts.getSize(8, Fonts.Type.INTER_BOLD).drawString(context.getMatrices(), cachedUsername, boxX + 15.0f, boxY + 6.0f, textColor);

        // ── Роль (анимированный градиент) ──
        // 1:1 оригинал: Fonts.getSize(8).drawAnimatedGradientString(...)
        String role = discordService != null ? discordService.getRole() : "No Discord";
        int roleColorStart  = GuiColors.darker(GuiColors.CLIENT_COLOR, 0.7f);
        int roleColorEnd    = GuiColors.brighter(GuiColors.CLIENT_COLOR, 1.4f);
        font.drawAnimatedGradientString(
            context.getMatrices(),
            role,
            boxX + 15.0f, boxY + 11.0f,
            roleColorStart, roleColorEnd
        );

        ScissorStack.pop(context);

        context.getMatrices().pop();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        float boxX = x + BOX_OFFSET_X;
        float boxY = y + BOX_OFFSET_Y;

        if (GuiMath.isHovered(mouseX, mouseY, boxX, boxY, BOX_WIDTH, BOX_HEIGHT) && button == 0) {
            // 1:1 оригинал: звук только при смене категории
            if (categoryController.currentCategory() != GuiCategory.PERSONAL_INFO) {
                GuiSounds.changeCategory();
            }
            categoryController.setCategory(GuiCategory.PERSONAL_INFO);
            return true;
        }
        return false;
    }
}
