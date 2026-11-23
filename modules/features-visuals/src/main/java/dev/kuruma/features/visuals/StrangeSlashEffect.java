package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayDeque;
import net.minecraft.world.phys.Vec3;

/** A tapered slash drawn in the plane that faced the attacker when the hit landed. */
final class StrangeSlashEffect {

    static final long LIFETIME_NS = 460_000_000L;
    private static final int LIMIT = 8;
    private static final int SECTIONS = 16;
    private static final int[] EDGES = {-1, 1};

    private final ArrayDeque<Slash> active = new ArrayDeque<>(LIMIT);
    private boolean mirrored;

    void clear() {
        active.clear();
        mirrored = false;
    }

    void add(Vec3 eye, Vec3 point, float strength, int color, long now) {
        Vec3 normal = point.subtract(eye).normalize();
        if (normal.lengthSqr() == 0) {
            return;
        }
        Vec3 right = new Vec3(normal.z, 0, -normal.x).normalize();
        if (right.lengthSqr() == 0) {
            right = new Vec3(1, 0, 0);
        }
        Vec3 up = normal.cross(right).normalize();
        double lean = mirrored ? -0.6 : 0.6;
        mirrored = !mirrored;
        Vec3 along = right.scale(0.8).add(up.scale(lean));
        Vec3 across = up.scale(0.8).subtract(right.scale(lean));
        Vec3 origin = point.subtract(normal.scale(0.045));
        float size = 0.74f + Math.clamp(strength, 0, 1) * 0.42f;
        if (active.size() == LIMIT) {
            active.removeFirst();
        }
        active.addLast(new Slash(origin, along, across, size, color & 0x00FFFFFF, now));
    }

    void render(WorldRender.Context context, long now) {
        while (!active.isEmpty() && now - active.getFirst().born() >= LIFETIME_NS) {
            active.removeFirst();
        }
        if (active.isEmpty()) {
            return;
        }
        var vertices = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        var pose = context.pose().last();
        for (Slash slash : active) {
            float age = Math.max(0, now - slash.born()) / (float) LIFETIME_NS;
            int alpha = opacity(age);
            if (alpha == 0) {
                continue;
            }
            Vec3 origin = slash.origin().subtract(context.camera());
            int centerColor = alpha << 24 | slash.rgb();
            Section previous = section(-1, age, slash.size());
            for (int step = 1; step <= SECTIONS; step++) {
                float along = 2f * step / SECTIONS - 1;
                Section next = section(along, age, slash.size());
                for (int edge : EDGES) {
                    vertex(vertices, pose, origin, slash, previous, 0, centerColor);
                    vertex(vertices, pose, origin, slash, next, 0, centerColor);
                    vertex(vertices, pose, origin, slash, next, edge, slash.rgb());
                    vertex(vertices, pose, origin, slash, previous, edge, slash.rgb());
                }
                previous = next;
            }
        }
    }

    static int opacity(float age) {
        float remaining = 1 - Math.clamp(age, 0, 1);
        float reveal = Math.clamp(age * 16, 0, 1);
        return Math.round(220 * reveal * remaining * remaining);
    }

    static Section section(float along, float age, float size) {
        float taper = 1 - along * along;
        float asymmetry = 0.83f + along * 0.17f;
        float reach = 0.42f + age * 0.2f;
        return new Section(size * (reach * along + (age - 0.25f) * 0.15f),
            size * 0.23f * taper * asymmetry,
            size * (0.095f - 0.043f * age) * taper * asymmetry);
    }

    private static void vertex(VertexConsumer vertices, PoseStack.Pose pose, Vec3 origin, Slash slash,
                               Section section, int edge, int color) {
        float across = section.bend() + section.halfWidth() * edge;
        vertices.addVertex(pose,
            (float) (origin.x + slash.along().x * section.along() + slash.across().x * across),
            (float) (origin.y + slash.along().y * section.along() + slash.across().y * across),
            (float) (origin.z + slash.along().z * section.along() + slash.across().z * across))
            .setColor(color);
    }

    record Section(float along, float bend, float halfWidth) {
    }

    private record Slash(Vec3 origin, Vec3 along, Vec3 across, float size, int rgb, long born) {
    }
}
