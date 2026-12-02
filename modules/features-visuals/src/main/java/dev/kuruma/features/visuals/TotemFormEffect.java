package dev.kuruma.features.visuals;

import com.mojang.blaze3d.buffers.Std140Builder;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.ModelForms;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * The 3D effects of a totem pop (ADR-0264): fiery wings that burst from the back of the one who popped, beat,
 * and burn off feather by feather; or the soul, a ghostly copy of the body that rises out of it on a silver
 * cord and is pulled back in. The wings' geometry is built once ({@link PhoenixWings}), the soul's from the
 * model at the moment of the pop; the vertex shaders move it from the seconds since the pop, the fragment
 * shaders paint it. The wings follow the entity while it lives; the soul stays where it left the body.
 * Render thread.
 */
final class TotemFormEffect {

    /** The effects this class plays. */
    enum Kind { PHOENIX, SOUL }

    static final int LIMIT = 6;
    /** Seconds the soul lasts: it flies out, hangs, is pulled back and fades. */
    static final float SOUL_SECONDS = 1.9f;
    private static final float SOUL_CELL = 0.1f;
    private static final int UNIFORM_BYTES = 256;

    private final Form[] forms = new Form[LIMIT];
    private final Matrix4f world = new Matrix4f();
    private ModelForms.Mesh wings;
    private ClientLevel level;
    private int next;

    boolean isEmpty() {
        for (Form form : forms) {
            if (form != null) {
                return false;
            }
        }
        return true;
    }

    void clear() {
        for (int i = 0; i < forms.length; i++) {
            close(i);
        }
        if (wings != null) {
            wings.close();
            wings = null;
        }
        level = null;
        next = 0;
    }

    private void close(int slot) {
        if (forms[slot] != null && forms[slot].mesh != null) {
            forms[slot].mesh.close();
        }
        forms[slot] = null;
    }

    /** Starts {@code kind} on {@code entity}, which has just popped a totem. */
    void start(ClientLevel current, Entity entity, Kind kind, int argb) {
        if (current == null || entity == null) {
            return;
        }
        if (current != level) {
            clear();
            level = current;
        }
        Form form = new Form(entity, kind, argb, System.nanoTime());
        if (kind == Kind.SOUL) {
            if (!(entity instanceof LivingEntity living) || !buildSoul(form, living)) {
                return;
            }
        }
        close(next);
        forms[next] = form;
        next = (next + 1) % LIMIT;
    }

    void tick(ClientLevel current) {
        if (level != null && level != current) {
            clear();
            return;
        }
        long now = System.nanoTime();
        for (int i = 0; i < forms.length; i++) {
            if (forms[i] != null && forms[i].seconds(now) >= forms[i].lifetime()) {
                close(i);
            }
        }
    }

    void render(WorldRender.Context context, ClientLevel current) {
        if (level == null || level != current || isEmpty()) {
            return;
        }
        long now = System.nanoTime();
        Vec3 camera = context.camera();
        Matrix4f pose = context.pose().last().pose();
        for (Form form : forms) {
            if (form == null) {
                continue;
            }
            float seconds = form.seconds(now);
            if (seconds >= form.lifetime()) {
                continue;
            }
            if (form.kind == Kind.PHOENIX) {
                if (wings == null) {
                    wings = uploadWings();
                }
                form.follow(context.partialTick());
                world.set(pose).translate((float) (form.x - camera.x), (float) (form.y - camera.y),
                    (float) (form.z - camera.z)).rotateY(-form.yaw);
                Vector3f local = new Vector3f((float) (camera.x - form.x), (float) (camera.y - form.y),
                    (float) (camera.z - form.z)).rotateY(form.yaw);
                Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
                block.putMat4f(world).putFloat(seconds).putVec3(local).putVec4(channel(form.argb, 16),
                    channel(form.argb, 8), channel(form.argb, 0), (form.argb >>> 24) / 255.0f);
                ModelForms.draw(ModelForms.Shader.PHOENIX, ModelForms.Pass.PREMULTIPLIED, wings, 0, wings.count(), null,
                    block.get());
            } else {
                world.set(pose).translate((float) (form.x - camera.x), (float) (form.y - camera.y),
                    (float) (form.z - camera.z));
                Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
                block.putMat4f(world).putFloat(seconds).putFloat(form.height).putFloat(form.seed).putVec3(form.back)
                    .putVec4(channel(form.argb, 16), channel(form.argb, 8), channel(form.argb, 0),
                        (form.argb >>> 24) / 255.0f);
                ModelForms.draw(ModelForms.Shader.SOUL, ModelForms.Pass.PREMULTIPLIED, form.mesh, 0, form.mesh.count(),
                    form.skin, block.get());
            }
        }
    }

