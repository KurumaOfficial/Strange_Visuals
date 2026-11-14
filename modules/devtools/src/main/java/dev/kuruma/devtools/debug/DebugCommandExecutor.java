package dev.kuruma.devtools.debug;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.mojang.authlib.GameProfile;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.render.FireOverlayService;
import dev.kuruma.api.render.TotemParticleService;
import dev.kuruma.api.setting.SettingType;
import dev.kuruma.api.social.ClientUserManagementService;
import dev.kuruma.api.social.FriendManagementService;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.api.world.ClientEntityIds;
import dev.kuruma.core.KurumaCore;
import dev.kuruma.features.client.render.WorldGeometry;
import dev.kuruma.features.client.targetrender.TargetRenderFeature;
import dev.kuruma.features.client.trails.TrailsFeature;
import dev.kuruma.render.GuiBounds;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.themes.gui.Theme1Screen;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.CameraType;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Screenshot;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.world.phys.EntityHitResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/**
 * Executes debug API commands on the Minecraft client thread.
 */
public final class DebugCommandExecutor {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/debug");
    private static final Gson GSON = new Gson();
    private static final DateTimeFormatter SCREENSHOT_TIME = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

    private final Minecraft minecraft;
    private final FeatureCatalog catalog;
    private final FeatureBindings bindings;
    private final ThemeService theme;
    private final DebugLogBuffer logs;
    private final DebugFrameLogger frameLogger;
    private RemotePlayer debugTarget;

    public DebugCommandExecutor(
        Minecraft minecraft,
        FeatureCatalog catalog,
        FeatureBindings bindings,
        ThemeService theme,
        DebugLogBuffer logs,
        DebugFrameLogger frameLogger
    ) {
        this.minecraft = minecraft;
        this.catalog = catalog;
        this.bindings = bindings;
        this.theme = theme;
        this.logs = logs;
        this.frameLogger = frameLogger;
    }

    JsonObject state() {
        JsonObject root = new JsonObject();
        root.addProperty("ok", true);
        DebugFrameLogger.DebugSnapshot snapshot = frameLogger.snapshot();
        root.addProperty("frame", snapshot.frame());
        root.addProperty("fps", snapshot.fps());
        root.addProperty("frameMs", snapshot.frameMs());
        root.addProperty("screen", snapshot.screen());
        root.addProperty("guiScale", snapshot.guiScale());
        root.addProperty("guiWidth", snapshot.guiWidth());
        root.addProperty("guiHeight", snapshot.guiHeight());
        root.addProperty("theme", theme.palette().name());
        root.addProperty("primaryClientColor", theme.primaryClientColor());
        root.addProperty("frameLog", frameLogger.logFile().toAbsolutePath().toString());
        root.addProperty("logSequence", logs.sequence());
        root.add("frustum", FrustumProbe.snapshot());

        LocalPlayer player = minecraft.player;
        if (player != null) {
            JsonObject playerJson = new JsonObject();
            playerJson.addProperty("name", player.getScoreboardName());
            playerJson.addProperty(
                "gamemode",
                minecraft.gameMode == null ? "none" : minecraft.gameMode.getPlayerMode().name()
            );
            playerJson.addProperty("onFire", player.isOnFire());
            playerJson.addProperty("fireTicks", player.getRemainingFireTicks());
            playerJson.addProperty("fireImmune", player.fireImmune());
            playerJson.addProperty("health", player.getHealth());
            playerJson.addProperty("x", player.getX());
            playerJson.addProperty("y", player.getY());
            playerJson.addProperty("z", player.getZ());
            playerJson.addProperty("yaw", player.getYRot());
            playerJson.addProperty("pitch", player.getXRot());
            root.add("player", playerJson);
        }
        FireOverlayService fire = KurumaCore.fireOverlayService();
        if (fire != null) {
            JsonObject fireJson = new JsonObject();
            fireJson.addProperty("active", fire.active());
            fireJson.addProperty("hidden", fire.hidden());
            fireJson.addProperty("yOffset", fire.yOffset());
            fireJson.addProperty("alpha", fire.alpha());
            root.add("fireOverlay", fireJson);
        }
        JsonArray features = new JsonArray();
        List<Feature> featureList = catalog.features();
        for (int i = 0; i < featureList.size(); i++) {
            Feature feature = featureList.get(i);
            JsonObject featureJson = new JsonObject();
            featureJson.addProperty("id", feature.id());
            featureJson.addProperty("category", feature.category().name());
            featureJson.addProperty("enabled", catalog.isEnabled(feature.id()));
            featureJson.addProperty("bindable", bindings.bindable(feature.id()));
            featureJson.addProperty("bind", bindings.bind(feature.id()));
            JsonArray settings = new JsonArray();
            List<Setting<?>> settingList = feature.settings();
            for (int j = 0; j < settingList.size(); j++) {
                Setting<?> setting = settingList.get(j);
                JsonObject settingJson = new JsonObject();
                settingJson.addProperty("id", setting.id());
                settingJson.addProperty("type", setting.type().name());
                settingJson.addProperty("visible", setting.isVisible());
                settingJson.addProperty("isDefault", setting.isDefault());
                settingJson.add("value", valueJson(setting));
                settings.add(settingJson);
            }
            featureJson.add("settings", settings);
            features.add(featureJson);
        }
        root.add("features", features);
        return root;
    }

