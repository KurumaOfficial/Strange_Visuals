package dev.kuruma.hooks.gui;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.InputConstants;
import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.api.setting.ActionSetting;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.mixin.QaMouseAccessor;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.client.CameraType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;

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
 *   integrated server moves the player 48 blocks from the spawn, clear of the villagers standing there), {@code clear}
 *   (every entity but players removed, before the scene's own mobs are put),
 *   {@code main=<item>} and {@code off=<item>} (items put in the hands by the integrated server), {@code tab}
 *   (the player list held, with an objective in it so that a lone player's list shows), {@code throw} (use held for a second and a half, then let go for a second, over and
 *   over: a trident is thrown), {@code look=<pitch>} (the camera's pitch, -90 straight up), {@code notify} (a
 *   feature switched on notice every three seconds), {@code act=<feature>.<button>@<tick>} (that menu button
 *   pressed once, the given number of ticks into the scene) and {@code kill=<mob>@<tick>} (the integrated server puts
 *   that mob, with one point of health and no mind of its own, four and a half blocks before the player, and at the
 *   tick the player hits it as a click would: the kill effects play, ADR-0493) and {@code hit=<kind>@<tick>} (from
 *   that tick, twenty-five hits eleven ticks apart on the nearest living thing of that kind, the fake player
 *   being {@code minecraft:player}, ADR-0494; {@code hit=<kind>@<tick>*<count>} that many hits instead;
 *   {@code kill=<mob>@<tick>*<count>} a new victim and a new kill every four seconds, that many times),
 *   {@code mob=<mob>} (the integrated server puts that mob, with a thousand points of health and no mind of its own,
 *   three blocks before the player, a target for hits) and {@code cycle=<feature>.<setting>@<ticks>} (every that many
 *   ticks the choice or multi-choice setting takes its next option, alone, the option written in the chat so that
 *   the frame says what it shows, ADR-0498);</li>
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
    private static int hitCount = 25;
    private static int killCount = 1;
    private static final int KILL_EVERY = 80;
    private static String mobKind;
    private static String cycleKey;
    private static int cycleEvery;
    private static int cycleStep;
    private static int pressTicks;
    private static String chatText;
    private static int chatTicks;
    private static String[] menuSteps;
    private static int menuTicks;
    private static final ArrayDeque<SceneStep> script = new ArrayDeque<>();
    private static int scriptTicks;
    private static int scriptKey = org.lwjgl.glfw.GLFW.GLFW_KEY_UNKNOWN;
    private static boolean cursorCircle;
    private static boolean breakBlock;
    private static Identifier aimKind;
    private static boolean strafe;

    private record SceneStep(int tick, String action, String argument) {}

    private QaScreens() {}

    public static boolean keyHeld(int key) {
        return key >= org.lwjgl.glfw.GLFW.GLFW_KEY_SPACE && key == scriptKey;
    }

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
            while (!script.isEmpty() && script.peek().tick() <= scriptTicks) {
                runStep(minecraft, script.remove());
            }
            scriptTicks++;
            if (cursorCircle && minecraft.screen != null) {
                moveCursor(minecraft, Math.cos(scriptTicks * 0.21) * 147, Math.sin(scriptTicks * 0.21) * 88);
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
        boolean clear = false;
        for (String part : parts.split("\\+")) {
            String word = part.strip().toLowerCase(Locale.ROOT);
            switch (word) {
                case "front" -> minecraft.options.setCameraType(CameraType.THIRD_PERSON_FRONT);
                case "back" -> minecraft.options.setCameraType(CameraType.THIRD_PERSON_BACK);
                case "run" -> run = true;
                case "jump" -> jump = true;
                case "use" -> use = true;
                case "away" -> away = true;
                case "clear" -> clear = true;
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
                        String when = word.substring(word.indexOf('@') + 1);
                        int star = when.indexOf('*');
                        hitAt = Integer.parseInt(star < 0 ? when : when.substring(0, star));
                        if (star > 0) {
                            hitCount = Integer.parseInt(when.substring(star + 1));
                        }
                    } else if (word.startsWith("mob=")) {
                        mobKind = word.substring(4);
                    } else if (word.startsWith("script=")) {
                        loadScript(minecraft, word.substring(7));
                    } else if (word.startsWith("cycle=") && word.indexOf('@') > 6) {
                        cycleKey = part.strip().substring(6, word.indexOf('@'));
                        cycleEvery = Math.max(1, Integer.parseInt(word.substring(word.indexOf('@') + 1)));
                    } else if (word.startsWith("kill=") && word.indexOf('@') > 5) {
                        killMob = word.substring(5, word.indexOf('@'));
                        String when = word.substring(word.indexOf('@') + 1);
                        int star = when.indexOf('*');
                        killAt = Integer.parseInt(star < 0 ? when : when.substring(0, star));
                        if (star > 0) {
                            killCount = Integer.parseInt(when.substring(star + 1));
                        }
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
        if (server != null && clear) {
            // the test world's villagers walk up to the player and stand in front of the camera
            server.execute(() -> server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),
                "kill @e[type=!minecraft:player]"));
        }
        // after the move above: the server runs what it is handed in order
        if (server != null && mobKind != null) {
            var id = minecraft.player.getUUID();
            String mob = mobKind;
            server.execute(() -> {
                ServerPlayer player = server.getPlayerList().getPlayer(id);
                if (player == null) {
                    return;
                }
                double yaw = Math.toRadians(player.getYRot());
                String at = String.format(Locale.ROOT, "%.2f %.2f %.2f", player.getX() - Math.sin(yaw) * 3.0,
                    player.getY(), player.getZ() + Math.cos(yaw) * 3.0);
                server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),
                    "summon " + mob + " " + at + " {NoAI:1b,PersistenceRequired:1b,Health:1000.0f,"
                        + "attributes:[{id:\"minecraft:max_health\",base:1000.0}],Rotation:["
                        + String.format(Locale.ROOT, "%.1f", player.getYRot() + 180.0f) + "f,0f]}");
            });
        }
        if (server != null && killMob != null) {
            summonVictim(minecraft);
        }
    }

    /** The dev run reads numbered scene steps from a text file in its private game directory. */
    private static void loadScript(Minecraft minecraft, String name) {
        if (!name.matches("[a-z0-9-]+") || minecraft.getSingleplayerServer() == null) {
            throw new IllegalArgumentException("Expected a QA script name and a local test world");
        }
        try {
            for (String line : Files.readAllLines(minecraft.gameDirectory.toPath().resolve(Path.of("qa", name + ".txt")))) {
                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }
                String[] step = line.split(" ", 3);
                int tick = Integer.parseInt(step[0]);
                if (tick < 0 || !script.isEmpty() && script.getLast().tick() > tick) {
                    throw new IllegalArgumentException("QA steps must have ascending nonnegative ticks: " + line);
                }
                script.add(new SceneStep(tick, step[1], step.length == 3 ? step[2] : ""));
            }
        } catch (IOException error) {
            throw new UncheckedIOException("Reading QA script " + name, error);
        }
    }

    private static void runStep(Minecraft minecraft, SceneStep step) {
        switch (step.action()) {
            case "command" -> {
                var server = minecraft.getSingleplayerServer();
                if (server == null || minecraft.player == null) {
                    throw new IllegalStateException("QA scene lost its local player");
                }
                var id = minecraft.player.getUUID();
                server.execute(() -> {
                    ServerPlayer player = server.getPlayerList().getPlayer(id);
                    if (player != null) {
                        var source = server.createCommandSourceStack().withEntity(player)
                            .withPosition(player.position()).withRotation(player.getRotationVector()).withLevel(player.level());
                        server.getCommands().performPrefixedCommand(source, step.argument());
                    }
                });
            }
            case "set" -> setSceneSetting(step.argument());
            case "act" -> press(step.argument());
            case "friend" -> KurumaRuntime.services().require(Friends.class).add(step.argument());
            case "avatar" -> placeAvatar(minecraft, step.argument());
            case "catalog" -> logChoices(step.argument());
            case "key" -> scriptKey = InputConstants.getKey(step.argument()).getValue();
            case "release" -> scriptKey = org.lwjgl.glfw.GLFW.GLFW_KEY_UNKNOWN;
            case "turn" -> {
                String[] deltas = step.argument().split(" ", 2);
                var capture = RuntimeBridge.override(OverrideSlots.LOOK_CAPTURE);
                if (capture == null) {
                    throw new IllegalStateException("No pointer is open for QA turn");
                }
                capture.turn(Double.parseDouble(deltas[0]), Double.parseDouble(deltas[1]));
            }
            case "camera" -> minecraft.options.setCameraType(CameraType.valueOf(step.argument()));
            case "look" -> pitch = Float.parseFloat(step.argument());
            case "aim" -> aimKind = step.argument().equals("off") ? null : Identifier.parse(step.argument());
            case "hitboxes" -> minecraft.debugEntries.setStatus(DebugScreenEntries.ENTITY_HITBOXES,
                Boolean.parseBoolean(step.argument()) ? DebugScreenEntryStatus.ALWAYS_ON : DebugScreenEntryStatus.NEVER);
            case "run" -> {
                run = Boolean.parseBoolean(step.argument());
                minecraft.options.keyUp.setDown(run);
                minecraft.options.keySprint.setDown(run);
            }
            case "strafe" -> {
                strafe = Boolean.parseBoolean(step.argument());
                minecraft.options.keyRight.setDown(strafe);
            }
            case "break" -> {
                breakBlock = Boolean.parseBoolean(step.argument());
                if (breakBlock && minecraft.gameMode != null && minecraft.hitResult instanceof BlockHitResult block) {
                    minecraft.gameMode.startDestroyBlock(block.getBlockPos(), block.getDirection());
                } else if (minecraft.gameMode != null) {
                    minecraft.gameMode.stopDestroyBlock();
                }
            }
            case "mouse" -> {
                String[] offset = step.argument().split(" ", 2);
                moveCursor(minecraft, Double.parseDouble(offset[0]), Double.parseDouble(offset[1]));
            }
            case "cursor" -> cursorCircle = Boolean.parseBoolean(step.argument());
            case "label" -> LOGGER.info("qa frame {}", step.argument());
            case "inventory" -> minecraft.setScreen(new net.minecraft.client.gui.screens.inventory.InventoryScreen(minecraft.player));
            case "menu" -> KurumaRuntime.services().require(dev.kuruma.api.client.MenuService.class).open();
            case "close" -> minecraft.setScreen(null);
            default -> throw new IllegalArgumentException("Unknown QA step: " + step.action());
        }
    }

    private static void logChoices(String ids) {
        var features = KurumaRuntime.services().require(FeatureCatalog.class);
        for (String id : ids.split(" ")) {
            for (Setting<?> setting : features.find(id).orElseThrow().settingList()) {
                if (setting instanceof EnumSetting<?> choice) {
                    LOGGER.info("qa options {}.{} = {}", id, setting.id(), choice.options());
                } else if (setting instanceof MultiSelectSetting<?> many) {
                    LOGGER.info("qa options {}.{} = {}", id, setting.id(), many.value().allowedOptions());
                }
            }
        }
    }

    /** Places a remote-shaped client fixture in the local scene, with a stable look direction. */
    private static void placeAvatar(Minecraft minecraft, String argument) {
        String[] words = argument.split(" ");
        var self = minecraft.player;
        if (self == null || minecraft.level == null || minecraft.getSingleplayerServer() == null) {
            throw new IllegalStateException("No local test world for the QA avatar");
        }
        var avatar = new RemotePlayer(minecraft.level, new GameProfile(UUID.randomUUID(), words[0]));
        float yaw = Float.parseFloat(words[4]);
        float pitch = Float.parseFloat(words[5]);
        avatar.snapTo(self.getX() + Double.parseDouble(words[1]), self.getY() + Double.parseDouble(words[2]),
            self.getZ() + Double.parseDouble(words[3]), yaw, pitch);
        avatar.setYHeadRot(yaw);
        avatar.yBodyRot = yaw;
        avatar.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.NETHERITE_CHESTPLATE));
        avatar.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.GOLDEN_SWORD));
        minecraft.level.addEntity(avatar);
    }

    private static void moveCursor(Minecraft minecraft, double x, double y) {
        var window = minecraft.getWindow();
        var mouse = (QaMouseAccessor) minecraft.mouseHandler;
        mouse.kuruma$sceneX(window.getScreenWidth() * (0.5 + x / window.getGuiScaledWidth()));
        mouse.kuruma$sceneY(window.getScreenHeight() * (0.5 + y / window.getGuiScaledHeight()));
    }

    private static void setSceneSetting(String argument) {
        String[] change = argument.split("[.=]", 3);
        var features = KurumaRuntime.services().require(FeatureCatalog.class);
        if (change[1].equals("enabled")) {
            features.setEnabled(change[0], Boolean.parseBoolean(change[2]));
            return;
        }
        Setting<?> setting = features.find(change[0]).flatMap(feature -> feature.setting(change[1])).orElseThrow();
        if (setting instanceof BooleanSetting flag) {
            flag.set(Boolean.parseBoolean(change[2]));
        } else if (setting instanceof GroupSetting group && group.hasToggle()) {
            group.set(Boolean.parseBoolean(change[2]));
        } else if (setting instanceof EnumSetting<?> choice) {
            setSceneChoice(choice, change[2]);
        } else if (setting instanceof StringSetting string) {
            string.set(change[2]);
        } else {
            throw new IllegalArgumentException("Unsupported QA setting: " + argument);
        }
    }

    private static <E extends Enum<E>> void setSceneChoice(EnumSetting<E> choice, String name) {
        E option = choice.options().stream().filter(value -> value.name().equals(name)).findFirst().orElseThrow();
        if (!choice.isAllowed(option)) {
            throw new IllegalArgumentException("Unavailable QA option: " + name);
        }
        choice.set(option);
    }

    /** The integrated server puts the scene's victim, with one point of health, four and a half blocks before the player. */
    private static void summonVictim(Minecraft minecraft) {
        var server = minecraft.getSingleplayerServer();
        if (server == null || minecraft.player == null) {
            return;
        }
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
        press(minecraft.options.keyRight, strafe);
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
        if (aimKind != null) {
            LivingEntity target = nearest(minecraft, aimKind);
            if (target != null) {
                var direction = target.getBoundingBox().getCenter().subtract(minecraft.player.getEyePosition());
                float yaw = (float) Math.toDegrees(Math.atan2(-direction.x, direction.z));
                float elevation = (float) -Math.toDegrees(Math.atan2(direction.y, direction.horizontalDistance()));
                minecraft.player.setYRot(yaw);
                minecraft.player.setXRot(elevation);
                minecraft.player.yRotO = yaw;
                minecraft.player.xRotO = elevation;
            }
        }
        if (breakBlock && minecraft.gameMode != null && minecraft.hitResult instanceof BlockHitResult block) {
            minecraft.gameMode.continueDestroyBlock(block.getBlockPos(), block.getDirection());
        }
        if (act != null && held == actAt) {
            press(act);
        }
        if (killMob != null && held >= killAt && (held - killAt) % KILL_EVERY == 0 && (held - killAt) / KILL_EVERY < killCount) {
            hitNearest(minecraft, killMob);
        }
        if (killMob != null && held > killAt && (held - killAt) % KILL_EVERY == KILL_EVERY - 15
            && (held - killAt) / KILL_EVERY + 1 < killCount) {
            summonVictim(minecraft);
        }
        if (hitKind != null && held >= hitAt && (held - hitAt) % 11 == 0 && (held - hitAt) / 11 < hitCount) {
            hitNearest(minecraft, hitKind);
        }
        if (cycleKey != null && held % cycleEvery == 1) {
            cycle(minecraft);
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
        LivingEntity nearest = nearest(minecraft, kind);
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

    private static LivingEntity nearest(Minecraft minecraft, Identifier kind) {
        LivingEntity nearest = null;
        double range = 100.0;
        for (var entity : minecraft.level.entitiesForRendering()) {
            if (entity instanceof LivingEntity living && entity != minecraft.player && living.isAlive()
                && kind.equals(BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()))) {
                double distance = minecraft.player.distanceToSqr(entity);
                if (distance < range) {
                    nearest = living;
                    range = distance;
                }
            }
        }
        return nearest;
    }

    /** Gives the cycled setting its next allowed option, alone, and says which in the chat and the log. */
    private static void cycle(Minecraft minecraft) {
        int dot = cycleKey.indexOf('.');
        var setting = KurumaRuntime.services().require(FeatureCatalog.class).find(cycleKey.substring(0, dot))
            .flatMap(feature -> feature.setting(cycleKey.substring(dot + 1))).orElse(null);
        String shown = null;
        if (setting instanceof dev.kuruma.api.setting.EnumSetting<?> choice) {
            shown = cycleChoice(choice);
        } else if (setting instanceof dev.kuruma.api.setting.MultiSelectSetting<?> many) {
            shown = cycleMany(many);
        } else if (setting instanceof BooleanSetting flag) {
            flag.set(cycleStep % 2 != 0);
            shown = Boolean.toString(flag.get());
        }
        cycleStep++;
        if (shown != null) {
            LOGGER.info("qa cycle {} = {}", cycleKey, shown);
            minecraft.gui.getChat().addMessage(Component.literal(cycleKey + " = " + shown));
        }
    }

    private static <E extends Enum<E>> String cycleChoice(dev.kuruma.api.setting.EnumSetting<E> choice) {
        var options = choice.options().stream().filter(choice::isAllowed).toList();
        if (options.isEmpty()) {
            return null;
        }
        E next = options.get(cycleStep % options.size());
        choice.set(next);
        return next.name();
    }

    private static <E extends Enum<E>> String cycleMany(dev.kuruma.api.setting.MultiSelectSetting<E> many) {
        var options = many.value().allowedOptions();
        if (options.isEmpty()) {
            return null;
        }
        E next = options.get(cycleStep % options.size());
        many.set(many.value().with(java.util.List.of(next)));
        return next.name();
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
