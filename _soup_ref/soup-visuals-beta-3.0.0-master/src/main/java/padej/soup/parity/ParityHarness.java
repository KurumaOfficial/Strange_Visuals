package padej.soup.parity;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.util.ScreenshotRecorder;
import padej.soup.api.feature.draggable.AbstractDraggable;
import padej.soup.api.feature.module.Module;
import padej.soup.core.Main;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Test-only local harness used to capture Soup reference screenshots for the Kuruma parity audit.
 */
public final class ParityHarness implements ClientModInitializer {
    private static final String TOKEN = "soup-parity";
    private static final int PORT = 8766;

    private HttpServer server;

    @Override
    public void onInitializeClient() {
        try {
            server = HttpServer.create(new InetSocketAddress("127.0.0.1", PORT), 0);
            server.createContext("/command", this::handleCommand);
            server.setExecutor(Executors.newSingleThreadExecutor());
            server.start();
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to start the Soup parity harness", exception);
        }
    }

    private void handleCommand(HttpExchange exchange) throws IOException {
        try {
            if (!TOKEN.equals(exchange.getRequestHeaders().getFirst("X-Parity-Token"))) {
                exchange.sendResponseHeaders(403, -1);
                return;
            }
            String bodyText = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            JsonObject body = JsonParser.parseString(bodyText).getAsJsonObject();
            JsonObject result = handle(body);
            respond(exchange, 200, result.toString());
        } catch (Exception exception) {
            JsonObject error = new JsonObject();
            error.addProperty("error", exception.getClass().getSimpleName());
            error.addProperty("message", String.valueOf(exception.getMessage()));
            respond(exchange, 500, error.toString());
        } finally {
            exchange.close();
        }
    }

    private JsonObject handle(JsonObject body) throws Exception {
        String command = body.get("command").getAsString();
        return switch (command) {
            case "state" -> onClientThread(this::state);
            case "screenshot" -> onClientThread(() -> screenshot(body.get("path").getAsString()));
            case "set_module" -> onClientThread(() -> setModule(body));
            case "set_bind" -> onClientThread(() -> setBind(body));
            case "set_setting" -> onClientThread(() -> setSetting(body));
            case "server_command" -> onClientThread(() -> serverCommand(body.get("value").getAsString()));
            case "hide_gui" -> onClientThread(() -> hideGui(body.get("hidden").getAsBoolean()));
            case "set_draggable" -> onClientThread(() -> setDraggable(body));
            case "prepare" -> onClientThread(this::prepare);
            case "join_world" -> onClientThread(() -> joinWorld(body.get("world").getAsString()));
            case "open_menu" -> onClientThread(this::openMenu);
            case "menu_category" -> onClientThread(() -> menuCategory(body.get("category").getAsString()));
            case "search" -> onClientThread(() -> search(body));
            case "open_chat" -> onClientThread(this::openChat);
            case "close_menu" -> onClientThread(this::closeMenu);
            case "attack" -> onClientThread(this::attack);
            case "fake_attack" -> onClientThread(this::fakeAttack);
            case "vanilla_hitboxes" -> onClientThread(this::vanillaHitboxes);
            case "tablist" -> onClientThread(() -> tablist(body));
            case "perspective" -> onClientThread(() -> perspective(body.get("mode").getAsString()));
            case "jump" -> onClientThread(this::jump);
            case "totem" -> onClientThread(this::totem);
            case "move" -> onClientThread(() -> move(body));
            case "gps" -> onClientThread(() -> gps(body));
            case "fake_player" -> onClientThread(() -> fakePlayer(body));
            case "add_client_user" -> onClientThread(() -> addClientUser(body));
            case "add_friend" -> onClientThread(() -> addFriend(body));
            default -> throw new IllegalArgumentException("Unknown command: " + command);
        };
    }

