package dev.kuruma.features.world;

import dev.kuruma.api.client.ClientCommands;
import dev.kuruma.api.client.WorldProjection;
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
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

/**
 * The reference's GPS: {@code /gps x y z} (or {@code /gps x z}, any height) sets a waypoint and
 * {@code /gps clear} drops it; an arrow by the crosshair turns towards it and a marker shows where
 * it is, with the distance if wanted, and it can clear itself once reached. The arrow and marker
 * are drawn by the HUD style.
 */
public final class GpsFeature extends Feature implements GpsView {

    public enum ArrowType { FILL, OUTLINE }

    private static final long SWELL_MILLIS = 150;
    private static final float SWELL = 12;

    private final EnumSetting<Anchor> anchor = settings().enumValue("anchor", Anchor.class, Anchor.POINT);
    private final GroupSetting arrowGroup = settings().group("arrow");
    private final EnumSetting<ArrowType> arrowType = settings().in(arrowGroup).enumValue("arrowtype", ArrowType.class, ArrowType.FILL);
    private final FloatSetting arrowSize = settings().in(arrowGroup).floating("arrowsize", 16, 8, 32);
    private final FloatSetting radius = settings().in(arrowGroup).floating("arrowradius", 50, 30, 100);
    private final GroupSetting markerGroup = settings().group("marker");
    private final BooleanSetting showMarker = settings().in(markerGroup).bool("showbeam", true);
    private final FloatSetting markerSize = settings().in(markerGroup).floating("markersize", 16, 8, 32);
    private final GroupSetting distanceGroup = settings().group("distance");
    private final BooleanSetting showDistance = settings().in(distanceGroup).bool("showdistance", false);
    private final EnumSetting<DistanceAt> distanceAt = settings().in(distanceGroup)
        .enumValue("distanceposition", DistanceAt.class, DistanceAt.ARROW);
    private final EnumSetting<TextPlace> textPlace = settings().in(distanceGroup)
        .when(() -> showDistance.get() && distanceAt.value() == DistanceAt.ARROW && anchor.value() == Anchor.POINT)
        .enumValue("distancetextposition", TextPlace.class, TextPlace.BOTTOM);
    private final ColorSetting distanceColor = settings().in(distanceGroup).color("distancecolor", 0xFFFFFFFF);
    private final GroupSetting autoDeleteGroup = settings().group("autodeletegroup");
    private final BooleanSetting autoDelete = settings().in(autoDeleteGroup).bool("autodelete", false);
    private final FloatSetting autoDeleteDistance = settings().in(autoDeleteGroup).when(autoDelete::get)
        .floating("autodeletedistance", 5, 1, 10);

    private final Vector3f screen = new Vector3f();
    private BlockPos target;
    private boolean anyHeight;
    private float swell;
    private boolean sprinting;
    private long lastFrame;
    private ClientCommands commands;
    private WorldProjection projection;
    private Hud hud;
    private dev.kuruma.api.localization.LocalizationService localization;

    public GpsFeature() {
        super("gps", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        projection = services.require(WorldProjection.class);
        localization = services.require(dev.kuruma.api.localization.LocalizationService.class);
        commands = services.require(ClientCommands.class);
        commands.register("gps", this::command);
        hud = services.require(Hud.class);
        hud.show(HudElements.GPS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (commands != null) {
            commands.unregister("gps");
        }
        if (hud != null) {
            hud.hide(HudElements.GPS);
        }
        commands = null;
        hud = null;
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
                say("message.gps.cleared");
            } else if (args.size() == 3) {
                target = new BlockPos(Integer.parseInt(args.get(0)), Integer.parseInt(args.get(1)), Integer.parseInt(args.get(2)));
                anyHeight = false;
                say("message.gps.set", target.getX(), target.getY(), target.getZ());
            } else if (args.size() == 2) {
                target = new BlockPos(Integer.parseInt(args.get(0)), 0, Integer.parseInt(args.get(1)));
                anyHeight = true;
                say("message.gps.setnoheight", target.getX(), target.getZ());
            } else {
                say("message.gps.usage");
            }
        } catch (NumberFormatException e) {
            say("message.gps.usage");
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        sprinting = player.isSprinting();
        if (autoDelete.get() && target != null && distance() <= autoDeleteDistance.get()) {
            target = null;
            say("message.gps.targetreached");
        }
    }

    private static float partial() {
        return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
    }

    @Override
    public boolean active() {
        return target != null && Minecraft.getInstance().player != null;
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
