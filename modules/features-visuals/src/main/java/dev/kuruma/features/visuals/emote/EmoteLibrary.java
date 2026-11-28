package dev.kuruma.features.visuals.emote;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.render.WorldTexture;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The emotes shipped with the client, read from {@code /assets/kuruma/emotes/}: the two player
 * rigs (wide and slim arms), and for each emote in {@code index.json} its clip, played for its
 * frame count, looping or not, its props and its sound.
 */
public final class EmoteLibrary {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/emotes");
    private static final String ROOT = "/assets/kuruma/emotes/";

    /** A prop: a textured mesh carried by the rig's bones. */
    record Prop(RiggedMesh mesh, WorldTexture texture) {
    }

    /**
     * One emote. {@code wide} and {@code slim} are its clip's channels bound to each rig; the sound
     * is a path under {@code assets/kuruma/sounds/} without its extension, or null.
     */
    public record Emote(String key, BoneClip clip, BoneClip.Channel[][] wide, BoneClip.Channel[][] slim,
                        List<Prop> props, String sound) {
    }

    private final RiggedMesh wide;
    private final RiggedMesh slim;
    private final List<Emote> emotes;

    private EmoteLibrary(RiggedMesh wide, RiggedMesh slim, List<Emote> emotes) {
        this.wide = wide;
        this.slim = slim;
        this.emotes = List.copyOf(emotes);
    }

    RiggedMesh rig(boolean slimArms) {
        return slimArms ? slim : wide;
    }

    /** The emotes in index order. */
    public List<Emote> emotes() {
        return emotes;
    }

    /** The emote with this key, or null. */
    public Emote emote(String key) {
        for (Emote emote : emotes) {
            if (emote.key().equals(key)) {
                return emote;
            }
        }
        return null;
    }

    /**
     * Reads the shipped emotes. An emote that cannot be read is left out with an error in the log;
     * a missing rig or index fails the whole library.
     */
    public static EmoteLibrary load() {
        RiggedMesh wide = RigReader.mesh(text("rig/default.bobj"));
        RiggedMesh slim = RigReader.mesh(text("rig/slim.bobj"));
        List<Emote> emotes = new ArrayList<>();
        for (JsonElement element : JsonParser.parseString(text("index.json")).getAsJsonArray()) {
            JsonObject entry = element.getAsJsonObject();
            String key = entry.get("key").getAsString();
            try {
                BoneClip clip = RigReader.clip(text("clips/" + key + ".bobj"), entry.get("action").getAsString(),
                    entry.get("duration").getAsInt(), entry.get("loop").getAsBoolean());
                List<Prop> props = new ArrayList<>();
                for (JsonElement prop : entry.getAsJsonArray("props")) {
                    String name = prop.getAsString();
                    props.add(new Prop(RigReader.prop(text("props/" + name + ".bobj"), wide),
                        WorldTexture.classpath("/assets/kuruma/textures/emote/prop/" + name + ".png")));
                }
                String sound = entry.get("sound").isJsonNull() ? null : "emote/" + entry.get("sound").getAsString();
                emotes.add(new Emote(key, clip, clip.bind(wide), clip.bind(slim), List.copyOf(props), sound));
            } catch (RuntimeException e) {
                LOGGER.error("The emote '{}' cannot be read and is left out", key, e);
            }
        }
        return new EmoteLibrary(wide, slim, emotes);
    }

    private static String text(String path) {
        try (InputStream in = EmoteLibrary.class.getResourceAsStream(ROOT + path)) {
            if (in == null) {
                throw new IllegalStateException("Missing emote resource " + ROOT + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read " + ROOT + path, e);
        }
    }
}
