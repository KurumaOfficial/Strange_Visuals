package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.Argb;
import dev.kuruma.render.BlockPatternFill;
import dev.kuruma.render.WorldBoxOutline;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

/** Style 5's layered or procedural block overlay. The only target comes from vanilla's pick. */
final class Style5BlockOutline {
    enum Palette {
        AURORA(0, 0, 0, 0.22f, 0.55f, 0.12f, 0.07f),
        PLASMA(0x372AB4, 0xE036FF, 0x36DCFF, 0.24f, 0.56f, 0.12f, 0.09f),
        COSMOS(0x223480, 0x5672E0, 0xB0D2FF, 0.20f, 0.52f, 0.10f, 0.08f),
        COBWEB(0xD2DEE8, 0xFFFFFF, 0x8096AA, 0.18f, 0.45f, 0.08f, 0.06f),
        FIREWORKS(0xFF4850, 0xFFDC48, 0x48ACFF, 0.26f, 0.58f, 0.14f, 0.12f),
        GALAXY(0x181048, 0x6A40DC, 0xFFA6E8, 0.22f, 0.54f, 0.12f, 0.10f),
        NEBULA(0x22084C, 0xBA2CCE, 0x48BAFF, 0.22f, 0.56f, 0.12f, 0.10f),
        STARFIELD(0x08102C, 0x2C5CA4, 0xEBF6FF, 0.18f, 0.48f, 0.10f, 0.10f),
        STARS(0x241E48, 0xFFD25C, 0xFFFFDC, 0.20f, 0.52f, 0.12f, 0.10f);

        private final int first;
        private final int middle;
        private final int last;
        private final float bandFloor;
        private final float bandRange;
        private final float haloFloor;
        private final float haloRange;

        Palette(int first, int middle, int last, float bandFloor, float bandRange, float haloFloor, float haloRange) {
            this.first = first;
            this.middle = middle;
            this.last = last;
            this.bandFloor = bandFloor;
            this.bandRange = bandRange;
            this.haloFloor = haloFloor;
            this.haloRange = haloRange;
        }
    }

    private static final long START = System.nanoTime();

    private Style5BlockOutline() {
    }

