package kotakbaz.rain.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.compat.InlineResult;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;

import net.fabricmc.loader.api.FabricLoader;

import org.jetbrains.annotations.NotNull;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

public final class ClickGuiConfigStore {
    @NotNull private static final String STOP_HINT_DISMISSED_KEY = "stopHintDismissed";
    @NotNull private static final Lazy path$delegate;
    @NotNull public static final ClickGuiConfigStore INSTANCE;
    private static volatile boolean loaded;
    private static volatile boolean stopHintDismissed;

    private ClickGuiConfigStore() {}

    private final void write() {
        java.nio.file.Path var21;

        Path var1 = this.getPath().getParent();
        Path var2 = this.getPath().resolveSibling(this.getPath().getFileName() + "");
        ClickGuiConfigStore var3 = this;

        try {
            ClickGuiConfigStore var14 = var3;
            boolean var5 = false;
            Files.createDirectories(var1);
            JsonObject var6 = new JsonObject();
            JsonObject var7 = var6;
            boolean var8 = false;
            var7.addProperty("stopHintDismissed", stopHintDismissed);
            JsonObject var9 = var6;
            CharSequence var10001 = (CharSequence) var9.toString();
            Charset var10002 = StandardCharsets.UTF_8;
            OpenOption[] var20 =
                    new OpenOption[] {
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE
                    };
            Files.writeString(var2, var10001, var10002, var20);

            try {
                Path var25 = var14.getPath();
                CopyOption[] var22 =
                        new CopyOption[] {
                            StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING
                        };
                var21 = Files.move(var2, var25, var22);
            } catch (AtomicMoveNotSupportedException var11) {
                Path var24 = var14.getPath();
                CopyOption[] var23 = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                var21 = Files.move(var2, var24, var23);
            }

            Object var15 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var21);
        } catch (Throwable var12) {
            Object var4 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var12));
        }

        var3 = this;

        try {
            Object var17 = var3;
            boolean var19 = false;
            var17 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            Files.deleteIfExists(var2));
        } catch (Throwable var10) {
            Object var16 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var10));
        }
    }

    private static final Path path_delegate$lambda$0() {
        return FabricLoader.getInstance()
                .getGameDir()
                .toAbsolutePath()
                .normalize()
                .resolve("Rain")
                .resolve("other")
                .resolve("emote_wheel.json");
    }

    private final void loadIfNeeded() {
        if (!loaded) {
            loaded = true;
            ClickGuiConfigStore var1 = this;

            Object var2;
            try {
                var2 = var1;
                boolean var3 = false;
                boolean var10000;
                if (!Files.isRegularFile(
                        ((ClickGuiConfigStore) var2).getPath(), new LinkOption[0])) {
                    var10000 = false;
                } else {
                    label54:
                    {
                        JsonElement var4 =
                                JsonParser.parseString(
                                                Files.readString(
                                                        ((ClickGuiConfigStore) var2).getPath(),
                                                        StandardCharsets.UTF_8))
                                        .getAsJsonObject()
                                        .get("stopHintDismissed");
                        if (var4 != null) {
                            JsonElement var5 = var4;
                            JsonElement var6 = var5;
                            boolean var7 = false;
                            JsonElement var8 =
                                    var6.isJsonPrimitive() && var6.getAsJsonPrimitive().isBoolean()
                                            ? var5
                                            : null;
                            if (var8 != null) {
                                var10000 = var8.getAsBoolean();
                                break label54;
                            }
                        }

                        var10000 = false;
                    }
                }

                var2 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var10000);
            } catch (Throwable var9) {
                var2 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var9));
            }

            Object var10 = var2;
            Boolean var12 = false;
            stopHintDismissed =
                    (Boolean)
                            (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var10)
                                    ? var12
                                    : var10);
        }
    }

    private final Path getPath() {
        Lazy var1 = path$delegate;
        return (Path) var1.getValue();
    }

    public final synchronized void dismissStopHint() {
        this.loadIfNeeded();
        if (!stopHintDismissed) {
            stopHintDismissed = true;
            this.write();
        }
    }

    public final synchronized boolean showStopHint() {
        this.loadIfNeeded();
        return !stopHintDismissed;
    }

    static {
        INSTANCE = new ClickGuiConfigStore();
        path$delegate = LazyKt.lazy(ClickGuiConfigStore::path_delegate$lambda$0);
    }
}
