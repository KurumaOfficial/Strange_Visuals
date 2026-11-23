package dev.kuruma.features.client.mcp;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;

record VideoOption<T>(String id, String storageKey, Function<Options, OptionInstance<T>> getOption, Value<T> value) {

    static VideoOption<Boolean> toggle(String id, String key, Function<Options, OptionInstance<Boolean>> option) {
        return new VideoOption<>(id, key, option, new Value<>(instance -> type("boolean"), JsonPrimitive::new, input -> {
            JsonPrimitive primitive = primitive(input);
            if (!primitive.isBoolean()) {
                throw new IllegalArgumentException("Expected a Boolean");
            }
            return primitive.getAsBoolean();
        }));
    }

    static VideoOption<Integer> integer(String id, String key, Function<Options, OptionInstance<Integer>> option) {
        return new VideoOption<>(id, key, option, new Value<>(instance -> {
            Object values = instance.values();
            if (values instanceof OptionInstance.IntRange range) {
                return range("integer", range.minInclusive(), range.maxInclusive(), 1);
            }
            throw new IllegalStateException("Expected an integer range for video option " + id);
        }, JsonPrimitive::new, VideoOption::wholeNumber));
    }

    static VideoOption<Integer> framerate(Function<Options, OptionInstance<Integer>> option) {
        return new VideoOption<>("max_fps", "maxFps", option, new Value<>(instance -> {
            JsonObject schema = range("integer", 10, Options.UNLIMITED_FRAMERATE_CUTOFF, 10);
            schema.addProperty("description", "260 represents Unlimited in Minecraft");
            return schema;
        }, JsonPrimitive::new, VideoOption::wholeNumber));
    }

    static VideoOption<Double> entityDistance(Function<Options, OptionInstance<Double>> option) {
        return new VideoOption<>("entity_distance", "entityDistanceScaling", option,
            new Value<>(instance -> range("number", 0.5, 5, 0.25), JsonPrimitive::new, input -> number(input).doubleValue()));
    }

    static <E extends Enum<E>> VideoOption<E> choice(String id, String key, Function<Options, OptionInstance<E>> option,
                                                     E[] choices) {
        Map<String, E> allowed = new LinkedHashMap<>();
        for (E choice : choices) {
            allowed.put(enumName(choice), choice);
        }
        return new VideoOption<>(id, key, option, new Value<>(instance -> {
            JsonObject schema = type("string");
            JsonArray names = new JsonArray();
            allowed.keySet().forEach(names::add);
            schema.add("enum", names);
            return schema;
        }, item -> new JsonPrimitive(enumName(item)), input -> {
            E selected = allowed.get(McpJson.string(input));
            if (selected == null) {
                throw new IllegalArgumentException("Expected one of " + allowed.keySet());
            }
            return selected;
        }));
    }

    JsonObject describe(Options options) {
        OptionInstance<T> option = getOption.apply(options);
        JsonObject result = new JsonObject();
        result.add("value", value.encode.apply(option.get()));
        result.add("schema", value.schema.apply(option));
        return result;
    }

    T decode(OptionInstance<T> option, JsonElement input) {
        JsonObject schema = value.schema.apply(option);
        if (schema.has("minimum")) {
            BigDecimal supplied = number(input);
            BigDecimal min = schema.get("minimum").getAsBigDecimal();
            BigDecimal max = schema.get("maximum").getAsBigDecimal();
            BigDecimal step = schema.get("multipleOf").getAsBigDecimal();
            if (supplied.compareTo(min) < 0 || supplied.compareTo(max) > 0 || !multiple(supplied, step)) {
                throw new IllegalArgumentException("Expected a number from " + min + " to " + max + " in steps of " + step);
            }
        }
        return value.decode.apply(input);
    }

    JsonPrimitive encode(T item) {
        return value.encode.apply(item);
    }

    private static JsonObject type(String type) {
        JsonObject schema = new JsonObject();
        schema.addProperty("type", type);
        return schema;
    }

    private static JsonObject range(String type, Number min, Number max, Number step) {
        JsonObject schema = type(type);
        schema.addProperty("minimum", min);
        schema.addProperty("maximum", max);
        schema.addProperty("multipleOf", step);
        return schema;
    }

    private static JsonPrimitive primitive(JsonElement value) {
        if (value instanceof JsonPrimitive primitive) {
            return primitive;
        }
        throw new IllegalArgumentException("Expected a primitive JSON value");
    }

    private static BigDecimal number(JsonElement value) {
        JsonPrimitive primitive = primitive(value);
        if (!primitive.isNumber()) {
            throw new IllegalArgumentException("Expected a number");
        }
        try {
            return primitive.getAsBigDecimal();
        } catch (NumberFormatException failure) {
            throw new IllegalArgumentException("Expected a finite decimal number", failure);
        }
    }

    private static int wholeNumber(JsonElement value) {
        return number(value).intValueExact();
    }

    private static boolean multiple(BigDecimal value, BigDecimal step) {
        // Every supported increment terminates. Reject extreme precision before division.
        return value.stripTrailingZeros().scale() <= step.scale() && value.remainder(step).signum() == 0;
    }

    private static String enumName(Enum<?> value) {
        return value.name().toLowerCase(Locale.ROOT);
    }

    record Value<T>(Function<OptionInstance<T>, JsonObject> schema, Function<T, JsonPrimitive> encode,
                    Function<JsonElement, T> decode) {
    }
}