    static void render(WorldRender.Context context, ClientTheme theme, Palette palette, int fillAlpha, int outlineAlpha,
                       boolean shaderFill, float shaderSpeed) {
        if (fillAlpha == 0 && outlineAlpha == 0) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        var level = minecraft.level;
        var player = minecraft.player;
        if (level == null || player == null || !(minecraft.hitResult instanceof BlockHitResult hit)
            || hit.getType() != HitResult.Type.BLOCK
            || !withinReach(hit.getLocation(), player.getX(), player.getEyeY(), player.getZ(), player.blockInteractionRange())) {
            return;
        }
        var pos = hit.getBlockPos();
        var shape = level.getBlockState(pos).getShape(level, pos, CollisionContext.of(player));
        if (shape.isEmpty()) {
            return;
        }
        Vec3 camera = context.camera();
        double ox = pos.getX() - camera.x;
        double oy = pos.getY() - camera.y;
        double oz = pos.getZ() - camera.z;
        double x1 = ox + shape.min(Axis.X);
        double y1 = oy + shape.min(Axis.Y);
        double z1 = oz + shape.min(Axis.Z);
        double x2 = ox + shape.max(Axis.X);
        double y2 = oy + shape.max(Axis.Y);
        double z2 = oz + shape.max(Axis.Z);

        int first = palette == Palette.AURORA ? theme.accent(18) : palette.first;
        int middle = palette == Palette.AURORA ? theme.accent(162) : palette.middle;
        int last = palette == Palette.AURORA ? theme.accent(306) : palette.last;
        // the reference's one unit per four seconds times the shader speed, for the plain colours as well (ADR-0499)
        float phase = (float) ((System.nanoTime() - START) / 4_000_000_000.0) * shaderSpeed;
        PoseStack.Pose pose = context.pose().last();
        if (fillAlpha > 0) {
            if (shaderFill) {
                BlockPatternFill.style5(context.buffers(), pose, palette.ordinal(), shaderSpeed, alpha(middle, fillAlpha),
                    x1, y1, z1, x2, y2, z2);
            } else {
                VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_QUADS);
                fill(quads, pose, palette, fillAlpha, phase, first, middle, last, x1, y1, z1, x2, y2, z2);
            }
        }
        if (outlineAlpha > 0) {
            VertexConsumer lines = context.buffers().getBuffer(RenderTypes.lines());
            float width = Math.max(2.5f, minecraft.getWindow().getWidth() * (2.5f / 1920f));
            outline(lines, pose, outlineAlpha, width, phase, first, middle, last, x1, y1, z1, x2, y2, z2);
        }
    }

    private static void fill(VertexConsumer quads, PoseStack.Pose pose, Palette palette, int alpha, float phase,
                             int first, int middle, int last, double x1, double y1, double z1,
                             double x2, double y2, double z2) {
        int cosmosColor = 0;
        if (palette == Palette.COSMOS) {
            cosmosColor = sample(phase + (float) ((x1 + y1 + z1) * 0.04f), first, middle, last);
            WorldBoxOutline.fillBox(quads, pose, alpha(cosmosColor, Math.max(10, Math.round(alpha * 0.7f))),
                x1, y1, z1, x2, y2, z2);
        } else {
            int bands = Math.clamp((int) Math.ceil((y2 - y1) * 6.0), 4, 8);
            float phaseAtBase = phase + (float) ((x1 + z1) * 0.035f);
            double height = y2 - y1;
            for (int band = 0; band < bands; band++) {
                float start = band / (float) bands;
                float end = (band + 1) / (float) bands;
                int color = sample(phaseAtBase + start * 0.45f, first, middle, last);
                int opacity = Math.max(10, Math.round(alpha * (palette.bandFloor + palette.bandRange * (1f - start))));
                WorldBoxOutline.fillBox(quads, pose, alpha(color, opacity), x1, y1 + height * start, z1,
                    x2, y1 + height * end, z2);
            }
        }
        for (int layer = 0; layer < 3; layer++) {
            double margin = 0.0018 * (layer + 1);
            int color = palette == Palette.COSMOS ? cosmosColor
                : sample(phase + layer * 0.16f + (float) (y1 * 0.05f), first, middle, last);
            int opacity = Math.round(alpha * (palette.haloFloor + palette.haloRange * (1f - layer / 3f)));
            if (opacity != 0) {
                WorldBoxOutline.fillBox(quads, pose, alpha(color, opacity),
                    x1 - margin, y1 - margin, z1 - margin, x2 + margin, y2 + margin, z2 + margin);
            }
        }
    }

    private static void outline(VertexConsumer lines, PoseStack.Pose pose, int alpha, float width, float phase,
                                int first, int middle, int last, double x1, double y1, double z1,
                                double x2, double y2, double z2) {
        int base = sample(phase + (float) ((x1 + z1) * 0.05f), first, middle, last);
        int glow = Argb.mixFloor(base, 0xFFFFFFFF, 0.35f);
        for (int layer = 0; layer < 2; layer++) {
            double margin = 0.0012 * (layer + 1);
            int opacity = Math.max(8, Math.round(alpha * 0.24f * (1f - layer * 0.45f)));
            WorldDraw.boxLines(lines, pose, x1 - margin, y1 - margin, z1 - margin, x2 + margin, y2 + margin,
                z2 + margin, alpha(glow, opacity), width);
        }
        WorldDraw.boxLines(lines, pose, x1, y1, z1, x2, y2, z2, alpha(base, alpha), width);
    }

    static boolean withinReach(Vec3 hit, double eyeX, double eyeY, double eyeZ, double reach) {
        return hit.distanceToSqr(eyeX, eyeY, eyeZ) <= reach * reach + 1e-6;
    }

    static int sample(float phase, int first, int middle, int last) {
        float halfTurns = 2f * (phase - (float) Math.floor(phase));
        return halfTurns < 1f ? Argb.mixFloor(first, middle, halfTurns)
            : Argb.mixFloor(middle, last, halfTurns - 1f);
    }

    private static int alpha(int color, int opacity) {
        return color & 0x00FFFFFF | opacity << 24;
    }
}
