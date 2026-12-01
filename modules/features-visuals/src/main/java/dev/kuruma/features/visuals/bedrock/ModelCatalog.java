package dev.kuruma.features.visuals.bedrock;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.render.WorldTexture;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * The cosmetic models shipped with the client: their slots and how they sit on the player, from
 * {@code /assets/kuruma/models/cosmetics/catalog.json}. A model's files are its geometry
 * ({@code <id>.geo.json}), its animations when it has any ({@code <id>.animation.json}) beside the
 * catalog, and its texture ({@code /assets/kuruma/textures/cosmetics/models/<id>.png}).
 */
public final class ModelCatalog {

    /** Where the catalog and the model files are on the class path. */
    public static final String MODELS = "/assets/kuruma/models/cosmetics/";
    /** Where the model textures are on the class path. */
    public static final String TEXTURES = "/assets/kuruma/textures/cosmetics/models/";

    /** What a model is worn as; one model per slot is worn at a time. */
    public enum Slot { HAT, WINGS, PET, BACK, SHIELD }

    /** The part of the player the model follows (the head, the body or the left arm). */
    public enum Attach {
        HEAD(0.0f),
        BODY(-0.3f),
        LEFT_ARM(-0.25f);

        private final float lift;

        Attach(float lift) {
            this.lift = lift;
        }

        /** Added to the model's height on this part, in blocks. */
        public float lift() {
            return lift;
        }
    }

    /** A texture shown one frame at a time: frames stacked down the texture, each shown for {@code ticks} ticks. */
    public record Frames(int count, int height, int total, int ticks) {

        /** The V offset (a fraction of the texture height) of the frame shown at {@code millis}. */
        public float offset(long millis) {
            int frame = (int) (millis / 50L / ticks % count);
            return (float) height / total * frame;
        }
    }

    /**
     * One model: offset in blocks, rotation in degrees (pitch, yaw, roll), uniform scale; {@code frames}
     * is {@code null} for a still texture.
     */
    public record Entry(String id, Slot slot, Attach attach, float x, float y, float z, float pitch, float yaw,
                        float roll, float scale, boolean animated, Frames frames) {}

    private ModelCatalog() {
    }

    /** Reads the catalog. */
    public static List<Entry> read() throws IOException {
        JsonObject file = json(MODELS + "catalog.json");
        List<Entry> entries = new ArrayList<>();
        for (JsonElement element : file.getAsJsonArray("models")) {
            JsonObject model = element.getAsJsonObject();
            var offset = model.getAsJsonArray("offset");
            var rotation = model.getAsJsonArray("rotation");
            Frames frames = null;
            if (model.has("frames")) {
                JsonObject f = model.getAsJsonObject("frames");
                frames = new Frames(f.get("count").getAsInt(), f.get("height").getAsInt(), f.get("total").getAsInt(),
                    f.get("ticks").getAsInt());
            }
            entries.add(new Entry(model.get("id").getAsString(),
                Slot.valueOf(model.get("slot").getAsString().toUpperCase(Locale.ROOT)),
                Attach.valueOf(model.get("attach").getAsString().toUpperCase(Locale.ROOT)),
                offset.get(0).getAsFloat(), offset.get(1).getAsFloat(), offset.get(2).getAsFloat(),
                rotation.get(0).getAsFloat(), rotation.get(1).getAsFloat(), rotation.get(2).getAsFloat(),
                model.get("scale").getAsFloat(), model.get("animated").getAsBoolean(), frames));
        }
        return List.copyOf(entries);
    }

    /** The texture of {@code entry}, read on first use. */
    public static WorldTexture texture(Entry entry) {
        return WorldTexture.classpath(TEXTURES + entry.id() + ".png");
    }

    /** Reads one model's geometry and animations, to be drawn with {@code texture}. */
    public static WornModel load(Entry entry, WorldTexture texture) throws IOException {
        String base = MODELS + entry.id();
        BedrockGeometry geometry = BedrockGeometry.read(json(base + ".geo.json"));
        BedrockAnimations animations = entry.animated()
            ? BedrockAnimations.read(json(base + ".animation.json"), geometry, entry.id())
            : BedrockAnimations.NONE;
        return new WornModel(entry, geometry, animations, texture);
    }

    private static JsonObject json(String resource) throws IOException {
        try (InputStream in = ModelCatalog.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IOException("Missing " + resource);
            }
            try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                return JsonParser.parseReader(reader).getAsJsonObject();
            }
        }
    }
}