    JsonObject execute(String command, JsonObject arguments) {
        return switch (command) {
            case "state" -> state();
            case "open_menu" -> openMenu();
            case "close_menu" -> closeMenu();
            case "menu_tab" -> menuTab(arguments);
            case "clear_chat" -> clearChat();
            case "clear_toasts" -> clearToasts();
            case "hit_result" -> hitResult();
            case "vanilla_particles" -> vanillaParticles(arguments);
            case "clouds" -> clouds(arguments);
            case "open_chat" -> openChat();
            case "open_inventory" -> openInventory();
            case "hide_gui" -> hideGui(arguments);
            case "frustum_reset" -> frustumReset();
            case "trail_cull" -> trailCull(arguments);
            case "raw_pose" -> rawPose(arguments);
            case "gui_bounds" -> guiBounds(arguments);
            case "ghost_raw" -> ghostRaw(arguments);
            case "panel_batch" -> panelBatch(arguments);
            case "text_batch" -> textBatch(arguments);
            case "tablist" -> tablist(arguments);
            case "friend" -> friend(arguments);
            case "client_user" -> clientUser(arguments);
            case "target" -> target(arguments);
            case "target_hit" -> targetHit();
            case "target_use" -> targetUse(arguments);
            case "client_players" -> clientPlayers();
            case "set_setting" -> setSetting(arguments);
            case "set_feature" -> setFeature(arguments);
            case "set_bind" -> setBind(arguments);
            case "select_slot" -> selectSlot(arguments);
            case "server_command" -> serverCommand(arguments);
            case "click" -> click(arguments);
            case "text" -> text(arguments);
            case "key" -> key(arguments);
            case "screenshot" -> screenshot(arguments);
            case "use_item" -> useItem(arguments);
            case "attack" -> attack();
            case "jump" -> jump();
            case "totem" -> totem();
            case "move" -> move(arguments);
            case "perspective" -> perspective(arguments);
            case "logs" -> logs(arguments);
            default -> error("Unknown command: " + command);
        };
    }

    private JsonObject openMenu() {
        boolean opened = KurumaCore.openMenuScreen();
        return result("open_menu", opened);
    }

    private JsonObject closeMenu() {
        minecraft.setScreen(null);
        return result("close_menu", true);
    }

    private JsonObject menuTab(JsonObject arguments) {
        if (!(minecraft.screen instanceof Theme1Screen screen)) {
            return error("Theme 1 menu is not open");
        }
        String tab = arguments.has("tab") ? arguments.get("tab").getAsString() : "home";
        switch (tab) {
            case "home" -> screen.openHomeTab();
            case "personal" -> screen.openPersonalInfoTab();
            case "features" -> screen.openFeaturesTab();
            case "search" -> screen.openSearchTab(
                arguments.has("query") ? arguments.get("query").getAsString() : ""
            );
            default -> {
                return error("Unknown tab: " + tab);
            }
        }
        JsonObject response = result("menu_tab", true);
        response.addProperty("tab", tab);
        if (arguments.has("query")) {
            response.addProperty("query", arguments.get("query").getAsString());
        }
        return response;
    }

