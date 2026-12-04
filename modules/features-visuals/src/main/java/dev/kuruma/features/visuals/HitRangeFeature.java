package dev.kuruma.features.visuals;

import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.render.Argb;
import dev.kuruma.render.WorldVolume;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;

/**
 * A ground circle that shows how far a hit reaches, drawn on the client only: it reads the reach, it never changes it.
 *
 * <p>Style 6 (the reference's circle): the radius is the player's interaction range, a faint fill and a sharp edge, green
 * while another player's box is within that reach of the eyes and red while none is. The player's own circle can be joined
 * by those of the players near enough to see.
 *
 * <p>Style 5 (the reference's band): a fixed ring of 3.32 blocks round the player, a core band inside a soft wider glow,
 * changing colour while another player stands within it. The reference turns the ring; a ring of equal width looks the same
 * turned, so the turn is not carried over.
 *
 * <p>The rule for what is shown of others (ADR-0353): only players the camera could see, not invisible and not
 * spectating, within {@link MarkRange#BLOCKS} blocks and in line of sight; they alone colour a circle, so a hidden player
 * never changes anything on screen. Circles are depth tested and are not drawn through blocks. The reference's choice to
 * draw its ring through blocks is not carried over for the same reason.
 */
public final class HitRangeFeature extends Feature implements WorldRender.Listener {

    /** Which reference the circle follows. */
    public enum Variant { STYLE5, STYLE6 }

