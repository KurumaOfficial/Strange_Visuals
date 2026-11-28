package dev.kuruma.menu.screens;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The buttons other mods and the server add to vanilla's pause menu, so a style's own pause menu can
 * offer them too: vanilla's menu is built off screen and every button whose text is not one of
 * vanilla's, nor one the client puts there itself, is collected with a way to press it.
 */
public final class PauseModButtons {

    /** A collected button: its text and its press. */
    public record Entry(String label, Runnable press) {
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/start");
    private static final String[] VANILLA_KEYS = {
        "menu.returnToGame", "menu.options", "menu.shareToLan", "gui.advancements", "gui.stats", "menu.sendFeedback",
        "menu.feedback", "menu.reportBugs", "menu.playerReporting", "menu.disconnect", "menu.returnToMenu", "menu.quit",
        "menu.game"};
    private static final String[] SKIPPED = {"recording"};

    private PauseModButtons() {
    }

    /**
     * The extra buttons of vanilla's pause menu laid out on a {@code width} by {@code height} screen,
     * in its order.
     *
     * @param own texts of buttons the client adds to vanilla's menu itself, left out here
     */
    public static List<Entry> collect(int width, int height, Set<String> own) {
        List<Entry> found = new ArrayList<>();
        Set<String> vanilla = new HashSet<>();
        for (String key : VANILLA_KEYS) {
            vanilla.add(Component.translatable(key).getString());
        }
        try {
            PauseScreen screen = new PauseScreen(true);
            screen.init(width, height);
            for (var child : screen.children()) {
                if (!(child instanceof Button button)) {
                    continue;
                }
                String label = button.getMessage().getString();
                if (!label.isBlank() && !vanilla.contains(label) && !own.contains(label) && !skipped(label)) {
                    found.add(new Entry(label, () -> press(button)));
                }
            }
        } catch (RuntimeException e) {
            LOGGER.warn("Could not collect the buttons other mods add to the pause menu", e);
        }
        return found;
    }

    private static boolean skipped(String label) {
        String lower = label.toLowerCase(Locale.ROOT);
        for (String word : SKIPPED) {
            if (lower.contains(word)) {
                return true;
            }
        }
        return false;
    }

    private static void press(Button button) {
        try {
            var mouse = Minecraft.getInstance().mouseHandler;
            button.onPress(new MouseButtonEvent(mouse.xpos(), mouse.ypos(), new MouseButtonInfo(0, 0)));
        } catch (RuntimeException e) {
            LOGGER.warn("A pause menu button of another mod failed", e);
        }
    }
}
