package dev.kuruma.features.visuals.bedrock;

import com.google.gson.JsonObject;
import dev.kuruma.api.anim.bedrock.ClipFile;
import dev.kuruma.api.anim.bedrock.KeyChannel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The animations of one model, from a Bedrock animation file ({@code "animations"}), with their
 * bones matched to the model's.
 *
 * <p>A channel - rotation in degrees, position in pixels, scale as a factor - is a constant (a number
 * or a vector) or keyframes by time in seconds; a keyframe is a vector, a number, or an object with
 * {@code vector} or {@code pre}/{@code post}, an optional {@code lerp_mode} ({@code linear},
 * {@code catmullrom}, {@code step}) and an optional {@code easing} into it. A keyframe that names
 * no mode is smoothed with Catmull-Rom, as the reference draws every keyframe (ADR-0176); one that
 * names {@code linear} on both ends of a segment, a {@code step} or an easing is drawn that way.
 * Expressions (Molang) are not evaluated: such a keyframe is left out and reported. An animation
 * without {@code animation_length} lasts until its last keyframe.
 *
 * <p>Each animation also gets the wearer state it plays in, from its name ({@link WearerMotion#stateOf}).
 */
public final class BedrockAnimations {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");

    /** One animation: its state, whether it loops, its length in seconds and its bone tracks. */
    public record Clip(String name, String state, boolean loop, float length, List<Track> tracks) {}

    /** What one clip does to one bone; a channel the clip leaves alone is {@code null}. */
    public record Track(int bone, KeyChannel rotation, KeyChannel position, KeyChannel scale) {}

    /** No animations: the model stays in its rest pose. */
    public static final BedrockAnimations NONE = new BedrockAnimations(List.of());

    private final List<Clip> clips;
    private final Clip[] byMotion;

    private BedrockAnimations(List<Clip> clips) {
        this.clips = List.copyOf(clips);
        Map<String, Clip> byState = new LinkedHashMap<>();
        for (Clip clip : clips) {
            byState.put(clip.state(), clip);
        }
        byMotion = new Clip[WearerMotion.values().length];
        Clip first = clips.isEmpty() ? null : byState.get(clips.get(0).state());
        for (WearerMotion motion : WearerMotion.values()) {
            Clip clip = byState.get(motion.key());
            if (clip == null && motion.fallback() != null) {
                clip = byState.get(motion.fallback());
            }
            if (clip == null) {
                clip = byState.get("idle");
            }
            byMotion[motion.ordinal()] = clip == null ? first : clip;
        }
    }

    /** Every animation in file order. */
    public List<Clip> clips() {
        return clips;
    }

    /**
     * The clip played in {@code motion}: the one for its state, else for its fallback state, else
     * the idle one, else the state of the file's first animation; {@code null} when there are none.
     * When two animations map to one state, the later one in the file is played.
     */
    public Clip clip(WearerMotion motion) {
        return byMotion[motion.ordinal()];
    }

    /**
     * Reads an animation file for {@code geometry}. Tracks of bones the model does not have are
     * dropped with one warning per file.
     */
    public static BedrockAnimations read(JsonObject file, BedrockGeometry geometry, String source) {
        if (!file.has("animations")) {
            return NONE;
        }
        List<Clip> clips = new ArrayList<>();
        Set<String> unknown = new LinkedHashSet<>();
        for (ClipFile.Clip animation : ClipFile.read(file, source)) {
            List<Track> tracks = new ArrayList<>();
            for (var bone : animation.bones().entrySet()) {
                int index = geometry.bone(bone.getKey());
                if (index < 0) {
                    unknown.add(bone.getKey());
                    continue;
                }
                ClipFile.Bone channels = bone.getValue();
                if (channels.rotation() != null || channels.position() != null || channels.scale() != null) {
                    tracks.add(new Track(index, channels.rotation(), channels.position(), channels.scale()));
                }
            }
            clips.add(new Clip(animation.name(), WearerMotion.stateOf(animation.name()), animation.loop(),
                animation.length(), tracks));
        }
        if (!unknown.isEmpty()) {
            LOGGER.warn("{}: animated bones missing from the model are ignored: {}", source, unknown);
        }
        return new BedrockAnimations(clips);
    }

    /** Where the clip is {@code seconds} after it started: wrapped when it loops, held at its end otherwise. */
    public static float time(Clip clip, float seconds) {
        return clip.loop() && clip.length() > 0.0f ? seconds % clip.length() : Math.min(seconds, clip.length());
    }
}
