/**
 * Точка входа Holo Hooks.
 *
 * <p>Инициализирует:</p>
 * <ul>
 *   <li>Подключение mixins к Core через EventBus</li>
 *   <li>Keybinding для открытия GUI (Right Shift)</li>
 * </ul>
 *
 * <h2>Архитектурное решение:</h2>
 * <p>Keybinding для GUI находится здесь, а НЕ в holo_dev_gui, потому что:</p>
 * <ul>
 *   <li>GUI должен открываться ВСЕГДА, независимо от наличия dev-модуля</li>
 *   <li>holo_hooks всегда загружен (зависимость от holo_core)</li>
 *   <li>Открытие GUI делегируется GuiScreenService (без прямых зависимостей на темы)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.service.GuiScreenService;
import Holo.Project.api.util.HoloLogger;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.Set;

public final class HoloHooksEntrypoint implements ClientModInitializer {

    /** Клавиша для открытия GUI (по умолчанию: Right Shift) */
    private static KeyBinding openGuiKey;
    private static volatile boolean featureBindCoreMissingLogged = false;
    private static volatile boolean featureBindManagerMissingLogged = false;

    /**
     * Набор GLFW key-кодов, которые были нажаты в прошлом тике.
     * Используется для edge-detection (fired on key-down, not hold).
     */
    private final Set<Integer> pressedBindKeys = new HashSet<>();

    @Override
    public void onInitializeClient() {
        // Hooks инициализируется после Core
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            HoloLogger.error("Holo Core not initialized! Hooks cannot start.");
            return;
        }

        // Регистрируем keybinding для открытия GUI
        registerGuiKeybinding();

        HoloLogger.info("Holo Hooks initialized");
    }

    /**
     * Регистрирует keybinding для открытия GUI.
     *
     * <p>Важно: открытие GUI происходит через GuiScreenService,
     * который сам решает, какой экран показать (на основе активной темы).</p>
     */
    private void registerGuiKeybinding() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.holo.open_gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.holo.general"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(this::handleGuiKeyPress);
        ClientTickEvents.END_CLIENT_TICK.register(this::handleFeatureBindKeys);

        HoloLogger.debug("GUI keybinding registered (Right Shift)");
    }

    /**
     * Обрабатывает нажатие клавиши открытия GUI.
     *
     * <p>Поведение:</p>
     * <ul>
     *   <li>Если GUI уже открыт — закрывает его (toggle)</li>
     *   <li>Если GUI закрыт — открывает через GuiScreenService</li>
     * </ul>
     */
    private void handleGuiKeyPress(MinecraftClient client) {
        while (openGuiKey.wasPressed()) {
            openHoloGui(client);
        }
    }

    /**
     * Открывает или закрывает Holo GUI.
     */
    private void openHoloGui(MinecraftClient client) {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            HoloLogger.warn("Cannot open GUI: Core not initialized");
            return;
        }

        // Получаем GuiScreenService
        GuiScreenService guiService = core.services()
            .get(GuiScreenService.class)
            .orElse(null);

        if (guiService == null) {
            HoloLogger.error("GuiScreenService not available");
            return;
        }

        // Toggle-поведение: если GUI уже открыт — закрываем
        if (guiService.isHoloGuiScreen(client.currentScreen)) {
            client.setScreen(null);
            return;
        }

        // Проверяем доступность GUI
        if (!guiService.isGuiAvailable()) {
            HoloLogger.warn("Cannot open GUI: No themes available");
            return;
        }

        // Создаём и открываем экран
        Screen guiScreen = guiService.createMainGuiScreen();
        if (guiScreen != null) {
            client.setScreen(guiScreen);
            HoloLogger.debug("Opened GUI with theme: {}", guiService.getActiveThemeDisplayName());
        } else {
            HoloLogger.error("Failed to create GUI screen");
        }
    }

    /**
     * Обрабатывает нажатия клавиш для переключения Feature (binds).
     *
     * <p>Вызывается каждый тик. Читает привязку через {@link Feature#getKey()}.
     * Edge-detection: toggle срабатывает только при KEY_DOWN (переход
     * «не нажата → нажата»), не при удержании.</p>
     *
     * <p>Не срабатывает если:</p>
     * <ul>
     *   <li>Открыт любой экран (GUI, chat, etc.) — {@code currentScreen != null}</li>
     *   <li>Core не инициализирован</li>
     *   <li>FeatureManagerService недоступен</li>
     * </ul>
     */
    private void handleFeatureBindKeys(MinecraftClient client) {
        if (client.currentScreen != null) {
            pressedBindKeys.clear();
            return;
        }

        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) {
            if (!featureBindCoreMissingLogged) {
                featureBindCoreMissingLogged = true;
                HoloLogger.warn("Feature bind polling skipped: Holo Core not initialized");
            }
            return;
        }

        FeatureManagerService featureManager = core.services()
            .get(FeatureManagerService.class)
            .orElse(null);
        if (featureManager == null) {
            if (!featureBindManagerMissingLogged) {
                featureBindManagerMissingLogged = true;
                HoloLogger.warn("Feature bind polling skipped: FeatureManagerService not available");
            }
            return;
        }

        long windowHandle = client.getWindow().getHandle();
        Set<Integer> newPressedKeys = new HashSet<>();

        for (Feature feature : featureManager.getAllFeatures()) {
            if (!feature.canBind()) continue;

            int keyCode = feature.getKey();
            if (keyCode < 0) continue;

            boolean isNowPressed = GLFW.glfwGetKey(windowHandle, keyCode) == GLFW.GLFW_PRESS;
            if (isNowPressed) {
                newPressedKeys.add(keyCode);
                // Edge detection: только на KEY_DOWN (не было нажато в прошлом тике)
                if (!pressedBindKeys.contains(keyCode)) {
                    featureManager.toggle(feature.id());
                }
            }
        }

        pressedBindKeys.clear();
        pressedBindKeys.addAll(newPressedKeys);
    }
}
