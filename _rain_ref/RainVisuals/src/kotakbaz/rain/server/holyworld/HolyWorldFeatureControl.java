package kotakbaz.rain.server.holyworld;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleManager;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.Context;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.UUID;

public final class HolyWorldFeatureControl {
    private static int requestAttempts;
    @NotNull public static final HolyWorldFeatureControl INSTANCE;
    private static long lastRequestAt;
    @NotNull private static final HashSet<String> blockedFeatures;
    @NotNull private static final Identifier channel;
    private static final int MAX_REQUEST_ATTEMPTS = 3;
    private static final int MAX_JSON_LENGTH = 32767;
    private static final long REQUEST_DELAY_MS = 10000L;
    @NotNull private static final String CLIENT_ID = "rain-visuals";
    private static final boolean DEBUG = false;
    @NotNull private static final LinkedHashMap<ClientModule, Set<String>> moduleFeatures;
    @NotNull private static final Regex camelSplitRegex;
    private static boolean waitingForResponse;

    private final List<String> blockedModules(Set<String> var1) {
        Map<ClientModule, Set<String>> var2 = moduleFeatures;
        boolean var3 = false;
        LinkedHashMap var4 = new LinkedHashMap();

        for (Entry<ClientModule, Set<String>> var6 : var2.entrySet()) {
            Set var7 = (Set) var6.getValue();
            boolean var8 = false;
            Iterable var9 = (Iterable) var7;
            boolean var10 = false;
            boolean var10000;
            if (var9 instanceof Collection && ((Collection) var9).isEmpty()) {
                var10000 = false;
            } else {
                Iterator var11 = var9.iterator();

                while (true) {
                    if (!var11.hasNext()) {
                        var10000 = false;
                        break;
                    }

                    Object var12 = var11.next();
                    String var13 = (String) var12;
                    boolean var14 = false;
                    if (var1.contains(var13)) {
                        var10000 = true;
                        break;
                    }
                }
            }

            if (var10000) {
                var4.put(var6.getKey(), var6.getValue());
            }
        }

        Iterable var16 = (Iterable) ((Map) var4).keySet();
        var3 = false;
        Iterable var18 = var16;
        Collection var19 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
        boolean var20 = false;

        for (Object var22 : var18) {
            ClientModule var23 = (ClientModule) var22;
            Collection var15 = var19;
            boolean var24 = false;
            var15.add(var23.getName());
        }

        return (List<String>) var19;
    }

    private static final void load$lambda$0(
            HolyWorldFeatureControlLiteApiPayload var0, Context var1) {
        Intrinsics.checkNotNullParameter(var0, "payload");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        INSTANCE.receive(var0.getJson());
    }

    private final void request() {
        long var1 = System.currentTimeMillis();
        if (requestAttempts < 3 && var1 - lastRequestAt >= 10000L) {
            if (!ClientPlayNetworking.canSend(
                    HolyWorldFeatureControlLiteApiPayload.Companion.getID())) {
                waitingForResponse = false;
                this.debug("LiteAPI channel unavailable");
            } else {
                lastRequestAt = var1;
                int var3 = requestAttempts++;
                waitingForResponse = true;
                this.debug("" + requestAttempts + moduleFeatures.size());
                HolyWorldFeatureControl var8 = this;

                Object var4;
                try {
                    HolyWorldFeatureControl requestOwner = var8;
                    boolean var5 = false;
                    ClientPlayNetworking.send(
                            new HolyWorldFeatureControlLiteApiPayload(requestOwner.requestJson()));
                    var4 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    Unit.INSTANCE);
                } catch (Throwable var7) {
                    var4 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var7));
                }