    private JsonObject clearChat() {
        minecraft.gui.getChat().clearMessages(true);
        return result("clear_chat", true);
    }

    private JsonObject clearToasts() {
        minecraft.getToastManager().clear();
        return result("clear_toasts", true);
    }

    private JsonObject hitResult() {
        JsonObject response = result("hit_result", true);
        if (minecraft.hitResult == null) {
            response.addProperty("type", "NONE");
            return response;
        }
        response.addProperty("type", minecraft.hitResult.getType().name());
        response.addProperty("x", minecraft.hitResult.getLocation().x);
        response.addProperty("y", minecraft.hitResult.getLocation().y);
        response.addProperty("z", minecraft.hitResult.getLocation().z);
        if (minecraft.hitResult instanceof net.minecraft.world.phys.BlockHitResult block) {
            response.addProperty("blockPos", block.getBlockPos().toShortString());
            if (minecraft.level != null) {
                response.addProperty(
                    "block",
                    minecraft.level.getBlockState(block.getBlockPos()).toString()
                );
            }
        }
        if (minecraft.hitResult instanceof net.minecraft.world.phys.EntityHitResult entity) {
            response.addProperty("entityId", entity.getEntity().getId());
            response.addProperty("entityType", entity.getEntity().getType().toString());
            response.addProperty("entityName", entity.getEntity().getName().getString());
        }
        return response;
    }

    private JsonObject vanillaParticles(JsonObject arguments) {
        String mode = requireString(arguments, "mode");
        net.minecraft.server.level.ParticleStatus status = switch (mode) {
            case "ALL" -> net.minecraft.server.level.ParticleStatus.ALL;
            case "DECREASED" -> net.minecraft.server.level.ParticleStatus.DECREASED;
            case "MINIMAL" -> net.minecraft.server.level.ParticleStatus.MINIMAL;
            default -> null;
        };
        if (status == null) {
            return error("Unknown particle mode: " + mode);
        }
        minecraft.options.particles().set(status);
        JsonObject response = result("vanilla_particles", true);
        response.addProperty("mode", status.name());
        return response;
    }

    private JsonObject clouds(JsonObject arguments) {
        String requested = (arguments.has("mode") ? arguments.get("mode").getAsString() : "OFF")
            .toUpperCase(Locale.ROOT);
        CloudStatus mode;
        try {
            mode = CloudStatus.valueOf(requested);
        } catch (IllegalArgumentException exception) {
            return error("Unknown cloud mode: " + requested);
        }
        minecraft.options.cloudStatus().set(mode);
        JsonObject response = result("clouds", true);
        response.addProperty("mode", mode.name());
        return response;
    }

    private JsonObject openChat() {
        minecraft.openChatScreen(net.minecraft.client.gui.components.ChatComponent.ChatMethod.MESSAGE);
        return result("open_chat", true);
    }

    private JsonObject openInventory() {
        if (minecraft.player == null) {
            return error("No player in world");
        }
        minecraft.setScreen(new InventoryScreen(minecraft.player));
        return result("open_inventory", true);
    }

    private JsonObject clientPlayers() {
        JsonArray players = new JsonArray();
        if (minecraft.level != null) {
            for (Entity entity : minecraft.level.entitiesForRendering()) {
                if (!(entity instanceof AbstractClientPlayer player)) {
                    continue;
                }
                JsonObject entry = new JsonObject();
                entry.addProperty("name", player.getGameProfile().name());
                entry.addProperty("uuid", player.getUUID().toString());
                entry.addProperty("x", player.getX());
                entry.addProperty("y", player.getY());
                entry.addProperty("z", player.getZ());
                players.add(entry);
            }
        }
        JsonObject response = result("client_players", true);
        response.add("players", players);
        return response;
    }

    private JsonObject hideGui(JsonObject arguments) {
        boolean hidden = arguments.has("hidden") && arguments.get("hidden").getAsBoolean();
        minecraft.options.hideGui = hidden;
        return result("hide_gui", true);
    }

    private JsonObject frustumReset() {
        FrustumProbe.reset();
        return result("frustum_reset", true);
    }

