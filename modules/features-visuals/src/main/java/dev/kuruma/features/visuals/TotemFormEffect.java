package dev.kuruma.features.visuals;

import com.mojang.blaze3d.buffers.Std140Builder;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.ModelForms;
import java.nio.ByteBuffer;
import java.util.ArrayList;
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
 * The 3D effects of a totem pop (ADR-0264, ADR-0265): fiery wings that burst from the back of the one who popped,
 * beat, and burn off feather by feather; the soul, a ghostly copy of the body that rises out of it on a silver cord
 * and is pulled back in; three chains that spiral up from a funnel in the ground and are torn by the totem's light;
 * a glitch that tears the body into shifting layers and rolls it back. The geometry of the wings and the chains is
 * built once, the soul's and the glitch's from the model at the moment of the pop; the vertex shaders move it from
 * the seconds since the pop, the fragment shaders paint it. The wings, the chains and the glitch follow the
 * entity while it lives; the soul stays where it left the body. Render thread.
 */
final class TotemFormEffect {

    /** The effects this class plays. */
    enum Kind { PHOENIX, SOUL, CHAINS, GLITCH, JOKER }

    static final int LIMIT = 6;
    /** Seconds the soul lasts: it flies out, hangs, is pulled back and fades. */
    static final float SOUL_SECONDS = 1.9f;
    /** The chains break at 0.82 s; the loose links bounce and crumble for about 1.5 s more. */
    static final float CHAINS_SECONDS = 2.4f;
    /** The glitch snaps back at 1.15 s (the shader's own number); the scan line and the flash follow. */
    static final float GLITCH_SNAP = 1.15f;
    static final float GLITCH_SECONDS = 1.7f;
    /** The echoes of the glitch: copies that start away from the body and jump in. */
    private static final int ECHOES = 3;
    /** The deck flies out, whirls, folds into a fan, the joker turns over, the fan is thrown and the cards melt. */
    static final float JOKER_SECONDS = 3.6f;
    /** A texture to bind where the joker's own picture is used (the shader draws a star in place of the totem). */
    private static final net.minecraft.resources.Identifier BLANK =
        net.minecraft.resources.Identifier.withDefaultNamespace("textures/block/white_concrete.png");
    private static final float SOUL_CELL = 0.1f;
    private static final int UNIFORM_BYTES = 256;

    private final Form[] forms = new Form[LIMIT];
    private final Matrix4f world = new Matrix4f();
    private ModelForms.Mesh wings;
    private ModelForms.Mesh chains;
    private ModelForms.Mesh deck;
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
        if (chains != null) {
            chains.close();
            chains = null;
        }
        if (deck != null) {
            deck.close();
            deck = null;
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
        if (kind == Kind.SOUL || kind == Kind.GLITCH) {
            if (!(entity instanceof LivingEntity living)
                || !(kind == Kind.SOUL ? buildSoul(form, living) : buildGlitch(form, living))) {
                return;
            }
        } else if (kind == Kind.CHAINS || kind == Kind.JOKER) {
            form.seed = new Random(System.nanoTime()).nextFloat();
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
            switch (form.kind) {
                case PHOENIX -> drawWings(form, seconds, camera, pose, context.partialTick());
                case SOUL -> drawSoul(form, seconds, camera, pose);
                case CHAINS -> drawChains(form, seconds, camera, pose, context.partialTick());
                case GLITCH -> drawGlitch(form, seconds, camera, pose, context.partialTick());
                case JOKER -> drawJoker(form, seconds, camera, pose, context.partialTick());
            }
        }
    }

    /** The world matrix of a form: its feet, in the camera's frame, with no turn. */
    private void place(Form form, Vec3 camera, Matrix4f pose) {
        world.set(pose).translate((float) (form.x - camera.x), (float) (form.y - camera.y),
            (float) (form.z - camera.z));
    }

    private void drawWings(Form form, float seconds, Vec3 camera, Matrix4f pose, float partial) {
        if (wings == null) {
            wings = upload(ModelForms.Shader.PHOENIX, PhoenixWings.build());
        }
        form.follow(partial);
        place(form, camera, pose);
        world.rotateY(-form.yaw);
        Vector3f local = new Vector3f((float) (camera.x - form.x), (float) (camera.y - form.y),
            (float) (camera.z - form.z)).rotateY(form.yaw);
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putFloat(seconds).putVec3(local).putVec4(channel(form.argb, 16), channel(form.argb, 8),
            channel(form.argb, 0), (form.argb >>> 24) / 255.0f);
        ModelForms.draw(ModelForms.Shader.PHOENIX, ModelForms.Pass.PREMULTIPLIED, wings, 0, wings.count(), null,
            block.get());
    }