    /** The fixed radius of style 5's band. */
    static final double BAND_RADIUS = 3.32;
    /** How far the glow of style 5's band reaches beyond the core, in core half-widths, and how strong it is. */
    private static final float GLOW_WIDTH = 2.6f;
    private static final float GLOW_ALPHA = 0.22f;
    /** One unit of the band's width setting, in blocks. */
    private static final float BAND_UNIT = 0.045f;
    /** Players kept at most: the local player and those in range. */
    static final int CAPACITY = 32;

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.STYLE6);
    private final BooleanSetting own = settings().bool("own", true);
    private final BooleanSetting others = settings().when(this::circleLook).bool("others", true);
    private final FloatSetting range = settings().when(() -> circleLook() && others.get())
        .steppedFloat("range", 10.0f, 4.0f, MarkRange.BLOCKS, 1.0f);
    private final FloatSetting lift = settings().steppedFloat("lift", 0.02f, 0.0f, 0.5f, 0.01f);
    private final GroupSetting circle = settings().when(this::circleLook).group("circle");
    private final BooleanSetting fill = settings().in(circle).bool("fill", true);
    private final FloatSetting fillAlpha = settings().in(circle).when(fill::get)
        .steppedFloat("fillalpha", 0.25f, 0.0f, 0.8f, 0.05f);
    private final FloatSetting lineWidth = settings().in(circle).steppedFloat("linewidth", 2.0f, 1.0f, 5.0f, 0.5f);
    private final ColorSetting reachColor = settings().in(circle).color("reachcolor", 0xFF3CFF5A);
    private final ColorSetting idleColor = settings().in(circle).color("idlecolor", 0xFFFF3C3C);
    private final GroupSetting band = settings().when(() -> !circleLook()).group("band");
    private final FloatSetting bandWidth = settings().in(band).steppedFloat("bandwidth", 2.0f, 0.5f, 8.0f, 0.1f);
    private final ColorSetting bandColor = settings().in(band).color("bandcolor", 0xC850B4FF);
    private final ColorSetting bandAlert = settings().in(band).color("bandalert", 0xDCFF2D2D);

    private final WorldVolume volume = new WorldVolume();
    /** The players a circle is drawn for, with the radius and whether another player is within reach of each. */
    private final AbstractClientPlayer[] drawn = new AbstractClientPlayer[CAPACITY];
    private final double[] radii = new double[CAPACITY];
    private final boolean[] reached = new boolean[CAPACITY];
    private int drawnCount;
    /** The players that may colour a circle: the local player first, then the others seen. */
    private final AbstractClientPlayer[] seen = new AbstractClientPlayer[CAPACITY];
    private int seenCount;
    private WorldRender renderer;
    private LocalPlayer local;

    public HitRangeFeature() {
        super("hitrange", FeatureCategory.VISUALS);
    }

    private boolean circleLook() {
        return variant.value() == Variant.STYLE6;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        renderer = services.require(WorldRender.class);
        renderer.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (renderer != null) {
            renderer.removeListener(this);
            renderer = null;
        }
        clear();
    }

    private void clear() {
        for (int index = 0; index < drawnCount; index++) {
            drawn[index] = null;
        }
        for (int index = 0; index < seenCount; index++) {
            seen[index] = null;
        }
        drawnCount = 0;
        seenCount = 0;
        local = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft mc = Minecraft.getInstance();
        var player = mc.player;
        clear();
        if (player == null || mc.level == null || mc.getCameraEntity() != player || player.isSpectator() || !player.isAlive()) {
            return;
        }
        local = player;
        if (!own.get() && !(circleLook() && others.get())) {
            return;
        }
        collectSeen(mc);
        if (circleLook()) {
            collectCircles(player);
        } else if (own.get()) {
            add(player, BAND_RADIUS, bandHit(player));
        }
    }

    /** The local player, then every other player that is visible to it and within the border of marks. */
    private void collectSeen(Minecraft mc) {
        seen[seenCount++] = local;
        var players = mc.level.players();
        for (int index = 0; index < players.size() && seenCount < CAPACITY; index++) {
            var other = players.get(index);
            if (other != local && other.isAlive() && !other.isSpectator() && !other.isInvisible() && !other.isInvisibleTo(local)
                && MarkRange.within(local.distanceToSqr(other)) && local.hasLineOfSight(other)) {
                seen[seenCount++] = other;
            }
        }
    }

    private void collectCircles(LocalPlayer player) {
        if (own.get()) {
            add(player, reach(player), reachHit(0));
        }
        if (!others.get()) {
            return;
        }
        double limit = range.get() * range.get();
        for (int index = 1; index < seenCount; index++) {
            var other = seen[index];
            if (local.distanceToSqr(other) <= limit) {
                add(other, reach(other), reachHit(index));
            }
        }
    }

    private void add(AbstractClientPlayer player, double radius, boolean hit) {
        if (drawnCount < CAPACITY) {
            drawn[drawnCount] = player;
            radii[drawnCount] = radius;
            reached[drawnCount] = hit;
            drawnCount++;
        }
    }

    private static double reach(AbstractClientPlayer player) {
        return player.getAttributeValue(Attributes.ENTITY_INTERACTION_RANGE);
    }

    /** Whether the box of any other seen player is within the reach of the eyes of {@code seen[at]}. */
    private boolean reachHit(int at) {
        var from = seen[at];
        double radius = reach(from);
        double x = from.getX();
        double y = from.getEyeY();
        double z = from.getZ();
        for (int index = 0; index < seenCount; index++) {
            if (index != at && ReachProbe.reaches(x, y, z, seen[index].getBoundingBox(), radius)) {
                return true;
            }
        }
        return false;
    }

    /** Whether another seen player stands within the band's radius of the local player. */
    private boolean bandHit(LocalPlayer player) {
        for (int index = 1; index < seenCount; index++) {
            if (player.distanceToSqr(seen[index]) <= BAND_RADIUS * BAND_RADIUS) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft mc = Minecraft.getInstance();
        if (drawnCount == 0 || mc.player != local || mc.getCameraEntity() != local) {
            return;
        }
        float frame = context.partialTick();
        float height = lift.get();
        boolean circleLook = circleLook();
        for (int index = 0; index < drawnCount; index++) {
            var player = drawn[index];
            if (player.isRemoved()) {
                continue;
            }
            double x = Mth.lerp(frame, player.xo, player.getX());
            double y = Mth.lerp(frame, player.yo, player.getY()) + height;
            double z = Mth.lerp(frame, player.zo, player.getZ());
            if (circleLook) {
                int edge = reached[index] ? reachColor.get() : idleColor.get();
                volume.disc(context, x, y, z, radii[index], lineWidth.get(), edge, fill.get() ? Argb.fade(edge, fillAlpha.get()) : 0);
            } else {
                drawBand(context, x, y, z, reached[index] ? bandAlert.get() : bandColor.get());
            }
        }
    }

    private void drawBand(WorldRender.Context context, double x, double y, double z, int color) {
        double half = bandWidth.get() * BAND_UNIT;
        double glow = half * GLOW_WIDTH;
        volume.band(context, x, y, z, Math.max(0.01, BAND_RADIUS - glow), BAND_RADIUS + glow, Argb.fade(color, GLOW_ALPHA));
        volume.band(context, x, y, z, Math.max(0.01, BAND_RADIUS - half), BAND_RADIUS + half, color);
    }
}
