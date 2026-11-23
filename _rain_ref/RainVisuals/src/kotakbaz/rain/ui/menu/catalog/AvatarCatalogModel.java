package kotakbaz.rain.ui.menu.catalog;

import kotakbaz.rain.avatar.AvatarInstaller;
import kotakbaz.rain.avatar.AvatarInstallerAvatarEntry;
import kotakbaz.rain.compat.KotlinDefaults;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.net.ConnectException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.http.HttpTimeoutException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

import javax.net.ssl.SSLException;

public final class AvatarCatalogModel {
    private int catalogRevision;
    private boolean dirty;
    @Nullable private List<AvatarInstallerAvatarEntry> avatars;
    private boolean installRunning;
    @NotNull private List<AvatarInstallerAvatarEntry> cards = CollectionsKt.emptyList();
    @NotNull private String normalizedSearch = "";

    @NotNull
    public final AvatarCatalogModelStatus status() {
        this.refreshAvatarsIfNeeded();
        List var10000 = this.avatars;
        if (this.avatars == null) {
            var10000 = CollectionsKt.emptyList();
        }

        return !((Collection) var10000).isEmpty()
                ? AvatarCatalogModelStatus.READY
                : (AvatarInstaller.isCatalogRefreshing()
                        ? AvatarCatalogModelStatus.LOADING
                        : (AvatarInstaller.getCatalogError() != null
                                ? AvatarCatalogModelStatus.FAILED
                                : AvatarCatalogModelStatus.EMPTY));
    }

    public final void retry() {
        AvatarInstaller.refreshCatalog();
    }

    private final void refreshAvatarsIfNeeded() {
        boolean var1 = AvatarInstaller.isRunning();
        int var2 = AvatarInstaller.getCatalogRevision();
        if (this.avatars == null || this.installRunning != var1 || this.catalogRevision != var2) {
            List var10001 = AvatarInstaller.getBundledAvatars();
            Intrinsics.checkNotNullExpressionValue(var10001, "getBundledAvatars(...)");
            Iterable var3 = (Iterable) var10001;
            boolean var4 = false;
            this.avatars =
                    CollectionsKt.sortedWith(
                            var3, new AvatarCatalogModelRefreshAvatarsIfNeededComparator());
            this.installRunning = var1;
            this.catalogRevision = var2;
            this.dirty = true;
        }
    }

    @NotNull
    public final List<AvatarInstallerAvatarEntry> cards(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "search");
        this.refreshAvatarsIfNeeded();
        if (!Intrinsics.areEqual(this.normalizedSearch, var1)) {
            this.normalizedSearch = var1;
            this.dirty = true;
        }

        if (this.dirty) {
            this.rebuildCards();
        }

        return this.cards;
    }

    public AvatarCatalogModel() {
        this.catalogRevision = -1;
        this.dirty = true;
    }

    private final void rebuildCards() {
        List var10001 = this.avatars;
        if (this.avatars == null) {
            var10001 = CollectionsKt.emptyList();
        }

        Iterable var1 = (Iterable) var10001;
        AvatarCatalogModel var10 = this;
        boolean var2 = false;
        Iterable var3 = var1;
        Collection var4 = (Collection) (new ArrayList());
        boolean var5 = false;

        for (Object var7 : var3) {
            AvatarInstallerAvatarEntry var8 = (AvatarInstallerAvatarEntry) var7;
            boolean var9 = false;
            if (this.matchesSearch(var8)) {
                var4.add(var7);
            }
        }

        var10.cards = (List<AvatarInstallerAvatarEntry>) var4;
        this.dirty = false;
    }

    @NotNull
    public final List<String> failureHints() {
        Sequence var2 =
                SequencesKt.take(
                        SequencesKt.generateSequence(
                                AvatarInstaller.getCatalogError(),
                                AvatarCatalogModel::failureHints$lambda$0),
                        16);
        boolean var3 = false;
        Iterator var4 = var2.iterator();

        boolean var10000;
        while (true) {
            if (!var4.hasNext()) {
                var10000 = false;
                break;
            }

            Object var5 = var4.next();
            Throwable var6 = (Throwable) var5;
            boolean var7 = false;
            if (var6 instanceof ConnectException
                    || var6 instanceof UnknownHostException
                    || var6 instanceof HttpTimeoutException
                    || var6 instanceof SocketException
                    || var6 instanceof SSLException) {
                var10000 = true;
                break;
            }
        }

        boolean var1 = var10000;
        List var10;
        if (var1) {
            String[] var8 =
                    new String[] {
                        "Зайдите в одиночный мир, включите VPN и нажмите \u00abПовторить загрузку\u00bb.",
                        "Включение VPN на сервере может отключить вас от него."
                    };
            var10 = CollectionsKt.listOf(var8);
        } else {
            String[] var9 =
                    new String[] {
                        "Не удалось получить или проверить список моделей.",
                        "Повторите загрузку. Если не помогает \u2014 попробуйте позже."
                    };
            var10 = CollectionsKt.listOf(var9);
        }

        return var10;
    }

    private final boolean matchesSearch(AvatarInstallerAvatarEntry var1) {
        if (StringsKt.isBlank((CharSequence) this.normalizedSearch)) {
            return true;
        }

        String var10000 = var1.id();
        Intrinsics.checkNotNullExpressionValue(var10000, "id(...)");
        var10000 = var10000.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        if (!KotlinDefaults.contains$default(
                (CharSequence) var10000, (CharSequence) this.normalizedSearch, false, 2, null)) {
            var10000 = var1.name();
            Intrinsics.checkNotNullExpressionValue(var10000, "name(...)");
            var10000 = var10000.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            if (!KotlinDefaults.contains$default(
                    (CharSequence) var10000,
                    (CharSequence) this.normalizedSearch,
                    false,
                    2,
                    null)) {
                var10000 = var1.description();
                Intrinsics.checkNotNullExpressionValue(var10000, "description(...)");
                var10000 = var10000.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
                if (!KotlinDefaults.contains$default(
                        (CharSequence) var10000,
                        (CharSequence) this.normalizedSearch,
                        false,
                        2,
                        null)) {
                    return false;
                }
            }
        }

        return true;
    }

    private static final Throwable failureHints$lambda$0(Throwable var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return var0.getCause();
    }
}
