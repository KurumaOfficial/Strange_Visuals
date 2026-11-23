package kotakbaz.rain.waypoint;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.client.Initializable;
import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.modules.render.WayPointModule;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.awt.Color;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public final class WaypointManager implements Initializable {
    @NotNull private static final String ROOT_KEY = "waypoints";
    private static float previousSpeed;
    private static final float WAYPOINT_TILE_INSET = 8.0F;
    @NotNull private static final Quaternionf bobXRotation;
    private static final float WAYPOINT_PANEL_CORNER_RADIUS = 14.0F;
    @NotNull private static final Quaternionf cameraRotation;
    private static final float WAYPOINT_RIGHT_PADDING = 18.0F;
    private static final float WAYPOINT_ICON_OFFSET_Y = 0.43F;
    private static int legacyBindKey;
    @NotNull private static final String DEFAULT_QUICK_PREFIX = "Метка";
    @NotNull private static final Quaternionf bobZRotation;
    private static final float WAYPOINT_TEXT_SIZE = 14.0F;
    private static final float WAYPOINT_DETAILS_CONTENT_GAP = 4.0F;
    private static final float WAYPOINT_DETAILS_ICON_OFFSET_Y = 0.5F;
    private static final float WAYPOINT_ICON_SIZE = 16.0F;
    private static float horizontalSpeed;
    @NotNull public static final WaypointManager INSTANCE;
    @NotNull private static final Path filePath;
    private static final float WAYPOINT_POINTER_HEIGHT = 6.5F;
    @NotNull private static final WaypointManagerScreenPoint projectedPoint;
    private static final float WAYPOINT_TEXT_UP_OFFSET = 8.0F;
    private static final float WAYPOINT_DETAILS_ICON_SIZE = 9.0F;
    @NotNull private static final Color waypointDetailsColor;
    private static final float WAYPOINT_CONTENT_GAP = 8.0F;
    private static final float WAYPOINT_POINTER_WIDTH = 16.0F;
    private static final float WAYPOINT_ICON_OFFSET_X = -1.3F;
    @NotNull private static final String BIND_KEY = "bind";
    private static final float WAYPOINT_TILE_SIZE = 35.0F;
    @NotNull private static final LinkedHashMap<String, WaypointManagerWayPoint> wayPointsByName;
    private static final Gson gson;
    @NotNull private static final Color waypointIconColor;
    private static final float WAYPOINT_TILE_CORNER_RADIUS = 10.0F;
    @NotNull private static final Vector3f projectionResult;
    private static final float WAYPOINT_DETAILS_TOP_GAP = 3.5F;
    @NotNull private static final Vector3f bobTranslation;
    private static final float WAYPOINT_DETAILS_TEXT_OFFSET_Y = -1.0F;
    private static final float WAYPOINT_DETAILS_TEXT_SIZE = 12.0F;
    private static final float WAYPOINT_HEIGHT = 51.0F;

    private final double distanceTo(
            double var1, double var3, double var5, WaypointManagerWayPoint var7) {
        double var8 = var1 - var7.getX();
        double var10 = var3 - var7.getY();
        double var12 = var5 - var7.getZ();
        return Math.sqrt(var8 * var8 + var10 * var10 + var12 * var12);
    }

    @NotNull
    public final WaypointManagerRemoveResult remove(@Nullable String var1) {
        String var10000 = this.sanitizeName(var1);
        if (var10000 == null) {
            return WaypointManagerRemoveResult.INVALID_NAME;
        } else {
            String var2 = var10000;
            String var3 = this.normalize(var2);
            WaypointManagerWayPoint var5 = (WaypointManagerWayPoint) wayPointsByName.remove(var3);
            if (var5 == null) {
                return WaypointManagerRemoveResult.NOT_FOUND;
            } else {
                WaypointManagerWayPoint var4 = var5;
                if (!this.save()) {
                    ((Map) wayPointsByName).put(var3, var4);
                    return WaypointManagerRemoveResult.SAVE_FAILED;
                } else {
                    return WaypointManagerRemoveResult.REMOVED;
                }
            }
        }
    }

    @Nullable
    public final WaypointManagerWayPoint createQuickWaypoint() {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return null;
        }

        ClientPlayerEntity var1 = var10000;
        String var2 = this.nextQuickWaypointName();
        BlockPos var10003 = var1.getBlockPos();
        Intrinsics.checkNotNullExpressionValue(var10003, "blockPosition(...)");
        return this.add(var2, false, var10003) != WaypointManagerAddResult.ADDED
                ? null
                : (WaypointManagerWayPoint) wayPointsByName.get(this.normalize(var2));
    }

    private final String nextQuickWaypointName() {
        int var1 = 1;

        while (true) {
            String var2 = var1 + "";
            if (!this.hasWaypoint(var2)) {
                return var2;
            }

            var1++;
        }
    }

    private final WaypointManagerWayPoint deserialize(String var1) {
        CharSequence var10000 = (CharSequence) var1;
        String[] var3 = new String[] {","};
        List var2 = KotlinDefaults.split$default(var10000, var3, false, 0, 6, null);
        if (var2.size() != 5) {
            return null;
        }

        String var9 = this.sanitizeName((String) var2.get(0));
        if (var9 == null) {
            return null;
        }

        String var8 = var9;
        boolean var4 = Boolean.parseBoolean((String) var2.get(1));
        Integer var10 = StringsKt.toIntOrNull((String) var2.get(2));
        if (var10 != null) {
            int var5 = var10;
            Integer var11 = StringsKt.toIntOrNull((String) var2.get(3));
            if (var11 != null) {
                int var6 = var11;
                Integer var12 = StringsKt.toIntOrNull((String) var2.get(4));
                if (var12 != null) {
                    int var7 = var12;
                    return new WaypointManagerWayPoint(var8, var4, var5, var6, var7);
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private final void loadWayPoints(JsonArray var1) {
        Iterable var2 = (Iterable) var1;
        boolean var3 = false;

        for (Object var5 : var2) {
            JsonElement var6 = (JsonElement) var5;
            boolean var7 = false;
            WaypointManagerWayPoint var11;
            if (var6.isJsonPrimitive()) {
                WaypointManager var10000 = INSTANCE;
                String var10001 = var6.getAsString();
                Intrinsics.checkNotNullExpressionValue(var10001, "getAsString(...)");
                var11 = var10000.deserialize(var10001);
            } else if (var6.isJsonObject()) {
                WaypointManager var12 = INSTANCE;
                JsonObject var13 = var6.getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(var13, "getAsJsonObject(...)");
                var11 = var12.deserialize(var13);
            } else {
                var11 = null;
            }

            WaypointManagerWayPoint var8 = var11;
            if (var8 != null) {
                WaypointManagerWayPoint var9 = var8;
                boolean var10 = false;
                wayPointsByName.putIfAbsent(INSTANCE.normalize(var9.getName()), var9);
            }
        }
    }

    private final boolean save() {
        java.lang.Object var11;

        this.ensureDirectory();
        JsonObject var1 = new JsonObject();
        JsonArray var2 = new JsonArray();
        Iterable var3 = (Iterable) this.getWayPoints();
        boolean var4 = false;

        for (Object var6 : var3) {
            WaypointManagerWayPoint var7 = (WaypointManagerWayPoint) var6;
            boolean var8 = false;
            var2.add(var7.getName() + var7.getEvent() + var7.getX() + var7.getY() + var7.getZ());
        }

        var1.add("waypoints", (JsonElement) var2);
        WaypointManager var10 = this;

        try {
            WaypointManager var12 = var10;
            boolean var13 = false;
            Path var10000 = filePath;
            CharSequence var10001 = (CharSequence) gson.toJson((JsonElement) var1);
            OpenOption[] var14 =
                    new OpenOption[] {
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE
                    };
            var11 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            Files.writeString(var10000, var10001, var14));
        } catch (Throwable var9) {
            var11 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var9));
        }

        return InlineResult.isSuccess_impl /* $VF was: isSuccess-impl */(var11);
    }

    private final void drawWayPoint(
            WaypointManagerWayPoint var1, String var2, float var3, float var4, float var5) {
        String var6 = var1.getName();
        String var7 = "s";
        String var8 = var2 + "";
        float var9 = ((Number) WayPointModule.INSTANCE.getWaypointScale().getValue()).floatValue();
        float var10 = HudStyle.INSTANCE.scaled(51.0F * var9);
        float var11 = HudStyle.INSTANCE.scaled(35.0F * var9);
        float var12 = HudStyle.INSTANCE.scaled(8.0F * var9);
        float var13 = HudStyle.INSTANCE.scaled(14.0F * var9);
        float var14 = HudStyle.INSTANCE.scaled(10.0F * var9);
        float var15 = HudStyle.INSTANCE.scaled(16.0F * var9);
        float var16 = HudStyle.INSTANCE.scaled(-1.3F * var9);
        float var17 = HudStyle.INSTANCE.scaled(0.43F * var9);
        float var18 = HudStyle.INSTANCE.scaled(14.0F * var9);
        float var19 = HudStyle.INSTANCE.scaled(8.0F * var9);
        float var20 = HudStyle.INSTANCE.scaled(18.0F * var9);
        float var21 = HudStyle.INSTANCE.scaled(8.0F * var9);
        float var22 = HudStyle.INSTANCE.scaled(9.0F * var9);
        float var23 = HudStyle.INSTANCE.scaled(0.5F * var9);
        float var24 = HudStyle.INSTANCE.scaled(12.0F * var9);
        float var25 = HudStyle.INSTANCE.scaled(-1.0F * var9);
        float var26 = HudStyle.INSTANCE.scaled(3.5F * var9);
        float var27 = HudStyle.INSTANCE.scaled(4.0F * var9);
        float var28 = HudStyle.INSTANCE.scaled(16.0F * var9);
        float var29 = HudStyle.INSTANCE.scaled(6.5F * var9);
        float var30 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), var6, var18, 0.0F, 4, null);
        float var31 =
                MsdfFont.getWidth$default(
                                FontRegistry.INSTANCE.getICON2(), var7, var22, 0.0F, 4, null)
                        + var27
                        + MsdfFont.getWidth$default(
                                FontRegistry.INSTANCE.getGS_MEDIUM(), var8, var24, 0.0F, 4, null);
        float var32 = var12 + var11 + var19 + Math.max(var30, var31) + var20;
        float var33 = var3 - var32 * 0.5F;
        float var34 = var4 - var10 * 0.5F;
        float var35 = var33 + var12;
        float var36 = var34 + var12;
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_WAYPOINT)
                .drawPointer(
                        var33,
                        var34,
                        var32,
                        var10,
                        var28,
                        var29,
                        var13,
                        this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), var5),
                        HudStyle.INSTANCE.getBLUR_MIX());
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_WAYPOINT)
                .color(this.withAlpha(HudStyle.INSTANCE.getHEADER_COLOR(), var5))
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(var14)
                .draw(var35, var36, var11, var11);
        String var37 = this.iconFor(var1);
        float var38 =
                var35
                        + (var11
                                        - MsdfFont.getWidth$default(
                                                FontRegistry.INSTANCE.getICON2(),
                                                var37,
                                                var15,
                                                0.0F,
                                                4,
                                                null))
                                * 0.5F
                        + var16;
        float var39 =
                var36 + (var11 - FontRegistry.INSTANCE.getICON2().getHeight(var15)) * 0.5F + var17;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON2().priority(ClientRenderPipeline.HUD_WAYPOINT),
                var37,
                var38,
                var39,
                var15,
                this.withAlpha(waypointIconColor, var5),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        float var40 = var35 + var11 + var19;
        float var41 =
                var34
                        + (var10 - FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(var18)) * 0.5F
                        - var21;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_WAYPOINT),
                var6,
                var40,
                var41,
                var18,
                this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), var5),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        float var42 = var41 + FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(var18) + var26;
        float var43 =
                var42
                        + (FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(var24)
                                        - FontRegistry.INSTANCE.getICON2().getHeight(var22))
                                * 0.5F
                        + var23;
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getICON2().priority(ClientRenderPipeline.HUD_WAYPOINT),
                var7,
                var40,
                var43,
                var22,
                this.withAlpha(waypointDetailsColor, var5),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_WAYPOINT),
                var8,
                var40
                        + MsdfFont.getWidth$default(
                                FontRegistry.INSTANCE.getICON2(), var7, var22, 0.0F, 4, null)
                        + var27,
                var42 + var25,
                var24,
                this.withAlpha(waypointDetailsColor, var5),
                0.0F,
                0.0F,
                0.0F,
                0,
                0.0F,
                992,
                null);
    }

    public final boolean hasWaypoint(@Nullable String var1) {
        String var10000 = this.sanitizeName(var1);
        if (var10000 == null) {
            return false;
        }

        String var2 = var10000;
        return wayPointsByName.containsKey(this.normalize(var2));
    }

    private final String normalize(String var1) {
        String var2 = var1;
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var3 = var2.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var3, "toLowerCase(...)");
        return var3;
    }

    private final String formatDistance(double var1, WaypointManagerWayPoint var3) {
        double var4 = MathKt.roundToInt(var1 * 10.0) / 10.0;
        int var6 = MathKt.roundToInt(var4);
        if (var3.getCachedDistanceValue() != var6) {
            var3.setCachedDistanceValue(var6);
            var3.setCachedDistanceText(String.valueOf(var6));
        }

        return var3.getCachedDistanceText();
    }

    @NotNull
    public final WaypointManagerAddResult add(
            @NotNull String var1, boolean var2, @NotNull BlockPos var3) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var3, "pos");
        String var10000 = this.sanitizeName(var1);
        if (var10000 == null) {
            return WaypointManagerAddResult.INVALID_NAME;
        } else {
            String var4 = var10000;
            String var5 = this.normalize(var4);
            if (wayPointsByName.containsKey(var5)) {
                return WaypointManagerAddResult.ALREADY_EXISTS;
            } else {
                WaypointManagerWayPoint var6 =
                        new WaypointManagerWayPoint(
                                var4, var2, var3.getX(), var3.getY(), var3.getZ());
                ((Map) wayPointsByName).put(var5, var6);
                if (!this.save()) {
                    wayPointsByName.remove(var5);
                    return WaypointManagerAddResult.SAVE_FAILED;
                } else {
                    return WaypointManagerAddResult.ADDED;
                }
            }
        }
    }

    @NotNull
    public final WaypointManagerRenameResult rename(@Nullable String var1, @Nullable String var2) {
        String var10000 = this.sanitizeName(var1);
        if (var10000 == null) {
            return WaypointManagerRenameResult.INVALID_NAME;
        }

        String var3 = var10000;
        var10000 = this.sanitizeName(var2);
        if (var10000 == null) {
            return WaypointManagerRenameResult.INVALID_NAME;
        }

        String var4 = var10000;
        String var5 = this.normalize(var3);
        String var6 = this.normalize(var4);
        WaypointManagerWayPoint var33 = (WaypointManagerWayPoint) wayPointsByName.get(var5);
        if (var33 == null) {
            return WaypointManagerRenameResult.NOT_FOUND;
        }

        WaypointManagerWayPoint var7 = var33;
        if (Intrinsics.areEqual(var5, var6)) {
            if (Intrinsics.areEqual(var7.getName(), var4)) {
                return WaypointManagerRenameResult.UNCHANGED;
            } else {
                WaypointManagerWayPoint var23 =
                        WaypointManagerWayPoint.copy$default(var7, var4, false, 0, 0, 0, 30, null);
                ((Map) wayPointsByName).put(var5, var23);
                if (!this.save()) {
                    ((Map) wayPointsByName).put(var5, var7);
                    return WaypointManagerRenameResult.SAVE_FAILED;
                } else {
                    return WaypointManagerRenameResult.RENAMED;
                }
            }
        } else {
            if (wayPointsByName.containsKey(var6)) {
                return WaypointManagerRenameResult.ALREADY_EXISTS;
            }

            LinkedHashMap var8 = new LinkedHashMap((Map) wayPointsByName);
            WaypointManagerWayPoint var9 =
                    WaypointManagerWayPoint.copy$default(var7, var4, false, 0, 0, 0, 30, null);
            Set var34 = var8.entrySet();
            Intrinsics.checkNotNullExpressionValue(var34, "<get-entries>(...)");
            Iterable var11 = (Iterable) var34;
            boolean var12 = false;
            Iterable var13 = var11;
            Collection var14 =
                    (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
            boolean var15 = false;

            for (Object var17 : var13) {
                Entry var18 = (Entry) var17;
                Collection var22 = var14;
                boolean var19 = false;
                Intrinsics.checkNotNull(var18);
                String var20 = (String) var18.getKey();
                WaypointManagerWayPoint var21 = (WaypointManagerWayPoint) var18.getValue();
                var22.add(
                        Intrinsics.areEqual(var20, var5)
                                ? TuplesKt.to(var6, var9)
                                : TuplesKt.to(var20, var21));
            }

            List var10 = (List) var14;
            wayPointsByName.clear();
            var11 = (Iterable) var10;
            var12 = false;

            for (Object var27 : var11) {
                Pair var28 = (Pair) var27;
                boolean var29 = false;
                String var30 = (String) var28.component1();
                WaypointManagerWayPoint var31 = (WaypointManagerWayPoint) var28.component2();
                ((Map) wayPointsByName).put(var30, var31);
            }

            if (!this.save()) {
                wayPointsByName.clear();
                wayPointsByName.putAll((Map) var8);
                return WaypointManagerRenameResult.SAVE_FAILED;
            } else {
                return WaypointManagerRenameResult.RENAMED;
            }
        }
    }

    public final int legacyBindKey() {
        return legacyBindKey;
    }

    @NotNull
    public final WaypointManagerPutResult put(
            @NotNull String var1, boolean var2, @NotNull BlockPos var3) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var3, "pos");
        String var10000 = this.sanitizeName(var1);
        if (var10000 == null) {
            return WaypointManagerPutResult.INVALID_NAME;
        }

        String var4 = var10000;
        String var5 = this.normalize(var4);
        WaypointManagerWayPoint var6 =
                new WaypointManagerWayPoint(var4, var2, var3.getX(), var3.getY(), var3.getZ());
        WaypointManagerWayPoint var7 = (WaypointManagerWayPoint) wayPointsByName.get(var5);
        if (Intrinsics.areEqual(var7, var6)) {
            return WaypointManagerPutResult.UNCHANGED;
        }

        ((Map) wayPointsByName).put(var5, var6);
        if (!this.save()) {
            if (var7 == null) {
                wayPointsByName.remove(var5);
            } else {
                ((Map) wayPointsByName).put(var5, var7);
            }

            return WaypointManagerPutResult.SAVE_FAILED;
        } else {
            return var7 == null
                    ? WaypointManagerPutResult.ADDED
                    : WaypointManagerPutResult.REPLACED;
        }
    }

    private final String iconFor(WaypointManagerWayPoint var1) {
        return var1.getHudIcon();
    }

    public void load() {
        this.ensureDirectory();
        wayPointsByName.clear();
        legacyBindKey = -1;
        if (Files.exists(filePath, new LinkOption[0])) {
            WaypointManager var3 = this;

            Object var4;
            try {
                var4 = var3;
                boolean var5 = false;
                var4 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                JsonParser.parseString(Files.readString(filePath)));
            } catch (Throwable var8) {
                var4 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var8));
            }

            Object var9 = var4;
            JsonElement var10000 =
                    (JsonElement)
                            (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var9)
                                    ? null
                                    : var9);
            if (var10000 != null) {
                JsonElement var1 = var10000;
                if (var1.isJsonArray()) {
                    JsonArray var10001 = var1.getAsJsonArray();
                    Intrinsics.checkNotNullExpressionValue(var10001, "getAsJsonArray(...)");
                    this.loadWayPoints(var10001);
                } else if (var1.isJsonObject()) {
                    JsonObject var2 = var1.getAsJsonObject();
                    var10000 = var2.get("bind");
                    if (var10000 != null) {
                        JsonElement var11 = var10000;
                        JsonElement var6 = var11;
                        boolean var7 = false;
                        var10000 = var6.isJsonPrimitive() ? var11 : null;
                        if (var10000 != null) {
                            var6 = var10000;
                            var7 = false;
                            legacyBindKey = var6.getAsInt();
                        }
                    }

                    JsonArray var16 = var2.getAsJsonArray("waypoints");
                    if (var16 == null) {
                        var16 = new JsonArray();
                    }

                    this.loadWayPoints(var16);
                }
            }
        }
    }

    private final WaypointManagerWayPoint deserialize(JsonObject var1) {
        JsonElement var10001 = var1.get("name");
        String var10000 = this.sanitizeName(var10001 != null ? var10001.getAsString() : null);
        if (var10000 == null) {
            return null;
        }

        String var2 = var10000;
        JsonElement var7 = var1.get("event");
        boolean var3 = var7 != null ? var7.getAsBoolean() : false;
        JsonElement var8 = var1.get("x");
        if (var8 != null) {
            int var4 = var8.getAsInt();
            JsonElement var9 = var1.get("y");
            if (var9 != null) {
                int var5 = var9.getAsInt();
                JsonElement var10 = var1.get("z");
                if (var10 != null) {
                    int var6 = var10.getAsInt();
                    return new WaypointManagerWayPoint(var2, var3, var4, var5, var6);
                } else {
                    return null;
                }
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public final void renderHud(float var1) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var2 = var10000;
            if ((Boolean) WayPointModule.INSTANCE.getShowWaypoints().getValue()
                    && !wayPointsByName.isEmpty()) {
                float var3 = MinecraftAccess.getMc().getWindow().getScaledWidth() / 2.0F;
                float var4 = MinecraftAccess.getMc().getWindow().getScaledHeight() / 2.0F;
                GameRenderer var18 = MinecraftAccess.getMc().gameRenderer;
                Intrinsics.checkNotNullExpressionValue(var18, "gameRenderer");
                Camera var5 = EntityUtils.getCamera(var18);
                Quaternionf var19 = RotationAxis.POSITIVE_Y.rotationDegrees(-var5.getCameraYaw());
                Intrinsics.checkNotNullExpressionValue(var19, "rotationDegrees(...)");
                Quaternionf var6 = var19;
                Quaternionf var20 = RotationAxis.POSITIVE_X.rotationDegrees(var5.getPitch());
                Intrinsics.checkNotNullExpressionValue(var20, "rotationDegrees(...)");
                Quaternionf var7 = var20;
                var6.mul((Quaternionfc) var7, cameraRotation).conjugate();
                double var8 = MinecraftAccess.getMc().gameRenderer.getFov(var5, var1, true);
                double var10 = Math.tan(Math.toRadians(var8 / 2.0));

                for (Object var21 : wayPointsByName.values()) {
                    Intrinsics.checkNotNullExpressionValue(var21, "next(...)");
                    WaypointManagerWayPoint var13 = (WaypointManagerWayPoint) var21;
                    WaypointManagerScreenPoint var22 =
                            this.project(var5, var1, var13, var10, var3, var4);
                    if (var22 != null) {
                        WaypointManagerScreenPoint var14 = var22;
                        double var15 =
                                this.distanceTo(var2.getX(), var2.getY(), var2.getZ(), var13);
                        float var17 = WayPointModule.INSTANCE.waypointAlphaByDistance(var15);
                        if (!(var17 <= 0.0F)) {
                            this.drawWayPoint(
                                    var13,
                                    this.formatDistance(var15, var13),
                                    var14.getX(),
                                    var14.getY(),
                                    var17);
                        }
                    }
                }
            }
        }
    }

    private final WaypointManagerScreenPoint project(
            Camera var1,
            float var2,
            WaypointManagerWayPoint var3,
            double var4,
            float var6,
            float var7) {
        Vec3d var8 = EntityUtils.getPos(var1);
        Vector3f var9 =
                projectionResult.set(
                        (float) (var8.x - var3.getX()),
                        (float) (var8.y - var3.getY()),
                        (float) (var8.z - var3.getZ()));
        var9.rotate((Quaternionfc) cameraRotation);
        if ((Boolean) MinecraftAccess.getMc().options.getBobView().getValue()
                && MinecraftAccess.getMc().getCameraEntity() instanceof PlayerEntity) {
            Entity var10001 = MinecraftAccess.getMc().getCameraEntity();
            Intrinsics.checkNotNull(
                    var10001,
                    "null cannot be cast to non-null type net.minecraft.world.entity.player.Player");
            PlayerEntity var13 = (PlayerEntity) var10001;
            Intrinsics.checkNotNull(var9);
            this.calculateViewBobbing(var13, var9, var2);
        }

        if (var9.z >= 0.0F) {
            return null;
        } else {
            float var10 = (float) (var7 / (var9.z * var4));
            float var11 = -var9.x * var10 + var6;
            float var12 = var7 - var9.y * var10;
            if (!Float.isNaN(var11)
                    && !Float.isNaN(var12)
                    && !Float.isInfinite(var11)
                    && !Float.isInfinite(var12)) {
                projectedPoint.setX(var11);
                projectedPoint.setY(var12);
                return projectedPoint;
            } else {
                return null;
            }
        }
    }

    private final Color withAlpha(Color var1, float var2) {
        return RenderColors.INSTANCE.setAlpha(var1, var1.getAlpha() / 255.0F * var2);
    }

    @NotNull
    public final Path getFilePath() {
        return filePath;
    }

    private final String sanitizeName(String var1) {
        if (var1 != null) {
            String var2 = StringsKt.trim((CharSequence) var1).toString();
            if (var2 != null) {
                String var3 = var2;
                String var4 = var3;
                boolean var5 = false;
                return ((CharSequence) var4).length() > 0
                                && !KotlinDefaults.contains$default(
                                        (CharSequence) var4, ',', false, 2, null)
                        ? var3
                        : null;
            }
        }

        return null;
    }

    private final void ensureDirectory() {
        try {

            Files.createDirectories(filePath.getParent());

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private WaypointManager() {}

    private final void calculateViewBobbing(PlayerEntity var1, Vector3f var2, float var3) {
        previousSpeed = horizontalSpeed;
        horizontalSpeed = (float) var1.getAttributeValue(EntityAttributes.MOVEMENT_SPEED);
        float var4 = horizontalSpeed - previousSpeed;
        float var5 = -(horizontalSpeed + var4 * var3);
        float var6 = var1.limbAnimator.getAmplitude(var3);
        float var7 = Math.abs(MathHelper.cos(var5 * (float) Math.PI - 0.2F) * var6) * 5.0F;
        var7 *= (float) (Math.PI / 180.0);
        bobXRotation.setAngleAxis(var7, 1.0, 0.0, 0.0).conjugate();
        var2.rotate((Quaternionfc) bobXRotation);
        float var8 = MathHelper.sin(var5 * (float) Math.PI) * var6 * 3.0F;
        var8 *= (float) (Math.PI / 180.0);
        bobZRotation.setAngleAxis(var8, 0.0, 0.0, 1.0).conjugate();
        var2.rotate((Quaternionfc) bobZRotation);
        bobTranslation.set(
                MathHelper.sin(var5 * (float) Math.PI) * var6 * 0.5F,
                Math.abs(MathHelper.cos(var5 * (float) Math.PI) * var6),
                0.0F);
        var2.add((Vector3fc) bobTranslation);
    }

    @Nullable
    public final WaypointManagerWayPoint removeLastWaypoint() {
        WaypointManagerWayPoint var10000 =
                (WaypointManagerWayPoint) CollectionsKt.lastOrNull(this.getWayPoints());
        if (var10000 == null) {
            return null;
        }

        WaypointManagerWayPoint var1 = var10000;
        return this.remove(var1.getName()) == WaypointManagerRemoveResult.REMOVED ? var1 : null;
    }

    public final boolean isValidName(@Nullable String var1) {
        return this.sanitizeName(var1) != null;
    }

    @NotNull
    public final List<WaypointManagerWayPoint> getWayPoints() {
        Collection var10000 = wayPointsByName.values();
        Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
        return CollectionsKt.toList((Iterable) var10000);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ WaypointManagerPutResult put$default(
            WaypointManager waypointManager,
            String string,
            boolean bl,
            BlockPos blockPos,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return waypointManager.put(string, bl, blockPos);
    }

    public static /* synthetic */ WaypointManagerAddResult add$default(
            WaypointManager waypointManager,
            String string,
            boolean bl,
            BlockPos blockPos,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return waypointManager.add(string, bl, blockPos);
    }

    static {
        String var10000 = System.getProperty("user.dir");
        String[] var0 = new String[] {"Rain", "other", "way.json"};
        Path var1 = Paths.get(var10000, var0);
        Intrinsics.checkNotNullExpressionValue(var1, "get(...)");
        INSTANCE = new WaypointManager();
        waypointIconColor =
                RenderColors.INSTANCE.interpolateColor(
                        HudStyle.INSTANCE.getICON_COLOR(),
                        HudStyle.INSTANCE.getTITLE_COLOR(),
                        0.14F);
        waypointDetailsColor = new Color(255, 255, 255, 64);
        gson = new GsonBuilder().setPrettyPrinting().create();
        wayPointsByName = new LinkedHashMap();
        filePath = var1;
        legacyBindKey = -1;
        cameraRotation = new Quaternionf();
        bobXRotation = new Quaternionf();
        bobZRotation = new Quaternionf();
        projectionResult = new Vector3f();
        bobTranslation = new Vector3f();
        projectedPoint = new WaypointManagerScreenPoint(0.0F, 0.0F, 3, null);
    }
}