    private void drawSoul(Form form, float seconds, Vec3 camera, Matrix4f pose) {
        place(form, camera, pose);
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putFloat(seconds).putFloat(form.height).putFloat(form.seed).putVec3(form.back)
            .putVec4(channel(form.argb, 16), channel(form.argb, 8), channel(form.argb, 0), (form.argb >>> 24) / 255.0f);
        ModelForms.draw(ModelForms.Shader.SOUL, ModelForms.Pass.PREMULTIPLIED, form.mesh, 0, form.mesh.count(),
            form.skin, block.get());
    }

    private void drawChains(Form form, float seconds, Vec3 camera, Matrix4f pose, float partial) {
        if (chains == null) {
            List<float[]> rows = new ArrayList<>(ChainShape.links(7L));
            rows.addAll(ChainShape.square(1.0f));
            rows.addAll(SoulShape.shell());
            rows.addAll(ChainShape.square(3.0f));
            chains = upload(ModelForms.Shader.CHAINS, rows);
        }
        form.follow(partial);
        place(form, camera, pose);
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putFloat(seconds).putFloat(form.height).putFloat(form.girth).putFloat(form.scale)
            .putFloat(form.seed).putVec3(new Vector3f((float) (camera.x - form.x), (float) (camera.y - form.y),
                (float) (camera.z - form.z)))
            .putVec4(channel(form.argb, 16), channel(form.argb, 8), channel(form.argb, 0), (form.argb >>> 24) / 255.0f);
        ByteBuffer data = block.get();
        int links = ChainShape.linksTotal();
        // The iron writes depth and hides what is behind it; the funnel, the shell and the flash only add light.
        ModelForms.draw(ModelForms.Shader.CHAINS, ModelForms.Pass.SOLID, chains, 0, links, null, data);
        ModelForms.draw(ModelForms.Shader.CHAINS, ModelForms.Pass.PREMULTIPLIED, chains, links, chains.count() - links,
            null, data);
    }

    private void drawGlitch(Form form, float seconds, Vec3 camera, Matrix4f pose, float partial) {
        form.follow(partial);
        place(form, camera, pose);
        Vector3f local = new Vector3f((float) (camera.x - form.x), (float) (camera.y - form.y),
            (float) (camera.z - form.z));
        int cells = form.cells;
        boolean snapped = seconds >= GLITCH_SNAP;
        // Passes 0 the torn layers, 1 and 2 the red and the blue copy, 3 to 5 the echoes, then the shards and the rest.
        for (int pass = 0; pass < 3 + ECHOES; pass++) {
            if (pass == 2 && snapped || pass >= 3 && snapped) {
                continue;
            }
            Vector3f ghost = pass >= 3 ? form.ghosts[pass - 3] : new Vector3f();
            ModelForms.draw(ModelForms.Shader.GLITCH, pass == 0 ? ModelForms.Pass.SOLID : ModelForms.Pass.PREMULTIPLIED,
                form.mesh, 0, cells, form.skin, glitchBlock(form, seconds, local, pass, ghost));
        }
        ModelForms.draw(ModelForms.Shader.GLITCH, ModelForms.Pass.PREMULTIPLIED, form.mesh, cells,
            form.mesh.count() - cells, form.skin, glitchBlock(form, seconds, local, 6, new Vector3f()));
    }

    private void drawJoker(Form form, float seconds, Vec3 camera, Matrix4f pose, float partial) {
        if (deck == null) {
            deck = upload(ModelForms.Shader.JOKER, JokerDeck.build(11L));
        }
        form.follow(partial);
        place(form, camera, pose);
        // Where the target looked when it popped: atan2(x, z) of its look direction, which the fan faces from the first person.
        float lookYaw = -(float) Math.toRadians(form.entity.getYRot());
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putFloat(seconds).putFloat(form.height).putFloat(form.girth).putFloat(form.scale)
            .putFloat(form.seed).putFloat(lookYaw).putVec3(new Vector3f((float) (camera.x - form.x),
                (float) (camera.y - form.y), (float) (camera.z - form.z)))
            .putVec4(channel(form.argb, 16), channel(form.argb, 8), channel(form.argb, 0), (form.argb >>> 24) / 255.0f)
            .putVec4(0.0f, 0.0f, 1.0f, 1.0f).putFloat(0.0f);
        ByteBuffer data = block.get();
        int cards = JokerDeck.CARDS * 6;
        // The cards are opaque paper; the flash and the halo only add light.
        ModelForms.draw(ModelForms.Shader.JOKER, ModelForms.Pass.SOLID, deck, 0, cards, BLANK, data);
        ModelForms.draw(ModelForms.Shader.JOKER, ModelForms.Pass.PREMULTIPLIED, deck, cards, deck.count() - cards, BLANK,
            data);
    }

