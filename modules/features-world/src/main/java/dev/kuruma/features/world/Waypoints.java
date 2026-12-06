package dev.kuruma.features.world;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import dev.kuruma.api.client.AnyWordArgument;
import dev.kuruma.api.client.ClientCommands;
import dev.kuruma.api.client.ConfigSection;
import dev.kuruma.api.client.ConfigSections;
import dev.kuruma.api.client.LocalWaypoints;
import dev.kuruma.api.client.WaypointIcon;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.hud.GpsView.WaypointHint;
import dev.kuruma.api.hud.GpsView.WaypointLook;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Settings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Named local GPS points shared by the commands, the editor and the HUD. */
final class Waypoints implements ConfigSection, LocalWaypoints {

    enum Arrow { FLAT, SHADED }

    /** Where the point key puts a point: on the block under the crosshair or where the player stands. */
    enum KeyPlace { TARGET, PLAYER }

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/waypoints");
    private static final String ENTRIES = "entries";
    private static final double RANGE_SQUARED = 20.0 * 20.0;
    /** The card stands this far above its point, as its reference sets it over the block. */
    static final double CARD_LIFT = 1.5;
    /** Over this many blocks past the fade distance a point comes back to full opacity. */
    static final double FADE_SPAN = 4.0;
    /** The death point's colour, the sources' red (220, 53, 69). */
    static final int DEATH_COLOR = 0xFFDC3545;
    /** The colour of a point put on the block under the crosshair, the source's green (40, 167, 69). */
    static final int TARGET_COLOR = 0xFF28A745;
    /** How far the crosshair ray looks for that block, as the source does. */
    static final double TARGET_REACH = 500.0;
    private static final Comparator<Seen> FARTHEST_FIRST = Comparator.comparingDouble(Seen::distance).reversed();

    private final EnumSetting<Arrow> arrow;
    private final ColorSetting arrowColor;
    private final ColorSetting textColor;
    private final EnumSetting<WaypointLook> look;
    private final FloatSetting scale;
    private final BooleanSetting fade;
    private final FloatSetting fadeDistance;
    private final BooleanSetting deathPoint;
    private final KeyBindSetting addKey;
    private final EnumSetting<KeyPlace> addPlace;
    private final KeyBindSetting removeKey;
    private boolean wasDead;
    private final List<Seen> seen = new ArrayList<>();
    private final Supplier<Scope> currentScope;
    private final List<Point> points = new ArrayList<>();
    private final List<WaypointHint> visible = new ArrayList<>();
    private final List<WaypointHint> view = Collections.unmodifiableList(visible);
    private Scope snapshotScope;
    private List<Entry> snapshot;
    private Runnable changed = () -> {};
    private ClientLevel lastLevel;
    private Scope scope;
    private float radius = 25.0f;
    private LocalizationService localization;

    Waypoints(Settings settings) {
        this(settings, () -> scope(Minecraft.getInstance()));
    }

    Waypoints(Settings settings, Supplier<Scope> currentScope) {
        this.currentScope = currentScope;
        var group = settings.group("waypoints");
        var options = settings.in(group);
        arrow = options.enumValue("waypointarrow", Arrow.class, Arrow.FLAT);
        arrowColor = options.color("waypointarrowcolor", 0xFFFFFFFF);
        textColor = options.color("waypointtextcolor", 0xFFFFFFFF);
        look = options.enumValue("waypointlook", WaypointLook.class, WaypointLook.STYLE4);
        var placed = options.when(() -> look.value() != WaypointLook.STYLE4);
        scale = placed.floating("waypointscale", 1.0f, 0.5f, 1.5f, 2);
        fade = placed.bool("waypointfade", true);
        fadeDistance = placed.when(fade::get).floating("waypointfadedistance", 3.0f, 0.0f, 10.0f, 0);
        deathPoint = options.bool("waypointdeath", false);
        addKey = options.keyBind("waypointkey", KeyBindSetting.UNBOUND);
        addPlace = options.when(addKey::isBound).enumValue("waypointkeyplace", KeyPlace.class, KeyPlace.TARGET);
        removeKey = options.keyBind("waypointremovekey", KeyBindSetting.UNBOUND);
    }

