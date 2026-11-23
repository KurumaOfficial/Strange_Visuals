package dev.kuruma.features.client.mcp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import org.junit.jupiter.api.Test;

final class VideoOptionTest {

    @Test
    void validatedNumbersCannotCoerceStringsOrRoundToAnotherValue() {
        VideoOption<Integer> fps = VideoOption.framerate(null);
        assertEquals(120, fps.decode(null, new JsonPrimitive(120)));
        assertEquals(260, fps.decode(null, new JsonPrimitive(260)));
        assertThrows(IllegalArgumentException.class, () -> fps.decode(null, new JsonPrimitive(125)));
        assertThrows(IllegalArgumentException.class, () -> fps.decode(null, new JsonPrimitive("120")));
        assertThrows(IllegalArgumentException.class, () -> fps.decode(null, new JsonPrimitive(280)));

        VideoOption<Double> distance = VideoOption.entityDistance(null);
        assertEquals(0.75, distance.decode(null, new JsonPrimitive(0.75)));
        assertThrows(IllegalArgumentException.class, () -> distance.decode(null, new JsonPrimitive(0.76)));
        assertThrows(IllegalArgumentException.class,
            () -> distance.decode(null, JsonParser.parseString("1e-2147483647")));
    }

    @Test
    void togglesAndChoicesRequireTheirDeclaredJsonTypes() {
        VideoOption<Boolean> toggle = VideoOption.toggle("test", "test", null);
        assertEquals(true, toggle.decode(null, new JsonPrimitive(true)));
        assertThrows(IllegalArgumentException.class, () -> toggle.decode(null, new JsonPrimitive("false")));

        VideoOption<Choice> choice = VideoOption.choice("test", "test", null, Choice.values());
        assertEquals(Choice.FAST, choice.decode(null, new JsonPrimitive("fast")));
        assertThrows(IllegalArgumentException.class, () -> choice.decode(null, new JsonPrimitive("fabulous")));
        assertThrows(IllegalArgumentException.class, () -> choice.decode(null, new JsonPrimitive(1)));
    }

    private enum Choice {
        FAST, FANCY
    }
}
