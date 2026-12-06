package dev.kuruma.features.world;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.kuruma.api.anim.Style2ShaderTheme;
import dev.kuruma.api.client.ChatMessages;
import dev.kuruma.api.client.ClientCommands;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.GpsView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Camera;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * The reference's GPS: {@code /gps x y z} (or {@code /gps x z}, any height) sets a waypoint and
 * {@code /gps clear} drops it; an arrow by the crosshair turns towards it and a marker shows where
 * it is, with the distance if wanted, and it can clear itself once reached. The arrow and marker
 * are drawn by the HUD style.
 *
 * <p>The style 2 variant is style 2's GPS look: one marker over the waypoint - its pin in a
 * colour of choice or painted with a shader theme - with the distance under it, and a small card
 * with the distance on the screen's edge while the waypoint is out of view (also drawn by the HUD
 * style). In both variants a line can be laid over the ground to the waypoint
 * ({@link GpsRoute}), and "Auto GPS" sets the waypoint - turning the GPS on - from a server message
 * that tells where something appeared, as style 2's does.
 */
public final class GpsFeature extends Feature implements GpsView {

    public enum ArrowType { FILL, OUTLINE }

    /** Style 1's arrow and marker, or style 2's marker. */
    public enum Variant { STYLE1, STYLE2 }

    public enum MarkerColor { NORMAL, SHADER }

    private static final double MARKER_LIFT = 1.15;
    private static final float CLAMP_MARGIN = 12;
    private static final float EDGE_MARGIN = 18;
    private static final float MARKER_SIZE = 28;
    private static final double REBUILD_DISTANCE_SQ = 25.0;
    private static final long REBUILD_MILLIS = 350;
    private static final int LINE_ALPHA = 235;
    /** Style 2's pattern for "appeared at the coordinates x y z" in server messages. */
    private static final Pattern APPEARED = Pattern.compile(
        "(?:Появил(?:ся|ась)|спавн)\\S*\\s+(?:на\\s+)?координат\\S*\\s*:?\\s*[\\[({]?\\s*(-?\\d+)[,\\s]+(-?\\d+)[,\\s]+(-?\\d+)\\s*[\\])}]?",
        Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

    private static final long SWELL_MILLIS = 150;
    private static final float SWELL = 12;

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE1);
    private final java.util.function.BooleanSupplier style1 = () -> variant.value() == Variant.STYLE1;
    private final java.util.function.BooleanSupplier style2 = () -> variant.value() == Variant.STYLE2;
    private final EnumSetting<Anchor> anchor = settings().when(style1).enumValue("anchor", Anchor.class, Anchor.POINT);
    private final GroupSetting arrowGroup = settings().when(style1).group("arrow");
    private final EnumSetting<ArrowType> arrowType = settings().in(arrowGroup).enumValue("arrowtype", ArrowType.class, ArrowType.FILL);
    private final FloatSetting arrowSize = settings().in(arrowGroup).floating("arrowsize", 16, 8, 32);
    private final FloatSetting radius = settings().in(arrowGroup).floating("arrowradius", 50, 30, 100);
    private final GroupSetting markerGroup = settings().when(style1).group("marker");
    private final BooleanSetting showMarker = settings().in(markerGroup).bool("showbeam", true);
    private final FloatSetting markerSize = settings().in(markerGroup).floating("markersize", 16, 8, 32);
    private final GroupSetting distanceGroup = settings().when(style1).group("distance");
    private final BooleanSetting showDistance = settings().in(distanceGroup).bool("showdistance", false);
    private final EnumSetting<DistanceAt> distanceAt = settings().in(distanceGroup)
        .enumValue("distanceposition", DistanceAt.class, DistanceAt.ARROW);
    private final EnumSetting<TextPlace> textPlace = settings().in(distanceGroup)
        .when(() -> showDistance.get() && distanceAt.value() == DistanceAt.ARROW && anchor.value() == Anchor.POINT)
        .enumValue("distancetextposition", TextPlace.class, TextPlace.BOTTOM);
    private final ColorSetting distanceColor = settings().in(distanceGroup).color("distancecolor", 0xFFFFFFFF);
    // Style 2's GPS, with its defaults.
    private final GroupSetting style2Group = settings().when(style2).group("style2");
    private final ColorSetting style2Color = settings().in(style2Group).color("style2color", 0xFFFFFFFF);
    private final FloatSetting style2Size = settings().in(style2Group).floating("style2markersize", 1.0f, 0.5f, 2.5f);
    private final EnumSetting<MarkerColor> markerColor = settings().in(style2Group)
        .enumValue("markercolormode", MarkerColor.class, MarkerColor.NORMAL);
    private final EnumSetting<Style2ShaderTheme> shaderTheme = settings().in(style2Group)
        .when(() -> markerColor.value() == MarkerColor.SHADER)
        .enumValue("shadertheme", Style2ShaderTheme.class, Style2ShaderTheme.COSMOS);
    private final BooleanSetting autoGps = settings().bool("autogps", false);
    private final GroupSetting routeGroup = settings().group("route");
    private final BooleanSetting line = settings().in(routeGroup).bool("line", false);
    private final EnumSetting<GpsRoute.Mode> lineMode = settings().in(routeGroup).when(line::get)
        .enumValue("linemode", GpsRoute.Mode.class, GpsRoute.Mode.OPTIMIZED);
    private final FloatSetting lineWidth = settings().in(routeGroup).when(line::get).floating("linewidth", 2.5f, 1.0f, 5.0f);
    private final GroupSetting autoDeleteGroup = settings().group("autodeletegroup");
    private final BooleanSetting autoDelete = settings().in(autoDeleteGroup).bool("autodelete", false);
    private final FloatSetting autoDeleteDistance = settings().in(autoDeleteGroup).when(autoDelete::get)
        .floating("autodeletedistance", 5, 1, 10);