    /**
     * The point keys, heard while the GPS is on: one puts a new point, the other removes the
     * newest point of this world and dimension. Returns whether the press was one of them.
     */
    boolean keyPressed(int code) {
        boolean add = addKey.isBound() && code == addKey.get();
        boolean drop = !add && removeKey.isBound() && code == removeKey.get();
        Minecraft client = Minecraft.getInstance();
        Scope where = scope();
        LocalPlayer player = client.player;
        if (!add && !drop || where == null || player == null || client.level == null) {
            return false;
        }
        if (drop) {
            Entry removed = removeNewest(where);
            if (removed != null) {
                say("message.gps.waypointremoved", removed.name());
            }
            return true;
        }
        Vec3 at;
        if (addPlace.value() == KeyPlace.TARGET) {
            Vec3 eye = player.getEyePosition(1.0f);
            Vec3 end = eye.add(player.getViewVector(1.0f).scale(TARGET_REACH));
            var hit = client.level.clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
            if (hit.getType() != HitResult.Type.BLOCK) {
                return true;
            }
            at = corner(hit.getBlockPos());
        } else {
            at = corner(player.blockPosition());
        }
        Entry added = addByKey(where, at, addPlace.value());
        if (added != null) {
            say("message.gps.waypointadded", added.name());
        }
        return true;
    }

    private static Vec3 corner(BlockPos block) {
        return new Vec3(block.getX(), block.getY(), block.getZ());
    }

    /**
     * A point named by the smallest free number. On a crosshair block it is green with the run
     * symbol; where the player stands it is plain and takes the arrow colour.
     */
    Entry addByKey(Scope where, Vec3 at, KeyPlace place) {
        int number = 1;
        while (find(where, Integer.toString(number)) != null) {
            number++;
        }
        boolean target = place == KeyPlace.TARGET;
        var entry = new Entry(Integer.toString(number), at, target ? TARGET_COLOR : null, true,
            target ? WaypointIcon.FAST : null);
        return save(where, null, entry) == Result.SAVED ? entry : null;
    }

    /** Removes the newest point of {@code where}, the last in creation order, or returns null when there is none. */
    Entry removeNewest(Scope where) {
        List<Entry> current = entries(where);
        if (current.isEmpty()) {
            return null;
        }
        Entry newest = current.getLast();
        return remove(where, newest) ? newest : null;
    }

    WaypointLook look() {
        return look.value();
    }

    float scale() {
        return scale.get();
    }

    void install(ServiceRegistry services) {
        FeatureCatalog catalog = services.require(FeatureCatalog.class);
        localization = services.require(LocalizationService.class);
        services.require(ConfigSections.class).register(this);
        services.register(LocalWaypoints.class, this);
        ClientCommands commands = services.require(ClientCommands.class);
        for (String name : List.of("wp", "waypoint", "w")) {
            commands.register(syntax(name), args -> command(args, catalog.isEnabled("gps")));
        }
    }

    private static final List<String> COLOURS =
        List.of("red", "green", "blue", "yellow", "white", "cyan", "magenta", "orange", "pink");

    /**
     * The words the chat offers for {@code .wp}: the actions, this world's waypoints to remove or
     * toggle, the player's block coordinates and the colour names to add one.
     */
    private LiteralArgumentBuilder<SharedSuggestionProvider> syntax(String name) {
        SuggestionProvider<SharedSuggestionProvider> names = (context, builder) ->
            SharedSuggestionProvider.suggest(entries(scope()).stream().map(Entry::name), builder);
        SuggestionProvider<SharedSuggestionProvider> colours = (context, builder) ->
            SharedSuggestionProvider.suggest(COLOURS, builder);
        return literal(name).executes(ClientCommands.END)
            .then(literal("help").executes(ClientCommands.END))
            .then(literal("add").then(argument("name", AnyWordArgument.anyWord()).executes(ClientCommands.END)
                .then(argument("colour", AnyWordArgument.anyWord()).suggests(colours).executes(ClientCommands.END))
                .then(coordinate("x", Vec3::x).then(coordinate("y", Vec3::y).then(coordinate("z", Vec3::z)
                    .executes(ClientCommands.END)
                    .then(argument("colour", AnyWordArgument.anyWord()).suggests(colours).executes(ClientCommands.END)))))))
            .then(literal("remove").then(argument("name", AnyWordArgument.anyWord()).suggests(names).executes(ClientCommands.END)))
            .then(literal("toggle").then(argument("name", AnyWordArgument.anyWord()).suggests(names).executes(ClientCommands.END)))
            .then(literal("list").executes(ClientCommands.END))
            .then(literal("clear").executes(ClientCommands.END));
    }