    private JsonObject trailCull(JsonObject arguments) {
        boolean enabled = !arguments.has("enabled") || arguments.get("enabled").getAsBoolean();
        TrailsFeature.setCullingEnabled(enabled);
        JsonObject response = result("trail_cull", true);
        response.addProperty("enabled", enabled);
        return response;
    }

    private JsonObject rawPose(JsonObject arguments) {
        boolean enabled = !arguments.has("enabled") || arguments.get("enabled").getAsBoolean();
        WorldGeometry.setRawPoseEnabled(enabled);
        JsonObject response = result("raw_pose", true);
        response.addProperty("enabled", enabled);
        return response;
    }

    private JsonObject guiBounds(JsonObject arguments) {
        boolean enabled = !arguments.has("enabled") || arguments.get("enabled").getAsBoolean();
        GuiBounds.setCachingEnabled(enabled);
        JsonObject response = result("gui_bounds", true);
        response.addProperty("enabled", enabled);
        return response;
    }

    private JsonObject ghostRaw(JsonObject arguments) {
        boolean enabled = !arguments.has("enabled") || arguments.get("enabled").getAsBoolean();
        TargetRenderFeature.setRawGhostsEnabled(enabled);
        JsonObject response = result("ghost_raw", true);
        response.addProperty("enabled", enabled);
        return response;
    }

    private JsonObject panelBatch(JsonObject arguments) {
        boolean enabled = !arguments.has("enabled") || arguments.get("enabled").getAsBoolean();
        KurumaRender.setPanelBatchEnabled(enabled);
        JsonObject response = result("panel_batch", true);
        response.addProperty("enabled", enabled);
        return response;
    }

    private JsonObject textBatch(JsonObject arguments) {
        boolean enabled = !arguments.has("enabled") || arguments.get("enabled").getAsBoolean();
        KurumaRender.setTextBatchEnabled(enabled);
        JsonObject response = result("text_batch", true);
        response.addProperty("enabled", enabled);
        return response;
    }

    private JsonObject tablist(JsonObject arguments) {
        boolean visible = arguments.has("visible") && arguments.get("visible").getAsBoolean();
        DebugTabList.setForced(visible);
        minecraft.options.keyPlayerList.setDown(visible);
        minecraft.gui.getTabList().setVisible(visible);
        return result("tablist", true);
    }

    private JsonObject friend(JsonObject arguments) {
        FriendManagementService service = KurumaCore.friendManagementService();
        if (service == null) {
            return error("Friend service unavailable");
        }
        String action = requireString(arguments, "action");
        String name = arguments.has("name")
            ? arguments.get("name").getAsString()
            : localPlayerName();
        boolean changed = false;
        switch (action) {
            case "add" -> changed = mutate(service, name, true);
            case "remove" -> changed = mutate(service, name, false);
            case "clear" -> {
                service.clearFriends();
                changed = true;
            }
            case "list" -> {
            }
            default -> {
                return error("Unknown action: " + action);
            }
        }
        JsonObject response = result("friend", true);
        response.addProperty("action", action);
        response.addProperty("changed", changed);
        if (name != null) {
            response.addProperty("name", name);
        }
        JsonArray names = new JsonArray();
        for (String friend : service.friendNames()) {
            names.add(friend);
        }
        response.add("friends", names);
        return response;
    }

    private JsonObject clientUser(JsonObject arguments) {
        ClientUserManagementService service = KurumaCore.clientUserManagementService();
        if (service == null) {
            return error("Client-user service unavailable");
        }
        String action = requireString(arguments, "action");
        String name = arguments.has("name")
            ? arguments.get("name").getAsString()
            : localPlayerName();
        boolean changed = false;
        switch (action) {
            case "add" -> changed = mutate(service, name, true);
            case "remove" -> changed = mutate(service, name, false);
            case "clear" -> {
                service.clearClientUsers();
                changed = true;
            }
            case "list" -> {
            }
            default -> {
                return error("Unknown action: " + action);
            }
        }
        JsonObject response = result("client_user", true);
        response.addProperty("action", action);
        response.addProperty("changed", changed);
        if (name != null) {
            response.addProperty("name", name);
        }
        JsonArray names = new JsonArray();
        for (String user : service.clientUsers()) {
            names.add(user);
        }
        response.add("clientUsers", names);
        return response;
    }

