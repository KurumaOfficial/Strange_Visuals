/**
 * Основной экран главного меню Holo.
 *
 * <p>Элегантный минималистичный дизайн в стиле WeTTeA/Anthropic:</p>
 * <ul>
 *   <li>Тёплый кремовый фон с мягкими частицами</li>
 *   <li>Логотип "HOLO VISUALS" с тонким дизайном</li>
 *   <li>Кнопки с минималистичными рамками</li>
 *   <li>Информация о версии и дате</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.screen;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.event.EventBus;
import Holo.Project.api.event.events.MainMenuEvent;
import Holo.Project.api.service.GuiScreenService;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.mainmenu.component.MainMenuBackgroundRenderer;
import Holo.Project.mainmenu.component.MainMenuButtonWidget;
import Holo.Project.mainmenu.component.MainMenuLogoRenderer;
import Holo.Project.mainmenu.util.MainMenuColors;
import Holo.Project.mainmenu.util.MainMenuLayout;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public final class HoloMainMenuScreen extends Screen {

    private static final Logger LOGGER = LoggerFactory.getLogger("HoloMainMenu");

    private final ServiceRegistry services;
    private final EventBus eventBus;

    // Компоненты
    private MainMenuBackgroundRenderer background;
    private MainMenuLogoRenderer logo;
    private final List<MainMenuButtonWidget> buttons = new ArrayList<>();

    // Анимации
    @Nullable
    private Animation fadeInAnimation;
    @Nullable
    private AnimationFactory animationFactory;

    // Layout
    private MainMenuLayout layout;

    // Состояние
    private boolean initialized = false;

    public HoloMainMenuScreen(
        @NotNull ServiceRegistry services,
        @NotNull EventBus eventBus
    ) {
        super(Text.translatable("screen.holo_mainmenu.title"));
        this.services = services;
        this.eventBus = eventBus;
    }

    @Override
    protected void init() {
        super.init();

        // Получаем AnimationFactory
        animationFactory = services.get(AnimationFactory.class).orElse(null);

        // Создаём layout
        layout = new MainMenuLayout(width, height);

        // Инициализируем компоненты
        initComponents();

        // Запускаем fade-in
        if (animationFactory != null) {
            fadeInAnimation = animationFactory.decelerate(500);
            fadeInAnimation.forwards();
        }

        initialized = true;
        LOGGER.debug("HoloMainMenuScreen initialized ({}x{})", width, height);
    }

    private void initComponents() {
        // Фон
        background = new MainMenuBackgroundRenderer();

        // Логотип
        logo = new MainMenuLogoRenderer(
            layout.getLogoX(),
            layout.getLogoY()
        );

        // Кнопки
        buttons.clear();
        int y = layout.getButtonsStartY();
        int buttonWidth = layout.getButtonWidth();
        int buttonHeight = layout.getButtonHeight();
        int spacing = layout.getButtonSpacing();
        int centerX = layout.getCenterX();

        // Singleplayer
        buttons.add(createButton(
            centerX - buttonWidth / 2, y,
            buttonWidth, buttonHeight,
            tr("screen.holo_mainmenu.button.singleplayer"),
            this::openSingleplayer
        ));
        y += buttonHeight + spacing;

        // Multiplayer
        buttons.add(createButton(
            centerX - buttonWidth / 2, y,
            buttonWidth, buttonHeight,
            tr("screen.holo_mainmenu.button.multiplayer"),
            this::openMultiplayer
        ));
        y += buttonHeight + spacing;

        // Holo Settings
        buttons.add(createButton(
            centerX - buttonWidth / 2, y,
            buttonWidth, buttonHeight,
            tr("screen.holo_mainmenu.button.holo_settings"),
            this::openHoloSettings
        ));
        y += buttonHeight + spacing;

        // Options
        buttons.add(createButton(
            centerX - buttonWidth / 2, y,
            buttonWidth, buttonHeight,
            tr("screen.holo_mainmenu.button.options"),
            this::openOptions
        ));
        y += buttonHeight + spacing;

        // Quit
        buttons.add(createButton(
            centerX - buttonWidth / 2, y,
            buttonWidth, buttonHeight,
            tr("screen.holo_mainmenu.button.quit"),
            this::quitGame
        ));
    }

    private MainMenuButtonWidget createButton(
        int x, int y, int width, int height,
        String label, Runnable action
    ) {
        return new MainMenuButtonWidget(x, y, width, height, label, action, animationFactory);
    }

    // ═══════════════════════════════════════════════════════════════
    // Рендеринг
    // ═══════════════════════════════════════════════════════════════

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (!initialized) {
            // Пока не инициализированы — рисуем фон цветом чтобы не мелькало
            context.fill(0, 0, width, height, MainMenuColors.BACKGROUND_PRIMARY);
            super.render(context, mouseX, mouseY, delta);
            return;
        }

        // Рассчитываем alpha для fade-in
        float alpha = fadeInAnimation != null ? fadeInAnimation.getOutputFloat() : 1.0f;

        // 1. Фон
        background.render(context, width, height, delta, alpha);

        // 2. Логотип
        logo.render(context, client.textRenderer, delta, alpha);

        // 3. Декоративный разделитель перед кнопками
        renderDivider(context, alpha);

        // 4. Кнопки
        for (MainMenuButtonWidget button : buttons) {
            button.render(context, client.textRenderer, mouseX, mouseY, alpha);
        }

        // 5. Нижняя информационная панель
        renderFooter(context, alpha);
    }

    /**
     * Тонкий горизонтальный разделитель между логотипом и кнопками.
     */
    private void renderDivider(DrawContext context, float alpha) {
        int dividerY = layout.getDividerY();
        int lineWidth = layout.getButtonWidth() - 20;
        int lineX = layout.getCenterX() - lineWidth / 2;

        int color = MainMenuColors.withAlpha(MainMenuColors.DIVIDER, alpha);
        context.fill(lineX, dividerY, lineX + lineWidth, dividerY + 1, color);
    }

    /**
     * Нижняя панель с версией и информацией.
     */
    private void renderFooter(DrawContext context, float alpha) {
        int footerY = layout.getFooterY();

        // Версия Holo — справа
        String versionText = "Holo v4.0.0";
        int versionWidth = client.textRenderer.getWidth(versionText);
        int versionColor = MainMenuColors.withAlpha(MainMenuColors.TEXT_TERTIARY, alpha * 0.6f);
        context.drawText(
            client.textRenderer,
            versionText,
            width - versionWidth - 8,
            footerY,
            versionColor,
            false
        );

        // Minecraft версия — слева
        String mcVersion = "Minecraft 1.21.4";
        int mcColor = MainMenuColors.withAlpha(MainMenuColors.TEXT_TERTIARY, alpha * 0.4f);
        context.drawText(
            client.textRenderer,
            mcVersion,
            8,
            footerY,
            mcColor,
            false
        );

        // Разделительная линия над футером
        int lineColor = MainMenuColors.withAlpha(MainMenuColors.DIVIDER, alpha * 0.5f);
        context.fill(8, footerY - 6, width - 8, footerY - 5, lineColor);
    }

    @Override
    public void tick() {
        super.tick();

        if (background != null) background.tick();
        if (logo != null) logo.tick();
        for (MainMenuButtonWidget button : buttons) {
            button.tick();
        }
    }

    // ═══════════════════════════════════════════════════════════════
    // Обработка ввода
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (MainMenuButtonWidget btn : buttons) {
            if (btn.isMouseOver(mouseX, mouseY)) {
                btn.onClick();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void removed() {
        eventBus.publish(MainMenuEvent.Closed.INSTANCE);
        super.removed();
    }

    // ═══════════════════════════════════════════════════════════════
    // Действия кнопок
    // ═══════════════════════════════════════════════════════════════

    private void openSingleplayer() {
        client.setScreen(new SelectWorldScreen(this));
    }

    private void openMultiplayer() {
        client.setScreen(new MultiplayerScreen(this));
    }

    private void openHoloSettings() {
        services.get(GuiScreenService.class).ifPresentOrElse(
            guiService -> {
                Screen screen = guiService.createMainGuiScreen();
                if (screen != null) {
                    client.setScreen(screen);
                } else {
                    LOGGER.warn("GuiScreenService returned null. Opening placeholder HoloOptionsScreen instead.");
                    client.setScreen(new HoloOptionsScreen(this));
                }
            },
            () -> {
                LOGGER.warn("GuiScreenService is not available. Opening placeholder HoloOptionsScreen instead.");
                client.setScreen(new HoloOptionsScreen(this));
            }
        );
    }

    private void openOptions() {
        client.setScreen(new OptionsScreen(this, client.options));
    }

    private void quitGame() {
        client.scheduleStop();
    }

    // ═══════════════════════════════════════════════════════════════
    // Утилиты
    // ═══════════════════════════════════════════════════════════════

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    private static String tr(@NotNull String key) {
        return Text.translatable(key).getString();
    }
}