    /** A coordinate offered as the player's own block coordinate. */
    private static RequiredArgumentBuilder<SharedSuggestionProvider, Double> coordinate(
        String name, ToDoubleFunction<Vec3> axis) {
        return RequiredArgumentBuilder.<SharedSuggestionProvider, Double>argument(name, DoubleArgumentType.doubleArg())
            .suggests((context, builder) -> {
                LocalPlayer player = Minecraft.getInstance().player;
                return player == null ? builder.buildFuture()
                    : SharedSuggestionProvider.suggest(List.of(Integer.toString(Mth.floor(axis.applyAsDouble(player.position())))), builder);
            });
    }

    private static LiteralArgumentBuilder<SharedSuggestionProvider> literal(String word) {
        return LiteralArgumentBuilder.literal(word);
    }

    private static <T> RequiredArgumentBuilder<SharedSuggestionProvider, T> argument(String name, ArgumentType<T> type) {
        return RequiredArgumentBuilder.argument(name, type);
    }

    @Override
    public String key() {
        return "waypoints";
    }

    @Override
    public void read(JsonObject stored) {
        points.clear();
        snapshot = null;
        if (!(stored.get(ENTRIES) instanceof JsonArray entries)) {
            return;
        }
        for (var element : entries) {
            if (!(element instanceof JsonObject entry)) {
                continue;
            }
            try {
                Scope world = new Scope(text(entry, "world"), text(entry, "dimension"));
                var value = new Entry(name(text(entry, "name")),
                    position(text(entry, "x"), text(entry, "y"), text(entry, "z")),
                    entry.has("color") ? parseColor(text(entry, "color")) : null,
                    !entry.has("visible") || entry.get("visible").getAsBoolean(), icon(entry));
                if (find(world, value.name()) == null) {
                    points.add(new Point(world, value));
                }
            } catch (IllegalArgumentException | IllegalStateException | UnsupportedOperationException exception) {
                LOGGER.warn("Ignoring an invalid waypoint in the client config", exception);
            }
        }
    }

    /** The stored symbol; none when absent, and none with a warning when the id is unknown. */
    private static WaypointIcon icon(JsonObject entry) {
        if (!entry.has("icon")) {
            return null;
        }
        String id = text(entry, "icon");
        WaypointIcon icon = WaypointIcon.byId(id);
        if (icon == null) {
            LOGGER.warn("Ignoring the unknown waypoint icon '{}' in the client config", id);
        }
        return icon;
    }

    private static String text(JsonObject entry, String key) {
        if (!(entry.get(key) instanceof JsonPrimitive value)) {
            throw new IllegalArgumentException("Missing waypoint field: " + key);
        }
        return value.getAsString();
    }

    @Override
    public void write(JsonObject block) {
        if (points.isEmpty()) {
            block.remove(ENTRIES);
            return;
        }
        JsonArray entries = new JsonArray();
        for (Point point : points) {
            Entry value = point.entry();
            JsonObject entry = new JsonObject();
            entry.addProperty("world", point.scope().world());
            entry.addProperty("dimension", point.scope().dimension());
            entry.addProperty("name", value.name());
            entry.addProperty("x", value.position().x);
            entry.addProperty("y", value.position().y);
            entry.addProperty("z", value.position().z);
            if (value.color() != null) {
                entry.addProperty("color", String.format(Locale.ROOT, "#%06X", value.color() & 0xFFFFFF));
            }
            entry.addProperty("visible", value.visible());
            if (value.icon() != null) {
                entry.addProperty("icon", value.icon().id());
            }
            entries.add(entry);
        }
        block.add(ENTRIES, entries);
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = changed;
    }

    @Override
    public Scope scope() {
        return currentScope.get();
    }

    @Override
    public List<Entry> entries(Scope expected) {
        if (expected == null || !expected.equals(scope())) {
            return List.of();
        }
        if (snapshot == null || !expected.equals(snapshotScope)) {
            snapshot = points.stream().filter(point -> expected.equals(point.scope())).map(Point::entry).toList();
            snapshotScope = expected;
        }
        return snapshot;
    }

