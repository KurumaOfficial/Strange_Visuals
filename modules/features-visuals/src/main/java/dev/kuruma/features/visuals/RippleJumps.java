package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.render.JumpFrostPrints;
import dev.kuruma.render.JumpLotusFlowers;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;

/**
 * The sixth style's Jump Circles (ADR-0100) inside JumpCircles: on the player's own jump, a flat
 * textured circle growing out on the ground with an exponential ease while it fades, a burst of
 * particles from the feet, both, or a wave running out through the ground: the tops of the solid
 * blocks inside a spreading spherical shell light up, brightest in the middle of the shell. Or, from
 * the 2.0 reference (ADR-0203), a frost print: an ice crystal growing on the ground, melting away;
 * prints already on the ground play out when another mode is chosen.
 */
final class RippleJumps {

    /** What a jump leaves, in the reference's order. */
    enum Mode { CIRCLE, PARTICLES, CIRCLE_AND_PARTICLES, BLOCK_WAVE, SHADER_WAVE, FROST, LOTUS }

    private static final WorldTexture JUMP = WorldTexture.classpath("/assets/kuruma/textures/jumpcircles/style6_jump.png");
    /** How far a block's top is grown for the wave. */
    static final double WAVE_GROW = 0.005;
    /** Reach of a jump burst's random direction box before it is scaled. */
    static final double BURST_BOX = 0.15;
    /** The frost print's default colour: pale ice blue. */
    static final int FROST_COLOR = 0xFFA8DCFF;
    /** The lotus flower's default colour: soft pink. */
    static final int LOTUS_COLOR = 0xFFFF8FC8;

    private final BooleanSupplier active;
    private final IntSupplier accent;
    private final EnumSetting<Mode> mode;
    private final BooleanSetting firstPerson;
    private final FloatSetting radius;
    private final FloatSetting speed;
    private final BooleanSetting circleClient;
    private final ColorSetting circleColor;
    private final EnumSetting<TexturedParticles.Texture> particleTexture;
    private final EnumSetting<TexturedParticles.Motion> particleMotion;
    private final FloatSetting particleCount;
    private final FloatSetting particleSize;
    private final FloatSetting particleLifetime;
    private final FloatSetting particleSpread;
    private final BooleanSetting particleClient;
    private final ColorSetting particleColor;
    private final FloatSetting waveRadius;
    private final FloatSetting waveSpeed;
    private final FloatSetting ringWidth;
    private final BooleanSetting waveOutline;
    private final FloatSetting waveLineWidth;
    private final BooleanSetting waveFill;
    private final FloatSetting waveFillAlpha;
    private final BooleanSetting waveClient;
    private final ColorSetting waveColor;
    private final FloatSetting shaderSpeed;
    private final FloatSetting shaderRadius;
    private final FloatSetting shaderAmplitude;
    private final FloatSetting shaderWidth;
    private final FloatSetting shaderLifetime;
    private final FloatSetting frostSize;
    private final FloatSetting frostDuration;
    private final ColorSetting frostColor;
    private final FloatSetting lotusSize;
    private final FloatSetting lotusDuration;
    private final ColorSetting lotusColor;
    private final List<Frost> frosts = new ArrayList<>();
    private final List<Frost> lotuses = new ArrayList<>();
    private final JumpDistortion distortion = new JumpDistortion();
    private final List<Circle> circles = new ArrayList<>();
    private final List<Wave> waves = new ArrayList<>();
    private final TexturedParticles particles = new TexturedParticles();
    private final TexturedParticles.Spawn spawn = new TexturedParticles.Spawn();
    private final BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
    private final BlockPos.MutableBlockPos above = new BlockPos.MutableBlockPos();

