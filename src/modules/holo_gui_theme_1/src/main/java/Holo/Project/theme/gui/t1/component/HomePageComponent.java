/**
 * Контент-область страницы HOME.
 *
 * <h2>1:1 порт оригинала ({@code CategoryComponent.renderHomeContent})</h2>
 *
 * <h3>Layout:</h3>
 * <pre>
 *   contentX = menuX + 41
 *   contentY = menuY + 32
 *   FriendsListComponent  : contentX,       contentY, width = 120
 *   ConfigManagerComponent: contentX + 130, contentY, width = 140
 * </pre>
 *
 * <p><b>Activity Calendar в HOME отсутствует</b> — он находится только на PERSONAL INFO.
 * Scissors применяются снаружи (DefaultGuiThemeRenderer).</p>
 *
 * @author Kuruma (1:1 порт оригинала)
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component;

import Holo.Project.api.config.ClientConfigService;
import Holo.Project.api.friend.FriendService;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.Nullable;

public final class HomePageComponent extends BaseComponent {

    // ── Layout (1:1 оригинал CategoryComponent.renderHomeContent) ───────────

    /** Смещение X контентной области относительно x компонента (= menuX). */
    private static final float CONTENT_X_OFFSET = 41.0f;
    /** Смещение Y контентной области относительно y компонента (= menuY). */
    private static final float CONTENT_Y_OFFSET = 32.0f;
    /** Ширина блока FriendsListComponent (1:1 оригинал). */
    private static final float FRIENDS_WIDTH    = 120.0f;
    /** Ширина блока ConfigManagerComponent (1:1 оригинал). */
    private static final float CONFIG_WIDTH     = 140.0f;
    /** X-смещение ConfigManagerComponent от contentX (1:1 оригинал). */
    private static final float CONFIG_X_DELTA   = 130.0f;

    // ── Дочерние компоненты ───────────────────────────────────────────────────

    private final FriendsListComponent   friendsListComponent   = new FriendsListComponent();
    private final ConfigManagerComponent configManagerComponent = new ConfigManagerComponent();

    // ── Setter-инъекция ───────────────────────────────────────────────────────

    /**
     * Устанавливает сервис друзей.
     *
     * <p><b>TODO P2:</b> текущая реализация ({@code FriendServiceFileImpl}) — FALLBACK.
     * Основная система — серверная (появится в будущем).</p>
     */
    public void setFriendService(@Nullable FriendService service) {
        friendsListComponent.setFriendService(service);
    }

    /**
     * Устанавливает сервис конфигураций.
     */
    public void setConfigService(@Nullable ClientConfigService service) {
        configManagerComponent.setConfigService(service);
    }

    // ── Render ────────────────────────────────────────────────────────────────

    /**
     * Рендерит FriendsListComponent и ConfigManagerComponent по 1:1 позициям оригинала.
     *
     * <p><b>Scissor должен быть уже push'ен родителем</b> (DefaultGuiThemeRenderer).</p>
     */
    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        float contentX = x + CONTENT_X_OFFSET;
        float contentY = y + CONTENT_Y_OFFSET;
        float contentH = height - CONTENT_Y_OFFSET;

        // FriendsListComponent (1:1 позиция оригинала)
        friendsListComponent
            .position(contentX, contentY)
            .size(FRIENDS_WIDTH, contentH);
        friendsListComponent.render(context, mouseX, mouseY, delta);

        // ConfigManagerComponent (1:1 позиция оригинала)
        configManagerComponent
            .position(contentX + CONFIG_X_DELTA, contentY)
            .size(CONFIG_WIDTH, contentH);
        configManagerComponent.render(context, mouseX, mouseY, delta);
    }

    // ── Forwarding событий к дочерним компонентам ─────────────────────────────

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Координируем фокус: при клике на один — снимаем фокус с другого
        boolean friendsConsumed = friendsListComponent.mouseClicked(mouseX, mouseY, button);
        if (friendsConsumed) {
            configManagerComponent.stopTyping();
            return true;
        }
        boolean configConsumed = configManagerComponent.mouseClicked(mouseX, mouseY, button);
        if (configConsumed) {
            friendsListComponent.stopTyping();
        }
        return configConsumed;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (friendsListComponent.mouseScrolled(mouseX, mouseY, amount)) return true;
        return configManagerComponent.mouseScrolled(mouseX, mouseY, amount);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (friendsListComponent.keyPressed(keyCode, scanCode, modifiers)) return true;
        return configManagerComponent.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (friendsListComponent.charTyped(chr, modifiers)) return true;
        return configManagerComponent.charTyped(chr, modifiers);    }
}
