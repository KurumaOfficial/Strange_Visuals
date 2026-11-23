package kotakbaz.rain.account;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kotakbaz.rain.client.Initializable;
import kotakbaz.rain.compat.InlineResult;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public final class AccountManager implements Initializable {
    @NotNull private static final String ADDED_AT_KEY = "addedAt";
    @NotNull private static final String ACCOUNTS_KEY = "accounts";
    private static final DateTimeFormatter dateFormatter;
    private static final Gson gson;
    @NotNull private static final String FAVOURITE_KEY = "favourite";
    @NotNull private static final LinkedHashMap<String, AccountManagerAccountEntry> accountsByName;
    @NotNull private static final String TYPE_KEY = "type";
    @NotNull private static final String UUID_KEY = "uuid";
    @NotNull public static final AccountManager INSTANCE;
    @NotNull private static final String NAME_KEY = "name";
    @NotNull private static final Regex usernameRegex;
    @NotNull private static final Path filePath;

    private final String sanitizeName(String string) {
        String string2;
        String string3 = string;
        if (string3 == null
                || (string3 = ((Object) StringsKt.trim((CharSequence) string3)).toString())
                        == null) {
            return null;
        }
        String string4 = string2 = string3;
        Regex regex = usernameRegex;
        CharSequence charSequence = string4;
        boolean bl = false;
        return regex.matches(charSequence) ? string4 : null;
    }

    private final String normalize(String string) {
        String string2 = ((Object) StringsKt.trim((CharSequence) string)).toString();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String string3 = string2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
        return string3;
    }

    private AccountManager() {
        super();
    }

    public final boolean toggleFavourite(@NotNull String string) {
        AccountManagerAccountEntry accountManagerAccountEntry;
        Intrinsics.checkNotNullParameter(string, NAME_KEY);
        AccountManagerAccountEntry accountManagerAccountEntry2 =
                accountsByName.get(this.normalize(string));
        if (accountManagerAccountEntry2 == null) {
            return false;
        }
        accountManagerAccountEntry = accountManagerAccountEntry2;
        accountManagerAccountEntry.setFavourite(!accountManagerAccountEntry.getFavourite());
        if (this.save()) {
            return true;
        }
        accountManagerAccountEntry.setFavourite(!accountManagerAccountEntry.getFavourite());
        return false;
    }

    @Override
    public void load() {
        block4:
        {
            Object object;
            this.ensureDirectory();
            accountsByName.clear();
            if (!Files.exists(filePath, new LinkOption[0])) {
                return;
            }
            Object object2 = this;
            try {
                object = object2;
                boolean bl = false;
                JsonElement jsonElement = JsonParser.parseString(Files.readString(filePath));
                JsonArray jsonArray =
                        jsonElement.isJsonArray()
                                ? jsonElement.getAsJsonArray()
                                : (jsonElement.isJsonObject()
                                        ? jsonElement.getAsJsonObject().getAsJsonArray(ACCOUNTS_KEY)
                                        : null);
                if (jsonArray == null) {
                    return;
                }
                JsonArray jsonArray2 = jsonArray;
                this.loadAccounts(jsonArray2);
                object = InlineResult.constructor_impl(Unit.INSTANCE);
            } catch (Throwable throwable) {
                object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            object2 = object;
            Throwable throwable = InlineResult.exceptionOrNull_impl(object2);
            if (throwable == null) break block4;
            Object object3 = object = throwable;
            boolean bl = false;
            ((Throwable) object3).printStackTrace();
        }
    }

    private final String currentDate() {
        String string = LocalDate.now().format(dateFormatter);
        Intrinsics.checkNotNullExpressionValue(string, "format(...)");
        return string;
    }

    public final boolean remove(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, NAME_KEY);
        String string2 = this.normalize(string);
        AccountManagerAccountEntry accountManagerAccountEntry =
                (AccountManagerAccountEntry) accountsByName.remove(string2);
        if (accountManagerAccountEntry == null) {
            return false;
        }
        AccountManagerAccountEntry accountManagerAccountEntry2 = accountManagerAccountEntry;
        if (this.save()) {
            return true;
        }
        ((Map) accountsByName).put(string2, accountManagerAccountEntry2);
        return false;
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

    static {
        INSTANCE = new AccountManager();
        gson = new GsonBuilder().setPrettyPrinting().create();
        dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy", Locale.ROOT);
        accountsByName = new LinkedHashMap();
        usernameRegex = new Regex("^[A-Za-z0-9_]{2,16}$");
        String[] stringArray = new String[2];
        stringArray[0] = "Rain";
        stringArray[1] = "accounts.json";
        Path path = Paths.get(System.getProperty("user.dir"), stringArray);
        Intrinsics.checkNotNullExpressionValue(path, "get(...)");
        filePath = path;
    }

    private final void loadAccounts(JsonArray jsonArray) {
        Iterable iterable = jsonArray;
        boolean bl = false;
        for (Object t : iterable) {
            String string;
            Object object;
            Object object2;
            JsonElement jsonElement = (JsonElement) t;
            boolean bl2 = false;
            if (!jsonElement.isJsonObject()) continue;
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            JsonElement jsonElement2 = jsonObject.get(NAME_KEY);
            if ((string =
                            INSTANCE.sanitizeName(
                                    jsonElement2 != null ? jsonElement2.getAsString() : null))
                    == null) continue;
            JsonElement jsonElement3 = jsonObject.get(ADDED_AT_KEY);
            String string2 =
                    INSTANCE.sanitizeDate(jsonElement3 != null ? jsonElement3.getAsString() : null);
            if (string2 == null) {
                string2 = INSTANCE.currentDate();
            }
            String string3 = string2;
            JsonElement jsonElement4 = jsonObject.get(FAVOURITE_KEY);
            boolean bl3 = jsonElement4 != null ? jsonElement4.getAsBoolean() : false;
            Object object3 = INSTANCE;
            try {
                Object object4;
                block12:
                {
                    block11:
                    {
                        object2 = object3;
                        boolean bl4 = false;
                        object4 = jsonObject.get(TYPE_KEY);
                        if (object4 == null
                                || (object4 = ((JsonElement) object4).getAsString()) == null)
                            break block11;
                        Object object5 = object4;
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                        String string4 = ((String) object5).toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(string4, "toUpperCase(...)");
                        object4 = string4;
                        if (string4 != null) break block12;
                    }
                    object4 = "OFFLINE";
                }
                object2 =
                        InlineResult.constructor_impl(
                                (Object) AccountManagerAccountType.valueOf((String) object4));
            } catch (Throwable throwable) {
                object2 = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            object3 = object2;
            object2 = AccountManagerAccountType.OFFLINE;
            AccountManagerAccountType accountManagerAccountType =
                    (AccountManagerAccountType)
                            ((Object) (InlineResult.isFailure_impl(object3) ? object2 : object3));
            object2 = INSTANCE;
            try {
                UUID uUID;
                object = object2;
                boolean bl5 = false;
                Object object6 = jsonObject.get(UUID_KEY);
                if (object6 != null && (object6 = ((JsonElement) object6).getAsString()) != null) {
                    Object object7 = object6;
                    boolean bl6 = false;
                    uUID = UUID.fromString((String) object7);
                } else {
                    uUID = null;
                }
                object = InlineResult.constructor_impl(uUID);
            } catch (Throwable throwable) {
                object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
            }
            object2 = object;
            object3 = (UUID) (InlineResult.isFailure_impl(object2) ? null : object2);
            object2 =
                    accountManagerAccountType == AccountManagerAccountType.MICROSOFT
                                    && object3 != null
                            ? AccountManagerAccountType.MICROSOFT
                            : AccountManagerAccountType.OFFLINE;
            accountsByName.putIfAbsent(
                    INSTANCE.normalize(string),
                    new AccountManagerAccountEntry(
                            string,
                            string3,
                            bl3,
                            (AccountManagerAccountType) ((Object) object2),
                            (UUID) object3));
        }
    }

    @NotNull
    public final List<AccountManagerAccountEntry> entries() {
        Collection<AccountManagerAccountEntry> collection = accountsByName.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        return CollectionsKt.toList((Iterable) collection);
    }

    @NotNull
    public final AccountManagerAddResult add(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, NAME_KEY);
        String string2 = this.sanitizeName(string);
        if (string2 == null) {
            return AccountManagerAddResult.INVALID_NAME;
        }
        String string3 = string2;
        String string4 = this.normalize(string3);
        if (accountsByName.containsKey(string4)) {
            return AccountManagerAddResult.ALREADY_EXISTS;
        }
        AccountManagerAccountEntry accountManagerAccountEntry =
                new AccountManagerAccountEntry(
                        string3,
                        this.currentDate(),
                        false,
                        AccountManagerAccountType.OFFLINE,
                        null);
        ((Map) accountsByName).put(string4, accountManagerAccountEntry);
        if (!this.save()) {
            accountsByName.remove(string4);
            return AccountManagerAddResult.SAVE_FAILED;
        }
        return AccountManagerAddResult.ADDED;
    }

    @NotNull
    public final AccountManagerAddResult addMicrosoft(@NotNull String string, @NotNull UUID uUID) {
        AccountManagerAccountEntry accountManagerAccountEntry;
        Intrinsics.checkNotNullParameter(string, NAME_KEY);
        Intrinsics.checkNotNullParameter(uUID, UUID_KEY);
        String string2 = this.sanitizeName(string);
        if (string2 == null) {
            return AccountManagerAddResult.INVALID_NAME;
        }
        String string3 = string2;
        String string4 = this.normalize(string3);
        AccountManagerAccountEntry accountManagerAccountEntry2 =
                accountManagerAccountEntry = accountsByName.get(string4);
        if ((accountManagerAccountEntry2 != null ? accountManagerAccountEntry2.getType() : null)
                        == AccountManagerAccountType.MICROSOFT
                && Intrinsics.areEqual(accountManagerAccountEntry.getUuid(), uUID)) {
            return AccountManagerAddResult.ALREADY_EXISTS;
        }
        Map map = accountsByName;
        Object object = accountManagerAccountEntry;
        if (object == null
                || (object = ((AccountManagerAccountEntry) object).getAddedAt()) == null) {
            object = this.currentDate();
        }
        AccountManagerAccountEntry accountManagerAccountEntry3 = accountManagerAccountEntry;
        AccountManagerAccountEntry accountManagerAccountEntry4 =
                new AccountManagerAccountEntry(
                        string3,
                        (String) object,
                        accountManagerAccountEntry3 != null
                                ? accountManagerAccountEntry3.getFavourite()
                                : false,
                        AccountManagerAccountType.MICROSOFT,
                        uUID);
        map.put(string4, accountManagerAccountEntry4);
        if (!this.save()) {
            if (accountManagerAccountEntry == null) {
                accountsByName.remove(string4);
            } else {
                ((Map) accountsByName).put(string4, accountManagerAccountEntry);
            }
            return AccountManagerAddResult.SAVE_FAILED;
        }
        return accountManagerAccountEntry == null
                ? AccountManagerAddResult.ADDED
                : AccountManagerAddResult.UPDATED;
    }

    @Nullable
    public final List<AccountManagerAccountEntry> clear() {
        if (accountsByName.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Collection<AccountManagerAccountEntry> collection = accountsByName.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        List<AccountManagerAccountEntry> list = CollectionsKt.toList((Iterable) collection);
        accountsByName.clear();
        if (this.save()) {
            return list;
        }
        Iterable iterable = list;
        boolean bl = false;
        for (Object t : iterable) {
            AccountManagerAccountEntry accountManagerAccountEntry = (AccountManagerAccountEntry) t;
            boolean bl2 = false;
            ((Map) accountsByName)
                    .put(
                            INSTANCE.normalize(accountManagerAccountEntry.getName()),
                            accountManagerAccountEntry);
        }
        return null;
    }

    @NotNull
    public final Path getFilePath() {
        return filePath;
    }

    private final boolean save() {
        Object object;
        Object object2;
        this.ensureDirectory();
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        Collection<AccountManagerAccountEntry> collection = accountsByName.values();
        Intrinsics.checkNotNullExpressionValue(collection, "<get-values>(...)");
        Object object3 = collection;
        boolean bl = false;
        Iterator iterator2 = ((Iterable) object3).iterator();
        while (iterator2.hasNext()) {
            object2 = iterator2.next();
            AccountManagerAccountEntry accountManagerAccountEntry =
                    (AccountManagerAccountEntry) object2;
            boolean bl2 = false;
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty(NAME_KEY, accountManagerAccountEntry.getName());
            jsonObject2.addProperty(ADDED_AT_KEY, accountManagerAccountEntry.getAddedAt());
            jsonObject2.addProperty(FAVOURITE_KEY, accountManagerAccountEntry.getFavourite());
            String string = accountManagerAccountEntry.getType().name();
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String string2 = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
            jsonObject2.addProperty(TYPE_KEY, string2);
            UUID uUID = accountManagerAccountEntry.getUuid();
            if (uUID != null) {
                boolean bl3 = false;
                jsonObject2.addProperty(UUID_KEY, uUID.toString());
            }
            jsonArray.add(jsonObject2);
        }
        jsonObject.add(ACCOUNTS_KEY, jsonArray);
        object3 = this;
        try {
            object = (AccountManager) object3;
            boolean bl4 = false;
            object2 =
                    new OpenOption[] {
                        StandardOpenOption.CREATE,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE
                    };
            object =
                    InlineResult.constructor_impl(
                            Files.writeString(
                                    filePath,
                                    (CharSequence) gson.toJson(jsonObject),
                                    (OpenOption[]) object2));
        } catch (Throwable throwable) {
            object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        return InlineResult.isSuccess_impl(object);
    }

    private static <E extends Throwable> Path rain$accountDirectory(
            Path path, FileAttribute<?>... attrs) throws E {
        try {
            return Files.createDirectories(path, attrs);
        } catch (java.io.IOException error) {
            throw (E) error;
        }
    }

    private final void ensureDirectory() {
        rain$accountDirectory(filePath.getParent(), new FileAttribute[0]);
    }

    @Nullable
    public final AccountManagerAccountEntry find(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, NAME_KEY);
        return accountsByName.get(this.normalize(string));
    }
}