    RippleJumps(Settings settings, BooleanSupplier active, IntSupplier accent) {
        this.active = active;
        this.accent = accent;
        GroupSetting group = settings.when(active).group("style6");
        Settings scope = settings.in(group);
        mode = scope.enumValue("style6mode", Mode.class, Mode.CIRCLE);
        firstPerson = scope.bool("style6firstperson", true);
        Settings circle = scope.when(() -> mode.value() == Mode.CIRCLE || mode.value() == Mode.CIRCLE_AND_PARTICLES);
        radius = circle.steppedFloat("style6radius", 1.0f, 0.5f, 2.0f, 0.1f);
        speed = circle.steppedFloat("style6speed", 2.0f, 0.5f, 5.0f, 0.1f);
        circleClient = circle.bool("style6clientcolor", true);
        circleColor = circle.when(() -> !circleClient.get()).color("style6color", 0xFFFFFFFF);
        Settings burst = scope.when(() -> mode.value() == Mode.PARTICLES || mode.value() == Mode.CIRCLE_AND_PARTICLES);
        particleTexture = burst.enumValue("style6particletexture", TexturedParticles.Texture.class, TexturedParticles.Texture.STAR);
        particleMotion = burst.enumValue("style6particlemotion", TexturedParticles.Motion.class, TexturedParticles.Motion.REALISTIC);
        particleCount = burst.steppedFloat("style6particlecount", 4, 1, 10, 1);
        particleSize = burst.steppedFloat("style6particlesize", 0.3f, 0.1f, 0.75f, 0.05f);
        particleLifetime = burst.steppedFloat("style6particlelifetime", 20, 10, 50, 5);
        particleSpread = burst.steppedFloat("style6particlespread", 0.3f, 0.15f, 0.35f, 0.01f);
        particleClient = burst.bool("style6particleclientcolor", true);
        particleColor = burst.when(() -> !particleClient.get()).color("style6particlecolor", 0xFFFFFFFF);
        Settings wave = scope.when(() -> mode.value() == Mode.BLOCK_WAVE);
        waveRadius = wave.steppedFloat("style6waveradius", 10, 6, 35, 1);
        waveSpeed = wave.steppedFloat("style6wavespeed", 8, 1, 25, 0.5f);
        ringWidth = wave.steppedFloat("style6ringwidth", 1.5f, 0.5f, 3.0f, 0.1f);
        waveOutline = wave.bool("style6waveoutline", true);
        waveLineWidth = wave.when(waveOutline::get).steppedFloat("style6wavelinewidth", 2, 1, 5, 0.5f);
        waveFill = wave.bool("style6wavefill", true);
        waveFillAlpha = wave.when(waveFill::get).steppedFloat("style6wavefillalpha", 0.3f, 0.05f, 0.8f, 0.05f);
        waveClient = wave.bool("style6waveclientcolor", true);
        waveColor = wave.when(() -> !waveClient.get()).color("style6wavecolor", 0xFF00FFFF);

        Settings shader = scope.when(() -> mode.value() == Mode.SHADER_WAVE);
        shaderSpeed = shader.steppedFloat("style6shaderspeed", 18.0f, 2.0f, 60.0f, 0.5f);
        shaderRadius = shader.steppedFloat("style6shaderradius", 24.0f, 4.0f, 128.0f, 1.0f);
        shaderAmplitude = shader.steppedFloat("style6shaderamplitude", 1.0f, 0.0f, 3.0f, 0.05f);
        shaderWidth = shader.steppedFloat("style6shaderwidth", 2.5f, 0.3f, 10.0f, 0.1f);
        shaderLifetime = shader.steppedFloat("style6shaderlifetime", 1.4f, 0.3f, 4.0f, 0.05f);
        // The 2.0 reference keeps its defaults and ranges in native code: these are Kuruma's (ADR-0203).
        Settings frost = scope.when(() -> mode.value() == Mode.FROST);
        frostSize = frost.steppedFloat("style6frostsize", 1.0f, 0.5f, 3.0f, 0.1f);
        frostDuration = frost.steppedFloat("style6frostduration", 2.5f, 1.0f, 6.0f, 0.1f);
        frostColor = frost.color("style6frostcolor", FROST_COLOR);
        Settings lotus = scope.when(() -> mode.value() == Mode.LOTUS);
        lotusSize = lotus.steppedFloat("style6lotussize", 1.0f, 0.5f, 2.5f, 0.1f);
        lotusDuration = lotus.steppedFloat("style6lotusduration", 3.0f, 1.5f, 6.0f, 0.1f);
        lotusColor = lotus.color("style6lotuscolor", LOTUS_COLOR);
        mode.addListener(selected -> {
            if (selected == Mode.SHADER_WAVE) {
                circles.clear();
                waves.clear();
                particles.clear();
            } else {
                distortion.clear();
            }
        });
    }

    /** The circle's growth at {@code progress}: an exponential ease out, exactly 1 at the end. */
    static float grow(float progress) {
        return progress == 1.0f ? 1.0f : 1.0f - (float) Math.pow(2.0, -10.0f * progress);
    }

    /** How long a circle lives at {@code speed}, in milliseconds. */
    static float circleMillis(float speed) {
        return 3000.0f / speed;
    }

    /** A frost print's share of its life {@code elapsed} milliseconds after the jump, 0 to 1. */
    static float frostProgress(long elapsed, float seconds) {
        return Math.min(Math.max(elapsed / (seconds * 1000.0f), 0.0f), 1.0f);
    }

