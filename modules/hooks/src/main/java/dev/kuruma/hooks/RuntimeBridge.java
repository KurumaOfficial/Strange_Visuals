package dev.kuruma.hooks;

import dev.kuruma.api.client.ClientInput;
import dev.kuruma.api.client.ClientTick;
import dev.kuruma.api.client.OverrideSlot;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.hud.HudSurface;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

/**
 * The single crossing from vanilla into the runtime.
 *
 * <p>Mixins stay one line long and call this class; everything here checks the runtime once and
 * forwards. Before the runtime is ready the hooks are inert, which is what keeps the early loading
 * screens from touching half-built services.
 */
public final class RuntimeBridge {

    private RuntimeBridge() {
    }

    /** Runs one client tick. Called at the end of every vanilla client tick. */
    public static void tick() {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        KurumaRuntime.services().require(ClientTick.class).tick();
    }

    /**
     * Forwards a key press.
     *
     * @return whether the runtime acted on the press and vanilla must ignore it
     */
    public static boolean press(int code) {
        if (!KurumaRuntime.isReady()) {
            return false;
        }
        return KurumaRuntime.services().require(ClientInput.class).pressed(code);
    }

    /** The value overriding {@code slot}, or {@code null} while vanilla's applies or the runtime is not ready. */
    public static <T> T override(OverrideSlot<T> slot) {
        if (!KurumaRuntime.isReady()) {
            return null;
        }
        return KurumaRuntime.services().require(Overrides.class).get(slot);
    }

    /** Reports a time update from the server. Called after vanilla handles one. */
    public static void serverTime() {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(dev.kuruma.api.client.ServerTimeUpdates.class).timeUpdate();
        }
    }

    /** Draws the HUD unless the player hid it (F1). Called at the end of vanilla's HUD. */
    public static void renderHud(GuiGraphics graphics) {
        if (!KurumaRuntime.isReady() || Minecraft.getInstance().options.hideGui) {
            return;
        }
        KurumaRuntime.services().require(HudSurface.class)
            .render(graphics, Minecraft.getInstance().screen instanceof net.minecraft.client.gui.screens.ChatScreen);
    }

    /**
     * Drags the held element; a drag ends as soon as the left button is up. Chat screen only.
     *
     * <p>The button is read from GLFW: vanilla's own left-button flag is only updated while no
     * screen is open, so in the chat screen it never changes (Fix/008).
     */
    public static void editHud(GuiGraphics graphics, int mouseX, int mouseY) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        HudSurface hud = KurumaRuntime.services().require(HudSurface.class);
        long window = Minecraft.getInstance().getWindow().handle();
        if (GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) != GLFW.GLFW_PRESS) {
            hud.release();
        }
        hud.renderLayoutEditor(graphics, mouseX, mouseY);
    }

    /**
     * Offers a chat-screen click to the HUD.
     *
     * @return whether a HUD element was grabbed and the chat must ignore the click
     */
    public static boolean grabHud(double mouseX, double mouseY, int button) {
        return KurumaRuntime.isReady() && KurumaRuntime.services().require(HudSurface.class).grab(mouseX, mouseY, button);
    }

    /** Ends a drag when the chat screen closes. */
    public static void releaseHud() {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(HudSurface.class).release();
        }
    }
}