    private final Waypoints waypoints = new Waypoints(settings());
    private final IntPredicate pointKeys = waypoints::keyPressed;
    private KeyPresses keys;
    private final Vector3f screen = new Vector3f();
    private BlockPos target;
    private boolean anyHeight;
    private float swell;
    private boolean sprinting;
    private long lastFrame;
    private WorldProjection projection;
    private Hud hud;
    private dev.kuruma.api.localization.LocalizationService localization;
    private FeatureCatalog catalog;
    private ClientTheme theme;
    private WorldRender worldRender;
    private final WorldRender.Listener routeDrawer = this::drawRoute;
    private final ChatMessages.Listener chatListener = this::chatMessage;
    private final GpsRoute routes = new GpsRoute();
    private List<Vec3> route = List.of();
    private BlockPos routeAnchor;
    private GpsRoute.Mode routeMode;
    private ClientLevel routeLevel;
    private boolean routeDirty = true;
    private long routeBuiltAt;

    public GpsFeature() {
        super("gps", FeatureCategory.WORLD);
    }

    /** Auto GPS listens while the GPS is off too: a message can turn it on. */
    @Override
    public void onInstalled(ServiceRegistry services) {
        catalog = services.require(FeatureCatalog.class);
        localization = services.require(dev.kuruma.api.localization.LocalizationService.class);
        services.require(ChatMessages.class).addListener(chatListener);
        waypoints.install(services);
        services.require(ClientCommands.class).register(syntax(), this::command);
    }

