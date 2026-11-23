package kotakbaz.rain.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.client.ClickGuiSettings;
import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleManager;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.setting.impl.TextSetting;
import kotakbaz.rain.social.cloud.CloudConfigOrigin;
import kotakbaz.rain.ui.menu.render.MenuScrollBarRenderer;

import kotlin.ExceptionsKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.Color;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Stream;

public final class ConfigManager {
    @Nullable private static String activeConfigName;
    @NotNull private static final String LEGACY_CLICK_GUI_MODULE_KEY = "ClickGuiModule";
    @NotNull private static List<String> visibleConfigNamesCache;
    @NotNull private static final Path legacyConfigPath;
    @NotNull private static final String DRAGS_FILE_NAME = "drags.json";
    @NotNull private static final String CONTENT_KEY = "Content";
    @NotNull private static final String UNKNOWN_AUTHOR = "Unknown";
    @NotNull private static final String CLOUD_IDENTITY_FILE_NAME = "cloud_identity.json";
    @Nullable private static String selectedConfigName;
    @NotNull private static final String LEGACY_CLICK_GUI_MODULE_NAME = "ClickGui";
    private static final Gson gson;
    @NotNull private static final String CLICK_GUI_SETTINGS_KEY = "ClickGuiSettings";
    private static boolean visibleConfigsDirty;
    @NotNull private static final String AUTHOR_KEY = "Author";
    @NotNull private static final String WAYPOINT_FILE_NAME = "way.json";
    @NotNull private static final Set<String> reservedWindowsNames;
    private static final int CLOUD_COMPAT_FORMAT_VERSION = 2;
    private static int stateVersion;
    @NotNull private static final Regex manualConfigNameRegex;
    private static final Logger logger;
    @Nullable private static CloudConfigOrigin activeCloudOrigin;
    @NotNull private static final String LEGACY_AUTHOR_KEY = "Author";
    @NotNull private static final Path selectedConfigPath;
    private static final int CURRENT_FORMAT_VERSION = 3;
    @NotNull private static final String FORMAT_VERSION_KEY = "FormatVersion";
    @NotNull private static final String SELECTED_CONFIG_FILE_NAME = "selected_config.txt";
    @NotNull private static final Path configPath;
    @NotNull private static final String MENU_HINTS_FILE_NAME = "menu_hints.json";
    @NotNull public static final String AUTO_LOAD_CONFIG = "AutoLoad";
    @Nullable private static ConfigManagerRuntimeSnapshot cleanRuntimeSnapshot;
    private static final int MAX_LOCAL_CONFIG_BYTES = 524288;
    @NotNull public static final ConfigManager INSTANCE;
    @NotNull private static final String CLOUD_ORIGIN_KEY = "CloudOrigin";
    @NotNull private static final String MAIN_MENU_FILE_NAME = "main_menu.json";
    @NotNull private static List<ConfigEntry> visibleConfigsCache;
    @NotNull private static final String EMOTE_WHEEL_FILE_NAME = "emote_wheel.json";

    private static final boolean loadVisibleConfigs$lambda$3(Pair var0) {
        Intrinsics.checkNotNullParameter(var0, "<destruct>");
        String var1 = (String) var0.component1();
        return StringsKt.equals(var1, "AutoLoad", true);
    }

    @NotNull
    public final String getCloudDisplayName(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        CloudConfigOrigin var2 = this.getCloudOrigin(var1);
        if (var2 != null) {
            String var3 = var2.getCloudName();
            if (var3 != null) {
                String var5 = var3;
                String var6 = var5;
                boolean var7 = false;
                String var4 = !StringsKt.isBlank((CharSequence) var6) ? var5 : null;
                if (var4 != null) {
                    return var4;
                }
            }
        }

        return var1;
    }

