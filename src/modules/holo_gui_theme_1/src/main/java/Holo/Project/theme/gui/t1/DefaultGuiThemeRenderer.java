/**
 * Рендерер GUI Theme 1 (Default).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1;

import Holo.Project.api.activity.ActivityService;
import Holo.Project.api.config.ClientConfigService;
import Holo.Project.api.discord.DiscordService;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.friend.FriendService;
import Holo.Project.api.theme.ThemeColorService;
import Holo.Project.api.theme.ThemeType;
import Holo.Project.api.theme.gui.GuiDataSource;
import Holo.Project.api.theme.gui.GuiThemeContext;
import Holo.Project.api.theme.gui.GuiThemeRenderer;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.theme.gui.t1.component.BackgroundComponent;
import Holo.Project.theme.gui.t1.component.CategoryContainerComponent;
import Holo.Project.theme.gui.t1.component.CategoryController;
import Holo.Project.theme.gui.t1.component.HomeComponent;
import Holo.Project.theme.gui.t1.component.HomePageComponent;
import Holo.Project.theme.gui.t1.component.ModuleDescriptionComponent;
import Holo.Project.theme.gui.t1.component.ModuleListComponent;
import Holo.Project.theme.gui.t1.component.PersonalInfoPageComponent;
import Holo.Project.theme.gui.t1.component.SearchComponent;
import Holo.Project.theme.gui.t1.component.UserComponent;
import Holo.Project.theme.gui.t1.component.setting.MultiSelectSettingComponent;
import Holo.Project.theme.gui.t1.component.setting.SelectSettingComponent;
import Holo.Project.theme.gui.t1.model.GuiCategory;
import Holo.Project.theme.gui.t1.util.GuiColors;
import Holo.Project.theme.gui.t1.util.GuiMath;
import Holo.Project.theme.gui.t1.util.GuiSounds;
import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.theme.gui.t1.util.Animations;
import Holo.Project.rendering.util.ScissorStack;
import Holo.Project.theme.gui.t1.window.WindowManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class DefaultGuiThemeRenderer implements GuiThemeRenderer, CategoryController {

    private static final int MENU_WIDTH = 322;
    private static final int MENU_HEIGHT = 233;
    private static final int HEADER_HEIGHT = 25;
    /** Scissor X-offset контентной области (1:1 оригинал CategoryComponent: offsetX=33). */
    private static final float CONTENT_SCISSOR_X = 33.0f;
    /** Scissor Y-offset контентной области (1:1 оригинал CategoryComponent: offsetY=28). */
    private static final float CONTENT_SCISSOR_Y = 28.0f;

    /**
     * 1:1 оригинал: {@code lastConfigSaveTime} каждые 4000мс (P2).
     */
    private static final long AUTO_SAVE_INTERVAL_MS = 4000L;

    private final Animation openAnimation = Animations.linear(200);
    private final String themeId;

    private final List<GuiCategory> categories = new ArrayList<>();

    private final BackgroundComponent backgroundComponent;
    private final SearchComponent searchComponent;
    private final UserComponent userComponent;
    private final CategoryContainerComponent categoryContainerComponent;
    private final HomeComponent homeComponent;
    private final ModuleDescriptionComponent descriptionComponent;
    private final ModuleListComponent moduleListComponent;
    private final WindowManager windowManager = WindowManager.getInstance();

    // P2: page components для HOME и PERSONAL_INFO страниц
    private final HomePageComponent homePageComponent = new HomePageComponent();
    private final PersonalInfoPageComponent personalInfoPageComponent = new PersonalInfoPageComponent();

    // P2: авто-сохранение (4с) — 1:1 оригинал: lastConfigSaveTime
    private ClientConfigService clientConfigService;
    private long lastAutoSaveTime = 0L;

    // P2: Discord сервис — роль/статус/аватар для UserComponent
    private DiscordService discordService;

    private GuiCategory currentCategory = GuiCategory.VISUAL;

    private int x;
    private int y;
    private int customX = -1;
    private int customY = -1;

    private boolean dragging = false;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    private GuiDataSource dataSource;
    private int lastFeatureCount = -1;

    private boolean missingThemeColorService = false;
    private boolean loggedMissingThemeColorService = false;
    private boolean missingFeatureManagerService = false;
    private boolean loggedMissingFeatureManagerService = false;
    private boolean missingDiscordService = false;
    private boolean loggedMissingDiscordService = false;

    public DefaultGuiThemeRenderer(@NotNull String themeId) {
        this.themeId = Objects.requireNonNull(themeId, "themeId cannot be null");
        this.searchComponent = new SearchComponent(this);
        this.backgroundComponent = new BackgroundComponent();
        this.userComponent = new UserComponent(this);
        this.homeComponent = new HomeComponent(this);
        this.categoryContainerComponent = new CategoryContainerComponent(this, categories);
        this.descriptionComponent = new ModuleDescriptionComponent(null);
        this.moduleListComponent = new ModuleListComponent(null, this, searchComponent, descriptionComponent);
    }

    @Override
    public void onOpen(@NotNull GuiThemeContext context) {
        // 1:1 оригинал: SoundManager.playSound(OPEN_GUI, 1.0f, 1.0f) ✓ (Сессия 26)
        GuiSounds.openGui();
        openAnimation.setDirection(Direction.FORWARDS);
        openAnimation.reset();
        windowManager.setDescriptionComponent(descriptionComponent);
        rebuildCategories(context);
        resolveDataSource(context);
        resolvePageServices(context);
        syncThemeColors(context);
        refreshModules();
    }

    @Override
    public void onClose(@NotNull GuiThemeContext context) {
        // 1:1 оригинал: DefaultGuiStyle.onClose() — пустой метод, без звука.
        // CLOSE_GUI воспроизводится только при нажатии ESC через HoloGuiHostScreen.keyPressed(),
        // что обрабатывается самим Minecraft через super.keyPressed() → removed().
        openAnimation.setDirection(Direction.BACKWARDS);
        windowManager.setDescriptionComponent(null);
    }

    @Override
    public void tick(@NotNull GuiThemeContext context) {
        syncThemeColors(context);

        if (dataSource == null) {
            resolveDataSource(context);
        }

        if (dataSource != null) {
            int count = dataSource.features().size();
            if (count != lastFeatureCount) {
                refreshModules();
            }
        }

        // P2: авто-сохранение каждые 4с (если GUI открыто) — 1:1 оригинал: lastConfigSaveTime
        if (clientConfigService != null) {
            long now = System.currentTimeMillis();
            if (now - lastAutoSaveTime >= AUTO_SAVE_INTERVAL_MS) {
                lastAutoSaveTime = now;
                clientConfigService.autoSave();
            }
        }

        moduleListComponent.tick();
    }

    @Override
    public void render(@NotNull GuiThemeContext context, @NotNull RenderContext renderContext) {
        DrawContext drawContext = renderContext.drawContext();
        updatePosition(context);

        backgroundComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);
        userComponent.position(x + 257, y + 36).size(54, 16);
        searchComponent.position(x + 35, y + 5).size(17, 17);
        categoryContainerComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);
        homeComponent.position(x + 8, y + 5).size(17, 17);
        descriptionComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);
        moduleListComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);

        backgroundComponent.setSearchComponent(searchComponent);
        backgroundComponent.setTitle(currentCategory.displayName());

        float scale = openAnimation.getOutputFloat();
        drawContext.getMatrices().push();
        drawContext.getMatrices().translate(x + MENU_WIDTH / 2.0f, y + MENU_HEIGHT / 2.0f, 0.0f);
        drawContext.getMatrices().scale(scale, scale, 1.0f);
        drawContext.getMatrices().translate(-(x + MENU_WIDTH / 2.0f), -(y + MENU_HEIGHT / 2.0f), 0.0f);

        MinecraftClient client = renderContext.client();
        int mouseX = getScaledMouseX(client);
        int mouseY = getScaledMouseY(client);

        backgroundComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
        userComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
        searchComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
        categoryContainerComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
        homeComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());

        // Рендеринг специальных страниц (HOME / PERSONAL_INFO) или списка модулей
        // Scissor 1:1 оригинал CategoryComponent: push(x+33, y+28, width-33, height-29)
        GuiCategory currentCat = currentCategory;
        if (currentCat == GuiCategory.HOME) {
            ScissorStack.push(drawContext,
                    x + CONTENT_SCISSOR_X, y + CONTENT_SCISSOR_Y,
                    MENU_WIDTH - CONTENT_SCISSOR_X, MENU_HEIGHT - CONTENT_SCISSOR_Y - 1.0f);
            homePageComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);
            homePageComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
            ScissorStack.pop(drawContext);
        } else if (currentCat == GuiCategory.PERSONAL_INFO) {
            ScissorStack.push(drawContext,
                    x + CONTENT_SCISSOR_X, y + CONTENT_SCISSOR_Y,
                    MENU_WIDTH - CONTENT_SCISSOR_X, MENU_HEIGHT - CONTENT_SCISSOR_Y - 1.0f);
            personalInfoPageComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);
            personalInfoPageComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
            ScissorStack.pop(drawContext);
            // Tooltip рендерится ПОСЛЕ scissor.pop() — может выходить за область
            // 1:1 оригинал: renderStatsTooltips() после scissorManager.pop()
            // Перенесено ПОСЛЕ матрицы scale (см. ниже, после getMatrices().pop())
        } else {
            moduleListComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
        }

        windowManager.render(drawContext, mouseX, mouseY, renderContext.tickDelta());

        drawContext.getMatrices().pop();

        if (dragging) {
            int radius = 3;
            float mouseDragX = (float) (mouseX + dragOffsetX);
            float mouseDragY = (float) (mouseY + dragOffsetY);
            int screenWidth = context.screenWidth();
            int screenHeight = context.screenHeight();

            if (Math.abs(mouseDragX - (screenWidth - MENU_WIDTH) / 2.0f) <= radius) {
                drawContext.fill(screenWidth / 2 - 1, 0, screenWidth / 2 + 1, screenHeight, GuiColors.withAlpha(GuiColors.TEXT_COLOR, 0.5f));
            }
            if (Math.abs(mouseDragY - (screenHeight - MENU_HEIGHT) / 2.0f) <= radius) {
                drawContext.fill(0, screenHeight / 2 - 1, screenWidth, screenHeight / 2 + 1, GuiColors.withAlpha(GuiColors.TEXT_COLOR, 0.5f));
            }
        }

        // PERSONAL_INFO: tooltip рендерится ПОСЛЕ scale pop (1:1 оригинал: renderStatsTooltips после scissorManager.pop)
        if (currentCategory == GuiCategory.PERSONAL_INFO) {
            personalInfoPageComponent.renderTooltip(drawContext, mouseX, mouseY);
        }

        descriptionComponent.render(drawContext, mouseX, mouseY, renderContext.tickDelta());

        if (missingThemeColorService) {
            drawContext.drawText(
                renderContext.client().textRenderer,
                "MISSING: ThemeColorService",
                x + 6,
                y + 6,
                0xFFFF4D4D,
                false
            );
        }

        if (missingFeatureManagerService) {
            drawContext.drawText(
                renderContext.client().textRenderer,
                "MISSING: FeatureManagerService",
                x + 6,
                y + 26,
                0xFFFF4D4D,
                false
            );
        }

        if (missingDiscordService) {
            drawContext.drawText(
                renderContext.client().textRenderer,
                "MISSING: DiscordService",
                x + 6,
                y + 16,
                0xFFFFB84D,
                false
            );
        }
    }

    @Override
    public boolean mouseClicked(@NotNull GuiThemeContext context, double mouseX, double mouseY, int button) {
        // Приоритет: WindowManager -> компоненты
        if (windowManager.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        if (button == 0 && GuiMath.isHovered(mouseX, mouseY, x, y, MENU_WIDTH, HEADER_HEIGHT)) {
            boolean clickedOnComponent = false;
            if (searchComponent.mouseClicked(mouseX, mouseY, button)) {
                clickedOnComponent = true;
            } else if (homeComponent.mouseClicked(mouseX, mouseY, button)) {
                clickedOnComponent = true;
            } else if (userComponent.mouseClicked(mouseX, mouseY, button)) {
                clickedOnComponent = true;
            }

            if (!clickedOnComponent) {
                dragging = true;
                dragOffsetX = (int) (x - mouseX);
                dragOffsetY = (int) (y - mouseY);
                return true;
            }
        }

        if (searchComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (homeComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (userComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (categoryContainerComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        // Forward clicks to page components
        // HOME: FriendsListComponent + ConfigManagerComponent ✓ (Сессия 24/25)
        // PERSONAL_INFO: ActivityCalendarComponent (hover только, кликов нет)
        if (currentCategory == GuiCategory.HOME && homePageComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (currentCategory == GuiCategory.PERSONAL_INFO && personalInfoPageComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        // Список модулей — только для категорий, не являющихся специальными страницами
        if (currentCategory != GuiCategory.HOME
                && currentCategory != GuiCategory.PERSONAL_INFO
                && moduleListComponent.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }

        // 1:1 с оригиналом DefaultGuiStyle.mouseClicked():
        // Закрываем открытые Select/MultiSelect dropdowns при клике в пустое место
        // (вызывается только если ни один компонент не обработал клик)
        SelectSettingComponent.handleGlobalClick(mouseX, mouseY);
        MultiSelectSettingComponent.handleGlobalClick(mouseX, mouseY);

        return false;
    }

    @Override
    public boolean mouseReleased(@NotNull GuiThemeContext context, double mouseX, double mouseY, int button) {
        if (dragging && button == 0) {
            dragging = false;
            return true;
        }

        if (windowManager.mouseReleased(mouseX, mouseY, button)) {
            return true;
        }

        return moduleListComponent.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(
        @NotNull GuiThemeContext context,
        double mouseX,
        double mouseY,
        int button,
        double deltaX,
        double deltaY
    ) {
        if (dragging) {
            float mouseDragX = (float) (mouseX + dragOffsetX);
            float mouseDragY = (float) (mouseY + dragOffsetY);
            int windowWidth = context.screenWidth();
            int windowHeight = context.screenHeight();

            customX = (int) Math.max(0.0f, Math.min(mouseDragX, windowWidth - MENU_WIDTH));
            customY = (int) Math.max(0.0f, Math.min(mouseDragY, windowHeight - MENU_HEIGHT));

            int radius = 3;
            if (Math.abs(mouseDragX - (windowWidth - MENU_WIDTH) / 2.0f) <= radius) {
                customX = (windowWidth - MENU_WIDTH) / 2;
            }
            if (Math.abs(mouseDragY - (windowHeight - MENU_HEIGHT) / 2.0f) <= radius) {
                customY = (windowHeight - MENU_HEIGHT) / 2;
            }
            return true;
        }

        if (windowManager.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
            return true;
        }

        return moduleListComponent.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseScrolled(
        @NotNull GuiThemeContext context,
        double mouseX,
        double mouseY,
        double horizontalAmount,
        double verticalAmount
    ) {
        if (windowManager.mouseScrolled(mouseX, mouseY, verticalAmount)) {
            return true;
        }
        // Forward scroll to page components
        // HOME: FriendsListComponent scroll ✓ (Сессия 24)
        // PERSONAL_INFO: ActivityCalendarComponent (52-week grid, scroll не нужен)
        if (currentCategory == GuiCategory.HOME) {
            return homePageComponent.mouseScrolled(mouseX, mouseY, verticalAmount);
        }
        if (currentCategory == GuiCategory.PERSONAL_INFO) {
            return personalInfoPageComponent.mouseScrolled(mouseX, mouseY, verticalAmount);
        }
        return moduleListComponent.mouseScrolled(mouseX, mouseY, verticalAmount);
    }

    @Override
    public boolean keyPressed(@NotNull GuiThemeContext context, int keyCode, int scanCode, int modifiers) {
        if (windowManager.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }
        if (searchComponent.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }
        // Forward key events to HOME page (FriendsListComponent + ConfigManagerComponent input)
        if (currentCategory == GuiCategory.HOME
                && homePageComponent.keyPressed(keyCode, scanCode, modifiers)) {
            return true;
        }
        return moduleListComponent.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean keyReleased(@NotNull GuiThemeContext context, int keyCode, int scanCode, int modifiers) {
        if (windowManager.keyReleased(keyCode, scanCode, modifiers)) {
            return true;
        }
        return moduleListComponent.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(@NotNull GuiThemeContext context, char chr, int modifiers) {
        if (windowManager.charTyped(chr, modifiers)) {
            return true;
        }
        if (searchComponent.charTyped(chr, modifiers)) {
            return true;
        }
        // Forward char events to HOME page (FriendsListComponent + ConfigManagerComponent input)
        if (currentCategory == GuiCategory.HOME
                && homePageComponent.charTyped(chr, modifiers)) {
            return true;
        }
        return moduleListComponent.charTyped(chr, modifiers);
    }

    @Override
    public GuiCategory currentCategory() {
        return currentCategory;
    }

    @Override
    public void setCategory(GuiCategory category) {
        if (category != null) {
            currentCategory = category;
        }
    }

    @Override
    public boolean isMenuDragging() {
        return dragging;
    }

    @Override
    public float menuX() {
        return x;
    }

    @Override
    public float menuY() {
        return y;
    }

    @Override
    public float menuWidth() {
        return MENU_WIDTH;
    }

    @Override
    public float menuHeight() {
        return MENU_HEIGHT;
    }

    private void updatePosition(GuiThemeContext context) {
        if (customX != -1 && customY != -1) {
            x = customX;
            y = customY;
        } else {
            x = context.screenWidth() / 2 - MENU_WIDTH / 2;
            y = context.screenHeight() / 2 - MENU_HEIGHT / 2;
        }
    }

    private void resolveDataSource(GuiThemeContext context) {
        if (dataSource == null) {
            dataSource = context.services().get(GuiDataSource.class).orElse(null);
            descriptionComponent.setDataSource(dataSource);
            moduleListComponent.setDataSource(dataSource);
            searchComponent.setDataSource(dataSource);
            descriptionComponent.setHoveredFeature(null);
        }

        if (dataSource != null) {
            descriptionComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);
            moduleListComponent.position(x, y).size(MENU_WIDTH, MENU_HEIGHT);
        }
    }

    /**
     * P2: resolves Activity/Friend/ClientConfig/Discord services and injects them into page components.
     * Called in onOpen() (and lazy in tick() if needed).
     */
    private void resolvePageServices(GuiThemeContext context) {
        ActivityService activityService = context.services().get(ActivityService.class).orElse(null);
        FriendService friendService = context.services().get(FriendService.class).orElse(null);
        FeatureManagerService featureManagerService =
            context.services().get(FeatureManagerService.class).orElse(null);
        clientConfigService = context.services().get(ClientConfigService.class).orElse(null);

        // ActivityCalendar на HOME отсутствует (1:1 оригинал) — только friends/configs
        homePageComponent.setFriendService(friendService);
        homePageComponent.setConfigService(clientConfigService);
        moduleListComponent.setFeatureManagerService(featureManagerService);
        missingFeatureManagerService = featureManagerService == null;
        if (missingFeatureManagerService && !loggedMissingFeatureManagerService) {
            loggedMissingFeatureManagerService = true;
            HoloLogger.error("FeatureManagerService not registered. GUI Theme 1 cannot toggle features safely.");
        }

        personalInfoPageComponent.setActivityService(activityService);

        // P2: Discord service — inject в UserComponent (роль/статус/аватар)
        discordService = context.services().get(DiscordService.class).orElse(null);
        userComponent.setDiscordService(discordService);
        missingDiscordService = discordService == null;
        if (missingDiscordService && !loggedMissingDiscordService) {
            loggedMissingDiscordService = true;
            HoloLogger.warn("DiscordService not registered. GUI Theme 1 switches UserComponent to visible degraded mode.");
        }
    }

    private void refreshModules() {
        if (dataSource == null) {
            return;
        }
        moduleListComponent.refresh();
        lastFeatureCount = dataSource.features().size();
    }

    private void rebuildCategories(GuiThemeContext context) {
        categories.clear();
        categories.add(GuiCategory.VISUAL);
        categories.add(GuiCategory.RENDER);
        categories.add(GuiCategory.COMBAT);
        categories.add(GuiCategory.MOVEMENT);
        categories.add(GuiCategory.CLIENT);
        categories.add(GuiCategory.OTHER);
        categories.add(GuiCategory.HOME);
        categories.add(GuiCategory.PERSONAL_INFO);
        categories.add(GuiCategory.SEARCH);
    }

    private void syncThemeColors(@NotNull GuiThemeContext context) {
        ThemeColorService service = context.services().get(ThemeColorService.class).orElse(null);
        if (service == null) {
            if (!missingThemeColorService) {
                GuiColors.resetDefaults();
            }
            missingThemeColorService = true;
            if (!loggedMissingThemeColorService) {
                loggedMissingThemeColorService = true;
                HoloLogger.error("ThemeColorService not registered. GUI Theme 1 uses default colors.");
            }
            return;
        }

        missingThemeColorService = false;
        GuiColors.applyPalette(service.getPalette(ThemeType.GUI, themeId));
        GuiColors.setClientColor(service.getClientColor(ThemeType.GUI, themeId));
    }

    private static int getScaledMouseX(MinecraftClient client) {
        double mouseX = client.mouse.getX();
        return (int) (mouseX * client.getWindow().getScaledWidth() / client.getWindow().getWidth());
    }

    private static int getScaledMouseY(MinecraftClient client) {
        double mouseY = client.mouse.getY();
        return (int) (mouseY * client.getWindow().getScaledHeight() / client.getWindow().getHeight());
    }
}