    /** {@code .gps <x> <y> <z>}, {@code .gps <x> <z>} and {@code .gps clear}, offered at the player's block. */
    private static LiteralArgumentBuilder<SharedSuggestionProvider> syntax() {
        return LiteralArgumentBuilder.<SharedSuggestionProvider>literal("gps")
            .then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("clear").executes(ClientCommands.END))
            .then(coordinate("x", BlockPos::getX)
                .then(coordinate("y", BlockPos::getY).executes(ClientCommands.END)
                    .then(coordinate("z", BlockPos::getZ).executes(ClientCommands.END))));
    }

    private static RequiredArgumentBuilder<SharedSuggestionProvider, Integer> coordinate(
        String name, java.util.function.ToIntFunction<BlockPos> axis) {
        return RequiredArgumentBuilder.<SharedSuggestionProvider, Integer>argument(name, IntegerArgumentType.integer())
            .suggests((context, builder) -> {
                LocalPlayer player = Minecraft.getInstance().player;
                return player == null ? builder.buildFuture()
                    : SharedSuggestionProvider.suggest(List.of(Integer.toString(axis.applyAsInt(player.blockPosition()))), builder);
            });
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        projection = services.require(WorldProjection.class);
        theme = services.require(ClientTheme.class);
        worldRender = services.require(WorldRender.class);
        worldRender.addListener(routeDrawer);
        localization = services.require(dev.kuruma.api.localization.LocalizationService.class);
        hud = services.require(Hud.class);
        hud.show(HudElements.GPS, this);
        keys = services.require(KeyPresses.class);
        keys.addListener(pointKeys);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (hud != null) {
            hud.hide(HudElements.GPS);
        }
        if (worldRender != null) {
            worldRender.removeListener(routeDrawer);
        }
        if (keys != null) {
            keys.removeListener(pointKeys);
        }
        keys = null;
        hud = null;
        worldRender = null;
        dropRoute();
        waypoints.clearView();
    }

    /**
     * Style 2's Auto GPS: a message from the server (unsigned, marked by the game, or naming loot
     * level or coordinates) saying something appeared at x y z sets the waypoint there.
     */
    private void chatMessage(Component message, boolean signed, boolean tagged) {
        if (!autoGps.get()) {
            return;
        }
        String text = message.getString();
        if (text.isEmpty() || signed && !tagged && !text.contains("Уровень лута:") && !text.contains("координат")) {
            return;
        }
        Matcher found = APPEARED.matcher(text);
        if (!found.find() || !fits(found.group(1)) || !fits(found.group(2)) || !fits(found.group(3))) {
            return;
        }
        BlockPos at = new BlockPos(Integer.parseInt(found.group(1)), Integer.parseInt(found.group(2)),
            Integer.parseInt(found.group(3)));
        if (catalog != null && !catalog.isEnabled(id())) {
            catalog.setEnabled(id(), true);
        }
        aim(at, false);
        say("message.gps.set", at.getX(), at.getY(), at.getZ());
    }

    /** Whether a matched number is short enough to be an int (nine digits at most). */
    private static boolean fits(String number) {
        return number.length() <= (number.startsWith("-") ? 10 : 9);
    }

    private void aim(BlockPos at, boolean noHeight) {
        target = at;
        anyHeight = noHeight;
        dropRoute();
    }

    private void dropRoute() {
        route = List.of();
        routeAnchor = null;
        routeMode = null;
        routeLevel = null;
        routeDirty = true;
    }

    private void say(String key, Object... args) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && localization != null) {
            String text = String.format(java.util.Locale.ROOT, localization.get(key), args);
            player.displayClientMessage(Component.literal(text).withStyle(net.minecraft.ChatFormatting.GREEN), false);
        }
    }

    private void command(List<String> args) {
        try {
            if (args.size() == 1 && args.get(0).equalsIgnoreCase("clear")) {
                target = null;
                dropRoute();
                say("message.gps.cleared");
            } else if (args.size() == 3) {
                BlockPos at = new BlockPos(Integer.parseInt(args.get(0)), Integer.parseInt(args.get(1)), Integer.parseInt(args.get(2)));
                turnOn();
                aim(at, false);
                say("message.gps.set", target.getX(), target.getY(), target.getZ());
            } else if (args.size() == 2) {
                BlockPos at = new BlockPos(Integer.parseInt(args.get(0)), 0, Integer.parseInt(args.get(1)));
                turnOn();
                aim(at, true);
                say("message.gps.setnoheight", target.getX(), target.getZ());
            } else {
                say("message.gps.usage");
            }
        } catch (NumberFormatException e) {
            say("message.gps.usage");
        }
    }

    /** A point set from the chat turns the GPS on, as Auto GPS does. */
    private void turnOn() {
        if (catalog != null && !catalog.isEnabled(id())) {
            catalog.setEnabled(id(), true);
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        waypoints.tick(minecraft);
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return;
        }
        sprinting = player.isSprinting();
        if (autoDelete.get() && target != null && distance() <= autoDeleteDistance.get()) {
            target = null;
            dropRoute();
            say("message.gps.targetreached");
        }
        updateRoute(player);
    }

    /**
     * Lays the line again, as style 2 does, at most every 350 ms and only when it is new, its mode
     * changed, or the player has moved five blocks from where it was laid.
     */
    private void updateRoute(LocalPlayer player) {
        ClientLevel level = Minecraft.getInstance().level;
        if (target == null || !line.get() || level == null) {
            if (!route.isEmpty() || routeAnchor != null) {
                dropRoute();
            }
            return;
        }
        if (level != routeLevel || lineMode.value() != routeMode) {
            routeDirty = true;
        }
        long now = System.currentTimeMillis();
        if (now - routeBuiltAt < REBUILD_MILLIS) {
            return;
        }
        BlockPos at = player.blockPosition();
        if (!routeDirty && !route.isEmpty() && routeAnchor != null && routeAnchor.distSqr(at) < REBUILD_DISTANCE_SQ) {
            return;
        }
        routeAnchor = at;
        routeBuiltAt = now;
        routeDirty = false;
        routeMode = lineMode.value();
        routeLevel = level;
        Vec3 start = new Vec3(player.getX(), player.getY() + 0.10, player.getZ());
        Vec3 goal = routes.goal(level, target, anyHeight, start.y);
        route = routes.build(level, start, goal, routeMode);
    }

    /** The line, in the style 2 colour (style 1's accent in style 1), seen through nothing, skipping what is far off. */
    private void drawRoute(WorldRender.Context context) {
        List<Vec3> points = route;
        if (target == null || !line.get() || points.size() < 2) {
            return;
        }
        Vec3 camera = context.camera();
        Minecraft minecraft = Minecraft.getInstance();
        double reach = minecraft.options.getEffectiveRenderDistance() * 16.0 + 96.0;
        double reachSq = reach * reach;
        int rgb = variant.value() == Variant.STYLE2 ? style2Color.value() : theme.accent();
        int color = LINE_ALPHA << 24 | rgb & 0xFFFFFF;
        float width = lineWidth.get();
        VertexConsumer lines = context.buffers().getBuffer(RenderTypes.linesTranslucent());
        PoseStack.Pose pose = context.pose().last();
        Vector3f direction = new Vector3f();
        for (int i = 0; i + 1 < points.size(); i++) {
            Vec3 from = points.get(i);
            Vec3 to = points.get(i + 1);
            if (from.distanceToSqr(camera) > reachSq && to.distanceToSqr(camera) > reachSq) {
                continue;
            }
            double dx = to.x - from.x;
            double dy = to.y - from.y;
            double dz = to.z - from.z;
            if (dx * dx + dy * dy + dz * dz < 1.0e-6) {
                continue;
            }
            direction.set((float) dx, (float) dy, (float) dz).normalize();
            lines.addVertex(pose, (float) (from.x - camera.x), (float) (from.y - camera.y), (float) (from.z - camera.z))
                .setColor(color).setNormal(pose, direction).setLineWidth(width);
            lines.addVertex(pose, (float) (to.x - camera.x), (float) (to.y - camera.y), (float) (to.z - camera.z))
                .setColor(color).setNormal(pose, direction).setLineWidth(width);
        }
    }

    private static float partial() {
        return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
    }

    @Override
    public List<WaypointHint> waypoints() {
        return waypoints.visible(Minecraft.getInstance());
    }

    @Override
    public WaypointLook waypointLook() {
        return waypoints.look();
    }

    @Override
    public float waypointScale() {
        return waypoints.scale();
    }

    @Override
    public boolean placeWaypoint(WaypointHint point, Vector3f out) {
        return waypoints.place(point, out, projection, partial());
    }

    @Override
    public boolean active() {
        return target != null && Minecraft.getInstance().player != null;
    }

    /**
     * Style 2's marker: over the waypoint where it shows on screen, kept 12 units inside the edges;
     * else on the edge 18 units in, the way the reference points there - the waypoint's bearing
     * from the view direction, tipped up or down by how far above or below it is.
     */
    @Override
    public Style2Marker style2Marker() {
        if (variant.value() != Variant.STYLE2 || target == null) {
            return null;
        }
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) {
            return null;
        }
        var window = minecraft.getWindow();
        float width = window.getGuiScaledWidth();
        float height = window.getGuiScaledHeight();
        double markerY = anyHeight ? Mth.lerp(partial(), player.yo, player.getY()) + player.getBbHeight() / 2f
            : target.getY() + MARKER_LIFT;
        double markerX = target.getX() + 0.5;
        double markerZ = target.getZ() + 0.5;
        double dx = markerX - player.getX();
        double dy = anyHeight ? 0 : target.getY() + 0.5 - player.getY();
        double dz = markerZ - player.getZ();
        String label = String.valueOf(Math.round(Math.sqrt(dx * dx + dy * dy + dz * dz)));
        int color = style2Color.value();
        Style2ShaderTheme painted = markerColor.value() == MarkerColor.SHADER ? shaderTheme.value() : null;
        float size = MARKER_SIZE * Math.clamp(style2Size.get(), 0.5f, 2.5f);
        if (projection.project(markerX, markerY, markerZ, screen) && screen.x >= 0 && screen.x <= width
            && screen.y >= 0 && screen.y <= height) {
            return new Style2Marker(Math.clamp(screen.x, CLAMP_MARGIN, width - CLAMP_MARGIN),
                Math.clamp(screen.y, CLAMP_MARGIN, height - CLAMP_MARGIN), false, size, color, painted, label);
        }
        Camera camera = minecraft.gameRenderer.getMainCamera();
        Vec3 eye = camera.position();
        double toX = markerX - eye.x;
        double toZ = markerZ - eye.z;
        double flat = Math.max(0.001, Math.sqrt(toX * toX + toZ * toZ));
        double angle = Math.atan2(toZ, toX) - Math.toRadians(camera.yRot()) - Math.PI / 2;
        float dirX = (float) Math.sin(angle);
        float dirY = (float) -Math.cos(angle) + (float) Mth.clamp((eye.y - markerY) / flat, -0.45, 0.45);
        double length = Math.sqrt(dirX * dirX + dirY * dirY);
        if (!Double.isFinite(length) || length < 1.0e-4) {
            dirX = 0;
            dirY = -1;
            length = 1;
        }
        dirX /= (float) length;
        dirY /= (float) length;
        float centreX = width / 2f;
        float centreY = height / 2f;
        float scale = Float.POSITIVE_INFINITY;
        if (Math.abs(dirX) > 1.0e-3f) {
            scale = Math.min(scale, (centreX - EDGE_MARGIN) / Math.abs(dirX));
        }
        if (Math.abs(dirY) > 1.0e-3f) {
            scale = Math.min(scale, (centreY - EDGE_MARGIN) / Math.abs(dirY));
        }
        if (!Float.isFinite(scale)) {
            scale = 1;
        }
        float x = Math.clamp(centreX + dirX * scale, EDGE_MARGIN, width - EDGE_MARGIN);
        float y = Math.clamp(centreY + dirY * scale, EDGE_MARGIN, height - EDGE_MARGIN);
        return new Style2Marker(x, y, true, size, color, painted, label);
    }

    @Override
    public boolean arrowShown() {
        return Minecraft.getInstance().options.getCameraType().isFirstPerson();
    }

    @Override
    public Anchor anchor() {
        return anchor.value();
    }

    @Override
    public boolean outlineArrow() {
        return arrowType.value() == ArrowType.OUTLINE;
    }

    @Override
    public float arrowSize() {
        return arrowSize.get();
    }

    /** The arrow swells away from the crosshair while sprinting, easing over 150 ms. */
    @Override
    public float radius() {
        long now = System.nanoTime();
        float step = lastFrame == 0 ? 0 : (now - lastFrame) / 1e6f / SWELL_MILLIS;
        lastFrame = now;
        swell = Math.clamp(swell + (sprinting ? step : -step), 0, 1);
        return radius.get() + SWELL * swell * (2 - swell);
    }

    @Override
    public float arrowAngle() {
        LocalPlayer player = Minecraft.getInstance().player;
        float partial = partial();
        double x = target.getX() - Mth.lerp(partial, player.xo, player.getX());
        double z = target.getZ() - Mth.lerp(partial, player.zo, player.getZ());
        float toTarget = (float) -(Math.atan2(x, z) * (180 / Math.PI));
        return toTarget - Mth.lerp(partial, player.yRotO, player.getYRot());
    }

    @Override
    public boolean markerShown() {
        return showMarker.get();
    }

    @Override
    public float markerSize() {
        return markerSize.get();
    }

    private boolean projected() {
        LocalPlayer player = Minecraft.getInstance().player;
        double y = anyHeight ? Mth.lerp(partial(), player.yo, player.getY()) + player.getBbHeight() / 2f : target.getY() + 0.5;
        return projection.project(target.getX() + 0.5, y, target.getZ() + 0.5, screen);
    }

    @Override
    public float markerX() {
        return projected() ? screen.x : Float.NaN;
    }

    @Override
    public float markerY() {
        return projected() ? screen.y : Float.NaN;
    }

    @Override
    public boolean distanceShown() {
        return showDistance.get();
    }

    @Override
    public DistanceAt distanceAt() {
        return distanceAt.value();
    }

    @Override
    public TextPlace textPlace() {
        return textPlace.value();
    }

    @Override
    public int distanceColor() {
        return distanceColor.value();
    }

    @Override
    public float distance() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || target == null) {
            return 0;
        }
        float partial = partial();
        double dx = target.getX() - Mth.lerp(partial, player.xo, player.getX());
        double dz = target.getZ() - Mth.lerp(partial, player.zo, player.getZ());
        return (float) Math.sqrt(dx * dx + dz * dz);
    }
}
