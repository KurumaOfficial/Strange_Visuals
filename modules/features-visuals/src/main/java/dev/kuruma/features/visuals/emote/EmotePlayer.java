package dev.kuruma.features.visuals.emote;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Plays one emote on the local player: its clock (twenty frames a second from the start, wrapped
 * or held at the end), its sound, and the rig drawn with the player's skin in place of the body.
 *
 * <p>The rig is drawn as the source draws it: each triangle as a quad with its last corner
 * repeated, white, lit at the player, without overlay, through the skin's cut-out render type
 * without culling; rig space maps to the model's as (x, 1.5 - y, -z), normals as (x, -y, -z). The
 * sound plays once from the start, not positioned, in the music block volume.
 */
public final class EmotePlayer {

    private static final float FRAME_NANOS = 5.0e7f;
    private static final float RIG_TOP = 1.5f;

    private final EmoteWheel wheel = new EmoteWheel();
    private final PartPose parts = new PartPose();
    private final Geometry body = new Geometry();
    private final Geometry[] props = {new Geometry(), new Geometry(), new Geometry(), new Geometry()};
    private EmoteLibrary.Emote playing;
    private long startedNanos;
    private Vec3 origin = Vec3.ZERO;
    private SoundInstance sound;
    private RiggedMesh posedRig;
    private Matrix4f[] world;
    private Matrix4f[] skin;

    public EmoteWheel wheel() {
        return wheel;
    }

    /** The emote playing now, or null. */
    public EmoteLibrary.Emote playing() {
        return playing;
    }

    /** Where the player stood when the emote started. */
    public Vec3 origin() {
        return origin;
    }

    public void start(EmoteLibrary.Emote emote, Vec3 at, float volume) {
        stopSound();
        playing = emote;
        startedNanos = System.nanoTime();
        origin = at;
        if (emote.sound() != null && volume > 0) {
            sound = new FileSound(Identifier.fromNamespaceAndPath("kuruma", emote.sound()), volume);
            Minecraft.getInstance().getSoundManager().play(sound);
        }
    }

    public void stop() {
        playing = null;
        stopSound();
    }

    private void stopSound() {
        if (sound != null) {
            Minecraft.getInstance().getSoundManager().stop(sound);
            sound = null;
        }
    }

    /** Frames since the start, unwrapped. */
    float elapsed() {
        return (float) ((System.nanoTime() - startedNanos) / (double) FRAME_NANOS);
    }

    /** Whether an emote that does not loop has reached its end. */
    public boolean finished() {
        return playing != null && !playing.clip().loop() && elapsed() >= playing.clip().length();
    }

    /** Wall-clock milliseconds for the wheel's animation. */
    public static long millis() {
        return Util.getMillis();
    }

    public void poseParts(EmoteLibrary library, AvatarRenderState state, HumanoidModel<?> model) {
        RiggedMesh rig = posed(library, state);
        if (rig != null) {
            parts.apply(model, rig, skin);
        }
    }

    public void submit(EmoteLibrary library, PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state) {
        RiggedMesh rig = posed(library, state);
        if (rig == null) {
            return;
        }
        body.fill(rig, skin, light);
        collector.submitCustomGeometry(pose, RenderTypes.entityCutoutNoCull(state.skin.body().texturePath()), body);
        var carried = playing.props();
        for (int i = 0; i < carried.size() && i < props.length; i++) {
            Identifier texture = carried.get(i).texture().id();
            if (texture != null) {
                props[i].fill(carried.get(i).mesh(), skin, light);
                collector.submitCustomGeometry(pose, RenderTypes.entityCutoutNoCull(texture), props[i]);
            }
        }
    }

    /** Poses the rig of {@code state}'s arm shape at the clip's time now, or returns null when nothing plays. */
    private RiggedMesh posed(EmoteLibrary library, AvatarRenderState state) {
        EmoteLibrary.Emote emote = playing;
        if (emote == null) {
            return null;
        }
        boolean slim = state.skin.model() == PlayerModelType.SLIM;
        RiggedMesh rig = library.rig(slim);
        if (rig != posedRig) {
            world = rig.matrices();
            skin = rig.matrices();
            posedRig = rig;
        }
        rig.pose(slim ? emote.slim() : emote.wide(), emote.clip().time(elapsed()), world, skin);
        return rig;
    }

    /**
     * A sound played straight from {@code assets/kuruma/sounds/<path>.ogg}, streamed, once, not
     * positioned, in the music block volume: the module ships no {@code sounds.json}.
     */
    private static final class FileSound extends AbstractSoundInstance {

        FileSound(Identifier file, float volume) {
            super(file, SoundSource.RECORDS, RandomSource.create());
            this.volume = volume;
            this.attenuation = SoundInstance.Attenuation.NONE;
            this.relative = true;
        }

        @Override
        public WeighedSoundEvents resolve(SoundManager manager) {
            WeighedSoundEvents events = new WeighedSoundEvents(identifier, null);
            sound = new Sound(identifier, ConstantFloat.of(1.0f), ConstantFloat.of(1.0f), 1, Sound.Type.FILE, true, false, 16);
            events.addSound(sound);
            return events;
        }
    }

    /** The skinned corners of one mesh, kept between frames and written out when the collector draws. */
    private static final class Geometry implements SubmitNodeCollector.CustomGeometryRenderer {

        private RiggedMesh mesh;
        private float[] positions = new float[0];
        private float[] normals = new float[0];
        private int light;

        void fill(RiggedMesh source, Matrix4f[] skin, int packedLight) {
            if (positions.length != source.corners * 3) {
                positions = new float[source.corners * 3];
                normals = new float[source.corners * 3];
            }
            mesh = source;
            light = packedLight;
            source.skin(skin, positions, normals);
        }

        @Override
        public void render(PoseStack.Pose pose, VertexConsumer consumer) {
            for (int corner = 0; corner + 2 < mesh.corners; corner += 3) {
                vertex(pose, consumer, corner);
                vertex(pose, consumer, corner + 1);
                vertex(pose, consumer, corner + 2);
                vertex(pose, consumer, corner + 2);
            }
        }

        private void vertex(PoseStack.Pose pose, VertexConsumer consumer, int corner) {
            int p = corner * 3;
            consumer.addVertex(pose, positions[p], RIG_TOP - positions[p + 1], -positions[p + 2])
                .setColor(0xFFFFFFFF)
                .setUv(mesh.uvs[corner * 2], mesh.uvs[corner * 2 + 1])
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, normals[p], -normals[p + 1], -normals[p + 2]);
        }
    }
}
