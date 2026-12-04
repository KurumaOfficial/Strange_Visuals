package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class PresencePacketTest {

    private static JsonObject parse(String json) {
        return JsonParser.parseString(json).getAsJsonObject();
    }

    @Test
    void handshakeCarriesTheProtocolVersionAndTheApplicationId() {
        JsonObject handshake = parse(PresencePacket.handshake("123456789012345678"));
        assertEquals(1, handshake.get("v").getAsInt());
        assertEquals("123456789012345678", handshake.get("client_id").getAsString());
    }

    @Test
    void activityCommandHasEveryFieldTheApplicationShows() {
        Presence presence = new Presence("On a server", "Snow is falling", "winter_2", "The game: winter",
            "state_server", "On a server", 1_796_000_000L);
        JsonObject command = parse(PresencePacket.setActivity(4242, presence, "7"));
        assertEquals("SET_ACTIVITY", command.get("cmd").getAsString());
        assertEquals("7", command.get("nonce").getAsString());
        JsonObject args = command.getAsJsonObject("args");
        assertEquals(4242, args.get("pid").getAsLong());
        JsonObject activity = args.getAsJsonObject("activity");
        assertEquals(0, activity.get("type").getAsInt());
        assertEquals("On a server", activity.get("details").getAsString());
        assertEquals("Snow is falling", activity.get("state").getAsString());
        assertEquals(1_796_000_000L, activity.getAsJsonObject("timestamps").get("start").getAsLong());
        JsonObject assets = activity.getAsJsonObject("assets");
        assertEquals("winter_2", assets.get("large_image").getAsString());
        assertEquals("The game: winter", assets.get("large_text").getAsString());
        assertEquals("state_server", assets.get("small_image").getAsString());
        assertEquals("On a server", assets.get("small_text").getAsString());
    }

    @Test
    void emptyPartsAndTooShortTextsAreLeftOut() {
        Presence presence = new Presence("", "x", "", "", "", "", 0);
        JsonObject activity = parse(PresencePacket.setActivity(1, presence, "1"))
            .getAsJsonObject("args").getAsJsonObject("activity");
        assertFalse(activity.has("details"));
        assertFalse(activity.has("state"));
        assertFalse(activity.has("timestamps"));
        assertFalse(activity.has("assets"));
    }

    @Test
    void longTextIsCutToTheLimitWithoutSplittingACharacter() {
        String text = "я".repeat(130) + "😀".repeat(5);
        String clipped = PresencePacket.clip("  " + text + "  ");
        assertEquals(PresencePacket.MAX_TEXT, clipped.codePointCount(0, clipped.length()));
        assertTrue(clipped.startsWith("яяя"));
        String emoji = PresencePacket.clip("a".repeat(127) + "😀😀");
        assertEquals(128, emoji.codePointCount(0, emoji.length()));
        assertTrue(emoji.endsWith("😀"));
    }

    @Test
    void textWithQuotesAndBackslashesIsEscaped() {
        Presence presence = new Presence("say \"hi\" \\ there", "line", "winter_1", "x\ny", "state_menu", "ok", 0);
        JsonObject activity = parse(PresencePacket.setActivity(1, presence, "1"))
            .getAsJsonObject("args").getAsJsonObject("activity");
        assertEquals("say \"hi\" \\ there", activity.get("details").getAsString());
        assertEquals("x\ny", activity.getAsJsonObject("assets").get("large_text").getAsString());
    }

    @Test
    void clearCommandHasNoActivity() {
        JsonObject command = parse(PresencePacket.clearActivity(9, "3"));
        assertEquals("SET_ACTIVITY", command.get("cmd").getAsString());
        assertFalse(command.getAsJsonObject("args").has("activity"));
        assertEquals(9, command.getAsJsonObject("args").get("pid").getAsLong());
    }

    @Test
    void aFrameIsLittleEndianOpcodeLengthAndUtf8Json() {
        byte[] bytes = new IpcFrame(IpcFrame.FRAME, "{\"a\":\"я\"}").encode();
        ByteBuffer buffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
        assertEquals(1, buffer.getInt());
        int length = buffer.getInt();
        assertEquals(bytes.length - 8, length);
        assertEquals("{\"a\":\"я\"}", new String(bytes, 8, length, StandardCharsets.UTF_8));
        assertEquals(0x01, bytes[0]);
        assertEquals(0x00, bytes[1]);
    }
}
