package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.Cosmos;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayList;
import java.util.List;
import java.util.function.LongSupplier;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;

/**
 * Style 2's Block Outline: the looked-at block's boxes, a hair larger, as a glowing hitbox -
 * a dark fill and pulsing edges in the chosen colour - or painted with a shader theme through the
 * cosmos paint with bright pulsing edges. Moving to another block, the boxes glide there over the
 * chosen time (box by box when both shapes have as many, else as one bounding box).
 */
final class Style2BlockOutline {

    enum Mode { HITBOX, SHADER }

    record Look(Mode mode, float speed, float switchTime, float fillAlpha, float lineAlpha, int hitboxColor,
                int shaderColor, float starAmount, Style2ShaderTheme theme, float pulseAlpha) {
    }

    private static final double EPS = 0.0025;

    private record Box(double x1, double y1, double z1, double x2, double y2, double z2) {

        Box toward(Box to, float t) {
            return new Box(x1 + (to.x1 - x1) * t, y1 + (to.y1 - y1) * t, z1 + (to.z1 - z1) * t,
                x2 + (to.x2 - x2) * t, y2 + (to.y2 - y2) * t, z2 + (to.z2 - z2) * t);
        }
    }

    /** Test seams (ADR-0133): the clock, the looked-at block and the cosmos paint. */
    interface Aim {
        /** The looked-at block's position and shape, or {@code null}. */
        Target target();
    }

    record Target(BlockPos pos, VoxelShape shape) {
    }

    interface Paint {
        void begin();

        void end(Cosmos.Look look);

        /** The render types: glowing quads, glowing lines, the white mask fill. */
        RenderType quads();

        RenderType lines();

        RenderType mask();
    }

