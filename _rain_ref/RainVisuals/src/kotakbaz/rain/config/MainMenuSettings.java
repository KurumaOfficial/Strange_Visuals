package kotakbaz.rain.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import kotakbaz.rain.compat.InlineResult;

import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;

import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;

public final class MainMenuSettings {
    @NotNull private static final Path configPath;
    @NotNull public static final MainMenuSettings INSTANCE;
    @NotNull private static final String CUSTOM_MENU_ENABLED_KEY = "customMenuEnabled";
    private static final Gson gson;
    @NotNull private static final String BACKGROUND_INDEX_KEY = "backgroundIndex";

    static {
        INSTANCE = new MainMenuSettings();
        gson = new GsonBuilder().setPrettyPrinting().create();
        String[] stringArray = new String[3];
        stringArray[0] = "Rain";
        stringArray[1] = "other";
        stringArray[2] = "main_menu.json";
        Path path = Paths.get(System.getProperty("user.dir"), stringArray);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        configPath = path;
    }

    private final JsonObject readData() {
        Object object;
        if (!Files.isRegularFile(configPath, new LinkOption[0])) {
            return new JsonObject();
        }
        Object object2 = this;
        try {
            object = object2;
            boolean bl = false;
            object =
                    InlineResult.constructor_impl(
                            gson.fromJson(Files.readString(configPath), JsonObject.class));
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        JsonObject jsonObject =
                (JsonObject) (InlineResult.isFailure_impl(object2) ? null : object2);
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        return jsonObject;
    }

    @JvmStatic
    public static final synchronized void setCustomMenuEnabled(boolean bl) {
        JsonObject jsonObject = INSTANCE.readData();
        JsonObject jsonObject2 = jsonObject;
        boolean bl2 = false;
        jsonObject2.addProperty(CUSTOM_MENU_ENABLED_KEY, bl);
        JsonObject jsonObject3 = jsonObject;
        INSTANCE.writeData(jsonObject3);
    }

    public final synchronized void saveBackgroundIndex(int n, int n2) {
        JsonObject jsonObject;
        if (n2 <= 0) {
            return;
        }
        JsonObject jsonObject2 = jsonObject = this.readData();
        boolean bl = false;
        jsonObject2.addProperty(BACKGROUND_INDEX_KEY, RangesKt.coerceIn(n, 0, n2 + -1));
        JsonObject jsonObject3 = jsonObject;
        this.writeData(jsonObject3);
    }

    private final void writeData(JsonObject jsonObject) {
        Object object;
        Path path = configPath.resolveSibling(configPath.getFileName() + ".tmp");
        Object object2 = this;
        try {
            object = object2;
            boolean bl = false;
            Files.createDirectories(configPath.getParent(), new FileAttribute[0]);
            Object object3 =
                    new OpenOption[] {
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE
                    };
            Files.writeString(path, (CharSequence) gson.toJson(jsonObject), (OpenOption[]) object3);
            try {
                object3 =
                        new CopyOption[] {
                            StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING
                        };
                object3 = Files.move(path, configPath, (CopyOption[]) object3);
            } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                CopyOption[] copyOptionArray =
                        new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                object3 = Files.move(path, configPath, copyOptionArray);
            }
            object = InlineResult.constructor_impl(object3);
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        Throwable throwable = InlineResult.exceptionOrNull_impl(object2);
        if (throwable != null) {
            Object object4 = object = throwable;
            boolean bl = false;
            ((Throwable) object4).printStackTrace();
        }
        object2 = this;
        try {
            object = (MainMenuSettings) object2;
            boolean bl = false;
            object = InlineResult.constructor_impl(Files.deleteIfExists(path));
        } catch (Throwable throwable2) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable2));
        }
    }

    public final synchronized int loadBackgroundIndex(int n) {
        Object object;
        if (n <= 0) {
            return 0;
        }
        Object object2 = this;
        try {
            object = object2;
            boolean bl = false;
            JsonElement jsonElement =
                    ((MainMenuSettings) object).readData().get(BACKGROUND_INDEX_KEY);
            object =
                    InlineResult.constructor_impl(jsonElement != null ? jsonElement.getAsInt() : 0);
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        object = 0;
        int n2 = ((Number) (InlineResult.isFailure_impl(object2) ? object : object2)).intValue();
        return RangesKt.coerceIn(n2, 0, n + -1);
    }

    private MainMenuSettings() {
        super();
    }

    @JvmStatic
    public static final synchronized boolean isCustomMenuEnabled() {
        Object object;
        Object object2 = INSTANCE;
        try {
            object = object2;
            boolean bl = false;
            JsonElement jsonElement =
                    ((MainMenuSettings) object).readData().get(CUSTOM_MENU_ENABLED_KEY);
            object =
                    InlineResult.constructor_impl(
                            jsonElement != null ? jsonElement.getAsBoolean() : true);
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        object = true;
        return (Boolean) (InlineResult.isFailure_impl(object2) ? object : object2);
    }
}