    private final CloudConfigOrigin readCloudOrigin(Path var1) {
        if (!Files.isRegularFile(var1, new LinkOption[0])) {
            return null;
        }

        ConfigManager var2 = this;

        ConfigManager var3;
        Object recoveredResult_498;
        try {
            var3 = var2;
            boolean var4 = false;
            JsonObject var10000 =
                    (JsonObject) gson.fromJson(var3.readConfigText(var1), JsonObject.class);
            if (var10000 == null) {
                return null;
            }

            JsonObject var5 = var10000;
            recoveredResult_498 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            var3.readCloudOrigin(var5));
        } catch (Throwable var6) {
            recoveredResult_498 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var6));
        }

        Object var7 = recoveredResult_498;
        return (CloudConfigOrigin)
                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var7) ? null : var7);
    }

    private final void restoreMisplacedInternalFile(String var1) {
        Path var2 = configPath.resolve(var1);
        Path var3 = legacyConfigPath.resolve(var1);
        if (Files.exists(var2, new LinkOption[0]) && !Files.exists(var3, new LinkOption[0])) {
            ConfigManager var4 = this;

            Object var5;
            try {
                var5 = var4;
                boolean var6 = false;
                Files.createDirectories(var3.getParent());
                var5 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Files.move(var2, var3));
            } catch (Throwable var12) {
                var5 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var12));
            }

            Object var13 = var5;
            if (InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var13)
                    != null) {
                boolean var7 = false;
                ConfigManager var8 = INSTANCE;

                try {
                    boolean var10 = false;
                    Object var15 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    Files.copy(var2, var3));
                } catch (Throwable var11) {
                    Object var9 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var11));
                }
            }
        }
    }

    private final String settingConfigKey(int var1) {
        return "setting_" + var1;
    }

    private static final boolean migrateLegacyConfigs$lambda$0$1(Function1 var0, Object var1) {
        return (Boolean) var0.invoke(var1);
    }

    public final boolean unloadActiveCloudConfig() {
        if (!this.isCloudConfigActive()) {
            return true;
        }

        if (cleanRuntimeSnapshot == null) {
            return false;
        }

        ConfigManagerRuntimeSnapshot var1 = cleanRuntimeSnapshot;
        ConfigManager var2 = this;

        ConfigManager var3;
        Object recoveredResult_568;
        try {
            var3 = var2;
            boolean var4 = false;
            if (!var3.restoreRuntimeSnapshot(var1)) {
                boolean var11 = false;
                String var12 = "One or more runtime values could not be restored";
                throw new IllegalArgumentException(var12.toString());
            }

            activeConfigName = null;
            activeCloudOrigin = null;
            var3.setSelectedConfigName(null);
            recoveredResult_568 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(Unit.INSTANCE);
        } catch (Throwable var6) {
            recoveredResult_568 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var6));
        }

        Object var7 = recoveredResult_568;
        Throwable var10000 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var7);
        if (var10000 != null) {
            Throwable var9 = var10000;
            Throwable var10 = var9;
            boolean var5 = false;
            logger.error("Failed to unload active Cloud config", var10);
        }

        return InlineResult.isSuccess_impl /* $VF was: isSuccess-impl */(var7);
    }

    private final void validateSettingKeys(String var1, List<? extends Setting<?>> var2) {
        HashSet var3 = new HashSet();
        Iterable var4 = (Iterable) var2;
        boolean var5 = false;

        for (Object var7 : var4) {
            Setting var8 = (Setting) var7;
            boolean var9 = false;
            String var10001 = var8.getConfigKey().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
            if (!var3.add(var10001)) {
                boolean var10 = false;
                String var11 =
                        "Duplicate setting config key '" + var8.getConfigKey() + "' in " + var1;
                throw new IllegalArgumentException(var11.toString());
            }
        }
    }

    private final JsonElement serializeSettingValue(Setting<?> var1) {
        Setting var2 = var1;
        JsonElement var10000;
        if (var2 instanceof BooleanSetting) {
            var10000 =
                    (JsonElement) (new JsonPrimitive((Boolean) ((BooleanSetting) var1).getValue()));
        } else if (var2 instanceof SliderSetting) {
            var10000 =
                    (JsonElement) (new JsonPrimitive((Number) ((SliderSetting) var1).getValue()));
        } else if (var2 instanceof ModeSetting) {
            var10000 = (JsonElement) (new JsonPrimitive(((ModeSetting) var1).getSelectedModeKey()));
        } else if (var2 instanceof TextSetting) {
            var10000 = (JsonElement) (new JsonPrimitive((String) ((TextSetting) var1).getValue()));
        } else if (var2 instanceof BindSetting) {
            var10000 = (JsonElement) (new JsonPrimitive((Number) ((BindSetting) var1).getValue()));
        } else {
            if (!(var2 instanceof ColorSetting)) {
                throw new IllegalStateException(
                        ("Unsupported setting type: " + var1.getClass().getName()).toString());
            }

            var10000 =
                    (JsonElement)
                            (new JsonPrimitive(
                                    (Number) ((Color) ((ColorSetting) var1).getValue()).getRGB()));
        }

        return var10000;
    }

    @NotNull
    public final List<String> getConfigNames() {
        this.ensureConfigDirectory();
        File[] var10000 = configPath.toFile().listFiles(ConfigManager::getConfigNames$lambda$0);
        if (var10000 == null) {
            return CollectionsKt.emptyList();
        }

        File[] var1 = var10000;
        Sequence var2 =
                SequencesKt.map(
                        SequencesKt.filterNot(
                                SequencesKt.map(
                                        ArraysKt.asSequence(var1), MenuScrollBarRenderer.INSTANCE),
                                new ConfigManagerIsInternalConfigFileAdapter(this)),
                        ConfigManager::getConfigNames$lambda$1);
        boolean var3 = false;
        return SequencesKt.toList(
                SequencesKt.sortedWith(var2, new ConfigManagerGetConfigNamesComparator()));
    }

    private final void moveConfigFile(Path var1, Path var2, boolean var3) {
        if (!var3) {
            try {
                CopyOption[] var16 = new CopyOption[] {StandardCopyOption.ATOMIC_MOVE};
                rain$configIO$moveAtomic(var1, var2, var16);
            } catch (AtomicMoveNotSupportedException var13) {
                rain$configIO$move(var1, var2);
            }
        } else {
            Path var4 = rain$configIO$createTempFile(configPath, ".rename-", ".tmp");
            boolean var5 = false;

            try {
                CopyOption[] var6 = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                rain$configIO$move(var1, var4, var6);
                var5 = true;

                try {
                    var6 = new CopyOption[] {StandardCopyOption.ATOMIC_MOVE};
                    Path var19 = rain$configIO$moveAtomic(var4, var2, var6);
                } catch (AtomicMoveNotSupportedException var14) {
                    Path var17 = rain$configIO$move(var4, var2);
                }
            } catch (Throwable var15) {
                if (var5
                        && Files.exists(var4, new LinkOption[0])
                        && !Files.exists(var1, new LinkOption[0])) {
                    Object var9;
                    try {
                        boolean var10 = false;
                        var9 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        rain$configIO$move(var4, var1));
                    } catch (Throwable var12) {
                        var9 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        ResultKt.createFailure(var12));
                    }

                    Object var8 = var9;
                    Throwable var10000 =
                            InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                    var8);
                    if (var10000 != null) {
                        var9 = var10000;
                        Throwable var21 = (Throwable) var9;
                        boolean var11 = false;
                        ExceptionsKt.addSuppressed(var15, var21);
                    }
                } else if (!var5) {
                    rain$configIO$deleteIfExists(var4);
                }

                throw var15;
            }
        }
    }

    private final JsonObject serializeCloudOrigin(CloudConfigOrigin var1) {
        JsonObject var2 = new JsonObject();
        JsonObject var3 = var2;
        boolean var4 = false;
        var3.addProperty("ConfigId", var1.getConfigId());
        var3.addProperty("OwnerName", var1.getOwnerName());
        var3.addProperty("ContentHash", var1.getContentHash());
        var3.addProperty("ImportedAt", (Number) var1.getImportedAt());
        var3.addProperty("Owned", var1.getOwned());
        var3.addProperty("Revision", (Number) var1.getRevision());
        String var5 = var1.getCloudName();
        if (var5 != null) {
            String var6 = var5;
            String var7 = var6;
            boolean var8 = false;
            String var9 = !StringsKt.isBlank((CharSequence) var7) ? var6 : null;
            if (var9 != null) {
                var7 = var9;
                var8 = false;
                var3.addProperty("Name", var7);
            }
        }

        var3.addProperty("Shared", var1.getShared());
        var3.addProperty("AccountSynced", var1.getAccountSynced());
        return var2;
    }

    private final String readAuthor(Path var1) {
        ConfigManager var2 = this;

        ConfigManager var3;
        Object recoveredResult_738;
        try {
            var3 = var2;
            boolean var4 = false;
            JsonObject var10000 =
                    (JsonObject) gson.fromJson(var3.readConfigText(var1), JsonObject.class);
            if (var10000 == null) {
                return "Unknown";
            }

            JsonObject var5 = var10000;
            recoveredResult_738 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            var3.readAuthor(var5));
        } catch (Throwable var6) {
            recoveredResult_738 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var6));
        }

        Object var7 = recoveredResult_738;
        String var9 = "Unknown";
        return (String)
                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var7) ? var9 : var7);
    }

    private static final String getConfigNames$lambda$1(String var0) {
        Intrinsics.checkNotNull(var0);
        return StringsKt.removeSuffix(var0, (CharSequence) ".json");
    }

    private final ConfigManagerRuntimeSnapshot captureRuntimeSnapshot() {
        Iterable var2 = (Iterable) ClickGuiSettings.INSTANCE.getSettings();
        boolean var3 = false;
        Iterable var4 = var2;
        Collection var5 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
        boolean var6 = false;

        for (Object var8 : var4) {
            Setting var9 = (Setting) var8;
            Collection var25 = var5;
            boolean var10 = false;
            var25.add(new ConfigManagerSettingUpdate(var9, INSTANCE.settingValue(var9)));
        }

        List var1 = (List) var5;
        Iterable var31 = (Iterable) ModuleManager.INSTANCE.getModules();
        boolean var32 = false;
        Iterable var33 = var31;
        Collection var34 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var31, 10)));
        boolean var35 = false;

        for (Object var37 : var33) {
            ClientModule var38 = (ClientModule) var37;
            Collection var40 = var34;
            boolean var11 = false;
            Integer var10001 = var38.getKey();
            Boolean var10002 = var38.isPreferredEnabled();
            Iterable var12 = (Iterable) var38.getSettings();
            Boolean var13 = var10002;
            Integer var14 = var10001;
            ClientModule var15 = var38;
            boolean var16 = false;
            Iterable var17 = var12;
            Collection var18 =
                    (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var12, 10)));
            boolean var19 = false;

            for (Object var21 : var17) {
                Setting var22 = (Setting) var21;
                Collection var23 = var18;
                boolean var24 = false;
                var23.add(new ConfigManagerSettingUpdate(var22, INSTANCE.settingValue(var22)));
            }

            List var39 = (List) var18;
            List var26 = var39;
            Boolean var27 = var13;
            Integer var28 = var14;
            ClientModule var29 = var15;
            var40.add(new ConfigManagerModuleUpdate(var29, var28, var27, var26));
        }

        List var30 = (List) var34;
        return new ConfigManagerRuntimeSnapshot(var1, var30);
    }

    @NotNull
    public final String hashCloudPayload(@NotNull JsonObject var1) {
        Intrinsics.checkNotNullParameter(var1, "payload");
        MessageDigest var10000 = rain$configIO$getDigest("SHA-256");
        byte[] var10001 = this.canonicalJson((JsonElement) var1).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(var10001, "getBytes(...)");
        byte[] var2 = var10000.digest(var10001);
        String var3 = HexFormat.of().formatHex(var2);
        Intrinsics.checkNotNullExpressionValue(var3, "formatHex(...)");
        return var3;
    }

    private static final CharSequence canonicalJson$lambda$0(Entry var0) {
        Intrinsics.checkNotNull(var0);
        String var1 = (String) var0.getKey();
        JsonElement var2 = (JsonElement) var0.getValue();
        String var10000 = gson.toJson(var1);
        ConfigManager var10001 = INSTANCE;
        Intrinsics.checkNotNull(var2);
        return (CharSequence) (var10000 + ":" + var10001.canonicalJson(var2));
    }

    private final void migrateLegacyConfigs() {
        if (!Intrinsics.areEqual(legacyConfigPath, configPath)
                && Files.isDirectory(legacyConfigPath, new LinkOption[0])) {
            BooleanRef var1 = new BooleanRef();
            var var2 = (AutoCloseable & Stream) rain$configIO$list(legacyConfigPath);
            Throwable var3 = null;

            try {
                Stream var4 = (Stream) var2;
                boolean var5 = false;
                var4.filter(
                                rain$config$filter(
                                        (Function1<Path, Boolean>)
                                                ConfigManager::migrateLegacyConfigs$lambda$0$0))
                        .forEach(
                                rain$config$consume(
                                        (Function1<Path, Unit>)
                                                (rain$configPath) ->
                                                        ConfigManager
                                                                .migrateLegacyConfigs$lambda$0$2(
                                                                        var1, rain$configPath)));
                Unit var10 = Unit.INSTANCE;
            } catch (Throwable var8) {
                var3 = var8;
                throw var8;
            } finally {
                AutoCloseableKt.closeFinally(var2, var3);
            }

            if (var1.element) {
                this.markVisibleConfigsDirty();
            }
        }
    }

    private final boolean parseBoolean(JsonElement var1) {
        JsonPrimitive var2 = this.requirePrimitive(var1);
        if (!var2.isBoolean()) {
            boolean var3 = false;
            String var4 = "Expected boolean value";
            throw new IllegalArgumentException(var4.toString());
        } else {
            return var2.getAsBoolean();
        }
    }

    public final boolean load(@NotNull String var1) {
        String name = var1.trim();
        if (!this.isValidName(name)) return false;
        ConfigManagerRuntimeSnapshot snapshot = this.captureRuntimeSnapshot();
        try {
            this.ensureConfigDirectory();
            String actual =
                    this.getConfigNames().stream()
                            .filter(n -> n.equalsIgnoreCase(name))
                            .findFirst()
                            .orElse(name);
            Path path = configPath.resolve(actual + ".json");
            if (!Files.isRegularFile(path)) return false;
            ConfigManagerParsedConfig parsed = this.parseConfig(path);
            this.applyConfig(parsed);
            activeConfigName = actual;
            activeCloudOrigin = parsed.getCloudOrigin();
            stateVersion++;
            if (!actual.equalsIgnoreCase(AUTO_LOAD_CONFIG)) this.setSelectedConfigName(actual);
            this.markVisibleConfigsDirty();
            return true;
        } catch (Exception error) {
            this.restoreRuntimeSnapshot(snapshot);
            logger.error("Cannot load config '{}'", name, error);
            return false;
        }
    }

    public final void setSelectedConfigName(@Nullable String var1) {
        String var10000;
        label43:
        {
            if (var1 != null) {
                String var3 = StringsKt.trim((CharSequence) var1).toString();
                if (var3 != null) {
                    String var5 = var3;
                    String var6 = var5;
                    boolean var7 = false;
                    String var4 = ((CharSequence) var6).length() > 0 ? var5 : null;
                    if (var4 != null) {
                        var6 = var4;
                        String var13 = var6;
                        boolean var8 = false;
                        var5 = this.isValidName(var13) ? var6 : null;
                        if (var5 != null) {
                            var6 = var5;
                            String var14 = var6;
                            var8 = false;
                            var10000 = !StringsKt.equals(var14, "AutoLoad", true) ? var6 : null;
                            break label43;
                        }
                    }
                }
            }

            var10000 = null;
        }

        String var2 = var10000;
        if (!Intrinsics.areEqual(selectedConfigName, var2)) {
            selectedConfigName = var2;
            this.persistSelectedConfigName();
            int var9 = stateVersion++;
        }
    }

    private final float normalizeSlider(SliderSetting var1, float var2) {
        float var3 = RangesKt.coerceIn(var2, var1.getMin(), var1.getMax());
        if (var1.getStep() > 0.0F) {
            float var4 = (float) Math.rint((var3 - var1.getMin()) / var1.getStep());
            var3 =
                    RangesKt.coerceIn(
                            var1.getMin() + var4 * var1.getStep(), var1.getMin(), var1.getMax());
        }

        return var3;
    }

    private final ConfigManagerModuleUpdate parseModule(
            ClientModule var1, JsonObject var2, int var3) {
        Integer var4 =
                (Integer)
                        this.parseOptionalValue(
                                var1.getConfigKey(),
                                "key",
                                this.findElement(var2, "key"),
                                new ConfigManagerParseIntAdapter(this));
        Boolean var5 =
                (Boolean)
                        this.parseOptionalValue(
                                var1.getConfigKey(),
                                "enabled",
                                this.findElement(var2, "enabled"),
                                new ConfigManagerParseBooleanAdapter(this));
        JsonObject var7 = this.readObject(var2, "Settings");
        List var10000;
        if (var7 != null) {
            JsonObject var8 = var7;
            boolean var9 = false;
            var10000 = INSTANCE.parseSettings(var1.getSettings(), var8, var3, var1);
        } else {
            var10000 = null;
        }

        if (var10000 == null) {
            var10000 = CollectionsKt.emptyList();
        }

        List var6 = var10000;
        return new ConfigManagerModuleUpdate(var1, var4, var5, var6);
    }

    public final boolean canCreateFromCurrent() {
        return activeCloudOrigin != null ? activeCloudOrigin.getOwned() : true;
    }

    private final JsonObject serializeConfig(String var1, CloudConfigOrigin var2) {
        JsonObject var3 = new JsonObject();
        Iterable var4 = (Iterable) ModuleManager.INSTANCE.getModules();
        boolean var5 = false;

        for (Object var7 : var4) {
            ClientModule var8 = (ClientModule) var7;
            boolean var9 = false;
            var3.add(INSTANCE.moduleConfigKey(var8), (JsonElement) INSTANCE.serializeModule(var8));
        }

        var3.add(
                "ClickGuiSettings",
                (JsonElement) this.serializeSettings(ClickGuiSettings.INSTANCE.getSettings()));
        JsonObject var10 = new JsonObject();
        JsonObject var11 = var10;
        boolean var12 = false;
        var11.addProperty("FormatVersion", (Number) 3);
        var11.addProperty("Author", var1);
        var11.add("Content", (JsonElement) var3);
        if (var2 != null) {
            var11.add("CloudOrigin", (JsonElement) INSTANCE.serializeCloudOrigin(var2));
        }

        return var10;
    }

    private static final ConfigEntry loadVisibleConfigs$lambda$5(Pair var0) {
        Intrinsics.checkNotNullParameter(var0, "<destruct>");
        String var1 = (String) var0.component1();
        Path var2 = (Path) var0.component2();
        ConfigManager var10003 = INSTANCE;
        Intrinsics.checkNotNull(var2);
        return new ConfigEntry(var1, var10003.readAuthor(var2), INSTANCE.readCloudOrigin(var2));
    }

    @Nullable
    public final CloudConfigOrigin getCloudOrigin(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        if (!this.isValidName(var1)) {
            return null;
        }

        Path var10001 = configPath.resolve(var1 + ".json");
        Intrinsics.checkNotNullExpressionValue(var10001, "resolve(...)");
        return this.readCloudOrigin(var10001);
    }

    public final boolean isCloudConfig(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        if (!this.isValidName(var1)) {
            return false;
        }

        Path var10001 = configPath.resolve(var1 + ".json");
        Intrinsics.checkNotNullExpressionValue(var10001, "resolve(...)");
        return this.readCloudOrigin(var10001) != null;
    }

    @Nullable
    public final CloudConfigOrigin findOwnedCloudOriginByName(@NotNull String var1) {
        boolean var11;

        Intrinsics.checkNotNullParameter(var1, "name");
        String var2 = StringsKt.trim((CharSequence) var1).toString();
        if (!this.isValidName(var2)) {
            return null;
        }

        this.ensureVisibleConfigsCache();
        Iterator var3 = ((Iterable) visibleConfigsCache).iterator();

        CloudConfigOrigin var13;
        while (true) {
            if (!var3.hasNext()) {
                var13 = null;
                break;
            }

            ConfigEntry var4 = (ConfigEntry) var3.next();
            boolean var5 = false;
            CloudConfigOrigin var6 = var4.getCloudOrigin();
            if (var6 != null) {
                CloudConfigOrigin var7;
                label35:
                {
                    var7 = var6;
                    CloudConfigOrigin var8 = var7;
                    boolean var9 = false;
                    if (var8.getOwned()) {
                        String var10000 = var8.getCloudName();
                        if (var10000 == null) {
                            var10000 = var4.getName();
                        }

                        if (StringsKt.equals(var10000, var2, true)) {
                            var11 = true;
                            break label35;
                        }
                    }

                    var11 = false;
                }

                var13 = var11 ? var7 : null;
            } else {
                var13 = null;
            }

            CloudConfigOrigin var10 = var13;
            if (var10 != null) {
                var13 = var10;
                break;
            }
        }

        return var13;
    }

    private final void persistSelectedConfigName() {
        ConfigManager var1 = this;

        try {
            ConfigManager var6 = var1;
            boolean var3 = false;
            Files.createDirectories(selectedConfigPath.getParent());
            String var4 = selectedConfigName;
            Object var10000;
            if (var4 == null) {
                var10000 = Files.deleteIfExists(selectedConfigPath);
            } else {
                var6.writeAtomically(selectedConfigPath, var4);
                var10000 = Unit.INSTANCE;
            }

            Object var7 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var10000);
        } catch (Throwable var5) {
            Object var2 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var5));
        }
    }

    private final List<ConfigManagerSettingUpdate> parseSettings(
            List<? extends Setting<?>> var1, JsonObject var2, int var3, ClientModule var4) {
        java.lang.String var39;

        Iterable var5 = (Iterable) var1;
        boolean var6 = false;
        Iterable var7 = var5;
        Collection var8 = (Collection) (new ArrayList());
        boolean var9 = false;
        Iterable var10 = var7;
        boolean var11 = false;
        int var12 = 0;

        for (Object var14 : var10) {
            int var15 = var12++;
            if (var15 < 0) {
                CollectionsKt.throwIndexOverflow();
            }

            Object var16 = var14;
            int var17 = var15;
            boolean var18 = false;
            Setting var19 = (Setting) var16;
            int var20 = var17;
            boolean var21 = false;
            JsonElement var36 = INSTANCE.findSettingElement(var1, var19, var20, var2, var3, var4);
            ConfigManagerSettingUpdate var37;
            if (var36 == null) {
                var37 = null;
            } else {
                JsonElement var22 = var36;
                ConfigManager var23 = INSTANCE;

                ConfigManager var24;
                Object recoveredResult_1119;
                try {
                    var24 = var23;
                    boolean var25 = false;
                    recoveredResult_1119 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    new ConfigManagerSettingUpdate(
                                            var19, var24.parseSettingValue(var19, var22, var3)));
                } catch (Throwable var30) {
                    recoveredResult_1119 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var30));
                }

                Object var31 = recoveredResult_1119;
                Throwable var38 =
                        InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                var31);
                if (var38 != null) {
                    Throwable var35;
                    label46:
                    {
                        Throwable var34 = var38;
                        var35 = var34;
                        boolean var26 = false;
                        if (var4 != null) {
                            var39 = var4.getConfigKey();
                            if (var39 != null) {
                                break label46;
                            }
                        }

                        var39 = "ClickGuiSettings";
                    }

                    String var27 = var39;
                    logger.warn(
                            "Ignoring invalid config value '"
                                    + var27
                                    + "."
                                    + var19.getConfigKey()
                                    + "': "
                                    + var35.getMessage());
                }

                var31 = var31;
                var37 =
                        (ConfigManagerSettingUpdate)
                                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var31)
                                        ? null
                                        : var31);
            }

            if (var37 != null) {
                ConfigManagerSettingUpdate var28 = var37;
                boolean var29 = false;
                var8.add(var28);
            }
        }

        return (List<ConfigManagerSettingUpdate>) var8;
    }

    private final void migrateLoadedConfig(Path var1, ConfigManagerParsedConfig var2) {
        if (var2.getFormatVersion() < 3 && var2.getCloudOrigin() == null) {
            ConfigManager var3 = this;

            ConfigManager var4;
            Object recoveredResult_1170;
            try {
                var4 = var3;
                boolean var5 = false;
                Path var6 =
                        var1.resolveSibling(
                                var1.getFileName()
                                        + ".format-v"
                                        + var2.getFormatVersion()
                                        + ".bak");
                if (!Files.exists(var6, new LinkOption[0])) {
                    CopyOption[] var7 = new CopyOption[] {StandardCopyOption.COPY_ATTRIBUTES};
                    Files.copy(var1, var6, var7);
                }

                String var10002 =
                        gson.toJson(
                                (JsonElement)
                                        var4.serializeConfig(
                                                var2.getAuthor(), var2.getCloudOrigin()));
                Intrinsics.checkNotNullExpressionValue(var10002, "toJson(...)");
                var4.writeAtomically(var1, var10002);
                logger.info(
                        "Migrated config '"
                                + var1.getFileName()
                                + "' from format "
                                + var2.getFormatVersion()
                                + " to 3; backup: '"
                                + var6.getFileName()
                                + "'");
                recoveredResult_1170 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Unit.INSTANCE);
            } catch (Throwable var8) {
                recoveredResult_1170 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var8));
            }

            Object var9 = recoveredResult_1170;
            Throwable var10000 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var9);
            if (var10000 != null) {
                Throwable var11 = var10000;
                Throwable var12 = var11;
                boolean var13 = false;
                logger.error("Failed to migrate config '" + var1.getFileName() + "'", var12);
            }
        }
    }

    public final boolean isImportedCloudConfig(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        CloudConfigOrigin var10000 = this.getCloudOrigin(var1);
        return var10000 != null ? !var10000.getOwned() : false;
    }

    private final JsonObject serializeModule(ClientModule var1) {
        JsonObject var2 = new JsonObject();
        var2.addProperty("enabled", var1.isPreferredEnabled());
        var2.addProperty("key", (Number) var1.getKey());
        var2.add("Settings", (JsonElement) this.serializeSettings(var1.getSettings()));
        return var2;
    }

    public final boolean setCloudConfigShared(@NotNull String var1, boolean var2) {
        Intrinsics.checkNotNullParameter(var1, "name");
        if (!this.isValidName(var1)) {
            return false;
        }

        Path var3 = configPath.resolve(var1 + ".json");
        if (!Files.isRegularFile(var3, new LinkOption[0])) {
            return false;
        }

        ConfigManager var4 = this;

        Object var5;
        try {
            label50:
            {
                var5 = var4;
                boolean var6 = false;
                Gson var10000 = gson;
                Intrinsics.checkNotNull(var3);
                JsonObject var20 =
                        (JsonObject)
                                var10000.fromJson(
                                        ((ConfigManager) var5).readConfigText(var3),
                                        JsonObject.class);
                if (var20 == null) {
                    throw new IllegalStateException("Config root is missing".toString());
                }

                JsonObject var7 = var20;
                CloudConfigOrigin var8 = ((ConfigManager) var5).readCloudOrigin(var7);
                if (var8 != null) {
                    CloudConfigOrigin var9 = var8;
                    CloudConfigOrigin var10 = var9;
                    boolean var11 = false;
                    CloudConfigOrigin var12 = var10.getOwned() ? var9 : null;
                    if (var12 != null) {
                        CloudConfigOrigin var13 = var12;
                        if (var13.getShared() != var2) {
                            var7.add(
                                    "CloudOrigin",
                                    (JsonElement)
                                            ((ConfigManager) var5)
                                                    .serializeCloudOrigin(
                                                            CloudConfigOrigin.copy$default(
                                                                    var13, null, null, null, 0L,
                                                                    false, 0, null, var2, false,
                                                                    383, null)));
                            String var10002 = gson.toJson((JsonElement) var7);
                            Intrinsics.checkNotNullExpressionValue(var10002, "toJson(...)");
                            ((ConfigManager) var5).writeAtomically(var3, var10002);
                            ((ConfigManager) var5).markVisibleConfigsDirty();
                        }

                        var5 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        Unit.INSTANCE);
                        break label50;
                    }
                }

                throw new IllegalStateException("Owned cloud origin is missing".toString());
            }
        } catch (Throwable var14) {
            var5 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var14));
        }

        Object var15 = var5;
        Throwable var21 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var15);
        if (var21 != null) {
            Throwable var17 = var21;
            Throwable var18 = var17;
            boolean var19 = false;
            logger.error("Failed to update shared state for '" + var1 + "'", var18);
        }

        return InlineResult.isSuccess_impl /* $VF was: isSuccess-impl */(var15);
    }

    private final void validateConfigKeys() {
        this.validateSettingKeys("ClickGuiSettings", ClickGuiSettings.INSTANCE.getSettings());
        HashSet var1 = new HashSet();
        Iterable var2 = (Iterable) ModuleManager.INSTANCE.getModules();
        boolean var3 = false;

        for (Object var5 : var2) {
            ClientModule var6 = (ClientModule) var5;
            boolean var7 = false;
            String var8 = INSTANCE.moduleConfigKey(var6);
            String var10001 = var8.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
            if (!var1.add(var10001)) {
                boolean var9 = false;
                String var10 = "Duplicate module config key: " + var8;
                throw new IllegalArgumentException(var10.toString());
            }

            INSTANCE.validateSettingKeys(var8, var6.getSettings());
        }
    }

    @NotNull
    public final ConfigManagerCreateResult create(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        String var2 = StringsKt.trim((CharSequence) var1).toString();
        if (this.isValidName(var2) && !StringsKt.equals(var2, "AutoLoad", true)) {
            Iterable var3 = (Iterable) this.getConfigNames();
            boolean var4 = false;
            boolean var10000;
            if (var3 instanceof Collection && ((Collection) var3).isEmpty()) {
                var10000 = false;
            } else {
                Iterator var5 = var3.iterator();

                while (true) {
                    if (!var5.hasNext()) {
                        var10000 = false;
                        break;
                    }

                    Object var6 = var5.next();
                    String var7 = (String) var6;
                    boolean var8 = false;
                    if (StringsKt.equals(var7, var2, true)) {
                        var10000 = true;
                        break;
                    }
                }
            }

            if (var10000) {
                return ConfigManagerCreateResult.ALREADY_EXISTS;
            }

            if (!this.canCreateFromCurrent()) {
                return ConfigManagerCreateResult.CLOUD_SOURCE;
            }

            if (!this.save(var2)) {
                return ConfigManagerCreateResult.SAVE_FAILED;
            }

            activeConfigName = var2;
            activeCloudOrigin = null;
            this.setSelectedConfigName(var2);
            this.refreshVisibleConfigsNow();
            return ConfigManagerCreateResult.CREATED;
        } else {
            return ConfigManagerCreateResult.INVALID_NAME;
        }
    }

    @NotNull
    public final String getAuthor(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        if (!this.isValidName(var1)) {
            return "Unknown";
        }

        Path var2 = configPath.resolve(var1 + ".json");
        if (!Files.exists(var2, new LinkOption[0])) {
            return "Unknown";
        }

        Intrinsics.checkNotNull(var2);
        return this.readAuthor(var2);
    }

    public final boolean isCloudConfigActive() {
        return activeCloudOrigin != null;
    }

    @Nullable
    public final String syncReceivedCloudConfig(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull JsonObject var5) {
        kotakbaz.rain.social.cloud.CloudConfigOrigin var49;
        com.google.gson.JsonObject var55;

        java.lang.String var81;
        java.lang.String var82;
        java.lang.String var84;

        Intrinsics.checkNotNullParameter(var1, "preferredName");
        Intrinsics.checkNotNullParameter(var2, "ownerName");
        Intrinsics.checkNotNullParameter(var3, "configId");
        Intrinsics.checkNotNullParameter(var4, "contentHash");
        Intrinsics.checkNotNullParameter(var5, "payload");
        if (!StringsKt.isBlank((CharSequence) var3) && this.verifyCloudPayloadHash(var5, var4)) {
            ConfigManager var6 = this;

            Object var7;
            try {
                var7 = var6;
                boolean var8 = false;
                if (var5.has("CloudOrigin")) {
                    boolean var51 = false;
                    String var52 = "Cloud payload already has provenance";
                    throw new IllegalArgumentException(var52.toString());
                }

                ((ConfigManager) var7).parseConfigRoot(var5);
                ((ConfigManager) var7).ensureConfigDirectory();
                ((ConfigManager) var7).refreshVisibleConfigsNow();
                Iterable var9 = (Iterable) visibleConfigsCache;
                boolean var10 = false;

                Object var79;
                label160:
                {
                    for (Object var12 : var9) {
                        ConfigEntry var13 = (ConfigEntry) var12;
                        boolean var14 = false;
                        CloudConfigOrigin var10000 = var13.getCloudOrigin();
                        if ((var10000 != null ? !var10000.getOwned() : false)
                                && Intrinsics.areEqual(
                                        var13.getCloudOrigin().getConfigId(), var3)) {
                            var79 = var12;
                            break label160;
                        }
                    }

                    var79 = null;
                }

                label172:
                {
                    ConfigEntry var15 = (ConfigEntry) var79;
                    if (var15 != null) {
                        CloudConfigOrigin var80 = var15.getCloudOrigin();
                        Intrinsics.checkNotNull(var80);
                        CloudConfigOrigin var48 = var80;
                        String var53 = ((ConfigManager) var7).cloudPayloadHash(var15.getName());
                        boolean var56 =
                                var53 != null
                                        && !Intrinsics.areEqual(var53, var48.getContentHash());
                        if (var56) {
                            if (!var48.getAccountSynced()) {
                                Path var63 = configPath.resolve(var15.getName() + ".json");
                                Gson var85 = gson;
                                Intrinsics.checkNotNull(var63);
                                JsonObject var86 =
                                        (JsonObject)
                                                var85.fromJson(
                                                        ((ConfigManager) var7)
                                                                .readConfigText(var63),
                                                        JsonObject.class);
                                if (var86 == null) {
                                    throw new IllegalStateException(
                                            "Config root is missing".toString());
                                }

                                JsonObject var68 = var86;
                                var68.add(
                                        "CloudOrigin",
                                        (JsonElement)
                                                ((ConfigManager) var7)
                                                        .serializeCloudOrigin(
                                                                CloudConfigOrigin.copy$default(
                                                                        var48, null, null, null, 0L,
                                                                        false, 0, null, false, true,
                                                                        255, null)));
                                String var89 = gson.toJson((JsonElement) var68);
                                Intrinsics.checkNotNullExpressionValue(var89, "toJson(...)");
                                ((ConfigManager) var7).writeAtomically(var63, var89);
                                ((ConfigManager) var7).markVisibleConfigsDirty();
                            }

                            var84 = var15.getName();
                            break label172;
                        }
                    }

                    long var91;
                    String var10001;
                    String var10002;
                    label138:
                    {
                        var81 = var3;
                        var10001 = StringsKt.take(var2, 64);
                        var10002 = var4;
                        if (var15 != null) {
                            CloudConfigOrigin var10003 = var15.getCloudOrigin();
                            if (var10003 != null) {
                                Long var69 = var10003.getImportedAt();
                                long var16 = ((Number) var69).longValue();
                                String var18 = var4;
                                String var19 = var10001;
                                String var20 = var3;
                                boolean var21 = false;
                                boolean var22 = var16 > 0L;
                                var81 = var20;
                                var10001 = var19;
                                var10002 = var18;
                                Long var90 = var22 ? var69 : null;
                                if ((var22 ? var69 : null) != null) {
                                    var91 = var90;
                                    break label138;
                                }
                            }
                        }

                        var91 = Instant.now().toEpochMilli();
                    }

                    boolean var10004;
                    byte var10005;
                    String var10006;
                    label131:
                    {
                        var10004 = false;
                        var10005 = 0;
                        if (var15 != null) {
                            CloudConfigOrigin var54 = var15.getCloudOrigin();
                            if (var54 != null) {
                                String var57 = var54.getCloudName();
                                if (var57 != null) {
                                    String var64 = var57;
                                    String var70 = var64;
                                    byte var23 = 0;
                                    boolean var24 = false;
                                    long var25 = var91;
                                    String var74 = var10002;
                                    String var75 = var10001;
                                    String var76 = var81;
                                    boolean var27 = false;
                                    boolean var28 = !StringsKt.isBlank((CharSequence) var70);
                                    var81 = var76;
                                    var10001 = var75;
                                    var10002 = var74;
                                    var91 = var25;
                                    var10004 = var24;
                                    var10005 = var23;
                                    String var60 = var28 ? var64 : null;
                                    if (var60 != null) {
                                        var10006 = var60;
                                        break label131;
                                    }
                                }
                            }
                        }

                        var10006 = var1;
                    }

                    label123:
                    {
                        Object var29 = null;
                        short var30 = 128;
                        boolean var31 = true;
                        boolean var32 = false;
                        String var33 = var10006;
                        byte var34 = var10005;
                        boolean var35 = var10004;
                        long var36 = var91;
                        String var38 = var10002;
                        String var39 = var10001;
                        String var40 = var81;
                        var49 =
                                new CloudConfigOrigin(
                                        var40,
                                        var39,
                                        var38,
                                        var36,
                                        var35,
                                        var34,
                                        var33,
                                        var32,
                                        var31,
                                        var30,
                                        (DefaultConstructorMarker) var29);
                        JsonObject var58 = var5.deepCopy();
                        JsonObject var61 = var58;
                        boolean var65 = false;
                        var61.add(
                                "CloudOrigin",
                                (JsonElement) ((ConfigManager) var7).serializeCloudOrigin(var49));
                        var55 = var58;
                        if (var15 != null) {
                            var82 = var15.getName();
                            if (var82 != null) {
                                break label123;
                            }
                        }

                        var82 = ((ConfigManager) var7).availableCloudConfigName(var1);
                    }

                    String var59 = var82;
                    Path var62 = configPath.resolve(var59 + ".json");
                    Intrinsics.checkNotNull(var62);
                    var10002 = gson.toJson((JsonElement) var55);
                    Intrinsics.checkNotNullExpressionValue(var10002, "toJson(...)");
                    ((ConfigManager) var7).writeAtomically(var62, var10002);
                    ConfigManager var66 = (ConfigManager) var7;

                    Object var71;
                    try {
                        var71 = var66;
                        boolean var77 = false;
                        var71 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        ((ConfigManager) var71).parseConfig(var62));
                    } catch (Throwable var41) {
                        var71 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        ResultKt.createFailure(var41));
                    }

                    Object var67 = var71;
                    Throwable var83 =
                            InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                    var67);
                    if (var83 != null) {
                        Throwable var73 = var83;
                        boolean var78 = false;
                        if (var15 == null) {
                            Files.deleteIfExists(var62);
                        }

                        throw var73;
                    }

                    if (StringsKt.equals(activeConfigName, var59, true)) {
                        activeCloudOrigin = var49;
                    }

                    ((ConfigManager) var7).markVisibleConfigsDirty();
                    var84 = var59;
                }

                var7 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var84);
            } catch (Throwable var42) {
                var7 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var42));
            }

            Object var43 = var7;
            Throwable var87 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var43);
            if (var87 != null) {
                Throwable var46 = var87;
                Throwable var47 = var46;
                boolean var50 = false;
                logger.error("Failed to synchronize received cloud config '" + var1 + "'", var47);
            }

            var43 = var43;
            return (String)
                    (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var43)
                            ? null
                            : var43);
        } else {
            return null;
        }
    }

    @Nullable
    public final JsonObject exportCloudPayload(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        if (this.isValidName(var1) && !StringsKt.equals(var1, "AutoLoad", true)) {
            Path var2 = configPath.resolve(var1 + ".json");
            if (!Files.isRegularFile(var2, new LinkOption[0])) {
                return null;
            }

            ConfigManager var3 = this;

            ConfigManager var4;
            Object recoveredResult_1625;
            try {
                var4 = var3;
                boolean var5 = false;
                Intrinsics.checkNotNull(var2);
                recoveredResult_1625 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                var4.cloudCompatiblePayload(var2, true));
            } catch (Throwable var7) {
                recoveredResult_1625 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var7));
            }

            Object var8 = recoveredResult_1625;
            Throwable var10000 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var8);
            if (var10000 != null) {
                Throwable var11 = var10000;
                Throwable var12 = var11;
                boolean var6 = false;
                logger.warn("Config '" + var1 + "' cannot be exported to cloud", var12);
            }

            var8 = var8;
            return (JsonObject)
                    (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var8) ? null : var8);
        } else {
            return null;
        }
    }

    public final int getStateVersion() {
        return stateVersion;
    }

    private final <T> T parseOptionalValue(
            String var1,
            String var2,
            JsonElement var3,
            Function1<? super JsonElement, ? extends T> var4) {
        if (var3 == null) {
            return null;
        }

        ConfigManager var5 = this;

        Object var6;
        try {
            var6 = var5;
            boolean var7 = false;
            var6 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var4.invoke(var3));
        } catch (Throwable var9) {
            var6 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var9));
        }

        Object var10 = var6;
        Throwable var10000 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var10);
        if (var10000 != null) {
            var6 = var10000;
            Throwable var14 = (Throwable) var6;
            boolean var8 = false;
            logger.warn(
                    "Ignoring invalid config value '"
                            + var1
                            + "."
                            + var2
                            + "': "
                            + var14.getMessage());
        }

        var10 = var10;
        return (T)
                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var10) ? null : var10);
    }

    private final List<ConfigManagerSettingUpdate> parseClickGuiSettings(
            JsonObject var1, int var2) {
        SliderSetting var3 = ClickGuiSettings.INSTANCE.getBackgroundTransparencySetting();
        Iterable var4 = (Iterable) var3.acceptedConfigKeys();
        boolean var5 = false;
        boolean var10000;
        if (var4 instanceof Collection && ((Collection) var4).isEmpty()) {
            var10000 = false;
        } else {
            label49:
            {
                for (Object var7 : var4) {
                    String var8 = (String) var7;
                    boolean var9 = false;
                    if (INSTANCE.findElement(var1, var8) != null) {
                        var10000 = true;
                        break label49;
                    }
                }

                var10000 = false;
            }
        }

        if (var10000) {
            return this.parseSettings(ClickGuiSettings.INSTANCE.getSettings(), var1, var2, null);
        }

        Float var10 =
                (Float)
                        this.parseOptionalValue(
                                "ClickGuiSettings",
                                "hudTransparency",
                                this.findElement(var1, "hudTransparency"),
                                new ConfigManagerParseFloatAdapter(this));
        Float var11 =
                (Float)
                        this.parseOptionalValue(
                                "ClickGuiSettings",
                                "guiTransparency",
                                this.findElement(var1, "guiTransparency"),
                                new ConfigManagerParseFloatAdapter(this));
        JsonObject var16;
        if (var10 == null && var11 == null) {
            var16 = var1;
        } else {
            JsonObject var13 = var1.deepCopy();
            JsonObject var14 = var13;
            boolean var15 = false;
            var14.addProperty(
                    var3.getConfigKey(),
                    (Number)
                            ClickGuiSettings.INSTANCE.backgroundTransparencyFromLegacy$rain_visuals(
                                    var10, var11));
            var16 = var13;
        }

        JsonObject var12 = var16;
        List var10001 = ClickGuiSettings.INSTANCE.getSettings();
        Intrinsics.checkNotNull(var12);
        return this.parseSettings(var10001, var12, var2, null);
    }

    private static final boolean migrateLegacyConfigs$lambda$0$0(Path var0) {
        return Files.isRegularFile(var0, new LinkOption[0])
                && KotlinDefaults.endsWith$default(
                        var0.getFileName().toString(), ".json", false, 2, null);
    }

    public final boolean isValidName(@NotNull String var1) {
        boolean var8;

        Intrinsics.checkNotNullParameter(var1, "name");
        if (StringsKt.isBlank((CharSequence) var1)) {
            return false;
        }

        if (var1.length() > 64) {
            return false;
        }

        if (!Intrinsics.areEqual(var1, StringsKt.trim((CharSequence) var1).toString())) {
            return false;
        }

        if (!Intrinsics.areEqual(var1, ".") && !Intrinsics.areEqual(var1, "..")) {
            if (!KotlinDefaults.endsWith$default((CharSequence) var1, '.', false, 2, null)
                    && !KotlinDefaults.endsWith$default((CharSequence) var1, ' ', false, 2, null)) {
                Set var10000 = reservedWindowsNames;
                String var10001 =
                        KotlinDefaults.substringBefore$default(var1, '.', null, 2, null)
                                .toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(var10001, "toUpperCase(...)");
                if (var10000.contains(var10001)) {
                    return false;
                }

                CharSequence var2 = (CharSequence) var1;
                boolean var3 = false;
                int var4 = 0;

                while (true) {
                    if (var4 >= var2.length()) {
                        var8 = true;
                        break;
                    }

                    char var5 = var2.charAt(var4);
                    char var6 = var5;
                    boolean var7 = false;
                    if (KotlinDefaults.contains$default(
                                    (CharSequence) "\\/:*?\"<>|", var6, false, 2, null)
                            || var6 < ' ') {
                        var8 = false;
                        break;
                    }

                    var4++;
                }

                return var8;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public final boolean canCreate(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        String var2 = StringsKt.trim((CharSequence) var1).toString();
        if (this.isValidName(var2) && !StringsKt.equals(var2, "AutoLoad", true)) {
            Iterable var3 = (Iterable) this.getConfigNames();
            boolean var4 = false;
            boolean var10000;
            if (var3 instanceof Collection && ((Collection) var3).isEmpty()) {
                var10000 = true;
            } else {
                Iterator var5 = var3.iterator();

                while (true) {
                    if (!var5.hasNext()) {
                        var10000 = true;
                        break;
                    }

                    Object var6 = var5.next();
                    String var7 = (String) var6;
                    boolean var8 = false;
                    if (StringsKt.equals(var7, var2, true)) {
                        var10000 = false;
                        break;
                    }
                }
            }

            return var10000;
        } else {
            return false;
        }
    }

    private ConfigManager() {}

    private final String moduleConfigKey(ClientModule var1) {
        return var1.getConfigKey();
    }

    private final void restoreMisplacedInternalFiles() {
        String[] var1 =
                new String[] {
                    "drags.json",
                    "way.json",
                    "cloud_identity.json",
                    "main_menu.json",
                    "emote_wheel.json",
                    "menu_hints.json"
                };
        Iterable var7 = (Iterable) CollectionsKt.listOf(var1);
        boolean var2 = false;

        for (Object var4 : var7) {
            String var5 = (String) var4;
            boolean var6 = false;
            this.restoreMisplacedInternalFile(var5);
        }
    }

    private final int legacySettingIndex(ClientModule var1, int var2, JsonObject var3) {
        String var10000;
        if (var1 != null) {
            ClientModule var5 = var1;
            boolean var6 = false;
            var10000 = this.moduleConfigKey(var5);
        } else {
            var10000 = null;
        }

        boolean var4 =
                Intrinsics.areEqual(var10000, "RenderTweaksModule")
                        && var1.getSettings().size() == 8
                        && var3.has(this.settingConfigKey(8))
                        && !var3.has(this.settingConfigKey(9));
        return var4 && var2 >= 2 ? var2 + 1 : var2;
    }

    private final void restoreModuleSnapshot(ConfigManagerModuleUpdate var1) {
        ConfigManager var2 = this;

        try {
            Object var16 = var2;
            boolean var4 = false;
            ClientModule var10000 = var1.getModule();
            Integer var10001 = var1.getKey();
            if (var10001 == null) {
                String var25 = "Required value was null.";
                throw new IllegalArgumentException(var25.toString());
            }

            var10000.setKey(((Number) var10001).intValue());
            var16 = InlineResult.constructor_impl /* $VF was: constructor-impl */(Unit.INSTANCE);
        } catch (Throwable var13) {
            Object var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var13));
        }

        Iterable var14 = (Iterable) var1.getSettings();
        Object var18 = false;

        for (Object var5 : var14) {
            ConfigManagerSettingUpdate var6 = (ConfigManagerSettingUpdate) var5;
            boolean var7 = false;
            ConfigManager var8 = INSTANCE;

            try {
                ConfigManager var26 = var8;
                boolean var10 = false;
                var26.applySettingUpdate(var6);
                Object var27 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Unit.INSTANCE);
            } catch (Throwable var12) {
                Object var9 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var12));
            }
        }

        var2 = this;

        try {
            ConfigManager var20 = var2;
            boolean var23 = false;
            ClientModule var28 = var1.getModule();
            Boolean var29 = var1.getEnabled();
            if (var29 == null) {
                String var24 = "Required value was null.";
                throw new IllegalArgumentException(var24.toString());
            }

            var28.setEnabled(var29);
            var18 = InlineResult.constructor_impl /* $VF was: constructor-impl */(Unit.INSTANCE);
        } catch (Throwable var11) {
            var18 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var11));
        }
    }

    private static final boolean loadVisibleConfigs$lambda$0(File var0, String var1) {
        Intrinsics.checkNotNull(var1);
        return KotlinDefaults.endsWith$default(var1, ".json", false, 2, null);
    }

    private final int parseInt(JsonElement var1) {
        JsonPrimitive var2 = this.requirePrimitive(var1);
        if (!var2.isNumber()) {
            boolean var3 = false;
            String var4 = "Expected integer value";
            throw new IllegalArgumentException(var4.toString());
        } else {
            String var10000 = var2.getAsString();
            Intrinsics.checkNotNullExpressionValue(var10000, "getAsString(...)");
            Integer var5 = StringsKt.toIntOrNull(var10000);
            if (var5 != null) {
                return var5;
            } else {
                throw new IllegalStateException(
                        ("Invalid integer value: " + var2.getAsString()).toString());
            }
        }
    }

    private final JsonObject findClickGuiSettings(JsonObject var1) {
        JsonObject var10000 = this.readObject(var1, "ClickGuiSettings");
        if (var10000 != null) {
            JsonObject var7 = var10000;
            boolean var9 = false;
            return var7;
        }

        var10000 = this.readObject(var1, "ClickGuiModule");
        if (var10000 != null) {
            JsonObject var2 = var10000;
            boolean var3 = false;
            var10000 = INSTANCE.readObject(var2, "Settings");
            if (var10000 != null) {
                JsonObject var4 = var10000;
                boolean var5 = false;
                return var4;
            }
        }

        var10000 = this.readObject(var1, "ClickGui");
        if (var10000 != null) {
            JsonObject var6 = var10000;
            boolean var8 = false;
            var10000 = INSTANCE.readObject(var6, "Settings");
            if (var10000 != null) {
                JsonObject var10 = var10000;
                boolean var11 = false;
                return var10;
            }
        }

        return null;
    }

    private final void writeAtomically(Path var1, String var2) {
        rain$configIO$createDirectories(var1.getParent());
        Path var3 =
                rain$configIO$createTempFile(var1.getParent(), var1.getFileName() + ".", ".tmp");

        try {
            CharSequence var10001 = (CharSequence) var2;
            OpenOption[] var4 =
                    new OpenOption[] {
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE
                    };
            rain$configIO$writeString(var3, var10001, var4);

            try {
                CopyOption[] var12 =
                        new CopyOption[] {
                            StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING
                        };
                Path var13 = rain$configIO$moveAtomic(var3, var1, var12);
            } catch (AtomicMoveNotSupportedException var9) {
                CopyOption[] var6 = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                Path var11 = rain$configIO$move(var3, var1, var6);
            }
        } finally {
            rain$configIO$deleteIfExists(var3);
        }
    }

    @Nullable
    public final String importCloudConfig(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull JsonObject var5) {
        Intrinsics.checkNotNullParameter(var1, "preferredName");
        Intrinsics.checkNotNullParameter(var2, "ownerName");
        Intrinsics.checkNotNullParameter(var3, "configId");
        Intrinsics.checkNotNullParameter(var4, "contentHash");
        Intrinsics.checkNotNullParameter(var5, "payload");
        if (!StringsKt.isBlank((CharSequence) var3) && this.verifyCloudPayloadHash(var5, var4)) {
            ConfigManager var6 = this;

            Object var7;
            try {
                var7 = var6;
                boolean var8 = false;
                if (var5.has("CloudOrigin")) {
                    boolean var24 = false;
                    String var25 = "Cloud payload already has provenance";
                    throw new IllegalArgumentException(var25.toString());
                }

                ((ConfigManager) var7).parseConfigRoot(var5);
                ((ConfigManager) var7).ensureConfigDirectory();
                CloudConfigOrigin var10 =
                        new CloudConfigOrigin(
                                var3,
                                StringsKt.take(var2, 64),
                                var4,
                                Instant.now().toEpochMilli(),
                                false,
                                0,
                                var1,
                                false,
                                true,
                                128,
                                null);
                JsonObject var11 = var5.deepCopy();
                JsonObject var12 = var11;
                boolean var13 = false;
                var12.add(
                        "CloudOrigin",
                        (JsonElement) ((ConfigManager) var7).serializeCloudOrigin(var10));
                JsonObject var9 = var11;
                String var26 = ((ConfigManager) var7).availableCloudConfigName(var1);
                Path var27 = configPath.resolve(var26 + ".json");
                Intrinsics.checkNotNull(var27);
                String var10002 = gson.toJson((JsonElement) var9);
                Intrinsics.checkNotNullExpressionValue(var10002, "toJson(...)");
                ((ConfigManager) var7).writeAtomically(var27, var10002);
                ConfigManager var28 = (ConfigManager) var7;

                Object var14;
                try {
                    var14 = var28;
                    boolean var15 = false;
                    var14 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ((ConfigManager) var14).parseConfig(var27));
                } catch (Throwable var16) {
                    var14 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var16));
                }

                Object var29 = var14;
                Throwable var10000 =
                        InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                var29);
                if (var10000 != null) {
                    Throwable var31 = var10000;
                    boolean var32 = false;
                    Files.deleteIfExists(var27);
                    throw var31;
                }

                ((ConfigManager) var7).markVisibleConfigsDirty();
                var7 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var26);
            } catch (Throwable var17) {
                var7 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var17));
            }

            Object var18 = var7;
            Throwable var33 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var18);
            if (var33 != null) {
                Throwable var21 = var33;
                Throwable var22 = var21;
                boolean var23 = false;
                logger.error("Failed to import cloud config '" + var1 + "'", var22);
            }

            var18 = var18;
            return (String)
                    (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var18)
                            ? null
                            : var18);
        } else {
            return null;
        }
    }

    private final JsonElement findElement(JsonObject var1, String var2) {
        java.lang.Object var14;

        JsonElement var3 = var1.get(var2);
        if (var3 != null) {
            JsonElement var12 = var3;
            boolean var13 = false;
            return var12;
        }

        Set var10000 = var1.entrySet();
        Intrinsics.checkNotNullExpressionValue(var10000, "entrySet(...)");
        Iterable var4 = (Iterable) var10000;
        boolean var5 = false;
        Iterator var6 = var4.iterator();

        while (true) {
            if (var6.hasNext()) {
                Object var7 = var6.next();
                Entry var8 = (Entry) var7;
                boolean var9 = false;
                Intrinsics.checkNotNull(var8);
                String var10 = (String) var8.getKey();
                if (!StringsKt.equals(var10, var2, true)) {
                    continue;
                }

                var14 = var7;
                break;
            }

            var14 = null;
            break;
        }

        Entry var11 = (Entry) var14;
        return var11 != null ? (JsonElement) var11.getValue() : null;
    }

    private static final void migrateLegacyConfigs$lambda$0$3(Function1 var0, Object var1) {
        var0.invoke(var1);
    }

    private static final boolean loadVisibleConfigs$lambda$1(File var0) {
        ConfigManager var10000 = INSTANCE;
        String var10001 = var0.getName();
        Intrinsics.checkNotNullExpressionValue(var10001, "getName(...)");
        return var10000.isInternalConfigFile(var10001);
    }

    private final JsonObject cloudCompatiblePayload(Path var1, boolean var2) {
        this.validateConfigKeys();
        JsonObject var10000 =
                (JsonObject) gson.fromJson(this.readConfigText(var1), JsonObject.class);
        if (var10000 == null) {
            throw new IllegalStateException("Config root is missing".toString());
        } else {
            JsonObject var3 = var10000;
            CloudConfigOrigin var4 = this.readCloudOrigin(var3);
            if (var2 && var4 != null && !var4.getOwned()) {
                boolean var6 = false;
                String var10 = "Imported cloud configs cannot be shared";
                throw new IllegalArgumentException(var10.toString());
            } else {
                ConfigManagerParsedConfig var5 = this.parseConfigRoot(var3);
                if (var5.getFormatVersion() <= 2) {
                    JsonObject var7 = var3.deepCopy();
                    JsonObject var8 = var7;
                    boolean var9 = false;
                    var8.remove("CloudOrigin");
                    Intrinsics.checkNotNullExpressionValue(var7, "also(...)");
                    return var7;
                } else {
                    return this.serializeCloudCompatibleConfig(var5);
                }
            }
        }
    }

    public final boolean markOwnedCloudConfig(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            int var5,
            @NotNull String var6,
            @Nullable Boolean var7) {
        java.lang.Object var72;
        org.slf4j.Logger var77;
        java.lang.Long var81;

        int var74;
        java.lang.String var75;

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "configId");
        Intrinsics.checkNotNullParameter(var3, "ownerName");
        Intrinsics.checkNotNullParameter(var4, "contentHash");
        Intrinsics.checkNotNullParameter(var6, "cloudName");
        if (this.isValidName(var1) && !StringsKt.isBlank((CharSequence) var2)) {
            CharSequence var8 = (CharSequence) var4;
            if (new Regex("^[0-9a-f]{64}$").matches(var8) && var5 >= 1) {
                Path var46 = configPath.resolve(var1 + ".json");
                if (!Files.isRegularFile(var46, new LinkOption[0])) {
                    return false;
                }

                ConfigManager var9 = this;

                Object var10;
                try {
                    var10 = var9;
                    boolean var11 = false;
                    Gson var10000 = gson;
                    Intrinsics.checkNotNull(var46);
                    JsonObject var70 =
                            (JsonObject)
                                    var10000.fromJson(
                                            ((ConfigManager) var10).readConfigText(var46),
                                            JsonObject.class);
                    if (var70 == null) {
                        throw new IllegalStateException("Config root is missing".toString());
                    }

                    JsonObject var12 = var70;
                    CloudConfigOrigin var13 = ((ConfigManager) var10).readCloudOrigin(var12);
                    if (var13 != null && !var13.getOwned()) {
                        boolean var54 = false;
                        String var55 = "Imported cloud configs cannot become owned configs";
                        throw new IllegalArgumentException(var55.toString());
                    }

                    ((ConfigManager) var10).parseConfigRoot(var12);
                    ((ConfigManager) var10).refreshVisibleConfigsNow();
                    Iterable var14 = (Iterable) visibleConfigsCache;
                    boolean var15 = false;

                    label193:
                    {
                        for (Object var17 : var14) {
                            ConfigEntry var18 = (ConfigEntry) var17;
                            boolean var19 = false;
                            CloudConfigOrigin var71 = var18.getCloudOrigin();
                            if ((var71 != null ? var71.getOwned() : false)
                                    && Intrinsics.areEqual(
                                            var18.getCloudOrigin().getConfigId(), var2)) {
                                var72 = var17;
                                break label193;
                            }
                        }

                        var72 = null;
                    }

                    ConfigEntry var20;
                    label179:
                    {
                        var20 = (ConfigEntry) var72;
                        if (var20 != null) {
                            CloudConfigOrigin var73 = var20.getCloudOrigin();
                            if (var73 != null) {
                                var74 = var73.getRevision();
                                break label179;
                            }
                        }

                        var74 = 0;
                    }

                    if (var74 > var5) {
                        Integer var83;
                        Object[] var53;
                        label151:
                        {
                            var77 = logger;
                            var53 = new Object[] {var2, null, null};
                            if (var20 != null) {
                                CloudConfigOrigin var10004 = var20.getCloudOrigin();
                                if (var10004 != null) {
                                    var83 = var10004.getRevision();
                                    break label151;
                                }
                            }

                            var83 = null;
                        }

                        var53[1] = var83;
                        var53[2] = var5;
                        var77.info(
                                "Ignoring stale Cloud save response for configId={}: local revision={}, response revision={}",
                                var53);
                    } else {
                        long var82;
                        String var10001;
                        String var10002;
                        label216:
                        {
                            var75 = var2;
                            var10001 = StringsKt.take(var3, 64);
                            var10002 = var4;
                            if (var13 != null) {
                                Long var60 = var13.getImportedAt();
                                long var21 = ((Number) var60).longValue();
                                String var23 = var4;
                                String var24 = var10001;
                                String var25 = var2;
                                boolean var26 = false;
                                boolean var27 = var21 > 0L;
                                var75 = var25;
                                var10001 = var24;
                                var10002 = var23;
                                Long var10003 = var27 ? var60 : null;
                                if ((var27 ? var60 : null) != null) {
                                    var82 = var10003;
                                    break label216;
                                }
                            }

                            label166:
                            {
                                if (var20 != null) {
                                    CloudConfigOrigin var80 = var20.getCloudOrigin();
                                    if (var80 != null) {
                                        Long var28 = var80.getImportedAt();
                                        long var29 = ((Number) var28).longValue();
                                        String var66 = var10002;
                                        String var67 = var10001;
                                        String var68 = var75;
                                        boolean var31 = false;
                                        boolean var69 = var29 > 0L;
                                        var75 = var68;
                                        var10001 = var67;
                                        var10002 = var66;
                                        var81 = var69 ? var28 : null;
                                        break label166;
                                    }
                                }

                                var81 = null;
                            }

                            var82 = var81 != null ? var81 : Instant.now().toEpochMilli();
                        }

                        boolean var10007;
                        if (var7 != null) {
                            var10007 = var7;
                        } else {
                            Boolean var84 = var13 != null ? var13.getShared() : null;
                            if (var84 != null) {
                                var10007 = var84;
                            } else {
                                label157:
                                {
                                    if (var20 != null) {
                                        CloudConfigOrigin var85 = var20.getCloudOrigin();
                                        if (var85 != null) {
                                            var84 = var85.getShared();
                                            break label157;
                                        }
                                    }

                                    var84 = null;
                                }

                                var10007 = var84 != null ? var84 : false;
                            }
                        }

                        Object var32 = null;
                        short var33 = 256;
                        boolean var34 = false;
                        boolean var35 = var10007;
                        String var36 = var6;
                        int var37 = var5;
                        boolean var38 = true;
                        long var39 = var82;
                        String var41 = var10002;
                        String var42 = var10001;
                        String var43 = var75;
                        CloudConfigOrigin var52 =
                                new CloudConfigOrigin(
                                        var43,
                                        var42,
                                        var41,
                                        var39,
                                        var38,
                                        var37,
                                        var36,
                                        var35,
                                        var34,
                                        var33,
                                        (DefaultConstructorMarker) var32);
                        var12.add(
                                "CloudOrigin",
                                (JsonElement) ((ConfigManager) var10).serializeCloudOrigin(var52));
                        String var56 =
                                (var13 != null ? var13.getOwned() : false)
                                        ? var1
                                        : (var20 != null
                                                ? var20.getName()
                                                : ((ConfigManager) var10)
                                                        .availableCloudConfigName(var6));
                        Path var57 = configPath.resolve(var56 + ".json");
                        Intrinsics.checkNotNull(var57);
                        var10002 = gson.toJson((JsonElement) var12);
                        Intrinsics.checkNotNullExpressionValue(var10002, "toJson(...)");
                        ((ConfigManager) var10).writeAtomically(var57, var10002);
                        ConfigManager var58 = (ConfigManager) var10;

                        Object var61;
                        try {
                            var61 = var58;
                            boolean var64 = false;
                            var61 =
                                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                            ((ConfigManager) var61).parseConfig(var57));
                        } catch (Throwable var44) {
                            var61 =
                                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                            ResultKt.createFailure(var44));
                        }

                        Object var59 = var61;
                        Throwable var76 =
                                InlineResult
                                        .exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                                var59);
                        if (var76 != null) {
                            Throwable var63 = var76;
                            boolean var65 = false;
                            if (!var57.equals(var46) && var20 == null) {
                                Files.deleteIfExists(var57);
                            }

                            throw var63;
                        }

                        if (var57.equals(var46) && StringsKt.equals(activeConfigName, var1, true)) {
                            activeCloudOrigin = var52;
                        }

                        ((ConfigManager) var10).markVisibleConfigsDirty();
                    }

                    var10 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    Unit.INSTANCE);
                } catch (Throwable var45) {
                    var10 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var45));
                }

                Object var47 = var10;
                Throwable var78 =
                        InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                var47);
                if (var78 != null) {
                    Throwable var49 = var78;
                    Throwable var50 = var49;
                    boolean var51 = false;
                    logger.error("Failed to mark '" + var1 + "' as an owned cloud config", var50);
                }

                return InlineResult.isSuccess_impl /* $VF was: isSuccess-impl */(var47);
            }
        }

        return false;
    }

    private final JsonPrimitive requirePrimitive(JsonElement var1) {
        if (!var1.isJsonPrimitive()) {
            boolean var2 = false;
            String var3 = "Expected primitive value";
            throw new IllegalArgumentException(var3.toString());
        } else {
            JsonPrimitive var10000 = var1.getAsJsonPrimitive();
            Intrinsics.checkNotNullExpressionValue(var10000, "getAsJsonPrimitive(...)");
            return var10000;
        }
    }

    private final JsonElement findSettingElement(
            List<? extends Setting<?>> var1,
            Setting<?> var2,
            int var3,
            JsonObject var4,
            int var5,
            ClientModule var6) {
        Iterable var8 = (Iterable) var2.acceptedConfigKeys();
        boolean var9 = false;
        Iterable var10 = var8;
        Collection var11 = (Collection) (new ArrayList());
        boolean var12 = false;

        for (Object var14 : var10) {
            int var43;
            label84:
            {
                String var15 = (String) var14;
                boolean var16 = false;
                if (!StringsKt.equals(var15, var2.getConfigKey(), true)) {
                    Iterable var17 = (Iterable) var1;
                    boolean var18 = false;
                    if (var17 instanceof Collection && ((Collection) var17).isEmpty()) {
                        var43 = 0;
                    } else {
                        int var19 = 0;

                        for (Object var21 : var17) {
                            Setting var22 = (Setting) var21;
                            boolean var23 = false;
                            Iterable var24 = (Iterable) var22.acceptedConfigKeys();
                            boolean var25 = false;
                            boolean var10000;
                            if (var24 instanceof Collection && ((Collection) var24).isEmpty()) {
                                var10000 = false;
                            } else {
                                Iterator var26 = var24.iterator();

                                while (true) {
                                    if (!var26.hasNext()) {
                                        var10000 = false;
                                        break;
                                    }

                                    Object var27 = var26.next();
                                    String var28 = (String) var27;
                                    boolean var29 = false;
                                    if (StringsKt.equals(var28, var15, true)) {
                                        var10000 = true;
                                        break;
                                    }
                                }
                            }

                            if (var10000) {
                                if (++var19 < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }

                        var43 = var19;
                    }

                    if (var43 != 1) {
                        var43 = 0;
                        break label84;
                    }
                }

                var43 = 1;
            }

            if (var43 != 0) {
                var11.add(var14);
            }
        }

        List var7 = (List) var11;
        var8 = (Iterable) var7;
        var9 = false;

        for (Object var35 : var8) {
            String var37 = (String) var35;
            boolean var39 = false;
            JsonElement var44 = INSTANCE.findElement(var4, var37);
            if (var44 != null) {
                JsonElement var40 = var44;
                boolean var41 = false;
                return var40;
            }
        }

        if (var5 <= 1) {
            int var31 = this.legacySettingIndex(var6, var3, var4);
            JsonElement var33 = this.findElement(var4, this.settingConfigKey(var31));
            if (var33 != null) {
                JsonElement var36 = var33;
                var12 = false;
                return var36;
            }
        }

        if (var5 <= 2 && var4.size() == var1.size()) {
            Set var45 = var4.entrySet();
            Intrinsics.checkNotNullExpressionValue(var45, "entrySet(...)");
            Entry var46 = (Entry) CollectionsKt.elementAtOrNull((Iterable) var45, var3);
            return var46 != null ? (JsonElement) var46.getValue() : null;
        } else {
            return null;
        }
    }

    public final void captureCleanRuntimeSnapshot() {
        if (cleanRuntimeSnapshot == null) {
            this.validateConfigKeys();
            cleanRuntimeSnapshot = this.captureRuntimeSnapshot();
        }
    }

    private final void applySettingUpdate(ConfigManagerSettingUpdate var1) {
        Setting var2 = var1.getSetting();
        if (var2 instanceof BooleanSetting var10000) {
            Object var10001 = var1.getValue();
            Intrinsics.checkNotNull(
                    var10001, "null cannot be cast to non-null type kotlin.Boolean");
            var10000.set((Boolean) var10001);
        } else if (var2 instanceof SliderSetting var3) {
            Object var8 = var1.getValue();
            Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type kotlin.Float");
            var3.setClamped((Float) var8);
        } else if (var2 instanceof ModeSetting var4) {
            Object var9 = var1.getValue();
            Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type kotlin.String");
            var4.setMode((String) var9);
        } else if (var2 instanceof TextSetting var5) {
            Object var10 = var1.getValue();
            Intrinsics.checkNotNull(var10, "null cannot be cast to non-null type kotlin.String");
            var5.setText((String) var10);
        } else if (var2 instanceof BindSetting var6) {
            Object var11 = var1.getValue();
            Intrinsics.checkNotNull(var11, "null cannot be cast to non-null type kotlin.Int");
            var6.setKey((Integer) var11);
        } else {
            if (!(var2 instanceof ColorSetting var7)) {
                throw new IllegalStateException(
                        ("Unsupported setting type: " + var2.getClass().getName()).toString());
            }

            Object var12 = var1.getValue();
            Intrinsics.checkNotNull(var12, "null cannot be cast to non-null type java.awt.Color");
            var7.setColor((Color) var12);
        }
    }

    private final JsonObject serializeCloudCompatibleConfig(ConfigManagerParsedConfig var1) {
        JsonObject var2 = new JsonObject();
        Iterable var3 = (Iterable) var1.getModules();
        boolean var4 = false;

        for (Object var6 : var3) {
            ConfigManagerModuleUpdate var7 = (ConfigManagerModuleUpdate) var6;
            boolean var8 = false;
            var2.add(
                    var7.getModule().getConfigKey(),
                    (JsonElement) INSTANCE.serializeCloudCompatibleModule(var7));
        }

        var2.add(
                "ClickGuiSettings",
                (JsonElement) this.serializeCloudCompatibleSettings(var1.getClickGuiSettings()));
        JsonObject var9 = new JsonObject();
        JsonObject var10 = var9;
        boolean var11 = false;
        var10.addProperty("FormatVersion", (Number) 2);
        var10.addProperty("Author", var1.getAuthor());
        var10.add("Content", (JsonElement) var2);
        return var9;
    }

    private final void ensureConfigDirectory() {
        rain$configIO$createDirectories(configPath);
    }

    public final boolean isManualConfigName(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        return this.isValidName(var1)
                && manualConfigNameRegex.matches((CharSequence) var1)
                && !StringsKt.equals(var1, "AutoLoad", true);
    }

    private final JsonObject readObject(JsonObject var1, String var2) {
        JsonElement var10000 = this.findElement(var1, var2);
        if (var10000 == null) {
            return null;
        } else {
            JsonElement var3 = var10000;
            if (!var3.isJsonObject()) {
                logger.warn("Ignoring invalid config object '" + var2 + "'");
                return null;
            } else {
                return var3.getAsJsonObject();
            }
        }
    }

    private final String parseMode(ModeSetting var1, JsonElement var2, int var3) {
        JsonPrimitive var4 = this.requirePrimitive(var2);
        if (var4.isNumber()) {
            int var7 = this.parseInt(var2);
            if (var3 >= 2 && (0 <= var7 ? var7 >= ((Collection) var1.getModes()).size() : true)) {
                boolean var6 = false;
                String var8 = "Mode index is out of range for " + var1.getConfigKey();
                throw new IllegalArgumentException(var8.toString());
            } else {
                return (String)
                        var1.getModes()
                                .get(
                                        RangesKt.coerceIn(
                                                var7,
                                                (ClosedRange<Integer>)
                                                        CollectionsKt.getIndices(
                                                                (Collection) var1.getModes())));
            }
        } else {
            String var5 = this.parseString(var2);
            String var10000;
            if (var3 >= 3) {
                var10000 = var1.resolveModeKey(var5);
                if (var10000 == null) {
                    var10000 = var1.resolveMode(var5);
                }
            } else {
                var10000 = var1.resolveMode(var5);
                if (var10000 == null) {
                    var10000 = var1.resolveModeKey(var5);
                }
            }

            if (var10000 == null) {
                throw new IllegalStateException(
                        ("Unknown mode '" + var5 + "' for " + var1.getConfigKey()).toString());
            } else {
                return var10000;
            }
        }
    }

    private final boolean restoreRuntimeSnapshot(ConfigManagerRuntimeSnapshot var1) {
        boolean var2 = false;
        var2 = true;
        Iterable var3 = (Iterable) var1.getClickGuiSettings();
        boolean var4 = false;

        for (Object var6 : var3) {
            ConfigManagerSettingUpdate var7 = (ConfigManagerSettingUpdate) var6;
            boolean var8 = false;
            ConfigManager var9 = INSTANCE;

            Object var10;
            try {
                var10 = var9;
                boolean var11 = false;
                ((ConfigManager) var10).applySettingUpdate(var7);
                var10 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Unit.INSTANCE);
            } catch (Throwable var22) {
                var10 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var22));
            }

            Object var36 = var10;
            Throwable var10000 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var36);
            if (var10000 != null) {
                Throwable var43 = var10000;
                Throwable var49 = var43;
                boolean var12 = false;
                var2 = false;
                logger.warn(
                        "Failed to restore ClickGui setting '"
                                + var7.getSetting().getConfigKey()
                                + "'",
                        var49);
            }
        }

        var3 = (Iterable) var1.getModules();
        var4 = false;

        for (Object var30 : var3) {
            ConfigManagerModuleUpdate var32 = (ConfigManagerModuleUpdate) var30;
            boolean var34 = false;
            ConfigManager var37 = INSTANCE;

            Object var44;
            try {
                boolean var50 = false;
                ClientModule var64 = var32.getModule();
                Integer var10001 = var32.getKey();
                if (var10001 == null) {
                    String var57 = "Required value was null.";
                    throw new IllegalArgumentException(var57.toString());
                }

                var64.setKey(((Number) var10001).intValue());
                var44 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Unit.INSTANCE);
            } catch (Throwable var21) {
                var44 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var21));
            }

            Iterable var38 = (Iterable) var44;
            Throwable var65 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var38);
            if (var65 != null) {
                var44 = var65;
                Throwable var51 = (Throwable) var44;
                boolean var55 = false;
                var2 = false;
                logger.warn(
                        "Failed to restore key for '" + var32.getModule().getConfigKey() + "'",
                        var51);
            }

            var38 = (Iterable) var32.getSettings();
            var44 = false;

            for (Object var56 : var38) {
                ConfigManagerSettingUpdate var13 = (ConfigManagerSettingUpdate) var56;
                boolean var14 = false;
                ConfigManager var15 = INSTANCE;

                Object var16;
                try {
                    var16 = var15;
                    boolean var17 = false;
                    ((ConfigManager) var16).applySettingUpdate(var13);
                    var16 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    Unit.INSTANCE);
                } catch (Throwable var20) {
                    var16 =
                            InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                    ResultKt.createFailure(var20));
                }

                Object var60 = var16;
                var65 =
                        InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                var60);
                if (var65 != null) {
                    Throwable var62 = var65;
                    Throwable var63 = var62;
                    boolean var18 = false;
                    var2 = false;
                    logger.warn(
                            "Failed to restore setting '"
                                    + var32.getModule().getConfigKey()
                                    + "."
                                    + var13.getSetting().getConfigKey()
                                    + "'",
                            var63);
                }
            }
        }

        var3 = (Iterable) var1.getModules();
        var4 = false;

        for (Object var31 : var3) {
            ConfigManagerModuleUpdate var33 = (ConfigManagerModuleUpdate) var31;
            boolean var35 = false;
            ConfigManager var40 = INSTANCE;

            Object var47;
            try {
                boolean var53 = false;
                ClientModule var67 = var33.getModule();
                Boolean var69 = var33.getEnabled();
                if (var69 == null) {
                    String var59 = "Required value was null.";
                    throw new IllegalArgumentException(var59.toString());
                }

                var67.setEnabled(var69);
                var47 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Unit.INSTANCE);
            } catch (Throwable var19) {
                var47 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var19));
            }

            Object var41 = var47;
            Throwable var68 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var41);
            if (var68 != null) {
                var47 = var68;
                Throwable var54 = (Throwable) var47;
                boolean var58 = false;
                var2 = false;
                logger.warn(
                        "Failed to restore enabled state for '"
                                + var33.getModule().getConfigKey()
                                + "'",
                        var54);
            }
        }

        return var2;
    }

    private final CloudConfigOrigin readCloudOrigin(JsonObject var1) {
        long var29;
        int var48;
        boolean var61;

        java.lang.String var18;
        java.lang.String var24;
        java.lang.String var55;
        long var82;
        boolean var83;
        int var84;
        boolean var86;
        boolean var87;

        JsonElement var3 = var1.get("CloudOrigin");
        if (var3 != null) {
            JsonElement var5 = var3;
            JsonElement var6 = var5;
            boolean var7 = false;
            JsonElement var4 = var6.isJsonObject() ? var5 : null;
            if (var4 != null) {
                JsonObject var21 = var4.getAsJsonObject();
                if (var21 != null) {
                    JsonObject var2 = var21;
                    var4 = var2.get("ConfigId");
                    if (var4 != null) {
                        var6 = var4;
                        JsonElement var30 = var6;
                        boolean var8 = false;
                        var5 = var30.isJsonPrimitive() ? var6 : null;
                        if (var5 != null) {
                            String var26 = var5.getAsString();
                            if (var26 != null) {
                                String var35 = var26;
                                String var9 = var35;
                                boolean var10 = false;
                                String var31 =
                                        !StringsKt.isBlank((CharSequence) var9) ? var35 : null;
                                if (var31 != null) {
                                    String var10000;
                                    label179:
                                    {
                                        var18 = var31;
                                        var5 = var2.get("OwnerName");
                                        if (var5 != null) {
                                            JsonElement var32 = var5;
                                            JsonElement var36 = var32;
                                            boolean var42 = false;
                                            var6 = var36.isJsonPrimitive() ? var32 : null;
                                            if (var6 != null) {
                                                String var33 = var6.getAsString();
                                                if (var33 != null) {
                                                    var9 = var33;
                                                    String var49 = var9;
                                                    boolean var11 = false;
                                                    String var37 =
                                                            !StringsKt.isBlank((CharSequence) var49)
                                                                    ? var9
                                                                    : null;
                                                    if (var37 != null) {
                                                        var10000 = var37;
                                                        break label179;
                                                    }
                                                }
                                            }
                                        }

                                        var10000 = "Unknown";
                                    }

                                    String var20 = var10000;
                                    var6 = var2.get("ContentHash");
                                    if (var6 != null) {
                                        JsonElement var38 = var6;
                                        JsonElement var44 = var38;
                                        var10 = false;
                                        JsonElement var34 = var44.isJsonPrimitive() ? var38 : null;
                                        if (var34 != null) {
                                            String var39 = var34.getAsString();
                                            if (var39 != null) {
                                                String var51 = var39;
                                                String var56 = var51;
                                                boolean var12 = false;
                                                var9 =
                                                        !StringsKt.isBlank((CharSequence) var56)
                                                                ? var51
                                                                : null;
                                                if (var9 != null) {
                                                    label163:
                                                    {
                                                        var24 = var9;
                                                        JsonElement var40 = var2.get("ImportedAt");
                                                        if (var40 != null) {
                                                            JsonElement var52 = var40;
                                                            JsonElement var57 = var52;
                                                            var12 = false;
                                                            JsonElement var46 =
                                                                    var57.isJsonPrimitive()
                                                                            ? var52
                                                                            : null;
                                                            if (var46 != null) {
                                                                var82 = var46.getAsLong();
                                                                break label163;
                                                            }
                                                        }

                                                        var82 = 0L;
                                                    }

                                                    label157:
                                                    {
                                                        var29 = var82;
                                                        JsonElement var47 = var2.get("Owned");
                                                        if (var47 != null) {
                                                            JsonElement var58 = var47;
                                                            JsonElement var63 = var58;
                                                            boolean var13 = false;
                                                            JsonElement var53 =
                                                                    var63.isJsonPrimitive()
                                                                            ? var58
                                                                            : null;
                                                            if (var53 != null) {
                                                                var83 = var53.getAsBoolean();
                                                                break label157;
                                                            }
                                                        }

                                                        var83 = false;
                                                    }

                                                    label151:
                                                    {
                                                        var8 = var83;
                                                        JsonElement var54 = var2.get("Revision");
                                                        if (var54 != null) {
                                                            JsonElement var64 = var54;
                                                            JsonElement var68 = var64;
                                                            boolean var14 = false;
                                                            JsonElement var59 =
                                                                    var68.isJsonPrimitive()
                                                                            ? var64
                                                                            : null;
                                                            if (var59 != null) {
                                                                var84 =
                                                                        RangesKt.coerceAtLeast(
                                                                                var59.getAsInt(),
                                                                                0);
                                                                break label151;
                                                            }
                                                        }

                                                        var84 = 0;
                                                    }

                                                    label145:
                                                    {
                                                        var48 = var84;
                                                        JsonElement var60 = var2.get("Name");
                                                        if (var60 != null) {
                                                            JsonElement var69 = var60;
                                                            JsonElement var73 = var69;
                                                            boolean var15 = false;
                                                            JsonElement var65 =
                                                                    var73.isJsonPrimitive()
                                                                            ? var69
                                                                            : null;
                                                            if (var65 != null) {
                                                                String var70 = var65.getAsString();
                                                                if (var70 != null) {
                                                                    String var74 = var70;
                                                                    String var77 = var74;
                                                                    boolean var16 = false;
                                                                    var10000 =
                                                                            !StringsKt.isBlank(
                                                                                            (CharSequence)
                                                                                                    var77)
                                                                                    ? var74
                                                                                    : null;
                                                                    break label145;
                                                                }
                                                            }
                                                        }

                                                        var10000 = null;
                                                    }

                                                    label138:
                                                    {
                                                        var55 = var10000;
                                                        JsonElement var66 = var2.get("Shared");
                                                        if (var66 != null) {
                                                            JsonElement var75 = var66;
                                                            JsonElement var78 = var75;
                                                            boolean var80 = false;
                                                            JsonElement var71 =
                                                                    var78.isJsonPrimitive()
                                                                            ? var75
                                                                            : null;
                                                            if (var71 != null) {
                                                                var86 = var71.getAsBoolean();
                                                                break label138;
                                                            }
                                                        }

                                                        var86 = false;
                                                    }

                                                    label132:
                                                    {
                                                        var61 = var86;
                                                        JsonElement var72 =
                                                                var2.get("AccountSynced");
                                                        if (var72 != null) {
                                                            JsonElement var79 = var72;
                                                            JsonElement var81 = var79;
                                                            boolean var17 = false;
                                                            JsonElement var76 =
                                                                    var81.isJsonPrimitive()
                                                                            ? var79
                                                                            : null;
                                                            if (var76 != null) {
                                                                var87 = var76.getAsBoolean();
                                                                break label132;
                                                            }
                                                        }

                                                        var87 = false;
                                                    }

                                                    var12 = var87;
                                                    return new CloudConfigOrigin(
                                                            var18, var20, var24, var29, var8, var48,
                                                            var55, var61, var12);
                                                }
                                            }
                                        }
                                    }

                                    return null;
                                }
                            }
                        }
                    }

                    return null;
                }
            }
        }

        return null;
    }

    private final List<ConfigEntry> loadVisibleConfigs() {
        this.ensureConfigDirectory();
        File[] var10000 = configPath.toFile().listFiles(ConfigManager::loadVisibleConfigs$lambda$0);
        if (var10000 == null) {
            return CollectionsKt.emptyList();
        }

        File[] var1 = var10000;
        Sequence var2 =
                SequencesKt.filterNot(
                        SequencesKt.map(
                                SequencesKt.filterNot(
                                        ArraysKt.asSequence(var1),
                                        ConfigManager::loadVisibleConfigs$lambda$1),
                                ConfigManager::loadVisibleConfigs$lambda$2),
                        ConfigManager::loadVisibleConfigs$lambda$3);
        boolean var3 = false;
        return SequencesKt.toList(
                SequencesKt.map(
                        SequencesKt.sortedWith(
                                var2, new ConfigManagerLoadVisibleConfigsComparator()),
                        ConfigManager::loadVisibleConfigs$lambda$5));
    }

    public final void refreshVisibleConfigsNow() {
        this.rebuildVisibleConfigs(true);
    }

    @NotNull
    public final List<ConfigEntry> getVisibleConfigs() {
        this.ensureVisibleConfigsCache();
        return visibleConfigsCache;
    }

    public final boolean verifyCloudPayloadHash(@NotNull JsonObject var1, @NotNull String var2) {
        Intrinsics.checkNotNullParameter(var1, "payload");
        Intrinsics.checkNotNullParameter(var2, "expectedHash");
        CharSequence var3 = (CharSequence) var2;
        if (!new Regex("^[0-9a-f]{64}$").matches(var3)) {
            return false;
        }

        ConfigManager var4 = this;

        ConfigManager var5;
        Object recoveredResult_3047;
        try {
            var5 = var4;
            boolean var6 = false;
            recoveredResult_3047 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            var5.hashCloudPayload(var1));
        } catch (Throwable var7) {
            recoveredResult_3047 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var7));
        }

        Object var9 = recoveredResult_3047;
        String var10000 =
                (String)
                        (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var9)
                                ? null
                                : var9);
        if (var10000 == null) {
            return false;
        }

        String var8 = var10000;
        byte[] var11 = var8.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(var11, "getBytes(...)");
        byte[] var10001 = var2.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(var10001, "getBytes(...)");
        return MessageDigest.isEqual(var11, var10001);
    }

    private static final boolean getConfigNames$lambda$0(File var0, String var1) {
        Intrinsics.checkNotNull(var1);
        return KotlinDefaults.endsWith$default(var1, ".json", false, 2, null);
    }

    public final boolean remove(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        if (!this.isValidName(var1)) {
            return false;
        }

        if (StringsKt.equals(activeConfigName, var1, true)
                && this.isCloudConfigActive()
                && !this.unloadActiveCloudConfig()) {
            return false;
        }

        ConfigManager var2 = this;

        Object var3;
        try {
            var3 = var2;
            boolean var4 = false;
            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            Files.deleteIfExists(configPath.resolve(var1 + ".json")));
        } catch (Throwable var5) {
            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var5));
        }

        Object var6 = var3;
        var3 = false;
        var6 = InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var6) ? var3 : var6;
        boolean removedConfig = (Boolean) var6;
        boolean var11 = false;
        if (removedConfig) {
            INSTANCE.markVisibleConfigsDirty();
        }

        if (removedConfig && StringsKt.equals(selectedConfigName, var1, true)) {
            INSTANCE.setSelectedConfigName(null);
        }

        if (removedConfig && StringsKt.equals(activeConfigName, var1, true)) {
            activeConfigName = null;
            activeCloudOrigin = null;
        }

        return (Boolean) var6;
    }

    @Nullable
    public final String cloudPayloadHash(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        if (this.isValidName(var1) && !StringsKt.equals(var1, "AutoLoad", true)) {
            Path var2 = configPath.resolve(var1 + ".json");
            if (!Files.isRegularFile(var2, new LinkOption[0])) {
                return null;
            }

            ConfigManager var3 = this;

            ConfigManager var4;
            Object recoveredResult_3128;
            try {
                var4 = var3;
                boolean var5 = false;
                Intrinsics.checkNotNull(var2);
                recoveredResult_3128 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                var4.hashCloudPayload(var4.cloudCompatiblePayload(var2, false)));
            } catch (Throwable var7) {
                recoveredResult_3128 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var7));
            }

            Object var8 = recoveredResult_3128;
            Throwable var10000 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var8);
            if (var10000 != null) {
                Throwable var11 = var10000;
                Throwable var12 = var11;
                boolean var6 = false;
                logger.warn(
                        "Config '" + var1 + "' cannot be hashed for Cloud synchronization", var12);
            }

            var8 = var8;
            return (String)
                    (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var8) ? null : var8);
        } else {
            return null;
        }
    }

    private final ConfigManagerParsedConfig parseConfig(Path var1) {
        JsonObject var10000 =
                (JsonObject) gson.fromJson(this.readConfigText(var1), JsonObject.class);
        if (var10000 == null) {
            throw new IllegalStateException("Config root is missing".toString());
        }

        JsonObject var2 = var10000;
        return this.parseConfigRoot(var2);
    }

    private final JsonObject serializeSettings(List<? extends Setting<?>> var1) {
        JsonObject var2 = new JsonObject();
        Iterable var3 = (Iterable) var1;
        boolean var4 = false;

        for (Object var6 : var3) {
            Setting var7 = (Setting) var6;
            boolean var8 = false;
            if (var2.has(var7.getConfigKey())) {
                boolean var9 = false;
                String var10 = "Duplicate setting config key: " + var7.getConfigKey();
                throw new IllegalArgumentException(var10.toString());
            }

            var2.add(var7.getConfigKey(), INSTANCE.serializeSettingValue(var7));
        }

        return var2;
    }

    private final String readSelectedConfigName() {
        if (!Files.exists(selectedConfigPath, new LinkOption[0])) {
            return null;
        }

        ConfigManager var1 = this;

        Object var2;
        try {
            String var18;
            label47:
            {
                var2 = var1;
                boolean var3 = false;
                var18 = Files.readString(selectedConfigPath);
                Intrinsics.checkNotNullExpressionValue(var18, "readString(...)");
                String var4 = StringsKt.trim((CharSequence) var18).toString();
                String var5 = var4;
                boolean var6 = false;
                String var7 = ((CharSequence) var5).length() > 0 ? var4 : null;
                if (var7 != null) {
                    var5 = var7;
                    String var15 = var5;
                    boolean var8 = false;
                    var4 = ((ConfigManager) var2).isValidName(var15) ? var5 : null;
                    if (var4 != null) {
                        var5 = var4;
                        String var16 = var5;
                        var8 = false;
                        var18 = !StringsKt.equals(var16, "AutoLoad", true) ? var5 : null;
                        break label47;
                    }
                }

                var18 = null;
            }

            var2 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var18);
        } catch (Throwable var9) {
            var2 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var9));
        }

        Object var10 = var2;
        return (String)
                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var10) ? null : var10);
    }

    private static final Unit migrateLegacyConfigs$lambda$0$2(BooleanRef var0, Path var1) {
        String var2 = var1.getFileName().toString();
        if (INSTANCE.isInternalConfigFile(var2)) {
            return Unit.INSTANCE;
        }

        Path var3 = configPath.resolve(var2);
        if (Files.exists(var3, new LinkOption[0])) {
            return Unit.INSTANCE;
        }

        ConfigManager var4 = INSTANCE;

        Object var5;
        try {
            boolean var6 = false;
            Files.move(var1, var3);
            var0.element = true;
            var5 = InlineResult.constructor_impl /* $VF was: constructor-impl */(Unit.INSTANCE);
        } catch (Throwable var12) {
            var5 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var12));
        }

        Object var13 = var5;
        if (InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var13) != null) {
            boolean var7 = false;
            ConfigManager var8 = INSTANCE;

            try {
                boolean var10 = false;
                Files.copy(var1, var3);
                var0.element = true;
                Object var14 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                Unit.INSTANCE);
            } catch (Throwable var11) {
                Object var9 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var11));
            }
        }

        return Unit.INSTANCE;
    }

    private final ConfigManagerParsedConfig parseConfigRoot(JsonObject var1) {
        JsonElement var10000 = var1.get("FormatVersion");
        int var50;
        if (var10000 != null) {
            JsonElement var6 = var10000;
            boolean var7 = false;
            var50 = this.parseInt(var6);
        } else {
            var50 = 1;
        }

        int var2 = var50;
        if (var2 < 1) {
            boolean var34 = false;
            String var35 = "Invalid config format version: " + var2;
            throw new IllegalArgumentException(var35.toString());
        }

        if (var2 > 3) {
            logger.warn(
                    "Config format "
                            + var2
                            + " is newer than supported format 3; loading known fields only");
        }

        JsonObject var3 = this.requireObject(var1.get("Content"), "Content");
        JsonObject var5 = this.findClickGuiSettings(var3);
        List var51;
        if (var5 != null) {
            JsonObject var41 = var5;
            boolean var8 = false;
            var51 = INSTANCE.parseClickGuiSettings(var41, var2);
        } else {
            var51 = null;
        }

        if (var51 == null) {
            var51 = CollectionsKt.emptyList();
        }

        List var4 = var51;
        Iterable var37 = (Iterable) ModuleManager.INSTANCE.getModules();
        Object var42 = false;
        Iterable var46 = var37;
        Collection var9 = (Collection) (new ArrayList());
        boolean var10 = false;
        Iterable var11 = var46;
        boolean var12 = false;

        for (Object var14 : var11) {
            Object var15 = var14;
            boolean var16 = false;
            ClientModule var17 = (ClientModule) var15;
            boolean var18 = false;
            JsonObject var52 = INSTANCE.findModuleJson(var3, var17);
            ConfigManagerModuleUpdate var53;
            if (var52 == null) {
                var53 = null;
            } else {
                JsonObject var19 = var52;
                var53 = INSTANCE.parseModule(var17, var19, var2);
            }

            if (var53 != null) {
                ConfigManagerModuleUpdate var20 = var53;
                boolean var21 = false;
                var9.add(var20);
            }
        }

        List var36 = (List) var9;
        String var10001 = this.readAuthor(var1);
        ConfigManager var38 = this;
        String var23 = var10001;
        int var22 = var2;

        try {
            ConfigManager var44 = var38;
            boolean var47 = false;
            var42 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            var44.readCloudOrigin(var1));
        } catch (Throwable var33) {
            var42 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var33));
        }

        Object var24 = var42;
        int var54 = var22;
        var10001 = var23;
        Object var39 = var24;
        Throwable var10002 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var39);
        if (var10002 != null) {
            Throwable var45 = var10002;
            Throwable var48 = var45;
            String var26 = var23;
            int var25 = var22;
            boolean var49 = false;
            logger.warn("Ignoring invalid cloud metadata: " + var48.getMessage());
            Unit var27 = Unit.INSTANCE;
            var54 = var25;
            var10001 = var26;
        }

        var39 = var39;
        CloudConfigOrigin var56 =
                (CloudConfigOrigin)
                        (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var39)
                                ? null
                                : var39);
        List var28 = var36;
        List var29 = var4;
        CloudConfigOrigin var30 = var56;
        String var31 = var10001;
        int var32 = var54;
        return new ConfigManagerParsedConfig(var32, var31, var30, var29, var28);
    }

    private final Object settingValue(Setting<?> var1) {
        Setting var2 = var1;
        Serializable var10000;
        if (var2 instanceof BooleanSetting) {
            var10000 = (Serializable) ((BooleanSetting) var1).getValue();
        } else if (var2 instanceof SliderSetting) {
            var10000 = (Serializable) ((SliderSetting) var1).getValue();
        } else if (var2 instanceof ModeSetting) {
            var10000 = (Serializable) ((ModeSetting) var1).getValue();
        } else if (var2 instanceof TextSetting) {
            var10000 = (Serializable) ((TextSetting) var1).getValue();
        } else if (var2 instanceof BindSetting) {
            var10000 = (Serializable) ((BindSetting) var1).getValue();
        } else {
            if (!(var2 instanceof ColorSetting)) {
                throw new IllegalStateException(
                        ("Unsupported setting type: " + var1.getClass().getName()).toString());
            }

            var10000 = (Serializable) ((ColorSetting) var1).getValue();
        }

        return var10000;
    }

    private final Object parseSettingValue(Setting<?> var1, JsonElement var2, int var3) {
        Setting var4 = var1;
        Serializable var10000;
        if (var4 instanceof BooleanSetting) {
            var10000 = (Serializable) this.parseBoolean(var2);
        } else if (var4 instanceof SliderSetting) {
            var10000 =
                    (Serializable)
                            this.normalizeSlider((SliderSetting) var1, this.parseFloat(var2));
        } else if (var4 instanceof ModeSetting) {
            var10000 = (Serializable) this.parseMode((ModeSetting) var1, var2, var3);
        } else if (var4 instanceof TextSetting) {
            String var5 = ((TextSetting) var1).normalize(this.parseString(var2));
            String var6 = var5;
            boolean var7 = false;
            if (!((TextSetting) var1).accepts(var6)) {
                boolean var8 = false;
                String var9 = "Invalid text value for " + ((TextSetting) var1).getConfigKey();
                throw new IllegalArgumentException(var9.toString());
            }

            var10000 = (Serializable) var5;
        } else if (var4 instanceof BindSetting) {
            var10000 = (Serializable) this.parseInt(var2);
        } else {
            if (!(var4 instanceof ColorSetting)) {
                throw new IllegalStateException(
                        ("Unsupported setting type: " + var1.getClass().getName()).toString());
            }

            var10000 = (Serializable) (new Color(this.parseInt(var2), true));
        }

        return var10000;
    }

    private final void applyConfig(ConfigManagerParsedConfig var1) {
        for (ConfigManagerSettingUpdate value : var1.getClickGuiSettings()) {
            ConfigManagerSettingUpdate old =
                    new ConfigManagerSettingUpdate(
                            value.getSetting(), this.settingValue(value.getSetting()));
            try {
                this.applySettingUpdate(value);
            } catch (Exception error) {
                this.applySettingUpdate(old);
                logger.warn(
                        "Cannot apply GUI setting '{}'", value.getSetting().getConfigKey(), error);
            }
        }
        ClickGuiSettings.INSTANCE.normalizeKeyBindings();
        java.util.LinkedHashMap<ConfigManagerModuleUpdate, ConfigManagerModuleUpdate> applied =
                new java.util.LinkedHashMap<>();
        for (ConfigManagerModuleUpdate state : var1.getModules()) {
            ConfigManagerModuleUpdate old = this.captureModuleSnapshot(state.getModule());
            try {
                if (state.getKey() != null) state.getModule().setKey(state.getKey());
                for (ConfigManagerSettingUpdate value : state.getSettings())
                    this.applySettingUpdate(value);
                applied.put(state, old);
            } catch (Exception error) {
                this.restoreModuleSnapshot(old);
                logger.warn("Cannot apply module '{}'", state.getModule().getConfigKey(), error);
            }
        }
        for (var entry : applied.entrySet()) {
            try {
                Boolean enabled = entry.getKey().getEnabled();
                if (enabled != null) entry.getKey().getModule().setEnabled(enabled);
            } catch (Exception error) {
                this.restoreModuleSnapshot(entry.getValue());
                logger.warn("Cannot restore module enabled state", error);
            }
        }
    }

    @Nullable
    public final String getSelectedVisibleConfigName() {
        this.ensureVisibleConfigsCache();
        if (selectedConfigName == null) {
            return null;
        }

        String var1 = selectedConfigName;
        if (this.isValidName(var1) && !StringsKt.equals(var1, "AutoLoad", true)) {
            Iterable var2 = (Iterable) visibleConfigNamesCache;
            boolean var3 = false;
            boolean var10000;
            if (var2 instanceof Collection && ((Collection) var2).isEmpty()) {
                var10000 = true;
            } else {
                Iterator var4 = var2.iterator();

                while (true) {
                    if (!var4.hasNext()) {
                        var10000 = true;
                        break;
                    }

                    Object var5 = var4.next();
                    String var6 = (String) var5;
                    boolean var7 = false;
                    if (StringsKt.equals(var6, var1, true)) {
                        var10000 = false;
                        break;
                    }
                }
            }

            if (var10000) {
                this.setSelectedConfigName(null);
                return null;
            } else {
                return var1;
            }
        } else {
            this.setSelectedConfigName(null);
            return null;
        }
    }

    private final ConfigManagerModuleUpdate captureModuleSnapshot(ClientModule var1) {
        Integer var10001 = var1.getKey();
        Boolean var10002 = var1.isPreferredEnabled();
        Iterable var2 = (Iterable) var1.getSettings();
        Boolean var13 = var10002;
        Integer var12 = var10001;
        ClientModule var11 = var1;
        boolean var3 = false;
        Iterable var4 = var2;
        Collection var5 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
        boolean var6 = false;

        for (Object var8 : var4) {
            Setting var9 = (Setting) var8;
            Collection var14 = var5;
            boolean var10 = false;
            var14.add(new ConfigManagerSettingUpdate(var9, INSTANCE.settingValue(var9)));
        }

        List var19 = (List) var5;
        List var15 = var19;
        Boolean var16 = var13;
        Integer var17 = var12;
        ClientModule var18 = var11;
        return new ConfigManagerModuleUpdate(var18, var17, var16, var15);
    }

    public final boolean save(@NotNull String var1) {
        String name = var1.trim();
        if (!this.isValidName(name)) return false;
        try {
            this.ensureConfigDirectory();
            String actual =
                    this.getConfigNames().stream()
                            .filter(n -> n.equalsIgnoreCase(name))
                            .findFirst()
                            .orElse(name);
            CloudConfigOrigin origin =
                    (actual.equalsIgnoreCase(AUTO_LOAD_CONFIG)
                                    || actual.equalsIgnoreCase(activeConfigName))
                            ? activeCloudOrigin
                            : null;
            JsonObject root = this.serializeConfig(this.currentAuthor(), origin);
            this.writeAtomically(configPath.resolve(actual + ".json"), gson.toJson(root));
            this.markVisibleConfigsDirty();
            return true;
        } catch (Exception error) {
            logger.error("Cannot save config '{}'", name, error);
            return false;
        }
    }

    private final void rebuildVisibleConfigs(boolean var1) {
        if (var1 || visibleConfigsDirty) {
            List var2 = this.loadVisibleConfigs();
            visibleConfigsDirty = false;
            if (!Intrinsics.areEqual(var2, visibleConfigsCache)) {
                visibleConfigsCache = var2;
                Iterable var3 = (Iterable) var2;
                boolean var4 = false;
                Iterable var5 = var3;
                Collection var6 =
                        (Collection)
                                (new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
                boolean var7 = false;

                for (Object var9 : var5) {
                    ConfigEntry var10 = (ConfigEntry) var9;
                    Collection var12 = var6;
                    boolean var11 = false;
                    var12.add(var10.getName());
                }

                visibleConfigNamesCache = (List<String>) var6;
                int var13 = stateVersion++;
            }
        }
    }

    @NotNull
    public final ConfigManagerRenameResult rename(@NotNull String var1, @NotNull String var2) {
        Intrinsics.checkNotNullParameter(var1, "oldName");
        Intrinsics.checkNotNullParameter(var2, "newName");
        String var3 = StringsKt.trim((CharSequence) var1).toString();
        String var4 = StringsKt.trim((CharSequence) var2).toString();
        if (!this.isValidName(var3) || !this.isValidName(var4)) {
            return ConfigManagerRenameResult.INVALID_NAME;
        }

        if (!StringsKt.equals(var3, "AutoLoad", true)
                && !StringsKt.equals(var4, "AutoLoad", true)) {
            this.ensureConfigDirectory();
            List var5 = this.getConfigNames();
            Iterable var8 = (Iterable) var5;
            boolean var9 = false;
            Iterator var10 = var8.iterator();

            String var10000;
            while (true) {
                if (var10.hasNext()) {
                    Object var11 = var10.next();
                    String var12 = (String) var11;
                    boolean var13 = false;
                    if (!StringsKt.equals(var12, var3, true)) {
                        continue;
                    }

                    var10000 = (String) var11;
                    break;
                }

                var10000 = null;
                break;
            }

            var10000 = var10000;
            if (var10000 == null) {
                return ConfigManagerRenameResult.NOT_FOUND;
            }

            String var6 = var10000;
            if (Intrinsics.areEqual(var6, var4)) {
                return ConfigManagerRenameResult.UNCHANGED;
            }

            var8 = (Iterable) var5;
            var9 = false;
            var10 = var8.iterator();

            while (true) {
                if (!var10.hasNext()) {
                    var10000 = null;
                    break;
                }

                Object var24 = var10.next();
                String var26 = (String) var24;
                boolean var29 = false;
                if (StringsKt.equals(var26, var4, true) && !Intrinsics.areEqual(var26, var6)) {
                    var10000 = (String) var24;
                    break;
                }
            }

            String var7 = var10000;
            if (var7 != null) {
                return ConfigManagerRenameResult.ALREADY_EXISTS;
            }

            Path var19 = configPath.resolve(var6 + ".json");
            Path var21 = configPath.resolve(var4 + ".json");
            ConfigManager var25 = this;

            ConfigManager var27;
            Object recoveredResult_3763;
            try {
                var27 = var25;
                boolean var30 = false;
                Intrinsics.checkNotNull(var19);
                Intrinsics.checkNotNull(var21);
                var27.moveConfigFile(var19, var21, StringsKt.equals(var6, var4, true));
                JsonObject var35 =
                        (JsonObject) gson.fromJson(var27.readConfigText(var21), JsonObject.class);
                if (var35 == null) {
                    throw new IllegalStateException("Config root is missing".toString());
                }

                JsonObject var14 = var35;
                CloudConfigOrigin var36 = var27.readCloudOrigin(var14);
                Unit var37;
                if (var36 != null) {
                    CloudConfigOrigin var15 = var36;
                    boolean var16 = false;
                    var14.add(
                            "CloudOrigin",
                            (JsonElement)
                                    var27.serializeCloudOrigin(
                                            CloudConfigOrigin.copy$default(
                                                    var15, null, null, null, 0L, false, 0, var4,
                                                    false, false, 447, null)));
                    String var10002 = gson.toJson((JsonElement) var14);
                    Intrinsics.checkNotNullExpressionValue(var10002, "toJson(...)");
                    var27.writeAtomically(var21, var10002);
                    var37 = Unit.INSTANCE;
                } else {
                    var37 = null;
                }

                recoveredResult_3763 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(var37);
            } catch (Throwable var17) {
                recoveredResult_3763 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var17));
            }

            Object var23 = recoveredResult_3763;
            Throwable var38 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var23);
            if (var38 != null) {
                Throwable var31 = var38;
                boolean var32 = false;
                logger.error("Failed to rename config '" + var6 + "' to '" + var4 + "'", var31);
            }

            if (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var23)) {
                return ConfigManagerRenameResult.SAVE_FAILED;
            }

            if (StringsKt.equals(selectedConfigName, var6, true)) {
                this.setSelectedConfigName(var4);
            }

            if (StringsKt.equals(activeConfigName, var6, true)) {
                activeConfigName = var4;
            }

            this.markVisibleConfigsDirty();
            return ConfigManagerRenameResult.RENAMED;
        } else {
            return ConfigManagerRenameResult.INVALID_NAME;
        }
    }

    private final void markVisibleConfigsDirty() {
        visibleConfigsDirty = true;
        int var1 = stateVersion++;
    }

    private final JsonObject serializeCloudCompatibleSettings(
            List<ConfigManagerSettingUpdate> var1) {
        JsonObject var2 = new JsonObject();
        Iterable var3 = (Iterable) var1;
        boolean var4 = false;

        for (Object var6 : var3) {
            ConfigManagerSettingUpdate var7 = (ConfigManagerSettingUpdate) var6;
            boolean var8 = false;
            var2.add(var7.getSetting().getConfigKey(), INSTANCE.serializeCloudSettingValue(var7));
        }

        var3 = (Iterable) var1;
        var4 = false;

        for (Object var18 : var3) {
            ConfigManagerSettingUpdate var19 = (ConfigManagerSettingUpdate) var18;
            boolean var20 = false;
            Iterable var9 = (Iterable) var19.getSetting().acceptedConfigKeys();
            boolean var10 = false;

            for (Object var12 : var9) {
                String var13 = (String) var12;
                boolean var14 = false;
                if (!var2.has(var13)) {
                    var2.add(var13, INSTANCE.serializeCloudSettingValue(var19));
                }
            }
        }

        return var2;
    }

    @NotNull
    public final Path getConfigPath() {
        return configPath;
    }

    private final JsonObject requireObject(JsonElement var1, String var2) {
        if (var1 == null || !var1.isJsonObject()) {
            boolean var3 = false;
            String var4 = "Expected object: " + var2;
            throw new IllegalArgumentException(var4.toString());
        } else {
            JsonObject var10000 = var1.getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(var10000, "getAsJsonObject(...)");
            return var10000;
        }
    }

    private final String readConfigText(Path var1) {
        if (!Files.isRegularFile(var1, new LinkOption[0])) {
            boolean var13 = false;
            String var14 = "Config file is missing";
            throw new IllegalArgumentException(var14.toString());
        }

        if (rain$configIO$size(var1) > 524288L) {
            boolean var11 = false;
            String var12 = "Config file exceeds the 524288 byte limit";
            throw new IllegalArgumentException(var12.toString());
        }

        var var3 = (InputStream & Closeable) rain$configIO$newInputStream(var1);
        Throwable var4 = null;

        byte[] var17;
        try {
            InputStream var5 = (InputStream) var3;
            boolean var6 = false;
            var17 = rain$configIO$readNBytes(var5, 524289);
        } catch (Throwable var9) {
            var4 = var9;
            throw var9;
        } finally {
            CloseableKt.closeFinally(var3, var4);
        }

        byte[] var2 = var17;
        if (var2.length > 524288) {
            boolean var15 = false;
            String var16 = "Config file exceeds the 524288 byte limit";
            throw new IllegalArgumentException(var16.toString());
        } else {
            Intrinsics.checkNotNull(var2);
            return new String(var2, Charsets.UTF_8);
        }
    }

    @Nullable
    public final String syncOwnedCloudConfig(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            int var5,
            boolean var6,
            @NotNull JsonObject var7) {
        kotakbaz.rain.social.cloud.CloudConfigOrigin var46;
        com.google.gson.JsonObject var51;

        java.lang.String var68;
        java.lang.String var69;
        java.lang.String var71;

        Intrinsics.checkNotNullParameter(var1, "preferredName");
        Intrinsics.checkNotNullParameter(var2, "ownerName");
        Intrinsics.checkNotNullParameter(var3, "configId");
        Intrinsics.checkNotNullParameter(var4, "contentHash");
        Intrinsics.checkNotNullParameter(var7, "payload");
        if (!StringsKt.isBlank((CharSequence) var3)
                && var5 >= 1
                && this.verifyCloudPayloadHash(var7, var4)) {
            ConfigManager var8 = this;

            Object var9;
            try {
                var9 = var8;
                boolean var10 = false;
                if (var7.has("CloudOrigin")) {
                    boolean var48 = false;
                    String var49 = "Cloud payload already has provenance";
                    throw new IllegalArgumentException(var49.toString());
                }

                ((ConfigManager) var9).parseConfigRoot(var7);
                ((ConfigManager) var9).ensureConfigDirectory();
                ((ConfigManager) var9).refreshVisibleConfigsNow();
                Iterable var11 = (Iterable) visibleConfigsCache;
                boolean var12 = false;

                Object var65;
                label136:
                {
                    for (Object var14 : var11) {
                        ConfigEntry var15 = (ConfigEntry) var14;
                        boolean var16 = false;
                        CloudConfigOrigin var10000 = var15.getCloudOrigin();
                        if ((var10000 != null ? var10000.getOwned() : false)
                                && Intrinsics.areEqual(
                                        var15.getCloudOrigin().getConfigId(), var3)) {
                            var65 = var14;
                            break label136;
                        }
                    }

                    var65 = null;
                }

                label149:
                {
                    ConfigEntry var17 = (ConfigEntry) var65;
                    if (var17 != null) {
                        CloudConfigOrigin var66 = var17.getCloudOrigin();
                        Intrinsics.checkNotNull(var66);
                        if (var66.getRevision() > var5) {
                            var71 = var17.getName();
                            break label149;
                        }
                    }

                    if (var17 != null) {
                        CloudConfigOrigin var67 = var17.getCloudOrigin();
                        Intrinsics.checkNotNull(var67);
                        CloudConfigOrigin var45 = var67;
                        String var50 = ((ConfigManager) var9).cloudPayloadHash(var17.getName());
                        boolean var52 =
                                var50 != null
                                        && !Intrinsics.areEqual(var50, var45.getContentHash());
                        if (var52) {
                            ((ConfigManager) var9).setCloudConfigShared(var17.getName(), var6);
                            var71 = var17.getName();
                            break label149;
                        }
                    }

                    long var75;
                    String var10001;
                    String var10002;
                    label113:
                    {
                        var68 = var3;
                        var10001 = StringsKt.take(var2, 64);
                        var10002 = var4;
                        if (var17 != null) {
                            CloudConfigOrigin var10003 = var17.getCloudOrigin();
                            if (var10003 != null) {
                                Long var60 = var10003.getImportedAt();
                                long var18 = ((Number) var60).longValue();
                                String var20 = var4;
                                String var21 = var10001;
                                String var22 = var3;
                                boolean var23 = false;
                                boolean var24 = var18 > 0L;
                                var68 = var22;
                                var10001 = var21;
                                var10002 = var20;
                                Long var74 = var24 ? var60 : null;
                                if ((var24 ? var60 : null) != null) {
                                    var75 = var74;
                                    break label113;
                                }
                            }
                        }

                        var75 = Instant.now().toEpochMilli();
                    }

                    label106:
                    {
                        Object var26 = null;
                        short var27 = 256;
                        boolean var28 = false;
                        boolean var29 = var6;
                        String var30 = var1;
                        int var31 = var5;
                        boolean var32 = true;
                        long var33 = var75;
                        String var35 = var10002;
                        String var36 = var10001;
                        String var37 = var68;
                        var46 =
                                new CloudConfigOrigin(
                                        var37,
                                        var36,
                                        var35,
                                        var33,
                                        var32,
                                        var31,
                                        var30,
                                        var29,
                                        var28,
                                        var27,
                                        (DefaultConstructorMarker) var26);
                        JsonObject var53 = var7.deepCopy();
                        JsonObject var55 = var53;
                        boolean var57 = false;
                        var55.add(
                                "CloudOrigin",
                                (JsonElement) ((ConfigManager) var9).serializeCloudOrigin(var46));
                        var51 = var53;
                        if (var17 != null) {
                            var69 = var17.getName();
                            if (var69 != null) {
                                break label106;
                            }
                        }

                        var69 = ((ConfigManager) var9).availableCloudConfigName(var1);
                    }

                    String var54 = var69;
                    Path var56 = configPath.resolve(var54 + ".json");
                    Intrinsics.checkNotNull(var56);
                    var10002 = gson.toJson((JsonElement) var51);
                    Intrinsics.checkNotNullExpressionValue(var10002, "toJson(...)");
                    ((ConfigManager) var9).writeAtomically(var56, var10002);
                    ConfigManager var58 = (ConfigManager) var9;

                    Object var61;
                    try {
                        var61 = var58;
                        boolean var25 = false;
                        var61 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        ((ConfigManager) var61).parseConfig(var56));
                    } catch (Throwable var38) {
                        var61 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        ResultKt.createFailure(var38));
                    }

                    Object var59 = var61;
                    Throwable var70 =
                            InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                    var59);
                    if (var70 != null) {
                        Throwable var63 = var70;
                        boolean var64 = false;
                        if (var17 == null) {
                            Files.deleteIfExists(var56);
                        }

                        throw var63;
                    }

                    if (StringsKt.equals(activeConfigName, var54, true)) {
                        activeCloudOrigin = var46;
                    }

                    ((ConfigManager) var9).markVisibleConfigsDirty();
                    var71 = var54;
                }

                var9 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var71);
            } catch (Throwable var39) {
                var9 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var39));
            }

            Object var40 = var9;
            Throwable var72 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var40);
            if (var72 != null) {
                Throwable var43 = var72;
                Throwable var44 = var43;
                boolean var47 = false;
                logger.error("Failed to synchronize cloud config '" + var1 + "'", var44);
            }

            var40 = var40;
            return (String)
                    (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var40)
                            ? null
                            : var40);
        } else {
            return null;
        }
    }

    private final JsonElement serializeCloudSettingValue(ConfigManagerSettingUpdate var1) {
        Setting var2 = var1.getSetting();
        JsonElement var10000;
        if (var2 instanceof BooleanSetting) {
            Object var10002 = var1.getValue();
            Intrinsics.checkNotNull(
                    var10002, "null cannot be cast to non-null type kotlin.Boolean");
            var10000 = (JsonElement) (new JsonPrimitive((Boolean) var10002));
        } else if (var2 instanceof SliderSetting) {
            Object var3 = var1.getValue();
            Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Float");
            var10000 = (JsonElement) (new JsonPrimitive((Number) ((Float) var3)));
        } else if (var2 instanceof ModeSetting) {
            Object var4 = var1.getValue();
            Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.String");
            var10000 = (JsonElement) (new JsonPrimitive((String) var4));
        } else if (var2 instanceof TextSetting) {
            Object var5 = var1.getValue();
            Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.String");
            var10000 = (JsonElement) (new JsonPrimitive((String) var5));
        } else if (var2 instanceof BindSetting) {
            Object var6 = var1.getValue();
            Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Int");
            var10000 = (JsonElement) (new JsonPrimitive((Number) ((Integer) var6)));
        } else {
            if (!(var2 instanceof ColorSetting)) {
                throw new IllegalStateException(
                        ("Unsupported setting type: " + var1.getSetting().getClass().getName())
                                .toString());
            }

            Object var7 = var1.getValue();
            Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type java.awt.Color");
            var10000 = (JsonElement) (new JsonPrimitive((Number) ((Color) var7).getRGB()));
        }

        return var10000;
    }

    private final String availableCloudConfigName(String var1) {
        CharSequence var4 = (CharSequence) StringsKt.trim((CharSequence) var1).toString();
        Regex var5 = new Regex("[\\\\/:*?\"<>|\\p{Cntrl}]");
        String var6 = "";
        String var10000 = var5.replace(var4, var6);
        char[] var14 = new char[] {'.', ' '};
        String var15 = StringsKt.take(StringsKt.trimEnd(var10000, var14), 48);
        String var18 = var15;
        boolean var21 = false;
        var10000 =
                INSTANCE.isValidName(var18) && !StringsKt.equals(var18, "AutoLoad", true)
                        ? var15
                        : null;
        if (var10000 == null) {
            var10000 = "CloudConfig";
        }

        String var2 = var10000;
        Iterable var16 = (Iterable) this.getConfigNames();
        boolean var19 = false;
        Iterable var22 = var16;
        Collection var7 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
        boolean var8 = false;

        for (Object var10 : var22) {
            String var11 = (String) var10;
            Collection var13 = var7;
            boolean var12 = false;
            var10000 = var11.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            var13.add(var10000);
        }

        HashSet var3 = CollectionsKt.toHashSet((Iterable & List) var7);
        String var10001 = var2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
        if (!var3.contains(var10001)) {
            return var2;
        }

        for (int var17 = 2; var17 < 1000; var17++) {
            String var20 =
                    StringsKt.take(
                                    var2,
                                    RangesKt.coerceAtLeast(48 - String.valueOf(var17).length(), 1))
                            + var17;
            var10001 = var20.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10001, "toLowerCase(...)");
            if (!var3.contains(var10001) && this.isValidName(var20)) {
                return var20;
            }
        }

        return "Cloud" + System.currentTimeMillis();
    }

    private final float parseFloat(JsonElement var1) {
        JsonPrimitive var2 = this.requirePrimitive(var1);
        if (!var2.isNumber()) {
            boolean var8 = false;
            String var9 = "Expected number value";
            throw new IllegalArgumentException(var9.toString());
        }

        String var10000 = var2.getAsString();
        Intrinsics.checkNotNullExpressionValue(var10000, "getAsString(...)");
        Float var3 = StringsKt.toFloatOrNull(var10000);
        if (var3 != null) {
            Float var5 = var3;
            float var6 = ((Number) var5).floatValue();
            boolean var7 = false;
            Float var4 = Math.abs(var6) <= Float.MAX_VALUE ? var5 : null;
            if (var4 != null) {
                return var4;
            }
        }

        throw new IllegalStateException(("Invalid number value: " + var2.getAsString()).toString());
    }

    private static final Pair loadVisibleConfigs$lambda$2(File var0) {
        String var10000 = var0.getName();
        Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
        return TuplesKt.to(StringsKt.removeSuffix(var10000, (CharSequence) ".json"), var0.toPath());
    }

    private final boolean isInternalConfigFile(String var1) {
        return StringsKt.equals(var1, "drags.json", true)
                || StringsKt.equals(var1, "way.json", true)
                || StringsKt.equals(var1, "cloud_identity.json", true)
                || StringsKt.equals(var1, "main_menu.json", true)
                || StringsKt.equals(var1, "emote_wheel.json", true)
                || StringsKt.equals(var1, "menu_hints.json", true);
    }

    private final String parseString(JsonElement var1) {
        JsonPrimitive var2 = this.requirePrimitive(var1);
        if (!var2.isString()) {
            boolean var3 = false;
            String var4 = "Expected string value";
            throw new IllegalArgumentException(var4.toString());
        } else {
            String var10000 = var2.getAsString();
            Intrinsics.checkNotNullExpressionValue(var10000, "getAsString(...)");
            return var10000;
        }
    }

    private final JsonObject serializeCloudCompatibleModule(ConfigManagerModuleUpdate var1) {
        JsonObject var2 = new JsonObject();
        JsonObject var3 = var2;
        boolean var4 = false;
        Boolean var10000 = var1.getEnabled();
        if (var10000 != null) {
            boolean var5 = var10000;
            boolean var6 = false;
            var3.addProperty("enabled", var5);
        }

        Integer var9 = var1.getKey();
        if (var9 != null) {
            int var7 = ((Number) var9).intValue();
            boolean var8 = false;
            var3.addProperty("key", (Number) var7);
        }

        var3.add(
                "Settings",
                (JsonElement) INSTANCE.serializeCloudCompatibleSettings(var1.getSettings()));
        return var2;
    }

    private final String currentAuthor() {
        String var10000 = ProfileBridge.getUsername();
        Intrinsics.checkNotNullExpressionValue(var10000, "getUsername(...)");
        return var10000;
    }

    private final void ensureVisibleConfigsCache() {
        this.rebuildVisibleConfigs(false);
    }

    private final String readAuthor(JsonObject var1) {
        JsonElement var2 = var1.get("Author");
        if (var2 != null) {
            JsonElement var4 = var2;
            JsonElement var5 = var4;
            boolean var6 = false;
            JsonElement var3 = var5.isJsonPrimitive() ? var4 : null;
            if (var3 != null) {
                String var13 = var3.getAsString();
                if (var13 != null) {
                    String var15 = var13;
                    String var7 = var15;
                    boolean var8 = false;
                    String var14 = !StringsKt.isBlank((CharSequence) var7) ? var15 : null;
                    if (var14 != null) {
                        return var14;
                    }
                }
            }
        }

        String var10000;
        label49:
        {
            JsonElement var16 = var1.get("Author");
            if (var16 != null) {
                JsonElement var9 = var16;
                JsonElement var10 = var9;
                boolean var11 = false;
                JsonElement var17 = var10.isJsonPrimitive() ? var9 : null;
                if (var17 != null) {
                    String var18 = var17.getAsString();
                    if (var18 != null) {
                        String var19 = var18;
                        String var20 = var19;
                        boolean var12 = false;
                        var10000 = !StringsKt.isBlank((CharSequence) var20) ? var19 : null;
                        break label49;
                    }
                }
            }

            var10000 = null;
        }

        if (var10000 == null) {
            var10000 = "Unknown";
        }

        return var10000;
    }

    public final boolean isConfigActive(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        return activeConfigName != null ? StringsKt.equals(activeConfigName, var1, true) : false;
    }

    private final JsonObject findModuleJson(JsonObject var1, ClientModule var2) {
        Iterable var4 = (Iterable) var2.acceptedConfigKeys();
        boolean var5 = false;
        Iterable var6 = var4;
        Collection var7 = (Collection) (new ArrayList());
        boolean var8 = false;

        for (Object var10 : var6) {
            int var35;
            label67:
            {
                String var11 = (String) var10;
                boolean var12 = false;
                if (!StringsKt.equals(var11, var2.getConfigKey(), true)) {
                    Iterable var13 = (Iterable) ModuleManager.INSTANCE.getModules();
                    boolean var14 = false;
                    if (var13 instanceof Collection && ((Collection) var13).isEmpty()) {
                        var35 = 0;
                    } else {
                        int var15 = 0;

                        for (Object var17 : var13) {
                            ClientModule var18 = (ClientModule) var17;
                            boolean var19 = false;
                            Iterable var20 = (Iterable) var18.acceptedConfigKeys();
                            boolean var21 = false;
                            boolean var10000;
                            if (var20 instanceof Collection && ((Collection) var20).isEmpty()) {
                                var10000 = false;
                            } else {
                                Iterator var22 = var20.iterator();

                                while (true) {
                                    if (!var22.hasNext()) {
                                        var10000 = false;
                                        break;
                                    }

                                    Object var23 = var22.next();
                                    String var24 = (String) var23;
                                    boolean var25 = false;
                                    if (StringsKt.equals(var24, var11, true)) {
                                        var10000 = true;
                                        break;
                                    }
                                }
                            }

                            if (var10000) {
                                if (++var15 < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        }

                        var35 = var15;
                    }

                    if (var35 != 1) {
                        var35 = 0;
                        break label67;
                    }
                }

                var35 = 1;
            }

            if (var35 != 0) {
                var7.add(var10);
            }
        }

        List var3 = (List) var7;
        var4 = (Iterable) var3;
        var5 = false;

        for (Object var29 : var4) {
            String var30 = (String) var29;
            boolean var31 = false;
            JsonObject var36 = INSTANCE.readObject(var1, var30);
            if (var36 != null) {
                JsonObject var32 = var36;
                boolean var33 = false;
                return var32;
            }
        }

        return null;
    }

    private final String canonicalJson(JsonElement var1) {
        String var10000;
        if (var1.isJsonNull()) {
            var10000 = "null";
        } else if (var1.isJsonArray()) {
            JsonArray var7 = var1.getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(var7, "getAsJsonArray(...)");
            JsonArray var2 = var7;
            KFunction var3 = (KFunction) (new ConfigManagerCanonicalJsonAdapter(this));
            var10000 =
                    KotlinDefaults.joinToString$default(
                            (Iterable) var2,
                            (CharSequence) ",",
                            (CharSequence) "[",
                            (CharSequence) "]",
                            0,
                            null,
                            (Function1) var3,
                            24,
                            null);
        } else if (var1.isJsonObject()) {
            Set var8 = var1.getAsJsonObject().entrySet();
            Intrinsics.checkNotNullExpressionValue(var8, "entrySet(...)");
            Iterable var4 = (Iterable) var8;
            boolean var6 = false;
            var10000 =
                    KotlinDefaults.joinToString$default(
                            (Iterable)
                                    CollectionsKt.sortedWith(
                                            var4, new ConfigManagerCanonicalJsonComparator()),
                            (CharSequence) ",",
                            (CharSequence) "{",
                            (CharSequence) "}",
                            0,
                            null,
                            (Function1<Entry, CharSequence>) ConfigManager::canonicalJson$lambda$0,
                            24,
                            null);
        } else if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
            BigDecimal var5 =
                    new BigDecimal(var1.getAsJsonPrimitive().getAsString()).stripTrailingZeros();
            if (var5.compareTo(BigDecimal.ZERO) == 0) {
                var10000 = "0";
            } else {
                var10000 = var5.toPlainString();
                Intrinsics.checkNotNullExpressionValue(var10000, "toPlainString(...)");
            }
        } else {
            var10000 = var1.toString();
            Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        }

        return var10000;
    }

    @NotNull
    public final List<String> getVisibleConfigNames() {
        this.ensureVisibleConfigsCache();
        return visibleConfigNamesCache;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ JsonObject serializeConfig$default(
            ConfigManager configManager,
            String string,
            CloudConfigOrigin cloudConfigOrigin,
            int n,
            Object object) {
        if ((n & 2) != 0) {
            cloudConfigOrigin = null;
        }
        return configManager.serializeConfig(string, cloudConfigOrigin);
    }

    public static final /* synthetic */ float access$parseFloat(
            ConfigManager configManager, JsonElement jsonElement) {
        return configManager.parseFloat(jsonElement);
    }

    public static final /* synthetic */ int access$parseInt(
            ConfigManager configManager, JsonElement jsonElement) {
        return configManager.parseInt(jsonElement);
    }

    public static final /* synthetic */ String access$canonicalJson(
            ConfigManager configManager, JsonElement jsonElement) {
        return configManager.canonicalJson(jsonElement);
    }

    public static final /* synthetic */ boolean access$parseBoolean(
            ConfigManager configManager, JsonElement jsonElement) {
        return configManager.parseBoolean(jsonElement);
    }

    public static /* synthetic */ boolean markOwnedCloudConfig$default(
            ConfigManager configManager,
            String string,
            String string2,
            String string3,
            String string4,
            int n,
            String string5,
            Boolean bl,
            int n2,
            Object object) {
        if ((n2 & 0x20) != 0) {
            string5 = string;
        }
        if ((n2 & 0x40) != 0) {
            bl = null;
        }
        return configManager.markOwnedCloudConfig(
                string, string2, string3, string4, n, string5, bl);
    }

    public static final /* synthetic */ boolean access$isInternalConfigFile(
            ConfigManager configManager, String string) {
        return configManager.isInternalConfigFile(string);
    }

    public static /* synthetic */ String lamda$load$1_720f29f0() {
        return "name";
    }

    public static /* synthetic */ String lamda$load$2_7b3fd68e(String string) {
        return string + ".json";
    }

    public static /* synthetic */ String lamda$load$3_7612a64b() {
        return AUTO_LOAD_CONFIG;
    }

    public static /* synthetic */ String lamda$load$4_2db6d66d() {
        return AUTO_LOAD_CONFIG;
    }

    public static /* synthetic */ String lamda$load$5_26fd2a82() {
        return AUTO_LOAD_CONFIG;
    }

    public static /* synthetic */ String lamda$load$6_23f31375(String string) {
        return "Failed to load config '" + string + "'";
    }

    public static /* synthetic */ String lamda$save$1_4bec8704() {
        return "name";
    }

    public static /* synthetic */ String lamda$save$2_65d3d7d7() {
        return AUTO_LOAD_CONFIG;
    }

    public static /* synthetic */ String lamda$save$3_296ca76c(String string) {
        return "Refusing to copy active Cloud config into local config '" + string + "'";
    }

    public static /* synthetic */ String lamda$save$4_129e564f(String string) {
        return string + ".json";
    }

    public static /* synthetic */ String lamda$save$5_3d6527bf() {
        return AUTO_LOAD_CONFIG;
    }

    public static /* synthetic */ String lamda$save$6_46f322ab() {
        return "toJson(...)";
    }

    public static /* synthetic */ String lamda$save$7_ae8aade(String string) {
        return "Failed to save config '" + string + "'";
    }

    public static /* synthetic */ String lamda$save$8_6a24b9e2() {
        return AUTO_LOAD_CONFIG;
    }

    private static final java.util.function.Predicate<Object> rain$config$filter(
            Function1 rain$configFunction) {
        return (rain$configPath) ->
                ConfigManager.migrateLegacyConfigs$lambda$0$1(rain$configFunction, rain$configPath);
    }

    private static final java.util.function.Consumer<Object> rain$config$consume(
            Function1 rain$configFunction) {
        return (rain$configPath) ->
                ConfigManager.migrateLegacyConfigs$lambda$0$3(rain$configFunction, rain$configPath);
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> Path rain$configIO$move(
            Path from, Path to, java.nio.file.CopyOption... options) throws E {
        try {
            return java.nio.file.Files.move(from, to, options);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> Path rain$configIO$moveAtomic(
            Path from, Path to, java.nio.file.CopyOption... options)
            throws java.nio.file.AtomicMoveNotSupportedException, E {
        try {
            return java.nio.file.Files.move(from, to, options);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> Path rain$configIO$createTempFile(
            Path dir,
            String prefix,
            String suffix,
            java.nio.file.attribute.FileAttribute<?>... attrs)
            throws E {
        try {
            return java.nio.file.Files.createTempFile(dir, prefix, suffix, attrs);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> boolean rain$configIO$deleteIfExists(Path path) throws E {
        try {
            return java.nio.file.Files.deleteIfExists(path);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> java.security.MessageDigest rain$configIO$getDigest(
            String algorithm) throws E {
        try {
            return java.security.MessageDigest.getInstance(algorithm);
        } catch (java.security.NoSuchAlgorithmException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> java.util.stream.Stream<Path> rain$configIO$list(Path path)
            throws E {
        try {
            return java.nio.file.Files.list(path);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> Path rain$configIO$createDirectories(
            Path path, java.nio.file.attribute.FileAttribute<?>... attrs) throws E {
        try {
            return java.nio.file.Files.createDirectories(path, attrs);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> Path rain$configIO$writeString(
            Path path, CharSequence text, java.nio.file.OpenOption... options) throws E {
        try {
            return java.nio.file.Files.writeString(path, text, options);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> long rain$configIO$size(Path path) throws E {
        try {
            return java.nio.file.Files.size(path);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> java.io.InputStream rain$configIO$newInputStream(
            Path path, java.nio.file.OpenOption... options) throws E {
        try {
            return java.nio.file.Files.newInputStream(path, options);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> byte[] rain$configIO$readNBytes(
            java.io.InputStream input, int count) throws E {
        try {
            return input.readNBytes(count);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    static {
        String[] var0 = new String[] {"CON", "PRN", "AUX", "NUL"};
        Set var10000 = SetsKt.setOf(var0);
        Iterable var11 = (Iterable) (new IntRange(1, 9));
        Set var10 = var10000;
        boolean var1 = false;
        Iterable var2 = var11;
        Collection var3 = (Collection) (new ArrayList());
        boolean var4 = false;
        Iterator var5 = var2.iterator();
        while (var5.hasNext()) {
            int var6 = ((IntIterator) var5).nextInt();
            int var7 = var6;
            boolean var8 = false;
            String[] var9 = new String[] {"COM" + var7, "LPT" + var7};
            Iterable var14 = (Iterable) CollectionsKt.listOf(var9);
            CollectionsKt.addAll(var3, var14);
        }
        INSTANCE = new ConfigManager();
        manualConfigNameRegex = new Regex("^[A-Za-z]+$");
        reservedWindowsNames = SetsKt.plus(var10, (Iterable & List) var3);
        logger = LoggerFactory.getLogger("Rain Config");
        gson = new GsonBuilder().setPrettyPrinting().create();
        String var15 = System.getProperty("user.dir");
        String[] var12 = new String[] {"Rain", "other"};
        Path var16 = Paths.get(var15, var12);
        Intrinsics.checkNotNullExpressionValue(var16, "get(...)");
        legacyConfigPath = var16;
        String var17 = System.getProperty("user.dir");
        String[] var13 = new String[] {"Rain", "configs"};
        Path var18 = Paths.get(var17, var13);
        Intrinsics.checkNotNullExpressionValue(var18, "get(...)");
        configPath = var18;
        Path var19 = legacyConfigPath.resolve("selected_config.txt");
        Intrinsics.checkNotNullExpressionValue(var19, "resolve(...)");
        selectedConfigPath = var19;
        visibleConfigsCache = CollectionsKt.emptyList();
        visibleConfigNamesCache = CollectionsKt.emptyList();
        visibleConfigsDirty = true;
        INSTANCE.ensureConfigDirectory();
        INSTANCE.restoreMisplacedInternalFiles();
        INSTANCE.migrateLegacyConfigs();
        selectedConfigName = INSTANCE.readSelectedConfigName();
    }
}
