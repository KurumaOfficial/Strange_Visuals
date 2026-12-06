package dev.kuruma.features.visuals;

import com.mojang.blaze3d.pipeline.RenderTarget;
import dev.kuruma.api.client.LatePasses;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.ModelForms;
import dev.kuruma.render.ShahedVolume;
import dev.kuruma.render.frame.NoiseAtlas;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The kill effects that are whole scenes standing where the target died (ADR-0270, ADR-0271): the prison (a gate
 * with an eye, ribbons, a cube that falls, cracks the ground and turns to stone) and the drone (it dives, hits, and
 * leaves soot, a crater and thrown soil). Each has its own shaders, its own model and a few seconds of scenario; both
 * are lit by the time of day and lie on the ground's real height. At most {@value #LIMIT} at once. Render thread.
 *
 * <p>The drone's blast is a volume (ADR-0374, ADR-0375): while a drone scene stands, a pass in the late stage of the frame
 * marches it and the noise atlas is held; with no drone scene neither exists, no depth is leased (the pass reads the world's
 * depth where it stands) and nothing runs. Without the pass (screen shaders left out, or a failure) the blast is particles.
 *
 * <p>Nothing is compiled, built or uploaded at the moment of the hit (ADR-0493): while the drone is the chosen effect,
 * {@link #prepare} has the device compile the scene's and the blast's shaders, builds and uploads the drone's model once
 * for all scenes, and holds the noise atlas ready. The drone's target does not fall dead: it runs ({@link ShahedRunner}).
 */
final class KillSceneEffect {

    /** The scenes this class plays. */
    enum Kind { PRISON, SHAHED }

    static final int LIMIT = 2;
    /**
     * The files' timing, from their loudness: the drone's file builds for this many seconds and then is the blast, so it
     * starts this long before the hit; the prison's closing file peaks after about 0.8 s, which is the landing.
     */
    static final float BLAST_LEAD = 1.75f;
    static final float CLOSE_LEAD = 0.8f;
    private static final int PRISON_BYTES = 240;
    private static final int SHAHED_BYTES = 960;

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/kill-scenes");

    private final Scene[] scenes = new Scene[LIMIT];
    private final EffectSounds sounds;
    private final Matrix4f world = new Matrix4f();
    private final Matrix4f viewProjection = new Matrix4f();
    private final Vector3d camera = new Vector3d();
    private final Vector3f local = new Vector3f();
    private final WorldRender.DepthEffect volumePass = this::drawVolumes;
    private LatePasses late;
    private WorldProjection projection;
    private Overrides overrides;
    private NoiseAtlas.Lease noise;
    private ShahedVolume volume;
    private boolean volumeFailed;
    private DroneShape.Model droneModel;
    /** The drone's model and propeller on the graphics card, one pair for every scene; made by {@link #prepare}. */
    private ModelForms.Mesh droneBody;
    private ModelForms.Mesh droneProp;
    /** The noise atlas held while the drone is the chosen effect, so it is computed and uploaded before any blast. */
    private NoiseAtlas.Lease warmNoise;
    private int warmCountdown;
    private boolean runnerWarned;
    private ClientLevel level;
    private int next;

    KillSceneEffect(EffectSounds sounds) {
        this.sounds = sounds;
    }

    /** The services the blast's pass needs; without them the blast is particles. */
    void bind(LatePasses latePasses, WorldProjection worldProjection, Overrides limits) {
        late = latePasses;
        projection = worldProjection;
        overrides = limits;
        volumeFailed = false;
    }

    void unbind() {
        clear();
        release();
        late = null;
        projection = null;
        overrides = null;
    }

    /**
     * Once a tick from the feature: when {@code kind} is the chosen scene, makes sure nothing of it is left to compile,
     * build or upload when it plays; when no scene is chosen, lets the held pieces go. The device forgets what it compiled
     * on a resource reload, so the shaders are asked for again every second: a lookup when they are still there.
     */
    void prepare(Kind kind) {
        if (kind != Kind.SHAHED && isEmpty()) {
            release();
        }
        if (kind == null || --warmCountdown > 0) {
            return;
        }
        // Not while resources load: the game's own shaders are not there yet, and a pipeline compiled without them would
        // be kept broken until the next reload.
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.getOverlay() != null) {
            return;
        }
        warmCountdown = 20;
        if (kind == Kind.PRISON) {
            ModelForms.precompile(ModelForms.Shader.PRISON, ModelForms.Pass.SOLID);
            ModelForms.precompile(ModelForms.Shader.PRISON, ModelForms.Pass.OUTLINE);
            ModelForms.precompile(ModelForms.Shader.PRISON_GROUND, ModelForms.Pass.PREMULTIPLIED);
            return;
        }
        ModelForms.precompile(ModelForms.Shader.SHAHED, ModelForms.Pass.SOLID);
        ModelForms.precompile(ModelForms.Shader.SHAHED, ModelForms.Pass.PREMULTIPLIED);
        ModelForms.precompile(ModelForms.Shader.SHAHED_GROUND, ModelForms.Pass.PREMULTIPLIED);
        droneMeshes();
        if (volumeUsable()) {
            ShahedVolume.precompile();
            if (warmNoise == null) {
                warmNoise = NoiseAtlas.request();
            }
            // The first call starts the atlas on a worker; a later one uploads it once it is computed.
            NoiseAtlas.view();
        } else if (warmNoise != null) {
            warmNoise.close();
            warmNoise = null;
        }
    }

    /** The drone's meshes, uploaded once. */
    private void droneMeshes() {
        if (droneModel == null) {
            droneModel = DroneShape.body();
        }
        if (droneBody == null) {
            float[] body = droneModel.vertices();
            droneBody = ModelForms.upload(ModelForms.pack(ModelForms.Shader.SHAHED, body, body.length / ModelForms.DRONE_FLOATS),
                body.length / ModelForms.DRONE_FLOATS);
        }
        if (droneProp == null) {
            float[] prop = DroneShape.propeller();
            droneProp = ModelForms.upload(ModelForms.pack(ModelForms.Shader.SHAHED, prop, prop.length / ModelForms.DRONE_FLOATS),
                prop.length / ModelForms.DRONE_FLOATS);
        }
    }

    /** Lets the drone's meshes and the held atlas go; only when no drone scene stands. */
    private void release() {
        for (Scene scene : scenes) {
            if (scene != null && scene.kind == Kind.SHAHED) {
                return;
            }
        }
        if (droneBody != null) {
            droneBody.close();
            droneBody = null;
        }
        if (droneProp != null) {
            droneProp.close();
            droneProp = null;
        }
        if (warmNoise != null) {
            warmNoise.close();
            warmNoise = null;
        }
        warmCountdown = 0;
    }

    /** Whether a blast that starts now is drawn as a volume: the pass can run, and nothing has broken it. */
    private boolean volumeUsable() {
        return late != null && projection != null && !volumeFailed
            && (overrides == null || !OverrideSlots.EffectLimits.of(overrides).skipScreenFilters());
    }

    /** Holds the pass and the noise while a drone scene stands, and lets both go when none does. */
    private void syncVolume() {
        boolean wanted = false;
        for (Scene scene : scenes) {
            wanted |= scene != null && scene.blast != null;
        }
        if (wanted && noise == null && late != null) {
            noise = NoiseAtlas.request();
            late.add(LatePasses.Stage.LAYERS, volumePass);
        } else if (!wanted && noise != null) {
            if (late != null) {
                late.remove(volumePass);
            }
            noise.close();
            noise = null;
            if (volume != null) {
                volume.close();
                volume = null;
            }
        }
    }

    boolean isEmpty() {
        for (Scene scene : scenes) {
            if (scene != null) {
                return false;
            }
        }
        return true;
    }

    void clear() {
        for (int i = 0; i < scenes.length; i++) {
            close(i);
        }
        level = null;
        next = 0;
        syncVolume();
    }

    private void close(int slot) {
        if (scenes[slot] != null) {
            scenes[slot].close();
            scenes[slot] = null;
        }
    }

    /** Starts {@code kind} where {@code target}, which has just died, stood. */
    void start(ClientLevel current, LivingEntity target, Kind kind) {
        if (current == null) {
            return;
        }
        if (current != level) {
            clear();
            level = current;
        }
        Minecraft minecraft = Minecraft.getInstance();
        Vec3 viewer = minecraft.gameRenderer.getMainCamera().position();
        double x = target.getX();
        double z = target.getZ();
        double ground = SceneGround.groundY(current, x, target.getY(), z);
        float towardsX = (float) (x - viewer.x);
        float towardsZ = (float) (z - viewer.z);
        float seed = (float) Math.random();
        Scene scene = new Scene(kind, x, ground, z, System.nanoTime());
        try {
            scene.light.update(current, BlockPos.containing(x, ground + 0.5, z), current.getRainLevel(1.0f));
            float[] floor = SceneGround.build(current, x, ground, z);
            if (floor.length > 0) {
                scene.ground = ModelForms.upload(ModelForms.pack(ModelForms.Shader.PRISON_GROUND, floor, floor.length / ModelForms.GROUND_FLOATS),
                    floor.length / ModelForms.GROUND_FLOATS);
            }
            if (kind == Kind.PRISON) {
                scene.prison = new PrisonRig(seed, towardsX, towardsZ);
                if (sounds.files()) {
                    sounds.playFile("kill/prison_open", x, ground, z, 1.0f, 1.0f);
                } else {
                    sounds.play(current, x, ground, z, SoundEvents.WARDEN_EMERGE, SoundSource.PLAYERS, 1.4f, 0.55f);
                }
            } else {
                droneMeshes();
                scene.shahed = new ShahedRig(seed, towardsX, towardsZ, droneModel);
                scene.blast = new ShahedBlast(seed);
                scene.volumetric = volumeUsable();
                scene.runner = runner(current, target, scene.shahed);
                if (!sounds.files()) {
                    sounds.play(current, x + scene.shahed.heading.x * 14.0, ground + 8.0, z + scene.shahed.heading.z * 14.0,
                        SoundEvents.PHANTOM_SWOOP, SoundSource.PLAYERS, 3.0f, 0.6f);
                }
            }
        } catch (RuntimeException failure) {
            // Meshes already on the graphics card would be nobody's: the scene was never stored.
            scene.close();
            throw failure;
        }
        close(next);
        scenes[next] = scene;
        next = (next + 1) % LIMIT;
        syncVolume();
    }

    /** The running copy of the drone's target, or null (it then falls as the game has it) when its look cannot be taken. */
    private ShahedRunner runner(ClientLevel current, LivingEntity target, ShahedRig rig) {
        try {
            return ShahedRunner.of(current, target, rig.heading.x, rig.heading.z);
        } catch (RuntimeException failure) {
            if (!runnerWarned) {
                runnerWarned = true;
                LOGGER.warn("Could not take the look of {} for the drone's runner; it falls instead", target.getType(), failure);
            }
            return null;
        }
    }

    /** Whether {@code body} is a dying body a running copy stands in for: the world pass leaves it out. */
    boolean hides(Entity body) {
        for (Scene scene : scenes) {
            if (scene != null && scene.runner != null && scene.runner.body == body && !scene.runner.gone()) {
                return true;
            }
        }
        return false;
    }

    /** Puts the running copies into the entity pass. */
    void submitBodies(com.mojang.blaze3d.vertex.PoseStack pose, net.minecraft.client.renderer.state.CameraRenderState camera,
                      net.minecraft.client.renderer.SubmitNodeCollector collector) {
        if (level == null || level != Minecraft.getInstance().level) {
            return;
        }
        long now = System.nanoTime();
        for (Scene scene : scenes) {
            if (scene == null || scene.runner == null) {
                continue;
            }
            try {
                scene.runner.submit(level, pose, camera, collector, scene.seconds(now));
            } catch (RuntimeException failure) {
                scene.runner = null;
                if (!runnerWarned) {
                    runnerWarned = true;
                    LOGGER.warn("Could not draw the drone's runner", failure);
                }
            }
        }
    }

    /** Ends the scenes that have run their course and plays the sounds and sparks of their great moments. */
    void tick(ClientLevel current) {
        if (level != null && level != current) {
            clear();
            return;
        }
        long now = System.nanoTime();
        for (int i = 0; i < scenes.length; i++) {
            Scene scene = scenes[i];
            if (scene == null) {
                continue;
            }
            float t = scene.seconds(now);
            if (t >= scene.duration()) {
                close(i);
                syncVolume();
                continue;
            }
            boolean files = sounds.files();
            if (scene.kind == Kind.PRISON) {
                if (!scene.torn && t >= PrisonRig.TEAR_FIRST) {
                    scene.torn = true;
                    if (!files) {
                        sounds.play(level, scene.x, scene.y + 2.0, scene.z, SoundEvents.PLAYER_ATTACK_CRIT, SoundSource.PLAYERS,
                            2.0f, 0.5f);
                    }
                }
                if (files && !scene.cued && t >= PrisonRig.LAND - CLOSE_LEAD) {
                    scene.cued = true;
                    sounds.playFile("kill/prison_close", scene.x, scene.y, scene.z, 1.0f, 1.0f);
                }
                if (!scene.landed && t >= PrisonRig.LAND) {
                    scene.landed = true;
                    if (!files) {
                        sounds.play(level, scene.x, scene.y, scene.z, SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 1.6f, 0.45f);
                        sounds.play(level, scene.x, scene.y, scene.z, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS,
                            1.2f, 1.6f);
                    }
                }
                if (!scene.ended && t >= PrisonRig.DISSOLVE_START) {
                    scene.ended = true;
                    if (!files) {
                        sounds.play(level, scene.x, scene.y, scene.z, SoundEvents.STONE_BREAK, SoundSource.PLAYERS, 1.6f, 0.6f);
                    }
                }
            } else {
                if (scene.runner != null) {
                    scene.runner.tick(level, t);
                }
                if (files && !scene.cued && t >= ShahedRig.HIT - BLAST_LEAD) {
                    scene.cued = true;
                    sounds.playFile(scene.shahed.side < 0.0f ? "kill/shahed_left" : "kill/shahed_right", scene.x, scene.y,
                        scene.z, 1.0f, 1.0f);
                }
                if (!scene.landed && t >= ShahedRig.HIT) {
                    scene.landed = true;
                    if (!files) {
                        sounds.play(level, scene.x, scene.y, scene.z, SoundEvents.GENERIC_EXPLODE.value(), SoundSource.PLAYERS,
                            4.0f, 0.8f);
                    }
                    // The volume is the blast; particles only stand in for it when the volume cannot be drawn.
                    if (!volumeUsable()) {
                        scene.volumetric = false;
                        sparks(scene);
                    }
                }
            }
        }
    }

    /** The blast as particles: the stand-in used when the volume cannot be drawn. */
    private void sparks(Scene scene) {
        level.addParticle(ParticleTypes.EXPLOSION_EMITTER, scene.x, scene.y + 0.6, scene.z, 0.0, 0.0, 0.0);
        java.util.Random random = new java.util.Random();
        for (int k = 0; k < 26; k++) {
            double a = random.nextDouble() * Math.PI * 2.0;
            double s = 0.05 + random.nextDouble() * 0.3;
            level.addParticle(k % 3 == 0 ? ParticleTypes.LARGE_SMOKE : ParticleTypes.FLAME, scene.x, scene.y + 0.5, scene.z,
                Math.cos(a) * s, 0.1 + random.nextDouble() * 0.25, Math.sin(a) * s);
        }
    }

    /**
     * The late-stage pass: each drone scene's blast, marched and brought onto the main target. The world's depth is the
     * target's own at this point, so no copy of it is taken.
     */
    private void drawVolumes(RenderTarget target, float far, float yaw, float pitch) {
        if (volumeFailed || level == null || projection == null || !projection.lastFrame(viewProjection, camera)) {
            return;
        }
        long now = System.nanoTime();
        for (Scene scene : scenes) {
            if (scene == null || scene.blast == null) {
                continue;
            }
            float tau = scene.seconds(now) - ShahedRig.HIT;
            if (!scene.volumetric || !ShahedBlast.running(tau)) {
                continue;
            }
            ShahedBlast blast = scene.blast;
            blast.update(tau);
            ShahedVolume.Params p = blast.params;
            p.cameraX = (float) (camera.x - scene.x);
            p.cameraY = (float) (camera.y - scene.y);
            p.cameraZ = (float) (camera.z - scene.z);
            p.ambient = scene.light.ambient;
            p.lightX = scene.light.direction.x;
            p.lightY = scene.light.direction.y;
            p.lightZ = scene.light.direction.z;
            try {
                if (volume == null) {
                    volume = new ShahedVolume();
                }
                volume.draw(target, viewProjection, (float) (scene.x - camera.x), (float) (scene.y - camera.y),
                    (float) (scene.z - camera.z), p);
            } catch (RuntimeException failure) {
                volumeFailed = true;
                LOGGER.warn("The drone blast volume failed; later blasts are particles", failure);
                if (volume != null) {
                    volume.close();
                    volume = null;
                }
                return;
            }
        }
    }

    void render(WorldRender.Context context, ClientLevel current) {
        if (level == null || level != current) {
            return;
        }
        long now = System.nanoTime();
        Vec3 camera = context.camera();
        Matrix4f pose = context.pose().last().pose();
        Minecraft minecraft = Minecraft.getInstance();
        float pixelAngle = (float) Math.toRadians(minecraft.options.fov().get()) / Math.max(1, minecraft.getWindow().getHeight());
        for (Scene scene : scenes) {
            if (scene == null) {
                continue;
            }
            float t = scene.seconds(now);
            if (t >= scene.duration()) {
                continue;
            }
            world.set(pose).translate((float) (scene.x - camera.x), (float) (scene.y - camera.y), (float) (scene.z - camera.z));
            local.set((float) (camera.x - scene.x), (float) (camera.y - scene.y), (float) (camera.z - scene.z));
            float dt = Math.clamp((now - scene.lastFrame) / 1.0e9f, 0.001f, 0.2f);
            scene.lastFrame = now;
            if (scene.kind == Kind.PRISON) {
                drawPrison(scene, t, local, pixelAngle);
            } else {
                drawShahed(scene, t, local, pixelAngle, dt);
            }
        }
    }

    // ---- the prison -------------------------------------------------------------------------------

    private SceneBlock prisonBlock(Scene scene, int part, Vector3f camera, float pixelAngle, float time) {
        PrisonRig rig = scene.prison;
        SceneBlock block = new SceneBlock(PRISON_BYTES);
        block.matAt(0, world).intAt(64, part).vec3At(80, camera).floatAt(92, pixelAngle).floatAt(96, time)
            .floatAt(100, rig.seed).vec3At(112, scene.light.direction).floatAt(124, scene.light.ambient)
            .floatAt(128, rig.dissolve).vec4At(144, 0.0f, 0.0f, rig.crackReach, rig.crackAlpha).floatAt(160, rig.crater)
            .floatAt(224, rig.tearing);
        for (int i = 0; i < PrisonRig.WEDGES; i++) {
            block.floatAt(176 + i * 4, rig.seams[i]);
        }
        return block;
    }

    private void drawPrison(Scene scene, float t, Vector3f camera, float pixelAngle) {
        PrisonRig rig = scene.prison;
        rig.build(t, camera);
        if (scene.ground != null && rig.crackAlpha > 0.002f) {
            ModelForms.draw(ModelForms.Shader.PRISON_GROUND, ModelForms.Pass.PREMULTIPLIED, scene.ground, 0,
                scene.ground.count(), null, prisonBlock(scene, 2, camera, pixelAngle, t).get());
        }
        int count = rig.count();
        if (count == 0) {
            return;
        }
        // The model is new every frame (the eyes follow the camera), so it is written to the shared scratch and drawn at
        // once: no mesh made and closed twice a frame, no direct buffer, no copy of the array (ADR-0323).
        float[] vertices = rig.data();
        ModelForms.drawOnce(ModelForms.Shader.PRISON, ModelForms.Pass.SOLID,
            ModelForms.packScratch(ModelForms.Shader.PRISON, vertices, count), count, null,
            prisonBlock(scene, 0, camera, pixelAngle, t).get());
        ModelForms.drawOnce(ModelForms.Shader.PRISON, ModelForms.Pass.OUTLINE,
            ModelForms.packScratchReversed(ModelForms.Shader.PRISON, vertices, count), count, null,
            prisonBlock(scene, 1, camera, pixelAngle, t).get());
    }

    // ---- the drone --------------------------------------------------------------------------------

    private SceneBlock shahedBlock(Scene scene, int part, Vector3f camera, float pixelAngle, float blur) {
        ShahedRig rig = scene.shahed;
        SceneBlock block = new SceneBlock(SHAHED_BYTES);
        block.matAt(0, world);
        for (int i = 0; i < DroneShape.PIECES; i++) {
            block.matAt(64 + 64 * i, rig.pieces[i]);
        }
        block.intAt(832, part).vec3At(848, camera).vec3At(864, scene.light.direction).floatAt(876, scene.light.ambient)
            .floatAt(880, rig.appear).floatAt(884, rig.tau).floatAt(888, rig.paint).floatAt(892, rig.propAngle)
            .floatAt(896, blur).vec4At(912, 0.0f, 0.0f, rig.scorchRadius, rig.groundAlpha)
            .vec4At(928, 0.0f, 0.0f, rig.craterRadius, rig.groundAlpha).floatAt(944, rig.debris).floatAt(948, rig.glow)
            .floatAt(952, rig.seed);
        return block;
    }

    private void drawShahed(Scene scene, float t, Vector3f camera, float pixelAngle, float dt) {
        ShahedRig rig = scene.shahed;
        rig.update(t);
        float blur = Math.clamp(rig.propSpeed * dt, 0.0f, 2.6f);
        if (scene.ground != null && rig.groundAlpha > 0.002f) {
            ModelForms.draw(ModelForms.Shader.SHAHED_GROUND, ModelForms.Pass.PREMULTIPLIED, scene.ground, 0,
                scene.ground.count(), null, shahedBlock(scene, 2, camera, pixelAngle, blur).get());
        }
        if (droneBody == null || droneProp == null) {
            return;
        }
        ModelForms.draw(ModelForms.Shader.SHAHED, ModelForms.Pass.SOLID, droneBody, 0, droneBody.count(), null,
            shahedBlock(scene, 0, camera, pixelAngle, blur).get());
        ModelForms.draw(ModelForms.Shader.SHAHED, ModelForms.Pass.PREMULTIPLIED, droneProp, 0, droneProp.count(), null,
            shahedBlock(scene, 1, camera, pixelAngle, blur).get());
    }

    /** One scene standing: where, which, and its pieces on the graphics card. */
    private static final class Scene {
        final Kind kind;
        final double x;
        final double y;
        final double z;
        final long start;
        final SceneLight light = new SceneLight();
        PrisonRig prison;
        ShahedRig shahed;
        /** The drone's blast numbers; null for the prison. */
        ShahedBlast blast;
        /** Whether the blast was started as a volume (not as the particles that stand in for it). */
        boolean volumetric;
        ModelForms.Mesh ground;
        /** The drone's target running off; null for the prison, or when its look could not be taken. */
        ShahedRunner runner;
        long lastFrame;
        boolean torn;
        boolean landed;
        boolean ended;
        /** Whether the scene's file for its second half has been started. */
        boolean cued;

        Scene(Kind kind, double x, double y, double z, long start) {
            this.kind = kind;
            this.x = x;
            this.y = y;
            this.z = z;
            this.start = start;
            this.lastFrame = start;
        }

        float seconds(long now) {
            return Math.max(0.0f, (now - start) / 1.0e9f);
        }

        float duration() {
            return kind == Kind.PRISON ? PrisonRig.DURATION : ShahedRig.DURATION;
        }

        void close() {
            if (ground != null) {
                ground.close();
                ground = null;
            }
        }
    }
}
