package dev.kuruma.features.client.mcp;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import dev.kuruma.api.feature.FeatureCatalog;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.server.level.ParticleStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class MinecraftVideoSettings implements McpTools.VideoSettings {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/mcp");
    private static final String OPTIMIZATION = "optimization";
    private static final List<VideoOption<?>> OPTIONS = List.of(
        VideoOption.integer("render_distance", "renderDistance", Options::renderDistance),
        VideoOption.integer("simulation_distance", "simulationDistance", Options::simulationDistance),
        VideoOption.framerate(Options::framerateLimit),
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
            result.addProperty("fps", game.getFps());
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
            // Vanilla saves all options, including Optimization's temporary overrides.
            throw new McpTools.ToolFailure("Turn off Kuruma Optimization before saving Minecraft video options");
        }
        return apply(options, OPTIONS.get(IDS.indexOf(id)), value);
    }

    private static <T> JsonObject apply(Options options, VideoOption<T> setting, JsonElement input) {
        OptionInstance<T> option = setting.getOption().apply(options);
        T requested = setting.decode(option, input);
        T previous = option.get();
        boolean changed = !previous.equals(requested);
        try {
            if (changed) {
                option.set(requested);
            }
            if (!requested.equals(option.get())) {
                throw new IOException("Minecraft did not accept the requested value");
            }
            options.save();
            if (!persisted(options, option, setting.storageKey(), requested)) {
                throw new IOException("The vanilla options file did not contain the requested value");
            }
        } catch (IOException | RuntimeException failure) {
            LOGGER.warn("Could not verify Minecraft video option {}", setting.id(), failure);
            if (changed) {
                restore(options, option, previous, setting);
            }
            throw new McpTools.ToolFailure("Minecraft could not apply and save this setting. Read it again before retrying.");
        }
        JsonObject result = new JsonObject();
        result.addProperty("setting", setting.id());
        result.add("previous_value", setting.encode(previous));
        result.add("value", setting.encode(option.get()));
        result.addProperty("changed", changed);
        result.addProperty("persisted", true);
        return result;
    }

    private static <T> boolean persisted(Options options, OptionInstance<T> option, String key, T requested)
        throws IOException {
        String prefix = key + ':';
        try (BufferedReader reader = Files.newBufferedReader(options.getFile().toPath())) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(prefix)) {
                    JsonElement encoded = JsonParser.parseString(line.substring(prefix.length()));
                    return option.codec().parse(JsonOps.INSTANCE, encoded).result().filter(requested::equals).isPresent();
                }
            }
        }
        return false;
    }

    private static <T> void restore(Options options, OptionInstance<T> option, T previous, VideoOption<T> setting) {
        try {
            option.set(previous);
            options.save();
            if (!persisted(options, option, setting.storageKey(), previous)) {
                throw new IOException("The vanilla options file did not contain the previous value");
            }
        } catch (IOException | RuntimeException failure) {
            LOGGER.warn("Could not restore and save the previous Minecraft video option {}", setting.id(), failure);
        }
    }
}