    private JsonObject state() {
        MinecraftClient client = MinecraftClient.getInstance();
        JsonObject state = new JsonObject();
        state.addProperty("screen", client.currentScreen == null ? "none" : client.currentScreen.getClass().getName());
        state.addProperty("guiScale", client.getWindow().getScaleFactor());
        state.addProperty("guiWidth", client.getWindow().getScaledWidth());
        state.addProperty("guiHeight", client.getWindow().getScaledHeight());
        state.addProperty("fps", client.getCurrentFps());
        state.addProperty("hudHidden", client.options.hudHidden);
        if (client.player != null) {
            state.addProperty("player", client.player.getName().getString());
            state.addProperty("x", client.player.getX());
            state.addProperty("y", client.player.getY());
            state.addProperty("z", client.player.getZ());
        }
        JsonArray modules = new JsonArray();
        for (Module module : Main.getInstance().getModuleRepository().modules()) {
            JsonObject entry = new JsonObject();
            entry.addProperty("id", module.getIdentifier());
            entry.addProperty("class", module.getClass().getSimpleName());
            entry.addProperty("enabled", module.isEnabled());
            modules.add(entry);
        }
        state.add("modules", modules);
        JsonArray draggables = new JsonArray();
        for (AbstractDraggable draggable : Main.getInstance().getDraggableRepository().draggable()) {
            JsonObject entry = new JsonObject();
            entry.addProperty("name", draggable.getName());
            entry.addProperty("x", draggable.getX());
            entry.addProperty("y", draggable.getY());
            entry.addProperty("width", draggable.getWidth());
            entry.addProperty("height", draggable.getHeight());
            draggables.add(entry);
        }
        state.add("draggables", draggables);
        return state;
    }

    private JsonObject screenshot(String path) throws IOException {
        MinecraftClient client = MinecraftClient.getInstance();
        NativeImage image = ScreenshotRecorder.takeScreenshot(client.getFramebuffer());
        try {
            image.writeTo(Path.of(path));
        } finally {
            image.close();
        }
        JsonObject result = new JsonObject();
        result.addProperty("path", path);
        return result;
    }

    private JsonObject setModule(JsonObject body) {
        String id = body.get("module").getAsString();
        boolean enabled = body.get("enabled").getAsBoolean();
        for (Module module : Main.getInstance().getModuleRepository().modules()) {
            if (module.getIdentifier().equalsIgnoreCase(id)
                || module.getClass().getSimpleName().equalsIgnoreCase(id)) {
                module.setState(enabled);
                JsonObject result = new JsonObject();
                result.addProperty("module", module.getIdentifier());
                result.addProperty("enabled", module.isEnabled());
                return result;
            }
        }
        throw new IllegalArgumentException("Unknown module: " + id);
    }

    private JsonObject setBind(JsonObject body) {
        String id = body.get("module").getAsString();
        int key = body.get("key").getAsInt();
        for (Module module : Main.getInstance().getModuleRepository().modules()) {
            if (module.getIdentifier().equalsIgnoreCase(id)
                || module.getClass().getSimpleName().equalsIgnoreCase(id)) {
                module.setKey(key);
                JsonObject result = new JsonObject();
                result.addProperty("module", module.getIdentifier());
                result.addProperty("key", module.getKey());
                return result;
            }
        }
        throw new IllegalArgumentException("Unknown module: " + id);
    }

    private JsonObject setSetting(JsonObject body) {
        String moduleId = body.get("module").getAsString();
        String settingId = body.get("setting").getAsString();
        JsonElement value = body.get("value");
        Module target = null;
        for (Module module : Main.getInstance().getModuleRepository().modules()) {
            if (module.getIdentifier().equalsIgnoreCase(moduleId)
                || module.getClass().getSimpleName().equalsIgnoreCase(moduleId)) {
                target = module;
                break;
            }
        }
        if (target == null) {
            throw new IllegalArgumentException("Unknown module: " + moduleId);
        }
        padej.soup.api.feature.module.setting.Setting setting = findSetting(target, settingId);
        if (setting == null) {
            throw new IllegalArgumentException("Unknown setting: " + settingId);
        }
        if (setting instanceof padej.soup.api.feature.module.setting.implement.BooleanSetting booleanSetting) {
            booleanSetting.setValue(value.getAsBoolean());
        } else if (setting instanceof padej.soup.api.feature.module.setting.implement.SelectSetting selectSetting) {
            selectSetting.setSelected(value.getAsString());
        } else if (setting instanceof padej.soup.api.feature.module.setting.implement.MultiSelectSetting multiSelect) {
            com.google.gson.JsonArray array = value.getAsJsonArray();
            String[] selected = new String[array.size()];
            for (int i = 0; i < array.size(); i++) {
                selected[i] = array.get(i).getAsString();
            }
            multiSelect.selected(selected);
        } else if (setting instanceof padej.soup.api.feature.module.setting.implement.ValueSetting valueSetting) {
            valueSetting.setValue(value.getAsFloat());
        } else {
            throw new IllegalArgumentException("Unsupported setting type: " + setting.getClass().getSimpleName());
        }
        JsonObject result = new JsonObject();
        result.addProperty("module", target.getIdentifier());
        result.addProperty("setting", settingId);
        result.add("value", value);
        return result;
    }