                Object var9 = var4;
                Throwable var10000 =
                        InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var9);
                if (var10000 != null) {
                    Throwable var11 = var10000;
                    Throwable var12 = var11;
                    boolean var6 = false;
                    waitingForResponse = false;
                    HolyWorldFeatureControl var13 = INSTANCE;
                    String var10001 = var12.getMessage();
                    if (var10001 == null) {
                        var10001 = var12.getClass().getSimpleName();
                    }

                    var13.debug(var10001 + "");
                }
            }
        }
    }

    private static final void load$lambda$2(ClientPlayNetworkHandler var0, MinecraftClient var1) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        INSTANCE.reset();
    }

    private final void bind(List<? extends ClientModule> var1) {
        Iterable var2 = (Iterable) var1;
        boolean var3 = false;

        for (Object var5 : var2) {
            ClientModule var6 = (ClientModule) var5;
            boolean var7 = false;
            ((Map) moduleFeatures).put(var6, INSTANCE.featureAliases(var6.getName()));
            var6.addVisibleInGuiCondition(rain$liteVisible(var6));
            var6.addAvailabilityCondition(rain$liteAvailable(var6));
        }
    }

    private final String toDebugList(Set<String> var1) {
        CharSequence var2 =
                (CharSequence)
                        KotlinDefaults.joinToString$default(
                                (Iterable) CollectionsKt.sorted((Iterable) var1),
                                (CharSequence) ", ",
                                null,
                                null,
                                0,
                                null,
                                null,
                                62,
                                null);
        Object var10000;
        if (StringsKt.isBlank(var2)) {
            boolean var3 = false;
            var10000 = "empty";
        } else {
            var10000 = var2;
        }

        return (String) var10000;
    }

    private final void debug(String var1) {}

    private static final boolean bind$lambda$0$1(ClientModule var0) {
        return !INSTANCE.isBlocked(var0);
    }

    // Compile adapters: RestoreInventoryLiteCallbacks_v1 restores the original factories.
    private static final kotlin.jvm.functions.Function0<Boolean> rain$liteVisible(
            ClientModule module) {
        return () -> bind$lambda$0$0(module);
    }

    private static final kotlin.jvm.functions.Function0<Boolean> rain$liteAvailable(
            ClientModule module) {
        return () -> bind$lambda$0$1(module);
    }

    private HolyWorldFeatureControl() {}

    private static final void load$lambda$1(
            ClientPlayNetworkHandler var0, PacketSender var1, MinecraftClient var2) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        Intrinsics.checkNotNullParameter(var2, "<unused var>");
        INSTANCE.request();
    }

    private final String normalizeFeature(String var1) {
        String var2 = var1;
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var13 = var2.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var13, "toLowerCase(...)");
        var2 = var13;
        boolean var3 = false;
        CharSequence var4 = (CharSequence) var2;
        var var5 = (StringBuilder & Appendable) (new StringBuilder());
        boolean var6 = false;
        int var7 = 0;

        for (int var8 = var4.length(); var7 < var8; var7++) {
            char var9 = var4.charAt(var7);
            char var10 = var9;
            boolean var11 = false;
            if (Character.isLetterOrDigit(var10) || var10 == '-' || var10 == '_') {
                var5.append(var9);
            }
        }

        return ((StringBuilder) var5).toString();
    }

    private static final boolean bind$lambda$0$0(ClientModule var0) {
        return !INSTANCE.isBlocked(var0);
    }

    public final void tick() {
        if (waitingForResponse) {
            this.request();
        }
    }

    private final void reset() {
        waitingForResponse = false;
        lastRequestAt = 0L;
        requestAttempts = 0;
        this.updateBlocklist(SetsKt.emptySet());
    }

    private final String requestJson() {
        JsonObject var1 = new JsonObject();
        var1.addProperty("client", "rain-visuals");
        String var10001 = "features";
        JsonArray var2 = new JsonArray();
        JsonArray var3 = var2;
        String var12 = var10001;
        JsonObject var11 = var1;
        boolean var4 = false;
        Collection var10000 = moduleFeatures.values();
        Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
        Iterable var5 =
                (Iterable)
                        CollectionsKt.distinct(
                                (Iterable) CollectionsKt.flatten((Iterable) var10000));
        boolean var6 = false;

        for (Object var8 : var5) {
            String var9 = (String) var8;
            boolean var10 = false;
            var3.add(var9);
        }

        Unit var13 = Unit.INSTANCE;
        var11.add(var12, (JsonElement) var2);
        JsonObject var14 = new JsonObject();
        JsonObject var15 = var14;
        boolean var16 = false;
        var15.addProperty("id", UUID.randomUUID().toString());
        var15.addProperty("method", "checkFeatures");
        var15.add("payload", (JsonElement) var1);
        String var17 = var14.toString();
        Intrinsics.checkNotNullExpressionValue(var17, "toString(...)");
        return var17;
    }

    public final boolean isBlocked(@NotNull ClientModule var1) {
        Intrinsics.checkNotNullParameter(var1, "module");
        Set var10000 = (Set) moduleFeatures.get(var1);
        boolean var10;
        if (var10000 != null) {
            Iterable var2 = (Iterable) var10000;
            HashSet var3 = blockedFeatures;
            boolean var4 = false;
            boolean var9;
            if (var2 instanceof Collection && ((Collection) var2).isEmpty()) {
                var9 = false;
            } else {
                Iterator var5 = var2.iterator();

                while (true) {
                    if (!var5.hasNext()) {
                        var9 = false;
                        break;
                    }

                    Object var6 = var5.next();
                    String var7 = (String) var6;
                    boolean var8 = false;
                    if (var3.contains(var7)) {
                        var9 = true;
                        break;
                    }
                }
            }

            var10 = var9;
        } else {
            var10 = false;
        }

        return var10;
    }

    private final void receive(String var1) {
        java.lang.String var36;
        Set<String> var37;

        HolyWorldFeatureControl var2 = this;

        try {
            HolyWorldFeatureControl var29 = var2;
            boolean var4 = false;
            JsonObject var5 = JsonParser.parseString(var1).getAsJsonObject();
            JsonElement var10000 = var5.get("ok");
            if (var10000 != null ? !var10000.getAsBoolean() : true) {
                return;
            }

            label65:
            {
                JsonObject var6 = var5.getAsJsonObject("payload");
                if (var6 != null) {
                    JsonArray var7 = var6.getAsJsonArray("blocklist");
                    if (var7 != null) {
                        Iterable var8 = (Iterable) var7;
                        boolean var9 = false;
                        Iterable var10 = var8;
                        Collection var11 = (Collection) (new ArrayList());
                        boolean var12 = false;
                        Iterable var13 = var10;
                        boolean var14 = false;

                        for (Object var16 : var13) {
                            label52:
                            {
                                Object var17 = var16;
                                boolean var18 = false;
                                JsonElement var19 = (JsonElement) var17;
                                boolean var20 = false;
                                JsonElement var21 = var19;
                                JsonElement var22 = var21;
                                boolean var23 = false;
                                var10000 = var22.isJsonPrimitive() ? var21 : null;
                                if (var10000 != null) {
                                    String var35 = var10000.getAsString();
                                    if (var35 != null) {
                                        var36 = var29.normalizeFeature(var35);
                                        break label52;
                                    }
                                }

                                var36 = null;
                            }

                            if (var36 != null) {
                                String var24 = var36;
                                boolean var25 = false;
                                var11.add(var24);
                            }
                        }

                        Set var33 = CollectionsKt.toSet((Iterable & List) var11);
                        if (var33 != null) {
                            var37 = var33;
                            break label65;
                        }
                    }
                }

                var37 = SetsKt.emptySet();
            }

            Set var26 = var37;
            var29.updateBlocklist(var26);
            var29.debug(var29.toDebugList(var26) + "");
            HolyWorldFeatureControl var38 = var29;
            CharSequence var31 =
                    (CharSequence)
                            KotlinDefaults.joinToString$default(
                                    (Iterable) var29.blockedModules(var26),
                                    (CharSequence) ", ",
                                    null,
                                    null,
                                    0,
                                    null,
                                    null,
                                    62,
                                    null);
            Object var10001;
            if (StringsKt.isBlank(var31)) {
                HolyWorldFeatureControl var27 = var29;
                boolean var32 = false;
                var10001 = "none";
                var38 = var27;
            } else {
                var10001 = var31;
            }

            var38.debug(var10001 + "");
            waitingForResponse = false;
            Object var30 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(Unit.INSTANCE);
        } catch (Throwable var28) {
            Object var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var28));
        }
    }

    private final Set<String> featureAliases(String var1) {
        String var2 = this.normalizeFeature(var1);
        CharSequence var4 = (CharSequence) var1;
        Regex var5 = camelSplitRegex;
        String var6 = "-$1";
        String var3 = this.normalizeFeature(var5.replace(var4, var6));
        String[] var7 = new String[] {var2, var3};
        return SetsKt.setOf(var7);
    }

    public final void load(@NotNull List<? extends ClientModule> var1) {
        Intrinsics.checkNotNullParameter(var1, "modules");
        this.bind(var1);
        PayloadTypeRegistry.playC2S()
                .register(
                        HolyWorldFeatureControlLiteApiPayload.Companion.getID(),
                        HolyWorldFeatureControlLiteApiPayload.Companion.getCODEC());
        PayloadTypeRegistry.playS2C()
                .register(
                        HolyWorldFeatureControlLiteApiPayload.Companion.getID(),
                        HolyWorldFeatureControlLiteApiPayload.Companion.getCODEC());
        ClientPlayNetworking.registerGlobalReceiver(
                HolyWorldFeatureControlLiteApiPayload.Companion.getID(),
                HolyWorldFeatureControl::load$lambda$0);
        ClientPlayConnectionEvents.JOIN.register(HolyWorldFeatureControl::load$lambda$1);
        ClientPlayConnectionEvents.DISCONNECT.register(HolyWorldFeatureControl::load$lambda$2);
    }

    private final void updateBlocklist(Set<String> var1) {
        if (!Intrinsics.areEqual(blockedFeatures, var1)) {
            blockedFeatures.clear();
            blockedFeatures.addAll((Collection) var1);
            ModuleManager.INSTANCE.syncAvailabilityStates();
        }
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ Identifier access$getChannel$p() {
        return channel;
    }

    static {
        Identifier var10000 = Identifier.of("liteapi", "feature-control");
        Intrinsics.checkNotNullExpressionValue(var10000, "fromNamespaceAndPath(...)");
        INSTANCE = new HolyWorldFeatureControl();
        channel = var10000;
        camelSplitRegex = new Regex("(?<=[a-z0-9])([A-Z])");
        blockedFeatures = new HashSet();
        moduleFeatures = new LinkedHashMap();
    }
}
