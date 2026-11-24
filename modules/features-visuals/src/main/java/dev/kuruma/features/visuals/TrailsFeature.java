package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayDeque;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The reference's Trails: the player leaves a ribbon as tall as they are (Trail), fading over its
 * lifetime, solid, faded towards the middle or towards the edges; or a stream of glowing sparks
 * (Tail); friends leave theirs too if wanted.
 *
 * <p>Two departures, both for steadier pictures: the lifetime is the setting itself (the reference
 * dropped the fraction, so 1.5 s lasted 1 s), and each point is where the player was, not slid
 * along its piece by the frame's partial tick, which made the whole ribbon shimmer.
 *
 * <p>Or Strange Visuals' Trails for the player ({@link StrangeTrails}): cube pictures with blooms, or a
 * glowing strip along the path (ADR-0025).
 */
public final class TrailsFeature extends Feature implements WorldRender.Listener {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEX }

    public enum Players { TRAIL, TAIL, NONE }

    public enum Style { SOLID, FADED, INVERT }

    public enum Variant { SOUP, STRANGE, SYSTEM, STYLE6 }

    private static final WorldTexture SPARK = WorldTexture.classpath("/assets/kuruma/textures/particles/firefly.png");
    private static final float SPARK_HALF = 0.6f;
    private static final double MAX_DISTANCE_SQR = 64 * 64;

    private final EnumSetting<Variant> variant = settings().enumValue("variant", Variant.class, Variant.SOUP);
    private final WalkTrail walkTrail = new WalkTrail(settings(), () -> variant.value() == Variant.STYLE6,
        () -> this.theme == null ? 0xFFFFFFFF : this.theme.accent());
    private final java.util.function.BooleanSupplier soup = () -> variant.value() == Variant.SOUP;
    private final java.util.function.BooleanSupplier strange = () -> variant.value() == Variant.STRANGE;
    private final GroupSetting colors = settings().when(soup).group("colors");
    private final EnumSetting<ColorMode> colorMode = settings().in(colors).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> colorCount = settings().in(colors).when(this::custom)
        .enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting customColors = settings().in(colors).when(this::custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> colorAnimation = settings().in(colors).when(this::custom)
        .enumValue("coloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting render = settings().when(soup).group("render");
    private final EnumSetting<Players> players = settings().in(render).enumValue("players", Players.class, Players.TRAIL);
    private final BooleanSetting friendTrails = settings().in(render).when(() -> players.value() != Players.NONE)
        .bool("friends", false);
    private final BooleanSetting onlyF5 = settings().in(render).when(this::ribbon).bool("onlyf5", false);
    private final GroupSetting styleGroup = settings().when(() -> soup.getAsBoolean() && ribbon()).group("stylegroup");
    private final EnumSetting<Style> style = settings().in(styleGroup).enumValue("style", Style.class, Style.SOLID);
    private final BooleanSetting renderHalf = settings().in(styleGroup).bool("renderhalf", false);
    private final FloatSetting alphaFactor = settings().in(styleGroup).when(() -> style.value() == Style.INVERT)
        .floating("alphafactor", 50, 0, 100);
    private final FloatSetting trailAlpha = settings().in(styleGroup).floating("alpha", 100, 0, 100);
    private final GroupSetting dimensions = settings().when(() -> soup.getAsBoolean() && ribbon()).group("dimensions");
    private final FloatSetting down = settings().in(dimensions).floating("down", 0, -1, 1);
    private final FloatSetting height = settings().in(dimensions).floating("height", 100, 10, 100);
    private final FloatSetting duration = settings().in(dimensions).floating("duration", 1.5f, 1, 4);
    private final BooleanSetting debugLines = settings().in(dimensions).bool("debuglines", false);
    private final FloatSetting lineWidth = settings().in(dimensions).when(debugLines::get).floating("linewidth", 3, 1.5f, 5);
    // Strange Visuals' Trails, with its defaults.
    private final GroupSetting strangeGroup = settings().when(strange).group("strange");
    private final EnumSetting<StrangeTrails.Mode> strangeMode = settings().in(strangeGroup)
        .enumValue("strangemode", StrangeTrails.Mode.class, StrangeTrails.Mode.PARTICLES);
    private final java.util.function.BooleanSupplier strangeParticles = () -> strangeMode.value() == StrangeTrails.Mode.PARTICLES;
    private final java.util.function.BooleanSupplier strangeStrip = () -> strangeMode.value() == StrangeTrails.Mode.STRIP;
    private final dev.kuruma.api.setting.ColorSetting strangeColor = settings().in(strangeGroup).color("strangecolor", 0xFF83A6E8);
    private final EnumSetting<StrangeTrails.Colors> strangeColors = settings().in(strangeGroup)
        .enumValue("strangecolors", StrangeTrails.Colors.class, StrangeTrails.Colors.CLIENT);
    private final BooleanSetting shaderColors = settings().in(strangeGroup).bool("shadercolors", false);
    private final EnumSetting<StrangeShaderTheme> shaderTheme = settings().in(strangeGroup).when(shaderColors::get)
        .enumValue("shadertheme", StrangeShaderTheme.class, StrangeShaderTheme.COSMOS);
    private final FloatSetting dashLength = settings().in(strangeGroup).when(strangeParticles).floating("dashlength", 0.75f, 0.5f, 1.5f);
    private final FloatSetting dashSize = settings().in(strangeGroup).when(strangeParticles).floating("dashsize", 8.0f, 5.0f, 10.0f);
    private final FloatSetting smoothing = settings().in(strangeGroup).floating("smoothing", 0.2f, 0.1f, 0.5f);
    private final BooleanSetting lighting = settings().in(strangeGroup).when(strangeParticles).bool("lighting", true);
    private final BooleanSetting firstPerson = settings().in(strangeGroup).bool("firstperson", true);
    private final FloatSetting stripHeight = settings().in(strangeGroup).when(strangeStrip).floating("stripheight", 1.0f, 0.6f, 1.3f);
    private final FloatSetting stripLength = settings().in(strangeGroup).when(strangeStrip).floating("striplength", 12.0f, 3.0f, 40.0f);
    private final FloatSetting stripAlpha = settings().in(strangeGroup).when(strangeStrip).floating("stripalpha", 80, 10, 100);
    private final FloatSetting stripLifetime = settings().in(strangeGroup).when(strangeStrip).floating("striplifetime", 3.5f, 1.0f, 10.0f);
    private final BooleanSetting stripOutline = settings().in(strangeGroup).when(strangeStrip).bool("stripoutline", true);
    private final StrangeTrails strangeTrails = new StrangeTrails();
    private final GroupSetting systemGroup = settings().when(this::system).group("systemtrail");
    private final BooleanSetting systemRainbow = settings().in(systemGroup).bool("systemrainbow", false);
    private final ColorSetting systemColor = settings().in(systemGroup).when(() -> !systemRainbow.get())
        .color("systemcolor", 0xFF78B3FF);
    private final IntSetting spawnRate = settings().in(systemGroup).integer("systemspawnrate", 5, 1, 15);
    private final FloatSetting particleSize = settings().in(systemGroup).floating("systemsize", 0.25f, 0.05f, 0.5f, 2);
    private final FloatSetting lifetime = settings().in(systemGroup).floating("systemlifetime", 1f, 0.5f, 3f, 1);
    private final FloatSetting spread = settings().in(systemGroup).floating("systemspread", 0.15f, 0.01f, 0.3f, 2);
    private final FloatSetting gravity = settings().in(systemGroup).floating("systemgravity", 0.01f, 0f, 0.03f, 3);
    private final FloatSetting fadeSpeed = settings().in(systemGroup).floating("systemfadespeed", 1.5f, 0.3f, 2f, 1);
    private final FloatSetting minSpeed = settings().in(systemGroup).floating("systemminspeed", 0.05f, 0f, 0.3f, 2);
    private final FloatSetting spawnHeight = settings().in(systemGroup).floating("systemheight", 0.3f, 0f, 2f, 1);
    private final PearlTrail pearls = new PearlTrail(settings());
    private final SystemParticles systemTrail = new SystemParticles(1500);
    private LocalPlayer systemPlayer;
    private ClientLevel systemLevel;
    private Vec3 priorPosition;
    private dev.kuruma.api.client.Overrides overrides;

    /** Each player's points; {@link #points} is the one being worked on. */
    private final java.util.Map<net.minecraft.world.entity.player.Player, ArrayDeque<Point>> trails = new java.util.IdentityHashMap<>();
    private ArrayDeque<Point> points = new ArrayDeque<>();
    private final Quaternionf rotation = new Quaternionf();
    private final Vector3f corner = new Vector3f();
    private final Vector3f normal = new Vector3f();
    private WorldRender world;
    private dev.kuruma.api.client.Friends friends;
    private ClientTheme theme;
    private Point[] scratch = new Point[64];

    public TrailsFeature() {
        super("trails", FeatureCategory.VISUALS);
        variant.addListener(ignored -> clearSystemTrail());
    }

    private boolean system() {
        return variant.value() == Variant.SYSTEM;
    }

    private void clearSystemTrail() {
        systemTrail.clear();
        systemPlayer = null;
        systemLevel = null;
        priorPosition = null;
    }

    private boolean custom() {
        return colorMode.value() == ColorMode.CUSTOM;
    }

    private boolean ribbon() {
        return players.value() == Players.TRAIL;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        world = services.require(WorldRender.class);
        friends = services.require(dev.kuruma.api.client.Friends.class);
        overrides = services.require(dev.kuruma.api.client.Overrides.class);
        world.addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (world != null) {
            world.removeListener(this);
        }
        world = null;
        trails.clear();
        strangeTrails.reset();
        clearSystemTrail();
        pearls.clear();
        walkTrail.clear();
    }

    /** The players with trails now: the local player and, if wanted, friends in the world. */
    private java.util.List<net.minecraft.world.entity.player.Player> trailed(Minecraft minecraft) {
        java.util.List<net.minecraft.world.entity.player.Player> result = new java.util.ArrayList<>();
        result.add(minecraft.player);
        if (friendTrails.get() && friends != null) {
            for (net.minecraft.world.entity.player.Player other : minecraft.level.players()) {
                if (other != minecraft.player && friends.isFriend(other)) {
                    result.add(other);
                }
            }
        }
        return result;
    }

    /** Drops the trails of players gone or no longer trailed once they have faded. */
    private void forget(java.util.List<net.minecraft.world.entity.player.Player> kept) {
        trails.entrySet().removeIf(entry -> entry.getKey().isRemoved()
            || !kept.contains(entry.getKey()) && entry.getValue().isEmpty());
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        EffectLimits limits = EffectLimits.of(overrides);
        pearls.tick(minecraft, limits);
        walkTrail.tick(overrides);
        if (variant.value() == Variant.STYLE6) {
            trails.clear();
            strangeTrails.reset();
            clearSystemTrail();
            return;
        }
        if (system()) {
            tickSystemTrail(minecraft.player, minecraft.level, limits);
            return;
        }
        if (minecraft.player == null || minecraft.level == null) {
            return;
        }
        if (strange.getAsBoolean()) {
            trails.clear();
            strangeTrails.tick(strangeLook());
            return;
        }
        strangeTrails.reset();
        long now = System.currentTimeMillis();
        java.util.List<net.minecraft.world.entity.player.Player> trailed = trailed(minecraft);
        if (players.value() == Players.TAIL) {
            for (net.minecraft.world.entity.player.Player player : trailed) {
                points = trails.computeIfAbsent(player, key -> new ArrayDeque<>());
                add(player, player.position(), new Vec3(player.xo, player.yo, player.zo));
            }
        }
        for (ArrayDeque<Point> trail : trails.values()) {
            points = trail;
            expire(now);
        }
        forget(trailed);
    }

    private void tickSystemTrail(LocalPlayer player, ClientLevel level, EffectLimits limits) {
        if (player != systemPlayer || level != systemLevel) {
            clearSystemTrail();
            systemPlayer = player;
            systemLevel = level;
        }
        int count = limits.particles(spawnRate.get());
        if (player == null || count == 0) {
            systemTrail.clear();
            priorPosition = null;
            return;
        }
        Vec3 position = player.position();
        if (priorPosition != null && movedHorizontally(priorPosition, position, minSpeed.get())) {
            systemTrail.leaveTrail(position, count, spread.get(), gravity.get(), spawnHeight.get());
        }
        priorPosition = position;
    }

    static boolean movedHorizontally(Vec3 start, Vec3 end, float minimum) {
        double dx = end.x - start.x;
        double dz = end.z - start.z;
        return dx * dx + dz * dz >= (double) minimum * minimum;
    }

    /** The reference's test: the local player by its motion, others by having moved since the last tick. */
    private static boolean moving(net.minecraft.world.entity.player.Player player) {
        if (player instanceof LocalPlayer) {
            Vec3 motion = player.getDeltaMovement();
            return motion.x != 0 || motion.z != 0;
        }
        return player.getX() != player.xo || player.getZ() != player.zo;
    }

    /** Adds the pieces from the last point (or {@code start}) to {@code to}, at most ten, about a third of a block each. */
    private void add(net.minecraft.world.entity.player.Player player, Vec3 to, Vec3 start) {
        if (!moving(player)) {
            return;
        }
        Vec3 from = points.isEmpty() ? start : points.peekLast().at;
        long now = System.currentTimeMillis();
        long lifetime = (long) (duration.get() * 1000);
        int color = custom() ? customColors.value().get(0) : theme.accent();
        int pieces = Math.min(10, Math.max(1, (int) Math.ceil(from.distanceTo(to) * 3.0)));
        for (int i = 1; i <= pieces; i++) {
            double t = (double) i / pieces;
            points.addLast(new Point(new Vec3(from.x + (to.x - from.x) * t, from.y + (to.y - from.y) * t,
                from.z + (to.z - from.z) * t), color | 0xFF000000, player.getBbHeight(), now, lifetime));
        }
    }

    private void expire(long now) {
        while (!points.isEmpty() && now - points.peekFirst().born >= points.peekFirst().lifetime) {
            points.removeFirst();
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        Minecraft minecraft = Minecraft.getInstance();
        EffectLimits limits = EffectLimits.of(overrides);
        pearls.render(minecraft, context, limits);
        if (variant.value() == Variant.STYLE6) {
            walkTrail.render(context);
            return;
        }
        if (system()) {
            if (minecraft.player != null && minecraft.player == systemPlayer && minecraft.level == systemLevel) {
                systemTrail.render(context, minecraft.gameRenderer.getMainCamera(), lifetime.get(), particleSize.get(),
                    fadeSpeed.get(), systemColor.get(), systemRainbow.get(), !limits.skipTrailBloom());
            }
            return;
        }
        if (strange.getAsBoolean()) {
            strangeTrails.render(context, strangeLook());
            return;
        }
        if (minecraft.player == null || minecraft.level == null || players.value() == Players.NONE) {
            return;
        }
        long now = System.currentTimeMillis();
        boolean firstPerson = minecraft.options.getCameraType().isFirstPerson();
        for (net.minecraft.world.entity.player.Player player : trailed(minecraft)) {
            boolean self = player == minecraft.player;
            points = trails.computeIfAbsent(player, key -> new ArrayDeque<>());
            boolean near = player.distanceToSqr(context.camera()) <= MAX_DISTANCE_SQR;
            if (players.value() == Players.TRAIL) {
                boolean shown = !self || !onlyF5.get() || !firstPerson;
                if (shown) {
                    add(player, player.getPosition(context.partialTick()), new Vec3(player.xo, player.yo, player.zo));
                }
                expire(now);
                if (shown && near && points.size() >= 2) {
                    ribbon(context, now);
                }
            } else if ((!self || !firstPerson) && near && !points.isEmpty()) {
                sparks(context, now);
            }
        }
    }

    private StrangeTrails.Look strangeLook() {
        var limits = dev.kuruma.api.client.OverrideSlots.EffectLimits.of(overrides);
        return new StrangeTrails.Look(strangeMode.value(), strangeColor.get(), strangeColors.value(),
            shaderColors.get() ? shaderTheme.value() : null, dashLength.get(), dashSize.get(), smoothing.get(), lighting.get(),
            firstPerson.get(), stripHeight.get(), stripLength.get(), stripAlpha.get(), stripLifetime.get(), stripOutline.get(),
            limits.limitWorldEffects(), limits.skipTrailBloom());
    }

    private Point[] snapshot() {
        if (scratch.length < points.size()) {
            scratch = new Point[Math.max(points.size(), scratch.length * 2)];
        }
        return points.toArray(scratch);
    }

    private static float progress(Point point, long now) {
        return Math.min(1.0f, (float) (now - point.born) / point.lifetime);
    }

    /** The ribbon colour of a point: the custom wave, the custom colours along its age, or the accent. */
    private int ribbonColor(Point point, float progress, int[] palette, long now) {
        if (palette == null) {
            return theme.accent() | 0xFF000000;
        }
        if (colorAnimation.value() == ColorAnimation.WAVE) {
            return ColorCycles.wave(palette, now);
        }
        float index = progress * palette.length;
        int first = Math.min((int) index, palette.length - 1);
        int second = Math.min(first + 1, palette.length - 1);
        return ColorCycles.mix(palette[first], palette[second], index - (int) index);
    }

    private int[] palette() {
        if (!custom()) {
            return null;
        }
        int count = colorCount.value().ordinal() + 1;
        int[] result = new int[count];
        for (int i = 0; i < count; i++) {
            result[i] = customColors.value().get(i);
        }
        return result;
    }

    /** The reference's alpha down the ribbon at {@code relative} height (0 bottom, 0.5 middle, 1 top), 0..255. */
    private int bandAlpha(float relative, float invertFloor) {
        return switch (style.value()) {
            case SOLID -> 255;
            case FADED -> relative <= 0.5f ? (int) ((1.0f - relative / 0.5f) * 255) : (int) ((relative - 0.5f) / 0.5f * 255);
            case INVERT -> {
                int floor = (int) (255 * invertFloor);
                yield relative <= 0.5f ? (int) (floor + relative / 0.5f * (255 - floor))
                    : (int) (255 - (relative - 0.5f) / 0.5f * (255 - floor));
            }
        };
    }

    private void ribbon(WorldRender.Context context, long now) {
        int count = points.size();
        Point[] list = snapshot();
        int[] palette = palette();
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        float share = height.get() / 100f;
        float lift = down.get();
        float base = (int) (255 * (trailAlpha.get() / 100f));
        float floor = alphaFactor.get() / 100f;
        boolean half = renderHalf.get();
        int bottomShape = bandAlpha(0, floor);
        int middleShape = bandAlpha(0.5f, floor);
        int topShape = half ? 0 : bandAlpha(1, floor);
        VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
        for (int i = 0; i < count; i++) {
            Point point = list[i];
            float progress = progress(point, now);
            point.color = ribbonColor(point, progress, palette, now) & 0x00FFFFFF;
            point.alpha = (1 - progress) * base;
            point.tall = point.height * share;
            point.x = (float) (point.at.x - camera.x);
            point.y = (float) (point.at.y - camera.y) + point.height / 2.0f - point.tall / 2.0f + lift;
            point.z = (float) (point.at.z - camera.z);
        }
        for (int i = 0; i < count - 1; i++) {
            Point a = list[i];
            Point b = list[i + 1];
            int ab = alpha(bottomShape, a.alpha);
            int am = alpha(middleShape, a.alpha);
            int bb = alpha(bottomShape, b.alpha);
            int bm = alpha(middleShape, b.alpha);
            quads.addVertex(pose, a.x, a.y, a.z).setColor(a.color | ab << 24);
            quads.addVertex(pose, b.x, b.y, b.z).setColor(b.color | bb << 24);
            quads.addVertex(pose, b.x, b.y + b.tall / 2, b.z).setColor(b.color | bm << 24);
            quads.addVertex(pose, a.x, a.y + a.tall / 2, a.z).setColor(a.color | am << 24);
            if (!half) {
                int at = alpha(topShape, a.alpha);
                int bt = alpha(topShape, b.alpha);
                quads.addVertex(pose, a.x, a.y + a.tall / 2, a.z).setColor(a.color | am << 24);
                quads.addVertex(pose, b.x, b.y + b.tall / 2, b.z).setColor(b.color | bm << 24);
                quads.addVertex(pose, b.x, b.y + b.tall, b.z).setColor(b.color | bt << 24);
                quads.addVertex(pose, a.x, a.y + a.tall, a.z).setColor(a.color | at << 24);
            }
        }
        if (debugLines.get()) {
            VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
            float width = lineWidth.get();
            for (int i = 0; i < count - 1; i++) {
                Point a = list[i];
                Point b = list[i + 1];
                float alpha = ((1 - progress(a, now)) + (1 - progress(b, now))) / 2;
                int color = (int) (alpha * 255) << 24 | ((a.color >> 16 & 0xFF) + (b.color >> 16 & 0xFF)) / 2 << 16
                    | ((a.color >> 8 & 0xFF) + (b.color >> 8 & 0xFF)) / 2 << 8 | ((a.color & 0xFF) + (b.color & 0xFF)) / 2;
                line(lines, pose, a.x, a.y, a.z, b.x, b.y, b.z, color, width);
                if (!half) {
                    line(lines, pose, a.x, a.y + a.tall, a.z, b.x, b.y + b.tall, b.z, color, width);
                }
            }
        }
        java.util.Arrays.fill(list, 0, count, null);
    }

    private static int alpha(int shape, float factor) {
        return Math.clamp((int) (shape * (factor / 255.0f)), 0, 255);
    }

    private void line(VertexConsumer lines, PoseStack.Pose pose, float x1, float y1, float z1,
                      float x2, float y2, float z2, int color, float width) {
        normal.set(x2 - x1, y2 - y1, z2 - z1);
        if (normal.lengthSquared() > 0) {
            normal.normalize();
        }
        lines.addVertex(pose, x1, y1, z1).setColor(color).setNormal(pose, normal).setLineWidth(width);
        lines.addVertex(pose, x2, y2, z2).setColor(color).setNormal(pose, normal).setLineWidth(width);
    }

    private void sparks(WorldRender.Context context, long now) {
        RenderType type = SPARK.type(WorldPipelines.Blend.ADD, true);
        if (type == null) {
            return;
        }
        int[] palette = palette();
        boolean wave = colorAnimation.value() == ColorAnimation.WAVE;
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        rotation.set(Minecraft.getInstance().gameRenderer.getMainCamera().rotation());
        VertexConsumer consumer = context.buffers().getBuffer(type);
        for (Iterator<Point> it = points.iterator(); it.hasNext(); ) {
            Point point = it.next();
            float progress = progress(point, now);
            float alpha = 1 - progress;
            int c1;
            int c2;
            int c3;
            int c4;
            if (palette != null && !wave && palette.length > 1) {
                c1 = ColorCycles.fade(ColorCycles.around(palette, 0, now), alpha);
                c2 = ColorCycles.fade(ColorCycles.around(palette, 90, now), alpha);
                c3 = ColorCycles.fade(ColorCycles.around(palette, 180, now), alpha);
                c4 = ColorCycles.fade(ColorCycles.around(palette, 270, now), alpha);
            } else {
                int color = palette != null ? ColorCycles.fade(ColorCycles.wave(palette, now), alpha)
                    : toWhite(point.base, (float) Math.pow(1f - progress, 2f)) & 0x00FFFFFF | (int) (alpha * 255) << 24;
                c1 = c2 = c3 = c4 = color;
            }
            float x = (float) (point.at.x - camera.x);
            float y = (float) (point.at.y - camera.y + 0.9f);
            float z = (float) (point.at.z - camera.z);
            spark(consumer, pose, x, y, z, -SPARK_HALF, SPARK_HALF, 0, 1, c1);
            spark(consumer, pose, x, y, z, SPARK_HALF, SPARK_HALF, 1, 1, c2);
            spark(consumer, pose, x, y, z, SPARK_HALF, -SPARK_HALF, 1, 0, c3);
            spark(consumer, pose, x, y, z, -SPARK_HALF, -SPARK_HALF, 0, 0, c4);
        }
    }

    private void spark(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z,
                       float u, float v, float texU, float texV, int color) {
        // Camera-facing; mirrored left to right as the reference's billboard is.
        Vector3f offset = rotation.transform(corner.set(-u, v, 0));
        consumer.addVertex(pose, x + offset.x, y + offset.y, z + offset.z).setUv(texU, texV).setColor(color);
    }

    /** Towards white by {@code t}, each channel truncated, opaque. */
    private static int toWhite(int argb, float t) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int b = argb & 0xFF;
        return 0xFF000000 | (int) (r + (255 - r) * t) << 16 | (int) (g + (255 - g) * t) << 8 | (int) (b + (255 - b) * t);
    }

    private static final class Point {
        final Vec3 at;
        final int base;
        final float height;
        final long born;
        final long lifetime;
        int color;
        float alpha;
        float tall;
        float x;
        float y;
        float z;

        Point(Vec3 at, int base, float height, long born, long lifetime) {
            this.at = at;
            this.base = base;
            this.height = height;
            this.born = born;
            this.lifetime = lifetime;
        }
    }
}
