package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;

/**
 * The quads of a living thing's resting model, taken once when it dies: positions from its feet in
 * world axes (turned the way its body faced), the skin's texture coordinates and outward normals.
 * The kill effects that stand a copy of the dead model in the world cut these quads into cells,
 * chunks or voxels (ADR-0240).
 */
final class FormBody {

    final float[] positions;
    final float[] uvs;
    final float[] normals;
    final int quads;
    final Identifier skin;
    final float height;
    final float yaw;

    private FormBody(float[] positions, float[] uvs, float[] normals, int quads, Identifier skin, float height,
                     float yaw) {
        this.positions = positions;
        this.uvs = uvs;
        this.normals = normals;
        this.quads = quads;
        this.skin = skin;
        this.height = height;
        this.yaw = yaw;
    }

    /** The model of {@code entity} in its resting pose, or {@code null} when it has no living model. */
    static FormBody of(LivingEntity entity) {
        return of(entity, false);
    }

    /**
     * The model of {@code entity}, in the pose it holds now when {@code live} (walking, turning its
     * head) and at rest otherwise; {@code null} when it has no living model.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    static FormBody of(LivingEntity entity, boolean live) {
        return of(entity, live, 1.0f);
    }

    /** As {@link #of(LivingEntity, boolean)} for the frame {@code partial} of the way between two ticks. */
    static FormBody of(LivingEntity entity, boolean live, float partial) {
        return capture(entity, live, partial, true);
    }

    /**
     * The model of {@code entity} in the pose it holds in this frame, for drawing it now and no longer (ADR-0320):
     * the arrays are the ones every such call writes into, so the body is only good until the next call of this
     * method or of {@link #of}. Use {@link #of} for a body that is kept.
     */
    static FormBody frame(LivingEntity entity, float partial) {
        return capture(entity, true, partial, false);
    }

    /** What the next capture writes into; the render thread is the only one to use it. */
    private static final Capture SCRATCH = new Capture();