    private static final Aim GAME = () -> {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null || !(minecraft.hitResult instanceof BlockHitResult hit)
            || hit.getType() != net.minecraft.world.phys.HitResult.Type.BLOCK) {
            return null;
        }
        BlockPos pos = hit.getBlockPos();
        BlockState state = minecraft.level.getBlockState(pos);
        if (state.isAir()) {
            return null;
        }
        return new Target(pos, state.getShape(minecraft.level, pos, CollisionContext.of(minecraft.player)));
    };

    private static final Paint COSMOS = new Paint() {
        @Override
        public void begin() {
            Cosmos.begin();
        }

        @Override
        public void end(Cosmos.Look look) {
            Cosmos.end(look);
        }

        @Override
        public RenderType quads() {
            return WorldPipelines.GLOW_QUADS;
        }

        @Override
        public RenderType lines() {
            return WorldPipelines.GLOW_LINES;
        }

        @Override
        public RenderType mask() {
            return Cosmos.MASK_FILL;
        }
    };

    private final LongSupplier nanos;
    private final Aim aim;
    private final Paint paint;
    private final long start;
    private long lastFrame;

    Style2BlockOutline() {
        this(System::nanoTime, GAME, COSMOS);
    }

    Style2BlockOutline(LongSupplier nanos, Aim aim, Paint paint) {
        this.nanos = nanos;
        this.aim = aim;
        this.paint = paint;
        start = nanos.getAsLong();
        lastFrame = nanos.getAsLong();
    }
    private BlockPos current;
    private List<Box> boxes;
    private Box bounds;
    private List<Box> previous;
    private Box previousBounds;
    private float progress = 1;

    void reset() {
        current = null;
        boxes = null;
        previous = null;
        progress = 1;
    }

    void render(WorldRender.Context context, Look look) {
        long now = nanos.getAsLong();
        float dt = Math.min((now - lastFrame) / 1_000_000_000.0f, 0.05f);
        lastFrame = now;
        Target target = aim.target();
        if (target == null) {
            return;
        }
        BlockPos pos = target.pos();
        VoxelShape shape = target.shape();
        if (shape.isEmpty()) {
            return;
        }
        follow(pos, shape, dt, look);
        float t = progress * progress * (3 - 2 * progress);
        List<Box> shown = shown(t);
        float time = (float) ((now - start) / 1_000_000_000.0) * look.speed();
        Vec3 camera = context.camera();
        Matrix4f m = context.pose().last().pose();
        if (look.mode() == Mode.SHADER) {
            shader(context, paint, m, camera, shown, look, time);
        } else {
            hitbox(context, paint, m, camera, shown, look, time);
        }
    }

    private void follow(BlockPos pos, VoxelShape shape, float dt, Look look) {
        if (current == null) {
            current = pos;
            boxes = collect(pos, shape);
            bounds = boundsOf(boxes);
            previous = null;
            progress = 1;
            return;
        }
        if (!pos.equals(current)) {
            previous = boxes;
            previousBounds = bounds;
            current = pos;
            boxes = collect(pos, shape);
            bounds = boundsOf(boxes);
            progress = 0;
        }
        if (progress < 1) {
            progress = Math.min(1, progress + dt / Math.max(0.001f, look.switchTime()));
            if (progress >= 1) {
                previous = null;
                previousBounds = null;
            }
        }
    }

    private List<Box> shown(float t) {
        if (previous == null || previousBounds == null || progress >= 1) {
            return boxes;
        }
        List<Box> result = new ArrayList<>(boxes.size());
        if (previous.size() == boxes.size()) {
            for (int i = 0; i < boxes.size(); i++) {
                result.add(previous.get(i).toward(boxes.get(i), t));
            }
        } else {
            result.add(previousBounds.toward(bounds, t));
        }
        return result;
    }

    private static List<Box> collect(BlockPos pos, VoxelShape shape) {
        List<Box> list = new ArrayList<>(4);
        shape.forAllBoxes((x1, y1, z1, x2, y2, z2) -> list.add(new Box(pos.getX() + x1 - EPS, pos.getY() + y1 - EPS,
            pos.getZ() + z1 - EPS, pos.getX() + x2 + EPS, pos.getY() + y2 + EPS, pos.getZ() + z2 + EPS)));
        return list;
    }

    private static Box boundsOf(List<Box> boxes) {
        double x1 = Double.POSITIVE_INFINITY;
        double y1 = Double.POSITIVE_INFINITY;
        double z1 = Double.POSITIVE_INFINITY;
        double x2 = Double.NEGATIVE_INFINITY;
        double y2 = Double.NEGATIVE_INFINITY;
        double z2 = Double.NEGATIVE_INFINITY;
        for (Box b : boxes) {
            x1 = Math.min(x1, b.x1);
            y1 = Math.min(y1, b.y1);
            z1 = Math.min(z1, b.z1);
            x2 = Math.max(x2, b.x2);
            y2 = Math.max(y2, b.y2);
            z2 = Math.max(z2, b.z2);
        }
        return boxes.isEmpty() ? new Box(0, 0, 0, 0, 0, 0) : new Box(x1, y1, z1, x2, y2, z2);
    }

    // --- colours, as the reference's -------------------------------------------------------------

    private static int channel(float value) {
        return Math.max(0, Math.min(255, (int) (value * 255.0f)));
    }

    private static int rgba(float r, float g, float b, int a) {
        return a << 24 | channel(r) << 16 | channel(g) << 8 | channel(b);
    }

    private static float unit(float value) {
        return Math.max(0, Math.min(1, value));
    }

    // --- drawing ---------------------------------------------------------------------------------

    private static void faces(VertexConsumer quads, Matrix4f m, Box b, Vec3 c, int color) {
        float x1 = (float) (b.x1 - c.x);
        float y1 = (float) (b.y1 - c.y);
        float z1 = (float) (b.z1 - c.z);
        float x2 = (float) (b.x2 - c.x);
        float y2 = (float) (b.y2 - c.y);
        float z2 = (float) (b.z2 - c.z);
        float[][] corners = {
            {x1, y1, z1, x2, y1, z1, x2, y1, z2, x1, y1, z2},
            {x1, y2, z1, x1, y2, z2, x2, y2, z2, x2, y2, z1},
            {x1, y1, z2, x2, y1, z2, x2, y2, z2, x1, y2, z2},
            {x2, y1, z1, x1, y1, z1, x1, y2, z1, x2, y2, z1},
            {x1, y1, z1, x1, y1, z2, x1, y2, z2, x1, y2, z1},
            {x2, y1, z2, x2, y1, z1, x2, y2, z1, x2, y2, z2},
        };
        int r = color >> 16 & 0xFF;
        int g = color >> 8 & 0xFF;
        int bl = color & 0xFF;
        int a = color >>> 24;
        for (float[] face : corners) {
            for (int v = 0; v < 12; v += 3) {
                quads.addVertex(m, face[v], face[v + 1], face[v + 2]).setColor(r, g, bl, a);
            }
        }
    }

    private static void edges(VertexConsumer lines, Matrix4f m, Box b, Vec3 c, int color) {
        float x1 = (float) (b.x1 - c.x);
        float y1 = (float) (b.y1 - c.y);
        float z1 = (float) (b.z1 - c.z);
        float x2 = (float) (b.x2 - c.x);
        float y2 = (float) (b.y2 - c.y);
        float z2 = (float) (b.z2 - c.z);
        float[][] lines12 = {
            {x1, y1, z1, x2, y1, z1}, {x2, y1, z1, x2, y1, z2}, {x2, y1, z2, x1, y1, z2}, {x1, y1, z2, x1, y1, z1},
            {x1, y2, z1, x2, y2, z1}, {x2, y2, z1, x2, y2, z2}, {x2, y2, z2, x1, y2, z2}, {x1, y2, z2, x1, y2, z1},
            {x1, y1, z1, x1, y2, z1}, {x2, y1, z1, x2, y2, z1}, {x2, y1, z2, x2, y2, z2}, {x1, y1, z2, x1, y2, z2},
        };
        int r = color >> 16 & 0xFF;
        int g = color >> 8 & 0xFF;
        int bl = color & 0xFF;
        int a = color >>> 24;
        for (float[] l : lines12) {
            lines.addVertex(m, l[0], l[1], l[2]).setColor(r, g, bl, a);
            lines.addVertex(m, l[3], l[4], l[5]).setColor(r, g, bl, a);
        }
    }

    /** A dark fill at under half the alpha and edges pulsing in brightness, both added onto the scene. */
    private static void hitbox(WorldRender.Context context, Paint paint, Matrix4f m, Vec3 camera, List<Box> shown, Look look, float time) {
        int base = look.hitboxColor();
        float r = (base >> 16 & 0xFF) / 255.0f;
        float g = (base >> 8 & 0xFF) / 255.0f;
        float b = (base & 0xFF) / 255.0f;
        int fill = rgba(unit(r * 0.40f), unit(g * 0.40f), unit(b * 0.40f), (int) ((int) look.fillAlpha() * 0.45f));
        float pulse = 0.80f + 0.20f * (float) Math.sin(time * 2.0f);
        int edge = rgba(unit(r * pulse), unit(g * pulse), unit(b * pulse), (int) look.lineAlpha());
        VertexConsumer quads = context.buffers().getBuffer(paint.quads());
        for (Box box : shown) {
            faces(quads, m, box, camera, fill);
        }
        VertexConsumer lines = context.buffers().getBuffer(paint.lines());
        for (Box box : shown) {
            edges(lines, m, box, camera, edge);
        }
    }

    /** The theme painted into the boxes, then bright edges pulsing in the theme's accent. */
    private static void shader(WorldRender.Context context, Paint paint, Matrix4f m, Vec3 camera, List<Box> shown, Look look, float time) {
        Style2ShaderTheme theme = look.theme();
        int tint = look.shaderColor() | 0xFF000000;
        boolean pulseTheme = theme.pulse();
        int primary = Style2ShaderTheme.mixColors(theme.primary(), tint, pulseTheme ? 0.18f : 0.28f);
        int accent = Style2ShaderTheme.mixColors(theme.accent(), tint, pulseTheme ? 0.24f : 0.16f);
        paint.begin();
        VertexConsumer white = context.buffers().getBuffer(paint.mask());
        for (Box box : shown) {
            faces(white, m, box, camera, 0xFFFFFFFF);
        }
        context.flush(paint.mask());
        paint.end(new Cosmos.Look(theme.index(), primary, accent, look.starAmount() / 4.0f * theme.density(),
            look.speed() * 0.3f * theme.speed(), 0.8f * theme.intensity(), 0.3f * theme.edge(), theme.pattern(),
            theme.sparkle(), theme.starMix(), pulseTheme ? look.pulseAlpha() : 1.0f, pulseTheme,
            unit(look.fillAlpha() / 255.0f)));
        float edgePulse = 0.75f + 0.25f * (float) Math.sin(time * 1.8f);
        float r = (accent >> 16 & 0xFF) / 255.0f;
        float g = (accent >> 8 & 0xFF) / 255.0f;
        float b = (accent & 0xFF) / 255.0f;
        int edge = rgba(unit(r * 1.08f + 0.10f * edgePulse), unit(g * 0.92f + 0.04f * edgePulse),
            unit(b * 1.12f + 0.16f * edgePulse), (int) ((int) look.lineAlpha() * edgePulse));
        VertexConsumer lines = context.buffers().getBuffer(paint.lines());
        for (Box box : shown) {
            edges(lines, m, box, camera, edge);
        }
    }
}
