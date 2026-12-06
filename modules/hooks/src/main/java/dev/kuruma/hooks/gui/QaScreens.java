package dev.kuruma.hooks.gui;

import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.setting.ActionSetting;
import java.util.Locale;
import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Sets up what a screenshot run on a window that never has focus is to show (ADR-0476, ADR-0479). The property
 * {@code kuruma.qa.screen} ({@code -Pqa=...} of the dev run) is one of:
 * <ul>
 *   <li>{@code title} (the main menu of the chosen start style), {@code title:press=<text>} (the same, then two
 *   seconds later its button whose label contains the text pressed once, ADR-0491), {@code menu} (the client's menu),
 *   {@code menu:<steps>} (the same, then steps joined by {@code +}, each at its tick after the menu opened:
 *   {@code click=<x>x<y>@<tick>} a left click and release there ({@code rclick=} the right button),
 *   {@code scroll=<x>x<y>x<amount>@<tick>} the wheel
 *   turned there; in the GUI's scaled pixels, no commas, which part runs of the scripts, ADR-0495), {@code pause},
 *   {@code wardrobe} or {@code wardrobe:<item id>} (the wardrobe with that item's settings open, so the doll wears it);</li>
 *   <li>{@code scene:<parts>}, parts joined by {@code +}: {@code front} or {@code back} (third-person camera),
 *   {@code run} (forward and sprint held), {@code jump} (jump held), {@code use} (use held), {@code away} (the
 *   integrated server moves the player 48 blocks from the spawn, clear of the villagers standing there),
 *   {@code main=<item>} and {@code off=<item>} (items put in the hands by the integrated server), {@code tab}
 *   (the player list held, with an objective in it so that a lone player's list shows), {@code throw} (use held for a second and a half, then let go for a second, over and
 *   over: a trident is thrown), {@code look=<pitch>} (the camera's pitch, -90 straight up), {@code notify} (a
 *   feature switched on notice every three seconds), {@code act=<feature>.<button>@<tick>} (that menu button
 *   pressed once, the given number of ticks into the scene) and {@code kill=<mob>@<tick>} (the integrated server puts
 *   that mob, with one point of health and no mind of its own, four and a half blocks before the player, and at the
 *   tick the player hits it as a click would: the kill effects play, ADR-0493) and {@code hit=<kind>@<tick>} (from
 *   that tick, twenty-five hits eleven ticks apart on the nearest living thing of that kind, the fake player
 *   being {@code minecraft:player}, ADR-0494);</li>
 *   <li>{@code chat:<line>+...+<text>}, {@code ~} standing for a space: the chat opened, every line but the last
 *   sent from it as Enter would, then a second later the last typed into its input, so its suggestions show.</li>
 * </ul>
 * It acts three seconds into the first world. A scene's keys are set as held inside the game every tick from then
 * on: no key press leaves the game and the window is never brought forward. Without the property it is a
 * null check a tick.
 */
public final class QaScreens {

    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger("kuruma/qa");
    private static final String SCREEN = System.getProperty("kuruma.qa.screen");
    private static final int WAIT_TICKS = 60;

    private static int ticks;
    private static boolean done;
    private static boolean run;
    private static boolean jump;
    private static boolean use;
    private static boolean tab;
    private static boolean throwing;
    private static boolean notify;
    private static Float pitch;
    private static int held;
    private static String act;
    private static int actAt;
    private static String killMob;
    private static int killAt;
    private static String hitKind;
    private static int hitAt;
    private static int pressTicks;
    private static String chatText;
    private static int chatTicks;
    private static String[] menuSteps;
    private static int menuTicks;

    private QaScreens() {}

    public static void tick() {
        if (SCREEN == null) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (done) {
            if (SCREEN.startsWith("title:press=") && ++pressTicks == 40) {
                pressTitleButton(minecraft, SCREEN.substring("title:press=".length()));
            }
            if (menuSteps != null) {
                menuStep(minecraft, ++menuTicks);
            }
            if (chatText != null && ++chatTicks == 20
                && minecraft.screen instanceof net.minecraft.client.gui.screens.ChatScreen chat) {
                // Typed as a key would type it: the input's responder runs and the chat offers what fits.
                ((dev.kuruma.hooks.mixin.ChatScreenAccessor) chat).kuruma$input().setValue(chatText);
            }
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
        if (SCREEN.startsWith("chat:")) {
            String[] lines = SCREEN.substring("chat:".length()).replace('~', ' ').split("\\+", -1);
            var chat = new net.minecraft.client.gui.screens.ChatScreen("", false);
            minecraft.setScreen(chat);
            for (int i = 0; i < lines.length - 1; i++) {
                chat.handleChatInput(lines[i], true);
            }
            chatText = lines[lines.length - 1];
            return;
        }
        if (SCREEN.startsWith("menu:")) {
            menuSteps = SCREEN.substring("menu:".length()).split("\\+");
        }
        if (SCREEN.equals("menu") || SCREEN.startsWith("menu:")) {
            // The client's menu of the chosen GUI style.
            minecraft.pauseGame(false);
            KurumaRuntime.services().get(dev.kuruma.api.client.MenuService.class).ifPresent(menu -> menu.open());
            return;
        }
        if (SCREEN.equals("title") || SCREEN.startsWith("title:press=")) {
            // The main menu over the world: the chosen start style's, as the game would show it.
            minecraft.setScreen(new net.minecraft.client.gui.screens.TitleScreen());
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
                case "tab" -> tab = true;
                case "throw" -> throwing = true;
                case "notify" -> notify = true;
                default -> {
                    if (word.startsWith("look=")) {
                        pitch = Float.parseFloat(word.substring(5));
                    } else if (word.startsWith("main=")) {
                        main = word.substring(5);
                    } else if (word.startsWith("off=")) {
                        off = word.substring(4);
                    } else if (word.startsWith("act=") && word.indexOf('@') > 4) {
                        act = word.substring(4, word.indexOf('@'));
                        actAt = Integer.parseInt(word.substring(word.indexOf('@') + 1));
                    } else if (word.startsWith("hit=") && word.indexOf('@') > 4) {
                        hitKind = word.substring(4, word.indexOf('@'));
                        hitAt = Integer.parseInt(word.substring(word.indexOf('@') + 1));
                    } else if (word.startsWith("kill=") && word.indexOf('@') > 5) {
                        killMob = word.substring(5, word.indexOf('@'));
                        killAt = Integer.parseInt(word.substring(word.indexOf('@') + 1));
                    }
                }
            }
        }
        var server = minecraft.getSingleplayerServer();
        if (server != null && tab) {
            // Vanilla hides the player list of a lone player in a local world unless an objective is shown in it.
            server.execute(() -> {
                var source = server.createCommandSourceStack();
                server.getCommands().performPrefixedCommand(source, "scoreboard objectives add qa dummy");
                server.getCommands().performPrefixedCommand(source, "scoreboard objectives setdisplay list qa");
            });
        }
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
        // after the move above: the server runs what it is handed in order
        if (server != null && killMob != null) {
            var id = minecraft.player.getUUID();
            String mob = killMob;
            server.execute(() -> {
                ServerPlayer player = server.getPlayerList().getPlayer(id);
                if (player == null) {
                    return;
                }
                double yaw = Math.toRadians(player.getYRot());
                String at = String.format(Locale.ROOT, "%.2f %.2f %.2f", player.getX() - Math.sin(yaw) * 4.5,
                    player.getY(), player.getZ() + Math.cos(yaw) * 4.5);
                server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),
                    "summon " + mob + " " + at + " {Health:1.0f,NoAI:1b,PersistenceRequired:1b,Rotation:["
                        + String.format(Locale.ROOT, "%.1f", player.getYRot() + 180.0f) + "f,0f]}");
            });
        }
    }

    /** Does the menu steps due at {@code tick}: clicks and wheel turns on the open screen, as the mouse would. */
    private static void menuStep(Minecraft minecraft, int tick) {
        var screen = minecraft.screen;
        if (screen == null) {
            return;
        }
        for (String step : menuSteps) {
            int at = step.lastIndexOf('@');
            if (at < 0 || Integer.parseInt(step.substring(at + 1)) != tick) {
                continue;
            }
            String[] parts = step.substring(step.indexOf('=') + 1, at).split("x");
            double x = Double.parseDouble(parts[0]);
            double y = Double.parseDouble(parts[1]);
            if (step.startsWith("click=") || step.startsWith("rclick=")) {
                var event = new net.minecraft.client.input.MouseButtonEvent(x, y,
                    new net.minecraft.client.input.MouseButtonInfo(step.startsWith("r") ? 1 : 0, 0));
                screen.mouseClicked(event, false);
                screen.mouseReleased(event);
            } else if (step.startsWith("scroll=")) {
                screen.mouseScrolled(x, y, 0.0, Double.parseDouble(parts[2]));
            }
            LOGGER.info("qa menu step {} on {}", step, screen.getClass().getSimpleName());
        }
    }

    /** Presses the button of the open screen whose label contains {@code label}, as a click on it would. */
    private static void pressTitleButton(Minecraft minecraft, String label) {
        if (minecraft.screen == null) {
            return;
        }
        for (var child : minecraft.screen.children()) {
            if (child instanceof net.minecraft.client.gui.components.AbstractButton button
                && button.getMessage().getString().contains(label)) {
                button.onPress(new net.minecraft.client.input.KeyEvent(org.lwjgl.glfw.GLFW.GLFW_KEY_ENTER, 0, 0));
                return;
            }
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
        press(minecraft.options.keyPlayerList, tab);
        held++;
        if (throwing) {
            minecraft.options.keyUse.setDown(held % 50 < 30);
        }
        if (pitch != null) {
            minecraft.player.setXRot(pitch);
            minecraft.player.xRotO = pitch;
        }
        if (act != null && held == actAt) {
            press(act);
        }
        if (killMob != null && held == killAt) {
            hitNearest(minecraft, killMob);
        }
        if (hitKind != null && held >= hitAt && (held - hitAt) % 11 == 0 && (held - hitAt) / 11 < 25) {
            hitNearest(minecraft, hitKind);
        }
        if (notify && held % 60 == 1) {
            var lang = KurumaRuntime.services().require(LocalizationService.class);
            var title = Component.literal(lang.get("feature.zoom.name"));
            var detail = Component.literal(lang.get("notification.module.state.enabled"));
            KurumaRuntime.services().require(Notifications.class).push(title, 2500,
                new Notifications.Presentation(Notifications.Kind.ENABLED, "module.zoom", title, detail));
        }
    }

    /**
     * Hits the nearest living thing of the scene's kind within ten blocks, as a click on it would. A local world may be
     * peaceful, where monsters are not summoned: the run names a peaceful mob then.
     */
    private static void hitNearest(Minecraft minecraft, String kindName) {
        Identifier kind = Identifier.parse(kindName);
        net.minecraft.world.entity.LivingEntity nearest = null;
        double best = 100.0;
        for (var entity : minecraft.level.entitiesForRendering()) {
            if (entity instanceof net.minecraft.world.entity.LivingEntity living && entity != minecraft.player
                && living.isAlive() && kind.equals(BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()))
                && minecraft.player.distanceToSqr(entity) < best) {
                nearest = living;
                best = minecraft.player.distanceToSqr(entity);
            }
        }
        if (nearest != null && minecraft.gameMode != null) {
            float before = nearest.getHealth() + nearest.getAbsorptionAmount();
            minecraft.gameMode.attack(minecraft.player, nearest);
            minecraft.player.swing(InteractionHand.MAIN_HAND);
            LOGGER.info("qa hit {}: health and absorption {} -> {}, off hand {}", kindName, before,
                nearest.getHealth() + nearest.getAbsorptionAmount(), nearest.getOffhandItem());
        } else {
            LOGGER.info("qa hit {}: nothing of that kind within ten blocks", kindName);
        }
    }

    /** Presses the menu button {@code <feature>.<button>}, as a click on it in the menu would. */
    private static void press(String button) {
        int dot = button.indexOf('.');
        KurumaRuntime.services().require(FeatureCatalog.class).find(button.substring(0, dot))
            .flatMap(feature -> feature.setting(button.substring(dot + 1)))
            .filter(ActionSetting.class::isInstance)
            .ifPresent(setting -> ((ActionSetting) setting).invoke());
    }

    private static void press(KeyMapping key, boolean wanted) {
        if (wanted) {
            key.setDown(true);
        }
    }
}