    private static padej.soup.api.feature.module.setting.Setting findSetting(Module module, String id) {
        for (padej.soup.api.feature.module.setting.Setting setting : module.settings()) {
            padej.soup.api.feature.module.setting.Setting found = findSetting(setting, id);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    private static padej.soup.api.feature.module.setting.Setting findSetting(
        padej.soup.api.feature.module.setting.Setting setting,
        String id
    ) {
        String key = setting.getNameKey();
        if (key.equalsIgnoreCase(id)
            || key.endsWith("." + id + ".name")
            || key.endsWith("." + id + ".desc")) {
            return setting;
        }
        if (setting instanceof padej.soup.api.feature.module.setting.implement.GroupSetting group) {
            for (padej.soup.api.feature.module.setting.Setting child : group.getSubSettings()) {
                padej.soup.api.feature.module.setting.Setting found = findSetting(child, id);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private JsonObject setDraggable(JsonObject body) {        String name = body.get("name").getAsString();
        AbstractDraggable draggable = Main.getInstance().getDraggableRepository().get(name);
        if (draggable == null) {
            throw new IllegalArgumentException("Unknown draggable: " + name);
        }
        draggable.setX(body.get("x").getAsInt());
        draggable.setY(body.get("y").getAsInt());
        JsonObject result = new JsonObject();
        result.addProperty("name", name);
        result.addProperty("x", draggable.getX());
        result.addProperty("y", draggable.getY());
        return result;
    }

    private JsonObject serverCommand(String command) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            throw new IllegalStateException("No player");
        }
        client.player.networkHandler.sendChatCommand(command);
        JsonObject result = new JsonObject();
        result.addProperty("command", command);
        return result;
    }

    private JsonObject hideGui(boolean hidden) {        MinecraftClient.getInstance().options.hudHidden = hidden;
        JsonObject result = new JsonObject();
        result.addProperty("hidden", hidden);
        return result;
    }

    private JsonObject prepare() {
        MinecraftClient client = MinecraftClient.getInstance();
        client.options.tutorialStep = net.minecraft.client.tutorial.TutorialStep.NONE;
        client.options.write();
        client.inGameHud.getChatHud().clear(true);
        client.getToastManager().clear();
        JsonObject result = new JsonObject();
        result.addProperty("prepared", true);
        return result;
    }

    private JsonObject joinWorld(String world) {        MinecraftClient client = MinecraftClient.getInstance();
        client.createIntegratedServerLoader().start(world, () -> {
        });
        JsonObject result = new JsonObject();
        result.addProperty("world", world);
        return result;
    }

    private JsonObject openMenu() {
        MinecraftClient client = MinecraftClient.getInstance();
        // Use the singleton and the real open path: Soup resolves MenuScreen.INSTANCE for clicks,
        // and openGui resets the open/close animation that a bare setScreen leaves closed.
        padej.soup.implement.menu.MenuScreen.INSTANCE.openGui();
        JsonObject result = new JsonObject();
        result.addProperty("screen", client.currentScreen.getClass().getName());
        return result;
    }

    private JsonObject menuCategory(String category) {
        MinecraftClient client = MinecraftClient.getInstance();
        padej.soup.implement.menu.MenuScreen menu = padej.soup.implement.menu.MenuScreen.INSTANCE;
        if (client.currentScreen != menu) {
            menu.openGui();
        }
        menu.setCategory(padej.soup.api.feature.module.ModuleCategory.valueOf(
            category.toUpperCase(java.util.Locale.ROOT)
        ));
        JsonObject result = new JsonObject();
        result.addProperty("category", menu.getCategory().name());
        return result;
    }

    private JsonObject search(JsonObject body) {
        MinecraftClient client = MinecraftClient.getInstance();
        padej.soup.implement.menu.MenuScreen menu = padej.soup.implement.menu.MenuScreen.INSTANCE;
        if (client.currentScreen != menu) {
            menu.openGui();
        }
        String query = body.has("query") ? body.get("query").getAsString() : "";
        boolean typing = body.has("typing") && body.get("typing").getAsBoolean();
        padej.soup.implement.menu.components.implement.other.SearchComponent search =
            menu.getSearchComponent();
        search.setText(query);
        search.setPreviousCategory(padej.soup.api.feature.module.ModuleCategory.VISUALS);
        padej.soup.implement.menu.components.implement.other.SearchComponent.typing = typing;
        menu.setCategory(query.isEmpty()
            ? padej.soup.api.feature.module.ModuleCategory.VISUALS
            : padej.soup.api.feature.module.ModuleCategory.SEARCH);
        JsonObject result = new JsonObject();
        result.addProperty("query", query);
        result.addProperty("typing", typing);
        result.addProperty("category", menu.getCategory().name());
        return result;
    }

    private JsonObject openChat() {
        MinecraftClient client = MinecraftClient.getInstance();
        client.setScreen(new net.minecraft.client.gui.screen.ChatScreen(""));
        JsonObject result = new JsonObject();
        result.addProperty("screen", client.currentScreen.getClass().getName());
        return result;
    }

    private JsonObject attack() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.interactionManager == null) {
            throw new IllegalStateException("No player");
        }
        if (client.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult hit) {
            client.interactionManager.attackEntity(client.player, hit.getEntity());
        }
        JsonObject result = new JsonObject();
        result.addProperty("attacked", true);
        return result;
    }

    private JsonObject tablist(JsonObject body) {
        MinecraftClient client = MinecraftClient.getInstance();
        boolean visible = body.get("visible").getAsBoolean();
        client.options.playerListKey.setPressed(visible);
        client.inGameHud.getPlayerListHud().setVisible(visible);
        JsonObject result = new JsonObject();
        result.addProperty("visible", visible);
        return result;
    }

    private JsonObject move(JsonObject body) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            throw new IllegalStateException("No local player");
        }
        double x = body.has("x") ? body.get("x").getAsDouble() : 0.0;
        double y = body.has("y") ? body.get("y").getAsDouble() : 0.0;
        double z = body.has("z") ? body.get("z").getAsDouble() : 0.0;
        client.player.setVelocity(x, y, z);
        client.player.velocityModified = true;
        JsonObject result = new JsonObject();
        result.addProperty("moved", true);
        return result;
    }

    private JsonObject gps(JsonObject body) {
        padej.soup.implement.features.modules.world.Gps module =
            padej.soup.implement.features.modules.world.Gps.getInstance();
        if (module == null || !module.isEnabled()) {
            throw new IllegalStateException("Gps is not enabled");
        }
        int x = body.get("x").getAsInt();
        int y = body.get("y").getAsInt();
        int z = body.get("z").getAsInt();
        try {
            java.lang.reflect.Field target = padej.soup.implement.features.modules.world.Gps.class
                .getDeclaredField("targetPos");
            target.setAccessible(true);
            target.set(module, new net.minecraft.util.math.BlockPos(x, y, z));
            java.lang.reflect.Field ignoreY = padej.soup.implement.features.modules.world.Gps.class
                .getDeclaredField("ignoreY");
            ignoreY.setAccessible(true);
            ignoreY.setBoolean(module, false);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to set the Gps target", exception);
        }
        JsonObject result = new JsonObject();
        result.addProperty("gps", true);
        result.addProperty("x", x);
        result.addProperty("y", y);
        result.addProperty("z", z);
        return result;
    }

    private JsonObject fakePlayer(JsonObject body) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            throw new IllegalStateException("No local player");
        }
        padej.soup.implement.features.modules.client.FakePlayer module =
            padej.soup.implement.features.modules.client.FakePlayer.getInstance();
        if (module == null) {
            throw new IllegalStateException("FakePlayer is not registered");
        }
        if (!module.isEnabled()) {
            module.setState(true);
        }
        padej.soup.implement.features.modules.client.FakePlayerEntity entity =
            padej.soup.implement.features.modules.client.FakePlayer.fakePlayer;
        if (entity == null) {
            throw new IllegalStateException("Fake player was not spawned");
        }
        double x = body.get("x").getAsDouble();
        double y = body.get("y").getAsDouble();
        double z = body.get("z").getAsDouble();
        float yaw = body.has("yaw") ? body.get("yaw").getAsFloat() : 180.0f;
        entity.setPosition(x, y, z);
        entity.prevX = x;
        entity.prevY = y;
        entity.prevZ = z;
        entity.setYaw(yaw);
        entity.prevYaw = yaw;
        entity.setHeadYaw(yaw);
        entity.setBodyYaw(yaw);
        entity.setPitch(0.0f);
        entity.setVelocity(0.0, 0.0, 0.0);
        JsonObject result = new JsonObject();
        result.addProperty("fake_player", true);
        result.addProperty("x", x);
        result.addProperty("y", y);
        result.addProperty("z", z);
        result.addProperty("yaw", yaw);
        return result;
    }

    private JsonObject totem() {
        MinecraftClient client = MinecraftClient.getInstance();
        padej.soup.implement.features.modules.particles.TotemParticles module =
            padej.soup.implement.features.modules.particles.TotemParticles.getInstance();
        if (module == null || !module.isEnabled()) {
            throw new IllegalStateException("TotemParticles is not enabled");
        }
        if (client.player == null) {
            throw new IllegalStateException("No local player");
        }
        module.onTotemPop(client.player);
        JsonObject result = new JsonObject();
        result.addProperty("totem", true);
        return result;
    }

    private JsonObject jump() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            throw new IllegalStateException("No local player");
        }
        try {
            Method jump = LivingEntity.class.getDeclaredMethod("jump");
            jump.setAccessible(true);
            jump.invoke(client.player);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Unable to jump", exception);
        }
        JsonObject result = new JsonObject();
        result.addProperty("jumped", true);
        return result;
    }

    private JsonObject perspective(String mode) {
        MinecraftClient client = MinecraftClient.getInstance();
        Perspective perspective = switch (mode) {
            case "FIRST_PERSON" -> Perspective.FIRST_PERSON;
            case "THIRD_PERSON_BACK" -> Perspective.THIRD_PERSON_BACK;
            case "THIRD_PERSON_FRONT" -> Perspective.THIRD_PERSON_FRONT;
            default -> throw new IllegalArgumentException("Unknown perspective: " + mode);
        };
        client.options.setPerspective(perspective);
        JsonObject result = new JsonObject();
        result.addProperty("perspective", mode);
        return result;
    }

    private JsonObject addClientUser(JsonObject body) {
        String name = body.get("name").getAsString();
        padej.soup.api.repository.client.ClientUserRepository.addUser(name);
        JsonObject result = new JsonObject();
        result.addProperty("client_user", name);
        return result;
    }

    private JsonObject addFriend(JsonObject body) {
        String name = body.get("name").getAsString();
        padej.soup.api.repository.friend.FriendUtils.addFriend(name);
        JsonObject result = new JsonObject();
        result.addProperty("friend", name);
        return result;
    }

    private JsonObject vanillaHitboxes() {
        MinecraftClient client = MinecraftClient.getInstance();
        client.getEntityRenderDispatcher().setRenderHitboxes(true);
        JsonObject result = new JsonObject();
        result.addProperty("hitboxes", true);
        return result;
    }

    private JsonObject fakeAttack() {
        padej.soup.implement.features.modules.client.FakePlayerEntity fake =
            padej.soup.implement.features.modules.client.FakePlayer.fakePlayer;
        if (fake == null) {
            throw new IllegalStateException("Fake player is not spawned");
        }
        fake.handleAttack();
        JsonObject result = new JsonObject();
        result.addProperty("damaged", true);
        result.addProperty("health", fake.getHealth());
        return result;
    }

    private JsonObject closeMenu() {
        MinecraftClient client = MinecraftClient.getInstance();
        client.setScreen(null);
        JsonObject result = new JsonObject();
        result.addProperty("screen", "none");
        return result;
    }

    private JsonObject onClientThread(Callable<JsonObject> task) throws Exception {
        MinecraftClient client = MinecraftClient.getInstance();
        CompletableFuture<JsonObject> future = new CompletableFuture<>();
        client.execute(() -> {
            try {
                future.complete(task.call());
            } catch (Throwable throwable) {
                future.completeExceptionally(throwable);
            }
        });
        return future.get(15, TimeUnit.SECONDS);
    }

    private static void respond(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream stream = exchange.getResponseBody()) {
            stream.write(bytes);
        }
    }
}