    /** The wave's opacity at {@code progress}: a sine ease in from 1 to 0. */
    static float waveAlpha(float progress) {
        return (float) Math.cos(progress * Math.PI / 2.0);
    }

    /** A block's strength in the shell: 1 in its middle, falling to 0.1 at its edges. */
    static float shellStrength(double distance, float inner, float width, float alpha) {
        float place = width > 0.0f ? (float) ((distance - inner) / width) : 0.5f;
        return Math.max(0.1f, alpha * (1.0f - Math.abs(place - 0.5f) * 2.0f));
    }

    private boolean hidden(Minecraft minecraft) {
        return minecraft.options.getCameraType().isFirstPerson() && !firstPerson.get();
    }

    void jumped(Overrides overrides) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (!active.getAsBoolean() || player == null || hidden(minecraft)) {
            return;
        }
        Mode selected = mode.value();
        if (selected == Mode.CIRCLE || selected == Mode.CIRCLE_AND_PARTICLES) {
            circles.add(new Circle(player.getPosition(1.0f).add(0.0, 0.01f, 0.0), System.currentTimeMillis()));
        }
        if ((selected == Mode.PARTICLES || selected == Mode.CIRCLE_AND_PARTICLES) && EffectLimits.of(overrides).particles(1) > 0) {
            burst(player, overrides);
        }
        if (selected == Mode.SHADER_WAVE && minecraft.level != null && !player.isSpectator()
            && shaderAmplitude.get() > 0.0f) {
            distortion.start(minecraft.level, player.position(), System.nanoTime());
        }
        if (selected == Mode.FROST) {
            frosts.add(new Frost(player.getPosition(1.0f).add(0.0, 0.01f, 0.0), System.currentTimeMillis(),
                ThreadLocalRandom.current().nextFloat()));
        }
        if (selected == Mode.LOTUS) {
            lotuses.add(new Frost(player.getPosition(1.0f), System.currentTimeMillis(),
                ThreadLocalRandom.current().nextFloat()));
        }
        if (selected == Mode.BLOCK_WAVE) {
            float reach = waveRadius.get();
            waves.add(new Wave(player.getPosition(1.0f), reach, (long) (reach / waveSpeed.get() * 1000.0), System.currentTimeMillis()));
        }
    }

    private void burst(LocalPlayer player, Overrides overrides) {
        int each = Math.round(particleCount.get());
        int rounds = EffectLimits.of(overrides).particles(each * 2);
        int lifetime = Math.round(particleLifetime.get());
        float size = particleSize.get();
        double spread = particleSpread.get();
        int color = particleClient.get() ? accent.getAsInt() : particleColor.get();
        color = color >>> 24 == 0 ? color | 0xFF000000 : color;
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int round = 0; round < rounds; round++) {
            for (int i = 0; i < each; i++) {
                double vx = random.nextDouble(-BURST_BOX, BURST_BOX);
                double vy = random.nextDouble(0.0, BURST_BOX);
                double vz = random.nextDouble(-BURST_BOX, BURST_BOX);
                double length = Math.sqrt(vx * vx + vy * vy + vz * vz);
                if (length > 0.0) {
                    double scale = random.nextDouble(0.005, spread) / length;
                    vx *= scale;
                    vy *= scale;
                    vz *= scale;
                }
                spawn.lifetime = random.nextInt(lifetime - 10, lifetime + 10);
                spawn.size = size - 0.05f + random.nextFloat() * 0.1f;
                spawn.texture = particleTexture.value();
                spawn.motion = particleMotion.value();
                spawn.gravity = TexturedParticles.GRAVITY;
                spawn.scales(1.0f, 1.0f, 1.0f);
                spawn.at(player.getX(), player.getY() + 0.1, player.getZ()).velocity(vx, vy, vz).color(color);
                particles.spawn(spawn);
            }
        }
    }

    void tick(Overrides overrides) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!active.getAsBoolean()) {
            clear();
            return;
        }
        if (EffectLimits.of(overrides).particles(1) == 0) {
            particles.clear();
        } else {
            particles.tick(minecraft.level, minecraft.player);
        }
    }

    void render(WorldRender.Context context, WorldProjection projection) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!active.getAsBoolean() || minecraft.level == null) {
            distortion.clear();
            return;
        }
        particles.render(context, minecraft.gameRenderer.getMainCamera());
        if (hidden(minecraft)) {
            distortion.clear();
            return;
        }
        if (!frosts.isEmpty()) {
            renderFrosts(context);
        }
        if (!lotuses.isEmpty()) {
            renderLotuses(context);
        }
        if (mode.value() == Mode.SHADER_WAVE) {
            distortion.render(minecraft, projection, shaderSpeed.get(), shaderRadius.get(), shaderAmplitude.get(),
                shaderWidth.get(), shaderLifetime.get(), System.nanoTime());
            return;
        }
        if (!waves.isEmpty()) {
            renderWaves(context, minecraft.level);
        }
        if (!circles.isEmpty()) {
            renderCircles(context);
        }
    }

    private void renderCircles(WorldRender.Context context) {
        Vec3 camera = context.camera();
        circles.sort((a, b) -> Double.compare(b.at.distanceToSqr(camera), a.at.distanceToSqr(camera)));
        long now = System.currentTimeMillis();
        float life = circleMillis(speed.get());
        float across = radius.get() * 2.0f;
        int rgb = (circleClient.get() ? accent.getAsInt() : circleColor.get()) & 0xFFFFFF;
        RenderType type = JUMP.type(WorldPipelines.Blend.TRANSLUCENT, true);
        VertexConsumer consumer = type == null ? null : context.buffers().getBuffer(type);
        PoseStack.Pose pose = context.pose().last();
        circles.removeIf(circle -> {
            float progress = Math.min((now - circle.born) / life, 1.0f);
            if (progress >= 1.0f) {
                return true;
            }
            if (consumer == null) {
                return false;
            }
            float size = grow(progress) * across;
            int alpha = (int) (255.0f * (1.0f - progress));
            float x = (float) (circle.at.x - size / 2.0 - camera.x);
            float y = (float) (circle.at.y - camera.y) + 0.001f;
            float z = (float) (circle.at.z - size / 2.0 - camera.z);
            int color = alpha << 24 | rgb;
            consumer.addVertex(pose, x, y, z).setUv(0.0f, 0.0f).setColor(color);
            consumer.addVertex(pose, x + size, y, z).setUv(1.0f, 0.0f).setColor(color);
            consumer.addVertex(pose, x + size, y, z + size).setUv(1.0f, 1.0f).setColor(color);
            consumer.addVertex(pose, x, y, z + size).setUv(0.0f, 1.0f).setColor(color);
            return false;
        });
    }

    private void renderFrosts(WorldRender.Context context) {
        Vec3 camera = context.camera();
        frosts.sort((a, b) -> Double.compare(b.at.distanceToSqr(camera), a.at.distanceToSqr(camera)));
        long now = System.currentTimeMillis();
        float seconds = frostDuration.get();
        float size = frostSize.get();
        int color = frostColor.get();
        Matrix4f pose = context.pose().last().pose();
        frosts.removeIf(frost -> {
            long elapsed = now - frost.born;
            float progress = frostProgress(elapsed, seconds);
            if (progress >= 1.0f) {
                return true;
            }
            JumpFrostPrints.draw(pose, (float) (frost.at.x - camera.x), (float) (frost.at.y - camera.y),
                (float) (frost.at.z - camera.z), size, progress, elapsed / 1000.0f, frost.seed, color);
            return false;
        });
    }

    private void renderLotuses(WorldRender.Context context) {
        Vec3 camera = context.camera();
        lotuses.sort((a, b) -> Double.compare(b.at.distanceToSqr(camera), a.at.distanceToSqr(camera)));
        long now = System.currentTimeMillis();
        float seconds = lotusDuration.get();
        float size = lotusSize.get();
        int color = lotusColor.get();
        Matrix4f pose = context.pose().last().pose();
        lotuses.removeIf(lotus -> {
            long elapsed = now - lotus.born;
            float progress = frostProgress(elapsed, seconds);
            if (progress >= 1.0f) {
                return true;
            }
            JumpLotusFlowers.draw(pose, (float) (lotus.at.x - camera.x), (float) (lotus.at.y - camera.y),
                (float) (lotus.at.z - camera.z), size, progress, elapsed / 1000.0f, lotus.seed, color);
            return false;
        });
    }

    private void renderWaves(WorldRender.Context context, ClientLevel level) {
        Vec3 camera = context.camera();
        int rgb = (waveClient.get() ? accent.getAsInt() : waveColor.get()) & 0xFFFFFF;
        float width = ringWidth.get();
        float fillAlpha = waveFillAlpha.get();
        boolean fill = waveFill.get();
        boolean outline = waveOutline.get();
        float lineWidth = waveLineWidth.get();
        long now = System.currentTimeMillis();
        PoseStack.Pose pose = context.pose().last();
        // As the reference, every top face first, then every outline.
        for (int pass = 0; pass < 2; pass++) {
            if (pass == 0 && !fill || pass == 1 && !outline) {
                continue;
            }
            VertexConsumer consumer = context.buffers().getBuffer(pass == 0 ? RenderTypes.debugFilledBox() : RenderTypes.lines());
            for (Wave wave : waves) {
                float progress = Math.min(1.0f, (float) (now - wave.born) / wave.millis);
                float reach = wave.reach * progress;
                if (progress >= 1.0f || reach < 0.1f) {
                    continue;
                }
                shell(level, consumer, pose, camera, wave, reach, width, waveAlpha(progress), pass == 0, rgb, fillAlpha, lineWidth);
            }
        }
        waves.removeIf(wave -> now - wave.born >= wave.millis);
    }

    private void shell(ClientLevel level, VertexConsumer consumer, PoseStack.Pose pose, Vec3 camera, Wave wave, float reach,
                       float width, float alpha, boolean fill, int rgb, float fillAlpha, float lineWidth) {
        float inner = Math.max(0.0f, reach - width);
        float innerSquared = inner * inner;
        float outerSquared = reach * reach;
        BlockPos centre = BlockPos.containing(wave.at);
        int span = (int) Math.ceil(reach) + 1;
        for (int dx = -span; dx <= span; dx++) {
            for (int dz = -span; dz <= span; dz++) {
                double ox = centre.getX() + dx + 0.5 - wave.at.x;
                double oz = centre.getZ() + dz + 0.5 - wave.at.z;
                double flat = ox * ox + oz * oz;
                if (flat > outerSquared) {
                    continue;
                }
                double height = Math.sqrt(Math.max(0.0, outerSquared - flat));
                for (int dy = (int) Math.floor(-height); dy <= (int) Math.ceil(height); dy++) {
                    double oy = centre.getY() + dy + 0.5 - wave.at.y;
                    double squared = flat + oy * oy;
                    if (squared < innerSquared || squared > outerSquared) {
                        continue;
                    }
                    cursor.set(centre.getX() + dx, centre.getY() + dy, centre.getZ() + dz);
                    BlockState state = level.getBlockState(cursor);
                    if (state.isAir() || !state.isSolidRender()) {
                        continue;
                    }
                    above.set(cursor.getX(), cursor.getY() + 1, cursor.getZ());
                    BlockState top = level.getBlockState(above);
                    if (!top.isAir() && top.isSolidRender()) {
                        continue;
                    }
                    VoxelShape shape = state.getShape(level, cursor);
                    if (shape.isEmpty()) {
                        continue;
                    }
                    AABB box = shape.bounds().inflate(WAVE_GROW)
                        .move(cursor.getX() - camera.x, cursor.getY() - camera.y, cursor.getZ() - camera.z);
                    float strength = shellStrength(Math.sqrt(squared), inner, width, alpha);
                    float x1 = (float) box.minX;
                    float y = (float) box.maxY;
                    float z1 = (float) box.minZ;
                    float x2 = (float) box.maxX;
                    float z2 = (float) box.maxZ;
                    if (fill) {
                        int color = GradientConeHat.alphaByte(fillAlpha * strength) << 24 | rgb;
                        consumer.addVertex(pose, x1, y, z1).setColor(color);
                        consumer.addVertex(pose, x1, y, z2).setColor(color);
                        consumer.addVertex(pose, x2, y, z2).setColor(color);
                        consumer.addVertex(pose, x2, y, z1).setColor(color);
                    } else {
                        int color = GradientConeHat.alphaByte(strength) << 24 | rgb;
                        WorldDraw.line(consumer, pose, x1, y, z1, x2, y, z1, color, lineWidth);
                        WorldDraw.line(consumer, pose, x2, y, z1, x2, y, z2, color, lineWidth);
                        WorldDraw.line(consumer, pose, x2, y, z2, x1, y, z2, color, lineWidth);
                        WorldDraw.line(consumer, pose, x1, y, z2, x1, y, z1, color, lineWidth);
                    }
                }
            }
        }
    }

    void clear() {
        frosts.clear();
        lotuses.clear();
        circles.clear();
        waves.clear();
        particles.clear();
        distortion.clear();
    }

    private record Circle(Vec3 at, long born) {
    }

    private record Wave(Vec3 at, float reach, long millis, long born) {
    }

    private record Frost(Vec3 at, long born, float seed) {
    }
}