    private ByteBuffer glitchBlock(Form form, float seconds, Vector3f local, int pass, Vector3f ghost) {
        Std140Builder block = Std140Builder.intoBuffer(uniformBuffer());
        block.putMat4f(world).putFloat(seconds).putFloat(form.height).putFloat(form.girth).putFloat(form.scale)
            .putFloat(form.seed)
            // Mojang's builder keeps a vec3 in a slot of sixteen bytes, but the shader packs drawPass after it.
            .putVec4(local.x, local.y, local.z, pass).putVec3(ghost)
            .putVec4(channel(form.argb, 16), channel(form.argb, 8), channel(form.argb, 0), (form.argb >>> 24) / 255.0f);
        return block.get();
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
        List<float[]> rows = new ArrayList<>(cells(body, random));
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

    /** The glitch: the body's cells, then the shards, the frame's marks and the scan ring; and where the echoes start. */
    private boolean buildGlitch(Form form, LivingEntity living) {
        FormBody body = FormBody.of(living, true, 1.0f);
        if (body == null) {
            return false;
        }
        Random random = new Random(System.nanoTime());
        List<float[]> cells = cells(body, random);
        List<float[]> rows = new ArrayList<>(cells);
        rows.addAll(GlitchShape.build(random.nextLong()));
        form.mesh = upload(ModelForms.Shader.GLITCH, rows);
        form.cells = cells.size();
        form.skin = body.skin;
        form.height = body.height;
        form.seed = random.nextFloat();
        // The echoes stand where the target was a moment ago, and to its sides: a copy skipping frames behind it.
        Vec3 velocity = living.getDeltaMovement();
        float unit = body.height / 1.8f;
        double yaw = Math.toRadians(body.yaw);
        float sideX = (float) Math.cos(yaw);
        float sideZ = (float) Math.sin(yaw);
        for (int k = 0; k < ECHOES; k++) {
            float side = (k % 2 == 0 ? 1.0f : -1.0f) * (0.45f + 0.25f * k) * unit;
            float behind = 8.0f + 6.0f * k;
            form.ghosts[k].set(sideX * side - (float) velocity.x * behind, (k - 1) * 0.12f * unit,
                sideZ * side - (float) velocity.z * behind);
            if (form.ghosts[k].length() > 2.5f) {
                form.ghosts[k].normalize(2.5f);
            }
        }
        return true;
    }

    /** The body's quads cut into cells: corners, pivot at the cell's middle, a random number, white tint. */
    private static List<float[]> cells(FormBody body, Random random) {
        List<float[]> cells = new ArrayList<>();
        body.cut(SOUL_CELL, (quad, x, y, z, u, v) -> {
            float cx = (x[0] + x[1] + x[2] + x[3]) / 4.0f;
            float cy = (y[0] + y[1] + y[2] + y[3]) / 4.0f;
            float cz = (z[0] + z[1] + z[2] + z[3]) / 4.0f;
            float cell = random.nextFloat();
            for (int i : new int[] {0, 1, 2, 0, 2, 3}) {
                cells.add(new float[] {x[i], y[i], z[i], u[i], v[i], cx, cy, cz, cell, 0, 0, 0, 0, 0, 0, 1, 1, 1});
            }
        });
        return cells;
    }

    /** The block of a draw that is made at once; the same memory every call (ADR-0319). */
    private static ByteBuffer uniformBuffer() {
        return ModelForms.scratchUniforms(UNIFORM_BYTES);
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
        final Vector3f[] ghosts = {new Vector3f(), new Vector3f(), new Vector3f()};
        ModelForms.Mesh mesh;
        net.minecraft.resources.Identifier skin;
        /** Vertices of the cut body at the start of the mesh (the glitch draws them in several passes). */
        int cells;
        float height;
        float girth;
        float scale;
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
            this.height = entity.getBbHeight();
            this.girth = entity.getBbWidth() / 2.0f;
            this.scale = Math.max(0.3f, height / 1.8f);
        }

        float lifetime() {
            return switch (kind) {
                case PHOENIX -> PhoenixWings.SECONDS;
                case SOUL -> SOUL_SECONDS;
                case CHAINS -> CHAINS_SECONDS;
                case GLITCH -> GLITCH_SECONDS;
                case JOKER -> JOKER_SECONDS;
            };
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
