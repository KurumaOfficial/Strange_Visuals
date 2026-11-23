package dev.kuruma.features.client.mcp;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import dev.kuruma.api.feature.FeatureCatalog;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import net.minecraft.SharedConstants;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.InactivityFpsLimit;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.server.level.ParticleStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class MinecraftVideoSettings implements McpTools.VideoSettings {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/mcp");
    private static final String OPTIMIZATION = "optimization";
    private static final String INACTIVITY_FPS_LIMIT = "inactivity_fps_limit";
    // The vanilla graphics-mode migration at this version would overwrite a patched vignette.
    private static final int VIGNETTE_DATA_VERSION = 4651;
    private static final List<VideoOption<?>> OPTIONS = List.of(
        VideoOption.integer("render_distance", "renderDistance", Options::renderDistance),
        VideoOption.integer("simulation_distance", "simulationDistance", Options::simulationDistance),
        VideoOption.framerate(Options::framerateLimit),
        VideoOption.choice(INACTIVITY_FPS_LIMIT, "inactivityFpsLimit", Options::inactivityFpsLimit,
            InactivityFpsLimit.values()),
        VideoOption.toggle("vsync", "enableVsync", Options::enableVsync),
        VideoOption.choice("clouds", "renderClouds", Options::cloudStatus, CloudStatus.values()),
        VideoOption.integer("cloud_distance", "cloudRange", Options::cloudRange),
        VideoOption.choice("particles", "particles", Options::particles, ParticleStatus.values()),
        VideoOption.toggle("entity_shadows", "entityShadows", Options::entityShadows),
        VideoOption.entityDistance(Options::entityDistanceScaling),
        VideoOption.toggle("ambient_occlusion", "ao", Options::ambientOcclusion),
        VideoOption.toggle("cutout_leaves", "cutoutLeaves", Options::cutoutLeaves),
        VideoOption.toggle("improved_transparency", "improvedTransparency", Options::improvedTransparency),
        VideoOption.toggle("vignette", "vignette", Options::vignette),
        VideoOption.integer("biome_blend", "biomeBlendRadius", Options::biomeBlendRadius),
        VideoOption.integer("weather_radius", "weatherRadius", Options::weatherRadius),
        VideoOption.choice("prioritize_chunk_updates", "prioritizeChunkUpdates", Options::prioritizeChunkUpdates,
            PrioritizeChunkUpdates.values())
    );
    private static final List<String> IDS = OPTIONS.stream().map(VideoOption::id).toList();

    private final McpClientThread clientThread;
    private final FeatureCatalog features;

    MinecraftVideoSettings(McpClientThread clientThread, FeatureCatalog features) {
        this.clientThread = clientThread;
        this.features = features;
    }

    @Override
    public List<String> settingIds() {
        return IDS;
    }

    @Override
    public JsonObject read() {
        return clientThread.call(game -> {
            JsonObject settings = new JsonObject();
            for (VideoOption<?> option : OPTIONS) {
                settings.add(option.id(), option.describe(game.options));
            }
            JsonObject result = new JsonObject();
            result.add("settings", settings);
            return result;
        });
    }

    @Override
    public JsonObject performance() {
        return clientThread.call(game -> {
            JsonObject result = new JsonObject();
            var framerate = game.getFramerateLimitTracker();
            result.addProperty("fps", game.getFps());
            result.addProperty("effective_fps_limit", framerate.getFramerateLimit());
            result.addProperty("fps_throttle_reason", framerate.getThrottleReason().name().toLowerCase(Locale.ROOT));
            result.addProperty("in_world", game.level != null);
            result.addProperty("effective_render_distance", game.options.getEffectiveRenderDistance());
            return result;
        });
    }

    @Override
    public JsonObject write(String id, JsonElement value) {
        return clientThread.call(game -> writeOnClient(game.options, id, value));
    }

    JsonObject writeOnClient(Options options, String id, JsonElement value) {
        if (features.find(OPTIMIZATION).isPresent() && features.isEnabled(OPTIMIZATION)) {
            // Keep runtime overrides separate from persistent user choices.
            throw new McpTools.ToolFailure("Turn off Kuruma Optimization before saving Minecraft video options");
        }
        return apply(options, OPTIONS.get(IDS.indexOf(id)), value);
    }

    private static <T> JsonObject apply(Options options, VideoOption<T> setting, JsonElement input) {
        OptionInstance<T> option = setting.getOption().apply(options);
        T requested = setting.decode(option, input);
        T previous = option.get();
        switch (setting.id()) {
            case "max_fps", INACTIVITY_FPS_LIMIT, "vsync", "vignette" ->
                saveIndependent(options, setting, option, requested, previous);
            default -> saveVanilla(options, setting, option, requested, previous);
        }
        JsonObject result = new JsonObject();
        result.addProperty("setting", setting.id());
        result.add("previous_value", setting.encode(previous));
        result.add("value", setting.encode(option.get()));
        result.addProperty("changed", !previous.equals(option.get()));
        result.addProperty("persisted", true);
        return result;
    }

    private static <T> void saveIndependent(Options options, VideoOption<T> setting, OptionInstance<T> option,
                                            T requested, T previous) {
        try {
            JsonElement encoded = option.codec().encodeStart(JsonOps.INSTANCE, requested).result()
                .orElseThrow(() -> new IOException("The vanilla option codec could not encode the requested value"));
            int version = SharedConstants.getCurrentVersion().dataVersion().version();
            int minimumVersion = "vignette".equals(setting.id()) ? VIGNETTE_DATA_VERSION : 0;
            try (OptionsFilePatch update = OptionsFilePatch.prepare(options.getFile().toPath(), setting.storageKey(),
                encoded.toString(), version, minimumVersion)) {
                update.commit(() -> applyValue(option, requested), () -> applyValue(option, previous));
            }
        } catch (OptionsFilePatch.OldOptionsFormat failure) {
            throw new McpTools.ToolFailure("Save video settings in Minecraft to migrate options.txt before changing vignette through MCP");
        } catch (IOException | RuntimeException failure) {
            LOGGER.warn("Could not atomically save Minecraft video option {}", setting.id(), failure);
            throw new McpTools.ToolFailure("Minecraft could not atomically save this setting. Read the current value before retrying.");
        }
        try {
            options.broadcastOptions();
        } catch (RuntimeException failure) {
            LOGGER.warn("Saved Minecraft video option {} but could not broadcast client options", setting.id(), failure);
        }
    }

    private static <T> void saveVanilla(Options options, VideoOption<T> setting, OptionInstance<T> option,
                                        T requested, T previous) {
        try {
            applyValue(option, requested);
            options.save();
            if (!persisted(options.getFile().toPath(), option.codec(), setting.storageKey(), requested)) {
                throw new IOException("The vanilla options file did not contain the requested value");
            }
        } catch (IOException | RuntimeException failure) {
            LOGGER.warn("Could not verify Minecraft video option {}", setting.id(), failure);
            if (!previous.equals(requested)) {
                restore(options, option, previous, setting);
            }
            throw new McpTools.ToolFailure("Minecraft could not apply and save this setting. Read it again before retrying.");
        }
    }

    private static <T> void applyValue(OptionInstance<T> option, T value) {
        if (!value.equals(option.get())) {
            option.set(value);
        }
        if (!value.equals(option.get())) {
            throw new IllegalStateException("Minecraft did not accept the requested value");
        }
    }

    static <T> boolean persisted(Path file, Codec<T> codec, String key, T requested) throws IOException {
        String prefix = key + ':';
        String stored = null;
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(prefix)) {
                    stored = line.substring(prefix.length());
                }
            }
        }
        if (stored == null) {
            return false;
        }
        // Options.load collects all lines by exact key before decoding the last assignment.
        try {
            JsonElement encoded = stored.isEmpty() ? new JsonPrimitive("") : JsonParser.parseString(stored);
            return codec.parse(JsonOps.INSTANCE, encoded).result().filter(requested::equals).isPresent();
        } catch (JsonParseException failure) {
            throw new IOException("The last Minecraft options entry for " + key + " contains invalid JSON", failure);
        }
    }

    private static <T> void restore(Options options, OptionInstance<T> option, T previous, VideoOption<T> setting) {
        try {
            option.set(previous);
            options.save();
            if (!persisted(options.getFile().toPath(), option.codec(), setting.storageKey(), previous)) {
                throw new IOException("The vanilla options file did not contain the previous value");
            }
        } catch (IOException | RuntimeException failure) {
            LOGGER.warn("Could not restore and save the previous Minecraft video option {}", setting.id(), failure);
        }
    }
}
