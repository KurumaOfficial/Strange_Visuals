package kotakbaz.rain.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.ui.hud.DraggableElement;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class DraggableConfigStore {
    @NotNull private final Gson gson;
    @NotNull private final LinkedHashMap<String, DraggableElement> draggables = new LinkedHashMap();
    @NotNull public static final DraggableConfigStoreCompanion Companion;
    @NotNull @JvmField public static final DraggableConfigStore INSTANCE;

    @NotNull
    private final File configFile =
            new File(System.getProperty("user.dir"), "Rain/other/drags.json");

    private DraggableConfigStore() {
        super();
        Gson gson =
                new GsonBuilder()
                        .setPrettyPrinting()
                        .excludeFieldsWithoutExposeAnnotation()
                        .create();
        Intrinsics.checkNotNullExpressionValue(gson, "create(...)");
        this.gson = gson;
    }

    public final void load() {
        block5:
        {
            Object object;
            if (!this.configFile.exists()) {
                this.ensureParentDirectory();
                return;
            }
            Object object2 = this;
            try {
                Map map;
                Object rain$originalResultCompanion = Result.Companion;
                object = object2;
                boolean bl = false;
                String string =
                        Files.readString(((DraggableConfigStore) object).configFile.toPath());
                Map map2 =
                        (Map)
                                ((DraggableConfigStore) object)
                                        .gson.fromJson(
                                                string,
                                                new DraggableConfigStoreLoadTypeToken().getType());
                if (map2 == null) {
                    return;
                }
                Map map3 = map = map2;
                boolean bl2 = false;
                Iterator iterator2 = map3.entrySet().iterator();
                while (iterator2.hasNext()) {
                    DraggableElement draggableElement;
                    Map.Entry entry;
                    Map.Entry entry2 = entry = (Map.Entry) iterator2.next();
                    boolean bl3 = false;
                    String string2 = (String) entry2.getKey();
                    DraggableElement draggableElement2 = (DraggableElement) entry2.getValue();
                    if ((draggableElement = ((DraggableConfigStore) object).draggables.get(string2))
                            == null) continue;
                    draggableElement.restoreTo(draggableElement2.getX(), draggableElement2.getY());
                    ((Map) ((DraggableConfigStore) object).draggables)
                            .put(string2, draggableElement);
                }
                object = InlineResult.constructor_impl(Unit.INSTANCE);
            } catch (Throwable throwable) {
                Object rain$originalResultCompanion = Result.Companion;
                object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            object2 = object;
            Throwable throwable = InlineResult.exceptionOrNull_impl(object2);
            if (throwable == null) break block5;
            Object object3 = object = throwable;
            boolean bl = false;
            ((Throwable) object3).printStackTrace();
        }
    }

    @NotNull
    public final DraggableElement create(
            @NotNull ClientModule clientModule, @NotNull String string, float f, float f2) {
        Intrinsics.checkNotNullParameter(clientModule, "module");
        Intrinsics.checkNotNullParameter(string, "name");
        DraggableElement draggableElement = new DraggableElement(clientModule, string, f, f2);
        ((Map) this.draggables).put(string, draggableElement);
        return draggableElement;
    }

    public final synchronized boolean save() {
        Object object;
        Path path = this.configFile.toPath();
        if (!path.getFileSystem().isOpen()) {
            System.err.println("File system closed. Could not save drag data.");
            return false;
        }
        Path path2 = path.resolveSibling(path.getFileName() + ".tmp");
        Object object2 = this;
        try {
            Object rain$originalResultCompanion = Result.Companion;
            object = object2;
            boolean bl = false;
            ((DraggableConfigStore) object).ensureParentDirectory();
            String rain$originalDragJson =
                    ((DraggableConfigStore) object)
                            .gson.toJson(((DraggableConfigStore) object).draggables);
            Object object3 =
                    new OpenOption[] {
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE
                    };
            Files.writeString(path2, (CharSequence) rain$originalDragJson, (OpenOption[]) object3);
            try {
                object3 =
                        new CopyOption[] {
                            StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING
                        };
                object3 = Files.move(path2, path, (CopyOption[]) object3);
            } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                CopyOption[] copyOptionArray =
                        new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                object3 = Files.move(path2, path, copyOptionArray);
            }
            object = InlineResult.constructor_impl(object3);
        } catch (Throwable throwable) {
            Object rain$originalResultCompanion = Result.Companion;
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        Throwable throwable = InlineResult.exceptionOrNull_impl(object2);
        if (throwable != null) {
            Object object4 = object = throwable;
            boolean bl = false;
            ((Throwable) object4).printStackTrace();
        }
        boolean bl = InlineResult.isSuccess_impl(object2);
        object2 = this;
        try {
            Object rain$originalResultCompanion = Result.Companion;
            object = (DraggableConfigStore) object2;
            boolean bl2 = false;
            object = InlineResult.constructor_impl(Files.deleteIfExists(path2));
        } catch (Throwable throwable2) {
            Object rain$originalResultCompanion = Result.Companion;
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable2));
        }
        return bl;
    }

    @NotNull
    public final LinkedHashMap<String, DraggableElement> getDraggables() {
        return this.draggables;
    }

    private final void ensureParentDirectory() {
        try {

            block0:
            {
                File rain$parentFile = this.configFile.getParentFile();
                if (rain$parentFile == null) break block0;
                Path rain$parentPath = rain$parentFile.toPath();
                if (rain$parentPath == null) break block0;
                Path comparable2 = rain$parentPath;
                boolean bl = false;
                Files.createDirectories(comparable2, new FileAttribute[0]);
            }

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    static {
        Companion = new DraggableConfigStoreCompanion(null);
        INSTANCE = new DraggableConfigStore();
    }
}
