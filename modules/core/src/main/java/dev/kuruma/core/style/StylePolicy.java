package dev.kuruma.core.style;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.core.module.ModuleSource;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The styles this build offers (ADR-0365, ADR-0366): the GUI layouts, the HUD layouts and the start
 * screens. The build writes the choice into {@value #RESOURCE} with a hash of it and repeats the hash in the
 * root {@code fabric.mod.json}; the registries ask this policy before they take a style, so a style outside
 * it is never listed, never selected, never read from a config, even when its module is on the class path.
 *
 * <p>The record is read once when the client starts. A record that is missing, malformed, edited so that its
 * hash no longer matches, or that disagrees with the root metadata is not guessed at: the policy then offers
 * no style at all and the log says why. A build without a restriction carries a record that names no list.
 */
public final class StylePolicy {

    public static final String RESOURCE = "build_styles.json";
    /** Where the build packs the record; one copy exists in a sound bundle. */
    static final String PATH = "dev/kuruma/core/style/" + RESOURCE;
    static final int VERSION = 1;
    static final String HEADER = "kuruma-styles/1";

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/styles");
    private static final String[] SURFACES = {"gui", "hud", "start"};

    private final StyleFilter gui;
    private final StyleFilter hud;
    private final StyleFilter start;
    private final String hash;

    private StylePolicy(StyleFilter gui, StyleFilter hud, StyleFilter start, String hash) {
        this.gui = gui;
        this.hud = hud;
        this.start = start;
        this.hash = hash;
    }

    /** Every style; what tests and the full build use. */
    public static StylePolicy unrestricted() {
        return new StylePolicy(StyleFilter.all(), StyleFilter.all(), StyleFilter.all(), null);
    }

    /** No style: the answer when the build record cannot be trusted. */
    public static StylePolicy denyAll() {
        return new StylePolicy(StyleFilter.none(), StyleFilter.none(), StyleFilter.none(), null);
    }

    /** A policy of explicit lists; {@code null} leaves a surface unrestricted. Used by tests. */
    public static StylePolicy of(List<String> gui, List<String> hud, List<String> start) {
        return new StylePolicy(filter(gui), filter(hud), filter(start), null);
    }

    private static StyleFilter filter(List<String> tokens) {
        return tokens == null ? StyleFilter.all() : StyleFilter.only(tokens);
    }

    public StyleFilter gui() {
        return gui;
    }

    public StyleFilter hud() {
        return hud;
    }

    public StyleFilter start() {
        return start;
    }

    public boolean restricted() {
        return gui.restricted() || hud.restricted() || start.restricted();
    }

    /** The hash the record carried, or {@code null} for a policy that was not read from a record. */
    public String hash() {
        return hash;
    }

    @Override
    public String toString() {
        return "gui=" + gui + "; hud=" + hud + "; start=" + start;
    }

    // --- reading the record ------------------------------------------------------------------

    /**
     * Reads the record packed into the core and checks it against the root metadata. Never throws: a record
     * that cannot be trusted gives {@link #denyAll()}.
     */
    public static StylePolicy load(ModuleSource modules) {
        Objects.requireNonNull(modules, "modules");
        String text;
        try {
            List<URL> copies = Collections.list(StylePolicy.class.getClassLoader().getResources(PATH));
            if (copies.size() != 1) {
                LOGGER.error("Found {} copies of the style record {} (one expected); no style is offered", copies.size(), PATH);
                return denyAll();
            }
            try (InputStream in = copies.get(0).openStream()) {
                text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            LOGGER.error("The style record {} cannot be read; no style is offered", PATH, e);
            return denyAll();
        }
        try {
            StylePolicy policy = parse(text, modules.rootStyles());
            if (policy.restricted()) {
                LOGGER.info("This build offers only these styles: {}", policy);
            }
            return policy;
        } catch (IllegalArgumentException e) {
            LOGGER.error("The style record of this build is not trustworthy ({}); no style is offered", e.getMessage());
            return denyAll();
        }
    }

    /**
     * @param text the content of the record
     * @param root what the root {@code fabric.mod.json} says, when the bundle is loaded
     * @throws IllegalArgumentException when the record is malformed, its hash is wrong or it differs from the root
     */
    static StylePolicy parse(String text, ModuleSource.RootStyles root) {
        JsonObject record;
        try {
            JsonElement parsed = JsonParser.parseString(text);
            if (!parsed.isJsonObject()) {
                throw new IllegalArgumentException("not a JSON object");
            }
            record = parsed.getAsJsonObject();
        } catch (JsonParseException e) {
            throw new IllegalArgumentException("not valid JSON: " + e.getMessage());
        }
        for (String key : record.keySet()) {
            if (!key.equals("version") && !key.equals("hash") && !List.of(SURFACES).contains(key)) {
                throw new IllegalArgumentException("unknown key '" + key + "'");
            }
        }
        if (!record.has("version") || !record.get("version").isJsonPrimitive()
            || !record.get("version").getAsJsonPrimitive().isNumber() || record.get("version").getAsInt() != VERSION) {
            throw new IllegalArgumentException("unsupported version");
        }
        List<List<String>> lists = new ArrayList<>(SURFACES.length);
        for (String surface : SURFACES) {
            lists.add(record.has(surface) ? tokens(surface, record.get(surface)) : null);
        }
        String hash = record.has("hash") && record.get("hash").isJsonPrimitive()
            && record.get("hash").getAsJsonPrimitive().isString() ? record.get("hash").getAsString() : null;
        String expected = hash(canonical(lists.get(0), lists.get(1), lists.get(2)));
        if (!expected.equals(hash)) {
            throw new IllegalArgumentException("the record was changed after the build (hash mismatch)");
        }
        if (root.bundled() && !expected.equals(root.hash())) {
            throw new IllegalArgumentException("the record does not belong to this bundle (root hash mismatch)");
        }
        return new StylePolicy(filter(lists.get(0)), filter(lists.get(1)), filter(lists.get(2)), expected);
    }

    private static List<String> tokens(String surface, JsonElement element) {
        if (!element.isJsonArray() || element.getAsJsonArray().isEmpty()) {
            throw new IllegalArgumentException("'" + surface + "' is not a non-empty list");
        }
        JsonArray array = element.getAsJsonArray();
        List<String> tokens = new ArrayList<>(array.size());
        for (JsonElement item : array) {
            if (!item.isJsonPrimitive() || !item.getAsJsonPrimitive().isString()
                || !StyleFilter.TOKEN.matcher(item.getAsString()).matches()) {
                throw new IllegalArgumentException("'" + surface + "' holds something that is not a style id");
            }
            tokens.add(item.getAsString());
        }
        return tokens;
    }

    /** The text the build hashes: the header, then one line per surface, {@code *} for no restriction. */
    static String canonical(List<String> gui, List<String> hud, List<String> start) {
        StringBuilder text = new StringBuilder(HEADER).append('\n');
        List<List<String>> lists = java.util.Arrays.asList(gui, hud, start);
        for (int index = 0; index < SURFACES.length; index++) {
            List<String> list = lists.get(index);
            text.append(SURFACES[index]).append('=').append(list == null ? "*" : String.join(",", list)).append('\n');
        }
        return text.toString();
    }

    static String hash(String text) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(digest.length * 2);
            for (byte value : digest) {
                hex.append(Character.forDigit((value >> 4) & 0xF, 16)).append(Character.forDigit(value & 0xF, 16));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is part of every Java runtime", e);
        }
    }
}
