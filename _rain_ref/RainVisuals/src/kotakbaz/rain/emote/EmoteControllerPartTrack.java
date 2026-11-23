package kotakbaz.rain.emote;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class EmoteControllerPartTrack {
    private final Map<String, List<EmoteControllerKeyframe>> channels = new HashMap();

    public EmoteControllerPartTrack() {}

    public void sort() {
        this.channels
                .values()
                .forEach(var0 -> var0.sort(Comparator.comparingInt(EmoteControllerKeyframe::tick)));
    }

    public Float value(String var1, int var2) {
        List<EmoteControllerKeyframe> var3 = (List) this.channels.get(var1);
        if (var3 != null && !var3.isEmpty()) {
            EmoteControllerKeyframe var4 = null;
            EmoteControllerKeyframe var5 = null;

            for (EmoteControllerKeyframe var7 : var3) {
                if (var7.tick() <= var2) {
                    var4 = var7;
                }

                if (var7.tick() >= var2) {
                    var5 = var7;
                    break;
                }
            }

            if (var4 == null) {
                return null;
            } else if (var5 != null && var5.tick() != var4.tick()) {
                float var8 = (float) (var2 - var4.tick()) / (var5.tick() - var4.tick());
                return var4.value() + (var5.value() - var4.value()) * var8;
            } else {
                return var4.value();
            }
        } else {
            return null;
        }
    }

    public void add(int var1, JsonObject var2) {
        for (Entry var4 : var2.entrySet()) {
            if (((JsonElement) var4.getValue()).isJsonPrimitive()
                    && ((JsonElement) var4.getValue()).getAsJsonPrimitive().isNumber()) {
                ((List)
                                this.channels.computeIfAbsent(
                                        (String) var4.getKey(), var0 -> new ArrayList()))
                        .add(
                                new EmoteControllerKeyframe(
                                        var1, ((JsonElement) var4.getValue()).getAsFloat()));
            }
        }
    }

    public float valueOr(String var1, int var2, float var3) {
        Float var4 = this.value(var1, var2);
        return var4 == null ? var3 : var4;
    }
}
