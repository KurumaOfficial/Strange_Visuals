/**
 * Универсальный хост-экран для рендеринга активной GUI темы.
 *
 * <p>Этот экран НЕ привязан к конкретной теме (Dev GUI, Theme 1 и т.д.).
 * Он рендерит ту тему, которая сейчас активна в ThemeManager.</p>
 *
 * <h2>Архитектурная роль:</h2>
 * <ul>
 *   <li>Единый Screen для всех GUI тем</li>
 *   <li>Делегирует рендеринг активному GuiThemeRenderer</li>
 *   <li>При смене темы на лету — плавно переключает renderer</li>
 * </ul>
 *
 * <h2>Отличие от DevMenuHostScreen:</h2>
 * <p>DevMenuHostScreen был в holo_dev_gui и использовался только когда
 * dev-модуль загружен. HoloGuiHostScreen находится в holo_core и работает
 * ВСЕГДА, независимо от наличия dev-модуля.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.gui;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.event.EventBus;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.theme.gui.GuiThemeContext;
import Holo.Project.api.theme.gui.GuiThemeRenderer;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;

public final class HoloGuiHostScreen extends Screen {

    /** Маркер для идентификации Holo GUI экранов */
    public static final String HOLO_GUI_MARKER = "holo_gui_host";

    @Nullable
    private ServiceRegistry services;

    @Nullable
    private EventBus eventBus;

    @Nullable
    private GuiThemeRenderer renderer;

    @Nullable
    private String activeThemeId;

    public HoloGuiHostScreen() {
        super(Text.literal("Holo GUI"));
    }

    /**
     * Возвращает маркер для идентификации этого экрана.
     *
     * <p>Используется GuiScreenService для проверки isHoloGuiScreen().</p>
     *
     * @return маркер
     */
    public String getMarker() {
        return HOLO_GUI_MARKER;
    }

    @Override
    protected void init() {
        super.init();
        ensureRenderer();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (!ensureRenderer()) {
            // Fallback: показываем сообщение об ошибке
            renderFallback(context, mouseX, mouseY, delta);
            return;
        }

        GuiThemeContext guiContext = createGuiThemeContext();
        RenderContext renderContext = createRenderContext(context, delta);
        if (guiContext == null || renderContext == null || renderer == null) {
            renderFallback(context, mouseX, mouseY, delta);
            return;
        }

        renderer.render(guiContext, renderContext);

        // Рендерим перетаскиваемые HUD-элементы ПОВЕРХ GUI (z-order fix).
        // 1:1 с оригиналом: ChatScreenMixin.render() рендерил dragging-элемент поверх ChatScreen.
        if (resolveCoreServices() && services != null) {
            services.get(HudManagerService.class)
                .ifPresent(hm -> hm.renderDraggingOverlay(context, delta));
        }
    }

    /**
     * Рендерит fallback экран, если тема недоступна.
     */
    private void renderFallback(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        if (client == null) return;

        // Полупрозрачный фон
        context.fill(0, 0, width, height, 0x80000000);

        // Сообщение об ошибке
        String message = "§cHolo GUI: No theme available";
        String subMessage = "§7Check that at least one GUI theme module is loaded";

        int messageWidth = client.textRenderer.getWidth(message);
        int subWidth = client.textRenderer.getWidth(subMessage);

        context.drawText(
            client.textRenderer,
            message,
            (width - messageWidth) / 2,
            height / 2 - 10,
            0xFFFFFF,
            true
        );

        context.drawText(
            client.textRenderer,
            subMessage,
            (width - subWidth) / 2,
            height / 2 + 5,
            0xAAAAAA,
            true
        );
    }

    @Override
    public void tick() {
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null) {
                renderer.tick(guiContext);
            }
        }
        super.tick();
    }

    @Override
    public void removed() {
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null) {
                renderer.onClose(guiContext);
            }
        }
        renderer = null;
        activeThemeId = null;
        super.removed();
    }

    @Override
    public boolean shouldPause() {
        // 1:1 с оригиналом: StyledMenuScreen.shouldPause() = false.
        // Игра НЕ паузится при открытом Holo GUI — InGameHud.render() продолжает стрелять,
        // RenderHudEvent файрит, позиции HUD-элементов обновляются во время drag.
        return false;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Передаём клик в HudManager для drag HUD-элементов.
        // 1:1 с оригиналом: DefaultGuiStyle/MenuScreen форвардит mouseClicked в draggables.
        if (resolveCoreServices() && services != null) {
            services.get(HudManagerService.class)
                .ifPresent(hm -> hm.handleMouseClicked(mouseX, mouseY, button));
        }
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null && renderer.mouseClicked(guiContext, mouseX, mouseY, button)) {
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        // Передаём release в HudManager для завершения drag.
        if (resolveCoreServices() && services != null) {
            services.get(HudManagerService.class)
                .ifPresent(hm -> hm.handleMouseReleased(mouseX, mouseY, button));
        }
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null && renderer.mouseReleased(guiContext, mouseX, mouseY, button)) {
                return true;
            }
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null && renderer.mouseDragged(guiContext, mouseX, mouseY, button, deltaX, deltaY)) {
                return true;
            }
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null && renderer.mouseScrolled(guiContext, mouseX, mouseY, horizontalAmount, verticalAmount)) {
                return true;
            }
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null && renderer.keyPressed(guiContext, keyCode, scanCode, modifiers)) {
                return true;
            }
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean keyReleased(int keyCode, int scanCode, int modifiers) {
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null && renderer.keyReleased(guiContext, keyCode, scanCode, modifiers)) {
                return true;
            }
        }
        return super.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (renderer != null) {
            GuiThemeContext guiContext = createGuiThemeContext();
            if (guiContext != null && renderer.charTyped(guiContext, chr, modifiers)) {
                return true;
            }
        }
        return super.charTyped(chr, modifiers);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INTERNAL
    // ═══════════════════════════════════════════════════════════════════════════════

    private boolean ensureRenderer() {
        if (!resolveCoreServices()) {
            return false;
        }

        ThemeManagerService themeManager = services.get(ThemeManagerService.class).orElse(null);
        if (themeManager == null) {
            HoloLogger.warn("ThemeManagerService not available");
            return false;
        }

        String currentId = themeManager.getActiveGuiThemeId();
        String defaultId = themeManager.getDefaultGuiThemeId();

        // Если активная тема не установлена — используем дефолтную
        if (currentId == null) {
            currentId = defaultId;
        }

        if (currentId == null) {
            HoloLogger.warn("No GUI themes registered");
            return false;
        }

        // Если renderer уже создан для текущей темы — ничего не делаем
        if (renderer != null && Objects.equals(currentId, activeThemeId)) {
            return true;
        }

        // Закрываем старый renderer
        if (renderer != null) {
            GuiThemeContext ctx = createGuiThemeContext();
            if (ctx != null) {
                renderer.onClose(ctx);
            }
        }

        // Создаём новый renderer
        renderer = resolveRenderer(themeManager, currentId, defaultId).orElse(null);
        activeThemeId = currentId;

        if (renderer != null) {
            GuiThemeContext ctx = createGuiThemeContext();
            if (ctx != null) {
                renderer.onOpen(ctx);
            }
            HoloLogger.debug("GUI renderer activated for theme: {}", activeThemeId);
            return true;
        }

        HoloLogger.error("Failed to create renderer for theme: {}", currentId);
        return false;
    }

    private Optional<GuiThemeRenderer> resolveRenderer(
        ThemeManagerService themeManager,
        String preferredId,
        @Nullable String defaultId
    ) {
        Optional<GuiThemeRenderer> resolved = themeManager.createGuiThemeRenderer(preferredId);
        if (resolved.isPresent()) {
            return resolved;
        }

        // Fallback на дефолтную тему
        if (defaultId != null && !defaultId.equals(preferredId)) {
            HoloLogger.warn("Theme '{}' not found, falling back to '{}'", preferredId, defaultId);
            return themeManager.createGuiThemeRenderer(defaultId);
        }

        return Optional.empty();
    }

    private boolean resolveCoreServices() {
        if (services != null && eventBus != null) {
            return true;
        }

        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            return false;
        }

        try {
            services = core.services();
            eventBus = core.events();
            return true;
        } catch (Exception e) {
            HoloLogger.error("Failed to resolve core services", e);
            return false;
        }
    }

    @Nullable
    private GuiThemeContext createGuiThemeContext() {
        if (client == null || services == null || eventBus == null) {
            return null;
        }
        return new GuiThemeContext(
            client,
            services,
            eventBus,
            width,
            height,
            client.getWindow().getScaleFactor()
        );
    }

    @Nullable
    private RenderContext createRenderContext(DrawContext drawContext, float delta) {
        if (client == null || services == null || eventBus == null) {
            return null;
        }
        return new RenderContext(client, services, eventBus, drawContext, delta);
    }
}
