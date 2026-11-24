package dev.kuruma.core.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.client.FeatureTransfer;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.core.feature.QuietToggles;
import java.util.Objects;
import java.util.Optional;

/**
 * A feature's block of the config file as one line of JSON:
 * {@code {"kuruma":"feature","feature":"<id>","config":{...}}}, the block as the file has it.
 */
public final class FeatureTransferImpl implements FeatureTransfer {

    static final String MARK_KEY = "kuruma";
    static final String MARK = "feature";
    static final String FEATURE_KEY = "feature";
    static final String CONFIG_KEY = "config";
    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    private final FeatureCatalog features;
    private final ConfigService config;

    public FeatureTransferImpl(FeatureCatalog features, ConfigService config) {
        this.features = Objects.requireNonNull(features, "features");
        this.config = Objects.requireNonNull(config, "config");
    }

    @Override
    public String copy(String featureId) {
        Feature feature = features.find(featureId)
            .orElseThrow(() -> new IllegalArgumentException("No feature '" + featureId + "'"));
        JsonObject root = new JsonObject();
        root.addProperty(MARK_KEY, MARK);
        root.addProperty(FEATURE_KEY, feature.id());
        root.add(CONFIG_KEY, config.sectionOf(feature));
        return GSON.toJson(root);
    }

    @Override
    public Optional<String> paste(String text) {
        if (text == null || text.isBlank()) {
            return Optional.empty();
        }
        JsonElement parsed;
        try {
            parsed = JsonParser.parseString(text.strip());
        } catch (JsonParseException e) {
            return Optional.empty();
        }
        if (!(parsed instanceof JsonObject root)
            || !(root.get(MARK_KEY) instanceof JsonPrimitive mark) || !MARK.equals(mark.getAsString())
            || !(root.get(FEATURE_KEY) instanceof JsonPrimitive id) || !id.isString()
            || !(root.get(CONFIG_KEY) instanceof JsonObject section)) {
            return Optional.empty();
        }
        if (section.get(ConfigService.KEY_SETTINGS) instanceof JsonObject settings) {
            // A block copied by a build before ADR-0085 still carries the old setting ids.
            LegacyIds.get().renameSettings(id.getAsString(), settings);
        }
        Optional<Feature> feature = features.find(id.getAsString());
        feature.ifPresent(found -> QuietToggles.run(() -> config.applySection(found, section)));
        return feature.map(Feature::id);
    }
}