    private boolean mutate(FriendManagementService service, String name, boolean add) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Missing 'name' and no local player");
        }
        return add ? service.addFriend(name) : service.removeFriend(name);
    }

    private boolean mutate(ClientUserManagementService service, String name, boolean add) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Missing 'name' and no local player");
        }
        return add ? service.addClientUser(name) : service.removeClientUser(name);
    }

    private String localPlayerName() {
        return minecraft.player == null ? null : minecraft.player.getScoreboardName();
    }

    private JsonObject targetUse(JsonObject arguments) {
        if (debugTarget == null) {
            return error("No debug target");
        }
        float progress = arguments.has("progress")
            ? arguments.get("progress").getAsFloat()
            : 0.5f;
        progress = Math.max(0.0f, Math.min(1.0f, progress));
        debugTarget.setItemSlot(
            EquipmentSlot.MAINHAND,
            new ItemStack(Items.GOLDEN_APPLE)
        );
        debugTarget.startUsingItem(InteractionHand.MAIN_HAND);
        int duration = Math.max(1, debugTarget.getUseItem().getUseDuration(debugTarget));
        int remaining = duration - Math.round(progress * duration);
        try {
            Method flag = LivingEntity.class.getDeclaredMethod(
                "setLivingEntityFlag",
                int.class,
                boolean.class
            );
            flag.setAccessible(true);
            flag.invoke(debugTarget, 1, true);
            flag.invoke(debugTarget, 2, false);
            Field field = LivingEntity.class.getDeclaredField("useItemRemaining");
            field.setAccessible(true);
            field.setInt(debugTarget, remaining);
        } catch (ReflectiveOperationException exception) {
            return error("Unable to set use ticks: " + exception.getMessage());
        }
        JsonObject response = result("target_use", true);
        response.addProperty("duration", duration);
        response.addProperty("remaining", remaining);
        response.addProperty("ticks", debugTarget.getTicksUsingItem(1.0f));
        return response;
    }

    private JsonObject target(JsonObject arguments) {
        if (minecraft.level == null || minecraft.player == null) {
            return error("No level or player");
        }
        if (debugTarget != null) {
            debugTarget.discard();
            debugTarget = null;
        }
        if (arguments.has("remove") && arguments.get("remove").getAsBoolean()) {
            return result("target", true);
        }
        String name = arguments.has("name")
            ? arguments.get("name").getAsString()
            : "LongTargetNameForScissorTest";
        float distance = arguments.has("distance") ? arguments.get("distance").getAsFloat() : 3.0f;
        double x = minecraft.player.getX() + minecraft.player.getLookAngle().x * distance;
        double y = minecraft.player.getY();
        double z = minecraft.player.getZ() + minecraft.player.getLookAngle().z * distance;
        GameProfile profile = new GameProfile(
            UUID.nameUUIDFromBytes(
                ("kuruma:debug-target:" + name).getBytes(StandardCharsets.UTF_8)
            ),
            name
        );
        RemotePlayer target = new RemotePlayer(minecraft.level, profile);
        target.setId(ClientEntityIds.allocate());
        target.setPos(x, y, z);
        target.setYRot(minecraft.player.getYRot() + 180.0f);
        target.setXRot(0.0f);
        target.setYHeadRot(target.getYRot());
        target.setYBodyRot(target.getYRot());
        target.setOldPosAndRot();
        target.setNoGravity(true);
        target.noPhysics = true;
        target.setHealth(20.0f);
        minecraft.level.addEntity(target);
        debugTarget = target;
        JsonObject response = result("target", true);
        response.addProperty("name", name);
        response.addProperty("x", x);
        response.addProperty("y", y);
        response.addProperty("z", z);
        return response;
    }

    private JsonObject targetHit() {
        if (debugTarget == null) {
            return error("No debug target");
        }
        debugTarget.hurtTime = 10;
        debugTarget.setHealth(Math.max(1.0f, debugTarget.getHealth() - 1.0f));
        JsonObject response = result("target_hit", true);
        response.addProperty("health", debugTarget.getHealth());
        return response;
    }

    private JsonObject setSetting(JsonObject arguments) {
        String featureId = requireString(arguments, "feature");
        String settingId = requireString(arguments, "setting");
        JsonElement value = arguments.get("value");
        if (value == null) {
            return error("Missing 'value'");
        }

        Feature feature = findFeature(featureId);
        if (feature == null) {
            return error("Unknown feature: " + featureId);
        }
        Setting<?> setting = findSetting(feature, settingId);
        if (setting == null) {
            return error("Unknown setting: " + settingId);
        }

        Object parsed;
        try {
            parsed = parseValue(setting, value);
        } catch (RuntimeException exception) {
            return error("Invalid value for " + featureId + "." + settingId + ": " + exception.getMessage());
        }

        setValue(setting, parsed);
        JsonObject response = result("set_setting", true);
        response.addProperty("feature", featureId);
        response.addProperty("setting", settingId);
        response.add("value", valueJson(setting));
        return response;
    }

    private JsonObject setFeature(JsonObject arguments) {
        String featureId = requireString(arguments, "feature");
        JsonElement enabledValue = arguments.get("enabled");
        if (enabledValue == null || !enabledValue.isJsonPrimitive()
            || !enabledValue.getAsJsonPrimitive().isBoolean()) {
            return error("Missing boolean 'enabled'");
        }
        Feature feature = findFeature(featureId);
        if (feature == null) {
            return error("Unknown feature: " + featureId);
        }

        boolean enabled = enabledValue.getAsBoolean();
        boolean ok = catalog.setEnabled(featureId, enabled);
        JsonObject response = result("set_feature", ok);
        response.addProperty("feature", featureId);
        response.addProperty("enabled", catalog.isEnabled(featureId));
        return response;
    }

    private JsonObject setBind(JsonObject arguments) {
        String featureId = requireString(arguments, "feature");
        int key = requireInt(arguments, "key");
        Feature feature = findFeature(featureId);
        if (feature == null) {
            return error("Unknown feature: " + featureId);
        }
        try {
            bindings.setBind(featureId, key);
        } catch (IllegalArgumentException exception) {
            return error(exception.getMessage());
        }
        JsonObject response = result("set_bind", true);
        response.addProperty("feature", featureId);
        response.addProperty("bind", bindings.bind(featureId));
        return response;
    }

    private JsonObject serverCommand(JsonObject arguments) {        String command = requireString(arguments, "value");
        if (minecraft.player == null || minecraft.player.connection == null) {
            return error("No local player connection");
        }
        minecraft.player.connection.sendCommand(command);
        JsonObject response = result("server_command", true);
        response.addProperty("value", command);
        return response;
    }

    private JsonElement valueJson(Setting<?> setting) {
        if (setting.type() == SettingType.MULTI_COLOR && setting.value() instanceof MultiColor colors) {
            JsonArray array = new JsonArray(4);
            array.add(colors.color1());
            array.add(colors.color2());
            array.add(colors.color3());
            array.add(colors.color4());
            return array;
        }
        if (setting.type() == SettingType.MULTI_SELECT && setting.value() instanceof MultiSelect<?> selection) {
            JsonArray array = new JsonArray(selection.size());
            for (Enum<?> option : selection.selected()) {
                array.add(option.name());
            }
            return array;
        }
        return GSON.toJsonTree(setting.value());
    }

    private JsonObject click(JsonObject arguments) {
        if (minecraft.screen == null) {
            return error("No screen is open");
        }
        double x = requireNumber(arguments, "x");
        double y = requireNumber(arguments, "y");
        int button = arguments.has("button") ? arguments.get("button").getAsInt() : 0;
        MouseButtonEvent event = new MouseButtonEvent(x, y, new MouseButtonInfo(button, 0));
        boolean clicked = minecraft.screen.mouseClicked(event, false);
        minecraft.screen.mouseReleased(event);
        return result("click", clicked);
    }

    private JsonObject text(JsonObject arguments) {
        if (minecraft.screen == null) {
            return error("No screen is open");
        }
        String value = requireString(arguments, "value");
        for (int index = 0; index < value.length(); ) {
            int codepoint = value.codePointAt(index);
            minecraft.screen.charTyped(new CharacterEvent(codepoint, 0));
            index += Character.charCount(codepoint);
        }
        JsonObject response = result("text", true);
        response.addProperty("value", value);
        return response;
    }

    private JsonObject key(JsonObject arguments) {
        int key = requireInt(arguments, "key");
        int action = arguments.has("action") ? arguments.get("action").getAsInt() : 1;
        int modifiers = arguments.has("modifiers") ? arguments.get("modifiers").getAsInt() : 0;
        KurumaCore.onKeyPressed(key, action);
        if (minecraft.screen != null && action == 1) {
            minecraft.screen.keyPressed(new KeyEvent(key, 0, modifiers));
        }
        return result("key", true);
    }

    private JsonObject selectSlot(JsonObject arguments) {
        if (minecraft.player == null) {
            return error("No player in world");
        }
        int slot = requireInt(arguments, "slot");
        if (slot < 0 || slot > 8) {
            return error("Slot must be in 0..8");
        }
        minecraft.player.getInventory().setSelectedSlot(slot);
        JsonObject response = result("select_slot", true);
        response.addProperty("slot", slot);
        return response;
    }

    private JsonObject useItem(JsonObject arguments) {        if (minecraft.player == null || minecraft.gameMode == null) {
            return error("No player in world");
        }
        if (arguments.has("slot")) {
            int slot = arguments.get("slot").getAsInt();
            if (slot < 0 || slot > 8) {
                return error("Slot must be in 0..8");
            }
            minecraft.player.getInventory().setSelectedSlot(slot);
        }
        minecraft.gameMode.useItem(minecraft.player, InteractionHand.MAIN_HAND);
        return result("use_item", true);
    }

    private JsonObject attack() {
        if (minecraft.player == null || minecraft.gameMode == null) {
            return error("No player in world");
        }
        if (!(minecraft.hitResult instanceof EntityHitResult entityHit)) {
            return error("Crosshair is not on an entity");
        }
        minecraft.gameMode.attack(minecraft.player, entityHit.getEntity());
        return result("attack", true);
    }

    private JsonObject jump() {
        if (minecraft.player == null) {
            return error("No player in world");
        }
        minecraft.player.jumpFromGround();
        return result("jump", true);
    }

    private JsonObject totem() {
        if (minecraft.player == null) {
            return error("No player in world");
        }
        TotemParticleService service = KurumaCore.totemParticleService();
        if (service == null || !service.active()) {
            return error("TotemParticles is not active");
        }
        service.onTotem(minecraft.player);
        return result("totem", true);
    }

    private JsonObject move(JsonObject arguments) {
        if (minecraft.player == null) {
            return error("No player in world");
        }
        double x = arguments.has("x") ? arguments.get("x").getAsDouble() : 0.0;
        double y = arguments.has("y") ? arguments.get("y").getAsDouble() : 0.0;
        double z = arguments.has("z") ? arguments.get("z").getAsDouble() : 0.0;
        minecraft.player.setDeltaMovement(x, y, z);
        return result("move", true);
    }

    private JsonObject perspective(JsonObject arguments) {
        String mode = arguments.has("mode")
            ? arguments.get("mode").getAsString()
            : "THIRD_PERSON_BACK";
        CameraType type = switch (mode) {
            case "FIRST_PERSON" -> CameraType.FIRST_PERSON;
            case "THIRD_PERSON_BACK" -> CameraType.THIRD_PERSON_BACK;
            case "THIRD_PERSON_FRONT" -> CameraType.THIRD_PERSON_FRONT;
            default -> null;
        };
        if (type == null) {
            return error("Unknown perspective: " + mode);
        }
        minecraft.options.setCameraType(type);
        return result("perspective", true);
    }

    private JsonObject screenshot(JsonObject arguments) {
        String requested = arguments.has("path") ? arguments.get("path").getAsString() : null;
        Path path = requested == null
            ? FabricLoader.getInstance()
                .getConfigDir()
                .resolve("kuruma")
                .resolve("debug")
                .resolve("screenshots")
                .resolve(SCREENSHOT_TIME.format(LocalDateTime.now()) + ".png")
            : Path.of(requested);
        try {
            Files.createDirectories(path.getParent());
        } catch (IOException exception) {
            return error("Cannot create screenshot directory: " + exception.getMessage());
        }

        Screenshot.takeScreenshot(minecraft.getMainRenderTarget(), image -> {
            try {
                image.writeToFile(path.toFile());
                logs.add("screenshot", path.toAbsolutePath().toString());
            } catch (IOException exception) {
                LOGGER.error("Kuruma debug screenshot write failed", exception);
            } finally {
                image.close();
            }
        });
        JsonObject response = result("screenshot", true);
        response.addProperty("path", path.toAbsolutePath().toString());
        response.addProperty("pending", true);
        return response;
    }

    private JsonObject logs(JsonObject arguments) {
        int limit = arguments.has("limit") ? arguments.get("limit").getAsInt() : 200;
        JsonArray array = new JsonArray();
        for (String line : logs.snapshot(limit)) {
            array.add(line);
        }
        JsonObject response = new JsonObject();
        response.addProperty("ok", true);
        response.addProperty("sequence", logs.sequence());
        response.add("lines", array);
        return response;
    }

    private Feature findFeature(String id) {
        List<Feature> features = catalog.features();
        for (int i = 0; i < features.size(); i++) {
            if (features.get(i).id().equals(id)) {
                return features.get(i);
            }
        }
        return null;
    }

    private Setting<?> findSetting(Feature feature, String id) {
        List<Setting<?>> settings = feature.settings();
        for (int i = 0; i < settings.size(); i++) {
            if (settings.get(i).id().equals(id)) {
                return settings.get(i);
            }
        }
        return null;
    }

    private Object parseValue(Setting<?> setting, JsonElement value) {
        return switch (setting.type()) {
            case BOOLEAN -> value.getAsBoolean();
            case INTEGER, KEYBIND -> value.getAsInt();
            case FLOAT -> value.getAsFloat();
            case DOUBLE -> value.getAsDouble();
            case STRING -> value.getAsString();
            case COLOR -> value.getAsInt();
            case ENUM -> parseEnum(setting, value.getAsString());
            case MULTI_COLOR -> {
                JsonArray array = value.getAsJsonArray();
                if (array.size() != 4) {
                    throw new IllegalArgumentException("MULTI_COLOR requires 4 values");
                }
                yield MultiColor.of(
                    array.get(0).getAsInt(),
                    array.get(1).getAsInt(),
                    array.get(2).getAsInt(),
                    array.get(3).getAsInt()
                );
            }
            case MULTI_SELECT -> parseMultiSelect(setting, value);
        };
    }

    private MultiSelect<?> parseMultiSelect(Setting<?> setting, JsonElement value) {
        if (!(setting instanceof MultiSelectSetting<?> multiSelect)) {
            throw new IllegalArgumentException("MULTI_SELECT setting has no option metadata");
        }
        JsonArray array = value.getAsJsonArray();
        List<String> names = new java.util.ArrayList<>(array.size());
        for (JsonElement element : array) {
            names.add(element.getAsString());
        }
        return multiSelect.selectionOf(names);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private Object parseEnum(Setting<?> setting, String name) {
        return Enum.valueOf((Class<? extends Enum>) setting.valueType(), name);
    }

    @SuppressWarnings("unchecked")
    private void setValue(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }

    private String requireString(JsonObject object, String key) {
        if (!object.has(key)) {
            throw new IllegalArgumentException("Missing '" + key + "'");
        }
        return object.get(key).getAsString();
    }

    private int requireInt(JsonObject object, String key) {
        if (!object.has(key)) {
            throw new IllegalArgumentException("Missing '" + key + "'");
        }
        return object.get(key).getAsInt();
    }

    private double requireNumber(JsonObject object, String key) {
        if (!object.has(key)) {
            throw new IllegalArgumentException("Missing '" + key + "'");
        }
        return object.get(key).getAsDouble();
    }

    private JsonObject result(String command, boolean ok) {
        JsonObject response = new JsonObject();
        response.addProperty("ok", ok);
        response.addProperty("command", command);
        return response;
    }

    private JsonObject error(String message) {
        JsonObject response = new JsonObject();
        response.addProperty("ok", false);
        response.addProperty("error", message);
        return response;
    }
}
