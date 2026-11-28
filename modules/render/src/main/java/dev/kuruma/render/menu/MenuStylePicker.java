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

    public static boolean key(KeyEvent event, GuiThemeContext context, MenuStateCarrier current) {
        int key = event.key();
        if (!event.hasControlDown() || (key != GLFW.GLFW_KEY_LEFT && key != GLFW.GLFW_KEY_RIGHT)) {
            return false;
        }
        StyleService styles = context.styles();
        List<String> installed = styles.availableGuiThemes();
        if (installed.size() < 2) {
            return false;
        }
        int index = installed.indexOf(styles.activeGuiTheme());
        int direction = key == GLFW.GLFW_KEY_RIGHT ? 1 : -1;
        select(installed.get(Math.floorMod(index + direction, installed.size())), context, current);
        return true;
    }

    /**
     * Ctrl+Left or Ctrl+Right in a layout that has one partner, as the reference's two layouts of
     * one menu: the open layout is swapped for {@code partner}. Does nothing, and returns
     * {@code false}, when the partner is not installed.
     */
    public static boolean pair(KeyEvent event, GuiThemeContext context, MenuStateCarrier current, String own,
                               String partner) {
        int key = event.key();
        if (!event.hasControlDown() || (key != GLFW.GLFW_KEY_LEFT && key != GLFW.GLFW_KEY_RIGHT)) {
            return false;
        }
        StyleService styles = context.styles();
        List<String> installed = styles.availableGuiThemes();
        if (!installed.contains(partner)) {
            return key(event, context, current);
        }
        select(styles.activeGuiTheme().equals(own) ? partner : own, context, current);
        return true;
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