    @Override
    public Result save(Scope expected, Entry original, Entry updated) {
        if (expected == null || !expected.equals(scope())) {
            return Result.UNAVAILABLE;
        }
        var previous = original == null ? null : find(expected, original.name());
        if (original != null && (previous == null || !previous.entry().equals(original))) {
            return Result.MISSING;
        }
        if (updated == null || !finite(updated.position())) {
            return Result.INVALID;
        }
        String name;
        try {
            name = name(updated.name());
        } catch (IllegalArgumentException exception) {
            return Result.INVALID;
        }
        Point duplicate = find(expected, name);
        if (duplicate != null && duplicate != previous) {
            return Result.DUPLICATE;
        }
        Integer color = updated.color() == null ? null : updated.color() | 0xFF000000;
        var value = new Entry(name, updated.position(), color, updated.visible(), updated.icon());
        if (previous == null) {
            points.add(new Point(expected, value));
            changed();
        } else if (!previous.entry().equals(value)) {
            points.set(points.indexOf(previous), new Point(expected, value));
            changed();
        }
        return Result.SAVED;
    }

    @Override
    public boolean remove(Scope expected, Entry entry) {
        if (expected == null || !expected.equals(scope()) || entry == null) {
            return false;
        }
        Point found = find(expected, entry.name());
        if (found == null || !found.entry().equals(entry)) {
            return false;
        }
        points.remove(found);
        changed();
        return true;
    }

    private void changed() {
        snapshot = null;
        changed.run();
    }

    List<WaypointHint> visible(Minecraft client) {
        return lastLevel == client.level && client.getCameraEntity() == client.player ? view : List.of();
    }

    void clearView() {
        visible.clear();
        lastLevel = null;
        scope = null;
        radius = 25.0f;
        wasDead = false;
    }

    void tick(Minecraft client) {
        if (lastLevel != client.level) {
            clearView();
            lastLevel = client.level;
            scope = scope(client);
        }
        visible.clear();
        var player = client.player;
        if (scope == null || player == null) {
            return;
        }
        boolean dead = player.isDeadOrDying();
        if (dead && !wasDead && deathPoint.get()) {
            markDeath(scope, player.position(), localization.get("message.gps.waypointdeathname"));
        }
        wasDead = dead;
        if (client.getCameraEntity() != player) {
            return;
        }

        var camera = client.gameRenderer.getMainCamera();
        Vec3 eye = camera.position();
        float reach = (float) Math.min(1.0, player.getDeltaMovement().horizontalDistance() * 2.5);
        radius = Mth.lerp(0.26f, radius, Mth.lerp(reach, 25.0f, 45.0f));
        seen.clear();
        for (Point point : points) {
            Entry value = point.entry();
            if (!value.visible() || !scope.equals(point.scope())
                || player.distanceToSqr(value.position()) > RANGE_SQUARED) {
                continue;
            }
            Vec3 destination = value.position();
            double dx = destination.x - player.getX();
            double dz = destination.z - player.getZ();
            double distance = Math.hypot(dx, dz);
            if (distance < 0.1) {
                continue;
            }
            var hit = lastLevel.clip(new ClipContext(eye, destination, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, player));
            if (hit.getType() != HitResult.Type.MISS && hit.getLocation().distanceToSqr(destination) > 1.0e-6) {
                continue;
            }
            int color = value.color() == null ? arrowColor.get() : value.color();
            String label = String.format(Locale.ROOT, localization.get("message.gps.waypointlabel"), value.name(), Math.round(distance));
            double toPoint = player.position().distanceTo(destination);
            double toCard = player.position().distanceTo(destination.add(0, CARD_LIFT, 0));
            String words = String.format(Locale.ROOT, localization.get(distanceKey(toCard)), meters(toCard));
            var hint = new WaypointHint((float) Mth.atan2(-dx, dz), radius, color, textColor.get(),
                label, arrow.value() == Arrow.SHADED, value.name(), value.icon(), words,
                Long.toString(panelMeters(toPoint)), destination);
            seen.add(new Seen(hint, toPoint));
        }
        seen.sort(FARTHEST_FIRST);
        for (Seen point : seen) {
            visible.add(point.hint());
        }
        seen.clear();
    }

