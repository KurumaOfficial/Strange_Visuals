package dev.kuruma.render.menu;

import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.MenuState;
import dev.kuruma.api.gui.MenuStateCarrier;
import dev.kuruma.api.style.StyleService;
import java.util.List;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;

/** Switches the open menu while carrying the state shared by the GUI styles. */
public final class MenuStylePicker {

    private MenuStylePicker() {
    }

    /**
     * Ctrl+Left / Ctrl+Right: the next or previous GUI style, through all installed ones in turn (ADR-0286).
     * Ctrl+Alt+Left / Ctrl+Alt+Right is the partner chord of {@link #pair} and is left to it.
     */
    public static boolean key(KeyEvent event, GuiThemeContext context, MenuStateCarrier current) {
        int direction = walkDirection(event.key(), event.hasControlDown(), event.hasAltDown());
        if (direction == 0) {
            return false;
        }
        StyleService styles = context.styles();
        String next = neighbour(styles.availableGuiThemes(), styles.activeGuiTheme(), direction);
        if (next == null) {
            return false;
        }
        select(next, context, current);
        return true;
    }

    /**
     * Ctrl+Alt+Left / Ctrl+Alt+Right in a layout that has one partner, as the reference's two layouts of one
     * menu: the open layout is swapped for {@code partner} and back. Only this chord swaps the pair; Ctrl+Left
     * and Ctrl+Right keep walking through all the styles (ADR-0286), so neither layout of the pair traps the
     * walk. Does nothing, and returns {@code false}, when the partner is not installed.
     */
    public static boolean pair(KeyEvent event, GuiThemeContext context, MenuStateCarrier current, String own,
                               String partner) {
        if (walkDirection(event.key(), event.hasControlDown(), true) == 0 || !event.hasAltDown()) {
            return false;
        }
        StyleService styles = context.styles();
        if (!styles.availableGuiThemes().contains(partner)) {
            return false;
        }
        select(styles.activeGuiTheme().equals(own) ? partner : own, context, current);
        return true;
    }

    /** +1 for Ctrl+Right, -1 for Ctrl+Left without Alt, otherwise 0. */
    static int walkDirection(int key, boolean control, boolean alt) {
        if (!control || alt) {
            return 0;
        }
        return key == GLFW.GLFW_KEY_RIGHT ? 1 : key == GLFW.GLFW_KEY_LEFT ? -1 : 0;
    }

    /** The style {@code direction} steps from {@code active} in the installed order, wrapping; null if there is no other. */
    static String neighbour(List<String> installed, String active, int direction) {
        if (installed.size() < 2) {
            return null;
        }
        int index = installed.indexOf(active);
        return installed.get(Math.floorMod(index + direction, installed.size()));
    }

    public static void select(String id, GuiThemeContext context, MenuStateCarrier current) {
        StyleService styles = context.styles();
        if (id.equals(styles.activeGuiTheme()) || !styles.setActiveGuiTheme(id)) {
            return;
        }
        MenuState state = current.captureState();
        MenuService menu = context.services().require(MenuService.class);
        menu.close();
        menu.open();
        if (context.client().screen instanceof MenuStateCarrier next) {
            next.restoreState(state);
        }
    }
}
