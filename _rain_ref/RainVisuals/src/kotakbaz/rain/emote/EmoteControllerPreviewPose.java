package kotakbaz.rain.emote;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class EmoteControllerPreviewPose {
    private final boolean degrees;
    private final int frame;
    private static final List<String> PARTS;
    private final String displayName;
    private final Map<String, EmoteControllerPartTrack> tracks;

    public int frame() {
        return this.frame;
    }

    private static JsonObject object(JsonObject var0, String var1) throws IOException {
        if (var0.has(var1) && var0.get(var1).isJsonObject()) {
            return var0.getAsJsonObject(var1);
        } else {
            throw new IOException(var1 + "");
        }
    }

    private static int selectExpressiveFrame(
            Map<String, EmoteControllerPartTrack> var0, boolean var1, int var2, int var3) {
        int var4 = var2;
        float var5 = Float.NEGATIVE_INFINITY;

        for (int var6 = var2; var6 <= var3; var6++) {
            float var7 = score(var0, var1, var6);
            if (var7 > var5) {
                var5 = var7;
                var4 = var6;
            }
        }

        return var4;
    }

    private EmoteControllerPreviewPose(
            Map<String, EmoteControllerPartTrack> var1, boolean var2, int var3, String var4) {
        this.tracks = var1;
        this.degrees = var2;
        this.frame = var3;
        this.displayName = var4;
    }

    public String displayName() {
        return this.displayName;
    }

    private static JsonArray array(JsonObject var0, String var1) throws IOException {
        if (var0.has(var1) && var0.get(var1).isJsonArray()) {
            return var0.getAsJsonArray(var1);
        } else {
            throw new IOException(var1 + "");
        }
    }

    private static String displayName(JsonObject var0, Path var1) {
        if (var0.has("name") && var0.get("name").isJsonPrimitive()) {
            String var2 = var0.get("name").getAsString().replaceAll("\\u00A7.", "").trim();
            int var3 = var2.indexOf(40);
            if (var3 > 0) {
                var2 = var2.substring(0, var3).trim();
            }

            if (!var2.isBlank()) {
                return (String)
                        EmoteController.RUSSIAN_TITLES.getOrDefault(
                                var2.toLowerCase(Locale.ROOT), var2);
            }
        }

        Path var5 = var1.getParent();
        if (var5 != null && var5.getFileName() != null) {
            String var6 = var5.getFileName().toString();
            int var4 = var6.indexOf(" - ");
            if (var4 >= 0) {
                var6 = var6.substring(var4 + 3);
            }

            var6 = var6.trim();
            if (!var6.isBlank()) {
                return var6;
            }
        }

        String var8 = var1.getFileName().toString();
        int var9 = var8.lastIndexOf(46);
        if (var9 > 0) {
            var8 = var8.substring(0, var9);
        }

        return var8.replaceFirst("(?i)^spe[_ -]*", "").replace('_', ' ').trim();
    }

    private static int preferredFrame(Path var0, int var1, int var2) {
        Path var3 = var0.getFileName();
        if (var3 == null) {
            return -1;
        }

        Integer var4 =
                (Integer)
                        EmoteController.PREVIEW_FRAME_OVERRIDES.get(
                                var3.toString().toLowerCase(Locale.ROOT));
        return var4 == null ? -1 : Math.max(var1, Math.min(var2, var4));
    }

    private static float normalizedAngle(float var0, boolean var1) {
        float var2 = angle(var0, var1) % (float) (Math.PI * 2);
        if (var2 > Math.PI) {
            var2 -= (float) (Math.PI * 2);
        } else if (var2 < -Math.PI) {
            var2 += (float) (Math.PI * 2);
        }

        return var2;
    }

    private static float angle(float var0, boolean var1) {
        return var1 ? (float) Math.toRadians(var0) : var0;
    }

    public void applyTo(PlayerEntityModel var1) {
        this.applyPart(var1.head, (EmoteControllerPartTrack) this.tracks.get("head"));
        this.applyPart(var1.body, (EmoteControllerPartTrack) this.tracks.get("torso"));
        this.applyPart(var1.rightArm, (EmoteControllerPartTrack) this.tracks.get("rightArm"));
        this.applyPart(var1.leftArm, (EmoteControllerPartTrack) this.tracks.get("leftArm"));
        this.applyPart(var1.rightLeg, (EmoteControllerPartTrack) this.tracks.get("rightLeg"));
        this.applyPart(var1.leftLeg, (EmoteControllerPartTrack) this.tracks.get("leftLeg"));
        this.applyPart(var1.body, (EmoteControllerPartTrack) this.tracks.get("body"));
    }

    public static EmoteControllerPreviewPose read(Path var0) throws IOException {
        JsonElement var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8));
        if (!var1.isJsonObject()) {
            throw new IOException("JSON root is not an object");
        }

        JsonObject var2 = var1.getAsJsonObject();
        JsonObject var3 = object(var2, "emote");
        JsonArray var4 = array(var3, "moves");
        if (var4.isEmpty()) {
            throw new IOException("Animation has no moves");
        }

        boolean var5 = var3.has("degrees") && var3.get("degrees").getAsBoolean();
        LinkedHashMap<String, EmoteControllerPartTrack> var6 = new LinkedHashMap();

        for (String var8 : PARTS) {
            var6.put(var8, new EmoteControllerPartTrack());
        }

        int var15 = Integer.MAX_VALUE;
        int var16 = Integer.MIN_VALUE;

        for (JsonElement var10 : var4) {
            if (var10.isJsonObject()) {
                JsonObject var11 = var10.getAsJsonObject();
                if (var11.has("tick")) {
                    int var12 = var11.get("tick").getAsInt();
                    var15 = Math.min(var15, var12);
                    var16 = Math.max(var16, var12);

                    for (String var14 : PARTS) {
                        if (var11.has(var14) && var11.get(var14).isJsonObject()) {
                            ((EmoteControllerPartTrack) var6.get(var14))
                                    .add(var12, var11.getAsJsonObject(var14));
                        }
                    }
                }
            }
        }

        if (var15 != Integer.MAX_VALUE && var16 >= var15) {
            var6.values().forEach(EmoteControllerPartTrack::sort);
            int var17 = preferredFrame(var0, var15, var16);
            if (var17 < 0) {
                var17 = selectExpressiveFrame(var6, var5, var15, var16);
            }

            return new EmoteControllerPreviewPose(var6, var5, var17, displayName(var2, var0));
        } else {
            throw new IOException("Animation has no usable keyframes");
        }
    }

    private void applyPart(ModelPart var1, EmoteControllerPartTrack var2) {
        if (var1 != null && var2 != null) {
            Float var3 = var2.value("x", this.frame);
            Float var4 = var2.value("y", this.frame);
            Float var5 = var2.value("z", this.frame);
            if (var3 != null) {
                var1.originX = var3;
            }

            if (var4 != null) {
                var1.originY = var4;
            }

            if (var5 != null) {
                var1.originZ = var5;
            }

            Float var6 = var2.value("pitch", this.frame);
            Float var7 = var2.value("yaw", this.frame);
            Float var8 = var2.value("roll", this.frame);
            Float var9 = var2.value("bend", this.frame);
            if (var6 != null) {
                var1.pitch = angle(var6, this.degrees);
            }

            if (var7 != null) {
                var1.yaw = angle(var7, this.degrees);
            }

            if (var8 != null) {
                var1.roll = angle(var8, this.degrees);
            }

            if (var9 != null) {
                var1.pitch = var1.pitch + angle(var9, this.degrees) * 0.45F;
            }
        }
    }

    private static float score(Map<String, EmoteControllerPartTrack> var0, boolean var1, int var2) {
        float var3 = 0.0F;

        for (Entry var5 : var0.entrySet()) {
            String var6 = (String) var5.getKey();
            EmoteControllerPartTrack var7 = (EmoteControllerPartTrack) var5.getValue();

            float var8 =
                    switch (var6) {
                        case "rightArm", "leftArm", "rightLeg", "leftLeg" -> 1.0F;
                        case "torso", "body" -> 0.72F;
                        default -> 0.3F;
                    };
            var3 +=
                    var8
                            * (Math.abs(normalizedAngle(var7.valueOr("pitch", var2, 0.0F), var1))
                                    + Math.abs(
                                                    normalizedAngle(
                                                            var7.valueOr("yaw", var2, 0.0F), var1))
                                            * 0.8F
                                    + Math.abs(
                                                    normalizedAngle(
                                                            var7.valueOr("roll", var2, 0.0F), var1))
                                            * 0.8F
                                    + Math.abs(
                                                    normalizedAngle(
                                                            var7.valueOr("bend", var2, 0.0F), var1))
                                            * 0.55F);
            EmoteControllerPartPosition var12 = EmoteControllerPartPosition.forPart(var6);
            var3 -=
                    var8
                            * 0.3F
                            * (Math.abs(var7.valueOr("x", var2, var12.x()) - var12.x())
                                    + Math.abs(var7.valueOr("y", var2, var12.y()) - var12.y())
                                    + Math.abs(var7.valueOr("z", var2, var12.z()) - var12.z()));
        }

        return var3;
    }

    static {
        PARTS = List.of("head", "torso", "rightArm", "leftArm", "rightLeg", "leftLeg", "body");
    }
}