    private static ModelForms.Mesh uploadWings() {
        return upload(ModelForms.Shader.PHOENIX, PhoenixWings.build());
    }

    private static ModelForms.Mesh upload(ModelForms.Shader shader, List<float[]> rows) {
        ByteBuffer buffer = ModelForms.allocate(shader, rows.size());
        for (float[] r : rows) {
            put(buffer, r);
        }
        return ModelForms.upload(buffer, rows.size());
    }

    private static void put(ByteBuffer buffer, float[] r) {
        ModelForms.put(buffer, r[0], r[1], r[2], r[3], r[4], r[5], r[6], r[7], r[8], r[9], r[10], r[11], r[12], r[13],
            r[14], r[15], r[16], r[17]);
    }

    /** The soul: the body's quads cut into cells, the cord and the shell, in one mesh. */
    private boolean buildSoul(Form form, LivingEntity living) {
        FormBody body = FormBody.of(living, true, 1.0f);
        if (body == null) {
            return false;
        }
        Random random = new Random(System.nanoTime());
        List<float[]> cells = new java.util.ArrayList<>();
        body.cut(SOUL_CELL, (quad, x, y, z, u, v) -> {
            float cx = (x[0] + x[1] + x[2] + x[3]) / 4.0f;
            float cy = (y[0] + y[1] + y[2] + y[3]) / 4.0f;
            float cz = (z[0] + z[1] + z[2] + z[3]) / 4.0f;
            float cell = random.nextFloat();
            for (int i : new int[] {0, 1, 2, 0, 2, 3}) {
                cells.add(new float[] {x[i], y[i], z[i], u[i], v[i], cx, cy, cz, cell, 0, 0, 0, 0, 0, 0, 1, 1, 1});
            }
        });
        List<float[]> rows = new java.util.ArrayList<>(cells);
        rows.addAll(SoulShape.cord());
        rows.addAll(SoulShape.shell());
        form.mesh = upload(ModelForms.Shader.SOUL, rows);
        form.skin = body.skin;
        form.height = body.height;
        form.seed = random.nextFloat();
        // Straight back from the body, in the world axes the snapshot is in.
        double yaw = Math.toRadians(body.yaw);
        form.back.set((float) Math.sin(yaw), 0.0f, (float) -Math.cos(yaw));
        return true;
    }

    private static ByteBuffer uniformBuffer() {
        return ByteBuffer.allocateDirect(UNIFORM_BYTES).order(ByteOrder.nativeOrder());
    }

    private static float channel(int argb, int shift) {
        return (argb >> shift & 0xFF) / 255.0f;
    }

    /** One effect: whose, which, what colour, when it began, and where the entity was last seen. */
    private static final class Form {
        final Entity entity;
        final Kind kind;
        final int argb;
        final long start;
        final Vector3f back = new Vector3f();
        ModelForms.Mesh mesh;
        net.minecraft.resources.Identifier skin;
        float height;
        float seed;
        double x;
        double y;
        double z;
        /** The body's turn in radians: the model's forward is the effect's +Z. */
        float yaw;

        Form(Entity entity, Kind kind, int argb, long start) {
            this.entity = entity;
            this.kind = kind;
            this.argb = argb;
            this.start = start;
            this.x = entity.getX();
            this.y = entity.getY();
            this.z = entity.getZ();
            this.yaw = (float) Math.toRadians(entity.getYRot());
        }

        float lifetime() {
            return kind == Kind.PHOENIX ? PhoenixWings.SECONDS : SOUL_SECONDS;
        }

        float seconds(long now) {
            return Math.max(0.0f, (now - start) / 1.0e9f);
        }

        void follow(float partial) {
            if (entity.isRemoved()) {
                return;
            }
            Vec3 at = entity.getPosition(partial);
            x = at.x;
            y = at.y;
            z = at.z;
            float degrees = entity instanceof LivingEntity living
                ? Mth.rotLerp(partial, living.yBodyRotO, living.yBodyRot) : entity.getYRot();
            yaw = (float) Math.toRadians(degrees);
        }
    }
}
