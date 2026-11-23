package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.avatar.AvatarInstallerAvatarEntry;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AvatarCategoryComponentModelCard {
    @NotNull private final AvatarInstallerAvatarEntry avatar;
    @NotNull private final String key;

    @NotNull
    public String toString() {
        return "ModelCard(key=" + this.key + ", avatar=" + this.avatar + ")";
    }

    public AvatarCategoryComponentModelCard(
            @NotNull String var1, @NotNull AvatarInstallerAvatarEntry var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof AvatarCategoryComponentModelCard var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.key, var2.key)
                    ? false
                    : Intrinsics.areEqual(this.avatar, var2.avatar);
        }
    }

    @NotNull
    public final AvatarCategoryComponentModelCard copy(
            @NotNull String var1, @NotNull AvatarInstallerAvatarEntry var2) {
        Intrinsics.checkNotNullParameter(var1, "key");
        Intrinsics.checkNotNullParameter(var2, "avatar");
        return new AvatarCategoryComponentModelCard(var1, var2);
    }

    @NotNull
    public final String component1() {
        return this.key;
    }

    public int hashCode() {
        int var1 = this.key.hashCode();
        return var1 * 31 + this.avatar.hashCode();
    }

    @NotNull
    public final AvatarInstallerAvatarEntry component2() {
        return this.avatar;
    }

    @NotNull
    public final AvatarInstallerAvatarEntry getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull AvatarInstallerAvatarEntry var2) {

        Intrinsics.checkNotNullParameter(var1, "key");
        Intrinsics.checkNotNullParameter(var2, "avatar");

        return null;
    }

    private AvatarCategoryComponentModelCard(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull AvatarInstallerAvatarEntry var2) {
        super();
        this.key = var1;
        this.avatar = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ AvatarCategoryComponentModelCard copy$default(
            AvatarCategoryComponentModelCard avatarCategoryComponentModelCard,
            String string,
            AvatarInstallerAvatarEntry avatarInstallerAvatarEntry,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = avatarCategoryComponentModelCard.key;
        }
        if ((n & 2) != 0) {
            avatarInstallerAvatarEntry = avatarCategoryComponentModelCard.avatar;
        }
        return avatarCategoryComponentModelCard.copy(string, avatarInstallerAvatarEntry);
    }
}
