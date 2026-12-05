package dev.kuruma.features.client.intro;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * The start-up intro's timeline (ADR-0475), read from {@code intro.json}: frames at a fixed rate, the last one held
 * until the intro's length (the video's) has passed. No game classes, so tests read it as it is.
 */
public record IntroClock(int fps, int frames, int width, int height, long length) {

    public IntroClock {
        if (fps <= 0 || frames <= 0 || width <= 0 || height <= 0 || length <= 0) {
            throw new IllegalArgumentException("Bad intro timeline: " + fps + " fps, " + frames + " frames, "
                + width + "x" + height + ", " + length + " ms");
        }
    }

    public static IntroClock parse(String json) {
        JsonObject object = JsonParser.parseString(json).getAsJsonObject();
        return new IntroClock(object.get("fps").getAsInt(), object.get("frames").getAsInt(),
            object.get("width").getAsInt(), object.get("height").getAsInt(), object.get("length").getAsLong());
    }

    /** The frame shown {@code millis} after the intro started; the last frame once the frames have run out. */
    public int frameAt(long millis) {
        if (millis <= 0) {
            return 0;
        }
        return (int) Math.min(frames - 1L, millis * fps / 1000L);
    }

    /** Whether the intro has played to its end {@code millis} after it started. */
    public boolean finished(long millis) {
        return millis >= length;
    }
}