    /**
     * Where a seen point shows this frame for the card and panel looks: the card over the point by
     * {@link #CARD_LIFT}, the panel on it; faded out within the fade distance of the player and
     * back to full over the next {@link #FADE_SPAN} blocks, when that is chosen.
     */
    boolean place(WaypointHint point, Vector3f out, WorldProjection projection, float partial) {
        var player = Minecraft.getInstance().player;
        if (player == null || projection == null) {
            return false;
        }
        Vec3 at = point.position();
        double lift = look.value() == WaypointLook.STYLE6 ? CARD_LIFT : 0;
        if (!projection.project(at.x, at.y + lift, at.z, out)) {
            return false;
        }
        double x = Mth.lerp(partial, player.xo, player.getX());
        double y = Mth.lerp(partial, player.yo, player.getY());
        double z = Mth.lerp(partial, player.zo, player.getZ());
        double distance = Math.sqrt(at.distanceToSqr(x, y, z));
        float alpha = fade.get() ? fadeAlpha(distance, fadeDistance.get()) : 1;
        out.z = alpha;
        return alpha > 0;
    }

    /**
     * Keeps one death point per world and dimension: a new one, or the earlier death point moved
     * here. A point of the player's own under that name stays as it is, and the death is not marked.
     */
    Result markDeath(Scope where, Vec3 at, String name) {
        Point earlier = find(where, name);
        if (earlier != null && earlier.entry().icon() != WaypointIcon.DEATH) {
            LOGGER.warn("Not marking the death: the point '{}' is the player's own", earlier.entry().name());
            return Result.DUPLICATE;
        }
        Entry original = earlier == null ? null : earlier.entry();
        return save(where, original, new Entry(name, at, DEATH_COLOR, true, WaypointIcon.DEATH));
    }

    /** Hidden within {@code hidden} blocks, full from {@link #FADE_SPAN} blocks further, linear between. */
    static float fadeAlpha(double distance, double hidden) {
        if (distance <= hidden) {
            return 0;
        }
        return (float) Math.min(1.0, (distance - hidden) / FADE_SPAN);
    }

    /** The panel's whole metres: rounded to a tenth first, then to a whole, as its reference does. */
    static long panelMeters(double distance) {
        return Math.round(Math.round(distance * 10) / 10.0);
    }

    /** The card's metres, as the words show them: whole, or the lower bound below one. */
    static long meters(double distance) {
        return distance < 1 ? 1 : Math.round(distance);
    }

    /** The lang key of the card's distance in words: below one metre, or by the plural of the whole metres. */
    static String distanceKey(double distance) {
        if (distance < 1) {
            return "message.gps.waypointdistance.under";
        }
        long whole = Math.round(distance);
        long tens = whole % 100;
        long units = whole % 10;
        if (units == 1 && tens != 11) {
            return "message.gps.waypointdistance.one";
        }
        if (units >= 2 && units <= 4 && (tens < 12 || tens > 14)) {
            return "message.gps.waypointdistance.few";
        }
        return "message.gps.waypointdistance.many";
    }

    private void command(List<String> args, boolean gpsEnabled) {
        String action = args.isEmpty() ? "help" : args.getFirst().toLowerCase(Locale.ROOT);
        if (action.equals("help") || action.equals("h")) {
            say("message.gps.waypointusage");
            return;
        }
        if (!gpsEnabled) {
            say("message.gps.waypointdisabled");
            return;
        }
        Minecraft client = Minecraft.getInstance();
        Scope world = scope();
        if (client.player == null || world == null) {
            say("message.gps.waypointworld");
            return;
        }

        try {
            switch (action) {
                case "add", "create", "a" -> add(world, client.player.position(), args);
                case "remove", "delete", "rem", "r", "toggle", "t" -> edit(world, args, action.equals("toggle") || action.equals("t"));
                case "list", "ls", "l" -> list(world);
                case "clear", "c" -> {
                    if (points.removeIf(point -> point.scope().equals(world))) {
                        changed();
                    }
                    say("message.gps.waypointclear");
                }
                default -> say("message.gps.waypointusage");
            }
        } catch (IllegalArgumentException exception) {
            say("message.gps.waypointinvalid");
        }
    }

