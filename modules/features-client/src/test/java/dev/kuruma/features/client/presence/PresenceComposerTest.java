package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.junit.jupiter.api.Test;

class PresenceComposerTest {

    private static UnaryOperator<String> lang(String file) throws IOException {
        String path = "/assets/kuruma/lang/kuruma_features_client/" + file;
        try (Reader reader = new InputStreamReader(PresenceComposerTest.class.getResourceAsStream(path), StandardCharsets.UTF_8)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            return key -> {
                if (!json.has(key)) {
                    throw new AssertionError("missing lang key " + key + " in " + file);
                }
                return json.get(key).getAsString();
            };
        }
    }

    @Test
    void everyStateSeasonAndFrameReadsInBothLanguagesAndFitsTheLimits() throws IOException {
        for (String file : new String[] {"en_us.json", "ru_ru.json"}) {
            UnaryOperator<String> texts = lang(file);
            for (PresenceState state : PresenceState.values()) {
                for (Season season : Season.values()) {
                    for (int frame = 0; frame < PresenceArt.FRAMES; frame++) {
                        Presence presence = PresenceComposer.compose(state, "play.example.org", true, season, frame, 100, texts);
                        String where = file + " " + state + " " + season + " " + frame;
                        for (String text : new String[] {presence.details(), presence.state(), presence.largeText()}) {
                            int length = text.codePointCount(0, text.length());
                            assertTrue(length >= 2 && length <= 128, where + ": " + text);
                        }
                        assertEquals(PresenceArt.largeImage(season, frame), presence.largeImage());
                        assertEquals(state.imageKey(), presence.smallImage());
                    }
                }
            }
        }
    }

    @Test
    void theServerAddressIsShownOnlyWhenAllowed() {
        UnaryOperator<String> texts = key -> Map.of(
            "discordrpc.details.server", "on a server",
            "discordrpc.details.server.address", "on %s",
            "discordrpc.details.menu", "menu",
            "discordrpc.details.single", "single",
            "discordrpc.frame.winter.1", "frame",
            "discordrpc.large.winter", "large").get(key);
        assertEquals("on a server",
            PresenceComposer.compose(PresenceState.SERVER, "play.example.org", false, Season.WINTER, 0, 0, texts).details());
        assertEquals("on play.example.org",
            PresenceComposer.compose(PresenceState.SERVER, " play.example.org ", true, Season.WINTER, 0, 0, texts).details());
        assertEquals("on a server",
            PresenceComposer.compose(PresenceState.SERVER, null, true, Season.WINTER, 0, 0, texts).details());
        assertEquals("on a server",
            PresenceComposer.compose(PresenceState.SERVER, "  ", true, Season.WINTER, 0, 0, texts).details());
        assertEquals("menu", PresenceComposer.compose(PresenceState.MENU, "x.org", true, Season.WINTER, 0, 0, texts).details());
        assertEquals("single",
            PresenceComposer.compose(PresenceState.SINGLEPLAYER, "x.org", true, Season.WINTER, 0, 0, texts).details());
    }

    @Test
    void anAddressWithPercentSignsDoesNotBreakTheText() {
        UnaryOperator<String> texts = key -> key.equals("discordrpc.details.server.address") ? "on %s" : key + "-x";
        assertEquals("on 100%d.example",
            PresenceComposer.compose(PresenceState.SERVER, "100%d.example", true, Season.SUMMER, 0, 0, texts).details());
    }
}
