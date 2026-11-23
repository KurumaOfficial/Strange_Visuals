package kotakbaz.rain.friend;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import kotakbaz.rain.account.PlayerSkinCache;
import kotakbaz.rain.client.Initializable;
import kotakbaz.rain.compat.InlineResult;

import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class FriendManager implements Initializable {
    @NotNull private static final String ADDED_AT_KEY = "addedAt";
    @NotNull private static final String NAME_KEY = "name";
    @NotNull private static final String FRIENDS_KEY = "friends";
    @NotNull private static final LinkedHashMap<String, FriendManagerFriendEntry> friendsByName;
    @NotNull public static final FriendManager INSTANCE;
    @NotNull private static final Path filePath;
    private static final Gson gson;
    private static final DateTimeFormatter dateFormatter;
    @Nullable private static List<FriendManagerFriendEntry> sortedEntriesCache;
    @NotNull private static final String PIN_KEY = "pin";

    @NotNull
    public final List<String> getFriends() {
        Iterable iterable = this.sortedEntries();
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        boolean bl2 = false;
        for (Object t : iterable2) {
            FriendManagerFriendEntry friendManagerFriendEntry = (FriendManagerFriendEntry) t;
            Collection collection2 = collection;
            boolean bl3 = false;
            collection2.add(friendManagerFriendEntry.getName());
        }
        return (List) collection;
    }

    static {
        INSTANCE = new FriendManager();
        gson = new GsonBuilder().setPrettyPrinting().create();
        dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yy", Locale.ROOT);
        friendsByName = new LinkedHashMap();
        String[] stringArray = new String[2];
        stringArray[0] = "Rain";
        stringArray[1] = "friends.json";
        Path path = Paths.get(System.getProperty("user.dir"), stringArray);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        filePath = path;
    }

    private final List<FriendManagerFriendEntry> sortedEntries() {
        List<FriendManagerFriendEntry> list = sortedEntriesCache;
        if (list != null) {
            List<FriendManagerFriendEntry> list2 = list;
            boolean bl = false;
            return list2;
        }
        Collection<FriendManagerFriendEntry> collection = friendsByName.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Iterable<FriendManagerFriendEntry> entries = collection;
        boolean bl = false;
        List<FriendManagerFriendEntry> list3 =
                CollectionsKt.sortedWith(entries, new FriendManagerSortedEntriesComparator());
        List<FriendManagerFriendEntry> list4 = list3;
        boolean bl2 = false;
        sortedEntriesCache = list4;
        return list3;
    }

    private final String sanitizeDate(String string) {
        Object object;
        String string2;
        block6:
        {
            block5:
            {
                String string3;
                string2 = string;
                if (string2 == null
                        || (string2 = ((Object) StringsKt.trim((CharSequence) string2)).toString())
                                == null) break block5;
                String string4 = string3 = string2;
                boolean bl = false;
                string2 = ((CharSequence) string4).length() > 0 ? string3 : null;
                if (string2 != null) break block6;
            }
            return null;
        }
        String string5 = string2;
        Object object2 = this;
        try {
            object = object2;
            boolean bl = false;
            object =
                    InlineResult.constructor_impl(
                            LocalDate.parse(string5, dateFormatter).format(dateFormatter));
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        object2 = object;
        return (String) (InlineResult.isFailure_impl(object2) ? null : object2);
    }

    private final boolean loadFriends(JsonArray jsonArray) {
        boolean bl = false;
        Iterable iterable = jsonArray;
        boolean bl2 = false;
        for (Object t : iterable) {
            String string;
            boolean bl3;
            JsonObject jsonObject;
            JsonElement jsonElement = (JsonElement) t;
            boolean bl4 = false;
            if (jsonElement.isJsonPrimitive()) {
                String primitiveName = INSTANCE.sanitizeName(jsonElement.getAsString());
                if (primitiveName == null) continue;
                friendsByName.putIfAbsent(
                        INSTANCE.normalize(primitiveName),
                        new FriendManagerFriendEntry(
                                primitiveName, INSTANCE.currentDate(), false, 4, null));
                bl = true;
                continue;
            }
            if (!jsonElement.isJsonObject()) continue;
            jsonObject = jsonElement.getAsJsonObject();
            JsonElement jsonElement2 = jsonObject.get(NAME_KEY);
            String loadedName =
                    INSTANCE.sanitizeName(jsonElement2 != null ? jsonElement2.getAsString() : null);
            if (loadedName == null) continue;
            string = loadedName;
            JsonElement jsonElement3 = jsonObject.get(ADDED_AT_KEY);
            String string2 =
                    INSTANCE.sanitizeDate(jsonElement3 != null ? jsonElement3.getAsString() : null);
            JsonElement jsonElement4 = jsonObject.get(PIN_KEY);
            boolean bl5 = bl3 = jsonElement4 != null ? jsonElement4.getAsBoolean() : false;
            if (string2 == null) {
                bl = true;
            }
            if (!jsonObject.has(PIN_KEY)) {
                bl = true;
            }
            String string3 = INSTANCE.normalize(string);
            String string4 = string2;
            if (string4 == null) {
                string4 = INSTANCE.currentDate();
            }
            friendsByName.putIfAbsent(string3, new FriendManagerFriendEntry(string, string4, bl3));
        }
        return bl;
    }

    @Override
    public void load() {
        this.ensureDirectory();
        if (!Files.isRegularFile(filePath)) return;
        LinkedHashMap<String, FriendManagerFriendEntry> previous =
                new LinkedHashMap<>(friendsByName);
        try {
            if (Files.size(filePath) > 1024L * 1024L)
                throw new java.io.IOException("Friends file exceeds 1 MiB");
            JsonElement root = com.google.gson.JsonParser.parseString(Files.readString(filePath));
            JsonArray array =
                    root.isJsonArray()
                            ? root.getAsJsonArray()
                            : root.isJsonObject()
                                    ? root.getAsJsonObject().getAsJsonArray(FRIENDS_KEY)
                                    : null;
            if (array == null) throw new java.io.IOException("Friends list is missing");
            friendsByName.clear();
            boolean migrated = this.loadFriends(array);
            this.invalidateSortedEntries();
            if (migrated) this.save();
        } catch (Exception error) {
            friendsByName.clear();
            friendsByName.putAll(previous);
            this.invalidateSortedEntries();
            org.slf4j.LoggerFactory.getLogger("Rain Friends").warn("Cannot read friends", error);
        }
    }

    @NotNull
    public final List<FriendManagerFriendEntry> getFriendEntries() {
        return this.sortedEntries();
    }

    private final boolean save() {
        Object object;
        Object object2;
        this.ensureDirectory();
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Iterable<FriendManagerFriendEntry> entries = this.sortedEntries();
        boolean bl = false;
        Iterator<FriendManagerFriendEntry> iterator2 = entries.iterator();
        while (iterator2.hasNext()) {
            object2 = iterator2.next();
            FriendManagerFriendEntry friendManagerFriendEntry = (FriendManagerFriendEntry) object2;
            boolean bl2 = false;
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty(NAME_KEY, friendManagerFriendEntry.getName());
            jsonObject2.addProperty(ADDED_AT_KEY, friendManagerFriendEntry.getAddedAt());
            jsonObject2.addProperty(PIN_KEY, friendManagerFriendEntry.getPin());
            jsonArray.add(jsonObject2);
        }
        jsonObject.add(FRIENDS_KEY, jsonArray);
        Object object3 = this;
        try {
            object = (FriendManager) object3;
            boolean bl3 = false;
            OpenOption[] options =
                    new OpenOption[] {
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE
                    };
            object =
                    InlineResult.constructor_impl(
                            Files.writeString(
                                    filePath, (CharSequence) gson.toJson(jsonObject), options));
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        return InlineResult.isSuccess_impl(object);
    }

    private FriendManager() {
        super();
    }

    private final void invalidateSortedEntries() {
        sortedEntriesCache = null;
    }

    @Nullable
    public final FriendManagerFriendEntry getFriend(@Nullable String string) {
        String string2 = this.sanitizeName(string);
        if (string2 == null) {
            return null;
        }
        String string3 = string2;
        return friendsByName.get(this.normalize(string3));
    }

    private final String currentDate() {
        String string = LocalDate.now().format(dateFormatter);
        Intrinsics.checkNotNullExpressionValue(string, "format(...)");
        return string;
    }

    // Compile-only exception representation; RestoreVisualCheckedIO_v1 restores the original call.
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> Path rain$friendsDirectory(
            Path path, FileAttribute<?>... attrs) throws E {
        try {
            return Files.createDirectories(path, attrs);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    private final void ensureDirectory() {
        rain$friendsDirectory(filePath.getParent(), new FileAttribute[0]);
    }

    private final String normalize(String string) {
        String string2 = string;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String string3 = string2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
        return string3;
    }

    public final boolean isFriend(@Nullable String string) {
        String string2 = this.sanitizeName(string);
        if (string2 == null) {
            return false;
        }
        String string3 = string2;
        return friendsByName.containsKey(this.normalize(string3));
    }

    @NotNull
    public final FriendManagerAddResult add(@NotNull String var1) {
        String name = this.sanitizeName(var1);
        if (name == null || name.length() > 64 || name.chars().anyMatch(Character::isISOControl))
            return FriendManagerAddResult.INVALID_NAME;
        String key = this.normalize(name);
        if (friendsByName.containsKey(key)) return FriendManagerAddResult.ALREADY_ADDED;
        friendsByName.put(key, new FriendManagerFriendEntry(name, this.currentDate(), false));
        this.invalidateSortedEntries();
        if (!this.save()) {
            friendsByName.remove(key);
            this.invalidateSortedEntries();
            return FriendManagerAddResult.SAVE_FAILED;
        }
        return FriendManagerAddResult.ADDED;
    }

    private final String sanitizeName(String string) {
        String string2;
        String string3 = string;
        if (string3 != null
                && (string3 = ((Object) StringsKt.trim((CharSequence) string3)).toString())
                        != null) {
            String string4;
            String string5 = string4 = string3;
            boolean bl = false;
            string2 = ((CharSequence) string5).length() > 0 ? string4 : null;
        } else {
            string2 = null;
        }
        return string2;
    }

    public final boolean clear() {
        if (friendsByName.isEmpty()) {
            return true;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(friendsByName);
        friendsByName.clear();
        this.invalidateSortedEntries();
        if (this.save()) {
            PlayerSkinCache.INSTANCE.clearAll();
            return true;
        }
        friendsByName.putAll(linkedHashMap);
        this.invalidateSortedEntries();
        return false;
    }

    @Nullable
    public final String getAddedDate(@Nullable String string) {
        String string2 = this.sanitizeName(string);
        if (string2 == null) {
            return null;
        }
        String string3 = string2;
        FriendManagerFriendEntry friendManagerFriendEntry =
                friendsByName.get(this.normalize(string3));
        return friendManagerFriendEntry != null ? friendManagerFriendEntry.getAddedAt() : null;
    }

    @NotNull
    public final Path getFilePath() {
        return filePath;
    }

    @NotNull
    public final FriendManagerRemoveResult remove(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, NAME_KEY);
        String string2 = this.sanitizeName(string);
        if (string2 == null) {
            return FriendManagerRemoveResult.INVALID_NAME;
        }
        String string3 = string2;
        String string4 = this.normalize(string3);
        FriendManagerFriendEntry friendManagerFriendEntry =
                (FriendManagerFriendEntry) friendsByName.remove(string4);
        if (friendManagerFriendEntry == null) {
            return FriendManagerRemoveResult.NOT_FOUND;
        }
        FriendManagerFriendEntry friendManagerFriendEntry2 = friendManagerFriendEntry;
        this.invalidateSortedEntries();
        if (!this.save()) {
            ((Map) friendsByName).put(string4, friendManagerFriendEntry2);
            this.invalidateSortedEntries();
            return FriendManagerRemoveResult.SAVE_FAILED;
        }
        PlayerSkinCache.INSTANCE.clear(friendManagerFriendEntry2);
        return FriendManagerRemoveResult.REMOVED;
    }

    public static /* synthetic */ String lamda$load$1_94d4dd() {
        return FRIENDS_KEY;
    }

    public static /* synthetic */ String lamda$add$1_5dc83abb() {
        return NAME_KEY;
    }
}