    private void add(Scope world, Vec3 from, List<String> args) {
        int count = args.size();
        if (count != 2 && count != 3 && count != 5 && count != 6) {
            throw new IllegalArgumentException("Unexpected waypoint arguments");
        }
        String name = name(args.get(1));
        if (find(world, name) != null) {
            say("message.gps.waypointduplicate", name);
            return;
        }
        Vec3 position = count >= 5 ? position(args.get(2), args.get(3), args.get(4)) : from;
        Integer color = count == 3 || count == 6 ? parseColor(args.getLast()) : null;
        Result result = save(world, null, new Entry(name, position, color, true));
        if (result == Result.SAVED) {
            say("message.gps.waypointadded", name);
        }
    }

    private void edit(Scope world, List<String> args, boolean toggle) {
        if (args.size() != 2) {
            throw new IllegalArgumentException("Waypoint name required");
        }
        String name = name(args.get(1));
        Point found = find(world, name);
        if (found == null) {
            say("message.gps.waypointmissing", name);
            return;
        }
        Entry value = found.entry();
        if (toggle) {
            var updated = new Entry(value.name(), value.position(), value.color(), !value.visible(), value.icon());
            if (save(world, value, updated) == Result.SAVED) {
                say(value.visible() ? "message.gps.waypointhidden" : "message.gps.waypointshown", value.name());
            }
        } else if (remove(world, value)) {
            say("message.gps.waypointremoved", value.name());
        }
    }

    private void list(Scope world) {
        say("message.gps.waypointlist");
        for (Entry value : entries(world)) {
            say("message.gps.waypointentry", value.visible() ? "+" : "-", value.name(),
                value.position().x, value.position().y, value.position().z);
        }
    }

    private Point find(Scope world, String name) {
        for (Point point : points) {
            if (point.scope().equals(world) && point.entry().name().equalsIgnoreCase(name)) {
                return point;
            }
        }
        return null;
    }

    private void say(String key, Object... args) {
        var player = Minecraft.getInstance().player;
        if (player != null) {
            player.displayClientMessage(Component.literal(String.format(Locale.ROOT, localization.get(key), args)), false);
        }
    }

    private static Scope scope(Minecraft client) {
        if (client.level == null || client.player == null) {
            return null;
        }
        String dimension = client.level.dimension().identifier().toString();
        var integrated = client.getSingleplayerServer();
        if (integrated != null) {
            var folder = integrated.getWorldPath(LevelResource.ROOT).normalize().getFileName();
            return new Scope("local:" + folder, dimension);
        }
        var server = client.getCurrentServer();
        return server == null ? null : new Scope("remote:" + server.ip.toLowerCase(Locale.ROOT), dimension);
    }

    static String name(String raw) {
        if (raw == null || raw.isBlank() || raw.codePointCount(0, raw.length()) > 24
            || raw.codePoints().anyMatch(code -> Character.isWhitespace(code) || Character.isISOControl(code))) {
            throw new IllegalArgumentException("Invalid waypoint name");
        }
        return raw;
    }

    static Vec3 position(String x, String y, String z) {
        var position = new Vec3(Double.parseDouble(x), Double.parseDouble(y), Double.parseDouble(z));
        if (!finite(position)) {
            throw new IllegalArgumentException("Coordinate is not finite");
        }
        return position;
    }

    private static boolean finite(Vec3 position) {
        return position != null && Double.isFinite(position.x) && Double.isFinite(position.y) && Double.isFinite(position.z);
    }

    static int parseColor(String input) {
        if (input.matches("#[0-9a-fA-F]{6}")) {
            return 0xFF000000 | Integer.parseInt(input.substring(1), 16);
        }
        return switch (input.toLowerCase(Locale.ROOT)) {
            case "red" -> 0xFFFF0000;
            case "green" -> 0xFF00FF00;
            case "blue" -> 0xFF0000FF;
            case "yellow" -> 0xFFFFFF00;
            case "white" -> 0xFFFFFFFF;
            case "cyan" -> 0xFF00FFFF;
            case "magenta" -> 0xFFFF00FF;
            case "orange" -> 0xFFFFC800;
            case "pink" -> 0xFFFFAFAF;
            default -> throw new IllegalArgumentException("Unknown waypoint colour");
        };
    }

    private record Point(Scope scope, Entry entry) {
    }

    private record Seen(WaypointHint hint, double distance) {
    }
}
