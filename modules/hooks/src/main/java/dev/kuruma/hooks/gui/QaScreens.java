package dev.kuruma.hooks.gui;

import dev.kuruma.api.runtime.KurumaRuntime;
import java.util.Locale;
import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Sets up what a screenshot run on a window that never has focus is to show (ADR-0476, ADR-0479). The property
 * {@code kuruma.qa.screen} ({@code -Pqa=...} of the dev run) is one of:
 * <ul>
 *   <li>{@code pause}, {@code wardrobe} or {@code wardrobe:<item id>} (the wardrobe with that item's settings open,
 *   so the doll wears it);</li>
 *   <li>{@code scene:<parts>}, parts joined by {@code +}: {@code front} or {@code back} (third-person camera),
 *   {@code run} (forward and sprint held), {@code jump} (jump held), {@code use} (use held), {@code away} (the
 *   integrated server moves the player 48 blocks from the spawn, clear of the villagers standing there),
 *   {@code main=<item>} and {@code off=<item>} (items put in the hands by the integrated server).</li>
 * </ul>
 * It acts three seconds into the first world. A scene's keys are set as held inside the game every tick from then
 * on: no key press leaves the game and the window is never brought forward. Without the property it is a
 * null check a tick.
 */
public final class QaScreens {

    private static final String SCREEN = System.getProperty("kuruma.qa.screen");
    private static final int WAIT_TICKS = 60;

    private static int ticks;
    private static boolean done;
    private static boolean run;
    private static boolean jump;
    private static boolean use;

    private QaScreens() {}

    public static void tick() {
        if (SCREEN == null) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (done) {
            hold(minecraft);
            return;
        }
        if (minecraft.player == null || minecraft.level == null || !KurumaRuntime.isReady() || ++ticks < WAIT_TICKS) {
            return;
        }
        done = true;
        if (SCREEN.startsWith("scene:")) {
            scene(minecraft, SCREEN.substring("scene:".length()));
            return;
        }
        minecraft.pauseGame(false);
        if (SCREEN.startsWith("wardrobe")) {
            var wardrobe = new WardrobeScreen(minecraft.screen, KurumaRuntime.services());
            int colon = SCREEN.indexOf(':');
            if (colon > 0) {
                wardrobe.openItem(SCREEN.substring(colon + 1));
            }
            minecraft.setScreen(wardrobe);
        }
    }

    private static void scene(Minecraft minecraft, String parts) {
        String main = null;
        String off = null;
        boolean away = false;
        for (String part : parts.split("\\+")) {
            String word = part.strip().toLowerCase(Locale.ROOT);
            switch (word) {
                case "front" -> minecraft.options.setCameraType(CameraType.THIRD_PERSON_FRONT);
                case "back" -> minecraft.options.setCameraType(CameraType.THIRD_PERSON_BACK);
                case "run" -> run = true;
                case "jump" -> jump = true;
                case "use" -> use = true;
                case "away" -> away = true;
                default -> {
                    if (word.startsWith("main=")) {
                        main = word.substring(5);
                    } else if (word.startsWith("off=")) {
                        off = word.substring(4);
                    }
                }
            }
        }
        var server = minecraft.getSingleplayerServer();
        if (server != null && (main != null || off != null || away)) {
            var id = minecraft.player.getUUID();
            String mainItem = main;
            String offItem = off;
            boolean move = away;
            server.execute(() -> {
                ServerPlayer player = server.getPlayerList().getPlayer(id);
                if (player == null) {
                    return;
                }
                if (move) {
                    player.teleportTo(player.getX() + 48, player.getY(), player.getZ() + 48);
                }
                if (mainItem != null) {
                    player.setItemInHand(InteractionHand.MAIN_HAND, item(mainItem));
                }
                if (offItem != null) {
                    player.setItemInHand(InteractionHand.OFF_HAND, item(offItem));
                }
                player.getInventory().add(new ItemStack(Items.ARROW, 64));
            });
        }
    }

    private static ItemStack item(String id) {
        return new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(id)));
    }

    private static void hold(Minecraft minecraft) {
        if (minecraft.player == null || minecraft.screen != null) {
            return;
        }
        press(minecraft.options.keyUp, run);
        press(minecraft.options.keySprint, run);
        press(minecraft.options.keyJump, jump);
        press(minecraft.options.keyUse, use);
    }

    private static void press(KeyMapping key, boolean wanted) {
        if (wanted) {
            key.setDown(true);
        }
    }
}