    /** Where the next model is taken: arrays of its own when it is {@code keep}t, else the shared ones, emptied. */
    static Capture target(boolean keep) {
        if (keep) {
            return new Capture();
        }
        SCRATCH.count = 0;
        return SCRATCH;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static FormBody capture(LivingEntity entity, boolean live, float partial, boolean keep) {
        var renderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(entity);
        if (!(renderer instanceof LivingEntityRenderer living)) {
            return null;
        }
        LivingEntityRenderState own = (LivingEntityRenderState) living.createRenderState(entity, partial);
        Identifier skin = living.getTextureLocation(own);
        EntityModel model = living.getModel();
        model.resetPose();
        if (live) {
            model.setupAnim(own);
        } else {
            // At rest: a state of nothing, not the entity's own; only a baby is smaller.
            LivingEntityRenderState state = (LivingEntityRenderState) living.createRenderState();
            state.isBaby = entity.isBaby();
            model.setupAnim(state);
        }
        PoseStack pose = new PoseStack();
        float yaw = net.minecraft.util.Mth.rotLerp(partial, entity.yBodyRotO, entity.yBodyRot);
        pose.mulPose(Axis.YN.rotationDegrees(yaw + 180.0f));
        pose.scale(-1.0f, -1.0f, 1.0f);
        if (entity instanceof AbstractClientPlayer) {
            pose.scale(0.9375f, 0.9375f, 0.9375f);
        }
        if (entity.isBaby()) {
            pose.scale(0.5f, 0.5f, 0.5f);
        }
        pose.translate(0.0, -1.5009998593782101, 0.0);
        Capture capture = target(keep);
        model.renderToBuffer(pose, capture, 15728880, OverlayTexture.NO_OVERLAY, -1);
        model.resetPose();
        return capture.body(skin, entity.getBbHeight(), yaw, keep);
    }

    /** Where cells of a quad land: corner {@code c} of the quad, 0 to 3. */
    float x(int quad, int corner) {
        return positions[quad * 12 + corner * 3];
    }

    float y(int quad, int corner) {
        return positions[quad * 12 + corner * 3 + 1];
    }

    float z(int quad, int corner) {
        return positions[quad * 12 + corner * 3 + 2];
    }

    float u(int quad, int corner) {
        return uvs[quad * 8 + corner * 2];
    }

    float v(int quad, int corner) {
        return uvs[quad * 8 + corner * 2 + 1];
    }

    /** The quad's outward normal, from the first corner's captured normal. */
    float nx(int quad) {
        return normals[quad * 12];
    }

    float ny(int quad) {
        return normals[quad * 12 + 1];
    }

    float nz(int quad) {
        return normals[quad * 12 + 2];
    }

    /** One cell of a quad: four corners and their texture coordinates, in an order facing the quad's normal. */
    interface Cells {

        void cell(int quad, float[] x, float[] y, float[] z, float[] u, float[] v);
    }

    /**
     * Cuts every quad into cells no longer than {@code size} on an edge and hands each to {@code cells};
     * corners 0 to 3 go round the cell and face the quad's normal.
     */
    void cut(float size, Cells cells) {
        float[] x = new float[4];
        float[] y = new float[4];
        float[] z = new float[4];
        float[] u = new float[4];
        float[] v = new float[4];
        for (int q = 0; q < quads; q++) {
            float edgeA = distance(q, 0, 1);
            float edgeB = distance(q, 0, 3);
            int na = Math.max(1, (int) Math.ceil(edgeA / size));
            int nb = Math.max(1, (int) Math.ceil(edgeB / size));
            boolean flip = winding(q) < 0.0f;
            for (int i = 0; i < na; i++) {
                for (int j = 0; j < nb; j++) {
                    float[][] corner = {{i, j}, {i + 1, j}, {i + 1, j + 1}, {i, j + 1}};
                    for (int c = 0; c < 4; c++) {
                        int slot = flip ? 3 - c : c;
                        float s = corner[c][0] / na;
                        float t = corner[c][1] / nb;
                        x[slot] = bilinear(q, 0, s, t);
                        y[slot] = bilinear(q, 1, s, t);
                        z[slot] = bilinear(q, 2, s, t);
                        u[slot] = bilinearUv(q, 0, s, t);
                        v[slot] = bilinearUv(q, 1, s, t);
                    }
                    cells.cell(q, x, y, z, u, v);
                }
            }
        }
    }

    /** Positive when corners 0, 1, 3 turn counter-clockwise seen from the normal. */
    private float winding(int quad) {
        float ax = x(quad, 1) - x(quad, 0);
        float ay = y(quad, 1) - y(quad, 0);
        float az = z(quad, 1) - z(quad, 0);
        float bx = x(quad, 3) - x(quad, 0);
        float by = y(quad, 3) - y(quad, 0);
        float bz = z(quad, 3) - z(quad, 0);
        float cx = ay * bz - az * by;
        float cy = az * bx - ax * bz;
        float cz = ax * by - ay * bx;
        return cx * nx(quad) + cy * ny(quad) + cz * nz(quad);
    }

    private float distance(int quad, int from, int to) {
        float dx = x(quad, to) - x(quad, from);
        float dy = y(quad, to) - y(quad, from);
        float dz = z(quad, to) - z(quad, from);
        return (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    private float bilinear(int quad, int axis, float s, float t) {
        int base = quad * 12 + axis;
        float p0 = positions[base];
        float p1 = positions[base + 3];
        float p2 = positions[base + 6];
        float p3 = positions[base + 9];
        return (p0 * (1 - s) + p1 * s) * (1 - t) + (p3 * (1 - s) + p2 * s) * t;
    }

    private float bilinearUv(int quad, int axis, float s, float t) {
        int base = quad * 8 + axis;
        float p0 = uvs[base];
        float p1 = uvs[base + 2];
        float p2 = uvs[base + 4];
        float p3 = uvs[base + 6];
        return (p0 * (1 - s) + p1 * s) * (1 - t) + (p3 * (1 - s) + p2 * s) * t;
    }

    /** Takes vertices from a model's own drawing. */
    static final class Capture implements VertexConsumer {

        float[] positions = new float[3 * 4 * 128];
        float[] uvs = new float[2 * 4 * 128];
        float[] normals = new float[3 * 4 * 128];
        int count;

        /** The quads taken, {@code null} when there are none; copied to arrays of their own when {@code copy}. */
        FormBody body(Identifier skin, float height, float yaw, boolean copy) {
            if (count < 4) {
                return null;
            }
            int quads = count / 4;
            if (!copy) {
                return new FormBody(positions, uvs, normals, quads, skin, height, yaw);
            }
            return new FormBody(java.util.Arrays.copyOf(positions, quads * 12), java.util.Arrays.copyOf(uvs, quads * 8),
                java.util.Arrays.copyOf(normals, quads * 12), quads, skin, height, yaw);
        }

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            if ((count + 1) * 3 > positions.length) {
                positions = java.util.Arrays.copyOf(positions, positions.length * 2);
                uvs = java.util.Arrays.copyOf(uvs, uvs.length * 2);
                normals = java.util.Arrays.copyOf(normals, normals.length * 2);
            }
            positions[count * 3] = x;
            positions[count * 3 + 1] = y;
            positions[count * 3 + 2] = z;
            count++;
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer setColor(int argb) {
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            uvs[(count - 1) * 2] = u;
            uvs[(count - 1) * 2 + 1] = v;
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            normals[(count - 1) * 3] = x;
            normals[(count - 1) * 3 + 1] = y;
            normals[(count - 1) * 3 + 2] = z;
            return this;
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            return this;
        }
    }
}
